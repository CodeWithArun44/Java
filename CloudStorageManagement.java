abstract class CloudFile {
    double size;
    final double MAX_FILE_SIZE = 1000;

    CloudFile(double size) {
        this.size = size;
    }

    boolean validate() {
        return size > 0 && size <= MAX_FILE_SIZE;
    }

    abstract double calculateCost();

    void displayCost() {
        if (validate()) {
            System.out.println("File Size: " + size + " MB");
            System.out.println("Storage Cost: " + calculateCost());
        } else {
            System.out.println("Invalid file size");
        }
    }
}

class ImageFile extends CloudFile {
    ImageFile(double size) {
        super(size);
    }

    double calculateCost() {
        return size * 0.5;
    }
}

class VideoFile extends CloudFile {
    VideoFile(double size) {
        super(size);
    }

    double calculateCost() {
        return size * 1.5;
    }
}

class DocumentFile extends CloudFile {
    DocumentFile(double size) {
        super(size);
    }

    double calculateCost() {
        return size * 0.2;
    }
}

public class CloudStorageManagement {
    public static void main(String[] args) {
        CloudFile f1 = new ImageFile(100);
        CloudFile f2 = new VideoFile(200);
        CloudFile f3 = new DocumentFile(50);

        f1.displayCost();
        f2.displayCost();
        f3.displayCost();
    }
}
