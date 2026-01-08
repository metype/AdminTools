package com.metype.admintools.command;

import com.metype.admintools.utils.CommandUtils;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import me.lucko.fabric.api.permissions.v0.Permissions;
import net.minecraft.server.command.ServerCommandSource;

import java.util.List;

import static com.metype.admintools.Permission.BAN_COMMAND_PERMISSION;
import static net.minecraft.server.command.CommandManager.literal;

public class BanCommand implements ICommand {
    @Override
    public List<LiteralArgumentBuilder<ServerCommandSource>> build() {
        LiteralArgumentBuilder<ServerCommandSource> banCommand = literal("ban")
                .requires(Permissions.require(BAN_COMMAND_PERMISSION));

        banCommand.executes(this::execute);

        return List.of(banCommand);
    }

    @Override
    public int execute(CommandContext<ServerCommandSource> context) throws CommandSyntaxException {

        return CommandUtils.COMMAND_SUCCESS;
    }
}
