package defpackage;

import android.os.Trace;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mm0 {
    public final x89 a;
    public final Object b;
    public lm0 c;
    public final LinkedHashSet d;
    public final LinkedHashSet e;

    public mm0(op0 op0Var, x89 x89Var) {
        x89Var.getClass();
        this.a = x89Var;
        this.b = new Object();
        this.c = lm0.X;
        this.d = new LinkedHashSet();
        this.e = new LinkedHashSet();
    }

    public final void a(String str) {
        str.getClass();
        synchronized (this.b) {
            if (this.d.remove(new vo0(str)) && this.d.isEmpty() && this.e.isEmpty()) {
                this.c = lm0.X;
                try {
                    Trace.beginSection("onCameraSystemStopped");
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
        }
    }
}
