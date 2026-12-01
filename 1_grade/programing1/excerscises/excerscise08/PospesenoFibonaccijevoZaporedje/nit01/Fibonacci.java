import java.util.Scanner;

public class Fibonacci {
    int prva;
    int druga;
    static Scanner sc = new Scanner(System.in);

    public Fibonacci(int a, int b) {
        this.prva = a;
        this.druga = b;
    }
    public int naslednji() {
        int tretja = this.prva + this.druga;
        this.prva = this.druga;
        this.druga = tretja;
        return tretja;

    }
}