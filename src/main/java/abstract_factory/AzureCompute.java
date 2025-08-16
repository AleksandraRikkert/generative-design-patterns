package abstract_factory;

public class AzureCompute extends ComputeInstance {

    @Override
    public void start() {
        System.out.println("Запущен AZURE");
    }
}
