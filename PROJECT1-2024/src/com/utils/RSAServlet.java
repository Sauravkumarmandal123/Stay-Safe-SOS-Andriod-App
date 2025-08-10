package com.utils;

import java.io.IOException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PublicKey;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class RSAServlet
 */
@WebServlet("/RSAServlet")
public class RSAServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RSAServlet() {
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
		try {
            // Generate key pairs for encryption and decryption
            KeyPair keyPair = generateKeyPair();

            // Retrieve sensitive data from the form
            String sensitiveData = request.getParameter("sensitiveData");

            // Encrypt the sensitive data using the public key
            byte[] encryptedData = encrypt(sensitiveData, keyPair.getPublic());

            // Set the encrypted data in the request attribute
            request.setAttribute("encryptedData", Base64.getEncoder().encodeToString(encryptedData));

            // Set the private key in the session (This is just for illustration purposes, in a real-world scenario,
            // you should not store private keys in the session)
            request.getSession().setAttribute("privateKey", keyPair.getPrivate());

            // Forward the request to the JSP page
            request.getRequestDispatcher("SResult.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            // Handle exceptions appropriately
        }
    }

    // Generate key pair
    private KeyPair generateKeyPair() throws Exception {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(2048);
        return keyPairGenerator.generateKeyPair();
    }

    // Encrypt data
    private byte[] encrypt(String data, PublicKey publicKey) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
        return cipher.doFinal(data.getBytes());
    }
}