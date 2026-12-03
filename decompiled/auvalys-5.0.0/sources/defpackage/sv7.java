package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class sv7 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ r02 Y;
    public final /* synthetic */ zq5 Z;

    public /* synthetic */ sv7(r02 r02Var, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = r02Var;
        this.Z = zq5Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        he6 he6Var = le6.a;
        he6 he6Var2 = je6.a;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Z;
        r02 r02Var = this.Y;
        switch (b) {
            case 0:
                m60 m60Var = new m60((f13) obj, (byte) 27);
                sv7 sv7Var = new sv7(r02Var, zq5Var, (byte) 1);
                if (!n55.a()) {
                    w57.p("Magnifier is only supported on API level 28 and higher.");
                    return null;
                }
                if (Build.VERSION.SDK_INT == 28) {
                    he6Var = he6Var2;
                }
                return n55.b(m60Var, sv7Var, he6Var);
            case 1:
                zq5Var.setValue(new us3((r02Var.M0(h72.a(r12.a)) & 4294967295L) | (r02Var.M0(h72.b(((h72) obj).a)) << 32)));
                return dj9Var;
            case 2:
                m60 m60Var2 = new m60((f13) obj, (byte) 28);
                sv7 sv7Var2 = new sv7(r02Var, zq5Var, (byte) 3);
                if (!n55.a()) {
                    w57.p("Magnifier is only supported on API level 28 and higher.");
                    return null;
                }
                if (Build.VERSION.SDK_INT == 28) {
                    he6Var = he6Var2;
                }
                return n55.b(m60Var2, sv7Var2, he6Var);
            default:
                zq5Var.setValue(new us3((r02Var.M0(h72.a(r12.a)) & 4294967295L) | (r02Var.M0(h72.b(((h72) obj).a)) << 32)));
                return dj9Var;
        }
    }
}
