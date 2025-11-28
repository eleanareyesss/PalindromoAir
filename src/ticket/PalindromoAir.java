
package Ticket;


public class PalindromoAir {

    private Ticket[] seats = new Ticket[30];


    public int firstAvailable() {

        return firstAvailableHelper(0);

    }


    private int firstAvailableHelper(int index) {

        if (index == seats.length) {

            return -1;

        }

        if (seats[index] == null) {

            return index;

        }

        return firstAvailableHelper(index + 1);

    }


    public int searchPassenger(String name) {

        return searchPassengerHelper(name, 0);

    }


    private int searchPassengerHelper(String name, int index) {

        if (index == seats.length) {

            return -1;

        }

        if (seats[index] != null && seats[index].getPassengerName().equals(name)) {

            return index;

        }

        return searchPassengerHelper(name, index + 1);

    }


    public boolean isPalindromo(String name) {

        return isPalindromoHelper(name, 0, name.length() - 1);

    }


    private boolean isPalindromoHelper(String name, int start, int end) {

        if (start >= end) {

            return true;

        }

        if (name.charAt(start) != name.charAt(end)) {

            return false;

        }

        return isPalindromoHelper(name, start + 1, end - 1);

    }


    public void printPassengers() {

        for (int i = 0; i < seats.length; i++) {

            if (seats[i] != null) {

                seats[i].print();

            }

        }

    }


    public double income() {

        return incomeHelper(0);

    }


    private double incomeHelper(int index) {

        if (index == seats.length) {

            return 0;

        }

        if (seats[index] == null) {

            return incomeHelper(index + 1);

        }

        return seats[index].getTotalPaid() + incomeHelper(index + 1);

    }


    public void reset() {

        for (int i = 0; i < seats.length; i++) {

            seats[i] = null;

        }

    }


    public void sellTicket(String name) {

        int seat = firstAvailable();

        if (seat != -1) {

            double price = 800;

            if (isPalindromo(name)) {

                price *= 0.8;

            }

            seats[seat] = new Ticket(name, price);

            System.out.println("Ticket sold for $" + price);

        }

    }


    public boolean cancelTicket(String name) {

        int seat = searchPassenger(name);

        if (seat != -1) {

            seats[seat] = null;

            return true;

        }

        return false;

    }


    public void dispatch() {

        System.out.println("Income: $" + income());

        reset();

    }


    public static void main(String[] args) {

        PalindromoAir palindromoAir = new PalindromoAir();

        palindromoAir.sellTicket("alex");
        palindromoAir.sellTicket("eva");
        palindromoAir.sellTicket("anna");
        palindromoAir.sellTicket("bob");

        palindromoAir.printPassengers();

        palindromoAir.dispatch();

        palindromoAir.printPassengers();
    }

}