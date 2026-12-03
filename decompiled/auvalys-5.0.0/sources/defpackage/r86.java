package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r86 implements md9, n67 {
    public final v13 a;
    public final pm7 b;
    public final AtomicInteger c;
    public ld9 d;

    public r86(v13 v13Var, pm7 pm7Var) {
        pm7Var.getClass();
        this.a = v13Var;
        this.b = pm7Var;
        this.c = new AtomicInteger(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fo6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, h13 h13Var, fk1 fk1Var) {
        q86 q86Var;
        if (fk1Var instanceof q86) {
            q86Var = (q86) fk1Var;
            int i = q86Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                q86Var.l0 = i - Integer.MIN_VALUE;
            } else {
                q86Var = new q86(this, fk1Var);
            }
        }
        Object objB = q86Var.j0;
        int i2 = q86Var.l0;
        Object obj = jm1.X;
        if (i2 == 0) {
            x32.R(objB);
            q86Var.h0 = str;
            q86Var.i0 = h13Var;
            q86Var.l0 = 1;
            objB = b(q86Var);
            if (objB != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(objB);
                return objB;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        h13Var = q86Var.i0;
        str = q86Var.h0;
        x32.R(objB);
        String str2 = str;
        h13 h13Var2 = h13Var;
        ek1 ek1Var = null;
        if (((Boolean) objB).booleanValue()) {
            yq0 yq0Var = new yq0(this, str2, h13Var2, ek1Var, (byte) 1);
            q86Var.h0 = null;
            q86Var.i0 = null;
            q86Var.l0 = 2;
            Object objL = this.a.l(yq0Var, q86Var);
            return objL == obj ? obj : objL;
        }
        rm7 rm7VarZ0 = this.b.z0(str2);
        try {
            Object objB2 = h13Var2.b(rm7VarZ0);
            r55.D(rm7VarZ0, null);
            return objB2;
        } finally {
        }
    }

    @Override // defpackage.md9
    public final Boolean b(ek1 ek1Var) {
        return Boolean.valueOf(this.d != null || this.b.i0());
    }

    @Override // defpackage.n67
    public final pm7 c() {
        return this.b;
    }

    @Override // defpackage.md9
    public final Object d(ld9 ld9Var, v13 v13Var, vt8 vt8Var) {
        return this.a.l(new cm2(this, ld9Var, v13Var, null, (byte) 2), vt8Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ld9 ld9Var, v13 v13Var, fk1 fk1Var) {
        p86 p86Var;
        if (fk1Var instanceof p86) {
            p86Var = (p86) fk1Var;
            int i = p86Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                p86Var.k0 = i - Integer.MIN_VALUE;
            } else {
                p86Var = new p86(this, fk1Var);
            }
        }
        Object objL = p86Var.i0;
        int i2 = p86Var.k0;
        AtomicInteger atomicInteger = this.c;
        boolean z = true;
        pm7 pm7Var = this.b;
        try {
            if (i2 == 0) {
                x32.R(objL);
                int iOrdinal = ld9Var.ordinal();
                if (iOrdinal == 0) {
                    w02.Q(pm7Var, "BEGIN DEFERRED TRANSACTION");
                } else if (iOrdinal == 1) {
                    w02.Q(pm7Var, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (iOrdinal != 2) {
                        k91.d();
                        return null;
                    }
                    w02.Q(pm7Var, "BEGIN EXCLUSIVE TRANSACTION");
                }
                if (atomicInteger.incrementAndGet() > 0) {
                    this.d = ld9Var;
                }
                Object o86Var = new o86(this, (byte) 0);
                p86Var.h0 = true;
                p86Var.k0 = 1;
                objL = v13Var.l(o86Var, p86Var);
                Object obj = jm1.X;
                if (objL == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = p86Var.h0;
                x32.R(objL);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                this.d = null;
            }
            if (z) {
                w02.Q(pm7Var, "END TRANSACTION");
                return objL;
            }
            w02.Q(pm7Var, "ROLLBACK TRANSACTION");
            return objL;
        } finally {
        }
    }
}
