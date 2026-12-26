package edu.itc.library.config;

import edu.itc.library.domain.DailyFeePolicy;
import edu.itc.library.domain.FeePolicy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LibraryConfig {

    /** Default fee rule. Change this bean to change how every fine is calculated. */
    @Bean
    public FeePolicy feePolicy() {
        return new DailyFeePolicy();
    }
}
