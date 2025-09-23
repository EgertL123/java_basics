package week_4;

public class exercise_77 {
    public class LyyraCard {
        private double balance;

        public LyyraCard(double balanceAtStart) {
            this.balance = balanceAtStart;
        }

        public void payEconomical() {
            if (this.balance >= 2.50) {
                this.balance -= 2.50;
            }
        }

        public void payGourmet() {
            if (this.balance >= 4.00) {
                this.balance -= 4.00;
            }
        }

        public void loadMoney(double amount) {
            if (amount <= 0) {
                return;
            }
            this.balance = Math.min(150.0, this.balance + amount);
        }

        public String toString() {
            return "The card has " + balance + " euros";
        }
    }
    public static void main(String[] args) {
        exercise_77 ex = new exercise_77();
        LyyraCard cardPekka = ex.new LyyraCard(20);
        LyyraCard cardBrian = ex.new LyyraCard(30);

        cardPekka.payGourmet();
        cardBrian.payEconomical();
        System.out.println("Pekka: " + cardPekka);
        System.out.println("Brian: " + cardBrian);

        cardPekka.loadMoney(20);
        cardBrian.payGourmet();
        System.out.println("Pekka: " + cardPekka);
        System.out.println("Brian: " + cardBrian);

        cardPekka.payEconomical();
        cardPekka.payEconomical();
        cardBrian.loadMoney(50);

        System.out.println("Pekka: " + cardPekka);
        System.out.println("Brian: " + cardBrian);
    }
}
