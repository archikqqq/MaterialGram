/*

 This is the source code of exteraGram for Android.

 We do not and cannot prevent the use of our code,
 but be respectful and credit the original author.

 Copyright @exteraGram, 2022-2026

 Licensed under the GNU GPL v. 3 or later, with the additional terms
 in ADDITIONAL_TERMS.md at the root of the repository.

*/

package com.exteragram.messenger.utils.ui;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;



public final class GlassUiHelper {

    public static final int SIDE_PADDING_DP = 12;
    public static final float PILL_SIDE_MARGIN_DP = SIDE_PADDING_DP - 9.66f;
    public static final int TITLE_START_GAP_DP = 24;
    public static final int TITLE_START_NO_BACK_DP = 12;
    public static final int TITLE_TEXT_SIZE_CENTERED = 18;
    public static final int TITLE_TEXT_SIZE_START = 19;

    public static final float[] HEADER_FADE_ALPHAS = {1f, .89f, .67f, .43f, .19f, .05f, 0f};
    public static final float[] HEADER_FADE_POSITIONS = {0f, .3f, .5f, .68f, .84f, .94f, 1f};

    public static final int SOLID_STROKE_COLOR = 0x26FFFFFF;

    private GlassUiHelper() {
    }

    @Deprecated
    public static boolean drawOutline(Canvas c, Path shape, RectF r, float radius, float alpha) {
        return true;
    }
}
