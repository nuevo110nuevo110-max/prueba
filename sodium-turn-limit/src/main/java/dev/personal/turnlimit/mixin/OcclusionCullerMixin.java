package dev.personal.turnlimit.mixin;

import dev.personal.turnlimit.Config;
import dev.personal.turnlimit.TurnNode;
import dev.personal.turnlimit.TurnState;
import net.caffeinemc.mods.sodium.client.render.chunk.RenderSection;
import net.caffeinemc.mods.sodium.client.render.chunk.occlusion.OcclusionCuller;
import net.caffeinemc.mods.sodium.client.util.collections.ReadQueue;
import net.caffeinemc.mods.sodium.client.util.collections.WriteQueue;
import net.minecraft.core.SectionPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(OcclusionCuller.class)
public class OcclusionCullerMixin {
    @Shadow
    private int token;
    @Shadow
    private boolean useOcclusionCulling;

    /** Seccion cuyos vecinos se estan visitando. */
    @Unique
    private RenderSection turnlimit$parent;

    @Inject(method = "visitNeighbors", at = @At("HEAD"))
    private void turnlimit$enter(WriteQueue<RenderSection> queue, RenderSection section, int wide, int regular,
                                 int local, SectionPos origin, CallbackInfo ci) {
        this.turnlimit$parent = section;
        ((TurnNode) section).turnlimit$state().ensureStarted(this.token);
    }

    @Inject(method = "visitNeighbors", at = @At("RETURN"))
    private void turnlimit$leave(WriteQueue<RenderSection> queue, RenderSection section, int wide, int regular,
                                 int local, SectionPos origin, CallbackInfo ci) {
        this.turnlimit$parent = null;
    }

    @Inject(method = "visitNode", at = @At("HEAD"))
    private void turnlimit$track(WriteQueue<RenderSection> queue, RenderSection section, int direction,
                                 boolean local, boolean regular, boolean wide, CallbackInfo ci) {
        RenderSection parent = this.turnlimit$parent;
        TurnState parentState = parent == null ? null : ((TurnNode) parent).turnlimit$state();
        boolean parentEmpty = parent != null && parent.isInvisible();

        ((TurnNode) section).turnlimit$state().reach(parentState, direction, parentEmpty, this.token);
    }

    /** Salta las secciones que necesitan demasiados giros: no se dibujan ni se exploran desde ellas. */
    @Redirect(method = "processQueue", at = @At(value = "INVOKE",
            target = "Lnet/caffeinemc/mods/sodium/client/util/collections/ReadQueue;dequeue()Ljava/lang/Object;"))
    private Object turnlimit$skip(ReadQueue<RenderSection> queue) {
        int maxTurns = Config.maxTurns();
        RenderSection section;
        while ((section = queue.dequeue()) != null) {
            if (!this.useOcclusionCulling || maxTurns < 0
                    || ((TurnNode) section).turnlimit$state().allowed(this.token, maxTurns)) {
                break;
            }
        }
        return section;
    }
}
