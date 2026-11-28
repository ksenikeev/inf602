package ru.itis.inf602.lab12.route;

public class Metro implements IRouteWay {
    @Override
    public RouteParams move(String start, String end) {
        return new RouteParams(46, 15);
    }
}
