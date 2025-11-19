package Id_27628.Q2;

import java.util.Date;
import java.util.Scanner;

public class FlightBookingSystem {
    private static final String STUDENT_ID = "27628";
    
    public static void main(String[] args) {
        System.out.println(STUDENT_ID + " - === FLIGHT BOOKING SYSTEM ===");

        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println(STUDENT_ID + " - Enter details for Airport 1:");
            int a1id = readInt(scanner, "ID (int>0): ", 1);
            String a1name = readNonEmpty(scanner, "Airport name: ");
            String a1code = readRegex(scanner, "Airport code (3 uppercase letters): ", "[A-Z]{3}", "Airport code must be 3 uppercase letters");
            String a1loc = readNonEmpty(scanner, "Location: ");
            Airport a1 = new Airport(a1id, a1name, a1code, a1loc);

            System.out.println(STUDENT_ID + " - Enter details for Airport 2:");
            int a2id = readInt(scanner, "ID (int>0): ", 1);
            String a2name = readNonEmpty(scanner, "Airport name: ");
            String a2code = readRegex(scanner, "Airport code (3 uppercase letters): ", "[A-Z]{3}", "Airport code must be 3 uppercase letters");
            String a2loc = readNonEmpty(scanner, "Location: ");
            Airport a2 = new Airport(a2id, a2name, a2code, a2loc);

            System.out.println(STUDENT_ID + " - Enter Airline details:");
            int airlineId = readInt(scanner, "ID (int>0): ", 1);
            String airlineName = readNonEmpty(scanner, "Airline name: ");
            String airlineCode = readRegex(scanner, "Airline code (2-4 letters): ", "[A-Za-z]{2,4}", "Airline code must be 2-4 letters");
            String airlineEmail = readRegex(scanner, "Contact email: ", "^[A-Za-z0-9+_.-]+@(.+)$", "Please enter a valid email");
            Airline airline = new Airline(airlineId, airlineName, airlineCode, airlineEmail);

            System.out.println(STUDENT_ID + " - Enter Flight details:");
            int flightId = readInt(scanner, "ID (int>0): ", 1);
            String flightNumber = readNonEmpty(scanner, "Flight number: ");
            double baseFare = readDouble(scanner, "Base fare (>0): ", 0.01);
            Flight flight = new Flight(flightId, flightNumber, a1, a2, baseFare);

            System.out.println(STUDENT_ID + " - Enter Pilot details:");
            int pilotId = readInt(scanner, "ID (int>0): ", 1);
            String pilotName = readNonEmpty(scanner, "Pilot name: ");
            String license = readNonEmpty(scanner, "License number: ");
            int expYears = readInt(scanner, "Experience years (>=2): ", 2);
            Pilot pilot = new Pilot(pilotId, pilotName, license, expYears);

            System.out.println(STUDENT_ID + " - Enter Cabin Crew details:");
            int crewId = readInt(scanner, "ID (int>0): ", 1);
            String crewName = readNonEmpty(scanner, "Crew name: ");
            String role = readNonEmpty(scanner, "Role: ");
            String shift = readChoice(scanner, "Shift (Day/Night): ", new String[]{"Day","Night"});
            CabinCrew crew = new CabinCrew(crewId, crewName, role, shift);

            System.out.println(STUDENT_ID + " - Enter Passenger details:");
            int passengerId = readInt(scanner, "ID (int>0): ", 1);
            String passengerName = readNonEmpty(scanner, "Passenger name: ");
            int age = readInt(scanner, "Age (>0): ", 1);
            String gender = readChoice(scanner, "Gender (Male/Female/Other): ", new String[]{"Male","Female","Other"});
            String contact = readNonEmpty(scanner, "Contact: ");
            Passenger passenger = new Passenger(passengerId, passengerName, age, gender, contact);

            System.out.println(STUDENT_ID + " - Enter Booking details:");
            int bookingId = readInt(scanner, "ID (int>0): ", 1);
            String seat = readNonEmpty(scanner, "Seat number: ");
            String travelClass = readChoice(scanner, "Travel class (Economy/Business/First): ", new String[]{"Economy","Business","First"});
            Booking booking = new Booking(bookingId, new Date(), seat, travelClass);

            System.out.println(STUDENT_ID + " - Enter Payment details:");
            int paymentId = readInt(scanner, "ID (int>0): ", 1);
            String method = readNonEmpty(scanner, "Payment method: ");
            double amount = readDouble(scanner, "Amount paid (>0): ", 0.01);
            Payment payment = new Payment(paymentId, new Date(), method, amount);

            System.out.println(STUDENT_ID + " - Generating ticket...");
            int ticketId = readInt(scanner, "Ticket ID (int>0): ", 1);
            String ticketNumber = "TKT" + STUDENT_ID;
            Ticket ticket = new Ticket(ticketId, ticketNumber, new Date(), flight, passenger, booking, payment);

            System.out.println(STUDENT_ID + " - === TICKET DETAILS ===");
            ticket.printTicket();

        } catch (IllegalArgumentException e) {
            System.out.println(STUDENT_ID + " - Booking failed: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }

    private static int readInt(Scanner scanner, String prompt, int minInclusive) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            try {
                int v = Integer.parseInt(line.trim());
                if (v < minInclusive) {
                    System.out.println(Entity.STUDENT_ID + " - Error: value must be >= " + minInclusive);
                    continue;
                }
                return v;
            } catch (Exception e) {
                System.out.println(Entity.STUDENT_ID + " - Error: enter a valid integer");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt, double minExclusiveOrInclusive) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            try {
                double v = Double.parseDouble(line.trim());
                if (v < minExclusiveOrInclusive) {
                    System.out.println(Entity.STUDENT_ID + " - Error: value must be >= " + minExclusiveOrInclusive);
                    continue;
                }
                return v;
            } catch (Exception e) {
                System.out.println(Entity.STUDENT_ID + " - Error: enter a valid number");
            }
        }
    }

    private static String readNonEmpty(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = scanner.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println(Entity.STUDENT_ID + " - Error: cannot be empty");
        }
    }

    private static String readRegex(Scanner scanner, String prompt, String regex, String errMsg) {
        while (true) {
            System.out.print(prompt);
            String s = scanner.nextLine().trim();
            if (s.matches(regex)) return s;
            System.out.println(Entity.STUDENT_ID + " - Error: " + errMsg);
        }
    }

    private static String readChoice(Scanner scanner, String prompt, String[] choices) {
        while (true) {
            System.out.print(prompt);
            String s = scanner.nextLine().trim();
            for (String c : choices) if (c.equalsIgnoreCase(s)) return c;
            System.out.print(Entity.STUDENT_ID + " - Error: must be one of ");
            for (int i = 0; i < choices.length; i++) System.out.print(choices[i] + (i+1<choices.length?"/":"\n"));
        }
    }
}