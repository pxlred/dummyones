package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u29 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u29(v13 v13Var, ly2 ly2Var, ArrayList arrayList, kv9 kv9Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = v13Var;
        this.m0 = ly2Var;
        this.n0 = arrayList;
        this.o0 = kv9Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((u29) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            default:
                return ((u29) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.o0;
        Object obj3 = this.n0;
        Object obj4 = this.m0;
        switch (b) {
            case 0:
                u29 u29Var = new u29((nz8) obj4, (p09) obj3, (String) obj2, ek1Var);
                u29Var.k0 = obj;
                return u29Var;
            default:
                u29 u29Var2 = new u29((v13) this.l0, (ly2) obj4, (ArrayList) obj3, (kv9) obj2, ek1Var);
                u29Var2.k0 = obj;
                return u29Var2;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.o0;
        Object obj3 = this.n0;
        Object obj4 = this.m0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                fw6 fw6Var = (fw6) this.k0;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    px1 px1Var = w32.a;
                    h71 h71Var = new h71((nz8) obj4, (p09) obj3, (String) obj2, null, (byte) 16);
                    this.k0 = null;
                    this.l0 = fw6Var;
                    this.j0 = true;
                    obj = rr5.x0(px1Var, h71Var, this);
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fw6Var = (fw6) this.l0;
                    x32.R(obj);
                }
                fw6Var.setValue(obj);
                return dj9Var;
            default:
                im1 im1Var = (im1) this.k0;
                boolean z2 = this.j0;
                if (z2) {
                    if (z2) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                ev9 ev9Var = new ev9(im1Var, (ly2) obj4, (ArrayList) obj3, (kv9) obj2);
                v13 v13Var = (v13) this.l0;
                this.k0 = null;
                this.j0 = true;
                return v13Var.l(ev9Var, this) == jm1Var ? jm1Var : dj9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u29(nz8 nz8Var, p09 p09Var, String str, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = nz8Var;
        this.n0 = p09Var;
        this.o0 = str;
    }
}
