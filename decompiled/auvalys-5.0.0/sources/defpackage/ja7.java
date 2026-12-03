package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ja7 implements PointerInputEventHandler {
    public final /* synthetic */ r02 a;
    public final /* synthetic */ im1 b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ zq5 e;
    public final /* synthetic */ um f;
    public final /* synthetic */ zq5 g;
    public final /* synthetic */ um h;
    public final /* synthetic */ f13 i;
    public final /* synthetic */ b86 j;
    public final /* synthetic */ a86 k;
    public final /* synthetic */ List l;
    public final /* synthetic */ zq5 m;

    public ja7(r02 r02Var, im1 im1Var, float f, float f2, zq5 zq5Var, um umVar, zq5 zq5Var2, um umVar2, f13 f13Var, b86 b86Var, a86 a86Var, List list, zq5 zq5Var3) {
        this.a = r02Var;
        this.b = im1Var;
        this.c = f;
        this.d = f2;
        this.e = zq5Var;
        this.f = umVar;
        this.g = zq5Var2;
        this.h = umVar2;
        this.i = f13Var;
        this.j = b86Var;
        this.k = a86Var;
        this.l = list;
        this.m = zq5Var3;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(vn6 vn6Var, ek1 ek1Var) {
        Object objK = n72.k(vn6Var, new ia7(this.b, this.a.a() * 24.0f, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, null), ek1Var);
        return objK == jm1.X ? objK : dj9.a;
    }
}
