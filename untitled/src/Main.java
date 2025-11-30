public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, GitHub!");

        // 创建一个简单的计算器示例
        Calculator calc = new Calculator();
        int result = calc.add(10, 20);
        System.out.println("10 + 20 = " + result);

        // 输出当前时间
        System.out.println("当前时间: " + java.time.LocalDateTime.now());
    }
}

class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b != 0) {
            return (double) a / b;
        }
        throw new IllegalArgumentException("除数不能为0");
    }
}
