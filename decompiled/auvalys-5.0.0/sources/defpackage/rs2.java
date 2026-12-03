package defpackage;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class rs2 extends fk1 {
    public /* synthetic */ Object h0;
    public int i0;
    public final /* synthetic */ ss2 j0;
    public ks2 k0;
    public Serializable l0;
    public int m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs2(ss2 ss2Var, ek1 ek1Var) {
        super(ek1Var);
        this.j0 = ss2Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        this.h0 = obj;
        this.i0 |= Integer.MIN_VALUE;
        return this.j0.a(null, this);
    }
}
