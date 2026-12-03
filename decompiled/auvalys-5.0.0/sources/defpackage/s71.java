package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class s71 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ wp7 Z;
    public final /* synthetic */ Context h0;
    public final /* synthetic */ im1 i0;
    public final /* synthetic */ ArrayList j0;
    public final /* synthetic */ String k0;

    public /* synthetic */ s71(boolean z, wp7 wp7Var, Context context, im1 im1Var, ArrayList arrayList, String str, byte b) {
        this.X = b;
        this.Y = z;
        this.Z = wp7Var;
        this.h0 = context;
        this.i0 = im1Var;
        this.j0 = arrayList;
        this.k0 = str;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        im1 im1Var = this.i0;
        wp7 wp7Var = this.Z;
        boolean z = this.Y;
        switch (b) {
            case 0:
                th6 th6Var = wp7Var.b;
                if (!z) {
                    ArrayList arrayList = this.j0;
                    ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        arrayList2.add(n72.d0((xb8) obj));
                    }
                    Context context = this.h0;
                    context.getClass();
                    im1Var.getClass();
                    th6Var.getClass();
                    if (!arrayList2.isEmpty()) {
                        rr5.Y(im1Var, null, null, new pi6(th6Var, context, false, arrayList2, 0, this.k0, null), 3);
                        break;
                    }
                } else {
                    th6Var.u();
                    break;
                }
                break;
            default:
                th6 th6Var2 = wp7Var.b;
                if (!z) {
                    Context context2 = this.h0;
                    context2.getClass();
                    im1Var.getClass();
                    th6Var2.getClass();
                    ArrayList arrayList3 = this.j0;
                    if (!arrayList3.isEmpty()) {
                        rr5.Y(im1Var, null, null, new pi6(th6Var2, context2, false, arrayList3, 0, this.k0, null), 3);
                        break;
                    }
                } else {
                    th6Var2.u();
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
