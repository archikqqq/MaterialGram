package org.telegram.ui.Components;

import static org.telegram.messenger.AndroidUtilities.dp;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.Gravity;

import org.telegram.messenger.R;

public final class MaterialSettingsIcons {
    private MaterialSettingsIcons() {}

    public static Drawable badge(Context context, int icon) {
        int circle;
        int glyph;
        if (icon == R.drawable.ic_mg_palette || icon == R.drawable.ic_mg_brightness_medium
                || icon == R.drawable.ic_mg_chat || icon == R.drawable.ic_mg_extension) {
            circle = 0xFFF8B67D;
            glyph = 0xFF2C1603;
        } else if (icon == R.drawable.ic_mg_notifications) {
            circle = 0xFFF694D4;
            glyph = 0xFF2B1122;
        } else if (icon == R.drawable.ic_mg_shield || icon == R.drawable.ic_mg_folder) {
            circle = 0xFF7CD4EC;
            glyph = 0xFF00222B;
        } else if (icon == R.drawable.ic_mg_storage) {
            circle = 0xFFF2C91D;
            glyph = 0xFF261E00;
        } else if (icon == R.drawable.ic_mg_battery_charging_full) {
            circle = 0xFF78D98A;
            glyph = 0xFF04260D;
        } else if (icon == R.drawable.ic_mg_language || icon == R.drawable.ic_mg_devices
                || icon == R.drawable.ic_mg_info || icon == R.drawable.ic_mg_person
                || icon == R.drawable.ic_mg_settings || icon == R.drawable.ic_mg_help
                || icon == R.drawable.ic_mg_code) {
            circle = 0xFFD4D6DC;
            glyph = 0xFF1D1F23;
        } else {
            return null;
        }
        GradientDrawable background = new GradientDrawable();
        background.setShape(GradientDrawable.OVAL);
        background.setColor(circle);
        background.setSize(dp(40), dp(40));
        Drawable symbol = context.getDrawable(icon).mutate();
        symbol.setTint(glyph);
        LayerDrawable badge = new LayerDrawable(new Drawable[]{background, symbol});
        badge.setLayerSize(1, dp(22), dp(22));
        badge.setLayerGravity(1, Gravity.CENTER);
        return badge;
    }
}
