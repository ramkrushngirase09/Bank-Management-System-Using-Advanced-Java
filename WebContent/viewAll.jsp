<%@page import="com.dbconnection.ConnectionDb"%>
<%@page import="java.sql.*"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
  <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
  <title>All Accounts</title>
  <style>
    body {
      margin: 0;
      padding: 0;
      font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
      background-color: #e6eef4;
      display: flex;
      justify-content: center;
      align-items: center;
      min-height: 100vh;
    }

    .container {
      background: #ffffff;
      padding: 30px 40px;
      border-radius: 16px;
      box-shadow: 0 15px 35px rgba(0, 0, 0, 0.1);
      width: 90%;
      max-width: 850px;
      border: 2px solid #d0dbe5;
    }

    h1 {
      text-align: center;
      color: #2c3e50;
      margin-bottom: 30px;
      border-bottom: 2px solid #3498db;
      padding-bottom: 10px;
    }

    table {
      width: 100%;
      border-collapse: separate;
      border-spacing: 0;
      font-size: 16px;
      box-shadow: 0 0 10px rgba(0, 0, 0, 0.05);
    }

    th, td {
      padding: 14px;
      border: 1px solid #d6dee5;
      text-align: center;
    }

    th {
      background-color: #2980b9;
      color: white;
      font-weight: bold;
    }

    tr:nth-child(even) {
      background-color: #f2f6fa;
    }

    tr:hover {
      background-color: #eaf4fc;
    }

    .btn-delete {
      background-color: #e74c3c;
      color: white;
      padding: 8px 14px;
      border-radius: 6px;
      text-decoration: none;
      font-size: 14px;
      transition: background-color 0.3s ease;
    }

    .btn-delete:hover {
      background-color: #c0392b;
    }

    .btn-dashboard {
      display: inline-block;
      margin-top: 30px;
      padding: 12px 24px;
      background-color: #3498db;
      color: white;
      text-decoration: none;
      border-radius: 8px;
      font-weight: bold;
      font-size: 14px;
      transition: background-color 0.3s ease, transform 0.2s;
    }

    .btn-dashboard:hover {
      background-color: #1f6391;
      transform: scale(1.05);
    }
  </style>
</head>
<body>
  <div class="container">
    <h1>All Account Details</h1>

    <table>
      <tr>
        <th>Account No.</th>
        <th>Name</th>
        <th>Balance</th>
        <th>Action</th>
      </tr>

      <%
        try {
          Connection con = ConnectionDb.getConnect();
          PreparedStatement ps = con.prepareStatement("SELECT * FROM accounts");
          ResultSet rs = ps.executeQuery();

          while (rs.next()) {
      %>
      <tr>
        <td><%= rs.getInt(1) %></td>
        <td><%= rs.getString(2) %></td>
        <td><%= rs.getDouble(3) %></td>
        <td>
          <a href="deleteAccount.html?accNo=<%= rs.getInt(1) %>" class="btn-delete">Delete</a>
        </td>
      </tr>
      <%
          }
        } catch (Exception e) {
          e.printStackTrace();
        }
      %>
    </table>

    <div style="text-align: center;">
      <a href="dashboard.html" class="btn-dashboard">Go to Dashboard</a>
    </div>
  </div>
</body>
</html>
