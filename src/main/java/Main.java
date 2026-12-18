import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {
    /*
    Forget their instruction to uncomment the code. Your requirements are simply:
    Implement a Java application that listens for and accepts a TCP connection on port 6379.
    You don't need to implement RESP, process commands, handle concurrent clients or store data yet.
    I'd also encourage you to think about resource management. A socket represents an operating system resource,
    not merely an ordinary Java object. What happens when you're finished using it? What happens if something fails?
    */
//    An interesting Java-specific concept to investigate here is AutoCloseable and its relationship to try-with-resources.

    public static void main(String[] args) {
        int port = 6379;

        try (ServerSocket serverSocket = new ServerSocket()) {
            serverSocket.setReuseAddress(true);
            InetSocketAddress address = new InetSocketAddress(port);
            serverSocket.bind(address);

            try (Socket socket = serverSocket.accept()) {

            }
        } catch (IOException e) {
            System.out.println("IOException: " + e.getMessage());
        }
    }
}