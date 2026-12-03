package defpackage;

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.os.Build;
import java.util.LinkedHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qc0 extends g89 {
    public final LinkedBlockingQueue h0;
    public final z33 i0;
    public final boolean j0;
    public tx1 k0;
    public h43 l0;
    public int m0;
    public boolean n0;
    public boolean o0;

    public qc0(z33 z33Var, ar9 ar9Var, boolean z) {
        super(ar9Var);
        this.i0 = z33Var;
        this.h0 = new LinkedBlockingQueue();
        this.j0 = z;
    }

    @Override // defpackage.g89
    public final void b() throws vq9 {
        this.h0.clear();
        this.o0 = false;
        this.n0 = false;
        this.m0 = 0;
        h43 h43Var = this.l0;
        if (h43Var != null) {
            try {
                h43Var.a();
                this.l0 = null;
            } catch (k43 e) {
                throw vq9.a(-9223372036854775807L, e);
            }
        }
        super.b();
    }

    @Override // defpackage.g89
    public final void e(final Bitmap bitmap, final my2 my2Var, final mi1 mi1Var) {
        this.X.f(new zq9() { // from class: oc0
            @Override // defpackage.zq9
            public final void run() {
                mi1 mi1Var2 = mi1Var;
                w02.z("Bitmap queued but no timestamps provided.", mi1Var2.b());
                qc0 qc0Var = this.a;
                qc0Var.h0.add(new pc0(bitmap, my2Var, mi1Var2));
                qc0Var.p();
                qc0Var.n0 = false;
            }
        }, true);
    }

    @Override // defpackage.g89
    public final void h() {
        this.X.f(new nc0(this, (byte) 2), true);
    }

    @Override // defpackage.e43
    public final void j() {
        this.X.f(new nc0(this, (byte) 1), true);
    }

    @Override // defpackage.g89
    public final void n(tx1 tx1Var) {
        this.m0 = 0;
        this.k0 = tx1Var;
    }

    @Override // defpackage.g89
    public final void o() {
        this.X.f(new nc0(this, (byte) 0), true);
    }

    public final void p() {
        Gainmap gainmap;
        if (this.h0.isEmpty() || this.m0 == 0) {
            return;
        }
        pc0 pc0Var = (pc0) this.h0.element();
        my2 my2Var = pc0Var.b;
        mi1 mi1Var = pc0Var.c;
        w02.L(mi1Var.b());
        long j = pc0Var.b.b;
        w02.L(mi1Var.b());
        int i = mi1Var.e;
        mi1Var.e = i + 1;
        long jRound = Math.round(mi1Var.b * i);
        w02.L(jRound >= 0);
        long j2 = jRound + j;
        if (!this.o0) {
            this.o0 = true;
            Bitmap bitmap = pc0Var.a;
            try {
                h43 h43Var = this.l0;
                if (h43Var != null) {
                    h43Var.a();
                }
                int iN = k75.N();
                k75.r0(iN, bitmap);
                jx2 jx2Var = my2Var.a;
                this.l0 = new h43(iN, -1, jx2Var.v, jx2Var.w);
                if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                    tx1 tx1Var = this.k0;
                    tx1Var.getClass();
                    Gainmap gainmap2 = bitmap.getGainmap();
                    gainmap2.getClass();
                    Gainmap gainmapG = zi.g(gainmap2);
                    if (tx1Var.k && ((gainmap = tx1Var.s) == null || !e32.j(gainmap, gainmapG))) {
                        tx1Var.v = false;
                        tx1Var.s = gainmapG;
                        int i2 = tx1Var.t;
                        if (i2 == -1) {
                            Bitmap gainmapContents = gainmapG.getGainmapContents();
                            int iN2 = k75.N();
                            k75.r0(iN2, gainmapContents);
                            tx1Var.t = iN2;
                        } else {
                            k75.r0(i2, gainmapG.getGainmapContents());
                        }
                    }
                }
                if (this.j0) {
                    tx1 tx1Var2 = this.k0;
                    tx1Var2.getClass();
                    w02.L(tx1Var2.a.c == 1);
                    tx1Var2.u = true;
                    tx1Var2.v = false;
                }
            } catch (k43 e) {
                throw vq9.a(-9223372036854775807L, e);
            }
        }
        this.m0--;
        tx1 tx1Var3 = this.k0;
        tx1Var3.getClass();
        z33 z33Var = this.i0;
        h43 h43Var2 = this.l0;
        h43Var2.getClass();
        tx1Var3.d(z33Var, h43Var2, j2);
        jx2 jx2Var2 = my2Var.a;
        LinkedHashMap linkedHashMap = et1.a;
        synchronized (et1.class) {
        }
        if (pc0Var.c.b()) {
            return;
        }
        this.o0 = false;
        ((pc0) this.h0.remove()).a.recycle();
        if (this.h0.isEmpty() && this.n0) {
            tx1 tx1Var4 = this.k0;
            tx1Var4.getClass();
            tx1Var4.b();
            et1.a();
            this.n0 = false;
        }
    }
}
