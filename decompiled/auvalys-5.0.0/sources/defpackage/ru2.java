package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ru2 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ aq5 k0;
    public final /* synthetic */ zq5 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ru2(aq5 aq5Var, zq5 zq5Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = aq5Var;
        this.l0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((ru2) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new ru2(this.k0, this.l0, ek1Var, (byte) 0);
            case 1:
                return new ru2(this.k0, this.l0, ek1Var, (byte) 1);
            default:
                return new ru2(this.k0, this.l0, ek1Var, (byte) 2);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws Throwable {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.l0;
        aq5 aq5Var = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    ArrayList arrayList = new ArrayList();
                    f28 f28Var = aq5Var.a;
                    qu2 qu2Var = new qu2(arrayList, zq5Var, (byte) 0);
                    this.j0 = true;
                    f28Var.a(qu2Var, this);
                    break;
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    ArrayList arrayList2 = new ArrayList();
                    f28 f28Var2 = aq5Var.a;
                    qu2 qu2Var2 = new qu2(arrayList2, zq5Var, (byte) 1);
                    this.j0 = true;
                    f28Var2.a(qu2Var2, this);
                    break;
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
            default:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    xp5 xp5Var = aa9.a;
                    hv6 hv6Var = new hv6(new gv6(((dy5) zq5Var.getValue()).a));
                    this.j0 = true;
                    if (aq5Var.a(hv6Var, this) == jm1Var) {
                        break;
                    }
                } else if (!z3) {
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
