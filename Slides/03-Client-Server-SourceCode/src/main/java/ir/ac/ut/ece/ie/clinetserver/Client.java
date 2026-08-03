package ir.ac.ut.ece.ie.clinetserver;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {
	public static void main(String[] args) throws IOException {
		Socket socket = new Socket("localhost", 9090);
		BufferedReader keyboardReader = new BufferedReader(
				new InputStreamReader(System.in));
		BufferedReader socketReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
		PrintWriter socketWriter = new PrintWriter(socket.getOutputStream());
		String line;
		while ((line = keyboardReader.readLine()) != null) {
			if(line.equals("exit"))
				break;
			socketWriter.write(line + "\r\n");
			socketWriter.flush();
			String response = socketReader.readLine();
			System.out.println("Server Response: " + response);
		}

		socket.close();
	}
}
