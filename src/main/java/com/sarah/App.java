package com.sarah;
import com.sarah.training.model.Utente;

public class App 
{
    public static void main( String[] args )
    {
        Utente u1 = new Utente("Sarah", "sarah@gmail.com", "1234", "ADMIN");
        System.out.println(u1);

        System.out.println("Password corretta? " + u1.verificaPassword("1234"));

        u1.disattivaUtente();
        System.out.println(u1);
    }
}
