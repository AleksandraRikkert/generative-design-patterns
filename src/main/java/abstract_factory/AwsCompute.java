package abstract_factory;

public class AwsCompute extends ComputeInstance{

    @Override
    public void start() {
        System.out.println("Запущен AWS");
    }
}
