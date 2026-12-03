package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l52 {
    public final lj7 a;
    public final xd5 b;
    public final xd5 c;

    public l52(lj7 lj7Var) {
        this.a = lj7Var;
        byte b = 21;
        this.b = new xd5(new e6((byte) 13), new d6((byte) 9), b);
        this.c = new xd5(new e6((byte) 14), new d6((byte) 10), b);
    }

    public final lt2 a() {
        o22 o22Var = new o22((byte) 8);
        return t32.r(this.a, new String[]{"download"}, o22Var);
    }

    public final Object b(String str, vt8 vt8Var) {
        Object objV = sd0.V(vt8Var, new k52(str, (byte) 2), this.a, false, true);
        return objV == jm1.X ? objV : dj9.a;
    }

    public final Object c(List list, vt8 vt8Var) {
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM download WHERE songId IN (");
        Object objV = sd0.V(vt8Var, new z5(fo0.q(list, sb, ")"), list, (byte) 5), this.a, false, true);
        return objV == jm1.X ? objV : dj9.a;
    }

    public final Object d(String str, fk1 fk1Var) {
        return sd0.V(fk1Var, new k52(str, (byte) 1), this.a, true, false);
    }

    public final Object e(List list, fk1 fk1Var) {
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM cached_song WHERE songId IN (");
        Object objV = sd0.V(fk1Var, new z5(fo0.q(list, sb, ")"), list, (byte) 6), this.a, false, true);
        return objV == jm1.X ? objV : dj9.a;
    }

    public final Object f(m62 m62Var, fk1 fk1Var) {
        Object objV = sd0.V(fk1Var, new p70((Object) this, (Object) m62Var, (byte) 22), this.a, false, true);
        return objV == jm1.X ? objV : dj9.a;
    }
}
