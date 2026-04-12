package dev.cwhead.GravesX.util;

import com.ranull.graves.util.Base64Util;
import com.ranull.skulltextureapi.SkullTextureAPI;
import org.bukkit.Bukkit;
import org.bukkit.block.Skull;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.plugin.Plugin;
import org.bukkit.profile.PlayerProfile;
import org.bukkit.profile.PlayerTextures;

import java.lang.reflect.Method;
import java.net.URL;
import java.util.UUID;

public class SkinTextureUtil_post_1_21_9 {

    private SkinTextureUtil_post_1_21_9() {}

    private static PlayerProfile createProfileWithTexture(String name, String textureValue) {
        return createProfileFromTextureString(UUID.randomUUID(), name, textureValue);
    }

    public static void setSkullBlockTexture(Skull skull, String name, String base64) {
        try {
            PlayerProfile profile = createProfileWithTexture(name, base64);
            applySkullProfile(skull, profile);
        } catch (Throwable t) {
            Bukkit.getLogger().warning("Failed to set Skull texture: " + t);
            t.printStackTrace();
        }
    }

    public static void setSkullBlockTexture(SkullMeta skullMeta, String name, String base64) {
        try {
            PlayerProfile profile = createProfileWithTexture(name, base64);
            applySkullMetaProfile(skullMeta, profile);
        } catch (Throwable t) {
            Bukkit.getLogger().warning("Failed to set SkullMeta texture: " + t);
            t.printStackTrace();
        }
    }

    public static String getTexture(Entity entity) {
        if (entity instanceof Player player) {
            PlayerProfile profile = player.getPlayerProfile();
            if (profile.getTextures().getSkin() != null) {
                return profile.getTextures().getSkin().toString();
            }
        } else {
            Plugin api = Bukkit.getPluginManager().getPlugin("SkullTextureAPI");
            if (api instanceof SkullTextureAPI && api.isEnabled()) {
                try {
                    String base64 = SkullTextureAPI.getTexture(entity);
                    if (base64 != null && !base64.isEmpty()) {
                        return base64;
                    }
                } catch (NoSuchMethodError ignored) {
                }
            }
        }
        return null;
    }

    public static PlayerProfile getPlayerProfile(Player player) {
        return player.getPlayerProfile();
    }

    public static PlayerProfile createProfileFromTextureString(UUID uuid, String name, String textureOrBase64OrHash) {
        PlayerProfile profile = createProfile(uuid, name);

        try {
            if (textureOrBase64OrHash == null || textureOrBase64OrHash.isEmpty()) {
                return profile;
            }

            String s = textureOrBase64OrHash.trim();

            if (s.startsWith("http://") || s.startsWith("https://")) {
                PlayerTextures textures = profile.getTextures();
                textures.setSkin(new URL(s));
                profile.setTextures(textures);
                return profile;
            }

            if (s.matches("^[0-9a-fA-F]{32,}$")) {
                PlayerTextures textures = profile.getTextures();
                textures.setSkin(new URL("https://textures.minecraft.net/texture/" + s));
                profile.setTextures(textures);
                return profile;
            }

            URL url = Base64Util.extractSkinURL(s);
            if (url != null) {
                PlayerTextures textures = profile.getTextures();
                textures.setSkin(url);
                profile.setTextures(textures);
            }
        } catch (Throwable t) {
            Bukkit.getLogger().warning("Failed to build PlayerProfile from texture: " + t);
            t.printStackTrace();
        }

        return profile;
    }

    private static PlayerProfile createProfile(UUID uuid, String name) {
        try {
            Method createProfileMethod = Bukkit.class.getMethod("createProfile", UUID.class, String.class);
            return (PlayerProfile) createProfileMethod.invoke(null, uuid, name);
        } catch (ReflectiveOperationException ignored) {
            return Bukkit.createPlayerProfile(uuid, name);
        }
    }

    private static void applySkullProfile(Skull skull, PlayerProfile profile) throws ReflectiveOperationException {
        try {
            Class<?> paperProfileClass = Class.forName("com.destroystokyo.paper.profile.PlayerProfile");
            Class<?> resolvableProfileClass = Class.forName("io.papermc.paper.datacomponent.item.ResolvableProfile");
            Method resolvableProfileFactory = resolvableProfileClass.getMethod("resolvableProfile", paperProfileClass);
            Method setProfileMethod = skull.getClass().getMethod("setProfile", resolvableProfileClass);

            if (!paperProfileClass.isInstance(profile)) {
                throw new NoSuchMethodException();
            }

            Object resolvableProfile = resolvableProfileFactory.invoke(null, profile);

            setProfileMethod.invoke(skull, resolvableProfile);
            return;
        } catch (ClassNotFoundException | NoSuchMethodException ignored) {
        }

        try {
            Class<?> paperProfileClass = Class.forName("com.destroystokyo.paper.profile.PlayerProfile");

            if (!paperProfileClass.isInstance(profile)) {
                throw new NoSuchMethodException();
            }

            Method setPlayerProfileMethod = skull.getClass().getMethod("setPlayerProfile", paperProfileClass);
            setPlayerProfileMethod.invoke(skull, profile);
        } catch (NoSuchMethodException ignored) {
            skull.setOwnerProfile(profile);
        }
    }

    private static void applySkullMetaProfile(SkullMeta skullMeta, PlayerProfile profile) {
        try {
            Class<?> paperProfileClass = Class.forName("com.destroystokyo.paper.profile.PlayerProfile");

            if (!paperProfileClass.isInstance(profile)) {
                throw new NoSuchMethodException();
            }

            Method setPlayerProfileMethod = skullMeta.getClass().getMethod("setPlayerProfile", paperProfileClass);
            setPlayerProfileMethod.invoke(skullMeta, profile);
            return;
        } catch (ReflectiveOperationException ignored) {
        }

        try {
            skullMeta.setOwnerProfile(profile);
        } catch (NoSuchMethodError ignored) {
        }
    }
}
