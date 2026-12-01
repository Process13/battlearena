package server_client;

import game_classes.Winner;
import game_engine.Config;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class Client {
    public void sendResult(String result) throws IOException {
        try (Socket socket = new Socket("localhost", Config.PORT_NUMBER.getNumber())) {
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            out.println(Command.SAVE.name());
            out.println(result);

            if (out.checkError()) {
                throw new IOException("Server could not send result");
            }

            String response = in.readLine();
            if (!Command.OK.name().equals(response)) {
                throw new IOException("Server could not save result");
            }
        }
    }

    public List<String> receiveHistory() throws IOException {
        try (Socket socket = new Socket("localhost", Config.PORT_NUMBER.getNumber())) {
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            out.println(Command.HISTORY.name());

            String countLine = in.readLine();
            if (countLine == null) {
                throw new IOException("Server could not receive history");
            }
            int count = Integer.parseInt(countLine);
            List<String> history = new ArrayList<>();
            for (int i = 0; i < count; i++) {
                String result = in.readLine();
                if (result == null) {
                    throw new IOException("The result was incomplete");
                }
                history.add(result);
            }
            return history;
        }
    }
}
