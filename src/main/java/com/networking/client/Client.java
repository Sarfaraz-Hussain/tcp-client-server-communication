package com.networking.client;
import java.io.*;
import java.net.*;
public class Client {
    public static void main(String[] args) throws IOException{
        // I want to send the data(bytes) to server
        // I need server ip and the port on which the server is listening the TCP connections
        Socket socket = new Socket("192.168.1.3", 8082);
        System.out.println("connected to the server");
        // I need to write the message bytes to this port on localhost
        String message = "";
        OutputStream os = socket.getOutputStream();
        os.write(message.getBytes());
        os.flush();
        socket.close();
    }
}
