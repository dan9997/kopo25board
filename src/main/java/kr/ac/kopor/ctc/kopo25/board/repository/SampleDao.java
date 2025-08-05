package kr.ac.kopor.ctc.kopo25.board.repository;

import kr.ac.kopor.ctc.kopo25.board.domain.Sample; // Sample 클래스의 실제 위치에 맞게 수정해야 합니다.
import org.apache.ibatis.jdbc.SQL;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class SampleDao {

    // 데이터베이스 접속 정보 (보안을 위해 별도의 설정 파일로 분리하는 것이 좋습니다.)
    private static final String DB_URL = "jdbc:mysql://127.0.0.1:33062/board?serverTimezone=UTC&characterEncoding=UTF-8";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "kopo25";
    private static final String TABLE_NAME = "sample";

    public List<Sample> findAll() {
        List<Sample> ret = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            String sqlQuery = "SELECT * FROM " + TABLE_NAME;
            preparedStatement = connection.prepareStatement(sqlQuery);
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Sample sample = new Sample();
                Long id = resultSet.getLong("id");
                String title = resultSet.getString("title");

                sample.setId(id);
                sample.setTitle(title);
                ret.add(sample);
            }

        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (resultSet != null) resultSet.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return ret;
    }

    public Sample findById(Long id) {
        Sample ret = new Sample();

        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            String sqlQuery = "SELECT id, title from " + TABLE_NAME + " where id = ?";
            preparedStatement = connection.prepareStatement(sqlQuery);
            preparedStatement.setLong(1,id);
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                ret = new Sample();
                Long sampleId = resultSet.getLong("id");
                String title = resultSet.getString("title");
                ret.setId(id);
                ret.setTitle(title);

            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (resultSet != null) resultSet.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return ret;
    }
}