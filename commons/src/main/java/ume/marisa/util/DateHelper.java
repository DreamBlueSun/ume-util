package ume.marisa.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * 日期工具类
 */

public class DateHelper {

    private static final long YYYY_MM_MIN = 197001;
    private static final long YYYY_MM_MAX = 300012;

    /**
     * 校验月份参数
     *
     * @param month 月份 格式 yyyyMM
     */
    private static void validateMonth(long month) {
        if (month < YYYY_MM_MIN || month > YYYY_MM_MAX) throw new IllegalArgumentException("月份必须在" + YYYY_MM_MIN + "-" + YYYY_MM_MAX + "之间");
        long mon = month % 100;
        if (mon < 1 || mon > 12) throw new IllegalArgumentException("月份必须在01-12之间");
    }

    /**
     * 获取上一个月
     *
     * @param month 月份 格式 yyyyMM
     */
    public static long prevMonth(long month) {
        validateMonth(month);
        long year = month / 100;
        long mon = month % 100;
        return mon == 1 ? (year - 1) * 100 + 12 : year * 100 + (mon - 1);
    }

    /**
     * 获取下一个月
     *
     * @param month 月份 格式 yyyyMM
     */
    public static long nextMonth(long month) {
        validateMonth(month);
        long year = month / 100;
        long mon = month % 100;
        return mon == 12 ? (year + 1) * 100 + 1 : year * 100 + (mon + 1);
    }

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd");

    /**
     * 获取上一天
     *
     * @param dateStr 日期 格式 yyyyMMdd
     */
    public static String prevDay(String dateStr) {
        LocalDate localDate = LocalDate.parse(dateStr, DATE_FORMAT);
        LocalDate prevDay = localDate.minusDays(1);
        return prevDay.format(DATE_FORMAT);
    }

    /**
     * 获取下一天
     *
     * @param dateStr 日期 格式 yyyyMMdd
     */
    public static String nextDay(String dateStr) {
        LocalDate localDate = LocalDate.parse(dateStr, DATE_FORMAT);
        LocalDate nextDay = localDate.plusDays(1);
        return nextDay.format(DATE_FORMAT);
    }

    /**
     * 获取前N天的日期列表
     *
     * @param dateStr 日期 格式 yyyyMMdd
     * @param days    天数
     * @return 前N天的日期列表（从最远到最近）
     */
    public static List<String> prevDays(String dateStr, int days) {
        if (days <= 0) throw new IllegalArgumentException("天数必须大于0");
        LocalDate localDate = LocalDate.parse(dateStr, DATE_FORMAT);
        List<String> list = new ArrayList<>(days);
        for (int i = days; i >= 1; i--) {
            list.add(localDate.minusDays(i).format(DATE_FORMAT));
        }
        return list;
    }

}
