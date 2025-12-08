package org.example.rideshare;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import sun.net.dns.ResolverConfigurationImpl;

@org.example.rideshare.SpringBootApplication
public class RideShareApplication {

    public static void main(String[] args) {
        ResolverConfigurationImpl.AddressChangeListener SpringApplication = null;
        SpringApplication.run(RideShareApplication.class, args);
    }
}
