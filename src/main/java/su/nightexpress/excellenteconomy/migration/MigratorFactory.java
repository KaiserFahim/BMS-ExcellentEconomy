package su.nightexpress.excellenteconomy.migration;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import su.nightexpress.excellenteconomy.EconomyPlugin;
import su.nightexpress.nightcore.util.ServerUtils;

import java.lang.reflect.InvocationTargetException;

public class MigratorFactory {

    @Nullable
    public static Migrator forVault(@NotNull EconomyPlugin plugin) {
        try {
            Class<?> economyClass = Class.forName("net.milkbowl.vault.economy.Economy", false,
                MigratorFactory.class.getClassLoader());
            Object economy = ServerUtils.serviceProvider(economyClass).orElse(null);
            if (economy == null) return null;

            Class<?> migratorClass = Class.forName(
                "su.nightexpress.excellenteconomy.migration.impl.VaultMigrator",
                true,
                MigratorFactory.class.getClassLoader()
            );

            return (Migrator) migratorClass.getConstructor(EconomyPlugin.class, economyClass)
                .newInstance(plugin, economy);
        }
        catch (ClassNotFoundException | NoSuchMethodException | InstantiationException | IllegalAccessException |
               InvocationTargetException | LinkageError exception) {
            return null;
        }
    }
}
