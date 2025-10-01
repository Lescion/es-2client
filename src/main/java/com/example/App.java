package com.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public final class App {
    private App() {
    }

    /**
     * Says hello to the world.
     * @param args The arguments of the program.
     * @throws IOException 
     * @throws UnknownHostException 
     */
    public static void main(String[] args) throws UnknownHostException, IOException {
        System.out.println("Hello World!");
        System.out.println("inserisci l'ip del server");
        Scanner myObj = new Scanner(System.in);

        String ip = myObj.nextLine();  
        System.out.println("inserisci la porta del server" );
        int porta = myObj.nextInt(); 

        Socket miosocket = new Socket(ip, porta);

        BufferedReader in = new BufferedReader(new InputStreamReader(miosocket.getInputStream()));
        PrintWriter out = new PrintWriter(miosocket.getOutputStream(), true);
        Scanner scan2 = new Scanner(System.in);

        do{
 
        System.out.println("inserisci la stringa: ");
        
        String stringaDaInviare = scan2.nextLine();
        out.println(stringaDaInviare);

        String stringaclient = in.readLine();
        System.out.println("la stringa ricevuta dal server e' : " + stringaclient);
        }while(out.readLine().equals("!"));  
}
    
}
