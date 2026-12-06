package org.telegram.ui.ActionBar;

import static org.telegram.messenger.AndroidUtilities.dp;

import android.graphics.Color;
import android.graphics.drawable.Drawable;

final class MaterialMenuRows {
    private MaterialMenuRows() {}

    static Drawable background(boolean first, boolean last, int pressed, Theme.ResourcesProvider resourcesProvider) {
        int top = dp(first ? 24 : 4);
        int bottom = dp(last ? 24 : 4);
        int surface = MaterialGramColors.SURFACE_CONTAINER_HIGH.color(resourcesProvider);
        return Theme.createSimpleSelectorRoundRectDrawable(top, top, bottom, bottom, surface, pressed, Color.WHITE);
    }

    static boolean startsGroup(CharSequence[] items, int index) {
        return index == 0 || items[index - 1] == null;
    }

    static boolean endsGroup(CharSequence[] items, int index) {
        return index == items.length - 1 || items[index + 1] == null;
    }
}
