package com.ram.services;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dbconnection.ConnectionDb;

/**
 * Servlet implementation class AddNewAccount
 */
public class AddNewAccount extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AddNewAccount() {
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
			String name = request.getParameter("name");
			double balance = Double.parseDouble(request.getParameter("balance"));
			
			Connection con = ConnectionDb.getConnect();

			PreparedStatement ps = con.prepareStatement("select * from accounts where accNo = ?");
			ps.setInt(1,  accNo);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()){
				System.out.println("Account Number Already Present in Bank!");
				response.sendRedirect("userExist.html");
			}
			else{
				PreparedStatement ps1 = con.prepareStatement("Insert into accounts values (?, ?, ?)");
				ps1.setInt(1, accNo);
				ps1.setString(2, name);
				ps1.setDouble(3, balance);
				int i = ps1.executeUpdate();
				
				if(i>0){
					System.out.println(i + " Account Added Successfully Inserted");
					response.sendRedirect("viewAll.jsp");
				}
				else{
					System.out.println("Failed to Insert");
					response.sendRedirect("error.html");
				}
			}	
	
		}
		catch(Exception e){
			e.printStackTrace();
			response.sendRedirect("error.html");
		}			
	}
}
