package com.yamxun.utils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class SQLUtil {
	/**
	 * 根据用户名密码获取用户
	 */
	public static List<String[]> Login(String name, String password) throws SQLException {
		Connection connection = null;
		PreparedStatement pStatement = null;
		ResultSet resultSet = null;
		List<String[]> list = new ArrayList<>();
		try {
			connection = DBUtil.getMYSQLConnection();
			pStatement = connection.prepareStatement("SELECT * FROM `hwua_user` where `HU_USER_NAME` = ? and `HU_PASSWORD` = ?");
			pStatement.setString(1, name);
			pStatement.setString(2, password);
			resultSet = pStatement.executeQuery();
			while (resultSet.next()) {list.add(new String[] { 
					resultSet.getString("HU_USER_ID"), 
					resultSet.getString("HU_USER_NAME"),
					resultSet.getString("HU_PASSWORD"),  
					resultSet.getString("HU_SEX"), 
					resultSet.getString("HU_BIRTHDAY"),
					resultSet.getString("HU_IDENTITY_CODE"),
					resultSet.getString("HU_EMAIL"),
					resultSet.getString("HU_MOBILE"),
					resultSet.getString("HU_ADDRESS"),
					resultSet.getString("HU_STATUS"),//1启用 0禁用
				});
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.closeConnection(resultSet, pStatement, connection);
		}

		return list;
	}
	
	/**
	 * 根据用户名和邮箱获取用户
	 */
	public static List<String[]> getUserByName(String name, String email) throws SQLException {
		Connection connection = null;
		PreparedStatement pStatement = null;
		ResultSet resultSet = null;
		List<String[]> list = new ArrayList<>();
		try {
			connection = DBUtil.getMYSQLConnection();
			pStatement = connection.prepareStatement("SELECT * FROM `hwua_user` where `HU_USER_NAME` = ? and `HU_EMAIL` = ?");
			pStatement.setString(1, name);
			pStatement.setString(2, email);
			resultSet = pStatement.executeQuery();
			while (resultSet.next()) {list.add(new String[] { 
					resultSet.getString("HU_USER_ID"), 
					resultSet.getString("HU_USER_NAME"),
					resultSet.getString("HU_PASSWORD"),  
					resultSet.getString("HU_SEX"), 
					resultSet.getString("HU_BIRTHDAY"),
					resultSet.getString("HU_IDENTITY_CODE"),
					resultSet.getString("HU_EMAIL"),
					resultSet.getString("HU_MOBILE"),
					resultSet.getString("HU_ADDRESS"),
					resultSet.getString("HU_STATUS"),//1启用 0禁用
				});
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.closeConnection(resultSet, pStatement, connection);
		}

		return list;
	}
	
	/**
	 * 根据ID获取商品
	 */
	public static List<String[]> getProductById(String pId) throws SQLException {
		Connection connection = null;
		PreparedStatement pStatement = null;
		ResultSet resultSet = null;
		List<String[]> list = new ArrayList<>();
		try {
			connection = DBUtil.getMYSQLConnection();
			pStatement = connection.prepareStatement("SELECT * FROM `hwua_product` where `HP_ID` = ?");
			pStatement.setString(1, pId);
			resultSet = pStatement.executeQuery();
			while (resultSet.next()) {list.add(new String[] { 
					resultSet.getString("HP_ID"), 
					resultSet.getString("HP_NAME"),
					resultSet.getString("HP_DESCRIPTION"),  
					resultSet.getString("HP_PRICE"), 
					resultSet.getString("HP_STOCK"),
					resultSet.getString("HPC_ID"),
					resultSet.getString("HPC_CHILD_ID"),
					resultSet.getString("HP_FILE_NAME"),
				});
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.closeConnection(resultSet, pStatement, connection);
		}

		return list;
	}
	
	/**
	 * 根据ID获取分类
	 */
	public static List<String[]> getPP(String pId) throws SQLException {
		Connection connection = null;
		PreparedStatement pStatement = null;
		ResultSet resultSet = null;
		List<String[]> list = new ArrayList<>();
		try {
			connection = DBUtil.getMYSQLConnection();
			pStatement = connection.prepareStatement("SELECT * FROM `hwua_product_category` where `HPC_ID` = ?");
			pStatement.setString(1, pId);
			resultSet = pStatement.executeQuery();
			while (resultSet.next()) {list.add(new String[] { 
					resultSet.getString("HPC_ID"), 
					resultSet.getString("HPC_NAME"),
					resultSet.getString("HPC_PARENT_ID"),  
				});
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.closeConnection(resultSet, pStatement, connection);
		}

		return list;
	}
	
	/**
	 * 根据ID获取分类
	 */
	public static List<String[]> getNewsById(String nId) throws SQLException {
		Connection connection = null;
		PreparedStatement pStatement = null;
		ResultSet resultSet = null;
		List<String[]> list = new ArrayList<>();
		try {
			connection = DBUtil.getMYSQLConnection();
			pStatement = connection.prepareStatement("SELECT * FROM `hwua_news` where `HN_ID` = ?");
			pStatement.setString(1, nId);
			resultSet = pStatement.executeQuery();
			while (resultSet.next()) {list.add(new String[] { 
					resultSet.getString("HN_ID"), 
					resultSet.getString("HN_TITLE"),
					resultSet.getString("HN_CONTENT"),  
					resultSet.getString("HN_CREATE_TIME")
				});
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.closeConnection(resultSet, pStatement, connection);
		}

		return list;
	}
	
	/**
	 * 获取所有分类
	 */
	public static List<String[]> allCategory() throws SQLException {

		Connection connection = null;
		Statement statement = null;
		ResultSet resultSet = null;
		List<String[]> list = new ArrayList<String[]>();

		try {
			connection = DBUtil.getMYSQLConnection();
			statement = connection.createStatement();
			resultSet = statement.executeQuery("SELECT * FROM `hwua_product_category`");
			while (resultSet.next()) {
				list.add(new String[] { 
					resultSet.getString("HPC_ID"), 
					resultSet.getString("HPC_NAME"),
					resultSet.getString("HPC_PARENT_ID") 
				});
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.closeConnection(resultSet, statement, connection);
		}

		return list;
	}
	
	/**
	 * 获取所有分类
	 */
	public static List<String[]> getAllCart(String userId) throws SQLException {

		Connection connection = null;
		PreparedStatement pStatement = null;
		ResultSet resultSet = null;
		List<String[]> list = new ArrayList<String[]>();
		try {
			connection = DBUtil.getMYSQLConnection();
			pStatement = connection.prepareStatement("SELECT a.*,b.`HP_NAME`,b.`HP_PRICE`,b.`HP_FILE_NAME`,b.`HP_STOCK` FROM `hwua_cart` a INNER JOIN `hwua_product` b on a.`PID` = b.`HP_ID` where a.`USERID` = ?");
			pStatement.setString(1, userId);
			resultSet = pStatement.executeQuery();
			while (resultSet.next()) {
				list.add(new String[] { 
					resultSet.getString("ID"), 
					resultSet.getString("PID"),
					resultSet.getString("QUANTITY"),
					resultSet.getString("USERID"),
					resultSet.getString("HP_NAME"),
					resultSet.getString("HP_PRICE"),
					resultSet.getString("HP_FILE_NAME"),
					resultSet.getString("HP_STOCK")
				});
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.closeConnection(resultSet, pStatement, connection);
		}

		return list;
	}
	
	/**
	 * 添加用户
	 */
	public static boolean addUser(String username, String password, String sex, Date birthday, String identity, String email, String mobile, String address) {

		int result = 0;
		boolean flag = true;

		Connection connection = null;
		PreparedStatement pStatement = null;

		try {
			connection = DBUtil.getMYSQLConnection();
			pStatement = connection.prepareStatement("INSERT INTO `hwua_user` (`HU_USER_ID`,`HU_USER_NAME`,`HU_PASSWORD`,`HU_SEX`,`HU_BIRTHDAY`,`HU_IDENTITY_CODE`,`HU_EMAIL`,`HU_MOBILE`,`HU_ADDRESS`,`HU_STATUS`) VALUES (?,?,?,?,?,?,?,?,?,?)");
			pStatement.setString(1, UUIDUtil.getUUID());
			pStatement.setString(2, username);
			pStatement.setString(3, password);
			pStatement.setString(4, sex);
			pStatement.setDate(5, new java.sql.Date(birthday.getTime()));
			pStatement.setString(6, identity);
			pStatement.setString(7, email);
			pStatement.setString(8, mobile);
			pStatement.setString(9, address);
			pStatement.setString(10, "1");
			result = pStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.closeConnection(pStatement, connection);
		}

		if (result == 0) {
			flag = false;
		}
		return flag;
	}
	
	/**
	 * 添加留言
	 */
	public static boolean addComment(String comtent, String userName) {

		int result = 0;
		boolean flag = true;

		Connection connection = null;
		PreparedStatement pStatement = null;

		try {
			connection = DBUtil.getMYSQLConnection();
			pStatement = connection.prepareStatement("INSERT INTO `hwua_comment` (`HC_ID`,`HC_CONTENT`,`HC_CREATE_TIME`,`HC_NICK_NAME`) VALUES (?,?,?,?)");
			pStatement.setString(1, UUIDUtil.getUUID());
			pStatement.setString(2, comtent);
			pStatement.setDate(3, new java.sql.Date(DateTime.getTime().getTime()));
			pStatement.setString(4, userName);
			result = pStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.closeConnection(pStatement, connection);
		}

		if (result == 0) {
			flag = false;
		}
		return flag;
	}
	
	/**
	 * 添加到购物车
	 */
	public static boolean addToCar(String userId, String pid, String stock) {

		int result = 0;
		Connection connection = null;
		PreparedStatement pStatement = null;

		try {
			connection = DBUtil.getMYSQLConnection();
			pStatement = connection.prepareStatement("INSERT INTO `hwua_cart` (`ID`,`PID`,`QUANTITY`,`USERID`) VALUES (?,?,?,?)");
			pStatement.setString(1, UUIDUtil.getUUID());
			pStatement.setString(2, pid);
			pStatement.setString(3, stock);
			pStatement.setString(4, userId);
			result = pStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.closeConnection(pStatement, connection);
		}
		System.out.println("插入数据个数"+result);
		if (result>0) {
			return true;
		}
		return false;
	}
	
	/**
	 * 删除用户
	 * 
	 * @throws SQLException
	 */
	public static boolean deleteUser(long id, String username) throws SQLException {

		int result = 0;

		Connection connection = null;
		PreparedStatement pStatement = null;

		try {
			connection = DBUtil.getMYSQLConnection();
			pStatement = connection.prepareStatement("DELETE FROM `user` WHERE `id`=?");
			pStatement.setLong(1, id);
			result = pStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.closeConnection(pStatement, connection);
		}
		if (result>0) {
			return true;
		}
		
		return false;
	}
	
	/**
	 * 删除用户
	 * 
	 * @throws SQLException
	 */
	public static boolean deleteCById(String cId) throws SQLException {

		int result = 0;

		Connection connection = null;
		PreparedStatement pStatement = null;

		try {
			connection = DBUtil.getMYSQLConnection();
			pStatement = connection.prepareStatement("DELETE FROM `hwua_cart` WHERE `ID`=?");
			pStatement.setString(1, cId);
			result = pStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.closeConnection(pStatement, connection);
		}
		if (result>0) {
			return true;
		}
		
		return false;
	}
	
	/**
	 * 重置 密码
	 * @throws SQLException
	 */
	public static boolean updatePassword(String id) throws SQLException {

		int result = 0;

		Connection connection = null;
		PreparedStatement pStatement = null;

		try {
			connection = DBUtil.getMYSQLConnection();
			pStatement = connection.prepareStatement("UPDATE `hwua_user` SET `HU_PASSWORD`=? WHERE `HU_USER_ID`=?");
			pStatement.setString(1, "1234");
			pStatement.setString(2, id);
			result = pStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.closeConnection(pStatement, connection);
		}
		if (result>0) {
			return true;
		}
		return false;
	}

	/**
	 * 核验密码
	 */
	public static List<String[]> password(String password, long id) {

		Connection connection = null;
		PreparedStatement pStatement = null;
		ResultSet resultSet = null;
		List<String[]> list = new ArrayList<>();

		try {
			connection = DBUtil.getMYSQLConnection();
			pStatement = connection.prepareStatement("SELECT * FROM `user` WHERE `password`=? AND `id`=?");
			pStatement.setString(1, password);
			pStatement.setLong(2, id);
			resultSet = pStatement.executeQuery();
			while (resultSet.next()) {
				list.add(new String[] { resultSet.getString("id"), resultSet.getString("username") });
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.closeConnection(resultSet, pStatement, connection);
		}

		return list;
	}

	/**
	 * 修改密码
	 * 
	 * @throws SQLException
	 */
	public static boolean updatePassword(String password, long id, String username) throws SQLException {

		int result = 0;

		Connection connection = null;
		PreparedStatement pStatement = null;

		try {
			connection = DBUtil.getMYSQLConnection();
			pStatement = connection.prepareStatement("UPDATE `user` SET `password`=? WHERE `id`=?");
			pStatement.setString(1, password);
			pStatement.setLong(2, id);
			result = pStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.closeConnection(pStatement, connection);
		}
		if (result>0) {
			return true;
		}
		return false;
	}

	/**
	 * 获取所有商品
	 * @throws SQLException
	 * @throws NumberFormatException
	 */
	public static List<String[]> getAllProduct(String qname) throws SQLException {
		Connection connection = null;
		Statement statement = null;
		ResultSet resultSet = null;
		List<String[]> list = new ArrayList<String[]>();

		try {
			connection = DBUtil.getMYSQLConnection();
			statement = connection.createStatement();
			if (StringUtil.isBlank(qname)) {
				resultSet = statement.executeQuery("SELECT * FROM `hwua_product`");
			}else {
				resultSet = statement.executeQuery("SELECT * FROM `hwua_product` where `HP_NAME` like '%"+qname+"%'");
			}
			while (resultSet.next()) {
				list.add(new String[] { 
					resultSet.getString("HP_ID"), 
					resultSet.getString("HP_NAME"),
					resultSet.getString("HP_DESCRIPTION"),
					resultSet.getString("HP_PRICE"),
					resultSet.getString("HP_STOCK"),
					resultSet.getString("HPC_ID"),
					resultSet.getString("HPC_CHILD_ID"),
					resultSet.getString("HP_FILE_NAME"),
				});
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.closeConnection(resultSet, statement, connection);
		}

		return list;
	}
	
	/**
	 * 获取所有当前类别商品
	 * @throws SQLException
	 * @throws NumberFormatException
	 */
	public static List<String[]> getThisCProduct(String cateId) throws SQLException {
		Connection connection = null;
		PreparedStatement pStatement = null;
		ResultSet resultSet = null;
		List<String[]> list = new ArrayList<String[]>();

		try {
			connection = DBUtil.getMYSQLConnection();
			pStatement = connection.prepareStatement("SELECT * FROM `hwua_product` WHERE `HPC_ID` = ?");
			pStatement.setString(1, cateId);
			resultSet = pStatement.executeQuery();
			while (resultSet.next()) {
				list.add(new String[] { 
					resultSet.getString("HP_ID"), 
					resultSet.getString("HP_NAME"),
					resultSet.getString("HP_DESCRIPTION"),
					resultSet.getString("HP_PRICE"),
					resultSet.getString("HP_STOCK"),
					resultSet.getString("HPC_ID"),
					resultSet.getString("HPC_CHILD_ID"),
					resultSet.getString("HP_FILE_NAME"),
				});
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.closeConnection(resultSet, pStatement, connection);
		}

		return list;
	}
	
	/**
	 * 获取所有八个新闻
	 * @throws SQLException
	 * @throws NumberFormatException
	 */
	public static List<String[]> getFiveNews() throws SQLException {
		Connection connection = null;
		Statement statement = null;
		ResultSet resultSet = null;
		List<String[]> list = new ArrayList<String[]>();

		try {
			connection = DBUtil.getMYSQLConnection();
			statement = connection.createStatement();
			resultSet = statement.executeQuery("SELECT * FROM `hwua_news` order by `HN_CREATE_TIME` limit 0,8");
			while (resultSet.next()) {
				list.add(new String[] { 
					resultSet.getString("HN_ID"), 
					resultSet.getString("HN_TITLE"),
					resultSet.getString("HN_CONTENT"),
					resultSet.getString("HN_CREATE_TIME"),
				});
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.closeConnection(resultSet, statement, connection);
		}

		return list;
	}
	/**
	 * 获取所有留言
	 * @throws SQLException
	 * @throws NumberFormatException
	 */
	public static List<String[]> getAllComment() throws SQLException {
		Connection connection = null;
		Statement statement = null;
		ResultSet resultSet = null;
		List<String[]> list = new ArrayList<String[]>();

		try {
			connection = DBUtil.getMYSQLConnection();
			statement = connection.createStatement();
			resultSet = statement.executeQuery("SELECT * FROM `hwua_comment`");
			while (resultSet.next()) {
				list.add(new String[] { 
					resultSet.getString("HC_ID"), 
					resultSet.getString("HC_REPLY"),
					resultSet.getString("HC_CONTENT"),
					resultSet.getString("HC_CREATE_TIME"),
					resultSet.getString("HC_REPLY_TIME"),
					resultSet.getString("HC_NICK_NAME"),
					resultSet.getString("HC_STATE")
				});
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.closeConnection(resultSet, statement, connection);
		}

		return list;
	}
}
