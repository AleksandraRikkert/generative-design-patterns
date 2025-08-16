package abstract_factory;

public abstract class CloudFactory {

    abstract ComputeInstance createCompute();

    abstract public BlobStorage createStorage();
}
