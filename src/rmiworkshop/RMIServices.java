package rmiworkshop;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface RMIServices extends Remote {

    String getDateTime() throws RemoteException;

    int add(int a, int b) throws RemoteException;
    int subtract(int a, int b) throws RemoteException;
    int multiply(int a, int b) throws RemoteException;
    double divide(int a, int b) throws RemoteException;

    String getStudentInfo(int studentId) throws RemoteException;
}
