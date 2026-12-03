package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jj8 extends vt8 implements x13 {
    public byte i0;
    public /* synthetic */ ks2 j0;
    public /* synthetic */ int k0;
    public final /* synthetic */ kj8 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj8(kj8 kj8Var, ek1 ek1Var) {
        super(3, ek1Var);
        this.l0 = kj8Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        jj8 jj8Var = new jj8(this.l0, (ek1) obj3);
        jj8Var.j0 = (ks2) obj;
        jj8Var.k0 = iIntValue;
        return jj8Var.q(dj9.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (r4.h(defpackage.v28.X, r16) == r13) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0088, code lost:
    
        if (r4.h(defpackage.v28.Z, r16) != r13) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007c  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        kj8 kj8Var = this.l0;
        long j = kj8Var.Y;
        ks2 ks2Var = this.j0;
        int i = this.k0;
        byte b = this.i0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            if (i > 0) {
                this.j0 = null;
                this.k0 = i;
                this.i0 = (byte) 1;
            } else {
                long j2 = kj8Var.X;
                this.j0 = ks2Var;
                this.k0 = i;
                this.i0 = (byte) 2;
                if (s38.z0(j2, this) != jm1Var) {
                    if (j <= 0) {
                    }
                }
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b == 2) {
                x32.R(obj);
                if (j <= 0) {
                    this.j0 = ks2Var;
                    this.k0 = i;
                    this.i0 = (byte) 3;
                    if (ks2Var.h(v28.Y, this) != jm1Var) {
                        this.j0 = ks2Var;
                        this.k0 = i;
                        this.i0 = (byte) 4;
                        if (s38.z0(j, this) != jm1Var) {
                        }
                    }
                }
                return jm1Var;
            }
            if (b == 3) {
                x32.R(obj);
                this.j0 = ks2Var;
                this.k0 = i;
                this.i0 = (byte) 4;
                if (s38.z0(j, this) != jm1Var) {
                    this.j0 = null;
                    this.k0 = i;
                    this.i0 = (byte) 5;
                }
                return jm1Var;
            }
            if (b == 4) {
                x32.R(obj);
                this.j0 = null;
                this.k0 = i;
                this.i0 = (byte) 5;
            } else if (b != 5) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }
        x32.R(obj);
        return dj9.a;
    }
}
