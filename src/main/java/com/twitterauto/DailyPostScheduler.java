package com.twitterauto;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class DailyPostScheduler {

    private static final Logger logger = LoggerFactory.getLogger(DailyPostScheduler.class);
    private final TwitterService twitterService;
    private final TechnicalContentProvider contentProvider;

    public DailyPostScheduler(TwitterService twitterService, TechnicalContentProvider contentProvider) {
        this.twitterService = twitterService;
        this.contentProvider = contentProvider;
    }

    // Runs every day at 9:00 AM
    @Scheduled(cron = "0 0 9 * * *")
    public void scheduleDailyPost() {
        logger.info("Triggering daily technical post...");
        TechnicalContentProvider.TechTip tip = contentProvider.getRandomTip();
        twitterService.postTweet(tip);
    }
}
