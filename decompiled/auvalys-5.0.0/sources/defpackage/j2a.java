package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j2a extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ v2a k0;
    public final /* synthetic */ String l0;
    public final /* synthetic */ String m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j2a(v2a v2aVar, String str, String str2, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = v2aVar;
        this.l0 = str;
        this.m0 = str2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new j2a(this.k0, this.l0, this.m0, ek1Var, (byte) 0).q(dj9Var);
            default:
                return new j2a(this.k0, this.l0, this.m0, ek1Var, (byte) 1).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws v4a {
        byte b = this.i0;
        String str = this.m0;
        String str2 = this.l0;
        v2a v2aVar = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (z) {
                    if (z) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Map map = v2a.c;
                aj0 aj0Var = v2aVar.a.f;
                List listY = r55.Y(new zj6(str));
                this.j0 = true;
                Object objL0 = aj0Var.l0(str2, listY, this);
                return objL0 == jm1Var ? jm1Var : objL0;
            default:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    Map map2 = v2a.c;
                    aj0 aj0Var2 = v2aVar.a.f;
                    ArrayList arrayListJ0 = rt.J0(new ek6[]{new dk6(str), null});
                    this.j0 = true;
                    if (aj0Var2.l0(str2, arrayListJ0, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
        }
    }
}
