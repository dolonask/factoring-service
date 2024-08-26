package kg.dev.service;

import io.minio.*;
import kg.dev.model.FileUploadResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.UUID;

@Service
@Slf4j
public class StorageService {

    @Autowired
    private MinioClient minioClient;

    @Value("${minio.bucket.name}")
    private String bucketName;
    @Autowired
    private FileService fileService;

    public ResponseEntity<FileUploadResponse> uploadFile(MultipartFile file) {
        try {
            boolean found = minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
            if (!found) {
                minioClient.makeBucket(MakeBucketArgs.builder().bucket(bucketName).build());
            }
            InputStream inputStream = file.getInputStream();
            String uuidFilename = UUID.randomUUID().toString();

            minioClient.putObject(
                    PutObjectArgs.builder().bucket(bucketName).object(uuidFilename).stream(
                                    inputStream, inputStream.available(), -1)
                            .contentType(file.getContentType())
                            .build());
            fileService.saveUserFile(uuidFilename, file.getContentType(), file.getOriginalFilename());

            return ResponseEntity.ok(new FileUploadResponse(uuidFilename));
        } catch (Exception e) {
            log.error("Error while uploading file", e);
            throw new RuntimeException("Error occurred during file uploading: " + e.getMessage());
        }
    }

    public ResponseEntity<?> downloadFile(String fileId) {
        try {
            InputStream fileStream = minioClient.getObject(
                    GetObjectArgs.builder()
                            .bucket(bucketName)
                            .object(fileId)
                            .build()
            );

            InputStreamResource resource = new InputStreamResource(fileStream);


            return ResponseEntity.ok()
                    .header("Content-type", "application/octet-stream")
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"")
                    .body(resource);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(null);
        }
    }
}
