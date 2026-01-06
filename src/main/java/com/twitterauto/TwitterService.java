package com.twitterauto;

import io.github.redouane59.twitter.TwitterClient;
import io.github.redouane59.twitter.signature.TwitterCredentials;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;
import java.io.File;
import java.util.Collections;

@Service
public class TwitterService {

    @Value("${twitter.api.key}")
    private String apiKey;

    @Value("${twitter.api.secret}")
    private String apiSecret;

    @Value("${twitter.access.token}")
    private String accessToken;

    @Value("${twitter.access.token.secret}")
    private String accessTokenSecret;

    private TwitterClient twitterClient;

    @PostConstruct
    public void init() {
        if (apiKey != null && !apiKey.equals("YOUR_API_KEY")) {
            twitterClient = new TwitterClient(TwitterCredentials.builder()
                    .apiKey(apiKey)
                    .apiSecretKey(apiSecret)
                    .accessToken(accessToken)
                    .accessTokenSecret(accessTokenSecret)
                    .build());
        }
    }

    public void postTweet(TechnicalContentProvider.TechTip tip) {
        if (apiKey == null || apiKey.equals("YOUR_API_KEY")) {
            System.out.println("DRY RUN (No API Keys): " + tip.text);
            return;
        }

        try {
            twitterClient.postTweet(tip.text);
            System.out.println("Successfully posted: " + tip.text);
        } catch (Exception e) {
            System.err.println("Failed to post tweet: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
