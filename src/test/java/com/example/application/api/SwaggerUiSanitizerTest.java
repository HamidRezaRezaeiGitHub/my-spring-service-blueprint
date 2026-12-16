package com.example.application.api;

import java.nio.charset.StandardCharsets;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

class SwaggerUiSanitizerTest {

    @ParameterizedTest
    @ValueSource(strings = {"swagger-ui-bundle.js", "swagger-ui-es-bundle.js"})
    void bundledSanitizerLeavesTemplateModeDisabled(String filename) throws Exception {
        String resource = "/META-INF/resources/webjars/swagger-ui/5.36.0/" + filename;
        try (var stream = getClass().getResourceAsStream(resource)) {
            assertThat(stream).as("Review the scoped Dependency-Check exception on upgrade").isNotNull();
            String javascript = new String(stream.readAllBytes(), StandardCharsets.UTF_8);

            assertThat(javascript.split("SAFE_FOR_TEMPLATES", -1)).hasSize(2);
            assertThat(javascript)
                    .contains("SAFE_FOR_TEMPLATES||!1")
                    .contains("FORBID_TAGS:[\"style\",\"form\"]");
        }
    }
}
