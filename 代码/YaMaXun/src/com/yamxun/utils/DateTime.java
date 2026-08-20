package com.yamxun.utils;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 时间类
 */
public class DateTime {

	/**
	 * 获取当前时间
	 * @return TimesTamp
	 */
	public static Timestamp getTime() {
		Date date = new Date();
		Timestamp datetime = new Timestamp(date.getTime());
		return datetime;
	}

	public static Date formatDate(String s) {
		if (s == null || s.isEmpty()) {
			s = "0000-00-00 00:00";
		}
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
		Date newDate = null;
		try {
			return sdf.parse(s);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return newDate;
	}

	public static int daysOfTwo(Date startDate, Date endDate) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(startDate);
		int day1 = calendar.get(Calendar.DAY_OF_YEAR);
		calendar.setTime(endDate);
		int day2 = calendar.get(Calendar.DAY_OF_YEAR);
		return day2 - day1;

	}

	public static void main(String[] args) {
		String s = "2018-05-05 15:20";
		Pattern regExp = Pattern.compile("^[1-2][0-9][0-9][0-9]-([1][0-2]|0?[1-9])-([12][0-9]|3[01]|0?[1-9]) ([01][0-9]|[2][0-3]):[0-5][0-9]$");
		Matcher matcher = regExp.matcher(s);
		System.out.println(matcher.matches());
	}
}
