package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oj8 implements ol9, mm9 {
    public final sp0 X;
    public final b30 Y;
    public final rm9 Z;
    public final Object h0;
    public ul9 i0;
    public final ArrayList j0;
    public long k0;
    public int l0;
    public int m0;
    public boolean n0;
    public Integer o0;
    public Integer p0;
    public Integer q0;

    public oj8(sp0 sp0Var, b30 b30Var, rm9 rm9Var) {
        sp0Var.getClass();
        rm9Var.getClass();
        this.X = sp0Var;
        this.Y = b30Var;
        this.Z = rm9Var;
        this.h0 = new Object();
        this.j0 = new ArrayList();
        this.l0 = 2;
        this.m0 = 1;
    }

    @Override // defpackage.mm9
    public final void a(LinkedHashSet linkedHashSet) {
        rr5.Y(this.Z.e, null, null, new qd6((ek1) null, i81.x1(linkedHashSet), this), 3);
    }

    @Override // defpackage.ol9
    public final void b(ul9 ul9Var) {
        this.i0 = ul9Var;
        f();
    }

    public final void c(Exception exc) {
        List listS1;
        synchronized (this.h0) {
            listS1 = i81.s1(this.j0);
            this.j0.clear();
        }
        Iterator it = listS1.iterator();
        while (it.hasNext()) {
            ((ed1) it.next()).q0(exc);
        }
    }

    public final int d(int i, boolean z, Integer num) {
        int iIntValue = num != null ? num.intValue() : i != 0 ? i != 1 ? 1 : 3 : this.Y.b();
        if (z && mj7.F0(this.X.b)) {
            if (o32.P(3, "CXCP")) {
                Log.d("CXCP", "State3AControl.invalidate: trying external flash AE mode.");
            }
            iIntValue = 5;
        }
        if (o32.P(3, "CXCP")) {
            Log.d("CXCP", "State3AControl.getFinalPreferredAeMode: preferAeMode = " + iIntValue);
        }
        return iIntValue;
    }

    public final int e() {
        int iD0;
        synchronized (this.h0) {
            try {
                lp0 lp0Var = this.X.b;
                int i = this.l0;
                boolean z = this.n0;
                Integer num = this.o0;
                if (num == null && (num = this.p0) == null) {
                    num = null;
                }
                iD0 = mj7.D0(lp0Var, d(i, z, num));
            } catch (Throwable th) {
                throw th;
            }
        }
        return iD0;
    }

    public final ed1 f() {
        ed1 ed1Var = new ed1();
        zc7 zc7Var = new zc7();
        synchronized (this.h0) {
            this.j0.add(ed1Var);
            long j = this.k0 + 1;
            this.k0 = j;
            zc7Var.X = j;
        }
        rr5.Y(this.Z.e, null, null, new nj8((ek1) null, this, zc7Var), 3);
        return ed1Var;
    }

    @Override // defpackage.ol9
    public final void reset() {
        synchronized (this.h0) {
            this.n0 = false;
            this.o0 = null;
            this.p0 = null;
            this.q0 = null;
            this.l0 = 2;
            this.m0 = 1;
        }
        f();
    }
}
