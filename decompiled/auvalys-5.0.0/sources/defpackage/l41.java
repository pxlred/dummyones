package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l41 extends vt8 implements a23 {
    public /* synthetic */ String i0;
    public /* synthetic */ String j0;
    public /* synthetic */ String k0;
    public /* synthetic */ String l0;
    public /* synthetic */ long m0;

    public l41(ek1 ek1Var) {
        super(6, ek1Var);
    }

    @Override // defpackage.a23
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable) {
        long jLongValue = ((Number) obj5).longValue();
        l41 l41Var = new l41((ek1) serializable);
        l41Var.i0 = (String) obj;
        l41Var.j0 = (String) obj2;
        l41Var.k0 = (String) obj3;
        l41Var.l0 = (String) obj4;
        l41Var.m0 = jLongValue;
        return l41Var.q(dj9.a);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        String str = this.i0;
        String str2 = this.j0;
        String str3 = this.k0;
        String str4 = this.l0;
        long j = this.m0;
        x32.R(obj);
        return new m51(str, str2, str3, str4, j);
    }
}
