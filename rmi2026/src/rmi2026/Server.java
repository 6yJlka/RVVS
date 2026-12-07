package rmi2026;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class Server extends UnicastRemoteObject implements IServer {

    private static final long serialVersionUID = 1;

    public Server() throws RemoteException { }

    @Override
    public void m(int a) throws RemoteException {
        System.out.println("Methode m() is called a++" + a + "++" + (++a));
    }

    @Override
    public float sum(float a, float b) throws RemoteException {
        return a + b;
    }

    @Override
    public float mul(float a, float b) throws RemoteException {
        return a * b;
    }

    @Override
    public float div(float a, float b) throws RemoteException {
        return a / b;
    }

    @Override
    public float sqrt(float a) throws RemoteException {
        return (float) Math.sqrt(a);
    }

    @Override
    public long gcd(long a, long b) throws RemoteException {
        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

}