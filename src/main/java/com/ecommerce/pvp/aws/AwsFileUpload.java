// package com.ecommerce.pvp.aws;

// import java.io.IOException;
// import java.util.Date;
// import java.util.UUID;

// import org.springframework.beans.factory.annotation.Value;
// import org.springframework.stereotype.Service;
// import org.springframework.web.multipart.MultipartFile;

// import com.amazonaws.services.s3.AmazonS3;
// import com.amazonaws.services.s3.model.CannedAccessControlList;
// import com.amazonaws.services.s3.model.GeneratePresignedUrlRequest;
// import com.amazonaws.services.s3.model.ObjectMetadata;
// import com.amazonaws.services.s3.model.PutObjectRequest;
// import java.net.URL;

// @Service
// public class AwsFileUpload {
//     private final AmazonS3 amazonS3;

//     @Value("${aws.s3.bucket}")
//     private String bucketName;

//     public AwsFileUpload(AmazonS3 amazonS3){
//         this.amazonS3=amazonS3;
//     }
//     public String uploadMultipartFile(MultipartFile file, String folder) throws IOException {
//     // Generate unique file name
//     String uniqueFileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

//     // Prepend folder name (if provided)
//     String s3Key = folder != null && !folder.isEmpty() 
//                    ? folder + "/" + uniqueFileName 
//                    : uniqueFileName;

//     // Set metadata
//     ObjectMetadata metadata = new ObjectMetadata();
//     metadata.setContentLength(file.getSize());
//     metadata.setContentType(file.getContentType());

//     // Upload to S3
//     amazonS3.putObject(new PutObjectRequest(bucketName, s3Key, file.getInputStream(), metadata)
//             .withCannedAcl(CannedAccessControlList.PublicRead));

//     return amazonS3.getUrl(bucketName, s3Key).toString();
// }

// public void deleteFile(String key) {
//     amazonS3.deleteObject(bucketName, key);
// }

// private String extractS3KeyFromUrl(String url) {
//     return url.substring(url.indexOf(bucketName) + bucketName.length() + 1);
// }

// /**
//  * Generate pre-signed URL for secure document download
//  * @param s3Key The S3 key/path of the file
//  * @param expirationMinutes How long the URL should be valid (in minutes)
//  * @return Pre-signed URL string
//  */
// public String generatePresignedUrl(String s3Key, int expirationMinutes) {
//     Date expiration = new Date();
//     long expTimeMillis = expiration.getTime();
//     expTimeMillis += 1000 * 60 * expirationMinutes; // Convert minutes to milliseconds
//     expiration.setTime(expTimeMillis);

//     GeneratePresignedUrlRequest generatePresignedUrlRequest =
//             new GeneratePresignedUrlRequest(bucketName, s3Key)
//                     .withMethod(com.amazonaws.HttpMethod.GET)
//                     .withExpiration(expiration);

//     URL url = amazonS3.generatePresignedUrl(generatePresignedUrlRequest);
//     return url.toString();
// }

// /**
//  * Extract S3 key from full S3 URL
//  * @param s3Url Full S3 URL
//  * @return S3 key
//  */
// public String getS3KeyFromUrl(String s3Url) {
//     return extractS3KeyFromUrl(s3Url);
// }

// }


