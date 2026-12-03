package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wh6 {
    public static final wh6 c;
    public final String a;
    public final cj4 b;

    static {
        new wh6("");
        c = new wh6("preload");
    }

    public wh6(String str) {
        cj4 cj4Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            cj4Var = new cj4();
            cj4Var.X = LogSessionId.LOG_SESSION_ID_NONE;
        } else {
            cj4Var = null;
        }
        this.b = cj4Var;
    }

    public final synchronized LogSessionId a() {
        cj4 cj4Var;
        cj4Var = this.b;
        cj4Var.getClass();
        return (LogSessionId) cj4Var.X;
    }
}
