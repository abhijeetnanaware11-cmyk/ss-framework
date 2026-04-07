package com.Skillsignal.automation.util;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
public class DataTimeUtil {
    private static final SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private static Date date = new Date();
    private static Timestamp timestamp = new Timestamp(date.getTime());

    public static String getCurrentDateTime() {
        return sdf1.format(timestamp);
    }

    public static String getCurrentDateTimeInNumbers() {
        String s = getCurrentDateTime().replaceAll("[\\-\\s*:]", "");
        return s;
    }

}
