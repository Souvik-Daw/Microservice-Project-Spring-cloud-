package com.microservices.gatewayAndLoadBalancer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient 
public class GatewayAndLoadBalancerApplication {

	public static void main(String[] args) {
		SpringApplication.run(GatewayAndLoadBalancerApplication.class, args);
		System.out.println("Gateway and Load Balancer Service is running at 8083...");
	}

}
