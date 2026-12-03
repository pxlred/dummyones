package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y66 implements tr2 {
    public final t88 a;
    public final v66 b;

    public y66(t88 t88Var, v66 v66Var) {
        this.a = t88Var;
        this.b = v66Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.tr2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ar7 ar7Var, float f, ek1 ek1Var) {
        x66 x66Var;
        if (ek1Var instanceof x66) {
            x66Var = (x66) ek1Var;
            int i = x66Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                x66Var.j0 = i - Integer.MIN_VALUE;
            } else {
                x66Var = new x66(this, (fk1) ek1Var);
            }
        }
        Object objC = x66Var.h0;
        int i2 = x66Var.j0;
        ek1 ek1Var2 = null;
        if (i2 == 0) {
            x32.R(objC);
            g94 g94Var = new g94(this, ar7Var, (byte) 23);
            x66Var.j0 = 1;
            objC = this.a.c(ar7Var, f, g94Var, x66Var);
            jm1 jm1Var = jm1.X;
            if (objC == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objC);
        }
        float fFloatValue = ((Number) objC).floatValue();
        v66 v66Var = this.b;
        if (v66Var.l() != 0.0f && Math.abs(v66Var.l()) < 0.001d) {
            int iK = v66Var.k();
            if (v66Var.k.a()) {
                rr5.Y(((n66) v66Var.m.getValue()).s, null, null, new j66(v66Var, ek1Var2, (byte) 2), 3);
            }
            v66Var.u(0.0f, iK, false);
        } else {
            new Float(v66Var.l());
        }
        return new Float(fFloatValue);
    }
}
