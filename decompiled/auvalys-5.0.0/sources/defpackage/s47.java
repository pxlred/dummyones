package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s47 {
    public final um a = rr5.a(0.0f);
    public float b = 1.0f;
    public float c = 1500.0f;
    public float d = 60.0f;
    public final e86 e;
    public final e86 f;

    public s47() {
        Boolean bool = Boolean.FALSE;
        this.e = n62.N(bool);
        this.f = n62.N(bool);
    }

    public final Object a(float f, vt8 vt8Var) {
        um umVar = this.a;
        Object objG = umVar.g(vt8Var, new Float(x32.n(((Number) umVar.e()).floatValue(), f, this.b, this.d)));
        return objG == jm1.X ? objG : dj9.a;
    }

    public final boolean b() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(float f, fk1 fk1Var) {
        q47 q47Var;
        if (fk1Var instanceof q47) {
            q47Var = (q47) fk1Var;
            int i = q47Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                q47Var.j0 = i - Integer.MIN_VALUE;
            } else {
                q47Var = new q47(this, fk1Var);
            }
        }
        Object obj = q47Var.h0;
        int i2 = q47Var.j0;
        if (i2 == 0) {
            x32.R(obj);
            float f2 = this.b;
            float f3 = 1.0f;
            if (f2 < 1.0f) {
                f2 = 1.0f;
            }
            float fA = v62.A(f / f2, -12.0f, 12.0f);
            float fFloatValue = ((Number) this.a.e()).floatValue();
            float f4 = this.c;
            if (f < f4 && (f <= (-f4) || fFloatValue < 0.6f)) {
                f3 = 0.0f;
            }
            r47 r47Var = new r47(f3, this, fA, null);
            q47Var.j0 = 1;
            Object objU = k02.u(q47Var, r47Var);
            jm1 jm1Var = jm1.X;
            if (objU == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }

    public final void d(boolean z) {
        this.e.setValue(Boolean.valueOf(z));
    }
}
