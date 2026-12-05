class Q15_ParkingFee {

    static final int BIKE = 1;
    static final int CAR = 2;
    static final int EV = 3;

    static final int NIGHT = 1;
    static final int WEEKEND = 2;

    // Calculate fee using vehicle type and hours
    static double calculateFee(int vehicle, int hours) {

        double rate;

        if (vehicle == BIKE) {
            rate = 20;
        } else if (vehicle == CAR) {
            rate = 40;
        } else if (vehicle == EV) {
            rate = 30;
        } else {
            return -1;
        }

        return rate * hours;
    }

    // Calculate fee using minutes
    static double calculateFee(int vehicle, long minutes) {

        int hours = (int) ((minutes + 59) / 60);

        return calculateFee(vehicle, hours);
    }

    // Calculate fee using entry and exit time
    static double calculateFee(int vehicle,
                               long entryTime, long exitTime) {

        if (exitTime < entryTime) {
            return -1;
        }

        long minutes = exitTime - entryTime;

        return calculateFee(vehicle, minutes);
    }

    // Calculate fee with extra charges
    static double calculateFee(int vehicle,
                               long minutes, int extra) {

        double fee = calculateFee(vehicle, minutes);

        if (fee < 0) {
            return -1;
        }

        if ((extra & NIGHT) != 0) {
            fee += 50;
        }

        if ((extra & WEEKEND) != 0) {
            fee += 30;
        }

        return fee;
    }

    public static void main(String[] args) {

        System.out.println("Bike Fee: Rs. " +
                calculateFee(BIKE, 2));

        System.out.println("Car Fee: Rs. " +
                calculateFee(CAR, 3L));

        System.out.println("EV Fee: Rs. " +
                calculateFee(EV, 60L, 180L));

        System.out.println("Weekend Fee: Rs. " +
                calculateFee(CAR, 120L, WEEKEND));

        System.out.println("Night + Weekend Fee: Rs. " +
                calculateFee(CAR, 120L, NIGHT | WEEKEND));
    }
}
