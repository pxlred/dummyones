package defpackage;

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s77 {
    public final yp a;
    public final jd1 b;
    public final Object c = new Object();

    public s77(yp ypVar, jd1 jd1Var) {
        this.a = ypVar;
        this.b = jd1Var;
    }

    public final void a() {
        synchronized (this.c) {
            ((ie0) this.a.Z).l(-1L);
            jd1 jd1Var = this.b;
            jd1Var.Y = 0;
            ((LinkedHashMap) jd1Var.Z).clear();
        }
    }

    public final void b(long j) {
        synchronized (this.c) {
            ie0 ie0Var = (ie0) this.a.Z;
            ie0Var.X = j;
            ie0Var.l(j);
        }
    }
}
