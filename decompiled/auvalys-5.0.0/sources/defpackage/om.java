package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class om implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    public /* synthetic */ om(oc9 oc9Var, String str, b66 b66Var, bj1 bj1Var, List list, int i) {
        this.X = (byte) 1;
        this.Z = oc9Var;
        this.h0 = str;
        this.i0 = b66Var;
        this.j0 = bj1Var;
        this.k0 = list;
        this.Y = i;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj = this.k0;
        Object obj2 = this.j0;
        Object obj3 = this.i0;
        Object obj4 = this.h0;
        Object obj5 = this.Z;
        switch (b) {
            case 0:
                KeyEvent.Callback callback = (View) obj;
                callback.getClass();
                break;
            case 1:
                b66 b66Var = (b66) obj3;
                bj1 bj1Var = (bj1) obj2;
                List list = (List) obj;
                if (!tt3.o0(((oc9) obj5).a, (String) obj4)) {
                    b66.b(b66Var, bj1Var.a(list), this.Y, 4);
                    break;
                } else {
                    b66Var.c();
                    break;
                }
            default:
                a52.U((Context) obj5, (im1) obj4, ((wp7) obj3).b, (List) obj2, this.Y, (String) obj);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ om(Context context, Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.X = b;
        this.Z = context;
        this.h0 = obj;
        this.i0 = obj2;
        this.j0 = obj3;
        this.Y = i;
        this.k0 = obj4;
    }
}
