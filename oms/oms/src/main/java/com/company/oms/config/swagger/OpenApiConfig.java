package com.company.oms.config.swagger;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.parameters.Parameter;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Swagger configuration.
 *
 * IMPORTANT:
 * - Documents mandatory headers globally
 * - Does NOT affect controller or interceptor logic
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI omsOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Order Management System APIs")
                        .description("REST APIs for Users, Products and Orders")
                        .version("v1"));
    }

    /**
     * Adds mandatory headers to all APIs in Swagger UI.
     */
    @Bean
    public OpenApiCustomizer globalHeaderCustomizer() {

        return openApi -> {
            if (openApi.getPaths() == null) {
                return;
            }

            openApi.getPaths().values().forEach(pathItem ->
                    pathItem.readOperations().forEach(operation -> {

                        operation.addParametersItem(
                                new Parameter()
                                        .name("X-Request-Id")
                                        .in("header")   // <-- STRING, not enum
                                        .required(true)
                                        .description("Unique request identifier")
                                        .schema(new StringSchema())
                        );

                        operation.addParametersItem(
                                new Parameter()
                                        .name("X-Client-Id")
                                        .in("header")   // <-- STRING, not enum
                                        .required(true)
                                        .description("Client application identifier")
                                        .schema(new StringSchema())
                        );
                    })
            );
        };
    }
}
