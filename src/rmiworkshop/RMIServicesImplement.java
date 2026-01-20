package rmiworkshop;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.time.LocalDateTime;

public class RMIServicesImplement extends UnicastRemoteObject implements RMIServices {

    protected RMIServicesImplement() throws RemoteException {
        super();
    }

    @Override
    public String getDateTime() throws RemoteException {
        return LocalDateTime.now().toString();
    }

    @Override
    public int add(int a, int b) throws RemoteException {
        return a + b;
    }

    @Override
    public int subtract(int a, int b) throws RemoteException {
        return a - b;
    }

    @Override
    public int multiply(int a, int b) throws RemoteException {
        return a * b;
    }

    @Override
    public double divide(int a, int b) throws RemoteException {
        if (b == 0) return 0;
        return (double) a / b;
    }

    @Override
    public String getStudentInfo(int studentId) throws RemoteException {
        if (studentId == 101)
            return "Name: Shikha Kandel, Marks: 85";
        else if (studentId == 102)
            return "Name: Hema Kandel, Marks: 90";
        else
            return "Student not found";
    }
}
