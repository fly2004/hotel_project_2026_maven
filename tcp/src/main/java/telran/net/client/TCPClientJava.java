package telran.net.client;

import java.io.Closeable;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.Socket;
import java.net.UnknownHostException;

import telran.net.protocol.*;
import static telran.net.protocol.TCPResponseCode.*;

public class TCPClientJava implements Closeable {
	protected ObjectOutputStream outPut;
	protected ObjectInputStream inPut;
	protected Socket socket;

	public TCPClientJava(String hostName, int port) throws Exception {
		super();
		this.socket = new Socket(hostName, port);
		this.outPut = new ObjectOutputStream(socket.getOutputStream());
		this.outPut.flush();
		this.inPut = new ObjectInputStream(socket.getInputStream());

	}

	@Override
	public void close() throws IOException {
		socket.close();

	}

	@SuppressWarnings("unchecked")
	protected <T> T sendRequest(String requestType, Serializable requestData) {
		try {
			RequestJava request = new RequestJava(requestType, requestData);
			outPut.writeObject(request);
			ResponseJava response = (ResponseJava) inPut.readObject();
			if (response.code != OK)
				throw new Exception(response.code.toString());
			return (T) response.responseData;
		} catch (Exception e) {
			throw new RuntimeException(e.getMessage());
		}
	}

}
