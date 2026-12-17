package com.melhaivs.modpeque;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.damagesource.DamageSource;
// Si este import falla, prueba: net.minecraft.world.entity.projectile.AbstractArrow
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;

/**
 * Flecha de enderita: sirve con cualquier arma que dispare flechas (arco, ballesta, arcos de otros mods).
 * Se reconoce por custom_data {enderite_dp:"arrow"} en el item (el mismo que da el datapack).
 *  - Dano base x3 (el Poder del arma se suma al acertar, como siempre).
 *  - Al acertar, el tirador recibe Regeneracion III (5 s), Resistencia III (10 s) y se cura 4 corazones.
 *  - Infinidad: con una sola flecha basta (se devuelve al inventario y la flecha disparada no se recoge).
 */
public final class EnderiteArrow {
    public static final String TAG = "modpeque_earrow";

    // ---- AJUSTES ----
    static final double MULT_DANO = 3.0;
    static final int REGEN_TICKS = 5 * 20;     // Regeneracion III
    static final int REGEN_NIVEL = 2;          // 2 = nivel III
    static final int RESIST_TICKS = 10 * 20;   // Resistencia III
    static final int RESIST_NIVEL = 1;
    static final float CURA = 8.0F;            // 8 de vida = 4 corazones

    private EnderiteArrow() {}

    public static void register() {
        ServerEntityEvents.ENTITY_LOAD.register(EnderiteArrow::alCargar);
        ServerLivingEntityEvents.AFTER_DAMAGE.register(EnderiteArrow::alHerir);
    }

    static boolean esEnderita(ItemStack stack) {
        if (stack == null || stack.isEmpty()) return false;
        CustomData cd = stack.get(DataComponents.CUSTOM_DATA);
        return cd != null && "arrow".equals(cd.copyTag().getStringOr("enderite_dp", ""));
    }
}
