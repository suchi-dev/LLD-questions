package com.example.lld.domain;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class ParkingLot {

    private List<ParkingSpot> spots;
    private Set<String> ocuupiedSpotIds;
    private Map<String, Ticket> activeTickets;
    private long hourlyRates;


    public ParkingLot(List<ParkingSpot> spots,
                      Set<String> ocuupiedSpotIds, Map<String, Ticket> activeTickets, long hourlyRates) {
        this.spots = spots;
        this.ocuupiedSpotIds = ocuupiedSpotIds;
        this.activeTickets = activeTickets;
        this.hourlyRates = hourlyRates;
    }

    public Ticket enter(VehicleType vehicleType){
        SpotType requiredSpotType = mapVehicleToSpotTye(vehicleType);

        ParkingSpot spot = findAvailableSpots(requiredSpotType);
        if(spot == null){
            throw new Error("No available spots");
        }

        ocuupiedSpotIds.add(spot.getId());
        String ticketId = UUID.randomUUID().toString();
        long entryTime = System.currentTimeMillis();
        Ticket  ticket = new Ticket(ticketId, spot.getId(), requiredSpotType,entryTime);
        activeTickets.putIfAbsent(ticketId, ticket);
        return  ticket;


    }

    public long exit(String ticketId) {
        if(ticketId == null || ticketId.isEmpty()){
            throw new Error("Invalid ticket Id");
        }


        Ticket ticket = activeTickets.get(ticketId);

        if(ticket == null){
            throw new Error("No active tickets found");
        }

        long exitTime = System.currentTimeMillis();
        long fee = computeFee(exitTime, ticket.getEntryTime());
        activeTickets.remove(ticketId);
        ocuupiedSpotIds.remove(ticket.getSpotId());
        return  fee;



    }

    private long computeFee(long exitTime, long entryTime) {
        long durationTimeInMills = exitTime - entryTime;
        long durationTimeInHrs = durationTimeInMills/ ( 1000 * 60 * 60);

        if(durationTimeInMills % ( 1000 * 60 * 60) > 0){
            durationTimeInHrs++;
        }
        return  durationTimeInHrs * hourlyRates;


    }

    private ParkingSpot findAvailableSpots(SpotType requiredSpotType) {
        for(ParkingSpot spot : spots){
            if(spot.getSpotType().equals(requiredSpotType)
                    && ! ocuupiedSpotIds.contains(spot.getId())){
                return  spot;
            }

        }
        return  null;

    }

    private SpotType mapVehicleToSpotTye(VehicleType vehicleType) {

        if(vehicleType == VehicleType.CAR){
            return SpotType.CAR;


        }
        if(vehicleType == VehicleType.LARGE){
            return SpotType.LARGE;


        }
        if(vehicleType == VehicleType.MOTORCYCLE){
            return SpotType.MOTORCYCLE;

        }
        return  null;
    }




}
