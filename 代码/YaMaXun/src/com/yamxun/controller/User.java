package com.yamxun.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.yamxun.utils.SQLUtil;

public class User {
	
	public void retrievePassword(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
		String userName = request.getParameter("userName");
		String email = request.getParameter("email");
		
		List<String[]> user = SQLUtil.getUserByName(userName, email); 
		if (user!=null && user.size()>0) {
			SQLUtil.updatePassword(user.get(0)[0]);
			request.getRequestDispatcher("/retrieve_result.jsp").forward(request, response);
		}else {
			request.setAttribute("message", "用户名或邮箱输入错误");
			request.getRequestDispatcher("/retrieve_password.jsp").forward(request, response);
		}
	}
	
	public void regist(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String userName = request.getParameter("userName");
		String passWord = request.getParameter("passWord");
		String sex = request.getParameter("sex");
		String birthday = request.getParameter("birthday");
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		ParsePosition pos = new ParsePosition(0);
		Date strtodate = formatter.parse(birthday, pos);
		String identity = request.getParameter("identity");
		String email = request.getParameter("email");
		String mobile = request.getParameter("mobile");
		String address = request.getParameter("address");
		if (SQLUtil.addUser(userName, passWord, sex, strtodate, identity, email, mobile, address)) {
			request.getRequestDispatcher("/reg_result.jsp").forward(request, response);
		}
		
	}
}
