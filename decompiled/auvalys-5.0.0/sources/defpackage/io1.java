package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class io1 implements PointerInputEventHandler {
    public static final io1 b = new io1(0);
    public static final io1 c = new io1(1);
    public static final io1 d = new io1(2);
    public static final io1 e = new io1(3);
    public static final io1 f = new io1(4);
    public final /* synthetic */ byte a;

    public /* synthetic */ io1(byte b2) {
        this.a = b2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(vn6 vn6Var, ek1 ek1Var) {
        byte b2 = this.a;
        int i = 2;
        ek1 ek1Var2 = null;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        switch (b2) {
            case 0:
                Object objE = ly8.e(vn6Var, null, null, null, new nj1((byte) 14), ek1Var, 7);
                return objE == jm1Var ? objE : dj9Var;
            case 1:
                Object objR1 = ((cu8) vn6Var).r1(new bw3(i, ek1Var2, (byte) 0), ek1Var);
                return objR1 == jm1Var ? objR1 : dj9Var;
            case 2:
                Object objR12 = ((cu8) vn6Var).r1(new bw3(i, ek1Var2, (byte) 1), ek1Var);
                return objR12 == jm1Var ? objR12 : dj9Var;
            case 3:
                Object objE2 = ly8.e(vn6Var, null, null, null, new n07((byte) 7), ek1Var, 7);
                return objE2 == jm1Var ? objE2 : dj9Var;
            default:
                return dj9Var;
        }
    }
}
