package com.auvalys.music.feature.playback.tile;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.auvalys.music.MainActivity;
import defpackage.st3;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class RecognizeTileActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Intent intent;
        super.onCreate(bundle);
        if (st3.m(this, "android.permission.RECORD_AUDIO") == 0) {
            try {
                intent = new Intent("com.auvalys.music.action.RECOGNIZE_BACKGROUND").setPackage(getPackageName());
                intent.getClass();
            } catch (Exception e) {
                Log.w("RecognizeTile", "background recognition refused", e);
            }
            if (getPackageManager().resolveService(intent, 0) == null) {
                try {
                    startActivity(new Intent(this, (Class<?>) MainActivity.class).setAction("com.auvalys.music.action.RECOGNIZE").putExtra("autostart", true).addFlags(335544320));
                } catch (Exception e2) {
                    Log.w("RecognizeTile", "could not open the app", e2);
                }
            } else {
                startForegroundService(intent);
            }
        } else {
            startActivity(new Intent(this, (Class<?>) MainActivity.class).setAction("com.auvalys.music.action.RECOGNIZE").putExtra("autostart", true).addFlags(335544320));
        }
        finish();
    }
}
