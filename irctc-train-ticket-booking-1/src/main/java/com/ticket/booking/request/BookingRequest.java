package com.ticket.booking.request;


public class BookingRequest {

    private String from;
    private String to;
    private String coach_Class;
    private String doj;
    private String name;

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getCoach_Class() {
        return coach_Class;
    }

    public void setCoach_Class(String coach_Class) {
        this.coach_Class = coach_Class;
    }

    public String getDoj() {
        return doj;
    }

    public void setDoj(String doj) {
        this.doj = doj;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}



