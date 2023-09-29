package vn.paytech.provider.gateway.service.commander;

@FunctionalInterface
public interface Command {

	void execute();

	public static NamedCommand skip() {
		return new NamedCommand("Skip command", () -> {
		});
	}
	
	public static NamedCommand skip(String name) {
		return new NamedCommand("Skip command : " + name, () -> {
		});
	}

}
