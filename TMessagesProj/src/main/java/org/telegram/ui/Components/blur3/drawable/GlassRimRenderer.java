package org.telegram.ui.Components.blur3.drawable;

import android.graphics.Canvas;
import android.graphics.Path;

import androidx.annotation.NonNull;

/** Compatibility for plugins compiled against the old glass API. */
@Deprecated
public final class GlassRimRenderer {
    public void draw(@NonNull Canvas canvas, float left, float top, float right, float bottom,
                     @NonNull float[] shapeRadii, @NonNull GlassRim rim, float alpha) {}

    public void drawPath(@NonNull Canvas canvas, @NonNull Path shape, long shapeKey, float left, float top, float right, float bottom,
                         @NonNull GlassRim rim, float alpha) {}
}
