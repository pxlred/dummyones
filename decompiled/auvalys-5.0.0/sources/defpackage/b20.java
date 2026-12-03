package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class b20 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ bq Z;

    public /* synthetic */ b20(bq bqVar, Context context, byte b) {
        this.X = b;
        this.Z = bqVar;
        this.Y = context;
    }

    @Override // defpackage.f13
    public final Object a() {
        eq eqVar;
        byte b = this.X;
        ek1 ek1Var = null;
        bq bqVar = this.Z;
        Context context = this.Y;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                e86 e86Var = v10.a;
                Context context2 = this.Y;
                context2.getClass();
                bq bqVar2 = this.Z;
                bqVar2.getClass();
                t10 t10VarC = v10.c();
                r10 r10Var = t10VarC instanceof r10 ? (r10) t10VarC : null;
                if (r10Var != null && (eqVar = v10.b) != null && !r10Var.b.isEmpty()) {
                    v10.e(new s10(rj5.X, 0.0f));
                    ck1 ck1Var = bqVar2.b;
                    px1 px1Var = w32.a;
                    v10.c = rr5.Y(ck1Var, mw1.Z, null, new yb(context2, eqVar, bqVar2, r10Var, (ek1) null, (byte) 2), 2);
                    break;
                }
                break;
            case 1:
                e86 e86Var2 = v10.a;
                Context context3 = this.Y;
                context3.getClass();
                bq bqVar3 = this.Z;
                bqVar3.getClass();
                t10 t10VarC2 = v10.c();
                ek1 ek1Var2 = null;
                o10 o10Var = t10VarC2 instanceof o10 ? (o10) t10VarC2 : null;
                if (o10Var != null) {
                    ArrayList arrayList = o10Var.a.m;
                    v10.e(p10.a);
                    if (!arrayList.isEmpty()) {
                        ck1 ck1Var2 = bqVar3.b;
                        px1 px1Var2 = w32.a;
                        rr5.Y(ck1Var2, mw1.Z, null, new m0((Object) bqVar3, (Object) arrayList, (Object) context3, ek1Var2, (byte) 8), 2);
                        break;
                    }
                }
                break;
            case 2:
                ck1 ck1Var3 = bqVar.b;
                px1 px1Var3 = w32.a;
                rr5.Y(ck1Var3, q55.a, null, new b50(bqVar, context, ek1Var, (byte) 0), 2);
                break;
            case 3:
                ck1 ck1Var4 = bqVar.b;
                px1 px1Var4 = w32.a;
                rr5.Y(ck1Var4, q55.a, null, new b50(bqVar, context, ek1Var, (byte) 1), 2);
                break;
            case 4:
                sw4 sw4Var = sw4.a;
                sw4.i(bqVar, context);
                break;
            default:
                sw4 sw4Var2 = sw4.a;
                sw4.i(bqVar, context);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ b20(Context context, bq bqVar, byte b) {
        this.X = b;
        this.Y = context;
        this.Z = bqVar;
    }
}
