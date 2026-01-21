package vn.com.vrb.util;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class Utils {
	
	private static final String _VN_TIME_ZONE = "Asia/Ho_Chi_Minh";

	public static String getCurrentTime(String timeZone, String format) {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern(format);
		LocalDateTime now = null;
		if (timeZone != null && !timeZone.equals("")) {
			now = LocalDateTime.now(ZoneId.of(timeZone));
		} else {
			now = LocalDateTime.now(ZoneId.of(_VN_TIME_ZONE));
		}
		return dtf.format(now);
	}
}
