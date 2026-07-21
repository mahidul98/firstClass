public class Main {

    public static void main(String[] args) {
        ArithmeticOp x = new ArithmeticOp();

        int add= x.addition(3,5);
        System.out.println("Addition :" + add);

        int sub= x.subtraction(13,5);
        System.out.println("Subtraction :" + sub);

        int mlp= x.multiplication(3,5);
        System.out.println("Multiplication :" + mlp);

        int div= x.division(13,5);
        System.out.println("Division :" + div);
    }
}

class ArithmeticOp{
    public int  addition(int x,int y) {
        return x + y;
    }
    public int subtraction(int x,int y){
        return x - y;
    }
    public int  multiplication(int x,int y) {
        return x* y;
    }
    public int  division(int x,int y) {
        return x / y;
    }
}
