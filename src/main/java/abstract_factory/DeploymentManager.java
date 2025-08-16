package abstract_factory;

public class DeploymentManager {

    private ComputeInstance computeInstance;

    private BlobStorage blobStorage;

    public DeploymentManager(CloudFactory cloudFactory) {
        this.computeInstance = cloudFactory.createCompute();
        this.blobStorage = cloudFactory.createStorage();

        this.computeInstance.start();
    }

    public void saveFile(String name) {
        this.blobStorage.save(name);
    }

}
