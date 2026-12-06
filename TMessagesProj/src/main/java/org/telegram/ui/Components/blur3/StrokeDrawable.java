package org.telegram.ui.Components.blur3;


import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;


import org.telegram.ui.Components.blur3.drawable.color.BlurredBackgroundColorProvider;


public class StrokeDrawable extends Drawable {

    protected int strokeColorTop, strokeColorBottom;

    private int alpha = 255;
    private final RectF rect = new RectF();
    private int padding;

    private final Paint paintFill = new Paint(Paint.ANTI_ALIAS_FLAG);

    public void setBackgroundColor(int color) {
        paintFill.setColor(color);
        invalidateSelf();
    }

    public void setPadding(int padding) {
        this.padding = padding;
    }

    @Deprecated
    public void setColorProvider(BlurredBackgroundColorProvider colorProvider) {}

    @Deprecated
    public void updateColors() {}

    public boolean nonRound;
    public float radius;

    @Override
    public void draw(@NonNull Canvas canvas) {
        final float cx = getBounds().centerX();
        final float cy = getBounds().centerY();
        float radius = Math.min(getBounds().width(), getBounds().height()) / 2.0f - padding;
        rect.set(cx - radius, cy - radius, cx + radius, cy + radius);

        if (nonRound) {
            rect.set(getBounds());
            radius = this.radius;
        }

        int originalAlpha = paintFill.getAlpha();
        if (originalAlpha != 0 && alpha != 0) {
            paintFill.setAlpha(originalAlpha * alpha / 255);
            canvas.drawRoundRect(rect, radius, radius, paintFill);
            paintFill.setAlpha(originalAlpha);
        }
    }

    @Override
    public void setAlpha(int i) {
        alpha = i;
        invalidateSelf();
    }

    @Override
    public void setColorFilter(@Nullable ColorFilter colorFilter) {

    }

    @Override
    public int getOpacity() {
        return PixelFormat.TRANSPARENT;
    }
}
