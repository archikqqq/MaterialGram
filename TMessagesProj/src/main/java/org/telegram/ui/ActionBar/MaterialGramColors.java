package org.telegram.ui.ActionBar;

import android.os.Build;

import androidx.core.graphics.ColorUtils;

import com.exteragram.messenger.utils.ui.MonetUtils;

import org.telegram.messenger.ApplicationLoader;

public enum MaterialGramColors {
    SURFACE_CONTAINER_LOWEST(android.R.color.system_surface_container_lowest_light,
        android.R.color.system_surface_container_lowest_dark, 0xFFFFFFFF, 0xFF121417, 0xFF000000),
    SURFACE_CONTAINER_LOW(android.R.color.system_surface_container_low_light,
        android.R.color.system_surface_container_low_dark, 0xFFF4F3F8, 0xFF191B1F, 0xFF0E0E10),
    SURFACE_CONTAINER(android.R.color.system_surface_container_light,
        android.R.color.system_surface_container_dark, 0xFFEEEDF3, 0xFF1E2125, 0xFF101012),
    SURFACE_CONTAINER_HIGH(android.R.color.system_surface_container_high_light,
        android.R.color.system_surface_container_high_dark, 0xFFE9E7ED, 0xFF27292E, 0xFF121214),
    SURFACE_CONTAINER_HIGHEST(android.R.color.system_surface_container_highest_light,
        android.R.color.system_surface_container_highest_dark, 0xFFE3E2E9, 0xFF323438, 0xFF1A1A1C),
    PRIMARY_CONTAINER(android.R.color.system_primary_container_light,
        android.R.color.system_primary_container_dark, 0xFFDAE2FF, 0xFF394873, 0),
    SECONDARY_CONTAINER(android.R.color.system_secondary_container_light,
        android.R.color.system_secondary_container_dark, 0xFFDCE2F9, 0xFF424B63, 0);

    private final int lightResource, darkResource;
    private final int lightColor, darkColor, oledColor;

    MaterialGramColors(int lightResource, int darkResource, int lightColor, int darkColor, int oledColor) {
        this.lightResource = lightResource;
        this.darkResource = darkResource;
        this.lightColor = lightColor;
        this.darkColor = darkColor;
        this.oledColor = oledColor;
    }

    public static boolean isOled() {
        Theme.ThemeInfo activeTheme = Theme.getActiveTheme();
        return activeTheme != null && "Monet Black".equals(activeTheme.name);
    }

    public int color(Theme.ResourcesProvider resourcesProvider) {
        if (isOled() && oledColor != 0) {
            return oledColor;
        }
        boolean dark = resourcesProvider == null ? Theme.isCurrentThemeDark() : resourcesProvider.isDark();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE && ApplicationLoader.applicationContext != null) {
            return ApplicationLoader.applicationContext.getColor(dark ? darkResource : lightResource);
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            return switch (this) {
                case SURFACE_CONTAINER_LOWEST -> dark ? neutral("mBlack", "n1_900", .4f) : 0xFFFFFFFF;
                case SURFACE_CONTAINER_LOW -> dark ? MonetUtils.getColor("n1_900") : neutral("n1_10", "n1_50", .75f);
                case SURFACE_CONTAINER -> dark ? neutral("n1_900", "n1_800", .2f) : neutral("n1_50", "n1_100", .2f);
                case SURFACE_CONTAINER_HIGH -> dark ? neutral("n1_900", "n1_800", .7f) : neutral("n1_50", "n1_100", .6f);
                case SURFACE_CONTAINER_HIGHEST -> dark ? neutral("n1_800", "n1_700", .2f) : MonetUtils.getColor("n1_100");
                case PRIMARY_CONTAINER -> MonetUtils.getColor(dark ? "a1_700" : "a1_100");
                case SECONDARY_CONTAINER -> MonetUtils.getSecondaryContainerColor(dark);
            };
        }
        return dark ? darkColor : lightColor;
    }

    private static int neutral(String from, String to, float amount) {
        return ColorUtils.blendARGB(MonetUtils.getColor(from), MonetUtils.getColor(to), amount);
    }
}
