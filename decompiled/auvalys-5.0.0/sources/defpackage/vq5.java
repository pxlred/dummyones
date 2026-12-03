package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vq5 extends sg7 implements v13 {
    public n33 Z;
    public wq5 h0;
    public long[] i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public long n0;
    public boolean o0;
    public /* synthetic */ Object p0;
    public final /* synthetic */ wq5 q0;
    public final /* synthetic */ n33 r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vq5(wq5 wq5Var, n33 n33Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.q0 = wq5Var;
        this.r0 = n33Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((vq5) o((ek1) obj2, (kx7) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        vq5 vq5Var = new vq5(this.q0, this.r0, ek1Var);
        vq5Var.p0 = obj;
        return vq5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004f -> B:22:0x009f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0051 -> B:14:0x0064). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006d -> B:19:0x0094). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        kx7 kx7Var;
        wq5 wq5Var;
        long[] jArr;
        int length;
        n33 n33Var;
        int i;
        long j;
        boolean z = this.o0;
        if (!z) {
            x32.R(obj);
            kx7Var = (kx7) this.p0;
            wq5Var = this.q0;
            jArr = wq5Var.Y.a;
            length = jArr.length - 2;
            if (length >= 0) {
                n33Var = this.r0;
                i = 0;
                j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                }
                if (i != length) {
                }
            }
            return dj9.a;
        }
        if (!z) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i2 = this.m0;
        int i3 = this.l0;
        long j2 = this.n0;
        int i4 = this.k0;
        int i5 = this.j0;
        long[] jArr2 = this.i0;
        wq5 wq5Var2 = this.h0;
        n33 n33Var2 = this.Z;
        kx7 kx7Var2 = (kx7) this.p0;
        x32.R(obj);
        j2 >>= 8;
        i2++;
        if (i2 < i3) {
            if (i3 == 8) {
                length = i5;
                jArr = jArr2;
                wq5Var = wq5Var2;
                kx7Var = kx7Var2;
                i = i4;
                n33Var = n33Var2;
                if (i != length) {
                    i++;
                    j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        kx7Var2 = kx7Var;
                        i2 = 0;
                        wq5Var2 = wq5Var;
                        jArr2 = jArr;
                        i3 = 8 - ((~(i - length)) >>> 31);
                        n33Var2 = n33Var;
                        i4 = i;
                        i5 = length;
                        j2 = j;
                        if (i2 < i3) {
                            if ((255 & j2) < 128) {
                                int i6 = (i4 << 3) + i2;
                                n33Var2.Y = i6;
                                Object obj2 = wq5Var2.Y.b[i6];
                                this.p0 = kx7Var2;
                                this.Z = n33Var2;
                                this.h0 = wq5Var2;
                                this.i0 = jArr2;
                                this.j0 = i5;
                                this.k0 = i4;
                                this.n0 = j2;
                                this.l0 = i3;
                                this.m0 = i2;
                                this.o0 = true;
                                kx7Var2.b(this, obj2);
                                return jm1.X;
                            }
                            j2 >>= 8;
                            i2++;
                            if (i2 < i3) {
                            }
                        }
                    }
                    if (i != length) {
                    }
                }
            }
            return dj9.a;
        }
    }
}
