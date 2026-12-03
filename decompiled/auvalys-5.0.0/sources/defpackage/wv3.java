package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wv3 implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f13 b;

    public /* synthetic */ wv3(f13 f13Var, byte b) {
        this.a = b;
        this.b = f13Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(vn6 vn6Var, ek1 ek1Var) {
        byte b = this.a;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        f13 f13Var = this.b;
        switch (b) {
            case 0:
                Object objE = ly8.e(vn6Var, null, null, null, new m60(f13Var, (byte) 7), ek1Var, 7);
                return objE == jm1Var ? objE : dj9Var;
            case 1:
                Object objE2 = ly8.e(vn6Var, null, null, null, new m60(f13Var, (byte) 11), ek1Var, 7);
                return objE2 == jm1Var ? objE2 : dj9Var;
            case 2:
                Object objR1 = ((cu8) vn6Var).r1(new w15(f13Var, null, (byte) 0), ek1Var);
                return objR1 == jm1Var ? objR1 : dj9Var;
            case 3:
                Object objE3 = ly8.e(vn6Var, null, null, null, new m60(f13Var, (byte) 21), ek1Var, 7);
                return objE3 == jm1Var ? objE3 : dj9Var;
            default:
                Object objE4 = ly8.e(vn6Var, null, null, null, new m60(f13Var, (byte) 22), ek1Var, 7);
                return objE4 == jm1Var ? objE4 : dj9Var;
        }
    }
}
