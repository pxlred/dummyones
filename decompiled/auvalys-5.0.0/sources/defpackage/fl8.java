package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fl8 implements y13 {
    public final /* synthetic */ List X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ String h0;
    public final /* synthetic */ wp7 i0;

    public fl8(List list, Context context, float f, String str, wp7 wp7Var) {
        this.X = list;
        this.Y = context;
        this.Z = f;
        this.h0 = str;
        this.i0 = wp7Var;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        o94 o94Var = (o94) obj;
        int iIntValue = ((Number) obj2).intValue();
        lf1 lf1Var = (lf1) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (((b33) lf1Var).g(o94Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= ((b33) lf1Var).e(iIntValue) ? 32 : 16;
        }
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(i & 1, (i & 147) != 146)) {
            f67 f67Var = (f67) this.X.get(iIntValue);
            b33Var.b0(-497862144);
            String str = (iIntValue + 1) + ". " + f67Var.a.b;
            int i2 = f67Var.b;
            String strN = u06.n(yr8.g(R.plurals.you_times, i2, new Object[]{Integer.valueOf(i2)}, b33Var), " • ", st3.x(this.Y, f67Var.c));
            xb8 xb8Var = f67Var.a;
            String str2 = xb8Var.h;
            String str3 = xb8Var.a;
            String str4 = this.h0;
            boolean zO0 = tt3.o0(str3, str4);
            wp7 wp7Var = this.i0;
            boolean zE = wp7Var.b.e();
            boolean zG = b33Var.g(f67Var) | b33Var.g(str4) | b33Var.i(wp7Var);
            Object objP = b33Var.P();
            Object obj5 = kf1.a;
            if (zG || objP == obj5) {
                objP = new em2(f67Var, str4, wp7Var);
                b33Var.k0(objP);
            }
            f13 f13Var = (f13) objP;
            boolean zG2 = b33Var.g(f67Var);
            Object objP2 = b33Var.P();
            if (zG2 || objP2 == obj5) {
                objP2 = new lr(f67Var, (byte) 8);
                b33Var.k0(objP2);
            }
            hl8.c(str, strN, str2, this.Z, zO0, zE, f13Var, (f13) objP2, b33Var, 0, 0);
            b33Var.q(false);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }
}
