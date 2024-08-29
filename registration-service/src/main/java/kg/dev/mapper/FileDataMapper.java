package kg.dev.mapper;

import kg.dev.entities.DataFile;
import kg.dev.model.FileDTO;

public class FileDataMapper {
    public static FileDTO toDto(DataFile dataFile) {
        if (dataFile == null) {
            return null;
        }

        FileDTO fileDTO = new FileDTO();
        fileDTO.setFileId(dataFile.getFileId());
        fileDTO.setFileName(dataFile.getFileName());
        fileDTO.setContentType(dataFile.getContentType());

        return fileDTO;
    }

    public static DataFile toEntity(FileDTO fileDTO) {
        if (fileDTO == null) {
            return null;
        }

        DataFile dataFile = new DataFile();
        dataFile.setFileId(fileDTO.getFileId());
        dataFile.setFileName(fileDTO.getFileName());
        dataFile.setContentType(fileDTO.getContentType());

        return dataFile;
    }
}
