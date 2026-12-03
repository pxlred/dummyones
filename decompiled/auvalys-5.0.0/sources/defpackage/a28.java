package defpackage;

import android.app.Application;
import android.graphics.Bitmap;
import android.net.Uri;
import com.auvalys.music.feature.lyrics.share.ShareVideoActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a28 extends lm {
    public d31 A;
    public boolean B;
    public go0 C;
    public final bq c;
    public boolean d;
    public s18 e;
    public final e86 f;
    public final e86 g;
    public final e86 h;
    public final e86 i;
    public final c86 j;
    public final e86 k;
    public final e86 l;
    public String m;
    public List n;
    public List o;
    public final c86 p;
    public final c86 q;
    public final c86 r;
    public final e86 s;
    public final a86 t;
    public final e86 u;
    public final e86 v;
    public float w;
    public final b86 x;
    public final e86 y;
    public el2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a28(Application application) {
        super(application);
        application.getClass();
        this.c = y76.D(application);
        int i = ShareVideoActivity.A0;
        this.e = a52.W(null);
        Boolean bool = Boolean.FALSE;
        this.f = n62.N(bool);
        this.g = n62.N(null);
        ge2 ge2Var = ge2.X;
        this.h = n62.N(ge2Var);
        this.i = n62.N(ge2Var);
        this.j = new c86(0L);
        this.k = n62.N(pt9.LYRICS);
        this.l = n62.N(new y08(null, 125));
        this.n = ge2Var;
        this.o = ge2Var;
        this.p = new c86(0L);
        this.q = new c86(0L);
        this.r = new c86(15000L);
        this.s = n62.N(iq8.X);
        this.t = new a86(0.0f);
        this.u = n62.N(null);
        this.v = n62.N(bool);
        this.x = new b86(0);
        this.y = n62.N(bool);
    }

    @Override // defpackage.iu9
    public final void d() {
        go0 go0Var = this.C;
        if (go0Var != null) {
            as9 as9Var = (as9) go0Var.k;
            if (as9Var != null) {
                try {
                    zd9 zd9Var = as9Var.g;
                    if (zd9Var != null) {
                        zd9Var.b();
                    }
                } catch (Throwable unused) {
                }
                as9Var.g = null;
                try {
                    as9Var.c.d.a();
                } catch (Throwable unused2) {
                }
                as9Var.d.delete();
            }
            go0Var.k = null;
        }
        this.C = null;
        el2 el2Var = this.z;
        if (el2Var != null) {
            el2Var.i1();
        }
        this.z = null;
        if (this.B) {
            el2 el2Var2 = vh6.a;
            el2 el2Var3 = vh6.a;
            if (el2Var3 != null) {
                el2Var3.V(true);
            }
        }
    }

    public final d31 e() {
        boolean zI = i();
        c86 c86Var = this.j;
        if (!zI) {
            return hl8.k(this.q.h(), this.r.h(), c86Var.h());
        }
        List list = (List) this.i.getValue();
        long jH = c86Var.h();
        long jH2 = this.p.h();
        list.getClass();
        if (!list.isEmpty()) {
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((ur9) it.next()).b >= 0) {
                    }
                }
            }
            Iterator it2 = list.iterator();
            if (!it2.hasNext()) {
                ju1.p();
                return null;
            }
            long j = ((ur9) it2.next()).b;
            while (it2.hasNext()) {
                long j2 = ((ur9) it2.next()).b;
                if (j > j2) {
                    j = j2;
                }
            }
            Iterator it3 = list.iterator();
            if (!it3.hasNext()) {
                ju1.p();
                return null;
            }
            ur9 ur9Var = (ur9) it3.next();
            long jMax = Math.max(ur9Var.c, ur9Var.b);
            while (it3.hasNext()) {
                ur9 ur9Var2 = (ur9) it3.next();
                long jMax2 = Math.max(ur9Var2.c, ur9Var2.b);
                if (jMax < jMax2) {
                    jMax = jMax2;
                }
            }
            return hl8.j((j - 800) + v62.C(jH2, -10000L, 10000L), 600 + jMax, jH);
        }
        qi0.n("lines without times");
        return null;
    }

    public final boolean f() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    public final y08 g() {
        return (y08) this.l.getValue();
    }

    public final boolean h() {
        return ((Boolean) this.y.getValue()).booleanValue();
    }

    public final boolean i() {
        List list = (List) this.i.getValue();
        list.getClass();
        if (list.isEmpty()) {
            return false;
        }
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((ur9) it.next()).b < 0) {
                return false;
            }
        }
        return true;
    }

    public final ct9 j() {
        d31 d31VarE = e();
        pt9 pt9Var = (pt9) this.k.getValue();
        y08 y08VarG = g();
        s18 s18Var = this.e;
        String str = s18Var.b;
        String str2 = s18Var.c;
        Bitmap bitmap = (Bitmap) this.g.getValue();
        List list = (List) this.h.getValue();
        ArrayList arrayListP = hl8.p((List) this.i.getValue(), d31VarE);
        long j = d31VarE.a;
        return new ct9(pt9Var, y08VarG, str, str2, bitmap, list, arrayListP, j, d31VarE.b - j, this.j.h(), hl8.p(this.n, d31VarE), hl8.p(this.o, d31VarE));
    }

    public final void k(iq8 iq8Var) {
        this.s.setValue(iq8Var);
    }

    public final void l() {
        bc5 bc5Var;
        el2 el2Var = this.z;
        if (el2Var == null) {
            return;
        }
        d31 d31VarE = e();
        if (d31VarE.equals(this.A)) {
            return;
        }
        this.A = d31VarE;
        String str = this.e.a;
        long j = d31VarE.a;
        long j2 = d31VarE.b;
        xb5 xb5Var = new xb5();
        List list = Collections.EMPTY_LIST;
        xt2 xt2Var = fm3.Y;
        jd7 jd7Var = jd7.i0;
        zb5 zb5Var = new zb5();
        cc5 cc5Var = cc5.d;
        List list2 = md8.a;
        Uri uri = Uri.parse("auvalys://song/".concat(str));
        ub5 ub5Var = new ub5();
        ub5Var.c(j);
        ub5Var.a(j2);
        ub5 ub5VarA = new vb5(ub5Var).a();
        w02.L(((Uri) xb5Var.e) == null || ((UUID) xb5Var.d) != null);
        if (uri != null) {
            bc5Var = new bc5(uri, null, ((UUID) xb5Var.d) != null ? new yb5(xb5Var) : null, null, list, null, jd7Var, -9223372036854775807L);
        } else {
            bc5Var = null;
        }
        el2Var.q0(new fc5(str, new wb5(ub5VarA), bc5Var, new ac5(zb5Var), wc5.L, cc5Var));
        el2Var.c();
    }

    public final void m() {
        if (h()) {
            el2 el2Var = this.z;
            if (el2Var != null) {
                el2Var.V(false);
            }
            this.y.setValue(Boolean.FALSE);
            return;
        }
        Application application = this.b;
        el2 el2VarA = this.z;
        if (el2VarA == null) {
            ik2 ik2Var = new ik2(application);
            bq bqVar = this.c;
            bqVar.getClass();
            ik2Var.c(jl8.i(bqVar, application));
            ty tyVar = new ty(2, 0, 1, 1, 0, false, true);
            w02.L(!ik2Var.D);
            ik2Var.k = tyVar;
            el2VarA = ik2Var.a();
            el2VarA.n0(1);
            el2VarA.m.a(new z18(this));
            this.z = el2VarA;
        }
        l();
        el2 el2Var2 = vh6.a;
        el2 el2Var3 = vh6.a;
        if (el2Var3 != null && el2Var3.h0()) {
            el2Var3.V(false);
            this.B = true;
        }
        el2VarA.f(0.0f);
        el2VarA.V(true);
        this.y.setValue(Boolean.TRUE);
    }
}
