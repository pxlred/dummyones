package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d27 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ j27 k0;
    public final /* synthetic */ String l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d27(j27 j27Var, String str, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = j27Var;
        this.l0 = str;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        String str = this.l0;
        j27 j27Var = this.k0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new d27(j27Var, str, ek1Var, (byte) 0).q(dj9Var);
            case 1:
                return new d27(j27Var, str, ek1Var, (byte) 1).q(dj9Var);
            case 2:
                return new d27(j27Var, str, ek1Var, (byte) 2).q(dj9Var);
            default:
                return new d27(j27Var, str, ek1Var, (byte) 3).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        String str = this.l0;
        j27 j27Var = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    aj0 aj0Var = j27Var.b.f;
                    this.j0 = true;
                    Serializable serializableY0 = aj0Var.Y0(str, this);
                    if (serializableY0 == jm1Var) {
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
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    aj0 aj0Var2 = j27Var.b.f;
                    this.j0 = true;
                    Object objE1 = aj0.e1(aj0Var2, this.l0, null, null, this, 14);
                    if (objE1 == jm1Var) {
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
            case 2:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    aj0 aj0Var3 = j27Var.b.f;
                    this.j0 = true;
                    aj0Var3.getClass();
                    StringBuilder sb = new StringBuilder("RDAMVM");
                    String str2 = this.l0;
                    sb.append(str2);
                    Object objE12 = aj0.e1(aj0Var3, str2, sb.toString(), null, this, 12);
                    if (objE12 == jm1Var) {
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
            default:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    aj0 aj0Var4 = j27Var.b.f;
                    this.j0 = true;
                    Serializable serializableS1 = aj0Var4.s1(str, null, this);
                    if (serializableS1 == jm1Var) {
                        break;
                    }
                } else if (!z4) {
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
