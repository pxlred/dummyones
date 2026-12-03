package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class an8 extends vt8 implements y13 {
    public /* synthetic */ int i0;
    public /* synthetic */ Set j0;

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj3).longValue();
        an8 an8Var = new an8(4, (ek1) obj4);
        an8Var.i0 = iIntValue;
        an8Var.j0 = (Set) obj2;
        return an8Var.q(dj9.a);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        int i = this.i0;
        Set set = this.j0;
        x32.R(obj);
        return new g76(new Integer(i), set);
    }
}
