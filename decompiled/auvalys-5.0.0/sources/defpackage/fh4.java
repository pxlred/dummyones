package defpackage;

import com.auvalys.music.core.db.AuvalysDatabase;
import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fh4 {
    public final AuvalysDatabase a;
    public final aj0 b;
    public final e86 c;
    public final sj8 d;
    public final HashMap e;
    public final wb4 f;
    public final wb4 g;
    public final m6 h;
    public final y67 i;
    public final y67 j;
    public final y67 k;
    public final y67 l;
    public final y67 m;
    public final y67 n;

    public fh4(bq bqVar, im1 im1Var) {
        bqVar.getClass();
        AuvalysDatabase auvalysDatabaseA = bqVar.a();
        this.a = auvalysDatabaseA;
        aj0 aj0Var = bqVar.e;
        this.b = aj0Var;
        this.c = n62.N(Boolean.FALSE);
        sj8 sj8VarK = k75.k("");
        this.d = sj8VarK;
        this.e = new HashMap();
        byte b = 0;
        this.f = new wb4(0, 0);
        this.g = new wb4(0, 0);
        byte b2 = 4;
        ek1 ek1Var = null;
        kt2 kt2VarP = w22.p(auvalysDatabaseA.w().a(), auvalysDatabaseA.w().j(), aj0Var.q0(ce4.E), new pg4(b2, ek1Var, b));
        byte b3 = 5;
        m6 m6Var = new m6(sj8VarK, b3);
        byte b4 = 3;
        m6 m6Var2 = new m6(new m6(new ps2(new ff4(b3), sj8VarK, null), b4), (byte) 6);
        this.h = m6Var2;
        lt2 lt2Var = new lt2(t32.r(auvalysDatabaseA.m().a, new String[]{"album"}, new a6((byte) 16)), auvalysDatabaseA.n().a(), new d81(b4, ek1Var, b4), b);
        lt2 lt2Var2 = new lt2(aj0Var.q0(ce4.b), aj0Var.q0(ce4.c), new pr(b4, ek1Var, b2), b);
        bw0 bw0VarA = dt2.a(m6Var, new ah4(ek1Var, this, b));
        du6 du6Var = ce4.C;
        byte b5 = 1;
        byte b6 = 2;
        kt2 kt2Var = new kt2(new js2[]{kt2VarP, lt2Var, lt2Var2, bw0VarA, new lt2(aj0Var.q0(du6Var), aj0Var.q0(ce4.D), new lg4(b4, ek1Var, b), b)}, new ng4(this, null), b4);
        px1 px1Var = w32.a;
        this.i = s22.p0(w02.U(kt2Var, px1Var), im1Var, w28.a(), null);
        this.j = s22.p0(w02.U(new kt2(new js2[]{kt2VarP, aj0Var.q0(ce4.e), aj0Var.q0(ce4.f), m6Var2}, new qg4(5, null), b6), px1Var), im1Var, w28.a(), null);
        this.k = s22.p0(w02.U(dt2.a(aj0Var.q0(ce4.j), new ah4(ek1Var, this, b5)), px1Var), im1Var, w28.a(), null);
        byte b7 = 3;
        this.l = s22.p0(w02.U(new kt2(new js2[]{new lt2(t32.r(auvalysDatabaseA.m().a, new String[]{"album"}, new a6((byte) 17)), t32.r(auvalysDatabaseA.A().a, new String[]{"song", "download"}, new tb8(b)), new d81(b7, ek1Var, b6), b), aj0Var.q0(ce4.m), new lt2(aj0Var.q0(ce4.k), aj0Var.q0(ce4.l), new pr(b7, ek1Var, b7), b), aj0Var.q0(du6Var), m6Var2}, new jg4(null), b7), px1Var), im1Var, w28.a(), null);
        int i = 3;
        this.m = s22.p0(w02.U(new kt2(new js2[]{new lt2(t32.r(auvalysDatabaseA.n().a, new String[]{"artist"}, new gk((byte) 20)), auvalysDatabaseA.A().e(), new d81(i, ek1Var, (byte) 4), (byte) 0), aj0Var.q0(ce4.q), new lt2(aj0Var.q0(ce4.o), aj0Var.q0(ce4.p), new pr(i, ek1Var, (byte) 5), (byte) 0), m6Var2}, new og4(5, null), b6), px1Var), im1Var, w28.a(), null);
        js2 js2VarQ0 = aj0Var.q0(ce4.s);
        byte b8 = 19;
        lt2 lt2VarR = t32.r(auvalysDatabaseA.x().a, new String[]{"podcast"}, new vg6(b8));
        lt2 lt2VarR2 = t32.r(auvalysDatabaseA.n().a, new String[]{"artist"}, new gk(b8));
        byte b9 = 4;
        ek1 ek1Var2 = null;
        this.n = s22.p0(w02.U(new kt2(new js2[]{js2VarQ0, lt2VarR, lt2VarR2, w22.p(auvalysDatabaseA.A().b(), t32.r(auvalysDatabaseA.A().a, new String[]{"song"}, new tb8(b9)), aj0Var.q0(du6Var), new pg4(b9, ek1Var2, b5)), w22.p(aj0Var.q0(ce4.h), aj0Var.q0(ce4.i), auvalysDatabaseA.p().a(), new rg4(b9, ek1Var2, (byte) 0))}, new sg4(null), (byte) 3), px1Var), im1Var, w28.a(), null);
    }

    public final k94 a(dd4 dd4Var) {
        dd4Var.getClass();
        HashMap map = this.e;
        Object k94Var = map.get(dd4Var);
        if (k94Var == null) {
            k94Var = new k94(0, 0);
            map.put(dd4Var, k94Var);
        }
        return (k94) k94Var;
    }
}
