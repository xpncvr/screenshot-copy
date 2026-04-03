package xpncvr.screenshot.copy.mixin;


import com.mojang.blaze3d.platform.NativeImage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.File;
import java.io.IOException;

import static xpncvr.screenshot.copy.Main.copyImageToClipboard;


@Mixin(NativeImage.class)
public abstract class NativeImageMixin {

    @Inject(
            method = "writeToFile(Ljava/io/File;)V",
            at = @At("TAIL")
    )
    private void onWriteFile(File file, CallbackInfo ci) throws IOException {
        copyImageToClipboard(file.toPath());
    }

}