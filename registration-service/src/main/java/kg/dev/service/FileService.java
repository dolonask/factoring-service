package kg.dev.service;

import kg.dev.entities.UserFile;
import kg.dev.repository.UserFileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FileService {

    private final UserFileRepository userFileRepository;


    public void saveUserFile(String fileId, String contentType, String originalFilename){
        UserFile userFile = new UserFile();
        userFile.setFileId(fileId);
        userFile.setContentType(contentType);
        userFile.setFileName(originalFilename);
        userFileRepository.save(userFile);
    }
}
