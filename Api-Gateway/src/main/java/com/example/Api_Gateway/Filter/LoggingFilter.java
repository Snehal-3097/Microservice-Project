package com.example.gateway.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.time.Instant;

@Component
public class LoggingFilter implements GlobalFilter, Ordered {

    private static final Logger logger = LoggerFactory.getLogger(LoggingFilter.class);

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        long startTime = Instant.now().toEpochMilli();

        // Log incoming request
        logger.info("══════════════ INCOMING REQUEST ══════════════");
        logger.info("Request ID : {}", exchange.getRequest().getId());
        logger.info("Method     : {}", exchange.getRequest().getMethod());
        logger.info("Path       : {}", exchange.getRequest().getPath());
        logger.info("URI        : {}", exchange.getRequest().getURI());
        logger.info("Headers    : {}", exchange.getRequest().getHeaders());
        logger.info("═══════════════════════════════════════════════");

        return chain.filter(exchange).then(Mono.fromRunnable(() -> {

            long endTime = Instant.now().toEpochMilli();
            long duration = endTime - startTime;

            // Log outgoing response
            logger.info("══════════════ OUTGOING RESPONSE ══════════════");
            logger.info("Request ID : {}", exchange.getRequest().getId());
            logger.info("Status     : {}", exchange.getResponse().getStatusCode());
            logger.info("Duration   : {} ms", duration);
            logger.info("════════════════════════════════════════════════");
        }));
    }

    @Override
    public int getOrder() {
        return -1; // Execute first among all filters
    }
}