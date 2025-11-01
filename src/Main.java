public class Main {
    public static void main(String[] args) {
        //Задание№1
        byte clientOS = 0;
        if (clientOS == 1) {
            System.out.println("Установите версию приложения для Android по ссылке.");
        } else if (clientOS == 0) {
            System.out.println("Установите весию приложения для IOS по ссылке.");
        }
        //Задание№2
        int clientDeviceYears = 2015;
        if (clientOS == 1 && clientDeviceYears < 2015) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке.");
        } else if (clientOS == 0 && clientDeviceYears < 2015) {
            System.out.println("Установите облегченную версию приложения для IOS по ссылке.");
        }
        //Задание№3
        int year = 2021;
        boolean isLeapYeat = false;
        if (year <= 1584) {
            System.out.println("Год не являеться весокосным.");
            return;
        }
        if (year % 4 == 0) {
            if (year % 100 == 0) {
                if (year % 400 == 0) {
                    isLeapYeat=true;
                }
                } else {
                    isLeapYeat = true;
                }
            }
            if (isLeapYeat) {
                System.out.println(year + " год являеться високосным.");
            } else {
                System.out.println(year + " год не явуляеться високосным.");
            }
        //Задание№4
        int deliveryDistance=95;
            int deliveryDay=3;
            if (deliveryDistance>100){
                System.out.println("Доставки нет.");
            }
            else if (deliveryDistance>60 ){;
                System.out.println("Потребуется дней: "+deliveryDay);
            }
            else if (deliveryDistance>20){
                deliveryDay -=1;
                System.out.println("Потребуется дней: "+deliveryDay);
            }
            else {
                deliveryDay -=2;
                System.out.println("Потребуеться дней: "+deliveryDay);
            }
        //Задание№5
        int monthNumber=12;
            switch (monthNumber) {
                case 12:
                case 1:
                case 2:
                    System.out.println("Сезон:зима.");
                    break;
                case 3:
                case 4:
                case 5:
                    System.out.println("Сезон:весна.");
                    break;
                case 6:
                case 7:
                case 8:
                    System.out.println("Сезон:лето.");
                    break;
                case 9:
                case 10:
                case 11:
                    System.out.println("Сезон:осень.");
                    break;
                default:
                    System.out.println("Такого сезона нет.");
            }
        }
    }