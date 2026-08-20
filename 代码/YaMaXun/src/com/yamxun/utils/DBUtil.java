package com.yamxun.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBUtil {
	// MYSQL数据库加载信息
		private static final String MYSQL_DRIVER = "com.mysql.jdbc.Driver";
		public static  String MYSQL_URL = "jdbc:mysql://localhost:3306/amazon?&amp;useUnicode=true&amp;characterEncoding=UTF8";
		public static  String MYSQL_USERNAME = "root";
		public static  String MYSQL_PASSWORD = "root";
		
		//此处为数据库连接位置
		
		/**
		 * 获取MYSQL数据库连接
		 * 
		 * @return 数据库的连接
		 */
		public static Connection getMYSQLConnection() {

			Connection connection = null;
			try {
				// 自动创建驱动程序的实例且自动调用DriverManager来注册它
				Class.forName(MYSQL_DRIVER);
				connection = DriverManager.getConnection(MYSQL_URL, MYSQL_USERNAME, MYSQL_PASSWORD);
			} catch (ClassNotFoundException e1) {
				e1.printStackTrace();
			} catch (SQLException e) {
				e.printStackTrace();
			}
			return connection;
		}

		/**
		 * 关闭数据库连接,针对有参数的查询情况
		 * 
		 * @param resultSet
		 * @param pStatement
		 * @param connection
		 */
		public static void closeConnection(ResultSet resultSet, PreparedStatement pStatement, Connection connection) {
			if (resultSet != null) {
				try {
					resultSet.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (pStatement != null) {
				try {
					pStatement.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (connection != null) {
				try {
					connection.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}

		/**
		 * 关闭数据库连接重载，针对没有参数的查询情况
		 * 
		 * @param resultSet
		 * @param statement
		 * @param connection
		 */
		public static void closeConnection(ResultSet resultSet, Statement statement, Connection connection) {
			if (resultSet != null) {
				try {
					resultSet.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (statement != null) {
				try {
					statement.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (connection != null) {
				try {
					connection.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}

		/**
		 * 关闭数据库连接重载，针对更新语句情况
		 * 
		 * @param pStatement
		 * @param connection
		 */
		public static void closeConnection(PreparedStatement pStatement, Connection connection) {
			if (pStatement != null) {
				try {
					pStatement.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (connection != null) {
				try {
					connection.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}

		/**
		 * 关闭数据库连接重载，针对同时执行两条条更新语句
		 * 
		 * @param pStatement1
		 * @param pStatement2
		 * @param connection
		 */
		public static void closeConnection(PreparedStatement pStatement1, PreparedStatement pStatement2, Connection connection) {
			if (pStatement1 != null) {
				try {
					pStatement1.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (pStatement2 != null) {
				try {
					pStatement2.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (connection != null) {
				try {
					connection.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}

}
