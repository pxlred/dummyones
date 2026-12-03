package defpackage;

import android.os.Trace;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class vp0 {
    public static final my a = rw.u(0);

    public static final tp0 a(pp0 pp0Var) {
        try {
            Trace.beginSection("CameraPipe");
            rr1 rr1Var = new rr1(new n85(pp0Var, (byte) 19), new jd1(pp0Var.b));
            Trace.endSection();
            return new tp0(rr1Var);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
