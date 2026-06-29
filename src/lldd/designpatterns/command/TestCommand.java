package lldd.designpatterns.command;

public class TestCommand {
}


class DesktopService {

    void provisionDesktop() {

    }

    void deleteDesktop() {

    }

    void powerOffDesktop() {

    }
}

interface HorizonCommand {
    void execute();
}

class DeleteDesktopCommand implements HorizonCommand {
    DesktopService desktopService;

    @Override
    public void execute() {
        System.out.println("Executing delete desktop");
        desktopService.deleteDesktop();
    }
}

class PowerOffDesktopCommand implements HorizonCommand {
    DesktopService desktopService;

    @Override
    public void execute() {
        System.out.println("Executing power off desktop");
        desktopService.powerOffDesktop();
    }
}

class CommandFactory {

    HorizonCommand getCommand(String taskType) {
        switch (taskType) {
            case "DELETE":
                new DeleteDesktopCommand();

            case "POWER_OFF":
                new PowerOffDesktopCommand();
            default:
                throw new IllegalArgumentException();
        }
    }
}