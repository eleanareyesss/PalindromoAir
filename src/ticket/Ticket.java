
package Ticket;

/**
 *
 * @author jenniferbueso
 */
public class Ticket {
private String passengerName;

    private double totalPaid;


    public Ticket(String passengerName, double totalPaid) {

        this.passengerName = passengerName;

        this.totalPaid = totalPaid;

    }


    public String getPassengerName() {

        return passengerName;

    }


    public double getTotalPaid() {

        return totalPaid;

    }


    public void print() {

        System.out.println("Passenger Name: " + passengerName + ", Total Paid: " + totalPaid);

    }

}
