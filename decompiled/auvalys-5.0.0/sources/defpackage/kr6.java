package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kr6 implements PointerInputEventHandler {
    public final /* synthetic */ it6 a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;

    public kr6(it6 it6Var, float f, float f2, float f3, float f4) {
        this.a = it6Var;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(vn6 vn6Var, ek1 ek1Var) {
        Object objK = n72.k(vn6Var, new jr6(this.a, this.b, this.c, this.d, this.e, null), ek1Var);
        return objK == jm1.X ? objK : dj9.a;
    }
}
