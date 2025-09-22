public class NextDayCalculator {
    public static String findNextDay(int day, int month, int year) {
        int daysInMonth = getDaysInMonth(month, year);

        if (day < daysInMonth) {
            day++;
        }else {
            day = 1;
            if (month == 12) {
                month = 1;
                year++;
            }else  {
                month++;
            }
        }
        return day + "/" + month + "/" + year;
    }

    private static int getDaysInMonth(int month, int year) {
        switch (month) {
            case 1: case 3: case 5: case 8: case 10: case 12:
                return 31;
                case 4: case 6: case 9: case 11:
                    return 30;
            case 2:
                return isLeapYear(year)?29:28;
                default:
                throw new IllegalArgumentException("Tháng không hợp lệ" + month);
        }
    }
    private static boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        }else if (year % 100 == 0) {
            return false;
        }else {
            return year % 4 == 0;
        }
    }
}
