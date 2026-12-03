package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c98 extends sg7 implements v13 {
    public long[] Z;
    public int h0;
    public int i0;
    public byte j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ d98 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c98(d98 d98Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = d98Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((c98) o((ek1) obj2, (kx7) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        c98 c98Var = new c98(this.l0, ek1Var);
        c98Var.k0 = obj;
        return c98Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x007e -> B:26:0x0093). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00bc -> B:37:0x00be). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        kx7 kx7Var;
        long[] jArr;
        int length;
        int i;
        kx7 kx7Var2;
        int i2;
        kx7 kx7Var3;
        int i3;
        d98 d98Var = this.l0;
        long j = d98Var.X;
        long j2 = d98Var.Z;
        long j3 = d98Var.Y;
        byte b = this.j0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            kx7Var = (kx7) this.k0;
            jArr = d98Var.h0;
            if (jArr != null) {
                length = jArr.length;
                i = 0;
            }
            if (j3 != 0) {
                kx7Var2 = kx7Var;
                i2 = 0;
                if (i2 >= 64) {
                }
            }
            if (j != 0) {
            }
            return dj9.a;
        }
        if (b == 1) {
            length = this.i0;
            int i4 = this.h0;
            jArr = this.Z;
            kx7Var = (kx7) this.k0;
            x32.R(obj);
            i = i4 + 1;
        } else {
            if (b != 2) {
                if (b != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i5 = this.h0;
                kx7Var3 = (kx7) this.k0;
                x32.R(obj);
                i3 = i5 + 1;
                if (i3 < 64) {
                    if (((1 << i3) & j) != 0) {
                        Long l = new Long(j2 + i3 + 64);
                        this.k0 = kx7Var3;
                        this.Z = null;
                        this.h0 = i3;
                        this.j0 = (byte) 3;
                        kx7Var3.b(this, l);
                        return jm1Var;
                    }
                    i5 = i3;
                    i3 = i5 + 1;
                    if (i3 < 64) {
                    }
                }
                return dj9.a;
            }
            i2 = this.h0;
            kx7Var2 = (kx7) this.k0;
            x32.R(obj);
            i2++;
            if (i2 >= 64) {
                kx7Var = kx7Var2;
                if (j != 0) {
                    kx7Var3 = kx7Var;
                    i3 = 0;
                    if (i3 < 64) {
                    }
                }
                return dj9.a;
            }
            if ((j3 & (1 << i2)) != 0) {
                Long l2 = new Long(j2 + i2);
                this.k0 = kx7Var2;
                this.Z = null;
                this.h0 = i2;
                this.j0 = (byte) 2;
                kx7Var2.b(this, l2);
                return jm1Var;
            }
            i2++;
            if (i2 >= 64) {
            }
        }
        if (i < length) {
            Long l3 = new Long(jArr[i]);
            this.k0 = kx7Var;
            this.Z = jArr;
            this.h0 = i;
            this.i0 = length;
            this.j0 = (byte) 1;
            kx7Var.b(this, l3);
            return jm1Var;
        }
        if (j3 != 0) {
        }
        if (j != 0) {
        }
        return dj9.a;
    }
}
