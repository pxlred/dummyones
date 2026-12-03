package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dm2 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ wp7 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dm2(wp7 wp7Var, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = wp7Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        wp7 wp7Var = this.k0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new dm2(wp7Var, ek1Var, (byte) 0).q(dj9Var);
            default:
                return new dm2(wp7Var, ek1Var, (byte) 1).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        wp7 wp7Var = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    aj0 aj0Var = wp7Var.a.f;
                    this.j0 = true;
                    Object objC0 = aj0Var.c0(this);
                    if (objC0 == jm1Var) {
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
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    aj0 aj0Var2 = wp7Var.a.f;
                    this.j0 = true;
                    Serializable serializableR0 = aj0Var2.R0(this);
                    if (serializableR0 == jm1Var) {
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
