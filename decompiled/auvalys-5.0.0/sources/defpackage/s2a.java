package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s2a extends vt8 implements h13 {
    public String i0;
    public byte j0;
    public final /* synthetic */ String k0;
    public final /* synthetic */ v2a l0;
    public final /* synthetic */ boolean m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2a(ek1 ek1Var, v2a v2aVar, String str, boolean z) {
        super(1, ek1Var);
        this.k0 = str;
        this.l0 = v2aVar;
        this.m0 = z;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        return new s2a((ek1) obj, this.l0, this.k0, this.m0).q(dj9.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0069, code lost:
    
        if (r12 == r10) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        String str;
        String str2;
        String str3;
        byte b = this.j0;
        dj9 dj9Var = dj9.a;
        v2a v2aVar = this.l0;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            str = this.k0;
            if (zp8.N(str, "MPREb_", false)) {
                Map map = v2a.c;
                f6 f6VarC = v2aVar.c();
                this.i0 = str;
                this.j0 = (byte) 1;
                obj = sd0.V(this, new w5(str, (byte) 7), f6VarC.a, true, false);
                if (obj != jm1Var) {
                }
                return jm1Var;
            }
            str3 = str;
            if (str3 != null) {
            }
            return dj9Var;
        }
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
            str = ((gc) obj).b;
            str3 = str;
            if (str3 != null) {
                r2a r2aVar = new r2a((byte) 3, ek1Var, v2aVar, str3, this.m0);
                this.i0 = null;
                this.j0 = (byte) 3;
                if (uv8.b(r2aVar, this) == jm1Var) {
                    return jm1Var;
                }
            }
            return dj9Var;
        }
        str = this.i0;
        x32.R(obj);
        dc dcVar = (dc) obj;
        if (dcVar != null && (str2 = dcVar.g) != null) {
            str3 = str2;
            if (str3 != null) {
            }
            return dj9Var;
        }
        Map map2 = v2a.c;
        aj0 aj0Var = v2aVar.a.f;
        this.i0 = null;
        this.j0 = (byte) 2;
        obj = aj0Var.U(str, this);
    }
}
