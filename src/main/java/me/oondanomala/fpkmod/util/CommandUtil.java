package me.oondanomala.fpkmod.util;

import net.minecraft.client.Minecraft;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommand;
import net.minecraft.command.NumberInvalidException;
import net.minecraft.util.BlockPos;
import net.minecraftforge.client.ClientCommandHandler;

public final class CommandUtil {
    private CommandUtil() {
    }

    /**
     * Equivalent to {@link Integer#parseInt(String)},
     * but will throw a {@link CommandSyntaxException} instead of a {@link NumberFormatException}.
     *
     * @param number The string to parse
     * @throws CommandSyntaxException If the given argument is not a valid integer.
     */
    public static int parseInt(String number) throws CommandSyntaxException {
        try {
            return Integer.parseInt(number);
        } catch (NumberFormatException e) {
            throw new CommandSyntaxException();
        }
    }

    /**
     * Equivalent to {@link CommandBase#parseDouble(String)},
     * but will throw a {@link CommandSyntaxException} instead of a {@link NumberInvalidException}.
     *
     * @param number The string to parse
     * @throws CommandSyntaxException If the given argument is not a valid double, or if said double isn't finite.
     */
    public static double parseDouble(String number) throws CommandSyntaxException {
        try {
            return CommandBase.parseDouble(number);
        } catch (NumberInvalidException e) {
            throw new CommandSyntaxException();
        }
    }

    /**
     * Equivalent to {@link CommandBase#parseBlockPos(net.minecraft.command.ICommandSender, String[], int, boolean) CommandBase.parseBlockPos()},
     * but will throw a {@link CommandSyntaxException} instead of a {@link NumberInvalidException}.
     *
     * @param args       The array with the coordinates
     * @param startIndex At what index of {@code args} the coordinates should start
     * @throws CommandSyntaxException         If the given arguments were not a valid {@link BlockPos}
     * @throws ArrayIndexOutOfBoundsException If {@code startIndex + 3 > args.length}
     */
    public static BlockPos parseBlockPos(String[] args, int startIndex) throws CommandSyntaxException {
        try {
            return CommandBase.parseBlockPos(Minecraft.getMinecraft().thePlayer, args, startIndex, true);
        } catch (NumberInvalidException e) {
            throw new CommandSyntaxException();
        }
    }

    /**
     * @param args       The array with the coordinates
     * @param startIndex At what index of {@code args} the coordinates should start
     * @throws ArrayIndexOutOfBoundsException if {@code startIndex + 3 > args.length}
     * @see #isValidDouble(String)
     */
    public static boolean isValidBlockPos(String[] args, int startIndex) {
        return isValidDouble(args[startIndex]) && isValidDouble(args[startIndex + 1]) && isValidDouble(args[startIndex + 2]);
    }

    /**
     * Returns <tt>true</tt> if the provided string is a valid coordinate double, and <tt>false</tt> otherwise.
     * That is, a finite double that can optionally start with {@code ~} to represent relative coordinates
     * (note that just "~" is also valid).
     *
     * @param number The string to check
     * @return Whether the provided string is a valid coordinate double.
     */
    public static boolean isValidDouble(String number) {
        if (number.startsWith("~")) {
            if (number.length() == 1) return true;
            number = number.substring(1);
        }
        try {
            double num = Double.parseDouble(number);
            return Double.isFinite(num);
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Registers the provided commands as client commands in {@link ClientCommandHandler}.
     *
     * @param commands The commands to register
     */
    public static void registerCommands(ICommand... commands) {
        for (ICommand command : commands) {
            ClientCommandHandler.instance.registerCommand(command);
        }
    }

    /**
     * Thrown when a generic error is encountered when executing a command.
     * The exception message will be displayed to the user.
     * <p>
     * Note: this exception is not intended for ordinary
     * exception handling and does not save stack traces!
     */
    public static class CommandException extends Exception {
        protected CommandException() {
            this(null);
        }

        public CommandException(String message) {
            super(message, null, false, false);
        }
    }

    /**
     * Thrown when the correct usage syntax of a command is not followed.
     * The command syntax will be shown to the user.
     * <p>
     * Note: this exception is not intended for ordinary
     * exception handling and does not save stack traces!
     */
    public static class CommandSyntaxException extends CommandException {
    }
}
