package jspProject;

import java.text.SimpleDateFormat;
import java.util.Date;

public class TodaysDate {
	private Date now = new Date();
	private SimpleDateFormat sdf = new SimpleDateFormat("MM월 dd일(E)");
	private String date = sdf.format(now);
	
	public String getDate() {
		return date;
	}
}
