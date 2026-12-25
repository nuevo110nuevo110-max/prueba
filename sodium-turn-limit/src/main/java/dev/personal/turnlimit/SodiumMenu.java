package dev.personal.turnlimit;

import net.caffeinemc.mods.sodium.api.config.ConfigEntryPoint;
import net.caffeinemc.mods.sodium.api.config.option.OptionFlag;
import net.caffeinemc.mods.sodium.api.config.structure.ConfigBuilder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

/** Pagina propia dentro del menu de video de Sodium. */
public class SodiumMenu implements ConfigEntryPoint {
    @Override
    public void registerConfigLate(ConfigBuilder builder) {
        builder.registerOwnModOptions()
                .addPage(builder.createOptionPage()
                        .setName(Component.literal("Chunks"))
                        .addOptionGroup(builder.createOptionGroup()
                                .addOption(builder
                                        .createEnumOption(Identifier.fromNamespaceAndPath("sodium_turn_limit", "culling"), Mode.class)
                                        .setName(Component.literal("Advanced Chunk Culling"))
                                        .setTooltip(Component.literal("Dibuja menos secciones que probablemente no se ven. "
                                                + "Aggressive recorta mas; si ves huecos en el terreno, usa Normal o Conservative."))
                                        .setElementNameProvider(mode -> Component.literal(mode.label))
                                        .setDefaultValue(Mode.AGGRESSIVE)
                                        .setBinding(mode -> Config.setMaxTurns(mode.maxTurns),
                                                () -> Mode.of(Config.maxTurns()))
                                        .setStorageHandler(Config::save)
                                        .setFlags(OptionFlag.REQUIRES_RENDERER_UPDATE))));
    }
}
