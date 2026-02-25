class Flight {
    private String flightID;
    private String destination;
    private Boardingpass boardingPass;

    public Flight(String flightID, String destination, String seatNumber, String gate) {
        this.flightID = flightID;
        this.destination = destination;

        this.boardingPass = new Boardingpass(seatNumber, gate);
    }

    @Override
    public String toString() {
        return "Flight " + flightID + " to " + destination + "\n" + boardingPass.toString();
    }
}