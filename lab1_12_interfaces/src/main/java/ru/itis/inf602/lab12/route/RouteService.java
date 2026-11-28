package ru.itis.inf602.lab12.route;

public class RouteService {
    private IRouteWay routeWay;
    public RouteService(IRouteWay routeWay) {
        this.routeWay = routeWay;
    }
    public RouteParams calculateRoute(String start, String end) {
        return routeWay.move(start, end);
    }
}
