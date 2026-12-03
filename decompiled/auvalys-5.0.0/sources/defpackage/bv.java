package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bv implements x13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ b66 h0;
    public final /* synthetic */ List i0;
    public final /* synthetic */ String j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    public /* synthetic */ bv(List list, String str, boolean z, uv uvVar, boolean z2, iv ivVar, Context context, b66 b66Var) {
        this.i0 = list;
        this.j0 = str;
        this.Y = z;
        this.k0 = uvVar;
        this.Z = z2;
        this.l0 = ivVar;
        this.m0 = context;
        this.h0 = b66Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        hl3 hl3Var;
        String str;
        hl3 hl3VarA;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj4 = this.m0;
        Object obj5 = this.l0;
        Object obj6 = this.k0;
        switch (b) {
            case 0:
                uv uvVar = (uv) obj6;
                iv ivVar = (iv) obj5;
                Context context = (Context) obj4;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b33Var.V();
                    break;
                } else {
                    boolean z = this.Y;
                    String str2 = this.j0;
                    a66.h(this.i0, str2, 0, rw.Y(1609584341, new uu(z, uvVar, str2, this.Z, ivVar, context, this.h0, (byte) 0), b33Var), b33Var, 3072, 4);
                    break;
                }
            default:
                pk6 pk6Var = (pk6) obj6;
                m06 m06Var = (m06) obj5;
                pj8 pj8Var = (pj8) obj4;
                fl7 fl7Var = (fl7) obj;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                fl7Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((b33) lf1Var2).g(fl7Var) ? 4 : 2;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    b33Var2.V();
                    break;
                } else {
                    boolean z2 = this.Y;
                    boolean z3 = this.Z;
                    String strI = un9.i((z2 && z3) ? R.string.pages_pause : R.string.pages_play, b33Var2);
                    if (z2 && z3) {
                        hl3Var = tq1.h;
                        e86 e86Var = di3.a;
                        str = "pause";
                    } else {
                        hl3Var = tq1.g;
                        e86 e86Var2 = di3.a;
                        str = "play";
                    }
                    hl3 hl3VarF = wl1.f(hl3Var, str);
                    boolean zH = b33Var2.h(z2);
                    b66 b66Var = this.h0;
                    boolean zI = zH | b33Var2.i(b66Var);
                    List list = this.i0;
                    boolean zI2 = zI | b33Var2.i(list);
                    Object objP = b33Var2.P();
                    zh0 zh0Var = kf1.a;
                    if (zI2 || objP == zh0Var) {
                        objP = new rc(z2, b66Var, list, (byte) 1);
                        b33Var2.k0(objP);
                    }
                    a66.i(fl7Var, strI, hl3VarF, false, (f13) objP, b33Var2, iIntValue2 & 14, 4);
                    if (pk6Var.f || this.j0.equals("LM")) {
                        b33Var2.b0(1295379424);
                        b33Var2.q(false);
                    } else {
                        b33Var2.b0(1295115149);
                        if (((fk6) pj8Var.getValue()) != null) {
                            hl3 hl3Var2 = y4a.a;
                            hl3VarA = di3.a("heart_filled", new rx9((byte) 9));
                        } else {
                            hl3 hl3Var3 = y4a.a;
                            hl3VarA = di3.a("heart", new rx9((byte) 10));
                        }
                        String strI2 = un9.i(((fk6) pj8Var.getValue()) != null ? R.string.pages_remove_library : R.string.pages_save_library, b33Var2);
                        boolean zI3 = b33Var2.i(m06Var);
                        Object objP2 = b33Var2.P();
                        if (zI3 || objP2 == zh0Var) {
                            objP2 = new vy5(m06Var, (byte) 2);
                            b33Var2.k0(objP2);
                        }
                        a66.d(hl3VarA, strI2, 0L, (f13) objP2, b33Var2, 0);
                        b33Var2 = b33Var2;
                        b33Var2.q(false);
                    }
                    hl3 hl3VarF2 = wl1.f(tq1.f, "more");
                    String strI3 = un9.i(R.string.pages_more, b33Var2);
                    boolean zI4 = b33Var2.i(pk6Var);
                    Object objP3 = b33Var2.P();
                    if (zI4 || objP3 == zh0Var) {
                        objP3 = new vy5(pk6Var, (byte) 3);
                        b33Var2.k0(objP3);
                    }
                    a66.d(hl3VarF2, strI3, 0L, (f13) objP3, b33Var2, 0);
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ bv(boolean z, boolean z2, b66 b66Var, List list, pk6 pk6Var, String str, m06 m06Var, pj8 pj8Var) {
        this.Y = z;
        this.Z = z2;
        this.h0 = b66Var;
        this.i0 = list;
        this.k0 = pk6Var;
        this.j0 = str;
        this.l0 = m06Var;
        this.m0 = pj8Var;
    }
}
