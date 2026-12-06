package org.telegram.utils.glass;

import java.util.Objects;

public class GlassSettings {

    public final boolean isBlurEnabled;
    @Deprecated public final boolean isLiquidGlassEnabled = false;
    public final boolean isFrostedGlassEnabled;

    public GlassSettings(boolean isBlurEnabled, boolean isFrostedGlassEnabled) {
        this.isBlurEnabled = isBlurEnabled;
        this.isFrostedGlassEnabled = isFrostedGlassEnabled;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof GlassSettings)) {
            return false;
        }

        GlassSettings settings = (GlassSettings) object;
        return isBlurEnabled == settings.isBlurEnabled
                && isFrostedGlassEnabled == settings.isFrostedGlassEnabled;
    }

    @Override
    public int hashCode() {
        return Objects.hash(isBlurEnabled, isFrostedGlassEnabled);
    }
}
