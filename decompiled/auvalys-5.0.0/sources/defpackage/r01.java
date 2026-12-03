package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r01 implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ r01(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(vn6 vn6Var, ek1 ek1Var) {
        byte b = this.a;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                Object objE = ly8.e(vn6Var, null, new kb(obj3, (Object) vn6Var, obj2, obj, (byte) 5), null, null, ek1Var, 13);
                return objE == jm1Var ? objE : dj9Var;
            default:
                Object objK = n72.k(vn6Var, new h82((zq5) obj3, (z83) obj2, (zq5) obj, null), ek1Var);
                return objK == jm1Var ? objK : dj9Var;
        }
    }
}
