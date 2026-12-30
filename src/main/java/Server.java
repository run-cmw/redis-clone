import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;


public class Server {
    private final int port;

    public Server(int port) {
        this.port = port;
    }

    public void start() {
        try (ServerSocket serverSocket = new ServerSocket()) {
            serverSocket.setReuseAddress(true);
            InetSocketAddress address = new InetSocketAddress(port);
            serverSocket.bind(address);

            try (Socket clientSocket = serverSocket.accept()) {
                String in = getInput(clientSocket);
                setOutput(clientSocket, in);
            }
        } catch (IOException e) {
            System.out.println("IOException: " + e.getMessage());
        }
    }

    protected String getInput(Socket clientSocket) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        String command = in.readLine(); // TODO: remove 3 lines after testing
        System.out.print(command);
        return command;
//        return in.readLine();
    }

    protected void setOutput(Socket clientSocket, String in) throws IOException {
        PrintWriter out = new PrintWriter(clientSocket.getOutputStream());
        if (!in.isEmpty()) {
            out.print(("+PONG\r\n"));
            out.flush();
        }
    }
}
