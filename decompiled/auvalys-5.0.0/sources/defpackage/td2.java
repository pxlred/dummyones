package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Trace;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class td2 implements Runnable {
    public final /* synthetic */ byte X;

    public /* synthetic */ td2(byte b) {
        this.X = b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nh6 nh6Var;
        switch (this.X) {
            case 0:
                try {
                    int i = kc9.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (qd2.d()) {
                        qd2.a().e();
                    }
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    int i2 = kc9.a;
                    Trace.endSection();
                    throw th;
                }
            case 1:
                ig2 ig2Var = ig2.a;
                ig2.d();
                ig2.e.postDelayed(this, 10000L);
                return;
            case 2:
                return;
            default:
                Context context = fy9.e;
                if (context != null && (nh6Var = fy9.c) != null && nh6Var.h0() && fy9.g) {
                    Handler handler = vy9.a;
                    if (vy9.g) {
                        fy9.e();
                        vy9.c(context);
                        fy9.a.postDelayed(this, 1000L);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    private final void a() {
    }
}
