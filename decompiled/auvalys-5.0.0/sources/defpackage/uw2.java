package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class uw2 {
    public static final float[] a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
    public static volatile me8 b = new me8();
    public static final Object[] c;

    static {
        Object[] objArr = new Object[0];
        c = objArr;
        synchronized (objArr) {
            b.b(115, new vw2(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            b.b(130, new vw2(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            b.b(150, new vw2(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            b.b(180, new vw2(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            b.b(200, new vw2(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((b.X[0] / 100.0f) - 0.01f > 1.03f) {
            return;
        }
        iq3.b("You should only apply non-linear scaling to font scales > 1");
    }

    public static tw2 a(float f) {
        float f2;
        tw2 vw2Var;
        float[] fArr = a;
        if (f < 1.03f) {
            return null;
        }
        me8 me8Var = b;
        int i = (int) (f * 100.0f);
        me8Var.getClass();
        tw2 tw2Var = (tw2) st3.n(me8Var, i);
        if (tw2Var != null) {
            return tw2Var;
        }
        me8 me8Var2 = b;
        int iX = l80.x(me8Var2.Z, i, me8Var2.X);
        if (iX >= 0) {
            return (tw2) b.c(iX);
        }
        int i2 = -(iX + 1);
        int i3 = i2 - 1;
        if (i2 >= b.Z) {
            vw2 vw2Var2 = new vw2(new float[]{1.0f}, new float[]{f});
            b(f, vw2Var2);
            return vw2Var2;
        }
        if (i3 < 0) {
            vw2Var = new vw2(fArr, fArr);
            f2 = 1.0f;
        } else {
            f2 = b.X[i3] / 100.0f;
            vw2Var = (tw2) b.c(i3);
        }
        float f3 = b.X[i2] / 100.0f;
        float fMax = (Math.max(0.0f, Math.min(1.0f, f2 == f3 ? 0.0f : (f - f2) / (f3 - f2))) * 1.0f) + 0.0f;
        tw2 tw2Var2 = (tw2) b.c(i2);
        float[] fArr2 = new float[9];
        for (int i4 = 0; i4 < 9; i4++) {
            float f4 = fArr[i4];
            float fB = vw2Var.b(f4);
            fArr2[i4] = ((tw2Var2.b(f4) - fB) * fMax) + fB;
        }
        vw2 vw2Var3 = new vw2(fArr, fArr2);
        b(f, vw2Var3);
        return vw2Var3;
    }

    public static void b(float f, vw2 vw2Var) {
        synchronized (c) {
            me8 me8VarA = b.clone();
            me8VarA.b((int) (f * 100.0f), vw2Var);
            b = me8VarA;
        }
    }
}
