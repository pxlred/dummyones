package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tj6 {
    public final lj7 a;
    public final dj5 b = new dj5((byte) 11);
    public final xd5 c = new xd5((Object) new dj5((byte) 12), (Object) new d6(25), (byte) 21);

    public tj6(lj7 lj7Var) {
        this.a = lj7Var;
    }

    public final lt2 a() {
        vg6 vg6Var = new vg6((byte) 13);
        return t32.r(this.a, new String[]{"playlist"}, vg6Var);
    }

    public final Object b(String str, ek1 ek1Var) {
        Object objV = sd0.V(ek1Var, new sj6(str, (byte) 0), this.a, false, true);
        return objV == jm1.X ? objV : dj9.a;
    }

    public final lt2 c(String str) {
        str.getClass();
        y05 y05Var = new y05(str, (byte) 28);
        return t32.r(this.a, new String[]{"playlist_song", "song"}, y05Var);
    }

    public final Object d(String str, vt8 vt8Var) {
        Object objV = sd0.V(vt8Var, new sj6(str, (byte) 2), this.a, false, true);
        return objV == jm1.X ? objV : dj9.a;
    }

    public final Object e(String str, vt8 vt8Var) {
        return sd0.V(vt8Var, new sj6(str, (byte) 4), this.a, true, false);
    }

    public final Object f(String str, fk1 fk1Var) {
        return sd0.V(fk1Var, new sj6(str, (byte) 1), this.a, true, false);
    }

    public final Object g(ArrayList arrayList, vt8 vt8Var) {
        Object objV = sd0.V(vt8Var, new z66(this, arrayList, (byte) 8), this.a, false, true);
        return objV == jm1.X ? objV : dj9.a;
    }

    public final Object h(String str, String str2, long j, vt8 vt8Var) {
        Object objV = sd0.V(vt8Var, new rj6(str2, j, str, (byte) 1), this.a, false, true);
        return objV == jm1.X ? objV : dj9.a;
    }

    public final lt2 i(String str) {
        str.getClass();
        sj6 sj6Var = new sj6(str, (byte) 3);
        return t32.r(this.a, new String[]{"playlist_song", "song"}, sj6Var);
    }

    public final lt2 j() {
        vg6 vg6Var = new vg6((byte) 14);
        return t32.r(this.a, new String[]{"playlist_song", "song"}, vg6Var);
    }

    public final Object k(String str, long j, vt8 vt8Var) {
        Object objV = sd0.V(vt8Var, new pj6(j, str, (byte) 0), this.a, false, true);
        return objV == jm1.X ? objV : dj9.a;
    }

    public final Object l(fk6 fk6Var, vt8 vt8Var) {
        Object objV = sd0.V(vt8Var, new z66(this, fk6Var, (byte) 9), this.a, false, true);
        return objV == jm1.X ? objV : dj9.a;
    }
}
