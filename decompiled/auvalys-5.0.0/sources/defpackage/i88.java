package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i88 {
    public final or5 a = new or5();
    public final e86 b = n62.N(null);

    public static Object b(i88 i88Var, String str, vt8 vt8Var) {
        i88Var.getClass();
        return i88Var.a(new g88(str, d88.X), vt8Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006f, code lost:
    
        if (r9 == r6) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v0, types: [i88] */
    /* JADX WARN: Type inference failed for: r7v1, types: [mr5] */
    /* JADX WARN: Type inference failed for: r7v4, types: [mr5] */
    /* JADX WARN: Type inference failed for: r7v5, types: [mr5] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(g88 g88Var, fk1 fk1Var) {
        h88 h88Var;
        or5 or5Var;
        if (fk1Var instanceof h88) {
            h88Var = (h88) fk1Var;
            int i = h88Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                h88Var.l0 = i - Integer.MIN_VALUE;
            } else {
                h88Var = new h88(this, fk1Var);
            }
        }
        Object objO = h88Var.j0;
        int i2 = h88Var.l0;
        e86 e86Var = this.b;
        jm1 jm1Var = jm1.X;
        try {
            try {
                if (i2 == 0) {
                    x32.R(objO);
                    h88Var.h0 = g88Var;
                    or5 or5Var2 = this.a;
                    h88Var.i0 = or5Var2;
                    h88Var.l0 = 1;
                    Object objD = or5Var2.d(h88Var);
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
                    mr5 mr5Var = h88Var.i0;
                    x32.R(objO);
                    this = mr5Var;
                    return objO;
                }
                ?? r7 = h88Var.i0;
                g88Var = h88Var.h0;
                x32.R(objO);
                or5Var = r7;
                h88Var.h0 = g88Var;
                h88Var.i0 = or5Var;
                h88Var.l0 = 2;
                dt0 dt0Var = new dt0(1, a52.N(h88Var));
                dt0Var.q();
                e86Var.setValue(new f88(g88Var, dt0Var));
                objO = dt0Var.o();
                this = or5Var;
            } finally {
                e86Var.setValue(null);
            }
        } finally {
            this.j(null);
        }
    }
}
