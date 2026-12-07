package rmi2026;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IServer extends Remote {

    public void m(int a) throws RemoteException;
    public float sum(float a, float b) throws RemoteException;
    public float mul(float a, float b) throws RemoteException;
    public float div(float a, float b) throws RemoteException;
    public float sqrt(float a) throws RemoteException;
    public long gcd(long a, long b) throws RemoteException;

}