package ir.ac.ut.ece.ie.clientserver;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ir.ac.ut.ece.ie.clinetserver.Server;

public class ServerTest {

	Server server;

	@BeforeEach
	public void setup() throws IOException {
		server = new Server();
		new Thread() {
			public void run() {
				try {
					server.start();
				} catch (IOException e) {
					e.printStackTrace();
				}		
			}
		}.start();
	}

	@Test
	public void sayHello() throws IOException {
		Socket socket = new Socket("localhost", 9090);
		BufferedReader socketReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
		PrintWriter socketWriter = new PrintWriter(socket.getOutputStream());
		
		socketWriter.write("A message to the Server!\r\n");
		socketWriter.flush();
		
		String response = socketReader.readLine();
		
		assertEquals("Server response for \"A message to the Server!\" is nothing!", response);

		socket.close();

	}

	@AfterEach
	public void teardown() throws IOException {
		server.stop();
	}
}
