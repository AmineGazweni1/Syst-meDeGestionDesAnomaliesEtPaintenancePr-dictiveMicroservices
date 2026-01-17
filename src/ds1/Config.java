package ds1;

import javax.swing.*;

public class Config {
    public static String nomDriver = "com.mysql.cj.jdbc.Driver";
    public static String URL = "jdbc:mysql://127.0.0.1:3306/ds1";
    public static String username = "root";
    public static String password = "";

    public static void main(String[] args) {
        try {
            Class.forName(nomDriver);
            System.out.println("connect");
        } catch (ClassNotFoundException e) {
            System.out.println("erreur");
        }
    }

}


