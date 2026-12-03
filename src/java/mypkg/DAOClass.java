/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypkg;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.CallableStatement;

/**
 *
 * @author parvej
 */
public class DAOClass {
    public Statement toConnect(String driver)throws ClassNotFoundException,SQLException{
        String url="jdbc:mysql://localhost:3306/mydb?useSSL=false&publicKeyRetrieval=true";
        String uname="root";
        String pass="Parvej@@786";
        Class.forName(driver);
        Connection con=DriverManager.getConnection(url,uname,pass);
        Statement st=con.createStatement();
        return st;
    }
    public Connection forConnection(String driver) throws ClassNotFoundException, SQLException {
        String url="jdbc:mysql://localhost:3306/mydb?useSSL=false&publicKeyRetrieval=true";
        String uname="root";
        String pass="Parvej@@786";
        Class.forName(driver);
        Connection con=DriverManager.getConnection(url, uname, pass);
        return con;
    }
    public boolean registerUser(Connection con,String email,String password,String fn,String ln,String dob)throws SQLException{
        CallableStatement cs=con.prepareCall("{call register_user(?,?,?,?,?)}");
        cs.setString(1,email);
        cs.setString(2,password);
        cs.setString(3,fn);
        cs.setString(4,ln);
        cs.setString(5,dob);
        return cs.execute();
    }
    public boolean toInsert(Statement st,String query)throws SQLException{
        return st.execute(query);
    }
    public ResultSet toFetch(Statement st,String query)throws SQLException{
        return st.executeQuery(query);
    }
}
