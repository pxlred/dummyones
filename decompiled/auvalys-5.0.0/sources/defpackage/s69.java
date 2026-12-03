package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s69 implements af6 {
    public final View a;
    public final eq b;
    public final fg c;
    public boolean d;
    public h13 e;
    public h13 f;
    public h69 g;
    public ol3 h;
    public final ArrayList i;
    public final g84 j;
    public Rect k;
    public final pq1 l;
    public final dr5 m;
    public xx8 n;

    public s69(View view, rg rgVar, fg fgVar) {
        eq eqVar = new eq(view);
        this.a = view;
        this.b = eqVar;
        this.c = fgVar;
        this.e = new e59((byte) 5);
        this.f = new e59((byte) 6);
        this.g = new h69(q79.b, 4, "");
        this.h = ol3.g;
        this.i = new ArrayList();
        this.j = q42.I(fc4.Y, new qg8((Object) this, (byte) 9));
        this.l = new pq1(rgVar, eqVar);
        this.m = new dr5(new r69[16]);
    }

    @Override // defpackage.af6
    public final void a() {
        i(r69.X);
    }

    @Override // defpackage.af6
    public final void b() {
        i(r69.Z);
    }

    @Override // defpackage.af6
    public final void c(h69 h69Var, gy5 gy5Var, c79 c79Var, kk kkVar, qc7 qc7Var, qc7 qc7Var2) {
        pq1 pq1Var = this.l;
        synchronized (pq1Var.c) {
            try {
                pq1Var.j = h69Var;
                pq1Var.l = gy5Var;
                pq1Var.k = c79Var;
                pq1Var.m = kkVar;
                pq1Var.n = qc7Var;
                pq1Var.o = qc7Var2;
                if (pq1Var.e || pq1Var.d) {
                    pq1Var.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.af6
    public final void d() {
        this.d = false;
        this.e = new e59((byte) 3);
        this.f = new e59((byte) 4);
        this.k = null;
        i(r69.Y);
    }

    @Override // defpackage.af6
    public final void e(h69 h69Var, ol3 ol3Var, zu7 zu7Var, fl1 fl1Var) {
        this.d = true;
        this.g = h69Var;
        this.h = ol3Var;
        this.e = zu7Var;
        this.f = fl1Var;
        i(r69.X);
    }

    @Override // defpackage.af6
    public final void f(h69 h69Var, h69 h69Var2) {
        boolean z = (q79.b(this.g.b, h69Var2.b) && tt3.o0(this.g.c, h69Var2.c)) ? false : true;
        this.g = h69Var2;
        int size = this.i.size();
        for (int i = 0; i < size; i++) {
            jc7 jc7Var = (jc7) ((WeakReference) this.i.get(i)).get();
            if (jc7Var != null) {
                jc7Var.d = h69Var2;
            }
        }
        pq1 pq1Var = this.l;
        synchronized (pq1Var.c) {
            pq1Var.j = null;
            pq1Var.l = null;
            pq1Var.k = null;
            pq1Var.m = jk.h0;
            pq1Var.n = null;
            pq1Var.o = null;
        }
        if (tt3.o0(h69Var, h69Var2)) {
            if (z) {
                eq eqVar = this.b;
                int iF = q79.f(h69Var2.b);
                int iE = q79.e(h69Var2.b);
                q79 q79Var = this.g.c;
                int iF2 = q79Var != null ? q79.f(q79Var.a) : -1;
                q79 q79Var2 = this.g.c;
                ((InputMethodManager) ((g84) eqVar.Z).getValue()).updateSelection((View) eqVar.Y, iF, iE, iF2, q79Var2 != null ? q79.e(q79Var2.a) : -1);
                return;
            }
            return;
        }
        if (h69Var != null && (!tt3.o0(h69Var.a.Y, h69Var2.a.Y) || (q79.b(h69Var.b, h69Var2.b) && !tt3.o0(h69Var.c, h69Var2.c)))) {
            eq eqVar2 = this.b;
            ((InputMethodManager) ((g84) eqVar2.Z).getValue()).restartInput((View) eqVar2.Y);
            return;
        }
        int size2 = this.i.size();
        for (int i2 = 0; i2 < size2; i2++) {
            jc7 jc7Var2 = (jc7) ((WeakReference) this.i.get(i2)).get();
            if (jc7Var2 != null) {
                h69 h69Var3 = this.g;
                eq eqVar3 = this.b;
                if (jc7Var2.h) {
                    jc7Var2.d = h69Var3;
                    if (jc7Var2.f) {
                        ((InputMethodManager) ((g84) eqVar3.Z).getValue()).updateExtractedText((View) eqVar3.Y, jc7Var2.e, e32.K(h69Var3));
                    }
                    q79 q79Var3 = h69Var3.c;
                    long j = h69Var3.b;
                    int iF3 = q79Var3 != null ? q79.f(q79Var3.a) : -1;
                    q79 q79Var4 = h69Var3.c;
                    ((InputMethodManager) ((g84) eqVar3.Z).getValue()).updateSelection((View) eqVar3.Y, q79.f(j), q79.e(j), iF3, q79Var4 != null ? q79.e(q79Var4.a) : -1);
                }
            }
        }
    }

    @Override // defpackage.af6
    public final void g() {
        i(r69.h0);
    }

    @Override // defpackage.af6
    public final void h(qc7 qc7Var) {
        Rect rect;
        this.k = new Rect(k75.m0(qc7Var.a), k75.m0(qc7Var.b), k75.m0(qc7Var.c), k75.m0(qc7Var.d));
        if (!this.i.isEmpty() || (rect = this.k) == null) {
            return;
        }
        this.a.requestRectangleOnScreen(new Rect(rect));
    }

    public final void i(r69 r69Var) {
        this.m.b(r69Var);
        if (this.n == null) {
            xx8 xx8Var = new xx8(this, (byte) 1);
            this.c.execute(xx8Var);
            this.n = xx8Var;
        }
    }
}
