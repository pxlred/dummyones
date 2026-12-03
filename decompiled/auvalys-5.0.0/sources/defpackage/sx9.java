package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class sx9 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ zq5 Z;
    public final /* synthetic */ f13 h0;
    public final /* synthetic */ im1 i0;
    public final /* synthetic */ zq5 j0;
    public final /* synthetic */ um k0;
    public final /* synthetic */ zq5 l0;

    public /* synthetic */ sx9(List list, zq5 zq5Var, f13 f13Var, im1 im1Var, zq5 zq5Var2, um umVar, zq5 zq5Var3, byte b) {
        this.X = b;
        this.Y = list;
        this.Z = zq5Var;
        this.h0 = f13Var;
        this.i0 = im1Var;
        this.j0 = zq5Var2;
        this.k0 = umVar;
        this.l0 = zq5Var3;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                zq5 zq5Var = this.Z;
                kn7 kn7Var = (kn7) zq5Var.getValue();
                List list = this.Y;
                list.getClass();
                kn7Var.getClass();
                kn7 kn7Var2 = kn7.X;
                if (kn7Var == kn7Var2) {
                    kn7Var2 = null;
                } else {
                    int iIndexOf = list.indexOf(kn7Var);
                    if (iIndexOf > 0) {
                        kn7Var2 = (kn7) list.get(iIndexOf - 1);
                    }
                }
                kn7 kn7Var3 = kn7Var2;
                if (kn7Var3 != null) {
                    oz.R(this.h0, this.i0, this.j0, this.k0, zq5Var, this.l0, kn7Var3);
                    break;
                }
                break;
            case 1:
                oz.S(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0);
                break;
            case 2:
                oz.S(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0);
                break;
            default:
                oz.S(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0);
                break;
        }
        return dj9Var;
    }
}
