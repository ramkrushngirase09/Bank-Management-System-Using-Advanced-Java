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
 * Servlet implementation class WithdrawMoney
 */
public class WithdrawMoney extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public WithdrawMoney() {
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
			double wamount = Double.parseDouble(request.getParameter("wamount"));
			
			Connection con = ConnectionDb.getConnect();
			PreparedStatement ps1 = con.prepareStatement("select * from accounts where accNo = ?");
			ps1.setInt(1, accNo);
			ResultSet rs1 = ps1.executeQuery();
			
			
				
			if (rs1.next()) {
                double currentBalance = rs1.getDouble("balance");
                

                if (wamount <= currentBalance) {
                    double newBalance = currentBalance - wamount;

                    PreparedStatement ps2 = con.prepareStatement("UPDATE accounts SET balance=? WHERE accNo=?");
                    ps2.setDouble(1, newBalance);
                    ps2.setInt(2, accNo);

                    int i = ps2.executeUpdate();
                    if (i > 0) {
                        response.getWriter().println("Withdraw Successful. New balance: " + newBalance);
                        response.sendRedirect("viewAll.jsp");
                    } else {
                        response.getWriter().println("Failed to withdraw.");
                        response.sendRedirect("error.html");
                    }
                } else {
                    response.getWriter().println("Insufficient Funds.");
                    response.sendRedirect("insFund.html");
                }
            } else {
                response.getWriter().println("Account not found.");
                response.sendRedirect("accNotExist.html");
            }

		}
		
		catch(Exception e){
			e.printStackTrace();
		}
	}

}
