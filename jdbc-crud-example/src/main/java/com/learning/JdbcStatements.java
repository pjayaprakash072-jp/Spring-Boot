
// Search all methods reated to it.

package com.learning;
import java.sql.*;

public record JdbcStatements() {
  public static void main(String[] args) {
    
    String url = "jdbc:mysql://localhost:3306/";
    String database = "college";

    String username = "javauser";
    String password = "java@123";

     try {

      // 1. Connect to MySQL server.
      Connection con = DriverManager.getConnection(url, username, password);

      // 2. Create Statement object.
      Statement stmt = con.createStatement();

      // 3. Create database 

      stmt.executeUpdate(
        "CREATE DATABASE IF NOT EXISTS "+ database
      );

      System.out.println("Database created!");

      // 4. Connect to the creared database.
      con.close();

      con = DriverManager.getConnection(
        url+database, username, password
      );

      stmt = con.createStatement();

      // 5. Create table
      String createTable = "CREATE TABLE IF NOT EXISTS students(id INt PRIMARY KEY,name VARCHAR(100),age INT)";

      stmt.executeUpdate(createTable);
      System.out.println("Table created!");

        // 6. CRUD OPERATIONS
        // 6.1 CREATE - INSERT
        stmt.executeUpdate("DELETE FROM students WHERE id = 1"); // Remove previous test record.
        String insertQuery = "INSERT INTO students(id,name,age) VALUES(1,'jp',22)";
        int inserted = stmt.executeUpdate(insertQuery);

        System.out.println("\nInserted recores: " + inserted);


        // 6.2 READ -SELECT
        String selecQuery  = "SELECT * FROM students";
        ResultSet rs = stmt.executeQuery(selecQuery);
        while(rs.next()){
          System.out.println("ID :" + rs.getInt("id"));
          System.out.println("Name :" + rs.getString("name"));
          System.out.println("Age :" + rs.getInt("age"));
        }
        rs.close();
        
        // 6.3 UPDATE - MODIFY
        
        String updateQuery = "UPDATE students SET age = 40 WHERE id = 1";
        int updated = stmt.executeUpdate(updateQuery);
        
        System.out.println("\nUpdated records:" + updated);
        String selectUpdatedQuery  = "SELECT * FROM students";
        rs = stmt.executeQuery(selectUpdatedQuery);
        while(rs.next()){
          System.out.println("ID :" + rs.getInt("id"));
          System.out.println("Name :" + rs.getString("name"));
          System.out.println("Age :" + rs.getInt("age"));
        }
        rs.close();
        
        // 6.4 DELETE 
        String deleteQuery = "DELETE FROM students where id = 1";
        int deleted = stmt.executeUpdate(deleteQuery);
        System.out.println("\nDeleted records: "+ deleted);
        // verifying
        System.out.println("FINAL RECORDS");
        
        rs = stmt.executeQuery("SELECT * FROM students");
        
        if(!rs.isBeforeFirst()){
          System.out.println("No records found!");
        }
        while(rs.next()){
          System.out.println("ID :" + rs.getInt("id"));
          System.out.println("Name :" + rs.getString("name"));
          System.out.println("Age :" + rs.getInt("age"));
        }
        rs.close();
        stmt.close();
        con.close();
        System.out.println("\nDatabase connection closed!");
        
      } catch (Exception e) {
        System.out.println("Error :" + e.getMessage());
        e.printStackTrace();
      }
    }
  }
  