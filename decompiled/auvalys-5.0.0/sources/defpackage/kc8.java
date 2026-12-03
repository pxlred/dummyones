package defpackage;

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kc8 implements f13 {
    public final /* synthetic */ ku7 X;
    public final /* synthetic */ rk4 Y;
    public final /* synthetic */ List Z;
    public final /* synthetic */ Context h0;
    public final /* synthetic */ im1 i0;
    public final /* synthetic */ wp7 j0;
    public final /* synthetic */ List k0;
    public final /* synthetic */ String l0;

    public kc8(ku7 ku7Var, rk4 rk4Var, List list, Context context, im1 im1Var, wp7 wp7Var, List list2, String str) {
        this.X = ku7Var;
        this.Y = rk4Var;
        this.Z = list;
        this.h0 = context;
        this.i0 = im1Var;
        this.j0 = wp7Var;
        this.k0 = list2;
        this.l0 = str;
    }

    @Override // defpackage.f13
    public final Object a() {
        ku7 ku7Var = this.X;
        boolean zB = ku7Var.b();
        rk4 rk4Var = this.Y;
        if (zB) {
            ku7Var.e(rk4Var.a);
        } else {
            int iIndexOf = this.Z.indexOf(rk4Var);
            if (iIndexOf < 0) {
                iIndexOf = 0;
            }
            th6 th6Var = this.j0.b;
            a52.U(this.h0, this.i0, th6Var, this.k0, iIndexOf, this.l0);
        }
        return dj9.a;
    }
}
