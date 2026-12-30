package com.ismailov.cursach.dto;

import com.ismailov.cursach.dto.response.*;
import com.ismailov.cursach.entity.*;

public final class DtoConverter {

    private DtoConverter() {}

    public static StationResponse station(Station s) {
        if (s == null) return null;
        StationResponse r = new StationResponse();
        r.setId(s.getId());
        r.setName(s.getName());
        r.setCity(s.getCity());
        return r;
    }

    public static RouteResponse route(Route route) {
        if (route == null) return null;
        RouteResponse r = new RouteResponse();
        r.setId(route.getId());
        r.setDepartureStation(station(route.getDepartureStation()));
        r.setArrivalStation(station(route.getArrivalStation()));
        r.setDistanceKm(route.getDistanceKm());
        return r;
    }

    public static TrainResponse train(Train t) {
        if (t == null) return null;
        TrainResponse r = new TrainResponse();
        r.setId(t.getId());
        r.setTrainNumber(t.getTrainNumber());
        r.setTrainType(t.getTrainType());
        r.setCapacity(t.getCapacity());
        return r;
    }

    public static ScheduleResponse schedule(Schedule s) {
        if (s == null) return null;
        ScheduleResponse r = new ScheduleResponse();
        r.setId(s.getId());
        r.setTrain(train(s.getTrain()));
        r.setRoute(route(s.getRoute()));
        r.setDepartureTime(s.getDepartureTime());
        r.setArrivalTime(s.getArrivalTime());
        return r;
    }

    public static TicketResponse ticket(Ticket t) {
        if (t == null) return null;
        TicketResponse r = new TicketResponse();
        r.setId(t.getId());
        r.setPassengerName(t.getPassengerName());
        r.setSeatNumber(t.getSeatNumber());
        r.setStatus(t.getStatus());
        r.setSchedule(schedule(t.getSchedule()));
        return r;
    }
}