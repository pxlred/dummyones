package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class dw5 {
    public final dr5 a = new dr5(new tv5[16]);
    public final lq5 b = new lq5(10);

    public boolean a(sy4 sy4Var, x64 x64Var, xi xiVar, boolean z) {
        dr5 dr5Var = this.a;
        Object[] objArr = dr5Var.X;
        int i = dr5Var.Z;
        boolean z2 = false;
        for (int i2 = 0; i2 < i; i2++) {
            z2 = ((tv5) objArr[i2]).a(sy4Var, x64Var, xiVar, z) || z2;
        }
        return z2;
    }

    public void b(xi xiVar) {
        dr5 dr5Var = this.a;
        int i = dr5Var.Z;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            }
            if (((tv5) dr5Var.X[i]).d.b == 0) {
                dr5Var.k(i);
            }
        }
    }
}
