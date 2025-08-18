// --- 상태 관리 ---
const state = {
    page: 0,
    size: 50,
    sort: 'id,desc'
};

// --- 초기 실행 ---
document.addEventListener('DOMContentLoaded', () => {
    // URL 파라미터로 초기 상태 설정
    const params = new URLSearchParams(window.location.search);
    state.page = parseInt(params.get('page')) || 0;
    state.size = parseInt(params.get('size')) || 50;
    
    document.getElementById('size-select').value = state.size;

    fetchPosts();
    setupEventListeners();
});

// --- 이벤트 리스너 설정 ---
function setupEventListeners() {
    // 페이지당 개수 변경
    document.getElementById('size-select').addEventListener('change', (e) => {
        state.size = parseInt(e.target.value);
        state.page = 0; // 사이즈 변경 시 첫 페이지로 이동
        fetchPosts();
    });

    // 브라우저 뒤로가기/앞으로가기
    window.addEventListener('popstate', () => {
        const params = new URLSearchParams(window.location.search);
        state.page = parseInt(params.get('page')) || 0;
        fetchPosts(false); // URL을 다시 push하지 않음
    });
}

// --- 데이터 Fetch 및 렌더링 ---
async function fetchPosts(updateUrl = true) {
    try {
        const { page, size, sort } = state;
        const response = await fetch(`/api/posts?page=${page}&size=${size}&sort=${sort}`);
        if (!response.ok) throw new Error(`HTTP error! status: ${response.status}`);
        
        const pageData = await response.json();

        renderPosts(pageData.content);
        renderPagination(pageData);

        if (updateUrl) {
            updateBrowserUrl();
        }
    } catch (error) {
        console.error('Fetch error:', error);
        const tbody = document.getElementById('posts-tbody');
        tbody.innerHTML = `<tr><td colspan="5">게시글을 불러오는 데 실패했습니다.</td></tr>`;
    }
}

function updateBrowserUrl() {
    const { page, size } = state;
    const newUrl = `${window.location.pathname}?page=${page}&size=${size}`;
    history.pushState(state, '', newUrl);
}

// --- 렌더링 함수 ---
function renderPosts(posts) {
    const tbody = document.getElementById('posts-tbody');
    tbody.innerHTML = '';

    if (!posts || posts.length === 0) {
        tbody.innerHTML = `<tr><td colspan="5">표시할 게시글이 없습니다.</td></tr>`;
        return;
    }

    posts.forEach(post => {
        // DTO 필드명: id, name, userName, time
        // '조회수'는 DTO에 없으므로 일단 임의의 값으로 표시합니다.
        const postDate = new Date(post.time).toLocaleDateString('ko-KR');
        const row = `
            <tr>
                <td>${post.id}</td>
                <td class="col-title">${post.name}</td>
                <td>${post.userName}</td>
                <td>${postDate}</td>
                <td>-</td>
            </tr>
        `;
        tbody.innerHTML += row;
    });
}

function renderPagination(pageData) {
    const paginationContainer = document.getElementById('pagination');
    paginationContainer.innerHTML = '';

    const currentPage = pageData.number;
    const totalPages = pageData.totalPages;
    const pagesPerBlock = 10;
    const currentBlock = Math.floor(currentPage / pagesPerBlock);

    // 시작 페이지, 끝 페이지 계산
    let startPage = currentBlock * pagesPerBlock;
    let endPage = startPage + pagesPerBlock - 1;
    if (endPage >= totalPages) {
        endPage = totalPages - 1;
    }

    // 이전, 처음 버튼
    if (currentPage > 0) {
        paginationContainer.appendChild(createPageButton('<<', 0));
    }
    if (currentBlock > 0) {
        paginationContainer.appendChild(createPageButton('<', startPage - 1));
    }

    // 페이지 번호 버튼
    for (let i = startPage; i <= endPage; i++) {
        paginationContainer.appendChild(createPageButton(i + 1, i, i === currentPage));
    }

    // 다음, 마지막 버튼
    if (currentBlock < Math.floor((totalPages - 1) / pagesPerBlock)) {
        paginationContainer.appendChild(createPageButton('>', endPage + 1));
    }
    if (currentPage < totalPages - 1) {
        paginationContainer.appendChild(createPageButton('>>', totalPages - 1));
    }
}

function createPageButton(text, pageNumber, isActive = false) {
    const button = document.createElement('button');
    button.textContent = text;
    if (isActive) {
        button.classList.add('active');
        button.disabled = true;
    }
    button.addEventListener('click', () => {
        state.page = pageNumber;
        fetchPosts();
    });
    return button;
}
