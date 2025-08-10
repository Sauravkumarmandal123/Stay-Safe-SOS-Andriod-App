package com.servlets;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.Dao.DBConnection;

/**
 * Servlet implementation class Download
 */
@WebServlet("/Download")
public class Download extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Download() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		try {
			String fid=request.getParameter("fid");	
			Connection con=DBConnection.connect();
			Statement st=con.createStatement();
			ResultSet r=st.executeQuery("select * from upload where fid='"+fid+"'");
			
			OutputStream o = response.getOutputStream();
			if(r.next())
			{
				response.setContentType(r.getString(5));
				o.write(r.getBytes(5));
			}
			o.flush();
			o.close();
			}catch (Exception exception){
				exception.printStackTrace();
			}
	}

		/*try {
			String fid=request.getParameter("fid");	
			Connection con=DBConnection.connect();
			Statement st=con.createStatement();
			ResultSet r=st.executeQuery("select * from upload where fid='"+fid+"'");
			
			OutputStream o = response.getOutputStream();
			if(r.next())
			{
				response.setContentType(r.getString(5));
				o.write(r.getBytes(4));
			}
			o.flush();
			o.close();
			}catch (Exception exception){
				exception.printStackTrace();
			}
	}*/
		/*try {
		    String fid = request.getParameter("fid");
		    Connection con = DBConnection.connect();
		    Statement st = con.createStatement();
		    ResultSet r = st.executeQuery("select * from upload where fid='" + fid + "'");
		    
		    OutputStream o = response.getOutputStream();
		    if (r.next()) {
		        // Retrieve the MIME type of the file (for example: application/pdf, image/png, etc.)
		        String mimeType = r.getString(5); // Assuming column 5 contains MIME type
		        byte[] fileData = r.getBytes(4); // Assuming column 4 contains the binary data of the file
		        
		        // Set the content type of the response based on the file MIME type
		        response.setContentType(mimeType);
		        
		        // Set the Content-Disposition header to indicate a file download
		        response.setHeader("Content-Disposition", "attachment; filename=\"file_" + fid + "\"");
		        
		        // Optionally, set the Content-Length header (useful for large files)
		        response.setContentLength(fileData.length);

		        // Write the file data to the response output stream
		        o.write(fileData);
		    }
		    
		    o.flush();
		    o.close();
		} catch (Exception exception) {
		    exception.printStackTrace();
		}
	}*/
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

}
