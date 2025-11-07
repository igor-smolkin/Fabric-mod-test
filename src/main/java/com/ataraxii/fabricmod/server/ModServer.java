package com.ataraxii.fabricmod.server;

import net.fabricmc.api.DedicatedServerModInitializer;

public class ModServer implements DedicatedServerModInitializer {

    @Override
    public void onInitializeServer() {
        System.out.println("Message Mod серверная часть готова");
    }
}
