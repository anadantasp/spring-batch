package com.udemy.primeiroprojetospringbatch;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class BatchConfig {

    private final JobRepository jobRepository;
    private final PlatformTransactionManager platformTransactionManager;

    public BatchConfig(JobRepository jobRepository, PlatformTransactionManager platformTransactionManager) {
        this.jobRepository = jobRepository;
        this.platformTransactionManager = platformTransactionManager;
    }

    @Bean
    public Job imprimeOlaJob() {
        return new JobBuilder("imprimeOlaJob", jobRepository)
                .start(imprimeOlaStep())
                .build();

    }

    public Step imprimeOlaStep() {
        return new StepBuilder("imprimeOlaStep", jobRepository)
                .tasklet((contribution, chunkContext) -> {
                    System.out.println("Olá mundo!");
                    return RepeatStatus.FINISHED;
                }, platformTransactionManager)
                .build();

    }
}
