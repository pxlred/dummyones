package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xv7 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ wp7 Z;
    public final /* synthetic */ ArrayList h0;
    public final /* synthetic */ f13 i0;
    public final /* synthetic */ f13 j0;

    public /* synthetic */ xv7(Context context, wp7 wp7Var, ArrayList arrayList, f13 f13Var, f13 f13Var2, byte b) {
        this.X = b;
        this.Y = context;
        this.Z = wp7Var;
        this.h0 = arrayList;
        this.i0 = f13Var;
        this.j0 = f13Var2;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        f13 f13Var = this.j0;
        f13 f13Var2 = this.i0;
        ArrayList arrayList = this.h0;
        switch (b) {
            case 0:
                j56 j56Var = new j56(arrayList, null, (byte) 2);
                Context context = this.Y;
                context.getClass();
                wp7 wp7Var = this.Z;
                wp7Var.getClass();
                rr5.Y(qh5.a, null, null, new h04(context, wp7Var, false, null, j56Var, null), 3);
                s57.l(f13Var2, f13Var);
                break;
            case 1:
                j56 j56Var2 = new j56(arrayList, null, (byte) 3);
                Context context2 = this.Y;
                context2.getClass();
                wp7 wp7Var2 = this.Z;
                wp7Var2.getClass();
                rr5.Y(qh5.a, null, null, new h04(context2, wp7Var2, true, null, j56Var2, null), 3);
                s57.l(f13Var2, f13Var);
                break;
            case 2:
                j56 j56Var3 = new j56(arrayList, null, (byte) 4);
                Context context3 = this.Y;
                context3.getClass();
                wp7 wp7Var3 = this.Z;
                wp7Var3.getClass();
                rr5.Y(qh5.a, null, null, new rg5(context3, wp7Var3, j56Var3, null, (byte) 0), 3);
                s57.l(f13Var2, f13Var);
                break;
            case 3:
                j56 j56Var4 = new j56(arrayList, null, (byte) 5);
                Context context4 = this.Y;
                context4.getClass();
                rr5.Y(qh5.a, null, null, new h04(context4, this.Z, false, null, j56Var4, null), 3);
                s57.n(f13Var2, f13Var);
                break;
            case 4:
                j56 j56Var5 = new j56(arrayList, null, (byte) 6);
                Context context5 = this.Y;
                context5.getClass();
                rr5.Y(qh5.a, null, null, new h04(context5, this.Z, true, null, j56Var5, null), 3);
                s57.n(f13Var2, f13Var);
                break;
            case 5:
                j56 j56Var6 = new j56(arrayList, null, (byte) 8);
                Context context6 = this.Y;
                context6.getClass();
                rr5.Y(qh5.a, null, null, new rg5(context6, this.Z, j56Var6, null, (byte) 1), 3);
                s57.n(f13Var2, f13Var);
                break;
            default:
                j56 j56Var7 = new j56(arrayList, null, (byte) 9);
                Context context7 = this.Y;
                context7.getClass();
                rr5.Y(qh5.a, null, null, new rg5(context7, this.Z, j56Var7, null, (byte) 0), 3);
                s57.n(f13Var2, f13Var);
                break;
        }
        return dj9Var;
    }
}
