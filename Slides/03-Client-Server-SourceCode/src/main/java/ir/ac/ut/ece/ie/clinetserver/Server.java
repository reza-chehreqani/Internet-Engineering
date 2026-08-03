package ir.ac.ut.ece.ie.clinetserver;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
	private Socket clientSocket;
	private ServerSocket serverSocket;
	
	public void start() throws IOException {
		serverSocket = new ServerSocket(9090);
		clientSocket = serverSocket.accept();
		String line;
		PrintWriter clientOutput = new PrintWriter(
				clientSocket.getOutputStream());
		BufferedReader clientInput = new BufferedReader(
				new InputStreamReader(clientSocket.getInputStream()));
		while((line = clientInput.readLine()) != null) {
			System.out.println(clientSocket + ": " + line);
			clientOutput.write("Server response for \"" + line + "\" is nothing!\r\n");
			clientOutput.flush();
		}
		clientOutput.close();
		clientInput.close();
	}
	
	public void stop() throws IOException {
		serverSocket.close();
		clientSocket.close();
		
	}
	
	public static void main(String[] args) throws IOException {
		Server server = new Server();
		server.start();
	}
}
