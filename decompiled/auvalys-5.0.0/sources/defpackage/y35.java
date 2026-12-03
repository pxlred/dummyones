package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y35 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ Object j0;
    public final /* synthetic */ Context k0;
    public final /* synthetic */ List l0;
    public final /* synthetic */ String m0;
    public final /* synthetic */ String n0;
    public final /* synthetic */ y08 o0;
    public final /* synthetic */ dv2 p0;
    public final /* synthetic */ zq5 q0;
    public final /* synthetic */ zq5 r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y35(Context context, List list, String str, String str2, y08 y08Var, dv2 dv2Var, zq5 zq5Var, zq5 zq5Var2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = context;
        this.l0 = list;
        this.m0 = str;
        this.n0 = str2;
        this.o0 = y08Var;
        this.p0 = dv2Var;
        this.q0 = zq5Var;
        this.r0 = zq5Var2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((y35) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                y35 y35Var = new y35(this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, ek1Var, (byte) 0);
                y35Var.j0 = obj;
                return y35Var;
            default:
                y35 y35Var2 = new y35(this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, ek1Var, (byte) 1);
                y35Var2.j0 = obj;
                return y35Var2;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object tg7Var;
        Object tg7Var2;
        byte b = this.i0;
        n18 n18Var = n18.i0;
        n18 n18Var2 = n18.h0;
        zq5 zq5Var = this.r0;
        zq5 zq5Var2 = this.q0;
        Context context = this.k0;
        switch (b) {
            case 0:
                x32.R(obj);
                List list = this.l0;
                String str = this.m0;
                String str2 = this.n0;
                y08 y08Var = this.o0;
                dv2 dv2Var = this.p0;
                try {
                    ii iiVar = new ii(context, (byte) 6);
                    Bitmap bitmap = (Bitmap) zq5Var2.getValue();
                    List list2 = (List) zq5Var.getValue();
                    n18 n18Var3 = y08Var.b;
                    n18Var3.getClass();
                    tg7Var = iiVar.k(list, str, str2, bitmap, list2, y08Var, n18Var3.a((n18Var3 == n18Var2 || n18Var3 == n18Var) ? 720 : 540), dv2Var);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (tg7Var instanceof tg7) {
                    return null;
                }
                return tg7Var;
            default:
                x32.R(obj);
                List list3 = this.l0;
                String str3 = this.m0;
                String str4 = this.n0;
                y08 y08Var2 = this.o0;
                dv2 dv2Var2 = this.p0;
                try {
                    ii iiVar2 = new ii(context, (byte) 6);
                    Bitmap bitmap2 = (Bitmap) zq5Var2.getValue();
                    List list4 = (List) zq5Var.getValue();
                    n18 n18Var4 = y08Var2.b;
                    n18Var4.getClass();
                    tg7Var2 = d6.V(context, iiVar2.k(list3, str3, str4, bitmap2, list4, y08Var2, n18Var4.a((n18Var4 == n18Var2 || n18Var4 == n18Var) ? 2160 : 1620), dv2Var2));
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                if (tg7Var2 instanceof tg7) {
                    return null;
                }
                return tg7Var2;
        }
    }
}
