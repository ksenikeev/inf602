package ru.itis.inf602.lab12.route;

public class OnFoot implements IRouteWay {
    @Override
    public RouteParams move(String start, String end) {
        return new RouteParams(0, 90);
    }
}
