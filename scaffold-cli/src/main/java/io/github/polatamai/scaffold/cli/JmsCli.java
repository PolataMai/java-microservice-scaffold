package io.github.polatamai.scaffold.cli;

import picocli.CommandLine;
import picocli.CommandLine.Command;

@Command(
        name = "jms",
        description = "Generate a runnable DDD-first Java microservice.",
        mixinStandardHelpOptions = true,
        version = "jms 0.1.0",
        subcommands = {CreateCommand.class, FeaturesCommand.class}
)
public final class JmsCli implements Runnable {

    @Override
    public void run() {
        CommandLine.usage(this, System.out);
    }

    public static void main(String[] args) {
        CommandLine commandLine = new CommandLine(new JmsCli());
        commandLine.setExecutionExceptionHandler((exception, ignored, parseResult) -> {
            commandLine.getErr().println("Error: " + exception.getMessage());
            return 1;
        });
        int exitCode = commandLine.execute(args);
        System.exit(exitCode);
    }
}
