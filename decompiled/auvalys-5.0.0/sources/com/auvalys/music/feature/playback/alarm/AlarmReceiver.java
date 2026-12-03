package com.auvalys.music.feature.playback.alarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.eb;
import defpackage.fb;
import defpackage.tt3;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class AlarmReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String stringExtra;
        context.getClass();
        intent.getClass();
        if (tt3.o0(intent.getAction(), "com.auvalys.music.action.MUSIC_ALARM") && (stringExtra = intent.getStringExtra("alarm_id")) != null) {
            new Thread(new fb(new eb(context.getApplicationContext(), stringExtra, this, (byte) 0), this, goAsync())).start();
        }
    }
}
