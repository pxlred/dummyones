package defpackage;

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class j07 implements f13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ im1 Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ j07(im1 im1Var, int i, bq bqVar, aj0 aj0Var) {
        this.Y = im1Var;
        this.Z = i;
        this.h0 = bqVar;
        this.i0 = aj0Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj = this.i0;
        Object obj2 = this.h0;
        im1 im1Var = this.Y;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                List list = (List) obj;
                th6 th6VarA = yw5.a();
                if (th6VarA != null) {
                    context.getClass();
                    im1Var.getClass();
                    list.getClass();
                    if (!list.isEmpty()) {
                        rr5.Y(im1Var, null, null, new pi6(th6VarA, context, false, list, this.Z, null, null), 3);
                        break;
                    }
                }
                break;
            case 1:
                rr5.Y(im1Var, null, null, new jl0((th6) obj2, (wb4) obj, this.Z, (ek1) null), 3);
                break;
            default:
                rr5.Y(im1Var, null, null, new ub4(this.Z, obj2, obj, (ek1) null, (byte) 4), 3);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ j07(im1 im1Var, th6 th6Var, wb4 wb4Var, int i) {
        this.Y = im1Var;
        this.h0 = th6Var;
        this.i0 = wb4Var;
        this.Z = i;
    }

    public /* synthetic */ j07(Context context, im1 im1Var, List list, int i) {
        this.h0 = context;
        this.Y = im1Var;
        this.i0 = list;
        this.Z = i;
    }
}
