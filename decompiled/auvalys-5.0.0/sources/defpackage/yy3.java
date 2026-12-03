package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class yy3 implements f13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ bq h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;

    public /* synthetic */ yy3(im1 im1Var, bq bqVar, um umVar, wp7 wp7Var, oc9 oc9Var, boolean z, Context context) {
        this.i0 = im1Var;
        this.h0 = bqVar;
        this.j0 = umVar;
        this.k0 = wp7Var;
        this.l0 = oc9Var;
        this.Y = z;
        this.Z = context;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj = this.l0;
        Object obj2 = this.k0;
        Object obj3 = this.j0;
        bq bqVar = this.h0;
        Object obj4 = this.i0;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                rr5.Y((im1) obj4, null, null, new ms0((um) obj3, ek1Var, (byte) 2), 3);
                rr5.Y(bqVar.b, null, null, new r04((wp7) obj2, (oc9) obj, this.Y, this.Z, (ek1) null), 3);
                break;
            case 1:
                z83 z83Var = (z83) obj4;
                th6 th6Var = (th6) obj3;
                oh6 oh6Var = (oh6) obj2;
                h13 h13Var = (h13) obj;
                if (!this.Y) {
                    ((de6) z83Var).a(6);
                    oh6Var.d.b(new g9(this.Z, bqVar, th6Var, h13Var));
                    break;
                } else {
                    ((de6) z83Var).a(22);
                    th6Var.getClass();
                    th6.r(th6Var, "auvalys.SLEEP_CANCEL", null, null, 6);
                    break;
                }
            default:
                s09 s09Var = (s09) obj4;
                String str = (String) obj2;
                o29 o29Var = (o29) obj;
                rw.n((zq5) obj3, false);
                if (s09Var != null) {
                    rr5.Y(bqVar.b, null, null, new qv(this.Z, s09Var, str, o29Var, this.Y, (ek1) null), 3);
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ yy3(s09 s09Var, bq bqVar, zq5 zq5Var, Context context, String str, o29 o29Var, boolean z) {
        this.i0 = s09Var;
        this.h0 = bqVar;
        this.j0 = zq5Var;
        this.Z = context;
        this.k0 = str;
        this.l0 = o29Var;
        this.Y = z;
    }

    public /* synthetic */ yy3(boolean z, z83 z83Var, th6 th6Var, oh6 oh6Var, Context context, bq bqVar, h13 h13Var) {
        this.Y = z;
        this.i0 = z83Var;
        this.j0 = th6Var;
        this.k0 = oh6Var;
        this.Z = context;
        this.h0 = bqVar;
        this.l0 = h13Var;
    }
}
