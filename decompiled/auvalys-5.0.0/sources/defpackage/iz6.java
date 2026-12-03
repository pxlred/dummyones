package defpackage;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class iz6 implements tu4 {
    public final Uri a;
    public final kk8 b;
    public final eq c;
    public final lz6 d;
    public final ug1 e;
    public volatile boolean g;
    public long i;
    public hs1 j;
    public vc9 k;
    public boolean l;
    public final /* synthetic */ lz6 m;
    public final nk f = new nk();
    public boolean h = true;

    public iz6(lz6 lz6Var, Uri uri, as1 as1Var, eq eqVar, lz6 lz6Var2, ug1 ug1Var) {
        this.m = lz6Var;
        this.a = uri;
        this.b = new kk8(as1Var);
        this.c = eqVar;
        this.d = lz6Var2;
        this.e = ug1Var;
        qu4.f.getAndIncrement();
        this.j = c(null, 0L);
    }

    @Override // defpackage.tu4
    public final void a() {
        as1 hi3Var;
        dn2 dn2Var;
        int i;
        int iC = 0;
        String str = null;
        while (iC == 0 && !this.g) {
            try {
                long j = this.f.a;
                hs1 hs1VarC = c(str, j);
                this.j = hs1VarC;
                long j2 = this.b.j(hs1VarC);
                if (this.g) {
                    if (iC != 1 && this.c.B() != -1) {
                        this.f.a = this.c.B();
                    }
                    bi1.m(this.b);
                    return;
                }
                List list = (List) this.b.X.g().get("ETag");
                str = (list == null || list.isEmpty()) ? null : (String) list.get(0);
                if (j2 != -1) {
                    j2 += j;
                    lz6 lz6Var = this.m;
                    lz6Var.v0.post(new ez6(lz6Var, (byte) 0));
                }
                long j3 = j2;
                this.m.x0 = ji3.d(this.b.X.g());
                kk8 kk8Var = this.b;
                ji3 ji3Var = this.m.x0;
                if (ji3Var == null || (i = ji3Var.f) == -1) {
                    hi3Var = kk8Var;
                } else {
                    hi3Var = new hi3(kk8Var, i, this);
                    vc9 vc9VarZ = this.m.z(new kz6(0, true));
                    this.k = vc9VarZ;
                    vc9VarZ.g(lz6.X0);
                }
                this.c.I(hi3Var, this.a, this.b.X.g(), j, j3, this.d);
                if (this.m.x0 != null && (dn2Var = (dn2) this.c.Z) != null && (dn2Var instanceof qn5)) {
                    ((qn5) dn2Var).r = true;
                }
                if (this.h) {
                    eq eqVar = this.c;
                    long j4 = this.i;
                    dn2 dn2Var2 = (dn2) eqVar.Z;
                    dn2Var2.getClass();
                    dn2Var2.d(j, j4);
                    this.h = false;
                }
                while (iC == 0 && !this.g) {
                    try {
                        this.e.a();
                        eq eqVar2 = this.c;
                        nk nkVar = this.f;
                        dn2 dn2Var3 = (dn2) eqVar2.Z;
                        dn2Var3.getClass();
                        aw1 aw1Var = (aw1) eqVar2.h0;
                        aw1Var.getClass();
                        iC = dn2Var3.c(aw1Var, nkVar);
                        long jB = this.c.B();
                        if (jB > this.m.n0 + j) {
                            this.e.d();
                            lz6 lz6Var2 = this.m;
                            lz6Var2.v0.post(lz6Var2.u0);
                            j = jB;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (iC == 1) {
                    iC = 0;
                } else if (this.c.B() != -1) {
                    this.f.a = this.c.B();
                }
                bi1.m(this.b);
            } catch (Throwable th) {
                if (iC != 1 && this.c.B() != -1) {
                    this.f.a = this.c.B();
                }
                bi1.m(this.b);
                throw th;
            }
        }
    }

    @Override // defpackage.tu4
    public final void b() {
        this.g = true;
    }

    public final hs1 c(String str, long j) {
        Map mapH = lz6.W0;
        if (str != null && !str.startsWith("W/")) {
            yy2 yy2Var = new yy2(4);
            yy2Var.w(mapH.entrySet());
            yy2Var.v("If-Range", str);
            mapH = yy2Var.h();
        }
        Map map = Collections.EMPTY_MAP;
        String str2 = this.m.m0;
        Uri uri = this.a;
        w02.F("The uri must be set.", uri);
        return new hs1(uri, 0L, 1, null, mapH, j, -1L, str2, 6);
    }
}
