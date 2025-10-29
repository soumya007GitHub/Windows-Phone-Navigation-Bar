package com.dogusumit.ortatus;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageButton;
import java.io.File;

public class IconLoader {
    
    public static void loadCustomIcons(Context context, ImageButton back, ImageButton home, ImageButton recent) {
        try {
            // Load custom icons from SD card
            String sdCardPath = "/sdcard/";
            
            // Load back icon
            File backFile = new File(sdCardPath + "ic_back.png");
            if (backFile.exists()) {
                Bitmap backBitmap = BitmapFactory.decodeFile(backFile.getAbsolutePath());
                if (backBitmap != null) {
                    Drawable backDrawable = new BitmapDrawable(context.getResources(), backBitmap);
                    back.setImageDrawable(backDrawable);
                }
            }
            
            // Load home icon
            File homeFile = new File(sdCardPath + "ic_home.png");
            if (homeFile.exists()) {
                Bitmap homeBitmap = BitmapFactory.decodeFile(homeFile.getAbsolutePath());
                if (homeBitmap != null) {
                    Drawable homeDrawable = new BitmapDrawable(context.getResources(), homeBitmap);
                    home.setImageDrawable(homeDrawable);
                }
            }
            
            // Load recent icon
            File recentFile = new File(sdCardPath + "ic_recent.png");
            if (recentFile.exists()) {
                Bitmap recentBitmap = BitmapFactory.decodeFile(recentFile.getAbsolutePath());
                if (recentBitmap != null) {
                    Drawable recentDrawable = new BitmapDrawable(context.getResources(), recentBitmap);
                    recent.setImageDrawable(recentDrawable);
                }
            }
            
        } catch (Exception e) {
            // Fallback to default icons if custom loading fails
            back.setImageResource(R.mipmap.ic_back);
            home.setImageResource(R.mipmap.ic_home);
            recent.setImageResource(R.mipmap.ic_recent);
        }
    }
}



