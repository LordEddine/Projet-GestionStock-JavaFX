package com.maisonneuve.neonjavafx.util;

import java.sql.*;

public class DatabaseConnection {
    /**
     * jdbc:postgresql:///?user=&password=&&channelBinding=require
     */

    private static final String HOST = "ep-weathered-forest-ahf9aqzn-pooler.c-3.us-east-1.aws.neon.tech";
    private static final String DATABASE = "neondb";
    private static final String USER = "neondb_owner";
    private static final String PASSWORD = "npg_znJLi0BOhN8b";

    private static final String URL = "jdbc:postgresql://"+HOST+"/"+DATABASE+"?sslmode=require";


    private static Connection connection;


    public static Connection getConnection(){
        try{
            if(connection == null || connection.isClosed()){
                connection = DriverManager.getConnection(URL, USER,PASSWORD);
                System.out.println("Connexion etablie avec succes");
            }
        }catch(SQLException e){
            System.out.println("Erreur de connexion a la base de donnee : "+e.getMessage());
        }
        return connection;
    }

    public static void initDatabase(){
        // On parle de LDD - Language de Definition des donnees
        String createTableProduct = """
                CREATE TABLE IF NOT EXISTS products (
                    id SERIAL PRIMARY KEY,
                    name VARCHAR(100) NOT NULL,
                    price DECIMAL(10,2) NOT NULL,
                    quantity INT DEFAULT 0
               )
               """;

        try (Statement stmt = getConnection().createStatement()){
            stmt.execute(createTableProduct);
            System.out.println("Table Product Cree avec succes");
        }catch(SQLException e){
            System.out.println("Erreur d'execution "+e.getMessage());
        }

    }

}
