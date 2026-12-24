package flights;

public class FlightSorter {
    public static void bubbleSortByDeparture(Flight[] flights) {
        for (int i = 0; i < flights.length - 1; i++) {
            for (int j = 0; j < flights.length - i - 1; j++) {
                if (flights[j].getDepartureTime().compareTo(flights[j + 1].getDepartureTime()) > 0) {
                    Flight temp = flights[j];
                    flights[j] = flights[j + 1];
                    flights[j + 1] = temp;
                }
            }
        }
    }

    public static void selectionSortByPassengers(Flight[] flights) {
        for (int i = 0; i < flights.length - 1; i++) {
            int largestIndex = i;
            for (int j = i + 1; j < flights.length; j++) {
                if (flights[j].getPassengers() > flights[largestIndex].getPassengers()) {
                    largestIndex = j;
                }
            }
            Flight temp = flights[i];
            flights[i] = flights[largestIndex];
            flights[largestIndex] = temp;
        }
    }

    public static void mergeSortByDelay(Flight[] flights) {
        if (flights.length < 2) {
            return;
        }
        Flight[] temp = new Flight[flights.length];
        mergeSortByDelay(flights, temp, 0, flights.length - 1);
    }

    private static void mergeSortByDelay(Flight[] flights, Flight[] temp, int first, int last) {
        if (first >= last) {
            return;
        }
        int middle = (first + last) / 2;
        mergeSortByDelay(flights, temp, first, middle);
        mergeSortByDelay(flights, temp, middle + 1, last);
        merge(flights, temp, first, middle, last);
    }

    private static void merge(Flight[] flights, Flight[] temp, int first, int middle, int last) {
        int left = first;
        int right = middle + 1;
        int index = first;

        while (left <= middle && right <= last) {
            if (flights[left].getDelayMinutes() >= flights[right].getDelayMinutes()) {
                temp[index++] = flights[left++];
            } else {
                temp[index++] = flights[right++];
            }
        }
        while (left <= middle) {
            temp[index++] = flights[left++];
        }
        while (right <= last) {
            temp[index++] = flights[right++];
        }
        for (int i = first; i <= last; i++) {
            flights[i] = temp[i];
        }
    }
}

