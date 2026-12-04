package com.pim.jrgs2526;

import java.util.EnumSet;

public class MyDate {

    public static final String ERR_INVALID_YEAR = "Year value not valid";
    public static final String ERR_INVALID_MONTH = "Month value not valid";
    public static final String ERR_INVALID_DAY = "Day value not valid";
    public static final String ERR_INVALID_DATE = "Invalid date";

    public enum Months {
        JANUARY(1),
        FEBRUARY(2),
        MARCH(3),
        APRIL(4),
        MAY(5),
        JUNE(6),
        JULY(7),
        AUGUST(8),
        SEPTEMBER(9),
        OCTOBER(10),
        NOVEMBER(11),
        DECEMBER(12);

        public final int monthNumber;

        private Months(int monthNumber) {
            this.monthNumber = monthNumber;
        }

        public static Months toMonth( int monthNumber ) {
            for (Months m : values())
                if (m.monthNumber == monthNumber)
                    return m;
            return null;
        }
    }

    //Meses sin dia 31
    public static final EnumSet<Months> MESES_SIN_31_DIAS = EnumSet.of(
            Months.FEBRUARY, Months.APRIL, Months.JUNE, Months.SEPTEMBER, Months.NOVEMBER
    );
    private int day;
    private Months month;
    private int year;

    //Constructor estado inicial valido.
    public MyDate() {
        this.day = 1;
        this.month = Months.JANUARY;
        this.year = 2000;
    }

    //Constructor generico
    public MyDate(int day, Months month, int year) {
        //Control mes null y dias validos
        if (month == null){
            throw new IllegalArgumentException(ERR_INVALID_DATE);
        }
        int diasMes = maxDiasMes(month,year);
        if (day <1 || day > diasMes){
            throw new IllegalArgumentException(ERR_INVALID_DATE);
        }
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public int getDay() {
        return day;
    }

    public Months getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }
    //hasta aqui para myDateCorrectEmptyDateTest()


    public void setDay(int day) {
        //Control dias, test myDateInvalidDayChange
        int diasMes = maxDiasMes(this.month,this.year);
        if (day <1 || day > diasMes){
            throw new IllegalArgumentException(ERR_INVALID_DAY);
        }
        this.day = day;
    }

    public void setMonth(Months month) {
        // control meses test myDateInvalidMonthChange
        if (month == null){
            throw new IllegalArgumentException(ERR_INVALID_MONTH);
        }
        if (this.day == 31 && MESES_SIN_31_DIAS.contains(month)){
            throw  new IllegalArgumentException(ERR_INVALID_MONTH);
        }
        // control adiciona meses test myDateInvalidMonthChange2
        if (month == Months.FEBRUARY && this.day == 29 && !esBisiesto(this.year)){
            throw  new IllegalArgumentException(ERR_INVALID_MONTH);
        }
        this.month = month;
    }

    public void setYear(int year) {
        //control años test myDateInvalidYear
        if (this.day == 29 && this.month == Months.FEBRUARY && !esBisiesto(year)){
            throw  new IllegalArgumentException(ERR_INVALID_YEAR);
        }
        this.year = year;
    }

    //Control de dias por mes
    private int maxDiasMes(Months month, int year) {
        switch (month) {
            case JANUARY:
            case MARCH:
            case MAY:
            case JULY:
            case AUGUST:
            case OCTOBER:
            case DECEMBER:
                return 31;
            case APRIL:
            case JUNE:
            case SEPTEMBER:
            case NOVEMBER:
                return 30;
            case FEBRUARY: // Control año bisiesto
                return esBisiesto (year) ? 29 : 28;
            default:
                return 0;
        }
    }

    //metodo calculo año bisiesto
    private boolean esBisiesto(int year) {
        return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
    }

}
