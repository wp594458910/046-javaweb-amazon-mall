package com.yamxun.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.yamxun.utils.SQLUtil;
import com.yamxun.utils.StringUtil;

public class Comment {
	
	public void allComment(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		List<String[]> allComments = new ArrayList<>();
		List<String[]> categoryInfos = SQLUtil.allCategory();
		List<String[]> categoryInfo = new ArrayList<>();
		List<String[]> categoryInfo2 = new ArrayList<>();
		if (categoryInfos!=null && categoryInfos.size()>0) {
			for(int i = 0;i <categoryInfos.size();i++) {
				if (StringUtil.isBlank(categoryInfos.get(i)[2])) {
					categoryInfo.add(categoryInfos.get(i));
				}else {
					categoryInfo2.add(categoryInfos.get(i));
				}
			}
		}
		allComments = SQLUtil.getAllComment();
		request.setAttribute("categoryInfo", categoryInfo);
		request.setAttribute("categoryInfo2", categoryInfo2);
		request.setAttribute("allComments", allComments);
		request.getRequestDispatcher("/guestbook.jsp").forward(request, response);
	}
	
	public void addComment(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
		String guestContent = request.getParameter("guestContent");
		String[] user = (String[]) request.getSession().getAttribute("user");
		String userName = user[1];
		List<String[]> allComments = new ArrayList<>();
		List<String[]> categoryInfos = SQLUtil.allCategory();
		List<String[]> categoryInfo = new ArrayList<>();
		List<String[]> categoryInfo2 = new ArrayList<>();
		if (categoryInfos!=null && categoryInfos.size()>0) {
			for(int i = 0;i <categoryInfos.size();i++) {
				if (StringUtil.isBlank(categoryInfos.get(i)[2])) {
					categoryInfo.add(categoryInfos.get(i));
				}else {
					categoryInfo2.add(categoryInfos.get(i));
				}
			}
		}
		SQLUtil.addComment(guestContent, userName);
		allComments = SQLUtil.getAllComment();
		request.setAttribute("categoryInfo", categoryInfo);
		request.setAttribute("categoryInfo2", categoryInfo2);
		request.setAttribute("allComments", allComments);
		request.getRequestDispatcher("/guestbook.jsp").forward(request, response);
		
	}
}
