<%@page import="com.dbconnection.ConnectionDb"%>
<%@page import="java.sql.*"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
  <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
  <title>View Specific Account</title>
</head>
<body style="margin:0; padding:0; font-family:'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color:#e6eef4; display:flex; justify-content:center; align-items:flex-start; min-height:100vh; padding-top:40px;">

  <div style="background:#fff; padding:30px 40px; border-radius:12px; box-shadow:0 10px 25px rgba(0,0,0,0.1); width:90%; max-width:800px;">

    <h1 style="text-align:center; color:#2c3e50; margin-bottom:30px;">View Specific Account</h1>

    <form action="viewSpecificAccount.jsp" method="get" style="text-align:center; margin-bottom:30px;">
      <input type="text" name="accNo" placeholder="Enter account number here"
             style="width:80%; max-width:400px; padding:12px; border:1px solid #ccc; border-radius:6px; font-size:14px; transition:box-shadow 0.3s;"
             onfocus="this.style.boxShadow='0 0 8px rgba(52, 152, 219, 0.6)'"
             onblur="this.style.boxShadow='none'">
      <br><br>
      <input type="submit" value="Search"
             style="padding:10px 20px; background-color:#2980b9; color:white; border:none; border-radius:6px; font-size:14px; font-weight:bold; cursor:pointer; transition:background 0.3s;"
             onmouseover="this.style.backgroundColor='#1f6391'"
             onmouseout="this.style.backgroundColor='#2980b9'">
    </form>

    <%
      try {
        String acno = request.getParameter("accNo");
        if (acno != null) {
          Connection con = ConnectionDb.getConnect();
          PreparedStatement ps = con.prepareStatement("select * from accounts where accNo = ?");
          ps.setInt(1, Integer.parseInt(acno));
          ResultSet rs = ps.executeQuery();

          if (!rs.isBeforeFirst()) {
            
            response.sendRedirect("accNotExist.html");
            return;
          }
    %>

    <table style="width:100%; border-collapse:collapse; font-size:16px;">
      <tr style="background-color:#2980b9; color:white;">
        <th style="padding:12px; border:1px solid #ddd;">Account No.</th>
        <th style="padding:12px; border:1px solid #ddd;">Name</th>
        <th style="padding:12px; border:1px solid #ddd;">Balance</th>
      </tr>

      <%
          while (rs.next()) {
      %>
      <tr style="background-color:#f9f9f9; text-align:center;">
        <td style="padding:12px; border:1px solid #ddd;"><%=rs.getInt(1)%></td>
        <td style="padding:12px; border:1px solid #ddd;"><%=rs.getString(2)%></td>
        <td style="padding:12px; border:1px solid #ddd;"><%=rs.getDouble(3)%></td>
      </tr>
      <%
          }
        }
      } catch (Exception e) {
        e.printStackTrace();
      }
      %>
    </table>

    <div style="text-align:center; margin-top:30px;">
      <a href="dashboard.html"
         style="display:inline-block; padding:10px 20px; background-color:#3498db; color:white; text-decoration:none; border-radius:6px; font-weight:bold; font-size:14px;">
         Go to Dashboard
      </a>
    </div>

  </div>

</body>
</html>
