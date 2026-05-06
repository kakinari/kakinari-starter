package tech.kakinari.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.DelegatingPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class InternalSecurityModuleConfig {

    /**
     * Provide a robust PasswordEncoder unless the application has already
     * defined one (ConditionalOnMissingBean). This allows applications to
     * override the encoder if they need a different strategy.
     */
    @Bean
    @Primary
    @ConditionalOnMissingBean(PasswordEncoder.class)
    PasswordEncoder passwordEncoder() {
        String defaultId = "bcrypt";

        Map<String, PasswordEncoder> encoders = new HashMap<>();
        encoders.put("bcrypt", new BCryptPasswordEncoder());
        encoders.put("argon2", Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8());

        DelegatingPasswordEncoder delegatingPasswordEncoder =
                new DelegatingPasswordEncoder(defaultId, encoders);

        delegatingPasswordEncoder.setDefaultPasswordEncoderForMatches(new PasswordEncoder() {
            @Override
            public String encode(CharSequence rawPassword) {
                throw new UnsupportedOperationException("No-id encoding is not allowed.");
            }

            @Override
            public boolean matches(CharSequence rawPassword, String prefixEncodedPassword) {
                throw new IllegalArgumentException(
                        "Security Violation: password format invalid. {id} prefix required."
                );
            }
        });

        return delegatingPasswordEncoder;
    }
}
