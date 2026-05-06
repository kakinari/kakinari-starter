package tech.kakinari.app.config;

import org.springframework.boot.CommandLineRunner;
// import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// lombok not required in this class
import org.springframework.security.crypto.password.PasswordEncoder;

import tech.kakinari.app.entity.Accounts;
import tech.kakinari.app.repository.AccountsRepository;

@Configuration
public class DataInitializerConfiguration {

    @Bean
    // ConditionalOnBean can fail due to bean-registration ordering when repositories are created
    // by auto-configuration. Use a property toggle instead so this initializer can be enabled
    // or disabled reliably. The default (matchIfMissing = true) keeps existing behavior.
    @ConditionalOnProperty(prefix = "app.data-initializer", name = "enabled", havingValue = "true", matchIfMissing = true)
    CommandLineRunner kakinariDataInitializer(AccountsRepository userRepository, PasswordEncoder passwordEncoder) {
        return _ -> {
            if (userRepository.count() == 0) {
                setAccount(userRepository, passwordEncoder, "admin", "admin1234", "ADMIN");
                System.out.println("--- 'admin' : 'admin1234' ---");

                setAccount(userRepository, passwordEncoder, "user", "user1234", "USER");
                System.out.println("--- 'user' : 'user1234' ---");

                System.out.println("--- Dummy Data Loaded ---");
            }
        };
    }

    private void setAccount(AccountsRepository userRepository, PasswordEncoder passwordEncoder, String username, String password, String role) {
        Accounts account = new Accounts(
                null,
                username,
                passwordEncoder.encode(password),
                "ROLE_" + role,
                true);
        userRepository.save(account);
    }
}
