package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class lh implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ lh(boolean z, v13 v13Var, int i) {
        this.X = (byte) 8;
        this.Y = z;
        this.Z = v13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        byte b2 = 1;
        dj9 dj9Var = dj9.a;
        boolean z = this.Y;
        Object obj3 = this.Z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                sd0.i(o42.t0(1), z ? 1 : 0, (lf1) obj, (ll5) obj3);
                break;
            case 1:
                ((Integer) obj2).getClass();
                eh9.r((Activity) obj3, z, (lf1) obj, o42.t0(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                y06.i((k50) obj3, z, (lf1) obj, o42.t0(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                l80.m((b69) obj3, z, (lf1) obj, o42.t0(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                ((jn1) obj3).a(o42.t0(49), (lf1) obj, z);
                break;
            case 5:
                ((Integer) obj2).getClass();
                ah.a((wp7) obj3, z, (lf1) obj, o42.t0(57));
                break;
            case 6:
                zq5 zq5Var = (zq5) obj3;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    gf8.C(null, rw.Y(-1170455015, new uh2(z, zq5Var, b2), b33Var), b33Var, 48, 1);
                    break;
                }
            case 7:
                aj0 aj0Var = (aj0) obj3;
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    if (z) {
                        b33Var2.b0(-1477887100);
                        du6 du6Var = cz4.d;
                        e86 e86Var = di3.a;
                        am7.m(aj0Var, du6Var, R.string.look_collapse_bar, null, wl1.f(null, "nav_bar"), false, false, null, false, null, b33Var2, 0, 8168);
                    } else {
                        b33Var2.b0(1430229531);
                    }
                    b33Var2.q(false);
                    du6 du6Var2 = cz4.y;
                    e86 e86Var2 = di3.a;
                    am7.m(aj0Var, du6Var2, R.string.look_slim_bar, null, wl1.f(null, "nav_bar"), false, false, null, false, null, b33Var2, 0, 8168);
                    am7.m(aj0Var, cz4.f, R.string.look_streak_home, null, wl1.f(null, "flame"), false, false, null, false, null, b33Var2, 0, 8168);
                    u02.A0.f(aj0Var, b33Var2, 48);
                    break;
                }
            case 8:
                ((Integer) obj2).getClass();
                y12.n(z, (v13) obj3, (lf1) obj, o42.t0(1));
                break;
            default:
                ((Integer) obj2).getClass();
                k07.l((gy6) obj3, z, (lf1) obj, o42.t0(1));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ lh(Object obj, boolean z, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lh(int i, int i2, ll5 ll5Var) {
        this.X = (byte) 0;
        this.Z = ll5Var;
        this.Y = i2;
    }

    public /* synthetic */ lh(boolean z, Object obj, byte b) {
        this.X = b;
        this.Y = z;
        this.Z = obj;
    }
}
