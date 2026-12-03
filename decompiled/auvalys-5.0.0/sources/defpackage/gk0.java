package defpackage;

import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gk0 implements AutoCloseable {
    public final ck1 X;
    public final CopyOnWriteArrayList Y;

    public gk0(aj0 aj0Var, String str) {
        ck1 ck1VarH = r55.h(bi1.I(((x89) aj0Var.Y).d, new tr8((t14) aj0Var.Z)));
        this.X = ck1VarH;
        this.Y = new CopyOnWriteArrayList();
        rr5.Y(ck1VarH, null, null, new m0((Object) aj0Var, (Object) str, (Object) this, (ek1) null, (byte) 13), 3);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        r55.B(this.X, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(long j, pz1 pz1Var, fk1 fk1Var) {
        ek0 ek0Var;
        ed1 ed1Var;
        if (fk1Var instanceof ek0) {
            ek0Var = (ek0) fk1Var;
            int i = ek0Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ek0Var.k0 = i - Integer.MIN_VALUE;
            } else {
                ek0Var = new ek0(this, fk1Var);
            }
        }
        Object obj = ek0Var.i0;
        int i2 = ek0Var.k0;
        CopyOnWriteArrayList copyOnWriteArrayList = this.Y;
        byte b = 1;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(obj);
            ed1 ed1Var2 = new ed1();
            copyOnWriteArrayList.add(ed1Var2);
            zl1 zl1Var = ek0Var.Y;
            zl1Var.getClass();
            xt7 xt7Var = new xt7(zl1Var);
            xt7Var.g(ed1Var2.M(), new vl(2, ek1Var, (byte) 3));
            xt7Var.h(((g24) pz1Var).g0(), new fk0(b, ek1Var, (byte) 0));
            y12.o0(xt7Var, s38.c1(j), new fk0(b, ek1Var, b));
            ek0Var.h0 = ed1Var2;
            ek0Var.k0 = 1;
            Object objD = xt7.d(xt7Var, ek0Var);
            jm1 jm1Var = jm1.X;
            if (objD == jm1Var) {
                return jm1Var;
            }
            obj = objD;
            ed1Var = ed1Var2;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ed1Var = ek0Var.h0;
            x32.R(obj);
        }
        Boolean bool = (Boolean) obj;
        bool.getClass();
        copyOnWriteArrayList.remove(ed1Var);
        return bool;
    }
}
