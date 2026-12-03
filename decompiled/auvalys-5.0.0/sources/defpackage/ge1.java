package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ge1 implements c23 {
    @Override // defpackage.c23
    public final Object k(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, b33 b33Var, Integer num) {
        int i;
        String str = (String) obj;
        boolean zBooleanValue = bool.booleanValue();
        uj1 uj1Var = (uj1) obj2;
        x13 x13Var = (x13) obj3;
        f13 f13Var = (f13) obj4;
        int iIntValue = num.intValue();
        int i2 = iIntValue & 6;
        il5 il5Var = il5.b;
        if (i2 == 0) {
            i = (b33Var.g(il5Var) ? 4 : 2) | iIntValue;
        } else {
            i = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i |= b33Var.g(str) ? 32 : 16;
        }
        if ((iIntValue & 384) == 0) {
            i |= b33Var.h(zBooleanValue) ? 256 : 128;
        }
        if ((iIntValue & 3072) == 0) {
            i |= b33Var.g(uj1Var) ? 2048 : 1024;
        }
        if ((iIntValue & 24576) == 0) {
            i |= b33Var.i(x13Var) ? 16384 : 8192;
        }
        if ((iIntValue & 196608) == 0) {
            i |= b33Var.i(f13Var) ? 131072 : 65536;
        }
        if (b33Var.S(i & 1, (599187 & i) != 599186)) {
            bk1.c(str, zBooleanValue, uj1Var, il5Var, x13Var, f13Var, b33Var, (i & 458752) | ((i >> 3) & 1022) | ((i << 9) & 7168) | (57344 & i));
        } else {
            b33Var.V();
        }
        return dj9.a;
    }
}
