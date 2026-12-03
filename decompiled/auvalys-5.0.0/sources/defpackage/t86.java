package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t86 implements hh1 {
    public final qm7 X;
    public final String Y;
    public final v13 Z;
    public final sw8 h0 = new sw8(new vy5(this, 5));

    public t86(qm7 qm7Var, String str, v13 v13Var) {
        this.X = qm7Var;
        this.Y = str;
        this.Z = v13Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        sw8 sw8Var = this.h0;
        if (sw8Var.a()) {
            ((pm7) sw8Var.getValue()).close();
        }
    }

    @Override // defpackage.hh1
    public final Object t(boolean z, v13 v13Var, fk1 fk1Var) {
        s86 s86Var = (s86) fk1Var.z().k0(s86.Y);
        ek1 ek1Var = null;
        r86 r86Var = s86Var != null ? s86Var.X : null;
        if (r86Var != null) {
            return v13Var.l(r86Var, fk1Var);
        }
        r86 r86Var2 = new r86(this.Z, (pm7) this.h0.getValue());
        return rr5.x0(new s86(r86Var2), new vs4(v13Var, r86Var2, ek1Var, (byte) 12), fk1Var);
    }
}
