package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tn6 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final float f;
    public final int g;
    public final boolean h;
    public final ArrayList i;
    public final long j;
    public final float k;
    public final long l;
    public final long m;

    public tn6(long j, long j2, long j3, long j4, boolean z, float f, int i, boolean z2, ArrayList arrayList, long j5, float f2, long j6, long j7) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = z;
        this.f = f;
        this.g = i;
        this.h = z2;
        this.i = arrayList;
        this.j = j5;
        this.k = f2;
        this.l = j6;
        this.m = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tn6)) {
            return false;
        }
        tn6 tn6Var = (tn6) obj;
        return qn6.a(this.a, tn6Var.a) && this.b == tn6Var.b && dy5.c(this.c, tn6Var.c) && dy5.c(this.d, tn6Var.d) && this.e == tn6Var.e && Float.compare(this.f, tn6Var.f) == 0 && this.g == tn6Var.g && this.h == tn6Var.h && this.i.equals(tn6Var.i) && dy5.c(this.j, tn6Var.j) && Float.compare(this.k, tn6Var.k) == 0 && dy5.c(this.l, tn6Var.l) && dy5.c(this.m, tn6Var.m);
    }

    public final int hashCode() {
        return Long.hashCode(this.m) + wl1.c(this.l, yf9.b(this.k, wl1.c(this.j, um2.b(this.i, u06.d(fo0.d(this.g, yf9.b(this.f, u06.d(wl1.c(this.d, wl1.c(this.c, wl1.c(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31, this.e), 31), 31), 31, this.h), 31), 31), 31), 31);
    }

    public final String toString() {
        String strB = qn6.b(this.a);
        String strH = dy5.h(this.c);
        String strH2 = dy5.h(this.d);
        String strA = ao6.a(this.g);
        String strH3 = dy5.h(this.j);
        String strH4 = dy5.h(this.l);
        String strH5 = dy5.h(this.m);
        StringBuilder sbQ = wl1.q("PointerInputEventData(id=", strB, ", uptime=", this.b);
        um2.v(sbQ, ", positionOnScreen=", strH, ", position=", strH2);
        sbQ.append(", down=");
        sbQ.append(this.e);
        sbQ.append(", pressure=");
        sbQ.append(this.f);
        sbQ.append(", type=");
        sbQ.append(strA);
        sbQ.append(", activeHover=");
        sbQ.append(this.h);
        sbQ.append(", historical=");
        sbQ.append(this.i);
        sbQ.append(", scrollDelta=");
        sbQ.append(strH3);
        sbQ.append(", scaleGestureFactor=");
        sbQ.append(this.k);
        sbQ.append(", panGestureOffset=");
        sbQ.append(strH4);
        sbQ.append(", originalEventPosition=");
        sbQ.append(strH5);
        sbQ.append(")");
        return sbQ.toString();
    }
}
