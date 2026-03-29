package com.example.order_service.httpInterfaceConfigs;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class HttpInterfaceConfig {

    private static final Logger log = LoggerFactory.getLogger(HttpInterfaceConfig.class);
    private static final String CORRELATION_ID_HEADER = "X-Correlation-Id";
    private static final String CORRELATION_ID_KEY = "correlationId";

    @Bean
    public ProductServiceHttpClient getProductServiceHttpClient() {
            log.info("Creating ProductServiceHttpClient bean with baseUrl=http://localhost:8082/api/products");
            RestClient restClient = RestClient.builder()
                    .baseUrl("http://localhost:8082/api/products")
                    .defaultRequest(requestHeadersSpec -> {
                        String correlationId = MDC.get(CORRELATION_ID_KEY);
                        if (correlationId != null && !correlationId.isBlank()) {
                            requestHeadersSpec.header(CORRELATION_ID_HEADER, correlationId);
                        }
                    })
                    .build();
        RestClientAdapter   adapter  = RestClientAdapter.create(restClient);
        HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(adapter).build();
        ProductServiceHttpClient service = factory.createClient(ProductServiceHttpClient.class);
        log.info("ProductServiceHttpClient bean created successfully");
        return service;
        }

    @Bean
    public UserServiceHttpClient getUserServiceHttpClient() {
        log.info("Creating UserServiceHttpClient bean with baseUrl=http://localhost:8083/api/users");
        RestClient restClient = RestClient.builder()
                .baseUrl("http://localhost:8083/api/users")
                .defaultRequest(requestHeadersSpec -> {
                    String correlationId = MDC.get(CORRELATION_ID_KEY);
                    if (correlationId != null && !correlationId.isBlank()) {
                        requestHeadersSpec.header(CORRELATION_ID_HEADER, correlationId);
                    }
                })
                .build();
        RestClientAdapter   adapter  = RestClientAdapter.create(restClient);
        HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(adapter).build();
        UserServiceHttpClient service = factory.createClient(UserServiceHttpClient.class);
        log.info("UserServiceHttpClient bean created successfully");
        return service;
    }



}
