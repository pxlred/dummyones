package defpackage;

import android.util.Size;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zs8 extends oz1 {
    public final tj0 n;
    public final qj0 o;
    public oz1 p;
    public it8 q;

    public zs8(int i, Size size) {
        super(i, size);
        qj0 qj0Var = new qj0();
        qj0Var.c = new zf7();
        tj0 tj0Var = new tj0(qj0Var);
        qj0Var.b = tj0Var;
        qj0Var.a = wl1.class;
        try {
            this.o = qj0Var;
            qj0Var.a = "SettableFuture hashCode: " + hashCode();
        } catch (Exception e) {
            tj0Var.b(e);
        }
        this.n = tj0Var;
    }

    @Override // defpackage.oz1
    public final void a() {
        super.a();
        kl8.x(new ws8(this, (byte) 2));
    }

    @Override // defpackage.oz1
    public final tk4 f() {
        return this.n;
    }

    public final boolean g(oz1 oz1Var, Runnable runnable) {
        boolean z;
        Size size = this.h;
        kl8.h();
        oz1Var.getClass();
        int i = oz1Var.i;
        Size size2 = oz1Var.h;
        oz1 oz1Var2 = this.p;
        if (oz1Var2 == oz1Var) {
            return false;
        }
        d6.w("A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider", oz1Var2 == null);
        d6.q("The provider's size(" + size + ") must match the parent(" + size2 + ")", size.equals(size2));
        int i2 = this.i;
        d6.q(wl1.l("The provider's format(", i2, ") must match the parent(", i, ")"), i2 == i);
        synchronized (this.a) {
            z = this.c;
        }
        d6.w("The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.", !z);
        this.p = oz1Var;
        r55.e0(true, oz1Var.c(), this.o, a32.a());
        oz1Var.d();
        r55.c0(this.e).a(new xs8(oz1Var, (byte) 1), a32.a());
        r55.c0(oz1Var.g).a(runnable, s55.B());
        return true;
    }
}
