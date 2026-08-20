package com.yamxun.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.yamxun.utils.SQLUtil;
import com.yamxun.utils.StringUtil;

public class Login {

	public void CheckCode(HttpServletRequest request, HttpServletResponse response) throws SQLException {
		HttpSession session = request.getSession();
		String validateCode = (String) session.getAttribute("validateCode");
		String veryCode = request.getParameter("veryCode");
		if (validateCode.equals(veryCode)) {
//			session.removeAttribute("validateCode");
			try {
				PrintWriter writer = response.getWriter();
				writer.println(1);
				writer.flush();
				writer.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

	public void login(HttpServletRequest request, HttpServletResponse response)throws SQLException, ServletException, IOException {
		String name = request.getParameter("userName");
		String password = request.getParameter("passWord");
		HttpSession session = request.getSession();
		if (!StringUtil.isBlank(name) && !StringUtil.isBlank(password)) {
			List<String[]> users = SQLUtil.Login(name, password);
			String[] user = null;
			if (users!=null && users.size()>0) {
				user = SQLUtil.Login(name, password).get(0);
			}
			if (user != null && user.length != 0) {
				if (user[9].equals("0")) {
					request.setAttribute("message", "该用户已经被禁用");
					response.sendRedirect("/login.jsp");
//					request.getRequestDispatcher("/login.jsp").forward(request, response);
				}else {
					session.setAttribute("user", user);
					request.getRequestDispatcher("/main.do?packageName=Product&&methodName=getAllCategory").forward(request, response);
				}
			} else {
				request.setAttribute("message", "账号或密码错误");
				request.getRequestDispatcher("/login.jsp").forward(request, response);
			}
		}
	}
}
