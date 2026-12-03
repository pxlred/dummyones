package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f2a {
    public final lj7 a;

    public f2a(lj7 lj7Var) {
        this.a = lj7Var;
    }

    public final Object a(List list, vt8 vt8Var) {
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM artist WHERE id IN (");
        return sd0.V(vt8Var, new z5(fo0.q(list, sb, ")"), list, (byte) 19), this.a, true, false);
    }

    public final Object b(long j, fk1 fk1Var) {
        return sd0.V(fk1Var, new y5(j, (byte) 25), this.a, true, false);
    }

    public final Object c(long j, long j2, fk1 fk1Var) {
        return sd0.V(fk1Var, new x5((byte) 6, j, j2), this.a, true, false);
    }

    public final Object d(String str, long j, qc3 qc3Var) {
        Object objV = sd0.V(qc3Var, new pj6(j, str, (byte) 7), this.a, false, true);
        return objV == jm1.X ? objV : dj9.a;
    }
}
