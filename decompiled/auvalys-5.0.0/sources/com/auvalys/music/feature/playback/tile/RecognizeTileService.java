package com.auvalys.music.feature.playback.tile;

import ai.onnxruntime.R;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import android.util.Log;
import defpackage.dj9;
import defpackage.tg7;
import defpackage.ug7;
import defpackage.zm2;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class RecognizeTileService extends TileService {
    public static final /* synthetic */ int X = 0;

    public final void a() {
        try {
            Intent intentAddFlags = new Intent(this, (Class<?>) RecognizeTileActivity.class).addFlags(268435456);
            intentAddFlags.getClass();
            if (Build.VERSION.SDK_INT >= 34) {
                startActivityAndCollapse(PendingIntent.getActivity(this, 0, intentAddFlags, 201326592));
            } else {
                startActivityAndCollapse(intentAddFlags);
            }
        } catch (Exception e) {
            Log.w("RecognizeTile", "could not open recognition", e);
        }
    }

    @Override // android.service.quicksettings.TileService
    public final void onClick() {
        super.onClick();
        if (isLocked()) {
            unlockAndRun(new zm2(this, (byte) 17));
        } else {
            a();
        }
    }

    @Override // android.service.quicksettings.TileService
    public final void onStartListening() {
        Object tg7Var;
        Tile qsTile;
        super.onStartListening();
        try {
            qsTile = getQsTile();
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (qsTile == null) {
            return;
        }
        qsTile.setState(1);
        qsTile.setLabel(getString(R.string.playback_tile_label));
        qsTile.setIcon(Icon.createWithResource(this, R.drawable.playback_ic_tile_mic));
        qsTile.updateTile();
        tg7Var = dj9.a;
        Throwable thA = ug7.a(tg7Var);
        if (thA != null) {
            Log.w("RecognizeTile", "tile update failed", thA);
        }
    }
}
