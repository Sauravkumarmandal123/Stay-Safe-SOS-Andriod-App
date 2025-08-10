package com.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.Dao.DBConnection;

/**
 * Servlet implementation class GTrapdoor
 */
@WebServlet("/GTrapdoor")
public class GTrapdoor extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GTrapdoor() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		PrintWriter pw=response.getWriter();
		HttpSession session=request.getSession();
		/*String uid=(String)session.getAttribute("email");*/
		String uid=request.getParameter("email");
		String sk = com.Dao.PortNumber.getSk();
		String mk = com.Dao.PortNumber.getMk();
		/*String trapdoorkey=DBConnection.getkey(fid);*/
		System.out.println("kkkkkkkkk"+uid);
		Connection con=DBConnection.connect();
		/*
		try {
			Statement st=con.createStatement();
			int i=st.executeUpdate("insert into keygen values('"+sk+"','"+mk+"','"+uid+"') ");
			response.sendRedirect("Setup1.jsp");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}*/
	try {
		String	sql = "select * from keygen where uid='" + uid + "' ";
			if (DBConnection.getData(sql) == true) {
				pw.println("<script type=\"text/javascript\">");
				pw.println("alert('Already sk and mk Keys Generated Successfully');");
				pw.println("window.location='Setup1.jsp';</script>");
			}else {
			Statement st=con.createStatement();
			int i=st.executeUpdate("insert into keygen values('"+sk+"','"+mk+"','"+uid+"') ");
			 pw.println("<script type=\"text/javascript\">");
			 pw.println("alert('sk and mk Keys For Data User("+uid+") are Generated Successfully');");
			 pw.println("location='Setup1.jsp';");
			 pw.println("</script>");
			} }catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	}
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

}
