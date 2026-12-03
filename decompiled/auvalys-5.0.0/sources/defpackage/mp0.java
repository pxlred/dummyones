package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mp0 extends ha0 {
    public final ut1 w0;
    public final i86 x0;
    public zk2 y0;
    public long z0;

    public mp0() {
        super(6);
        this.w0 = new ut1(1);
        this.x0 = new i86();
    }

    @Override // defpackage.ha0, defpackage.mi6
    public final void a(int i, Object obj) {
        if (i == 8) {
            this.y0 = (zk2) obj;
        }
    }

    @Override // defpackage.ha0
    public final void n() {
        zk2 zk2Var = this.y0;
        if (zk2Var != null) {
            zk2Var.d();
        }
    }

    @Override // defpackage.ha0
    public final void q(long j, boolean z, boolean z2) {
        this.z0 = Long.MIN_VALUE;
        zk2 zk2Var = this.y0;
        if (zk2Var != null) {
            zk2Var.d();
        }
    }

    @Override // defpackage.ha0
    public final void z(long j, long j2) {
        float[] fArr;
        while (!j() && this.z0 < 100000 + j) {
            ut1 ut1Var = this.w0;
            ut1Var.d();
            yq3 yq3Var = this.Z;
            yq3Var.O();
            if (y(yq3Var, ut1Var, 0) != -4 || ut1Var.c(4)) {
                return;
            }
            long j3 = ut1Var.k0;
            this.z0 = j3;
            boolean z = j3 < this.p0;
            if (this.y0 != null && !z) {
                ut1Var.h();
                ByteBuffer byteBuffer = ut1Var.i0;
                String str = ao9.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] bArrArray = byteBuffer.array();
                    int iLimit = byteBuffer.limit();
                    i86 i86Var = this.x0;
                    i86Var.L(iLimit, bArrArray);
                    i86Var.N(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(i86Var.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.y0.c();
                }
            }
        }
    }
}
