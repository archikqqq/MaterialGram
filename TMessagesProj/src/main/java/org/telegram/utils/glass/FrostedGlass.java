package org.telegram.utils.glass;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;
import android.os.PowerManager;
import android.view.WindowManager;

import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;

import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.MessagesController;
import org.telegram.ui.ActionBar.MaterialGramColors;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.LaunchActivity;

public final class FrostedGlass {
    private static final String PREFERENCE = "materialgram_frosted_glass";
    private static boolean initialized;
    private static boolean enabled;
    private static boolean powerSave;
    private static boolean systemBlurEnabled;

    private FrostedGlass() {}

    public static boolean isEnabled() {
        initialize();
        return enabled;
    }

    public static void setEnabled(boolean value) {
        initialize();
        enabled = value;
        MessagesController.getGlobalMainSettings().edit().putBoolean(PREFERENCE, value).apply();
        GlassEngine.getCurrentGlassSettings();
    }

    public static boolean isActive() {
        initialize();
        return enabled && systemBlurEnabled && !powerSave;
    }

    private static void initialize() {
        Context context = ApplicationLoader.applicationContext;
        if (initialized || context == null) {
            return;
        }
        initialized = true;
        enabled = MessagesController.getGlobalMainSettings().getBoolean(PREFERENCE, false);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            registerSystemListeners(context);
        }
    }

    @RequiresApi(31)
    private static void registerSystemListeners(Context context) {
        PowerManager power = context.getSystemService(PowerManager.class);
        WindowManager windows = context.getSystemService(WindowManager.class);
        powerSave = power != null && power.isPowerSaveMode();
        systemBlurEnabled = windows != null && windows.isCrossWindowBlurEnabled();
        if (windows != null) {
            windows.addCrossWindowBlurEnabledListener(context.getMainExecutor(), allowed -> {
                systemBlurEnabled = allowed;
                refreshOverlays();
            });
        }
        if (power != null) {
            ContextCompat.registerReceiver(context, new BroadcastReceiver() {
                @Override
                public void onReceive(Context context, Intent intent) {
                    powerSave = power.isPowerSaveMode();
                    refreshOverlays();
                }
            }, new IntentFilter(PowerManager.ACTION_POWER_SAVE_MODE_CHANGED), ContextCompat.RECEIVER_NOT_EXPORTED);
        }
    }

    private static void refreshOverlays() {
        GlassEngine.getCurrentGlassSettings();
        LaunchActivity activity = LaunchActivity.instance;
        if (activity != null && !activity.isFinishing()) {
            activity.getWindow().getDecorView().invalidate();
        }
    }

    public static boolean isOled() {
        return MaterialGramColors.isOled();
    }

    public static int surfaceColor() {
        return MaterialGramColors.SURFACE_CONTAINER.color(null);
    }

    public static int overlayColor() {
        if (isOled()) {
            return 0xB8000000;
        }
        boolean dark = Theme.isCurrentThemeDark();
        int tint = ColorUtils.setAlphaComponent(surfaceColor(), dark ? 173 : 194);
        return dark ? ColorUtils.compositeColors(0x1A000000, tint) : tint;
    }

    @RequiresApi(31)
    public static RenderEffect createEffect(float radiusX, float radiusY, boolean oled) {
        RenderEffect blur = RenderEffect.createBlurEffect(radiusX, radiusY, Shader.TileMode.CLAMP);
        return Build.VERSION.SDK_INT >= 33 ? Api33.addOptics(blur, oled) : blur;
    }

    @RequiresApi(33)
    private static final class Api33 {
        private static final String OPTICS = """
            uniform shader backdrop;
            uniform float uSaturation;
            uniform float uNoiseAmount;

            half4 main(float2 p) {
                half4 color = backdrop.eval(p);
                half3 rgb = color.rgb / max(color.a, 0.0001);
                half lightness = dot(rgb, half3(0.2126, 0.7152, 0.0722));
                rgb = clamp(mix(half3(lightness), rgb, uSaturation), 0.0, 1.0);
                float noise = fract(52.9829189 * fract(dot(floor(p), float2(0.06711056, 0.00583715))));
                half3 softLight = mix(2.0 * noise * rgb + (1.0 - 2.0 * noise) * rgb * rgb,
                    sqrt(rgb) * (2.0 * noise - 1.0) + rgb * (2.0 - 2.0 * noise), step(0.5, noise));
                return half4(mix(rgb, softLight, uNoiseAmount) * color.a, color.a);
            }
            """;

        static RenderEffect addOptics(RenderEffect blur, boolean oled) {
            RuntimeShader optics = new RuntimeShader(OPTICS);
            optics.setFloatUniform("uSaturation", 1.18f);
            optics.setFloatUniform("uNoiseAmount", oled ? 0f : 0.065f);
            return RenderEffect.createChainEffect(RenderEffect.createRuntimeShaderEffect(optics, "backdrop"), blur);
        }
    }
}
