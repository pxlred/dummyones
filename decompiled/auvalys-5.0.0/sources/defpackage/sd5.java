package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class sd5 {
    public final MediaSession a;
    public final rd5 b;
    public final wd5 c;
    public final Bundle e;
    public zg6 g;
    public List h;
    public xc5 i;
    public int j;
    public int k;
    public qd5 l;
    public te5 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public sd5(Context context, Bundle bundle, String str) {
        MediaSession mediaSessionA = a(context, bundle, str);
        this.a = mediaSessionA;
        rd5 rd5Var = new rd5(this);
        this.b = rd5Var;
        this.c = new wd5(mediaSessionA.getSessionToken(), rd5Var);
        this.e = bundle;
        mediaSessionA.setFlags(3);
    }

    public MediaSession a(Context context, Bundle bundle, String str) {
        return new MediaSession(context, str);
    }

    public te5 b() {
        te5 te5Var;
        synchronized (this.d) {
            te5Var = this.m;
        }
        return te5Var;
    }

    public void c(te5 te5Var) {
        synchronized (this.d) {
            this.m = te5Var;
        }
    }
}
