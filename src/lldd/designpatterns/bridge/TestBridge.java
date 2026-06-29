package lldd.designpatterns.bridge;

public class TestBridge {

    public static void main(String[] args) {
        Storage storage = new S3Storage();
        File image = new Image(storage);
        image.save("/Arun");
    }
}

abstract class File {
    Storage storage;

    File(Storage storage) {
        this.storage = storage;
    }

    abstract void save(String file);
}

class Image extends File {

    Image(Storage storage) {
        super(storage);
    }

    @Override
    void save(String file) {
        storage.upload(file);
    }
}

interface Storage {
    void upload(String file);
}

class S3Storage implements Storage {

    @Override
    public void upload(String file) {
        System.out.println("Uploaded to S3");
    }
}

class AzureStorage implements Storage {

    @Override
    public void upload(String file) {
        System.out.println("Uploaded to Azure");
    }
}


