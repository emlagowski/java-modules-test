package io.github.emlagowski.testapp.adapters;

import io.github.emlagowski.testapp.adapters.externalapi.TestApi;
import io.github.emlagowski.testapp.domain.Configuration;
import io.github.emlagowski.testapp.domain.Ticket;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class TestController implements TestApi {

    private final Configuration configuration;

    TestController(Configuration configuration) {
        this.configuration = configuration;
    }

    @GetMapping("/test")
    public String test() {
        Ticket value = configuration.getValue();
        return value.ticket();
    }
}
