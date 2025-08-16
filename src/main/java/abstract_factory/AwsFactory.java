package abstract_factory;

public class AwsFactory extends CloudFactory {

    @Override
    public ComputeInstance createCompute() {
        return new AwsCompute();
    }

    @Override
    public BlobStorage createStorage() {
        return new AwsBlobStorage();
    }
}
