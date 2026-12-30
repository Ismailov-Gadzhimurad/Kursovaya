package com.ismailov.cursach.dto.response;

public class TicketResponse {
    private Long id;
    private String passengerName;
    private int seatNumber;
    private String status;
    private ScheduleResponse schedule;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }

    public int getSeatNumber() { return seatNumber; }
    public void setSeatNumber(int seatNumber) { this.seatNumber = seatNumber; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public ScheduleResponse getSchedule() { return schedule; }
    public void setSchedule(ScheduleResponse schedule) { this.schedule = schedule; }
}