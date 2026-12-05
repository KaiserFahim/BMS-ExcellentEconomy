package su.nightexpress.excellenteconomy.currency;

import org.jspecify.annotations.NonNull;
import su.nightexpress.excellenteconomy.api.ExcellentEconomyAPI;
import su.nightexpress.excellenteconomy.currency.impl.AbstractCurrency;
import su.nightexpress.excellenteconomy.currency.impl.NormalCurrency;
import su.nightexpress.excellenteconomy.data.DataHandler;
import su.nightexpress.excellenteconomy.user.UserManager;

import java.lang.reflect.InvocationTargetException;
import java.nio.file.Path;

public class CurrencyFactory {

    private CurrencyFactory() {
    }

    @NonNull
    public static AbstractCurrency createEconomy(@NonNull Path path,
                                                 @NonNull String id,
                                                 @NonNull ExcellentEconomyAPI plugin,
                                                 @NonNull CurrencyManager currencyManager,
                                                 @NonNull DataHandler dataHandler,
                                                 @NonNull UserManager userManager) {
        try {
            Class<?> currencyClass = Class.forName(
                "su.nightexpress.excellenteconomy.currency.impl.EconomyCurrency",
                true,
                CurrencyFactory.class.getClassLoader()
            );

            return (AbstractCurrency) currencyClass.getConstructor(Path.class, String.class, ExcellentEconomyAPI.class,
                    CurrencyManager.class, DataHandler.class, UserManager.class)
                .newInstance(path, id, plugin, currencyManager, dataHandler, userManager);
        }
        catch (ClassNotFoundException | NoSuchMethodException | InstantiationException | IllegalAccessException |
               InvocationTargetException | LinkageError exception) {
            throw new IllegalStateException("Could not initialize the Vault economy integration.", exception);
        }
    }

    @NonNull
    public static AbstractCurrency createNormal(@NonNull Path path, @NonNull String id) {
        return new NormalCurrency(path, id);
    }
}
