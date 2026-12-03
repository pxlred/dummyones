package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bf0 {
    public final dr5 a = new dr5(new cf0[16]);

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0060 -> B:19:0x0063). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(qc7 qc7Var, fk1 fk1Var) {
        af0 af0Var;
        int i;
        qc7 qc7Var2;
        int i2;
        Object[] objArr;
        if (fk1Var instanceof af0) {
            af0Var = (af0) fk1Var;
            int i3 = af0Var.n0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                af0Var.n0 = i3 - Integer.MIN_VALUE;
            } else {
                af0Var = new af0(this, fk1Var);
            }
        }
        Object obj = af0Var.l0;
        int i4 = af0Var.n0;
        if (i4 == 0) {
            x32.R(obj);
            dr5 dr5Var = this.a;
            Object[] objArr2 = dr5Var.X;
            i = dr5Var.Z;
            qc7Var2 = qc7Var;
            i2 = 0;
            objArr = objArr2;
            if (i2 < i) {
            }
        } else {
            if (i4 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = af0Var.k0;
            i2 = af0Var.j0;
            objArr = af0Var.i0;
            qc7 qc7Var3 = af0Var.h0;
            x32.R(obj);
            qc7Var2 = qc7Var3;
            i2++;
            if (i2 < i) {
                cf0 cf0Var = (cf0) objArr[i2];
                x6 x6Var = new x6(qc7Var2, (byte) 15);
                af0Var.h0 = qc7Var2;
                af0Var.i0 = objArr;
                af0Var.j0 = i2;
                af0Var.k0 = i;
                af0Var.n0 = 1;
                Object objS = s55.s(cf0Var, x6Var, af0Var);
                jm1 jm1Var = jm1.X;
                if (objS == jm1Var) {
                    return jm1Var;
                }
                i2++;
                if (i2 < i) {
                    return dj9.a;
                }
            }
        }
    }
}
