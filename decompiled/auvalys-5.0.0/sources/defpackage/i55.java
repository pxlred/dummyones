package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i55 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ gw6 l0;
    public final /* synthetic */ ArrayList m0;
    public final /* synthetic */ ArrayList n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i55(gw6 gw6Var, ArrayList arrayList, ArrayList arrayList2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = gw6Var;
        this.m0 = arrayList;
        this.n0 = arrayList2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        List list = (List) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((i55) o(ek1Var, list)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                i55 i55Var = new i55(this.l0, this.m0, this.n0, ek1Var, (byte) 0);
                i55Var.k0 = obj;
                return i55Var;
            default:
                i55 i55Var2 = new i55(this.l0, this.m0, this.n0, ek1Var, (byte) 1);
                i55Var2.k0 = obj;
                return i55Var2;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        ArrayList arrayList = this.n0;
        ArrayList arrayList2 = this.m0;
        gw6 gw6Var = this.l0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                List list = (List) this.k0;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    ve9 ve9Var = new ve9(o50.I(arrayList2, arrayList, list));
                    this.k0 = null;
                    this.j0 = true;
                    if (gw6Var.i0.a(this, ve9Var) == jm1Var) {
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            default:
                List list2 = (List) this.k0;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    ve9 ve9Var2 = new ve9(o50.I(arrayList2, arrayList, list2));
                    this.k0 = null;
                    this.j0 = true;
                    if (gw6Var.i0.a(this, ve9Var2) == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
        }
        return jm1Var;
    }
}
