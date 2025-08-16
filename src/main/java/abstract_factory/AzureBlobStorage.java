package abstract_factory;

public class AzureBlobStorage extends BlobStorage {

    @Override
    public void save(String name) {
        System.out.printf("Сохранен файл \"%s\" \n", name);
    }
}
