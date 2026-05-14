package chat_app;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientCode
{
	Socket socket;
	BufferedReader reader;
	BufferedReader in;
	PrintWriter writer;
	String name;
	public ClientCode()
	{
		try
		{
			System.out.println("Client Starts");
			in = new BufferedReader(new InputStreamReader(System.in));
			System.out.print("Enter Username - ");
			name = in.readLine();
			socket = new Socket("localhost",4800);
			
			reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			
			writer = new PrintWriter(socket.getOutputStream(),true);
			writer.println(name);
			
			StartReading();
			StartWriting();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public ClientCode(int x)
	{
		try
		{
		in = new BufferedReader(new InputStreamReader(System.in));
		
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
	public void StartReading()
	{
		Runnable r1=()->{
			try
			{
				while(true)
				{
					String msg = reader.readLine();
					if(msg==null)
					{
						System.out.println("Connection Closed!");
						break;
					}
					System.out.println(msg);
				}
			}
			catch(Exception e)
			{
				System.out.println(e);
				
			}
		};
		new Thread(r1).start();
	}
	
	public void StartWriting()
	{
		Runnable r2=()->{
			try
			{
				while(true)
				{
					String response = in.readLine();
					writer.println(response);
				}
			}
			catch(Exception e)
			{
				System.out.println(e);
			}
		};
		new Thread(r2).start();
	}
	public static void main(String args[])
	{
		new ClientCode();
	}
}