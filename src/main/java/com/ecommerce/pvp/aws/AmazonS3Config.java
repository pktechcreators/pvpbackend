// package com.ecommerce.pvp.aws;

// import org.springframework.context.annotation.Bean;
// import org.apache.logging.log4j.LogManager;
// import org.apache.logging.log4j.Logger;
// import org.springframework.beans.factory.annotation.Value;
// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;

// import com.amazonaws.auth.AWSStaticCredentialsProvider;
// import com.amazonaws.auth.BasicAWSCredentials;
// import com.amazonaws.services.s3.AmazonS3;
// import com.amazonaws.services.s3.AmazonS3ClientBuilder;


// @Configuration
// public class AmazonS3Config {
//     private static final Logger LOGGER = LogManager.getLogger(AmazonS3Config.class);

//  @Value("${aws.access.key}")
//  private String accessKey;

//  @Value("${aws.secret.key}")
//  private String secretKey;

//  @Value("${aws.region}")
//  private String region;

//  @Bean
//  public AmazonS3 amazonS3() {
//    LOGGER.info("Initializing AWS S3 Client");
//    LOGGER.info("AWS Access Key: {}", accessKey != null && !accessKey.isEmpty() ? accessKey.substring(0, Math.min(8, accessKey.length())) + "..." : "EMPTY/NULL");
//    LOGGER.info("AWS Secret Key: {}", secretKey != null && !secretKey.isEmpty() ? "***" + secretKey.substring(Math.max(0, secretKey.length() - 4)) : "EMPTY/NULL");
//    LOGGER.info("AWS Region: {}", region);

//    BasicAWSCredentials credentials = new BasicAWSCredentials(accessKey, secretKey);
//    return AmazonS3ClientBuilder.standard()
//       .withRegion(region)
//       .withCredentials(new AWSStaticCredentialsProvider(credentials))
//       .build();
//  }

// }
