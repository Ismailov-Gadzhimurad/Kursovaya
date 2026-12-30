package com.ismailov.cursach.dto.response;

import java.time.LocalDateTime;

public class ScheduleResponse {
    private Long id;
    private TrainResponse train;
    private RouteResponse route;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public TrainResponse getTrain() { return train; }
    public void setTrain(TrainResponse train) { this.train = train; }

    public RouteResponse getRoute() { return route; }
    public void setRoute(RouteResponse route) { this.route = route; }

    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }

    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
}