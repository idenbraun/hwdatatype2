public class Main {
    public static void main(String[] args) {

        //Начальная сумма на счете
        int initialBalance = 100;
        //Сумма пополнения
        int topUpAmount = 1100;
        //Ввижу переменную для бонуса
        int bonus;

        //Проверка доступин ли бонус
        if (topUpAmount > 1000) {
            bonus = topUpAmount / 100; //1 рубль за каждые полные 100 рублей
        } else {
            bonus = 0;
        }
        //Итоговая сумма
        int finalBalance = initialBalance + topUpAmount + bonus;

        //Вывожу результат
        System.out.println("Итоговый счет: " + finalBalance + " рублей");
        System.out.println("Бонусных рублей: " + bonus);
    }
}