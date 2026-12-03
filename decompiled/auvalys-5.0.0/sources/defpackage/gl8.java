package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gl8 implements y13 {
    public final /* synthetic */ byte X = 2;
    public final /* synthetic */ List Y;
    public final /* synthetic */ wp7 Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ float i0;

    public gl8(ArrayList arrayList, float f, wp7 wp7Var, bq bqVar) {
        this.Y = arrayList;
        this.i0 = f;
        this.Z = wp7Var;
        this.h0 = bqVar;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        byte b;
        String string;
        wc5 wc5Var;
        Bundle bundle;
        int i3;
        byte b2 = this.X;
        dj9 dj9Var = dj9.a;
        Object obj5 = this.h0;
        List list = this.Y;
        Object obj6 = kf1.a;
        wp7 wp7Var = this.Z;
        byte b3 = 1;
        switch (b2) {
            case 0:
                o94 o94Var = (o94) obj;
                int iIntValue = ((Number) obj2).intValue();
                lf1 lf1Var = (lf1) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i = iIntValue2 | (((b33) lf1Var).g(o94Var) ? 4 : 2);
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= ((b33) lf1Var).e(iIntValue) ? 32 : 16;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(i & 1, (i & 147) != 146)) {
                    b33Var.V();
                    break;
                } else {
                    e67 e67Var = (e67) list.get(iIntValue);
                    b33Var.b0(589983493);
                    String str = e67Var.b;
                    if (str == null) {
                        str = e67Var.a;
                    }
                    Object ytVar = new yt(str, e67Var.c, xk1.d(e67Var.d), (String) null, false, 24);
                    String str2 = (iIntValue + 1) + ". " + e67Var.c;
                    int i4 = e67Var.e;
                    String strN = u06.n(yr8.g(R.plurals.you_times, i4, new Object[]{Integer.valueOf(i4)}, b33Var), " • ", st3.x((Context) obj5, e67Var.f));
                    String str3 = e67Var.d;
                    boolean zG = b33Var.g(e67Var) | b33Var.i(wp7Var);
                    Object objP = b33Var.P();
                    if (zG || objP == obj6) {
                        objP = new w8(e67Var, wp7Var, (byte) 20);
                        b33Var.k0(objP);
                    }
                    f13 f13Var = (f13) objP;
                    boolean zI = b33Var.i(ytVar);
                    Object objP2 = b33Var.P();
                    if (zI || objP2 == obj6) {
                        objP2 = new lr(ytVar, (byte) 9);
                        b33Var.k0(objP2);
                    }
                    hl8.c(str2, strN, str3, this.i0, false, false, f13Var, (f13) objP2, b33Var, 0, 48);
                    b33Var.q(false);
                    break;
                }
            case 1:
                o94 o94Var2 = (o94) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                lf1 lf1Var2 = (lf1) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                th6 th6Var = wp7Var.b;
                if ((iIntValue4 & 6) == 0) {
                    i2 = iIntValue4 | (((b33) lf1Var2).g(o94Var2) ? 4 : 2);
                } else {
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= ((b33) lf1Var2).e(iIntValue3) ? 32 : 16;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(i2 & 1, (i2 & 147) != 146)) {
                    b33Var2.V();
                    break;
                } else {
                    d67 d67Var = (d67) list.get(iIntValue3);
                    b33Var2.b0(-1584042857);
                    String str4 = d67Var.a;
                    String str5 = d67Var.b;
                    bc bcVar = new bc(str4, str5, null, null, xk1.d(d67Var.d), null, 236);
                    fc5 fc5VarC = th6Var.c();
                    if (fc5VarC == null || (wc5Var = fc5VarC.d) == null || (bundle = wc5Var.J) == null) {
                        b = 1;
                        string = null;
                    } else {
                        b = 1;
                        string = bundle.getString("album_id");
                    }
                    boolean zO0 = tt3.o0(string, d67Var.a);
                    String str6 = (iIntValue3 + 1) + ". " + str5;
                    int i5 = d67Var.e;
                    String strN2 = u06.n(yr8.g(R.plurals.you_times, i5, new Object[]{Integer.valueOf(i5)}, b33Var2), " • ", st3.x((Context) obj5, d67Var.f));
                    String str7 = d67Var.d;
                    boolean zE = th6Var.e();
                    boolean zI2 = b33Var2.i(wp7Var) | b33Var2.g(d67Var);
                    Object objP3 = b33Var2.P();
                    if (zI2 || objP3 == obj6) {
                        objP3 = new w8(wp7Var, d67Var, (byte) 21);
                        b33Var2.k0(objP3);
                    }
                    f13 f13Var2 = (f13) objP3;
                    boolean zI3 = b33Var2.i(bcVar);
                    Object objP4 = b33Var2.P();
                    if (zI3 || objP4 == obj6) {
                        objP4 = new jw(bcVar, b);
                        b33Var2.k0(objP4);
                    }
                    hl8.c(str6, strN2, str7, this.i0, zO0, zE, f13Var2, (f13) objP4, b33Var2, 0, 0);
                    b33Var2.q(false);
                    break;
                }
            default:
                o94 o94Var3 = (o94) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                lf1 lf1Var3 = (lf1) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                if ((iIntValue6 & 6) == 0) {
                    i3 = iIntValue6 | (((b33) lf1Var3).g(o94Var3) ? 4 : 2);
                } else {
                    i3 = iIntValue6;
                }
                if ((iIntValue6 & 48) == 0) {
                    i3 |= ((b33) lf1Var3).e(iIntValue5) ? 32 : 16;
                }
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(i3 & 1, (i3 & 147) != 146)) {
                    b33Var3.V();
                    break;
                } else {
                    fk6 fk6Var = (fk6) ((ArrayList) list).get(iIntValue5);
                    b33Var3.b0(2146587697);
                    boolean zG2 = b33Var3.g(fk6Var.a);
                    Object objP5 = b33Var3.P();
                    if (zG2 || objP5 == obj6) {
                        objP5 = ((bq) obj5).a().w().c(fk6Var.a);
                        b33Var3.k0(objP5);
                    }
                    zq5 zq5VarM = m52.m((js2) objP5, ge2.X, b33Var3, 48, 6);
                    String str8 = fk6Var.b;
                    d72 d72Var = new d72(this.i0);
                    ce1 ce1VarY = rw.Y(-406173464, new qq4(fk6Var, zq5VarM, b3), b33Var3);
                    boolean zI4 = b33Var3.i(fk6Var) | b33Var3.i(wp7Var);
                    Object objP6 = b33Var3.P();
                    if (zI4 || objP6 == obj6) {
                        objP6 = new w8(fk6Var, wp7Var, (byte) 22);
                        b33Var3.k0(objP6);
                    }
                    gf8.F(str8, null, null, d72Var, 0.0f, 0.0f, null, ce1VarY, null, (f13) objP6, b33Var3, 12582960, 372);
                    b33Var3.q(false);
                    break;
                }
        }
        return dj9Var;
    }

    public gl8(List list, wp7 wp7Var, Context context, float f) {
        this.Y = list;
        this.Z = wp7Var;
        this.h0 = context;
        this.i0 = f;
    }

    public gl8(List list, Context context, float f, wp7 wp7Var) {
        this.Y = list;
        this.h0 = context;
        this.i0 = f;
        this.Z = wp7Var;
    }
}
