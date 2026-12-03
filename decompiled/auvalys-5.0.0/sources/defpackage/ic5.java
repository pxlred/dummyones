package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import com.auvalys.music.playback.PlaybackService;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ic5 {
    public static final AtomicReference p = new AtomicReference(null);
    public final Context a;
    public final nh6 b;
    public final String c;
    public final gg6 d;
    public PendingIntent e;
    public final Bundle f;
    public final Bundle g;
    public kc0 h;
    public final boolean i;
    public final jd7 j;
    public fm3 k;
    public final jd7 l;
    public final boolean m;
    public final byte n;
    public boolean o;

    public ic5(PlaybackService playbackService, nh6 nh6Var, gg6 gg6Var) {
        Context applicationContext = playbackService.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
        nh6Var.getClass();
        this.b = nh6Var;
        w02.A(nh6Var.N0());
        this.c = "";
        this.d = gg6Var;
        this.f = new Bundle();
        this.g = new Bundle();
        xt2 xt2Var = fm3.Y;
        jd7 jd7Var = jd7.i0;
        this.j = jd7Var;
        this.k = jd7Var;
        this.i = true;
        this.m = true;
        this.l = jd7Var;
        this.n = (byte) 2;
    }
}
