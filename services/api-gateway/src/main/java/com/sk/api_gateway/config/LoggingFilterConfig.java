package com.sk.api_gateway.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.filter.factory.rewrite.ModifyResponseBodyGatewayFilterFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Slf4j
@Configuration
public class LoggingFilterConfig {

    @Bean
    public GlobalFilter customLoggingFilter() {
        return (exchange, chain) -> {
            ServerWebExchange request = exchange;

            String method = request.getRequest().getMethod().name();
            String path = request.getRequest().getURI().getPath();

            log.info("""
                            >> GATEWAY_REQUEST: {
                              "method": "{}",
                              "path": "{}"
                            }
                            """,
                    method, path);

            return chain.filter(exchange).then(
                    Mono.fromRunnable(() -> {
                        HttpStatusCode statusCode = exchange.getResponse().getStatusCode();
                        log.info("""
                                        << GATEWAY_RESPONSE: {
                                          "method": "{}",
                                          "path": "{}",
                                          "status": "{}"
                                        }
                                        """,
                                method, path, statusCode);
                    })
            );
        };
    }
}
