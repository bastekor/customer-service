package com.example.customer.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.TaskExecutor;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

@EnableAsync
@Configuration
public class ThreadsConfig {

    @Bean
    @Qualifier("thAnnotation")
    TaskExecutor createExecutorForAnnotation() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(4); // Ajusta el tamaño del pool según tus necesidades.
        executor.setMaxPoolSize(8);
        executor.setQueueCapacity(16);
        executor.setThreadNamePrefix("th-annotation-");
        executor.initialize();
        return executor;
    }

    @Bean
    @Qualifier("thMethod")
    TaskExecutor createExecutorForMethod() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(5); // Ajusta el tamaño del pool según tus necesidades.
        executor.setMaxPoolSize(10);
        executor.setQueueCapacity(25);
        executor.setThreadNamePrefix("th-method-");
        executor.initialize();
        return executor;
    }
}