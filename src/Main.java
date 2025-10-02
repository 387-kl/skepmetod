import java.time.LocalDate;
import java.util.Locale;

public class Main {
    /// 3
    public static int calculateDeliveryDays(int distance) {
        if (distance > 100) {
            return 0;
        } else if (distance > 60) {
            return 3;
        } else if (distance > 20) {
            return 2;
        } else {
            return 1;
        }
    }
    /// 2
    public static void clientOs(int year, int clientOs) {
        String os = clientOs == 0 ? "iso" : "androis";
        String version = year <= 2015 ? "облегченую" : "обычную";

        System.out.println("Установите " + version + " версию приложения для " + os + " по сылке");
    }

    public static String printOs(int phoneYer, int clientOs) {
        int year = LocalDate.now().getYear();
        String result = "Устоновите %s версию для %s по сылке "
                .formatted(
                        year > phoneYer ? " облегченую" : "обычную",
                        clientOs == 0 ? "iso" : "androis"
                );
        System.out.println(result);
        return result;
    }

    /// 1
    public static void checkLeapYear(int year) {
        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        if (isLeap) {
            System.out.println(year + " год — високосный год");
        } else {
            System.out.println(year + " год — невисокосный год");
        }
    }

    public static void main(String[] args) {
        System.out.println("Hello, World!");
        /// teck1
        System.out.println("teck1");
        checkLeapYear(1900);
        checkLeapYear(1930);
        checkLeapYear(1960);
        checkLeapYear(2000);
        checkLeapYear(2030);
        checkLeapYear(2010);
        checkLeapYear(2070);
        checkLeapYear(2100);
        checkLeapYear(2040);
        checkLeapYear(2120);
        checkLeapYear(2190);
        /// teck2
        System.out.println("teck2");
        clientOs(2000, 1);
        clientOs(2000, 0);
        clientOs(2016, 0);
        clientOs(2016, 1);
        System.out.println("===========");
        printOs(2025, 1);
        printOs(2025, 0);
        printOs(2015, 0);
        printOs(2015, 1);
        /// tesk3
        System.out.println("tesk3");
        int[] testDistances = {20, 60, 100, 150};
        for (int distance : testDistances) {
            int days = calculateDeliveryDays(distance);
            if (days > 0) {
                System.out.println("Расстояние " + distance + " км: потребуется дней: " + days);
            } else {
                System.out.println("Расстояние " + distance + " км: доставка недоступна");
            }
        }
    }
}
