package server_client;


import game_engine.Config;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {
    private static final byte THREAD_NUMBER = 10;

    static void main(String[] args) throws IOException {
        ExecutorService pool = Executors.newFixedThreadPool(THREAD_NUMBER);
        try(ServerSocket serverSocket = new ServerSocket( Config.PORT_NUMBER.getNumber())) {

            while (true) {
                Socket client = serverSocket.accept();
                pool.execute(new ClientHandler(client));
            }
        }catch (IOException e) {
            System.out.println("Servererror: " + e.getMessage());
        }finally {
            pool.shutdown();
        }
    }
}
