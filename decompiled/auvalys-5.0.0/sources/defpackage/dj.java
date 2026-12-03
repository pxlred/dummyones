package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dj implements af6 {
    public jc4 a;
    public yi8 b;
    public tc4 c;
    public f28 d;

    @Override // defpackage.af6
    public final void a() {
        j(null);
    }

    @Override // defpackage.af6
    public final void b() {
        kb8 kb8Var;
        jc4 jc4Var = this.a;
        if (jc4Var == null || (kb8Var = (kb8) dt1.M(jc4Var, jg1.s)) == null) {
            return;
        }
        ((e02) kb8Var).b();
    }

    @Override // defpackage.af6
    public final void c(h69 h69Var, gy5 gy5Var, c79 c79Var, kk kkVar, qc7 qc7Var, qc7 qc7Var2) {
        tc4 tc4Var = this.c;
        if (tc4Var != null) {
            mc4 mc4Var = tc4Var.m;
            synchronized (mc4Var.c) {
                try {
                    mc4Var.j = h69Var;
                    mc4Var.l = gy5Var;
                    mc4Var.k = c79Var;
                    mc4Var.m = qc7Var;
                    mc4Var.n = qc7Var2;
                    if (mc4Var.e || mc4Var.d) {
                        mc4Var.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.af6
    public final void d() throws Throwable {
        yi8 yi8Var = this.b;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        this.b = null;
        xq5 xq5VarI = i();
        if (xq5VarI != null) {
            ((f28) xq5VarI).g();
        }
    }

    @Override // defpackage.af6
    public final void e(h69 h69Var, ol3 ol3Var, zu7 zu7Var, fl1 fl1Var) {
        j(new aa((Object) h69Var, (Object) this, (Object) ol3Var, (Object) zu7Var, (Object) fl1Var, (byte) 1));
    }

    @Override // defpackage.af6
    public final void f(h69 h69Var, h69 h69Var2) {
        tc4 tc4Var = this.c;
        if (tc4Var != null) {
            boolean z = (q79.b(tc4Var.h.b, h69Var2.b) && tt3.o0(tc4Var.h.c, h69Var2.c)) ? false : true;
            tc4Var.h = h69Var2;
            int size = tc4Var.j.size();
            for (int i = 0; i < size; i++) {
                kc7 kc7Var = (kc7) ((WeakReference) tc4Var.j.get(i)).get();
                if (kc7Var != null) {
                    kc7Var.g = h69Var2;
                }
            }
            mc4 mc4Var = tc4Var.m;
            synchronized (mc4Var.c) {
                mc4Var.j = null;
                mc4Var.l = null;
                mc4Var.k = null;
                mc4Var.m = null;
                mc4Var.n = null;
            }
            if (tt3.o0(h69Var, h69Var2)) {
                if (z) {
                    yq3 yq3Var = tc4Var.b;
                    int iF = q79.f(h69Var2.b);
                    int iE = q79.e(h69Var2.b);
                    q79 q79Var = tc4Var.h.c;
                    int iF2 = q79Var != null ? q79.f(q79Var.a) : -1;
                    q79 q79Var2 = tc4Var.h.c;
                    yq3Var.T().updateSelection((View) yq3Var.Y, iF, iE, iF2, q79Var2 != null ? q79.e(q79Var2.a) : -1);
                    return;
                }
                return;
            }
            if (h69Var != null && (!tt3.o0(h69Var.a.Y, h69Var2.a.Y) || (q79.b(h69Var.b, h69Var2.b) && !tt3.o0(h69Var.c, h69Var2.c)))) {
                yq3 yq3Var2 = tc4Var.b;
                yq3Var2.T().restartInput((View) yq3Var2.Y);
                return;
            }
            int size2 = tc4Var.j.size();
            for (int i2 = 0; i2 < size2; i2++) {
                kc7 kc7Var2 = (kc7) ((WeakReference) tc4Var.j.get(i2)).get();
                if (kc7Var2 != null) {
                    h69 h69Var3 = tc4Var.h;
                    yq3 yq3Var3 = tc4Var.b;
                    if (kc7Var2.k) {
                        kc7Var2.g = h69Var3;
                        if (kc7Var2.i) {
                            yq3Var3.T().updateExtractedText((View) yq3Var3.Y, kc7Var2.h, i52.b0(h69Var3));
                        }
                        q79 q79Var3 = h69Var3.c;
                        long j = h69Var3.b;
                        int iF3 = q79Var3 != null ? q79.f(q79Var3.a) : -1;
                        q79 q79Var4 = h69Var3.c;
                        yq3Var3.T().updateSelection((View) yq3Var3.Y, q79.f(j), q79.e(j), iF3, q79Var4 != null ? q79.e(q79Var4.a) : -1);
                    }
                }
            }
        }
    }

    @Override // defpackage.af6
    public final void g() {
        kb8 kb8Var;
        jc4 jc4Var = this.a;
        if (jc4Var == null || (kb8Var = (kb8) dt1.M(jc4Var, jg1.s)) == null) {
            return;
        }
        ((e02) kb8Var).a();
    }

    @Override // defpackage.af6
    public final void h(qc7 qc7Var) {
        Rect rect;
        tc4 tc4Var = this.c;
        if (tc4Var != null) {
            tc4Var.l = new Rect(k75.m0(qc7Var.a), k75.m0(qc7Var.b), k75.m0(qc7Var.c), k75.m0(qc7Var.d));
            if (!tc4Var.j.isEmpty() || (rect = tc4Var.l) == null) {
                return;
            }
            tc4Var.a.requestRectangleOnScreen(new Rect(rect));
        }
    }

    public final xq5 i() {
        f28 f28Var = this.d;
        if (f28Var != null) {
            return f28Var;
        }
        if (!lq8.a) {
            return null;
        }
        f28 f28VarT = eh9.t(0, 2, xf0.Z);
        this.d = f28VarT;
        return f28VarT;
    }

    public final void j(aa aaVar) {
        jc4 jc4Var = this.a;
        if (jc4Var == null) {
            return;
        }
        yi8 yi8VarY = null;
        yb ybVar = new yb((Object) aaVar, (Object) this, (Object) jc4Var, (ek1) yi8VarY, (byte) 1);
        if (jc4Var.r0) {
            yi8VarY = rr5.Y(jc4Var.f1(), null, lm1.h0, new kh1(jc4Var, ybVar, yi8VarY, (byte) 23), 1);
        }
        this.b = yi8VarY;
    }

    public final void k(jc4 jc4Var) {
        jc4 jc4Var2 = this.a;
        if (jc4Var2 != jc4Var) {
            jq3.c("Expected textInputModifierNode to be " + jc4Var + " but was " + jc4Var2);
        }
        this.a = null;
    }
}
