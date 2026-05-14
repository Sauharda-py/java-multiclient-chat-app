package chat_app;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Server
{
	//Instance Variables
	ServerSocket server;
	ArrayList<ClientHandler> clients = new ArrayList<>();
	public Server()
	{
		try
		{
			server = new ServerSocket(4800);
			System.out.println("Server is ready to accept requests");
			while(true)
			{
				Socket socket = server.accept();// waits until some requests are accepted only then object is created
				System.out.println("Connection Established");
				
				//Create a Client
				ClientHandler client = new ClientHandler(clients,socket);
				clients.add(client);
				
				client.StartReading();
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		
	}
	
	public static void main(String[] args)
	{
		System.out.println("Server Starts...");
		//Object Creation
		new server();
	}
}

class ClientHandler
{
	Socket socket;
	ArrayList<ClientHandler> clients;
	BufferedReader reader;
	PrintWriter writer;
	String name;
	
	public ClientHandler(ArrayList<ClientHandler> clients, Socket socket)
	{
		try
		{
			this.socket = socket;
			this.clients = clients;
			//Define reader and writer
			reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			writer = new PrintWriter(socket.getOutputStream(),true);
			name = reader.readLine();
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
	
	//methods
	public void StartReading()
	{
		Runnable r1=()->{
			try
			{
				while(true)
				{
					String msg = reader.readLine();
					if(msg.equals("!exit"))
					{
						broadcast(name+" Left");
						System.out.println(name+" Left");
						clients.remove(this);
						socket.close();
						break;
							
					}
					broadcast(name+" - "+msg);
				}
			}
			catch(Exception e)
			{
					e.printStackTrace();
			}
			
		};
		new Thread(r1).start();
	}
	
	
	public void broadcast(String msg)
	{
		for(ClientHandler client : clients)
		{
			client.writer.println(msg);
		}
	}
	
}
