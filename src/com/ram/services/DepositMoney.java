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
 * Servlet implementation class DepositMoney
 */
public class DepositMoney extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DepositMoney() {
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
			double damount = Double.parseDouble(request.getParameter("damount"));
			
			if(damount > 0){
				Connection con = ConnectionDb.getConnect();
				PreparedStatement ps1 = con.prepareStatement("select * from accounts where accNo = ?");
				ps1.setInt(1, accNo);
				ResultSet rs1 = ps1.executeQuery();
				
				if(rs1.next()){
					
					double balance = rs1.getDouble(3) + damount;
					
					PreparedStatement ps2 = con.prepareStatement("update accounts set balance=? where accNo=?");
					ps2.setDouble(1, balance);
					ps2.setInt(2, accNo);
					
					int i = ps2.executeUpdate();
					if(i>0){
						System.out.println("Deposit Successfully...");
						response.sendRedirect("viewAll.jsp");
					}
					else{
						System.out.println("Failed to Deposit...");
						response.sendRedirect("error.html");
					}
				}
				else{
					System.err.println("Account not found...");
					response.sendRedirect("accNotExist.html");
				}
			}
			else{
				System.out.println("Enter ammount above 0");
				response.sendRedirect("error.html");
			}
		}
		
		catch(Exception e){
			e.printStackTrace();
		}
	}

}
