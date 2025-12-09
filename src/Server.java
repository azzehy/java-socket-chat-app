import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    private ServerSocket serverSocket;

    public Server(ServerSocket serverSocket){
        this.serverSocket = serverSocket;
    }

    public void startServer(){
        try{
            //System.out.println("server is running");

            while(!serverSocket.isClosed()){

                //the accept method keep waiting for a connection
                Socket socket = serverSocket.accept();
                System.out.println("One Client has Connected");
                ClientHandler clientHandler = new ClientHandler(socket);

                Thread thread = new Thread(clientHandler);
                thread.start();

            }
        }catch (IOException e){
            closeServerSocket();
        }
    }

    public void closeServerSocket(){
        try{
            if(serverSocket != null){
                serverSocket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        try(ServerSocket serverSocket = new ServerSocket(1000)){
            System.out.println("Server is running on port: 1000");

            Server server = new Server(serverSocket);
            server.startServer();
        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
