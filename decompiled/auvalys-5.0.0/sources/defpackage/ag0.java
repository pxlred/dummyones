package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ag0 extends h23 implements x13 {
    public final /* synthetic */ byte l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ag0(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.l0 = b;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    @Override // defpackage.x13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Object obj, Object obj2, Object obj3) {
        Object objF;
        byte b = this.l0;
        dj9 dj9Var = dj9.a;
        Object obj4 = this.Y;
        switch (b) {
            case 0:
                h13 h13Var = ((hg0) obj4).Y;
                h13Var.getClass();
                s22.n(h13Var, obj2, (zl1) obj3);
                return dj9Var;
            case 1:
                Object obj5 = ((iw0) obj2).a;
                h13 h13Var2 = ((hg0) obj4).Y;
                h13Var2.getClass();
                Object objA = iw0.a(obj5);
                objA.getClass();
                s22.n(h13Var2, objA, (zl1) obj3);
                return dj9Var;
            default:
                nq0 nq0Var = (nq0) obj;
                pz1 pz1Var = (pz1) obj2;
                ek1 ek1Var = (ek1) obj3;
                dm0 dm0Var = (dm0) obj4;
                boolean z = nq0Var instanceof sf7;
                jm1 jm1Var = jm1.X;
                if (z) {
                    objF = dm0Var.h((sf7) nq0Var, pz1Var, ek1Var);
                    if (objF != jm1Var) {
                        objF = dj9Var;
                    }
                } else if (nq0Var instanceof if7) {
                    objF = dm0Var.e((if7) nq0Var, ek1Var);
                    if (objF != jm1Var) {
                    }
                } else if (nq0Var instanceof kf7) {
                    objF = dm0Var.g((kf7) nq0Var, ek1Var);
                    if (objF != jm1Var) {
                    }
                } else {
                    if (!(nq0Var instanceof jf7)) {
                        dm0Var.getClass();
                        k91.d();
                        return null;
                    }
                    objF = dm0Var.f((jf7) nq0Var, ek1Var);
                    if (objF != jm1Var) {
                    }
                }
                return objF == jm1Var ? objF : dj9Var;
        }
    }
}
