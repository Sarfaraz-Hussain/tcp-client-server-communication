package com.networking.server;
import java.io.IOException;
import java.net.*;
import java.io.*;
public class Server {
    public static void main(String[] args) throws IOException {
        // I am listening on port 8080 of the machine(server machine in my case it localhost)
        ServerSocket serverSocket = new ServerSocket(8080);
//        System.out.println("Server is listening on port 8080.......");
        // when server receives tcp connection request on port 8080 it needs to accept the connection
        // before reading it
        Socket socket = serverSocket.accept();
//        System.out.println("Client is connected....");
        // Now we can read bytes from this socket(which is the network connection endpoint)
        // We build the stream from socket to read bytes
        InputStream ip = socket.getInputStream();
        byte[] buffer = new byte[1025];
        int readBytes = ip.read(buffer);
        String message = new String(buffer, 0, readBytes);
        System.out.println(message);
        socket.close();
        serverSocket.close();
    }
}
