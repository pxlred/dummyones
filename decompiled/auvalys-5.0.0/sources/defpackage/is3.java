package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class is3 {
    public static final xp5 a = new xp5(0);

    public static final xp5 a(int... iArr) {
        xp5 xp5Var = new xp5(iArr.length);
        int i = xp5Var.b;
        if (i < 0) {
            ju1.m("");
            return null;
        }
        if (iArr.length == 0) {
            return xp5Var;
        }
        xp5Var.b(iArr.length + i);
        int[] iArr2 = xp5Var.a;
        int i2 = xp5Var.b;
        if (i != i2) {
            rt.x0(iArr.length + i, i, i2, iArr2, iArr2);
        }
        rt.A0(i, 0, 12, iArr, iArr2);
        xp5Var.b += iArr.length;
        return xp5Var;
    }
}
