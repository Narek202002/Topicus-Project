package topicus5.somtoday.service;

import java.math.BigInteger;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.*;


public class ServiceLogin extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public void doGet(HttpServletRequest request,
                      HttpServletResponse response)
            throws ServletException, IOException {

        String pswd = request.getParameter("pswd");


    }
}
