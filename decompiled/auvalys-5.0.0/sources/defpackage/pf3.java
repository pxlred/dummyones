package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pf3 implements c68 {
    public final wx2 X;
    public boolean Y;
    public final /* synthetic */ tf3 Z;

    public pf3(tf3 tf3Var) {
        this.Z = tf3Var;
        this.X = new wx2(tf3Var.d.f());
    }

    @Override // defpackage.c68, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.Y) {
            return;
        }
        this.Y = true;
        this.Z.d.Q("0\r\n\r\n");
        wx2 wx2Var = this.X;
        oa9 oa9Var = wx2Var.e;
        wx2Var.e = oa9.d;
        oa9Var.a();
        oa9Var.b();
        this.Z.e = (byte) 3;
    }

    @Override // defpackage.c68
    public final oa9 f() {
        return this.X;
    }

    @Override // defpackage.c68, java.io.Flushable
    public final synchronized void flush() {
        if (this.Y) {
            return;
        }
        this.Z.d.flush();
    }

    @Override // defpackage.c68
    public final void m0(tf0 tf0Var, long j) {
        kg0 kg0Var = this.Z.d;
        tf0Var.getClass();
        if (this.Y) {
            qi0.p("closed");
        } else {
            if (j == 0) {
                return;
            }
            kg0Var.W(j);
            kg0Var.Q("\r\n");
            kg0Var.m0(tf0Var, j);
            kg0Var.Q("\r\n");
        }
    }
}
