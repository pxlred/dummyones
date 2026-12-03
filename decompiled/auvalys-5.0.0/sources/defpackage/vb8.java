package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vb8 {
    public final lj7 a;
    public final xd5 b = new xd5((Object) new dj5((byte) 18), (Object) new d6(29), (byte) 21);

    public vb8(lj7 lj7Var) {
        this.a = lj7Var;
    }

    public final Object a(List list, long j, fk1 fk1Var) {
        StringBuilder sb = new StringBuilder();
        sb.append("UPDATE song SET addedAt = ? WHERE id IN (");
        Object objV = sd0.V(fk1Var, new j60((Object) fo0.q(list, sb, ") AND addedAt IS NULL"), j, (Object) list, (byte) 7), this.a, false, true);
        return objV == jm1.X ? objV : dj9.a;
    }

    public final lt2 b() {
        tb8 tb8Var = new tb8((byte) 6);
        return t32.r(this.a, new String[]{"song", "download"}, tb8Var);
    }

    public final Object c(String str, ek1 ek1Var) {
        return sd0.V(ek1Var, new sj6(str, (byte) 25), this.a, true, false);
    }

    public final Object d(List list, fk1 fk1Var) {
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM song WHERE id IN (");
        return sd0.V(fk1Var, new z5(fo0.q(list, sb, ")"), list, (byte) 15), this.a, true, false);
    }

    public final lt2 e() {
        tb8 tb8Var = new tb8((byte) 3);
        return t32.r(this.a, new String[]{"song"}, tb8Var);
    }

    public final lt2 f() {
        tb8 tb8Var = new tb8((byte) 2);
        return t32.r(this.a, new String[]{"song"}, tb8Var);
    }

    public final lt2 g(String str) {
        str.getClass();
        sj6 sj6Var = new sj6(str, (byte) 26);
        return t32.r(this.a, new String[]{"song"}, sj6Var);
    }

    public final Object h(String str, Long l, vt8 vt8Var) {
        Object objV = sd0.V(vt8Var, new b6(l, str, (byte) 5), this.a, false, true);
        return objV == jm1.X ? objV : dj9.a;
    }

    public final Object i(String str, String str2, vt8 vt8Var) {
        Object objV = sd0.V(vt8Var, new gd3(str2, str, (byte) 4), this.a, false, true);
        return objV == jm1.X ? objV : dj9.a;
    }

    public final Object j(xb8 xb8Var, fk1 fk1Var) {
        Object objV = sd0.V(fk1Var, new y97(this, xb8Var, (byte) 25), this.a, false, true);
        return objV == jm1.X ? objV : dj9.a;
    }
}
