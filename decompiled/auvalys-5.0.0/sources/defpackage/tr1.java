package defpackage;

import java.io.Serializable;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tr1 extends fk1 {
    public Serializable h0;
    public Iterator i0;
    public /* synthetic */ Object j0;
    public final /* synthetic */ zh0 k0;
    public int l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tr1(zh0 zh0Var, fk1 fk1Var) {
        super(fk1Var);
        this.k0 = zh0Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        this.j0 = obj;
        this.l0 |= Integer.MIN_VALUE;
        return this.k0.v(null, null, this);
    }
}
