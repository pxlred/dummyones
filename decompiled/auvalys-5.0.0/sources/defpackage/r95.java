package defpackage;

import android.os.Trace;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r95 implements ft9 {
    public final /* synthetic */ b95 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ u95 c;

    public r95(u95 u95Var, b95 b95Var, int i, long j) {
        this.c = u95Var;
        this.a = b95Var;
        this.b = i;
    }

    @Override // defpackage.ft9
    public final void a(long j) {
        this.c.N0(this.a, this.b, j);
    }

    @Override // defpackage.ft9
    public final void b() {
        Trace.beginSection("dropVideoBuffer");
        this.a.j(this.b);
        Trace.endSection();
        this.c.S0(0, 1);
    }
}
