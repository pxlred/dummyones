package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s58 extends ga0 {
    public final hs1 h;
    public final yr1 i;
    public final jx2 j;
    public final ww1 k;
    public final k58 l;
    public final fc5 m;
    public wu1 n;

    public s58(ec5 ec5Var, yr1 yr1Var, ww1 ww1Var) {
        bc5 bc5Var;
        this.i = yr1Var;
        this.k = ww1Var;
        ub5 ub5Var = new ub5();
        xb5 xb5Var = new xb5();
        List list = Collections.EMPTY_LIST;
        xt2 xt2Var = fm3.Y;
        jd7 jd7Var = jd7.i0;
        zb5 zb5Var = new zb5();
        cc5 cc5Var = cc5.d;
        Uri uri = Uri.EMPTY;
        String string = ec5Var.a.toString();
        string.getClass();
        fm3 fm3VarK = fm3.k(fm3.n(ec5Var));
        w02.L(((Uri) xb5Var.e) == null || ((UUID) xb5Var.d) != null);
        if (uri != null) {
            bc5Var = new bc5(uri, null, ((UUID) xb5Var.d) != null ? new yb5(xb5Var) : null, null, list, null, fm3VarK, -9223372036854775807L);
        } else {
            bc5Var = null;
        }
        fc5 fc5Var = new fc5(string, new wb5(ub5Var), bc5Var, new ac5(zb5Var), wc5.L, cc5Var);
        this.m = fc5Var;
        ix2 ix2Var = new ix2();
        String str = ec5Var.b;
        ix2Var.n = tj5.k(str == null ? "text/x-unknown" : str);
        ix2Var.d = ec5Var.c;
        ix2Var.e = ec5Var.d;
        ix2Var.f = ec5Var.e;
        ix2Var.b = ec5Var.f;
        String str2 = ec5Var.g;
        ix2Var.a = str2 == null ? null : str2;
        this.j = new jx2(ix2Var);
        Map map = Collections.EMPTY_MAP;
        Uri uri2 = ec5Var.a;
        w02.F("The uri must be set.", uri2);
        this.h = new hs1(uri2, 0L, 1, null, map, 0L, -1L, null, 1);
        this.l = new k58(-9223372036854775807L, true, false, fc5Var);
    }

    @Override // defpackage.ga0
    public final gd5 b(tf5 tf5Var, be beVar, long j) {
        return new r58(this.h, this.i, this.n, this.j, this.k, new yy2((CopyOnWriteArrayList) this.c.h0, 0, tf5Var), null);
    }

    @Override // defpackage.ga0
    public final fc5 h() {
        return this.m;
    }

    @Override // defpackage.ga0
    public final void m(wu1 wu1Var) {
        this.n = wu1Var;
        n(this.l);
    }

    @Override // defpackage.ga0
    public final void o(gd5 gd5Var) {
        eq eqVar = ((r58) gd5Var).l0;
        ee7 ee7Var = (ee7) eqVar.Y;
        su4 su4Var = (su4) eqVar.Z;
        if (su4Var != null) {
            su4Var.a(true);
        }
        ee7Var.Y.accept(ee7Var.X);
    }

    @Override // defpackage.ga0
    public final void j() {
    }
}
