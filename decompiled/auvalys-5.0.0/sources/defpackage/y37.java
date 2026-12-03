package defpackage;

import android.content.Context;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y37 implements PointerInputEventHandler {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public y37(im1 im1Var, um umVar, z83 z83Var, zq5 zq5Var, th6 th6Var, Context context, um umVar2) {
        this.h = im1Var;
        this.c = umVar;
        this.f = z83Var;
        this.d = zq5Var;
        this.g = th6Var;
        this.b = context;
        this.e = umVar2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(vn6 vn6Var, ek1 ek1Var) {
        byte b = this.a;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.g;
        Object obj4 = this.d;
        Object obj5 = this.f;
        Object obj6 = this.c;
        Object obj7 = this.h;
        switch (b) {
            case 0:
                wb4 wb4Var = (wb4) obj6;
                q27 q27Var = (q27) obj4;
                r98 r98Var = (r98) obj2;
                String str = (String) obj;
                z83 z83Var = (z83) obj5;
                th6 th6Var = (th6) obj3;
                Object objS = kz7.S(vn6Var, new ar4(wb4Var, q27Var, r98Var, str, z83Var, (byte) 1), new x37(q27Var, th6Var, (byte) 0), new x37(q27Var, th6Var, (byte) 1), new dr4(q27Var, wb4Var, r98Var, z83Var, vn6Var, (im1) obj7, str, (byte) 1), ek1Var);
                return objS == jm1Var ? objS : dj9Var;
            case 1:
                r98 r98Var2 = (r98) obj2;
                zq5 zq5Var = (zq5) obj;
                zq5 zq5Var2 = (zq5) obj5;
                a86 a86Var = (a86) obj3;
                Object objS2 = kz7.S(vn6Var, new ar4((rk4) obj4, r98Var2, zq5Var, zq5Var2, a86Var), new hi2(r98Var2, (v13) obj7, zq5Var, zq5Var2, a86Var, (byte) 2), new w8(zq5Var, a86Var, false, (byte) 17), new jc8((wb4) obj6, r98Var2, a86Var, zq5Var), ek1Var);
                return objS2 == jm1Var ? objS2 : dj9Var;
            default:
                Object objK = n72.k(vn6Var, new fw9((im1) obj7, (um) obj6, (z83) obj5, (zq5) obj4, (th6) obj3, (Context) obj2, (um) obj, null), ek1Var);
                return objK == jm1Var ? objK : dj9Var;
        }
    }

    public y37(v13 v13Var, wb4 wb4Var, rk4 rk4Var, zq5 zq5Var, zq5 zq5Var2, a86 a86Var, r98 r98Var) {
        this.d = rk4Var;
        this.b = r98Var;
        this.e = zq5Var;
        this.f = zq5Var2;
        this.g = a86Var;
        this.h = v13Var;
        this.c = wb4Var;
    }

    public y37(wb4 wb4Var, q27 q27Var, r98 r98Var, String str, z83 z83Var, th6 th6Var, im1 im1Var) {
        this.c = wb4Var;
        this.d = q27Var;
        this.b = r98Var;
        this.e = str;
        this.f = z83Var;
        this.g = th6Var;
        this.h = im1Var;
    }
}
