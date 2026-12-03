package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rn6 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final float e;
    public final long f;
    public final long g;
    public final boolean h;
    public final int i;
    public final long j;
    public final float k;
    public final long l;
    public final ArrayList m;
    public final long n;
    public boolean o;
    public boolean p;
    public rn6 q;

    public rn6(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, boolean z3, int i, long j6, float f2, long j7) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = f;
        this.f = j4;
        this.g = j5;
        this.h = z2;
        this.i = i;
        this.j = j6;
        this.k = f2;
        this.l = j7;
        this.n = 0L;
        this.o = z3;
        this.p = z3;
    }

    public final void a() {
        rn6 rn6Var = this.q;
        if (rn6Var == null) {
            this.o = true;
            this.p = true;
        } else if (rn6Var != null) {
            rn6Var.a();
        }
    }

    public final List b() {
        ArrayList arrayList = this.m;
        return arrayList == null ? ge2.X : arrayList;
    }

    public final boolean c() {
        rn6 rn6Var = this.q;
        return rn6Var != null ? rn6Var.c() : this.o || this.p;
    }

    public final String toString() {
        String strB = qn6.b(this.a);
        String strH = dy5.h(this.c);
        String strH2 = dy5.h(this.g);
        boolean zC = c();
        String strA = ao6.a(this.i);
        List listB = b();
        String strH3 = dy5.h(this.j);
        String strH4 = dy5.h(this.l);
        StringBuilder sbQ = wl1.q("PointerInputChange(id=", strB, ", uptimeMillis=", this.b);
        sbQ.append(", position=");
        sbQ.append(strH);
        sbQ.append(", pressed=");
        sbQ.append(this.d);
        sbQ.append(", pressure=");
        sbQ.append(this.e);
        sbQ.append(", previousUptimeMillis=");
        sbQ.append(this.f);
        sbQ.append(", previousPosition=");
        sbQ.append(strH2);
        sbQ.append(", previousPressed=");
        sbQ.append(this.h);
        sbQ.append(", isConsumed=");
        sbQ.append(zC);
        sbQ.append(", type=");
        sbQ.append(strA);
        sbQ.append(", historical=");
        sbQ.append(listB);
        sbQ.append(", scrollDelta=");
        sbQ.append(strH3);
        sbQ.append(", scaleFactor=");
        sbQ.append(this.k);
        sbQ.append(", panOffset=");
        sbQ.append(strH4);
        sbQ.append(")");
        return sbQ.toString();
    }

    public rn6(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, int i, ArrayList arrayList, long j6, float f2, long j7, long j8) {
        this(j, j2, j3, z, f, j4, j5, z2, false, i, j6, f2, j7);
        this.m = arrayList;
        this.n = j8;
    }
}
