public class Main {
    public static void main(String[] args) {
        // --- ЗАДАНИЕ 1: Расчет бонусных миль ---
        int ticketPrice = 13676;
        int bonusMiles = ticketPrice / 20;
        System.out.println("Начислено бонусных миль: " + bonusMiles);

        // --- ЗАДАНИЕ 2: Расчет бонуса за пополнение ---
        int initialBalance = 100;
        int topUpAmount = 1100;
        int bonus = 0;

        if (topUpAmount > 1000) {
            bonus = topUpAmount / 100;
        }

        int finalBalance = initialBalance + topUpAmount + bonus;

        System.out.println("Итоговый счет: " + finalBalance + " руб.");
        System.out.println("Начисленный бонус: " + bonus + " руб.");
    }
}