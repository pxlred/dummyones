package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r2a extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ v2a k0;
    public final /* synthetic */ String l0;
    public final /* synthetic */ boolean m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r2a(byte b, ek1 ek1Var, v2a v2aVar, String str, boolean z) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = v2aVar;
        this.l0 = str;
        this.m0 = z;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new r2a((byte) 0, ek1Var, this.k0, this.l0, this.m0).q(dj9Var);
            case 1:
                return new r2a((byte) 1, ek1Var, this.k0, this.l0, this.m0).q(dj9Var);
            case 2:
                return new r2a((byte) 2, ek1Var, this.k0, this.l0, this.m0).q(dj9Var);
            case 3:
                return new r2a((byte) 3, ek1Var, this.k0, this.l0, this.m0).q(dj9Var);
            default:
                return new r2a((byte) 4, ek1Var, this.k0, this.l0, this.m0).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws v4a {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        boolean z = this.m0;
        String str = this.l0;
        v2a v2aVar = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    Map map = v2a.c;
                    aj0 aj0Var = v2aVar.a.f;
                    Boolean boolValueOf = Boolean.valueOf(z);
                    this.j0 = true;
                    Object objG1 = aj0Var.g1(str, boolValueOf, this);
                    if (objG1 == jm1Var) {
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
            case 1:
                boolean z3 = this.j0;
                boolean z4 = this.m0;
                String str2 = this.l0;
                v2a v2aVar2 = this.k0;
                if (!z3) {
                    x32.R(obj);
                    r2a r2aVar = new r2a((byte) 0, null, v2aVar2, str2, z4);
                    this.j0 = true;
                    if (uv8.b(r2aVar, this) == jm1Var) {
                        break;
                    }
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                v2aVar2.b.put(str2, Boolean.valueOf(z4));
                break;
            case 2:
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    Map map2 = v2a.c;
                    aj0 aj0Var2 = v2aVar.a.f;
                    this.j0 = true;
                    Object objH1 = aj0Var2.h1(str, z, this);
                    if (objH1 == jm1Var) {
                        break;
                    }
                } else if (!z5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 3:
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    Map map3 = v2a.c;
                    aj0 aj0Var3 = v2aVar.a.f;
                    this.j0 = true;
                    if (aj0Var3.h1(str, z, this) == jm1Var) {
                        break;
                    }
                } else if (!z6) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            default:
                boolean z7 = this.j0;
                if (!z7) {
                    x32.R(obj);
                    Map map4 = v2a.c;
                    aj0 aj0Var4 = v2aVar.a.f;
                    List listY = r55.Y(str);
                    this.j0 = true;
                    Object objY1 = aj0Var4.y1(listY, z, this);
                    if (objY1 == jm1Var) {
                        break;
                    }
                } else if (!z7) {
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
