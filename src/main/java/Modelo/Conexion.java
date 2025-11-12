package Modelo;

import java.sql.*;

public class Conexion {
	   static String login = "root";
	   static String password = "Admin";
	   String url = "jdbc:mysql://localhost:3306/gestionInventario";
	   
	   Connection conn = null;

	   /** Constructor de DbConnection */
	   public Conexion() {
	      try{
	         //obtenemos el driver de para mysql
	         Class.forName("com.mysql.cj.jdbc.Driver");
	         //obtenemos la conexi�n
	         conn = DriverManager.getConnection(url,login,password);

	         if (conn!=null){
	            //System.out.println("Conección a base de datos "+bd+" OK");
	         }
	      }
	      catch(SQLException e){
	         System.out.println(e);
	      }catch(ClassNotFoundException e){
	         System.out.println(e);
	      }catch(Exception e){
	         System.out.println(e);
	      }
	   }
	   /**
	    * Permite retornar la conexión
	    * */
	   public Connection getConnection(){
	      return conn;
	   }
	   /**
	    * Finaliza la conexión con la Base de Datos
	    */
	   public void desconectar(){
	      conn = null;
	   }

	}


