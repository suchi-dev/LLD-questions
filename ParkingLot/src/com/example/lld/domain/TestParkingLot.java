package com.example.lld.domain;

import java.util.*;

public class TestParkingLot {
    public static void main(String[] args) throws InterruptedException {


        ParkingSpot ps1 = new ParkingSpot("P1", SpotType.CAR);
        ParkingSpot ps2 = new ParkingSpot("P2", SpotType.CAR);
        ParkingSpot ps3 = new ParkingSpot("P3", SpotType.LARGE);

        ParkingSpot ps4 = new ParkingSpot("P4", SpotType.LARGE);

        ParkingSpot ps5 = new ParkingSpot("P5", SpotType.LARGE);

        ParkingSpot ps6 = new ParkingSpot("P6", SpotType.MOTORCYCLE);
        ParkingSpot ps7 = new ParkingSpot("P7", SpotType.MOTORCYCLE);

        ParkingSpot ps8 = new ParkingSpot("P8", SpotType.MOTORCYCLE);
        ParkingSpot ps9 = new ParkingSpot("P9", SpotType.MOTORCYCLE);
        ParkingSpot ps10 = new ParkingSpot("P10", SpotType.CAR);

        List<ParkingSpot> parkingSpotList = List.of(ps1,
                ps2, ps3, ps4, ps5, ps6, ps7, ps8, ps10);

        Set<String> occupiedSpots = new HashSet<>();
        Map<String, Ticket> activeTickets = new HashMap<>();
        long hourlyRate = 50l;


        ParkingLot parkingLot = new ParkingLot(parkingSpotList, occupiedSpots, activeTickets, hourlyRate);
        Ticket ticket = parkingLot.enter(VehicleType.CAR);
        System.out.println("Ticket id is : "+ticket.getTicketId());
        System.out.println("Spot id is : "+ticket.getSpotId());

        Thread.sleep(10000);
        long fees = parkingLot.exit(ticket.getTicketId());
        System.out.println("Fees calculated is : " +fees);


















    }
}
