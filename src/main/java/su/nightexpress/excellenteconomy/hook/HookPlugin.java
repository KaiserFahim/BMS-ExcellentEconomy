package su.nightexpress.excellenteconomy.hook;

import su.nightexpress.nightcore.util.Plugins;

public class HookPlugin {

    private HookPlugin() {
    }

    public static final String PLAYER_POINTS = "PlayerPoints";
    public static final String VAULT         = "Vault";

    public static boolean isVaultAvailable() {
        if (!Plugins.isInstalled(VAULT)) return false;

        try {
            Class.forName("net.milkbowl.vault.economy.Economy", false, HookPlugin.class.getClassLoader());
            return true;
        }
        catch (ClassNotFoundException | LinkageError exception) {
            return false;
        }
    }
}
