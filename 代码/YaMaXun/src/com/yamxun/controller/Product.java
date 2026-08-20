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

public class Product {

	public void getAllCategory(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
		List<String[]> categoryInfos = SQLUtil.allCategory();
		List<String[]> categoryInfo = new ArrayList<>();
		List<String[]> categoryInfo2 = new ArrayList<>();
		List<String[]> products = new ArrayList<>();
		List<String[]> news = new ArrayList<>();
		String cateId = request.getParameter("cateId");
		String qname = request.getParameter("qname");
		if (categoryInfos!=null && categoryInfos.size()>0) {
			for(int i = 0;i <categoryInfos.size();i++) {
				if (StringUtil.isBlank(categoryInfos.get(i)[2])) {
					categoryInfo.add(categoryInfos.get(i));
				}else {
					categoryInfo2.add(categoryInfos.get(i));
				}
			}
		}
		if (StringUtil.isBlank(cateId)) {
			products = SQLUtil.getAllProduct(qname);
		}else {
			products = SQLUtil.getThisCProduct(cateId);
		}
		news = SQLUtil.getFiveNews();
		request.setAttribute("cateId", cateId);
		request.setAttribute("news", news);
		request.setAttribute("products", products);
		request.setAttribute("categoryInfo", categoryInfo);
		request.setAttribute("categoryInfo2", categoryInfo2);
		request.getRequestDispatcher("/index.jsp").forward(request, response);
	}
	
	public void viewP(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
		String pId = request.getParameter("pId");
		List<String[]> thisP = new ArrayList<>();
		List<String[]> thisPP = new ArrayList<>();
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
		String[] space = new String[4];
		thisP = SQLUtil.getProductById(pId);
		//获取上级信息
		thisPP = SQLUtil.getPP(thisP.get(0)[5]);
		space[0] = thisPP.get(0)[0];
		space[1] = thisPP.get(0)[1];
		space[2] = thisP.get(0)[0];
		space[3] = thisP.get(0)[1];
		request.setAttribute("space", space);
		request.setAttribute("thisP", thisP.get(0));
		request.setAttribute("categoryInfo", categoryInfo);
		request.setAttribute("categoryInfo2", categoryInfo2);
		request.getRequestDispatcher("/product_view.jsp").forward(request, response);
	}
	
	public void addToCar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String pid = request.getParameter("pid");
		String count = request.getParameter("count");
		String[] user = (String[]) request.getSession().getAttribute("user");
		String userId = user[0];
		SQLUtil.addToCar(userId,pid, count);
	}
	
	public void getAllCard(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
		String[] user = (String[]) request.getSession().getAttribute("user");
		List<String[]> carts = new ArrayList<>();
		carts = SQLUtil.getAllCart(user[0]);
		request.setAttribute("carts", carts);
		request.getRequestDispatcher("/shopping.jsp").forward(request, response);
	}
	
	public void deleteCard(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
		String cId = request.getParameter("cId");
		if (SQLUtil.deleteCById(cId)) {
			String[] user = (String[]) request.getSession().getAttribute("user");
			List<String[]> carts = new ArrayList<>();
			carts = SQLUtil.getAllCart(user[0]);
			request.setAttribute("carts", carts);
			request.getRequestDispatcher("/shopping.jsp").forward(request, response);
		}
			
	}
}
