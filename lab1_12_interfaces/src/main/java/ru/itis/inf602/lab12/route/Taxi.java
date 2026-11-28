package ru.itis.inf602.lab12.route;

public class Taxi implements IRouteWay {
    @Override
    public RouteParams move(String start, String end) {
        return new RouteParams(500, 25);
    }
}

