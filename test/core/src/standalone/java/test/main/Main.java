package test.main;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import test.TestClass;

import java.util.Arrays;

import static com.mojang.brigadier.builder.LiteralArgumentBuilder.literal;

public class Main {
    static void main(String[] args) throws CommandSyntaxException {
        String command = String.join(" ", Arrays.asList(args));
        run(command);
    }

    public static void run(String command) throws CommandSyntaxException {
        CommandDispatcher<Object> dispatcher = new CommandDispatcher<>();
        dispatcher.register(literal("something").executes(_ -> new TestClass().doSomething()));
        dispatcher.execute(command, null);
    }

    public static void standaloneApi() {
        System.out.println("STANDALONE");
    }
}
