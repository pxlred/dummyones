package defpackage;

import android.media.metrics.LogSessionId;
import android.util.Pair;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lq9 {
    public final x61 a;
    public final jx2 b;
    public final fm3 c;
    public final List d;
    public final td9 e;
    public final w30 f;
    public final String g;
    public final int h;
    public final LogSessionId i;
    public ct8 j;
    public volatile y61 k;
    public volatile int l;
    public volatile boolean m;

    public lq9(x61 x61Var, jx2 jx2Var, fm3 fm3Var, fm3 fm3Var2, td9 td9Var, w30 w30Var, LogSessionId logSessionId) {
        String str;
        v81 v81Var = jx2Var.E;
        w02.A(v81Var != null);
        this.a = x61Var;
        this.b = jx2Var;
        this.c = fm3Var;
        this.d = fm3Var2;
        this.e = td9Var;
        this.f = w30Var;
        this.i = logSessionId;
        String str2 = jx2Var.o;
        str2.getClass();
        String str3 = "video/hevc";
        if (td9Var != null && (str = td9Var.c) != null) {
            str2 = str;
        } else if (tj5.h(str2)) {
            str2 = "video/hevc";
        }
        int i = td9Var != null ? td9Var.d : 0;
        if (i != 0 || !v81.h(v81Var) || !se2.f(str2, v81Var).isEmpty()) {
            str3 = str2;
        } else if (se2.f("video/hevc", v81Var).isEmpty()) {
            i = 2;
            str3 = str2;
        }
        Pair pairCreate = Pair.create(str3, Integer.valueOf(i));
        this.g = (String) pairCreate.first;
        this.h = ((Integer) pairCreate.second).intValue();
    }

    public final ct8 a(int i, int i2) {
        v81 v81Var;
        if (this.m) {
            return null;
        }
        ct8 ct8Var = this.j;
        if (ct8Var != null) {
            return ct8Var;
        }
        if (i < i2) {
            this.l = 90;
            i2 = i;
            i = i2;
        }
        if (this.b.A % 180 == this.l % 180) {
            this.l = this.b.A;
        }
        if (!this.c.contains(Integer.valueOf(this.l))) {
            int i3 = (this.l + 180) % 360;
            if (this.c.contains(Integer.valueOf(i3))) {
                this.l = i3;
            } else {
                this.l = ((Integer) this.c.get(0)).intValue();
                int i4 = i2;
                i2 = i;
                i = i4;
            }
        }
        ix2 ix2Var = new ix2();
        ix2Var.u = i;
        ix2Var.v = i2;
        ix2Var.z = 0;
        ix2Var.y = this.b.z;
        ix2Var.n = tj5.k(this.g);
        jx2 jx2Var = this.b;
        if ((!v81.h(jx2Var.E) || this.h == 0) && !v81.i.equals(jx2Var.E)) {
            v81Var = jx2Var.E;
            v81Var.getClass();
        } else {
            v81Var = v81.h;
        }
        ix2Var.D = v81Var;
        ix2Var.j = this.b.k;
        jx2 jx2Var2 = new jx2(ix2Var);
        x61 x61Var = this.a;
        ix2 ix2VarA = jx2Var2.a();
        ix2VarA.n = tj5.k(fn7.h(jx2Var2, this.d));
        this.k = x61Var.G(new jx2(ix2VarA), this.i);
        jx2 jx2VarL = this.k.l();
        td9 td9Var = this.e;
        if (td9Var != null) {
            w30 w30Var = this.f;
            boolean z = this.l != 0;
            int i5 = this.h;
            n86 n86VarA = td9Var.a();
            if (td9Var.d != i5) {
                n86VarA.c = i5;
            }
            if (!Objects.equals(jx2Var2.o, jx2VarL.o)) {
                n86VarA.s(jx2VarL.o);
            }
            if (z) {
                int i6 = jx2Var2.v;
                int i7 = jx2VarL.v;
                if (i6 != i7) {
                    n86VarA.b = i7;
                }
            } else {
                int i8 = jx2Var2.w;
                int i9 = jx2VarL.w;
                if (i8 != i9) {
                    n86VarA.b = i9;
                }
            }
            w30Var.l(n86VarA.b());
        }
        this.j = new ct8(this.k.getInputSurface(), jx2VarL.v, jx2VarL.w, this.l, true);
        if (this.m) {
            this.k.a();
        }
        return this.j;
    }
}
