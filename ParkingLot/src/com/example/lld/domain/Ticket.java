package com.example.lld.domain;

public class Ticket {

    private String ticketId;
    private String spotId;
    private Enum spotType;
    private long entryTime;

    public String getTicketId() {
        return ticketId;
    }

    public String getSpotId() {
        return spotId;
    }

    public Enum getSpotType() {
        return spotType;
    }

    public long getEntryTime() {
        return entryTime;
    }

    public Ticket(String ticketId, String spotId, Enum spotType, long entryTime) {
        this.ticketId = ticketId;
        this.spotId = spotId;
        this.spotType = spotType;
        this.entryTime = entryTime;
    }
}
