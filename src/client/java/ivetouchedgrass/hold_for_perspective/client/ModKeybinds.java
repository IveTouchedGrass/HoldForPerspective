package ivetouchedgrass.hold_for_perspective.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;

public class ModKeybinds {
    public static KeyMapping TOGGLE_MOD;
    public static void registerKeybinds() {
        TOGGLE_MOD = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.hold_for_perspective.toggle",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_BACKSLASH,
                KeyMapping.Category.MISC
        ));
    }
}