package com.servlets;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

import com.beans.UploadBean;
import com.sun.org.apache.xpath.internal.compiler.Keywords;
import com.utils.MacEncryption;
import com.utils.Sha1Hex;
@MultipartConfig(maxFileSize = 16177215)
/**
 * Servlet implementation class Upload
 */
@WebServlet("/Upload")
public class Upload extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Upload() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		PrintWriter pw=response.getWriter();
		HttpSession session=request.getSession();
		String uid=(String)session.getAttribute("email");
		String filename=request.getParameter("filename");
		String filekeywords=request.getParameter("filekeywords");
		String hash=Sha1Hex.makeSHA1Hash(uid+filename);
		//String fid = request.getParameter("fid");
		String label = request.getParameter("branch")+ request.getParameter("op")+request.getParameter("depart");
		Part img = request.getPart("photo");
		InputStream photo = null, photo1 = null;
		
		
		if(img != null){
			photo = img.getInputStream();
			photo1 = img.getInputStream();
		}
		String content = img.getContentType();
		String key = com.Dao.PortNumber.getKeys();
		String encdata = null;
		try {
			encdata = MacEncryption.getMacenc(filekeywords, key);
			System.out.println("mmmmmmmmmmmmmmmmmm"+encdata);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		String text = "";
		int j = 0;
		while((j=photo.read())!=-1) {
			text = text + (char) j;
		}
		String enc = com.Dao.Test.encryption(text, key);
		//System.out.println(enc);
		
		UploadBean u = new UploadBean();
		/*u.setFid(fid);*/
		u.setEmail(uid);
		u.setFilename(filename);
		u.setFilekeyword(filekeywords);
		u.setPhoto1(photo1);
		u.setLabel(label);
		u.setEnc(enc);
		u.setContent(content);
		u.setTkey(key);
		u.setHashCode(hash);
		u.setMACenc(encdata);
		String sql = "insert into upload values(0,?,?,?,?,?,?,?,?,?,?)";
		int i = com.Dao.DBConnection.Upload(sql, u);
		if(i > 0){
			pw.println("<script type=\"text/javascript\">");
			pw.println("alert('File Uploaded Sucessfully...');");
			pw.println("window.location='Upload.jsp';</script>");
		}else{
			pw.println("<script type=\"text/javascript\">");
			pw.println("alert('File not Uploaded');");
			pw.println("window.location='Upload.jsp';</script>");
		}
	}

}
