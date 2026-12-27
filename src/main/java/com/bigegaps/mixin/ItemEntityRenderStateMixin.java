package com.bigegaps.mixin;

import com.bigegaps.BigState;
import net.minecraft.client.renderer.entity.state.ItemEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(ItemEntityRenderState.class)
public class ItemEntityRenderStateMixin implements BigState {
    @Unique private boolean bigegaps$big;

    @Override public boolean bigegaps$isBig() { return bigegaps$big; }
    @Override public void bigegaps$setBig(boolean big) { bigegaps$big = big; }
}
