package com.microservices.gatewayAndLoadBalancer;

import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class LoggingGlobalFilter implements GlobalFilter, Ordered {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        // Log the incoming request URL
        System.out.println("Gateway received request for: " + exchange.getRequest().getURI());

        // Proceed with the request
        return chain.filter(exchange).then(Mono.fromRunnable(() -> {
            // Log the response status after request is processed
            System.out.println("Response status: " + exchange.getResponse().getStatusCode());
        }));
    }

    @Override
    public int getOrder() {
        return -1; // runs early
    }
}
