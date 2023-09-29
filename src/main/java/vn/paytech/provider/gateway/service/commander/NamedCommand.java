package vn.paytech.provider.gateway.service.commander;

/**
 * Command decorator class (for logging)
 */
public class NamedCommand implements Command {

	private final String name;

	private final Command command;

	public NamedCommand(String name, Command command) {
		this.name = name;
		this.command = command;
	}

	@Override
	public void execute() {
		command.execute();
	}

	public String getName() {
		return name;
	}

	public Command getCommand() {
		return command;
	}

}
