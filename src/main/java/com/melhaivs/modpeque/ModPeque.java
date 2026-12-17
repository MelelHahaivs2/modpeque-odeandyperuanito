package com.melhaivs.modpeque;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ModPeque implements ModInitializer {
    public static final String MOD_ID = "modpeque";
    public static final Logger LOG = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOG.info("[modpeque] cargado");
    }
}
