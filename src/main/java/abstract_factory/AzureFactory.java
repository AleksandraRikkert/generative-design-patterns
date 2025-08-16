package abstract_factory;

public class AzureFactory extends CloudFactory {
    @Override
    public ComputeInstance createCompute() {
        return new AzureCompute();
    }

    @Override
    public BlobStorage createStorage() {
        return new AzureBlobStorage();
    }
}
