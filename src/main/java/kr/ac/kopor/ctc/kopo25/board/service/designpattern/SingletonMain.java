package kr.ac.kopor.ctc.kopo25.board.service.designpattern;
class Singleton {
    private static Singleton instance;

    private Singleton() {}

    public static Singleton getInstance(){
        if (instance == null){
            instance = new Singleton();
        }
        return instance;
    }
}
public class SingletonMain {
    public static void main(String[] args){
        Singleton i1 = Singleton.getInstance();
    Singleton i2 = Singleton.getInstance();
    Singleton i3 = Singleton.getInstance();

    System.out.println(i1.toString());
    System.out.println(i2.toString());
    System.out.println(i3.toString());

    System.out.println(i1 == i2);
    }
}

interface Func {
    int func(int a, int b);
}

class Calculator {
    private Func listener;

    public Calculator(Func listener) {
        this.listener = listener;
    }

    public int funcTemplate(int a, int b) {
        System.out.println("공통 전처리");
        int ret = listener.func(a, b);
        System.out.println("공통 후처리");
        return ret;
    }
}

class AddFunc implements Func {
    @Override
    public int func(int a, int b) {
        return a + b;
    }
}

class SubFunc implements Func {
    @Override
    public int func(int a, int b) {
        return a - b;
    }
}

