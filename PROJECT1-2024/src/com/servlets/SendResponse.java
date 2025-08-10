package com.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.Dao.DBConnection;

/**
 * Servlet implementation class SendResponse
 */
@WebServlet("/SendResponse")
public class SendResponse extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SendResponse() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		PrintWriter pw=response.getWriter();
		String rid=request.getParameter("rid");
		String fid=request.getParameter("fid");
		String uid=(String)request.getSession().getAttribute("email");
		String key=DBConnection.getkey(fid);
		Connection con=DBConnection.connect();
		try {
			Statement st=con.createStatement();
			int i=st.executeUpdate("insert into response values('"+rid+"','"+uid+"','"+fid+"','"+key+"')");
			 pw.println("<script type=\"text/javascript\">");
			 pw.println("alert('DKey Sent Successfully...');");
			 pw.println("location='Request.jsp';");
			 pw.println("</script>");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			 pw.println("<script type=\"text/javascript\">");
			 pw.println("alert('Already Sent ...');");
			 pw.println("location='Request.jsp';");
			 pw.println("</script>");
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
