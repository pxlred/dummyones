package defpackage;

import android.content.Context;
import android.net.Uri;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class y80 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ bq Z;

    public /* synthetic */ y80(bq bqVar, Context context) {
        this.X = (byte) 6;
        this.Z = bqVar;
        this.Y = context;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        wn3 wn3Var = wn3.a;
        un3 un3Var = un3.a;
        ek1 ek1Var = null;
        Context context = this.Y;
        bq bqVar = this.Z;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    e86 e86Var = c90.a;
                    Context context2 = this.Y;
                    context2.getClass();
                    bq bqVar2 = this.Z;
                    bqVar2.getClass();
                    if (c90.a() == b90.X) {
                        c90.b(b90.Y);
                        rr5.Y(bqVar2.b, null, null, new m0((Object) context2, (Object) bqVar2, (Object) uri, (ek1) null, (byte) 11), 3);
                        break;
                    }
                }
                break;
            case 1:
                Uri uri2 = (Uri) obj;
                if (uri2 != null) {
                    v10.d(context, bqVar, uri2);
                    break;
                }
                break;
            case 2:
                Uri uri3 = (Uri) obj;
                if (uri3 != null) {
                    e86 e86Var2 = bo3.a;
                    context.getClass();
                    bqVar.getClass();
                    if (tt3.o0((yn3) bo3.a.getValue(), un3Var)) {
                        bo3.b(wn3Var);
                        bo3.b = rr5.Y(bqVar.b, null, null, new kh1(context, uri3, ek1Var, (byte) 18), 3);
                        break;
                    }
                }
                break;
            case 3:
                Uri uri4 = (Uri) obj;
                if (uri4 != null) {
                    e86 e86Var3 = bo3.a;
                    context.getClass();
                    bqVar.getClass();
                    if (tt3.o0((yn3) bo3.a.getValue(), un3Var)) {
                        bo3.b(wn3Var);
                        bo3.b = rr5.Y(bqVar.b, null, null, new i53(context, uri4, ek1Var, (byte) 6), 3);
                        break;
                    }
                }
                break;
            case 4:
                gq1 gq1Var = (gq1) obj;
                gq1Var.getClass();
                e86 e86Var4 = bo3.a;
                Context context3 = this.Y;
                context3.getClass();
                bqVar.getClass();
                yn3 yn3Var = (yn3) bo3.a.getValue();
                ek1 ek1Var2 = null;
                vn3 vn3Var = yn3Var instanceof vn3 ? (vn3) yn3Var : null;
                if (vn3Var != null) {
                    bo3.b(new tn3(0.0f, ge2.X));
                    bo3.b = rr5.Y(bqVar.b, null, null, new i53((Object) vn3Var, (Object) gq1Var, (Object) context3, ek1Var2, (byte) 5), 3);
                    break;
                }
                break;
            case 5:
                pm6 pm6Var = (pm6) obj;
                pm6Var.getClass();
                e86 e86Var5 = bo3.a;
                Context context4 = this.Y;
                context4.getClass();
                bq bqVar3 = this.Z;
                bqVar3.getClass();
                yn3 yn3Var2 = (yn3) bo3.a.getValue();
                sn3 sn3Var = yn3Var2 instanceof sn3 ? (sn3) yn3Var2 : null;
                if (sn3Var != null) {
                    bo3.b(new xn3("", 0.0f));
                    bo3.b = rr5.Y(bqVar3.b, null, null, new ao3(sn3Var, bqVar3, context4, pm6Var, null), 3);
                    break;
                }
                break;
            default:
                String str = (String) obj;
                str.getClass();
                rr5.Y(bqVar.b, null, null, new h62(bqVar, str, context, (ek1) null), 3);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ y80(Context context, bq bqVar, byte b) {
        this.X = b;
        this.Y = context;
        this.Z = bqVar;
    }
}
