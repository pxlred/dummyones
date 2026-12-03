package com.auvalys.music.feature.playback.alarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.ab;
import defpackage.fb;
import defpackage.l;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class AlarmBootReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        Set set = ab.a;
        String action = intent.getAction();
        if (action == null || !ab.a.contains(action)) {
            return;
        }
        new Thread(new fb(new l(context.getApplicationContext(), (byte) 4), this, goAsync())).start();
    }
}
