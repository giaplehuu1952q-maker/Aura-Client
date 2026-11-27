package vn.auraclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

public final class AuraClient implements ClientModInitializer {
    public static final List<Module> MODULES = new ArrayList<>();
    private static KeyMapping menuKey;
    private static boolean wasDown;

    @Override
    public void onInitializeClient() {
        registerModules();
        menuKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
            "key.auraclient.menu", GLFW.GLFW_KEY_LEFT_ALT,
            KeyMapping.Category.create(ResourceLocation.fromNamespaceAndPath("auraclient", "main"))
        ));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            boolean down = menuKey.isDown();
            if (down && !wasDown && client.player != null) client.setScreen(new AuraScreen());
            wasDown = down;
        });
        HudRenderCallback.EVENT.register((graphics, tickCounter) -> renderHud(graphics));
    }

    private static void registerModules() {
        add("Block ESP", "Block ESP module entry from the reference client catalog.", Module.Category.RENDER);
        add("ESP", "ESP module entry from the reference client catalog.", Module.Category.RENDER);
        add("Freelook", "Freelook module entry from the reference client catalog.", Module.Category.RENDER);
        add("Fullbright", "Fullbright module entry from the reference client catalog.", Module.Category.RENDER);
        add("Glow ESP", "Glow ESP module entry from the reference client catalog.", Module.Category.RENDER);
        add("Hole ESP", "Hole ESP module entry from the reference client catalog.", Module.Category.RENDER);
        add("Item ESP", "Item ESP module entry from the reference client catalog.", Module.Category.RENDER);
        add("Low Health Warning", "Low Health Warning module entry from the reference client catalog.", Module.Category.RENDER);
        add("Nametags", "Nametags module entry from the reference client catalog.", Module.Category.RENDER);
        add("No Render", "No Render module entry from the reference client catalog.", Module.Category.RENDER);
        add("Pearl Trajectory", "Pearl Trajectory module entry from the reference client catalog.", Module.Category.RENDER);
        add("Spawner Nametags", "Spawner Nametags module entry from the reference client catalog.", Module.Category.RENDER);
        add("Time Changer", "Time Changer module entry from the reference client catalog.", Module.Category.RENDER);
        add("Tracers", "Tracers module entry from the reference client catalog.", Module.Category.RENDER);
        add("Trajectories", "Trajectories module entry from the reference client catalog.", Module.Category.RENDER);
        add("Waypoints", "Waypoints module entry from the reference client catalog.", Module.Category.RENDER);
        add("Xray", "Xray module entry from the reference client catalog.", Module.Category.RENDER);
        add("Anti Ghost Block", "Anti Ghost Block module entry from the reference client catalog.", Module.Category.MISC);
        add("Area Miner", "Area Miner module entry from the reference client catalog.", Module.Category.MISC);
        add("Auto Clicker", "Auto Clicker module entry from the reference client catalog.", Module.Category.MISC);
        add("Auto Eat", "Auto Eat module entry from the reference client catalog.", Module.Category.MISC);
        add("Auto Reconnect", "Auto Reconnect module entry from the reference client catalog.", Module.Category.MISC);
        add("Block Notifier", "Block Notifier module entry from the reference client catalog.", Module.Category.MISC);
        add("Chat Macro", "Chat Macro module entry from the reference client catalog.", Module.Category.MISC);
        add("Coord Snapper", "Coord Snapper module entry from the reference client catalog.", Module.Category.MISC);
        add("Fast Use", "Fast Use module entry from the reference client catalog.", Module.Category.MISC);
        add("Freecam", "Freecam module entry from the reference client catalog.", Module.Category.MISC);
        add("Legit Auto Tool", "Legit Auto Tool module entry from the reference client catalog.", Module.Category.MISC);
        add("Name Protect", "Name Protect module entry from the reference client catalog.", Module.Category.MISC);
        add("No Inv Leak", "No Inv Leak module entry from the reference client catalog.", Module.Category.MISC);
        add("Skin Change", "Skin Change module entry from the reference client catalog.", Module.Category.MISC);
        add("Slow Swing", "Slow Swing module entry from the reference client catalog.", Module.Category.MISC);
        add("Spam", "Spam module entry from the reference client catalog.", Module.Category.MISC);
        add("Weather Notifier", "Weather Notifier module entry from the reference client catalog.", Module.Category.MISC);
        add("Anti Trap", "Anti Trap module entry from the reference client catalog.", Module.Category.DONUT);
        add("Anti Vanish", "Anti Vanish module entry from the reference client catalog.", Module.Category.DONUT);
        add("Auto Relog", "Auto Relog module entry from the reference client catalog.", Module.Category.DONUT);
        add("Easy Place", "Easy Place module entry from the reference client catalog.", Module.Category.DONUT);
        add("Fake Stats", "Fake Stats module entry from the reference client catalog.", Module.Category.DONUT);
        add("Goliath RTP", "Goliath RTP module entry from the reference client catalog.", Module.Category.DONUT);
        add("Netherite Finder", "Netherite Finder module entry from the reference client catalog.", Module.Category.DONUT);
        add("Player Detection", "Player Detection module entry from the reference client catalog.", Module.Category.DONUT);
        add("Schematic Builder", "Schematic Builder module entry from the reference client catalog.", Module.Category.DONUT);
        add("Spawner Notifier", "Spawner Notifier module entry from the reference client catalog.", Module.Category.DONUT);
        add("Spawner Protect", "Spawner Protect module entry from the reference client catalog.", Module.Category.DONUT);
        add("Staff List", "Staff List module entry from the reference client catalog.", Module.Category.DONUT);
        add("Staff Live", "Staff Live module entry from the reference client catalog.", Module.Category.DONUT);
        add("AH Sell", "AH Sell module entry from the reference client catalog.", Module.Category.MACRO);
        add("AH Sniper", "AH Sniper module entry from the reference client catalog.", Module.Category.MACRO);
        add("Auto Sell", "Auto Sell module entry from the reference client catalog.", Module.Category.MACRO);
        add("Order AH Trader", "Order AH Trader module entry from the reference client catalog.", Module.Category.MACRO);
        add("Order Dropper", "Order Dropper module entry from the reference client catalog.", Module.Category.MACRO);
        add("Panic Pay", "Panic Pay module entry from the reference client catalog.", Module.Category.MACRO);
        add("TP Macro", "TP Macro module entry from the reference client catalog.", Module.Category.MACRO);
        add("Tpahere Kill Bot", "Tpahere Kill Bot module entry from the reference client catalog.", Module.Category.MACRO);
        add("Air Stuck", "Air Stuck module entry from the reference client catalog.", Module.Category.MOVEMENT);
        add("Auto Jump", "Auto Jump module entry from the reference client catalog.", Module.Category.MOVEMENT);
        add("Auto Walk", "Auto Walk module entry from the reference client catalog.", Module.Category.MOVEMENT);
        add("Boat Fly", "Boat Fly module entry from the reference client catalog.", Module.Category.MOVEMENT);
        add("Boat Noclip", "Boat Noclip module entry from the reference client catalog.", Module.Category.MOVEMENT);
        add("Click TP", "Click TP module entry from the reference client catalog.", Module.Category.MOVEMENT);
        add("Donut NoFall", "Donut NoFall module entry from the reference client catalog.", Module.Category.MOVEMENT);
        add("Elytra Fly", "Elytra Fly module entry from the reference client catalog.", Module.Category.MOVEMENT);
        add("Elytra Swap", "Elytra Swap module entry from the reference client catalog.", Module.Category.MOVEMENT);
        add("Entity Control", "Entity Control module entry from the reference client catalog.", Module.Category.MOVEMENT);
        add("Entity Speed", "Entity Speed module entry from the reference client catalog.", Module.Category.MOVEMENT);
        add("Fly", "Fly module entry from the reference client catalog.", Module.Category.MOVEMENT);
        add("Jesus", "Jesus module entry from the reference client catalog.", Module.Category.MOVEMENT);
        add("No Jump Delay", "No Jump Delay module entry from the reference client catalog.", Module.Category.MOVEMENT);
        add("Sneak", "Sneak module entry from the reference client catalog.", Module.Category.MOVEMENT);
        add("Speed", "Speed module entry from the reference client catalog.", Module.Category.MOVEMENT);
        add("Spider", "Spider module entry from the reference client catalog.", Module.Category.MOVEMENT);
        add("Sprint", "Sprint module entry from the reference client catalog.", Module.Category.MOVEMENT);
        add("Trident Boost", "Trident Boost module entry from the reference client catalog.", Module.Category.MOVEMENT);
        add("Trident Util", "Trident Util module entry from the reference client catalog.", Module.Category.MOVEMENT);
        add("Aim Assist", "Aim Assist module entry from the reference client catalog.", Module.Category.COMBAT);
        add("Anchor Aura", "Anchor Aura module entry from the reference client catalog.", Module.Category.COMBAT);
        add("Anchor Macro", "Anchor Macro module entry from the reference client catalog.", Module.Category.COMBAT);
        add("Auto City", "Auto City module entry from the reference client catalog.", Module.Category.COMBAT);
        add("Auto Inventory Totem", "Auto Inventory Totem module entry from the reference client catalog.", Module.Category.COMBAT);
        add("Auto Totem", "Auto Totem module entry from the reference client catalog.", Module.Category.COMBAT);
        add("Auto Trap", "Auto Trap module entry from the reference client catalog.", Module.Category.COMBAT);
        add("Crystal Aura", "Crystal Aura module entry from the reference client catalog.", Module.Category.COMBAT);
        add("Crystal Macro", "Crystal Macro module entry from the reference client catalog.", Module.Category.COMBAT);
        add("Crystal Optimizer", "Crystal Optimizer module entry from the reference client catalog.", Module.Category.COMBAT);
        add("Crystal PvP Bot", "Crystal PvP Bot module entry from the reference client catalog.", Module.Category.COMBAT);
        add("Fake Lag", "Fake Lag module entry from the reference client catalog.", Module.Category.COMBAT);
        add("FastXP", "FastXP module entry from the reference client catalog.", Module.Category.COMBAT);
        add("Friend Guard", "Friend Guard module entry from the reference client catalog.", Module.Category.COMBAT);
        add("Hover Totem", "Hover Totem module entry from the reference client catalog.", Module.Category.COMBAT);
        add("Jump Reset", "Jump Reset module entry from the reference client catalog.", Module.Category.COMBAT);
        add("Key Throw", "Key Throw module entry from the reference client catalog.", Module.Category.COMBAT);
        add("Kill Aura", "Kill Aura module entry from the reference client catalog.", Module.Category.COMBAT);
        add("Knockback Delay", "Knockback Delay module entry from the reference client catalog.", Module.Category.COMBAT);
        add("Mace", "Mace module entry from the reference client catalog.", Module.Category.COMBAT);
        add("Shield Breaker", "Shield Breaker module entry from the reference client catalog.", Module.Category.COMBAT);
        add("Spear Swap", "Spear Swap module entry from the reference client catalog.", Module.Category.COMBAT);
        add("Sword PvP Bot", "Sword PvP Bot module entry from the reference client catalog.", Module.Category.COMBAT);
        add("Triggerbot", "Triggerbot module entry from the reference client catalog.", Module.Category.COMBAT);
        add("W Tap", "W Tap module entry from the reference client catalog.", Module.Category.COMBAT);
        add("Discord Presence", "Discord Presence module entry from the reference client catalog.", Module.Category.ANUBIS_CLIENT);
        add("Hotkeys", "Hotkeys module entry from the reference client catalog.", Module.Category.ANUBIS_CLIENT);
        add("HUD", "HUD module entry from the reference client catalog.", Module.Category.ANUBIS_CLIENT);
        add("Performance", "Performance module entry from the reference client catalog.", Module.Category.ANUBIS_CLIENT);
        add("Radar", "Radar module entry from the reference client catalog.", Module.Category.ANUBIS_CLIENT);
        add("Region Map", "Region Map module entry from the reference client catalog.", Module.Category.ANUBIS_CLIENT);
        add("Spotify HUD", "Spotify HUD module entry from the reference client catalog.", Module.Category.ANUBIS_CLIENT);
        add("Amethyst Bypass", "Amethyst Bypass module entry from the reference client catalog.", Module.Category.BASE_FINDING);
        add("Better Sus Chunk", "Better Sus Chunk module entry from the reference client catalog.", Module.Category.BASE_FINDING);
        add("Block Entity Debug", "Block Entity Debug module entry from the reference client catalog.", Module.Category.BASE_FINDING);
        add("Chunk Scanner", "Chunk Scanner module entry from the reference client catalog.", Module.Category.BASE_FINDING);
        add("Elytra Autopilot", "Elytra Autopilot module entry from the reference client catalog.", Module.Category.BASE_FINDING);
        add("Light Debug", "Light Debug module entry from the reference client catalog.", Module.Category.BASE_FINDING);
        add("Media Base Finder", "Media Base Finder module entry from the reference client catalog.", Module.Category.BASE_FINDING);
        add("Player Bypass", "Player Bypass module entry from the reference client catalog.", Module.Category.BASE_FINDING);
        add("Storage ESP Bypass", "Storage ESP Bypass module entry from the reference client catalog.", Module.Category.BASE_FINDING);
        add("Sus Chunk Finder", "Sus Chunk Finder module entry from the reference client catalog.", Module.Category.BASE_FINDING);
        add("Tunnel Base Finder", "Tunnel Base Finder module entry from the reference client catalog.", Module.Category.BASE_FINDING);
        add("3D Character", "3D Character module entry from the reference client catalog.", Module.Category.VISUALS);
        add("3D Hand", "3D Hand module entry from the reference client catalog.", Module.Category.VISUALS);
        add("Atmosphere", "Atmosphere module entry from the reference client catalog.", Module.Category.VISUALS);
        add("Block Overlay", "Block Overlay module entry from the reference client catalog.", Module.Category.VISUALS);
        add("Color Grading", "Color Grading module entry from the reference client catalog.", Module.Category.VISUALS);
        add("CS Knife", "CS Knife module entry from the reference client catalog.", Module.Category.VISUALS);
        add("Custom Crosshair", "Custom Crosshair module entry from the reference client catalog.", Module.Category.VISUALS);
        add("Custom FOV", "Custom FOV module entry from the reference client catalog.", Module.Category.VISUALS);
        add("Custom Glint", "Custom Glint module entry from the reference client catalog.", Module.Category.VISUALS);
        add("Floating Relics", "Floating Relics module entry from the reference client catalog.", Module.Category.VISUALS);
        add("Hand Aura", "Hand Aura module entry from the reference client catalog.", Module.Category.VISUALS);
        add("Hand Pose", "Hand Pose module entry from the reference client catalog.", Module.Category.VISUALS);
        add("Hit Particles", "Hit Particles module entry from the reference client catalog.", Module.Category.VISUALS);
        add("Jump Circles", "Jump Circles module entry from the reference client catalog.", Module.Category.VISUALS);
        add("Motion Blur", "Motion Blur module entry from the reference client catalog.", Module.Category.VISUALS);
        add("Particles", "Particles module entry from the reference client catalog.", Module.Category.VISUALS);
        add("Pharaoh Headdress", "Pharaoh Headdress module entry from the reference client catalog.", Module.Category.VISUALS);
        add("Swing Animation", "Swing Animation module entry from the reference client catalog.", Module.Category.VISUALS);
        add("Target ESP", "Target ESP module entry from the reference client catalog.", Module.Category.VISUALS);
        add("Totem Spirit", "Totem Spirit module entry from the reference client catalog.", Module.Category.VISUALS);
        add("Zoom", "Zoom module entry from the reference client catalog.", Module.Category.VISUALS);
    }

    private static void add(String name, String desc, Module.Category cat) {
        MODULES.add(new Module(name, desc, cat));
    }

    private static void renderHud(GuiGraphics g) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.options.hideGui) return;
        int y = 8;
        g.drawString(mc.font, "AURA CLIENT", 8, y, 0xFFB78CFF, true);
        y += 12;
        for (Module m : MODULES) {
            if (m.enabled) {
                g.drawString(mc.font, m.name, 8, y, 0xFFE9DFFF, true);
                y += 10;
            }
        }
    }
}
