package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pl1 implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pl1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(vn6 vn6Var, ek1 ek1Var) {
        byte b = this.a;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Object objG = r55.G(new h71(vn6Var, (o49) obj2, (b69) obj, null, (byte) 2), ek1Var);
                return objG == jm1Var ? objG : dj9Var;
            case 1:
                a86 a86Var = (a86) obj2;
                Object objW = kz7.W(vn6Var, new o22((byte) 16), new wz3(a86Var, vn6Var, (zq5) obj, (byte) 13), new bq4(a86Var, (byte) 0), new w0(a86Var, (byte) 25), ek1Var);
                return objW == jm1Var ? objW : dj9Var;
            default:
                Object objK = n72.k(vn6Var, new fx2((pv7) obj2, (ru7) obj, null, (byte) 2), ek1Var);
                return objK == jm1Var ? objK : dj9Var;
        }
    }
}
