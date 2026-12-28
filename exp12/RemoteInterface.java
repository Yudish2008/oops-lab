//NAME:YUDISH R, REGNO:2117250020529//
import java.rmi.*;

public interface RemoteInterface extends Remote {
    String processRequest(String clientId, int duration) throws RemoteException;
}