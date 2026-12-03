/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package mypkg;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.Connection;

/**
 *
 * @author parvej
 */
public class RegisterServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
           
            String em=request.getParameter("email");
            String pass=request.getParameter("password");
            String fn=request.getParameter("firstname");
            String ln=request.getParameter("lastname");
            String dob=request.getParameter("dob");
            
            try{
                DAOClass dao=new DAOClass();
                String driver="com.mysql.cj.jdbc.Driver";
                Connection con=dao.forConnection(driver);
                
                /*Statement st=dao.toConnect(driver);
                String query1="INSERT INTO login_table1(email,password,status)VALUES('"+em+"','"+pass+"',1)";
                dao.toInsert(st, query1);
                String query2="SELECT uid FROM user_table1 ORDER BY uid DESC LIMIT 1";
                ResultSet rs=st.executeQuery(query2);
                if(!rs.next()){
                    String query3="INSERT INTO user_table1(uid,first_name,last_name,dob,email)VALUES(1,'"+fn+"','"+ln+"','"+dob+"','"+em+"')";
                    dao.toInsert(st, query3);
                }else{
                    int id=rs.getInt("uid")+1;
                    String query="INSERT INTO user_table1(uid,first_name,last_name,dob,email)VALUES('"+id+"','"+fn+"','"+ln+"','"+dob+"','"+em+"')";
                    dao.toInsert(st, query);
                }    */
                
                
                dao.registerUser(con, em, pass, fn, ln, dob);
                out.println("<h1>Registration Successfully!</h1>");
                   
            }catch(SQLException | ClassNotFoundException e){
                out.println(e.getMessage());
            }
            
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
