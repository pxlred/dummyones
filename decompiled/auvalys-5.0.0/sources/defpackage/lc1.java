package defpackage;

import android.content.Context;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lc1 implements PointerInputEventHandler {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ zq5 b;
    public final /* synthetic */ im1 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public lc1(um umVar, ny3 ny3Var, Context context, im1 im1Var, zq5 zq5Var) {
        this.d = umVar;
        this.e = ny3Var;
        this.f = context;
        this.c = im1Var;
        this.b = zq5Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(vn6 vn6Var, ek1 ek1Var) {
        byte b = this.a;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                um umVar = (um) obj3;
                im1 im1Var = this.c;
                Object objU = kz7.U(vn6Var, new o22((byte) 14), new qh((Object) umVar, obj2, obj, (Object) im1Var, (Object) this.b, (byte) 3), new kc1(im1Var, umVar, (byte) 0), new i(im1Var, umVar, (byte) 19), ek1Var);
                return objU == jm1Var ? objU : dj9Var;
            default:
                zq5 zq5Var = this.b;
                Object objW = kz7.W(vn6Var, new q8(zq5Var, (byte) 26), new ay3(zq5Var, (byte) 9), new ay3(zq5Var, (byte) 10), new gh4(this.c, (zq5) obj3, (a86) obj2, (v13) obj, (byte) 18), ek1Var);
                return objW == jm1Var ? objW : dj9Var;
        }
    }

    public lc1(zq5 zq5Var, im1 im1Var, zq5 zq5Var2, a86 a86Var, v13 v13Var) {
        this.b = zq5Var;
        this.c = im1Var;
        this.d = zq5Var2;
        this.e = a86Var;
        this.f = v13Var;
    }
}
