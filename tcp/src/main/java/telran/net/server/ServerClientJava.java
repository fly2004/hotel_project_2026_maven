package telran.net.server;

import java.io.EOFException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

import telran.net.protocol.*;
import static telran.net.protocol.TCPResponseCode.*;


public class ServerClientJava implements Runnable {

	private ObjectOutputStream outPut;
	private ObjectInputStream input;
	private Socket socket;
	private ProtocolJava protocol;

	public ServerClientJava(Socket socket, ProtocolJava protocol) {
		super();
		this.socket = socket;
		this.protocol = protocol;
	}

	@Override
	public void run() {
		try(Socket s=this.socket;
				ObjectOutputStream outPut = new ObjectOutputStream(s.getOutputStream());
						ObjectInputStream inPut = new ObjectInputStream(s.getInputStream());){
			outPut.flush();
			while (true) {
				Object obj = inPut.readObject();
				ResponseJava response;
				if( !(obj instanceof RequestJava request)) {
					response = new ResponseJava(WRONG_REQUEST, null);
				}else {
					
					try {
						response = protocol.getResponse(request);
						if(response==null) {
							response = new ResponseJava(UNKNOWN, null);
						}
					} catch (Exception e) {
						response = new ResponseJava(WRONG_REQUEST, null);
					}
				}
				outPut.writeObject(response);
				outPut.flush();
			}
			
			
		}catch (EOFException e) {
			System.out.println("client closed connection");
		}catch (Exception e) {
			System.out.println("Error "+ e.getMessage());
		}

	}

}
