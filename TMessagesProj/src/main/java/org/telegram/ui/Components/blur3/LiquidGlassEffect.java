package org.telegram.ui.Components.blur3;

import android.graphics.RenderNode;

import androidx.annotation.RequiresApi;

/** Compatibility for plugins compiled against the old glass API. */
@Deprecated
@RequiresApi(33)
public class LiquidGlassEffect {
    public LiquidGlassEffect(RenderNode node) {}

    public void setArrow(float axisX, float axisY, float dirX, float dirY, float height, float tipRadius, float filletRadius, float stripe) {}

    public void clearArrow() {}

    public void update(
        float width, float height,
        float bodyX, float bodyY,
        float radiusLeftTop, float radiusRightTop, float radiusRightBottom, float radiusLeftBottom,

        float thickness,
        float intensity,
        float index,
        int foregroundColor,

        float nodeOffsetX, float nodeOffsetY,
        int downsample
    ) {}
}
