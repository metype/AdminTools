package com.metype.admintools.utils;

import net.minecraft.server.MinecraftServer;

@FunctionalInterface
public interface TickAction {
    boolean execute(MinecraftServer server);
}