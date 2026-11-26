
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface CalculatriceIntf extends Remote {

    int Add(int a, int b) throws RemoteException;

    int Sub(int a, int b) throws RemoteException;

    int Mul(int a, int b) throws RemoteException;

    double Div(int a, int b) throws RemoteException;

}
