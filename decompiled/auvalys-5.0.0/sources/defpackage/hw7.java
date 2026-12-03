package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hw7 {
    public static final ya4 l = new ya4(new hs7(4), new fs7((byte) 11));
    public boolean a;
    public final ArrayList b = new ArrayList();
    public final eq5 c;
    public final AtomicLong d;
    public uu7 e;
    public qj f;
    public nv7 g;
    public ru7 h;
    public uu7 i;
    public uu7 j;
    public final e86 k;

    public hw7(long j) {
        eq5 eq5Var = xx4.a;
        this.c = new eq5();
        this.d = new AtomicLong(j);
        eq5 eq5Var2 = xx4.a;
        eq5Var2.getClass();
        this.k = n62.N(eq5Var2);
    }

    public final eq5 a() {
        return (eq5) this.k.getValue();
    }

    public final boolean b(x64 x64Var, long j, long j2, ou7 ou7Var, boolean z) {
        nv7 nv7Var = this.g;
        if (nv7Var == null) {
            return true;
        }
        pv7 pv7Var = nv7Var.X;
        long jA = pv7Var.a(x64Var, j);
        long jA2 = pv7Var.a(x64Var, j2);
        pv7Var.n(z);
        return pv7Var.s(jA, jA2, false, ou7Var);
    }

    public final void c() {
        ru7 ru7Var = this.h;
        if (ru7Var != null) {
            ru7Var.a();
        }
    }

    public final void d(x64 x64Var, long j, ou7 ou7Var, boolean z) {
        qj qjVar = this.f;
        if (qjVar != null) {
            qjVar.j(Boolean.valueOf(z), x64Var, new dy5(j), ou7Var);
        }
    }

    public final ArrayList e(x64 x64Var) {
        boolean z = this.a;
        ArrayList arrayList = this.b;
        if (!z) {
            m81.u0(arrayList, new dd1(new gk5(x64Var, (byte) 16), (byte) 5));
            this.a = true;
        }
        return arrayList;
    }
}
