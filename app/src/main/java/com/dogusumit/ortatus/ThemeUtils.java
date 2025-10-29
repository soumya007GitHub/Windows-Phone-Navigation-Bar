package com.dogusumit.ortatus;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import android.view.View;

public class ThemeUtils {
    
    public static boolean isDarkTheme(Context context) {
        int currentNightMode = context.getResources().getConfiguration().uiMode & 
                              Configuration.UI_MODE_NIGHT_MASK;
        return currentNightMode == Configuration.UI_MODE_NIGHT_YES;
    }
    
    public static int getNavbarBackgroundColor(Context context) {
        if (isDarkTheme(context)) {
            return context.getResources().getColor(R.color.navbar_background_dark);
        } else {
            return context.getResources().getColor(R.color.navbar_background_light);
        }
    }
    
    public static int getIconColor(Context context) {
        if (isDarkTheme(context)) {
            return context.getResources().getColor(R.color.icon_color_dark);
        } else {
            return context.getResources().getColor(R.color.icon_color_light);
        }
    }
    
    public static void applyThemeToView(View view, Context context) {
        if (view == null) return;
        
        // Set background color
        view.setBackgroundColor(getNavbarBackgroundColor(context));
        
        // Apply icon color tint if it's an ImageButton
        if (view instanceof android.widget.ImageButton) {
            android.widget.ImageButton imageButton = (android.widget.ImageButton) view;
            int iconColor = getIconColor(context);
            
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                imageButton.setColorFilter(iconColor, PorterDuff.Mode.SRC_IN);
            } else {
                // For older versions, we'll need to handle this differently
                ColorFilter colorFilter = new PorterDuffColorFilter(iconColor, PorterDuff.Mode.SRC_IN);
                imageButton.setColorFilter(colorFilter);
            }
        }
        
        // Apply theme to child views if it's a container
        if (view instanceof android.view.ViewGroup) {
            android.view.ViewGroup viewGroup = (android.view.ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View child = viewGroup.getChildAt(i);
                if (child instanceof android.widget.ImageButton) {
                    android.widget.ImageButton imageButton = (android.widget.ImageButton) child;
                    int iconColor = getIconColor(context);
                    
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                        imageButton.setColorFilter(iconColor, PorterDuff.Mode.SRC_IN);
                    } else {
                        ColorFilter colorFilter = new PorterDuffColorFilter(iconColor, PorterDuff.Mode.SRC_IN);
                        imageButton.setColorFilter(colorFilter);
                    }
                }
            }
        }
    }
}




