package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m2a extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ v2a k0;
    public final /* synthetic */ String l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m2a(v2a v2aVar, String str, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = v2aVar;
        this.l0 = str;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        String str = this.l0;
        v2a v2aVar = this.k0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new m2a(v2aVar, str, ek1Var, (byte) 0).q(dj9Var);
            case 1:
                return new m2a(v2aVar, str, ek1Var, (byte) 1).q(dj9Var);
            default:
                return new m2a(v2aVar, str, ek1Var, (byte) 2).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        String str = this.l0;
        v2a v2aVar = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (z) {
                    if (z) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Map map = v2a.c;
                aj0 aj0Var = v2aVar.a.f;
                this.j0 = true;
                return aj0Var.g0(str, this) == jm1Var ? jm1Var : dj9Var;
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    bq bqVar = v2aVar.a;
                    this.j0 = true;
                    obj = uv8.a(bqVar, str, 100, this);
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                List<oc9> list = ((qk6) obj).b;
                ArrayList arrayList = new ArrayList();
                for (oc9 oc9Var : list) {
                    String str2 = oc9Var.i;
                    g76 g76Var = str2 != null ? new g76(oc9Var.a, str2) : null;
                    if (g76Var != null) {
                        arrayList.add(g76Var);
                    }
                }
                return arrayList;
            default:
                boolean z3 = this.j0;
                if (z3) {
                    if (z3) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Map map2 = v2a.c;
                aj0 aj0Var2 = v2aVar.a.f;
                List listY = r55.Y(str);
                this.j0 = true;
                return aj0Var2.m0(listY, this) == jm1Var ? jm1Var : dj9Var;
        }
    }
}
