package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class iq4 {
    public static final hq4 Companion = new hq4();
    public static final g84[] g = {null, null, null, q42.I(fc4.X, new bd4(17)), null, null};
    public final mt4 a;
    public final long b;
    public final boolean c;
    public final List d;
    public final long e;
    public final String f;

    public /* synthetic */ iq4(int i, mt4 mt4Var, long j, boolean z, List list, long j2, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = mt4Var;
        }
        if ((i & 2) == 0) {
            this.b = 0L;
        } else {
            this.b = j;
        }
        if ((i & 4) == 0) {
            this.c = false;
        } else {
            this.c = z;
        }
        if ((i & 8) == 0) {
            this.d = ge2.X;
        } else {
            this.d = list;
        }
        if ((i & 16) == 0) {
            this.e = 0L;
        } else {
            this.e = j2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iq4)) {
            return false;
        }
        iq4 iq4Var = (iq4) obj;
        return tt3.o0(this.a, iq4Var.a) && this.b == iq4Var.b && this.c == iq4Var.c && tt3.o0(this.d, iq4Var.d) && this.e == iq4Var.e && tt3.o0(this.f, iq4Var.f);
    }

    public final int hashCode() {
        mt4 mt4Var = this.a;
        int iC = wl1.c(this.e, fo0.f(u06.d(wl1.c(this.b, (mt4Var == null ? 0 : mt4Var.hashCode()) * 31, 31), 31, this.c), 31, this.d), 31);
        String str = this.f;
        return iC + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LivePlay(song=");
        sb.append(this.a);
        sb.append(", pos=");
        sb.append(this.b);
        sb.append(", playing=");
        sb.append(this.c);
        sb.append(", queue=");
        sb.append(this.d);
        u06.B(sb, ", at=", this.e, ", by=");
        return u06.s(sb, this.f, ")");
    }
}
