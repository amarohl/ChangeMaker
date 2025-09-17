public class Money {
    double total;
    int pennies;
    int nickles;
    int dimes;
    int quarters;

    public double totalToPennies(double total) {
        double temp = total * 100;
        return pennies = (int)temp;
    }

    public int convertToNickles(int numPennies) {
        if(numPennies > 4)
        {
            pennies -= 5;
            nickles++;
            numPennies = pennies;
            convertToNickles(numPennies);
        }
        return nickles;
    }

    public int convertToDimes(int numPennies) {
        if (numPennies > 9)
        {
            pennies -= 10;
            dimes++;
            numPennies = pennies;
            convertToDimes(numPennies);
        }
        return dimes;
    }

    public int convertToQuarters(int numPennies) {
        if(numPennies > 24)
        {
            pennies -= 25;
            quarters++;
            numPennies = pennies;
            convertToQuarters(numPennies);
        }
        return quarters;
    }

    @Override
    public String toString() {
        return "Money consisting of: " + "\n" +
                "pennies: " + pennies + "\n" +
                ", nickles: " + nickles + "\n" +
                ", dimes: " + dimes + "\n" +
                ", quarters: " + quarters;
    }
}
