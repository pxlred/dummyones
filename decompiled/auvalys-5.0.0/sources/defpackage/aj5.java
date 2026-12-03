package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class aj5 {
    public final short[] a = new short[529200];
    public final sj8 b = k75.k(0);
    public final sj8 c = k75.k(Boolean.FALSE);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, fk1 fk1Var) {
        yi5 yi5Var;
        int i2;
        if (fk1Var instanceof yi5) {
            yi5Var = (yi5) fk1Var;
            int i3 = yi5Var.k0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                yi5Var.k0 = i3 - Integer.MIN_VALUE;
            } else {
                yi5Var = new yi5(this, fk1Var);
            }
        }
        Object obj = yi5Var.i0;
        int i4 = yi5Var.k0;
        Object[] objArr = 0;
        ek1 ek1Var = null;
        sj8 sj8Var = this.b;
        if (i4 == 0) {
            x32.R(obj);
            int iMin = Math.min(i, this.a.length);
            lt2 lt2Var = new lt2(sj8Var, this.c, new zi5(iMin, null), objArr == true ? 1 : 0);
            b7 b7Var = new b7(2, ek1Var, (byte) 22);
            yi5Var.h0 = iMin;
            yi5Var.k0 = 1;
            Object objV = y12.V(lt2Var, b7Var, yi5Var);
            jm1 jm1Var = jm1.X;
            if (objV == jm1Var) {
                return jm1Var;
            }
            i2 = iMin;
        } else {
            if (i4 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = yi5Var.h0;
            x32.R(obj);
        }
        return Boolean.valueOf(((Number) sj8Var.getValue()).intValue() >= i2);
    }
}
