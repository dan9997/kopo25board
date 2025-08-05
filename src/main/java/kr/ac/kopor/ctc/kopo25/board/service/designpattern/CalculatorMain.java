package kr.ac.kopor.ctc.kopo25.board.service.designpattern;

public class CalculatorMain {
    public static void main(String[] args) {
        Calculator addClac = new Calculator(new AddFunc());
        int r1 = addClac.funcTemplate(1,2);

        Calculator subClac = new Calculator(new SubFunc());
        int r2 = subClac.funcTemplate(1,2);

        Calculator mulClac = new Calculator((a,b) -> a * b);
        int r3 = mulClac.funcTemplate(3,5);


        System.out.println("r1 = " + r1);
        System.out.println("r2 = " + r2);
        System.out.println("r3 = " + r3);
    }
}
