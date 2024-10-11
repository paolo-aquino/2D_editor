package ch.supsi.project.backend.images;
//It exists a convention in file formats to identify the type of file and ensure that the data being read follows the correct format, it is the first few characters or bytes in the file.
//MagicNumber for PBM --> P1(ASCII) or P4(binary format)

public enum FileType {
    PBM("P1", PBMFileStrategy.getInstance()),
    PGM("P2", PGMFileStrategy.getInstance()),
    PPM("P3", PPMFileStrategy.getInstance()),;

    private final String magicNumber;
    private final FileOperationStrategy strategy;

     FileType(String magicNumber, FileOperationStrategy strategy) {
        this.magicNumber = magicNumber;
        this.strategy = strategy;
    }

    public String getMagicNumber() {
        return magicNumber;
    }

    public FileOperationStrategy getStrategy() {
        return strategy;
    }

    public static FileType fromMagicNumber(String magicNumber) {
        for (FileType fileType : FileType.values()) {
            if (fileType.getMagicNumber().equals(magicNumber)) {
                return fileType;
            }
        }
        throw new IllegalArgumentException("Unsupported magic number: " + magicNumber);
    }
}
