package flights;

import java.util.Arrays;

public class FlightMain {
    public static void main(String[] args) {
        Airport ankara = new Airport("ESB", "Ankara");
        Airport istanbul = new Airport("IST", "Istanbul");
        Airport izmir = new Airport("ADB", "Izmir");
        Airport antalya = new Airport("AYT", "Antalya");

        Flight[] flights = {
            new Flight("TK101", ankara, istanbul, "08:30", 145, 25),
            new Flight("PC204", istanbul, izmir, "07:15", 162, 10),
            new Flight("TK305", ankara, antalya, "11:40", 118, 55),
            new Flight("PC406", izmir, istanbul, "09:20", 176, 0),
            new Flight("TK507", antalya, ankara, "14:05", 132, 35)
        };

        Flight[] byDeparture = Arrays.copyOf(flights, flights.length);
        FlightSorter.bubbleSortByDeparture(byDeparture);
        System.out.println("Flights by departure time (Bubble Sort):");
        printFlights(byDeparture);

        Flight[] byPassengers = Arrays.copyOf(flights, flights.length);
        FlightSorter.selectionSortByPassengers(byPassengers);
        System.out.println("\nFlights by passenger count (Selection Sort):");
        printFlights(byPassengers);

        Flight[] byDelay = Arrays.copyOf(flights, flights.length);
        FlightSorter.mergeSortByDelay(byDelay);
        System.out.println("\nFlights by delay (Merge Sort):");
        printFlights(byDelay);

        System.out.println("\nBubble Sort: O(n^2) time, O(1) extra space, stable");
        System.out.println("Selection Sort: O(n^2) time, O(1) extra space, not stable");
        System.out.println("Merge Sort: O(n log n) time, O(n) extra space, stable");
    }

    private static void printFlights(Flight[] flights) {
        for (Flight flight : flights) {
            System.out.println(flight);
        }
    }
}

