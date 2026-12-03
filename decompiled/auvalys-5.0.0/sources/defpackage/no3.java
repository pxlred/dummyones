package defpackage;

import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class no3 implements x98, b93 {
    public static final no3 Z;
    public static final no3 h0;
    public final /* synthetic */ byte X;
    public final boolean Y;

    static {
        byte b = 0;
        Z = new no3(b, true);
        h0 = new no3(b, false);
    }

    public no3(xx5 xx5Var, wx5 wx5Var) throws vx5 {
        this.X = (byte) 2;
        int i = wx5Var.a;
        ByteBuffer byteBuffer = wx5Var.b;
        w02.A(i == 6 || i == 3);
        int iMin = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[iMin];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        bv0 bv0Var = new bv0(iMin, bArr);
        if (xx5Var.a) {
            throw new vx5();
        }
        if (bv0Var.f()) {
            this.Y = false;
            return;
        }
        int iG = bv0Var.g(2);
        boolean zF = bv0Var.f();
        if (xx5Var.b) {
            throw new vx5();
        }
        if (!zF) {
            this.Y = true;
            return;
        }
        boolean zF2 = (iG == 3 || iG == 0) ? true : bv0Var.f();
        bv0Var.n();
        if (!xx5Var.d) {
            throw new vx5();
        }
        if (bv0Var.f()) {
            if (!xx5Var.e) {
                throw new vx5();
            }
            bv0Var.n();
        }
        if (xx5Var.c) {
            throw new vx5();
        }
        if (iG != 3) {
            bv0Var.n();
        }
        bv0Var.o(xx5Var.f);
        if (iG != 2 && iG != 0 && !zF2) {
            bv0Var.o(3);
        }
        this.Y = ((iG == 3 || iG == 0) ? 255 : bv0Var.g(8)) != 0;
    }

    @Override // defpackage.b93
    public boolean a(e68 e68Var) {
        return this.Y;
    }

    @Override // defpackage.b93
    public boolean m() {
        return this.Y;
    }

    public String toString() {
        switch (this.X) {
            case 0:
                return u06.t(new StringBuilder("IncorrectFragmentation{expected="), !this.Y, "}");
            default:
                return super.toString();
        }
    }

    public no3() {
        this.X = (byte) 3;
        this.Y = u12.a.b(SurfaceOrderQuirk.class) != null;
    }

    public /* synthetic */ no3(byte b, boolean z) {
        this.X = b;
        this.Y = z;
    }
}
