package io.github.emlagowski.testapp.infrastructure;

import io.github.emlagowski.testapp.domain.Configuration;
import io.github.emlagowski.testapp.domain.Ticket;
import org.springframework.stereotype.Component;

@Component
class SecretConfiguration implements Configuration {
    @Override
    public Ticket getValue() {
        return new Ticket("secret-value");
    }
}
