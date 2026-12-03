package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class iw5 extends sg7 implements v13 {
    public Object Z;
    public boolean h0;
    public /* synthetic */ Object i0;
    public final /* synthetic */ f13 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iw5(f13 f13Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = f13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((iw5) o((ek1) obj2, (kx7) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        iw5 iw5Var = new iw5(this.j0, ek1Var);
        iw5Var.i0 = obj;
        return iw5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0034 -> B:14:0x0035). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        kx7 kx7Var;
        Object objA;
        boolean z = this.h0;
        if (!z) {
            x32.R(obj);
            kx7Var = (kx7) this.i0;
            objA = this.j0.a();
            if (objA != null) {
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj2 = this.Z;
            kx7Var = (kx7) this.i0;
            x32.R(obj);
            if (obj2 == null) {
                return dj9.a;
            }
            objA = this.j0.a();
            if (objA != null) {
                this.i0 = kx7Var;
                this.Z = objA;
                this.h0 = true;
                kx7Var.b(this, objA);
                return jm1.X;
            }
            obj2 = null;
            if (obj2 == null) {
            }
            objA = this.j0.a();
            if (objA != null) {
            }
        }
    }
}
