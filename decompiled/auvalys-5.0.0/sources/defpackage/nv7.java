package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class nv7 implements a23 {
    public final /* synthetic */ pv7 X;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.a23
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        x64 x64Var = (x64) obj2;
        long j = ((dy5) obj3).a;
        pv7 pv7Var = this.X;
        long jA = pv7Var.a(x64Var, j);
        long jA2 = pv7Var.a(x64Var, ((dy5) obj4).a);
        pv7Var.n(zBooleanValue);
        return Boolean.valueOf(pv7Var.s(jA, jA2, ((Boolean) obj5).booleanValue(), (ou7) serializable));
    }
}
