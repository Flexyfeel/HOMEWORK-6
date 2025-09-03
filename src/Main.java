//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        //1
        int os = 1;
        if (os == 0) {
            System.out.println("Скачать версию IOS");
        } else if (os == 1) {
            System.out.println("Скачать версию Андроид");
        } else {
            System.out.println("неизвестная ОС");
        }
    }
}
        //2
        public class Main {
            public static void main(String[] args) {
                int os = 1;
                int clientDeviceYear = 2015;
                boolean isOldDevice = clientDeviceYear < 2015;

                if (os == 0) {
                    if (isOldDevice) {
                        System.out.println("Установите облегченную версию приложения для iOS по ссылке");
                    } else {
                        System.out.println("Установите версию приложения для iOS по ссылке");
                    }
                } else if (os == 1) {
                    if (isOldDevice) {
                        System.out.println("Установите облегченную версию приложения для Android по ссылке");
                    } else {
                        System.out.println("Установите версию приложения для Android по ссылке");
                    }
                } else {
                    System.out.println("Неизвестная операционная система");
                }
            }
        }
        //3
public class Main {
    public static void main (String[] args) {
        int year = 2021;
        if (year <= 1584) {
            System.out.println("Високосные годы введены с 1584 года.");
        } else if (year % 400 == 0) {
            System.out.println(year + "Год високосный");
        } else if (year % 100 == 0) {
            System.out.println(year + "Год не високосный");
        } else if (year % 4 == 0) {
            System.out.println(year + "Год високосный");
        } else {
            System.out.println(year + "Год не високосный");
        }
        }
    }
    //4
    public class Main {
        public static void main(String[] args) {


            int deliveryDistance = 95;
            int deliveryDays = 0;
            if (deliveryDistance <= 20) {
                deliveryDays = 1;
            } else if (deliveryDistance <= 60) {
                deliveryDays = 2;
            } else if (deliveryDistance <= 100) {
                deliveryDays = 3;
            } else {
                System.out.println("Доставки нет");
                return;


            }
            System.out.println("Потребуется дней " + deliveryDays);
        }
    }
            //5
public class Main {
    public static void main(String[] args) {
        int monthNumber = 12;
        switch (monthNumber) {
            case 1:
            case 2:
            case 12:
                System.out.println(monthNumber + "Зимний месяц");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println(monthNumber + "Весенний месяц");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println(monthNumber + "Летний месяц");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println(monthNumber + "Осенний месяц");
                break;
            default:
                System.out.println("Некорректный номер месяца.");
                break;
        }

    }
}

.................................