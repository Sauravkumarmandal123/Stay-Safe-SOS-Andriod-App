<%@page import="com.Dao.DBConnection"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
 <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <meta http-equiv="X-UA-Compatible" content="ie=edge" />
    <title>The Town HTML CSS Template</title>
    <link rel="stylesheet" href="fontawesome-5.5/css/all.min.css" />
    <link rel="stylesheet" href="slick/slick.css">
    <link rel="stylesheet" href="slick/slick-theme.css">
    <link rel="stylesheet" href="magnific-popup/magnific-popup.css">
    <link rel="stylesheet" href="css/bootstrap.min.css" />
    <link rel="stylesheet" href="css/templatemo-style.css" />
    <!--
	The Town
	https://templatemo.com/tm-525-the-town
	-->
  </head>
  <body>    
    <!-- Hero section -->
    <section id="hero" class="text-white tm-font-big tm-parallax">
      <!-- Navigation -->
      <nav class="navbar navbar-expand-md tm-navbar" id="tmNav">              
        <div class="container">   
          <div class="tm-next">
              <a href="#hero" class="navbar-brand">Data Mining</a>
          </div>             
          <button class="navbar-toggler" type="button" data-toggle="collapse" data-target="#navbarSupportedContent" aria-controls="navbarSupportedContent" aria-expanded="false" aria-label="Toggle navigation">
            <i class="fas fa-bars navbar-toggler-icon"></i>
          </button>
          <div class="collapse navbar-collapse" id="navbarSupportedContent">
            <ul class="navbar-nav ml-auto">
              <li class="nav-item">
                  <a class="nav-link tm-nav-link" href="KGCHome.jsp">KGC Home</a>
              </li>
              <li class="nav-item">
                  <a class="nav-link tm-nav-link" href="Setup.jsp">Setup</a>
              </li>  
              <li class="nav-item">
                  <a class="nav-link tm-nav-link" href="index.html">Logout</a>
              </li>                    
            </ul>
          </div>        
        </div>
      </nav>
      <br><br>
<center><h3 style="color:black;"><b>User's Request</b></h3><br><br>

<%@ page  import="java.sql.*" import="databaseconnection.*,java.util.*" import="javax.swing.JOptionPane"%>



<%! String name,username,pasword,gen,doj,branch,dept,subdept,eid,cno,adrs;
	int i=0,exp=0;
%>  
<%
if(request.getParameter("key")!=null){
	  out.println("<script>alert('sk is generated Successfully')</script>");
}
%>
<%
try{
Connection con = DBConnection.connect();

Statement st=con.createStatement();
%>
<table cellspacing="20" cellpadding="10"  >
<tr><th width="20%" style="padding-left:180px;color:black;"> <h4> <b>UserName </b></h4></th>
<th width="20%" style="padding-left:180px;color:black"><h4> <b>Attributes </b></h4></th>
<th width="20%" style="padding-left:180px;color:black;"><h4> <b>KeyGen  </b></h4></th></tr>
<tr></tr>
<%
ResultSet r=st.executeQuery("select * from register where status='wait'");
while(r.next()){%>

<tr height="10"></strong></td><td><strong><br><%=r.getString(2)%></td><td><strong><br><%=r.getString(6)%>,<%=r.getString(7)%> ,<br><%=r.getString(8)%>,<%=r.getString(9)%></td>

<td><br><a href="keygen.jsp?id=<%=r.getString(2)%>"><font size="" color="#3366ff">GenerateKeys</font></a></td></tr>
<%}%>
<%}catch(Exception e){e.printStackTrace();}%>
</div >
</table>
</body>
</html>