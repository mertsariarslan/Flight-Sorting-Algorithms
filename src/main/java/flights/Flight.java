package flights;

public class Flight {
    private String flightNumber;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private String departureTime;
    private int passengers;
    private int delayMinutes;

    public Flight(String flightNumber, Airport departureAirport, Airport arrivalAirport,
                  String departureTime, int passengers, int delayMinutes) {
        this.flightNumber = flightNumber;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.passengers = passengers;
        this.delayMinutes = delayMinutes;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public Airport getDepartureAirport() {
        return departureAirport;
    }

    public Airport getArrivalAirport() {
        return arrivalAirport;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public int getPassengers() {
        return passengers;
    }

    public int getDelayMinutes() {
        return delayMinutes;
    }

    @Override
    public String toString() {
        return flightNumber + " | " + departureAirport + " -> " + arrivalAirport
                + " | " + departureTime + " | passengers: " + passengers
                + " | delay: " + delayMinutes + " min";
    }
}

