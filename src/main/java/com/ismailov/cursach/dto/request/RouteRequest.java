package com.ismailov.cursach.dto.request;


public class RouteRequest {

    private Long departureStationId;
    private Long arrivalStationId;
    private double distanceKm;

    public Long getDepartureStationId() { return departureStationId; }
    public void setDepartureStationId(Long departureStationId) { this.departureStationId = departureStationId; }

    public Long getArrivalStationId() { return arrivalStationId; }
    public void setArrivalStationId(Long arrivalStationId) { this.arrivalStationId = arrivalStationId; }

    public double getDistanceKm() { return distanceKm; }
    public void setDistanceKm(double distanceKm) { this.distanceKm = distanceKm; }
}