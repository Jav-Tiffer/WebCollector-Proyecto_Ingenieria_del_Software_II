/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.cci.WebCollector.servicio;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author jguzm
 */
public class Servicio {
    
    private Connection conectar = null;
    private static String url = "jdbc:mysql://localhost:3306/bd_webcollector?serverTimezone=UTC&zeroDateTimeBehavior=convertToNull"; //Conecto la BD (Conexion CASA)
    private String usuario = "root"; //Le doy el usuario de acceso
    private String password = "root";//Le doy la contraseña de acceso

    public Connection tryConexion() throws SQLException, ClassNotFoundException { //Si al metodo le pono el throws nos ahorra a nosotros el try-catch y si falla el solo manda la excepcion
        Class.forName("com.mysql.jdbc.Driver");
        conectar = DriverManager.getConnection(url, usuario, password); //Inicia la conexion con la BD
        System.out.println("Conexión Exitosa " + conectar);
        return conectar;
    }

    public Connection getConnection() throws ClassNotFoundException {

        if (conectar == null) {
            try {
                tryConexion();
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
            return conectar;
        } else {
            return conectar;
        }

    }
    
}
