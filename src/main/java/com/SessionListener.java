package com;

//import javax.servlet.annotation.WebListener;
//import javax.servlet.http.HttpSessionEvent;
//import javax.servlet.http.HttpSessionListener;
//import java.util.concurrent.atomic.AtomicInteger;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;
import java.util.concurrent.atomic.AtomicInteger;
@WebListener
public class SessionListener implements HttpSessionListener {
    private static final AtomicInteger activeUserCount = new AtomicInteger(0);

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        activeUserCount.incrementAndGet();
        System.out.println("Session created. Active users: " + activeUserCount.get());
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        activeUserCount.decrementAndGet();
        System.out.println("Session destroyed. Active users: " + activeUserCount.get());
    }
}