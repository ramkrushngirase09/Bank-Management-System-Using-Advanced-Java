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
 * Servlet implementation class TransferMoney
 */
public class TransferMoney extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TransferMoney() {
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
			double tamt = Double.parseDouble(request.getParameter("tamt"));
			
			if(tamt > 0){
				
				Connection con = ConnectionDb.getConnect();
				PreparedStatement ps1 = con.prepareStatement("select * from accounts where accNo = ?");
				ps1.setInt(1, accNo);
				ResultSet rs1 = ps1.executeQuery();
				
				if(rs1.next()){
					double senderBal = rs1.getDouble("balance");
					
					if(senderBal >= tamt){
						int receiverAccNo = Integer.parseInt(request.getParameter("receiverAccNo"));
						
						PreparedStatement ps2 = con.prepareStatement("Select * from accounts where accNo = ?");
						ps2.setInt(1, receiverAccNo);
						ResultSet rs2 = ps2.executeQuery();
						
						if(rs2.next()){
							double updBal = senderBal - tamt;
							
							PreparedStatement ps3 = con.prepareStatement("update accounts set balance=? where accNo=?");
							ps3.setDouble(1, updBal);
							ps3.setInt(2, accNo);
							ps3.executeUpdate();
							
							double recBal = rs2.getDouble("balance");
							double updRecBal = recBal + tamt;
							
							PreparedStatement ps4 = con.prepareStatement("update accounts set balance=? where accNo=?");
							ps3.setDouble(1, updRecBal);
							ps3.setInt(2, receiverAccNo);
							ps3.executeUpdate();
							
							System.out.println("Amount Transfer Successfully...");
							response.sendRedirect("dashboard.html");
						}
						else{
							System.out.println("Failed to Transfer...");
							response.sendRedirect("error.html");
						}
					}
					else{
						System.out.println("Senders Balance is Insufficient...");
						response.sendRedirect("error.html");
					}
				}
				else{
					System.out.println("Senders account not found...");
					response.sendRedirect("error.html");
				}
			}
			else{
				System.out.println("Enter amount greater than 0");
				response.sendRedirect("error.html");
			}
		}
		catch(Exception e){
			e.printStackTrace();
		}
	}

}
