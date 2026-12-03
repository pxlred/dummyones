package defpackage;

import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w47 extends la9 {
    public static final w47 g;
    public static final Object h;
    public final fm3 e;
    public final v47 f;

    static {
        xt2 xt2Var = fm3.Y;
        g = new w47(jd7.i0, null);
        h = new Object();
    }

    public w47(fm3 fm3Var, v47 v47Var) {
        this.e = fm3Var;
        this.f = v47Var;
    }

    @Override // defpackage.la9
    public final int b(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.la9
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w47)) {
            return false;
        }
        w47 w47Var = (w47) obj;
        return Objects.equals(this.e, w47Var.e) && Objects.equals(this.f, w47Var.f);
    }

    @Override // defpackage.la9
    public final ia9 f(int i, ia9 ia9Var, boolean z) {
        v47 v47VarS = s(i);
        Long lValueOf = Long.valueOf(v47VarS.b);
        long jL = ao9.L(v47VarS.c);
        ia9Var.getClass();
        ia9Var.i(lValueOf, null, i, jL, 0L, ga.f, false);
        return ia9Var;
    }

    @Override // defpackage.la9
    public final int h() {
        return o();
    }

    @Override // defpackage.la9
    public final int hashCode() {
        return Objects.hash(this.e, this.f);
    }

    @Override // defpackage.la9
    public final Object l(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.la9
    public final ka9 m(int i, ka9 ka9Var, long j) {
        v47 v47VarS = s(i);
        ka9Var.b(h, v47VarS.a, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, true, false, null, 0L, ao9.L(v47VarS.c), i, i, 0L);
        return ka9Var;
    }

    @Override // defpackage.la9
    public final int o() {
        return this.e.size() + (this.f == null ? 0 : 1);
    }

    public final w47 q(int i, List list) {
        cm3 cm3Var = new cm3(4);
        fm3 fm3Var = this.e;
        cm3Var.d(fm3Var.subList(0, i));
        for (int i2 = 0; i2 < list.size(); i2++) {
            cm3Var.c(new v47((fc5) list.get(i2), -1L, -9223372036854775807L));
        }
        cm3Var.d(fm3Var.subList(i, fm3Var.size()));
        return new w47(cm3Var.f(), this.f);
    }

    public final long r(int i) {
        if (i < 0) {
            return -1L;
        }
        fm3 fm3Var = this.e;
        if (i < fm3Var.size()) {
            return ((v47) fm3Var.get(i)).b;
        }
        return -1L;
    }

    public final v47 s(int i) {
        v47 v47Var;
        fm3 fm3Var = this.e;
        return (i != fm3Var.size() || (v47Var = this.f) == null) ? (v47) fm3Var.get(i) : v47Var;
    }
}
