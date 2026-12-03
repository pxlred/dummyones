package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n58 {
    public final or5 a = new or5();
    public final n85 b = new n85((byte) 10);
    public final m6 c = new m6(new vl(2, null, 11), 8);

    public n58(String str) {
    }

    public final Integer a() {
        return new Integer(((AtomicInteger) this.b.Y).get());
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        if (r8 == r5) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v0, types: [n58] */
    /* JADX WARN: Type inference failed for: r6v1, types: [mr5] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v4, types: [mr5] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(h13 h13Var, fk1 fk1Var) {
        l58 l58Var;
        or5 or5Var;
        if (fk1Var instanceof l58) {
            l58Var = (l58) fk1Var;
            int i = l58Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                l58Var.l0 = i - Integer.MIN_VALUE;
            } else {
                l58Var = new l58(this, fk1Var);
            }
        }
        Object objB = l58Var.j0;
        int i2 = l58Var.l0;
        jm1 jm1Var = jm1.X;
        try {
            if (i2 == 0) {
                x32.R(objB);
                l58Var.h0 = h13Var;
                or5 or5Var2 = this.a;
                l58Var.i0 = or5Var2;
                l58Var.l0 = 1;
                Object objD = or5Var2.d(l58Var);
                or5Var = or5Var2;
                if (objD != jm1Var) {
                }
                return jm1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mr5 mr5Var = (mr5) l58Var.h0;
                x32.R(objB);
                this = mr5Var;
                return objB;
            }
            or5 or5Var3 = l58Var.i0;
            h13Var = (h13) l58Var.h0;
            x32.R(objB);
            or5Var = or5Var3;
            l58Var.h0 = or5Var;
            l58Var.i0 = null;
            l58Var.l0 = 2;
            objB = h13Var.b(l58Var);
            this = or5Var;
        } finally {
            this.j(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(v13 v13Var, fk1 fk1Var) throws Throwable {
        m58 m58Var;
        or5 or5Var;
        boolean z;
        Throwable th;
        if (fk1Var instanceof m58) {
            m58Var = (m58) fk1Var;
            int i = m58Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                m58Var.l0 = i - Integer.MIN_VALUE;
            } else {
                m58Var = new m58(this, fk1Var);
            }
        }
        Object obj = m58Var.j0;
        int i2 = m58Var.l0;
        if (i2 != 0) {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = m58Var.i0;
            or5Var = m58Var.h0;
            try {
                x32.R(obj);
                if (z) {
                    or5Var.j(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z) {
                }
                throw th;
            }
        }
        x32.R(obj);
        or5 or5Var2 = this.a;
        boolean zF = or5Var2.f();
        try {
            Object objValueOf = Boolean.valueOf(zF);
            m58Var.h0 = or5Var2;
            m58Var.i0 = zF;
            m58Var.l0 = 1;
            Object objL = v13Var.l(objValueOf, m58Var);
            Object obj2 = jm1.X;
            if (objL == obj2) {
                return obj2;
            }
            or5Var = or5Var2;
            z = zF;
            obj = objL;
            if (z) {
            }
            return obj;
        } catch (Throwable th3) {
            or5Var = or5Var2;
            z = zF;
            th = th3;
            if (z) {
                or5Var.j(null);
            }
            throw th;
        }
    }
}
