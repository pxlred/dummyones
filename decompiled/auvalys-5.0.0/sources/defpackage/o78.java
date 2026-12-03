package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o78 implements cg1, Iterable, o44 {
    public int Y;
    public int h0;
    public int i0;
    public boolean k0;
    public int l0;
    public HashMap n0;
    public yp5 o0;
    public int[] X = new int[0];
    public Object[] Z = new Object[0];
    public final Object j0 = new Object();
    public ArrayList m0 = new ArrayList();

    public final int a(w23 w23Var) {
        if (this.k0) {
            pf1.a("Use active SlotWriter to determine anchor location instead");
        }
        if (!w23Var.a()) {
            qt6.a("Anchor refers to a group that was removed");
        }
        return w23Var.a;
    }

    public final void b() {
        this.n0 = new HashMap();
    }

    public final void c(fe7 fe7Var) {
        r78 r78VarF = f();
        try {
            r78VarF.m(r78VarF.t, new w0(fe7Var, (byte) 8));
            r78VarF.G();
            r78VarF.e(true);
        } catch (Throwable th) {
            r78VarF.e(false);
            throw th;
        }
    }

    public final n78 e() {
        if (this.k0) {
            qi0.p("Cannot read while a writer is pending");
            return null;
        }
        this.i0++;
        return new n78(this);
    }

    public final r78 f() {
        if (this.k0) {
            pf1.a("Cannot start a writer when another writer is pending");
        }
        if (this.i0 > 0) {
            pf1.a("Cannot start a writer when a reader is pending");
        }
        this.k0 = true;
        this.l0++;
        return new r78(this);
    }

    public final boolean g(w23 w23Var) {
        int iC;
        return w23Var.a() && (iC = q78.c(this.m0, w23Var.a, this.Y)) >= 0 && tt3.o0(this.m0.get(iC), w23Var);
    }

    public final d33 h(int i) {
        int i2;
        ArrayList arrayList;
        int iC;
        HashMap map = this.n0;
        if (map != null) {
            if (this.k0) {
                pf1.a("use active SlotWriter to crate an anchor for location instead");
            }
            w23 w23Var = (i < 0 || i >= (i2 = this.Y) || (iC = q78.c((arrayList = this.m0), i, i2)) < 0) ? null : (w23) arrayList.get(iC);
            if (w23Var != null) {
                return (d33) map.get(w23Var);
            }
        }
        return null;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new n73(this, 0, this.Y);
    }
}
