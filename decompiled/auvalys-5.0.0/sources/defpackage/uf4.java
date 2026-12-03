package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uf4 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ int i0;
    public final /* synthetic */ String j0;
    public final /* synthetic */ List k0;

    public uf4(mu7 mu7Var, int i, oc9 oc9Var, String str, b66 b66Var, List list) {
        this.X = (byte) 2;
        this.Y = mu7Var;
        this.i0 = i;
        this.Z = oc9Var;
        this.j0 = str;
        this.h0 = b66Var;
        this.k0 = list;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        List list = this.k0;
        dj9 dj9Var = dj9.a;
        Object obj = this.h0;
        Object obj2 = this.Y;
        Object obj3 = this.Z;
        switch (b) {
            case 0:
                a52.U((Context) obj2, (im1) obj3, ((wp7) obj).b, (ArrayList) list, this.i0, this.j0);
                break;
            case 1:
                a52.U((Context) obj2, (im1) obj3, ((wp7) obj).b, this.k0, this.i0, this.j0);
                break;
            default:
                oc9 oc9Var = (oc9) obj3;
                mu7 mu7Var = (mu7) obj2;
                if (!mu7Var.a()) {
                    b66 b66Var = (b66) obj;
                    if (!tt3.o0(oc9Var.a, this.j0)) {
                        Iterator it = list.iterator();
                        int i = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i = -1;
                            } else if (((oc9) it.next()) != oc9Var) {
                                i++;
                            }
                        }
                        b66.b(b66Var, list, i >= 0 ? i : 0, 4);
                        break;
                    } else {
                        b66Var.c();
                        break;
                    }
                } else {
                    mu7Var.e(this.i0);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ uf4(Context context, im1 im1Var, wp7 wp7Var, List list, int i, String str, byte b) {
        this.X = b;
        this.Y = context;
        this.Z = im1Var;
        this.h0 = wp7Var;
        this.k0 = list;
        this.i0 = i;
        this.j0 = str;
    }
}
