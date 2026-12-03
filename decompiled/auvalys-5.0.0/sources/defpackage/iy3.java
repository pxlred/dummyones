package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class iy3 implements PointerInputEventHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ iy3(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.g = obj6;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(vn6 vn6Var, ek1 ek1Var) {
        Object objE;
        byte b = this.a;
        jm1 jm1Var = jm1.X;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.d;
        Object obj4 = this.b;
        Object obj5 = this.c;
        Object obj6 = this.e;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                Object objE2 = ly8.e(vn6Var, null, null, null, new mv3(vn6Var, (zw3) obj4, (ji8) obj5, (zq5) obj3, (zq5) obj6, (zq5) obj2, (c86) obj, (byte) 1), ek1Var, 7);
                return objE2 == jm1Var ? objE2 : dj9Var;
            default:
                m05 m05Var = (m05) obj6;
                v05 v05Var = (v05) obj5;
                wk7 wk7Var = (wk7) obj4;
                return (wk7Var.b || wk7Var.h || (objE = ly8.e(vn6Var, null, new kb((Object) v05Var, (Object) obj3, (Object) wk7Var, (Object) m05Var, (byte) 18), new m41((im1) obj2, (um) obj, null, (byte) 1), new ox3(wk7Var, v05Var, m05Var, (byte) 9), ek1Var, 1)) != jm1Var) ? dj9Var : objE;
        }
    }
}
