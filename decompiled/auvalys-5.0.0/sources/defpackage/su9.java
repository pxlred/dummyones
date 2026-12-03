package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class su9 implements lf7, qw1 {
    public final p77 X;
    public final yk3 Y;
    public final r33 Z;
    public final ei4 h0;
    public final t14 i0;

    public su9(p77 p77Var, yk3 yk3Var, r33 r33Var, ei4 ei4Var, t14 t14Var) {
        this.X = p77Var;
        this.Y = yk3Var;
        this.Z = r33Var;
        this.h0 = ei4Var;
        this.i0 = t14Var;
    }

    @Override // defpackage.lf7
    public final Object a(o77 o77Var) {
        ei4 ei4Var = this.h0;
        return ei4Var != null ? n72.l(ei4Var, o77Var) : dj9.a;
    }

    @Override // defpackage.lf7
    public final void b() {
        r33 r33Var = this.Z;
        if (r33Var.getView().isAttachedToWindow()) {
            return;
        }
        tu9 tu9VarP = ym8.p(r33Var.getView());
        su9 su9Var = tu9VarP.Z;
        if (su9Var != null) {
            ei4 ei4Var = su9Var.h0;
            su9Var.i0.j(null);
            r33 r33Var2 = su9Var.Z;
            if (r33Var2 != null && ei4Var != null) {
                ei4Var.f(r33Var2);
            }
            if (ei4Var != null) {
                ei4Var.f(su9Var);
            }
        }
        tu9VarP.Z = this;
        throw new CancellationException("'ViewTarget.view' must be attached to a window.");
    }

    @Override // defpackage.qw1
    public final void onDestroy(bi4 bi4Var) {
        tu9 tu9VarP = ym8.p(this.Z.getView());
        synchronized (tu9VarP) {
            try {
                yi8 yi8Var = tu9VarP.Y;
                ek1 ek1Var = null;
                if (yi8Var != null) {
                    yi8Var.j(null);
                }
                f53 f53Var = f53.X;
                px1 px1Var = w32.a;
                tu9VarP.Y = rr5.Y(f53Var, q55.a.j0, null, new hr((Object) tu9VarP, ek1Var, (byte) 21), 2);
                tu9VarP.X = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.lf7
    public final void start() {
        ei4 ei4Var = this.h0;
        if (ei4Var != null) {
            ei4Var.a(this);
        }
        r33 r33Var = this.Z;
        if (r33Var != null && ei4Var != null) {
            ei4Var.f(r33Var);
            ei4Var.a(r33Var);
        }
        tu9 tu9VarP = ym8.p(r33Var.getView());
        su9 su9Var = tu9VarP.Z;
        if (su9Var != null) {
            ei4 ei4Var2 = su9Var.h0;
            su9Var.i0.j(null);
            r33 r33Var2 = su9Var.Z;
            if (r33Var2 != null && ei4Var2 != null) {
                ei4Var2.f(r33Var2);
            }
            if (ei4Var2 != null) {
                ei4Var2.f(su9Var);
            }
        }
        tu9VarP.Z = this;
    }
}
