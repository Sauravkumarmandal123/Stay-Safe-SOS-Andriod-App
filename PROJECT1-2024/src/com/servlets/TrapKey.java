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
 * Servlet implementation class TrapKey
 */
@WebServlet("/TrapKey")
public class TrapKey extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TrapKey() {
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
		String uid=(String)session.getAttribute("email");
		String name=(String)session.getAttribute("name");
		//String uid=request.getParameter("email");
		//String name=request.getParameter("name");
		String tk = com.Dao.PortNumber.getTrapdoorKeys();
		System.out.println("kkkkkkkkk"+uid);
		Connection con=DBConnection.connect();
	try {
		String	sql = "select * from trapdoor where uid='" + uid + "' and name='"+name+"'";
		
			if (DBConnection.getData(sql) == true) {
				pw.println("<script type=\"text/javascript\">");
				pw.println("alert('Already Trapdoor Keys Generated ');");
				pw.println("window.location='GenerateTrapdoor.jsp';</script>");
			}else {
			Statement st=con.createStatement();
			int i=st.executeUpdate("insert into trapdoor values('"+name+"','"+uid+"','"+tk+"') ");
			 pw.println("<script type=\"text/javascript\">");
			 pw.println("alert('Trapdoor Keys For Data User("+uid+") are Generated Successfully');");
			 pw.println("location='GenerateTrapdoor.jsp';");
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
