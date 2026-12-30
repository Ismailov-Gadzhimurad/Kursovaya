package com.ismailov.cursach.dto.response;

public class RouteResponse {
    private Long id;
    private StationResponse departureStation;
    private StationResponse arrivalStation;
    private double distanceKm;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public StationResponse getDepartureStation() { return departureStation; }
    public void setDepartureStation(StationResponse departureStation) { this.departureStation = departureStation; }

    public StationResponse getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(StationResponse arrivalStation) { this.arrivalStation = arrivalStation; }

    public double getDistanceKm() { return distanceKm; }
    public void setDistanceKm(double distanceKm) { this.distanceKm = distanceKm; }
}
