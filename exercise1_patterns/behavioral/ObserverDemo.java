package com.ei.patterns.behavioral;
import java.util.*;

interface Observer {
    void update(String msg);
}

class Subscriber implements Observer {
    private String name;
    public Subscriber(String name) { this.name = name; }
    public void update(String msg) { System.out.println(name + " received: " + msg); }
}

class Channel {
    private List<Observer> subs = new ArrayList<>();
    public void subscribe(Observer o) { subs.add(o); }
    public void notifyAllSubs(String msg) {
        for (Observer o : subs) o.update(msg);
    }
}

public class ObserverDemo {
    public static void main(String[] args) {
        Channel channel = new Channel();
        channel.subscribe(new Subscriber("Harshini"));
        channel.subscribe(new Subscriber("Kasi"));
        channel.notifyAllSubs("New video uploaded!");
    }
}
