package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nr5 implements ct0, jw9 {
    public final dt0 X;
    public final /* synthetic */ or5 Y;

    public nr5(or5 or5Var, dt0 dt0Var) {
        this.Y = or5Var;
        this.X = dt0Var;
    }

    @Override // defpackage.ct0
    public final void C(Object obj, x13 x13Var) throws p32 {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = or5.m0;
        or5 or5Var = this.Y;
        atomicReferenceFieldUpdater.set(or5Var, null);
        g94 g94Var = new g94(or5Var, this, (byte) 20);
        dt0 dt0Var = this.X;
        dt0Var.B((dj9) obj, dt0Var.Z, new yf0((Object) g94Var, (byte) 1));
    }

    @Override // defpackage.ct0
    public final boolean D(Throwable th) {
        return this.X.D(th);
    }

    @Override // defpackage.ct0
    public final void G(Object obj) throws p32 {
        this.X.G(obj);
    }

    @Override // defpackage.jw9
    public final void a(qt7 qt7Var, int i) {
        this.X.a(qt7Var, i);
    }

    @Override // defpackage.ek1
    public final void u(Object obj) {
        this.X.u(obj);
    }

    @Override // defpackage.ct0
    public final ln0 x(Object obj, x13 x13Var) {
        or5 or5Var = this.Y;
        yf0 yf0Var = new yf0(or5Var, this);
        ln0 ln0VarH = this.X.H((dj9) obj, yf0Var);
        if (ln0VarH != null) {
            or5.m0.set(or5Var, null);
        }
        return ln0VarH;
    }

    @Override // defpackage.ek1
    public final zl1 z() {
        return this.X.i0;
    }
}
