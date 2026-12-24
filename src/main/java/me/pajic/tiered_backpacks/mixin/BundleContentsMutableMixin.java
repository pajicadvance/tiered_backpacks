package me.pajic.tiered_backpacks.mixin;

//? <26.1 {

/*import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import me.pajic.tiered_backpacks.util.BackpackUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BundleContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BundleContents.Mutable.class)
public class BundleContentsMutableMixin {

    @ModifyReturnValue(
            method = "getMaxAmountToAdd",
            at = @At("RETURN")
    )
    private int preventBackpackInsertion(int original, @Local(argsOnly = true) ItemStack itemToAdd) {
        return BackpackUtil.isValidContainerHolder(itemToAdd) ? 0 : original;
    }
}
*///?}
