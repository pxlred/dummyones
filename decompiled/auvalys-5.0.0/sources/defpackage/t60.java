package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t60 implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;

    public /* synthetic */ t60(byte b, long j, Object obj) {
        this.a = b;
        this.b = obj;
        this.c = j;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(vn6 vn6Var, ek1 ek1Var) {
        byte b = this.a;
        long j = this.c;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        Object obj = this.b;
        switch (b) {
            case 0:
                Object objE = ly8.e(vn6Var, new s60((byte) 0, j, (sp1) obj), null, null, null, ek1Var, 14);
                return objE == jm1Var ? objE : dj9Var;
            case 1:
                Object objK = n72.k(vn6Var, new u60((sp1) obj, j, null), ek1Var);
                return objK == jm1Var ? objK : dj9Var;
            default:
                Object objE2 = ly8.e(vn6Var, null, null, null, new j60((th6) obj, vn6Var, this.c, (byte) 4), ek1Var, 7);
                return objE2 == jm1Var ? objE2 : dj9Var;
        }
    }
}
