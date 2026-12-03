package defpackage;

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qv4 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ th6 Z;
    public final /* synthetic */ Context h0;
    public final /* synthetic */ im1 i0;
    public final /* synthetic */ List j0;
    public final /* synthetic */ String k0;

    public /* synthetic */ qv4(boolean z, th6 th6Var, Context context, im1 im1Var, List list, String str, byte b) {
        this.X = b;
        this.Y = z;
        this.Z = th6Var;
        this.h0 = context;
        this.i0 = im1Var;
        this.j0 = list;
        this.k0 = str;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        im1 im1Var = this.i0;
        boolean z = this.Y;
        switch (b) {
            case 0:
                th6 th6Var = this.Z;
                if (!z) {
                    Context context = this.h0;
                    context.getClass();
                    im1Var.getClass();
                    th6Var.getClass();
                    List list = this.j0;
                    list.getClass();
                    if (!list.isEmpty()) {
                        rr5.Y(im1Var, null, null, new pi6(th6Var, context, false, list, 0, this.k0, null), 3);
                        break;
                    }
                } else {
                    th6Var.u();
                    break;
                }
                break;
            case 1:
                th6 th6Var2 = this.Z;
                if (!z) {
                    Context context2 = this.h0;
                    context2.getClass();
                    im1Var.getClass();
                    th6Var2.getClass();
                    List list2 = this.j0;
                    list2.getClass();
                    if (!list2.isEmpty()) {
                        rr5.Y(im1Var, null, null, new pi6(th6Var2, context2, false, list2, 0, this.k0, null), 3);
                        break;
                    }
                } else {
                    th6Var2.u();
                    break;
                }
                break;
            default:
                th6 th6Var3 = this.Z;
                if (!z) {
                    Context context3 = this.h0;
                    context3.getClass();
                    im1Var.getClass();
                    th6Var3.getClass();
                    List list3 = this.j0;
                    list3.getClass();
                    if (!list3.isEmpty()) {
                        rr5.Y(im1Var, null, null, new pi6(th6Var3, context3, false, list3, 0, this.k0, null), 3);
                        break;
                    }
                } else {
                    th6Var3.u();
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
