package defpackage;

import android.os.Looper;
import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class fb5 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ jb5 Y;

    public /* synthetic */ fb5(jb5 jb5Var, w30 w30Var) {
        this.X = (byte) 2;
        this.Y = jb5Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException, kc4 {
        byte b = this.X;
        jb5 jb5Var = this.Y;
        switch (b) {
            case 0:
                if (!jb5Var.k && ((ca5) jb5Var.i.Y).e.a() == null) {
                    jb5Var.b1();
                    break;
                }
                break;
            case 1:
                n85 n85Var = new n85(jb5Var.a, jb5Var.c.a.b(), new z44(jb5Var), jb5Var.b.c.R0());
                jb5Var.j = n85Var;
                r55.J("MediaBrowserCompat", "Connecting to a MediaBrowserService.");
                ((l85) n85Var.Y).b.connect();
                break;
            default:
                y95 y95Var = jb5Var.b;
                y95Var.getClass();
                w02.L(Looper.myLooper() == y95Var.e.getLooper());
                w95 w95Var = y95Var.d;
                w95Var.getClass();
                w95.t();
                w95Var.q();
                break;
        }
    }

    public /* synthetic */ fb5(jb5 jb5Var, byte b) {
        this.X = b;
        this.Y = jb5Var;
    }
}
