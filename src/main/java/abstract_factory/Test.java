package abstract_factory;

public class Test {
    public static void main(String[] args) {

        DeploymentManager deploymentManager = null;

        switch (args[0]) {
            case "AWS" :
               deploymentManager = new DeploymentManager(new AwsFactory());
                break;
            case "AZURE" :
                deploymentManager = new DeploymentManager(new AzureFactory());
                break;
            default:
                System.out.println("Такого облачного провайдера не существует");
                return;
        }
        deploymentManager.saveFile("test.txt");
    }
}
