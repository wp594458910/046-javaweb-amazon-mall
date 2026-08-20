package com.yamxun.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.yamxun.utils.SQLUtil;

public class News {
	
	public void readNews(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
		String nid = request.getParameter("nid");
		List<String[]> thisNew = new ArrayList<>();
		List<String[]> news = new ArrayList<>();
		
		thisNew = SQLUtil.getNewsById(nid);
		news = SQLUtil.getFiveNews();
		
		request.setAttribute("news", news);
		request.setAttribute("thisNew", thisNew.get(0));
		request.getRequestDispatcher("/news_view.jsp").forward(request, response);
	}
}
