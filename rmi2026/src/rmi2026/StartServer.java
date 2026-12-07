package rmi2026;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class StartServer {

    public static void main(String[] args) throws Exception {
        Server s = new Server();
        System.out.println("Server Started");
        int port = 9003;
        LocateRegistry.createRegistry(port);
        Naming.rebind("rmi://localhost:" + port + "/server", s);

    }

}