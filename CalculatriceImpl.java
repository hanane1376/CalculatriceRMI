
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class CalculatriceImpl extends UnicastRemoteObject
        implements CalculatriceIntf {

    // Constructeur
    public CalculatriceImpl() throws RemoteException {
        super();
    }

    // Addition
    @Override
    public int Add(int a, int b) throws RemoteException {
        return a + b;
    }

    // Soustraction
    @Override
    public int Sub(int a, int b) throws RemoteException {
        return a - b;
    }

    // Multiplication
    @Override
    public int Mul(int a, int b) throws RemoteException {
        return a * b;
    }

    // Division
    @Override
    public double Div(int a, int b) throws RemoteException {

        if (b == 0) {
            throw new RemoteException("Division par zéro impossible !");
        }

        return (double) a / b;
    }

}
