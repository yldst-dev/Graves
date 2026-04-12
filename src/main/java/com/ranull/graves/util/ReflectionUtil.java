package com.ranull.graves.util;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class ReflectionUtil {

    private ReflectionUtil() {}

    public static void swingMainHand(Player player) {
        try {
            player.swingMainHand();
            return;
        } catch (Throwable ignored) {
        }

        try {
            Object entityPlayer = player.getClass().getMethod("getHandle").invoke(player);
            Object playerConnection = getConnection(entityPlayer);

            if (playerConnection == null) {
                return;
            }

            Class<?> packetClass = getLegacyClass("Packet");
            Class<?> packetPlayOutAnimationClass = getLegacyClass("PacketPlayOutAnimation");
            Class<?> entityClass = getLegacyClass("Entity");

            if (packetClass == null || packetPlayOutAnimationClass == null || entityClass == null) {
                return;
            }

            Method sendPacket = playerConnection.getClass().getMethod("sendPacket", packetClass);
            Object packetPlayOutAnimation = packetPlayOutAnimationClass
                    .getConstructor(entityClass, int.class)
                    .newInstance(entityPlayer, 0);

            sendPacket.invoke(playerConnection, packetPlayOutAnimation);
        } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException | NoSuchFieldException
                 | InstantiationException ignored) {
        }
    }

    private static Object getConnection(Object entityPlayer) throws IllegalAccessException, NoSuchFieldException {
        try {
            Field playerConnectionField = entityPlayer.getClass().getField("playerConnection");
            return playerConnectionField.get(entityPlayer);
        } catch (NoSuchFieldException ignored) {
            Field connectionField = entityPlayer.getClass().getField("connection");
            return connectionField.get(entityPlayer);
        }
    }

    private static Class<?> getLegacyClass(String clazz) {
        try {
            String[] packageParts = Bukkit.getServer().getClass().getPackage().getName().split("\\.");

            if (packageParts.length < 4) {
                return null;
            }

            return Class.forName("net.minecraft.server." + packageParts[3] + "." + clazz);
        } catch (ClassNotFoundException ignored) {
            return null;
        }
    }
}
