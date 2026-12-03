package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class of3 implements zd8 {
    public final wx2 X;
    public boolean Y;
    public final /* synthetic */ tf3 Z;

    public of3(tf3 tf3Var) {
        this.Z = tf3Var;
        this.X = new wx2(tf3Var.c.f());
    }

    @Override // defpackage.zd8
    public long M(tf0 tf0Var, long j) throws IOException {
        tf3 tf3Var = this.Z;
        tf0Var.getClass();
        try {
            return tf3Var.c.M(tf0Var, j);
        } catch (IOException e) {
            tf3Var.b.k();
            this.d();
            throw e;
        }
    }

    public final void d() {
        tf3 tf3Var = this.Z;
        byte b = tf3Var.e;
        if (b == 6) {
            return;
        }
        if (b != 5) {
            w65.g(tf3Var.e, "state: ");
            return;
        }
        wx2 wx2Var = this.X;
        oa9 oa9Var = wx2Var.e;
        wx2Var.e = oa9.d;
        oa9Var.a();
        oa9Var.b();
        tf3Var.e = (byte) 6;
    }

    @Override // defpackage.zd8
    public final oa9 f() {
        return this.X;
    }
}
