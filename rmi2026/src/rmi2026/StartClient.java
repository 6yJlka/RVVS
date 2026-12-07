package rmi2026;

import java.rmi.Naming;
import java.util.Scanner;

public class StartClient {

    public static void main(String[] args) throws Exception {

        IServer s = (IServer) Naming.lookup(
                "rmi://localhost:9003/server");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите первое число: ");
        long a = scanner.nextLong();

        System.out.print("Введите второе число: ");
        long b = scanner.nextLong();

        long result = s.gcd(a, b);

        System.out.printf("НОД(%d, %d) = %d%n", a, b, result);

        scanner.close();
    }

}