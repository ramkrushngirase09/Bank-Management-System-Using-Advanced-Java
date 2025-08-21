package com.ram.services;

import java.io.IOException;
import java.sql.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dbconnection.ConnectionDb;

/**
 * Servlet implementation class DeleteAccount
 */
public class DeleteAccount extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DeleteAccount() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
		
		try{
			int accNo = Integer.parseInt(request.getParameter("accNo"));
			
			Connection con = ConnectionDb.getConnect();

			PreparedStatement ps = con.prepareStatement("select * from accounts where accNo = ?");
			ps.setInt(1,  accNo);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()){
				PreparedStatement ps1 = con.prepareStatement("Delete from accounts where accNo = ?");
				ps1.setInt(1, accNo);
				
				int i= ps1.executeUpdate();
				
				if(i > 0){
					System.out.println("Account Deleted Successfully...");
					response.sendRedirect("dashboard.html");
				}
				else{
					System.out.println("Failed to Delete account...");
					response.sendRedirect("error.html");
				}
			}
			else{
				System.out.println("Account Number Not Exist...");	
				response.sendRedirect("accNotExist.html");
			}
		}
		catch(Exception e){
			e.printStackTrace();
		}
	}

}
