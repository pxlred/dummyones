package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class w58 {
    public static final li8 a = rw.f0(0.0f, 0.0f, null, 7);

    public static final vm a(long j, qo qoVar, String str, lf1 lf1Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            qoVar = a;
        }
        qo qoVar2 = qoVar;
        if ((i2 & 4) != 0) {
            str = "ColorAnimation";
        }
        String str2 = str;
        b33 b33Var = (b33) lf1Var;
        boolean zG = b33Var.g(p81.f(j));
        Object objP = b33Var.P();
        if (zG || objP == kf1.a) {
            objP = u06.i(jk.Z, new kk(p81.f(j), (byte) 2), b33Var);
        }
        int i3 = i << 6;
        return wm.c(new p81(j), (bh9) objP, qoVar2, null, str2, b33Var, (i & 14) | ((i << 3) & 896) | (57344 & i3) | (i3 & 458752), 8);
    }
}
