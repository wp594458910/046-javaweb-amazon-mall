package com.yamxun.mainServlet;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.yamxun.utils.StringUtil;

@WebServlet("/main.do")
public class MainServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
		doPost(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
		HttpSession session = request.getSession();
		
		String methodName = request.getParameter("methodName");
//		String packageName = request.getParameter("packageName");
//		response.sendRedirect("login.jsp");
//		if (StringUtil.isBlank(packageName) && !packageName.equals("Login")) {
//			if (session.getAttribute("user") == null) {
//				response.sendRedirect("login.jsp");
////				request.getRequestDispatcher("login.jsp").forward(request, response);
//			}
//		}
		if (!StringUtil.isBlank(methodName)) {
			if (methodName.equals("loginOut")) {
				session.removeAttribute("user");
				session.invalidate();
				response.sendRedirect("login.jsp");
//				request.getRequestDispatcher("login.jsp").forward(request, response);
			}else {
				try {
					Class<?> clazz = Class.forName("com.yamxun.controller." + request.getParameter("packageName"));
					Method method = clazz.getMethod(request.getParameter("methodName"), HttpServletRequest.class,HttpServletResponse.class);
					method.invoke(clazz.newInstance(), request, response);
				} catch (ClassNotFoundException e) {
					e.printStackTrace();
				} catch (NoSuchMethodException e) {
					e.printStackTrace();
				} catch (SecurityException e) {
					e.printStackTrace();
				} catch (IllegalAccessException e) {
					e.printStackTrace();
				} catch (IllegalArgumentException e) {
					e.printStackTrace();
				} catch (InvocationTargetException e) {
					e.printStackTrace();
				} catch (InstantiationException e) {
					e.printStackTrace();
				}
			}
		}
	}
}
