package dev.personal.turnlimit.mixin;

import dev.personal.turnlimit.TurnNode;
import dev.personal.turnlimit.TurnState;
import net.caffeinemc.mods.sodium.client.render.chunk.RenderSection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(RenderSection.class)
public class RenderSectionMixin implements TurnNode {
    @Unique
    private final TurnState turnlimit$state = new TurnState();

    @Override
    public TurnState turnlimit$state() {
        return this.turnlimit$state;
    }
}
