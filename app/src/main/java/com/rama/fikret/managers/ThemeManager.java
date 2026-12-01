package com.rama.fikret.managers;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.rama.fikret.R;
import com.rama.fikret.helpers.ViewUpdates;

/**
 * Colors views according to their {@code android:tag}, which names a color role.
 * A tag colors a view's text, its image, or its drawable background. Plain color backgrounds
 * are left to the layout. Views without a tag are never touched, so the sprite art keeps its colors.
 * <p>
 * Farm roles (accent, btnBg, iconBg, ...) follow the farm style applied to the activity theme.
 * An unknown name falls back to the text color.
 * <p>
 * The plain view tag belongs to theming: keep other view state under an id key.
 */
public final class ThemeManager {
    private ThemeManager() {
    }

    public static void applyTheme(View root) {
        applyToView(root);
        if (root instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) root;
            for (int i = 0; i < group.getChildCount(); i++) {
                applyTheme(group.getChildAt(i));
            }
        }
    }

    private static void applyToView(View view) {
        Object tag = view.getTag();
        if (!(tag instanceof String)) {
            return;
        }
        int color = getColor(view.getContext(), (String) tag);
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(color);
        }
        if (view instanceof ImageView) {
            ((ImageView) view).setColorFilter(color, PorterDuff.Mode.SRC_IN);
        }
        Drawable background = view.getBackground();
        if (background != null && !(background instanceof ColorDrawable)) {
            background.mutate().setColorFilter(color, PorterDuff.Mode.SRC_IN);
        }
    }

    public static int getColor(Context context, String name) {
        return ViewUpdates.themeColor(context, resourceOf(name));
    }

    /** Returns the color resource or theme attribute behind a tag name. */
    private static int resourceOf(String name) {
        switch (name) {
            case "base":
                return R.color.base;
            case "surface_0":
                return R.color.surface_0;
            case "surface_1":
                return R.color.surface_1;
            case "disabled":
                return R.color.disabled;
            case "subtle":
                return R.color.subtle;
            case "success":
                return R.color.success;
            case "warning":
                return R.color.warning;
            case "error":
                return R.color.error;
            case "info":
                return R.color.info;
            case "link":
                return R.color.link;
            case "accent":
                return R.attr.accent;
            case "btnBg":
                return R.attr.btnBg;
            case "iconBg":
                return R.attr.iconBg;
            case "timeBg":
                return R.attr.timeBg;
            case "progressBg":
                return R.attr.progressBg;
            case "progressFill":
                return R.attr.progressFill;
            case "text":
            default:
                return R.color.text;
        }
    }
}
