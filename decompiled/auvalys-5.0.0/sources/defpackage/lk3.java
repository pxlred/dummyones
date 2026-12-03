package defpackage;

import android.util.Size;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lk3 extends qx2 {
    public final /* synthetic */ byte h0 = 1;
    public final int i0;
    public final int j0;
    public final Object k0;
    public final Object l0;

    public lk3(nk3 nk3Var, Size size, ak3 ak3Var) {
        super(nk3Var);
        this.k0 = new Object();
        if (size == null) {
            this.i0 = this.Y.b();
            this.j0 = this.Y.a();
        } else {
            this.i0 = size.getWidth();
            this.j0 = size.getHeight();
        }
        this.l0 = ak3Var;
    }

    @Override // defpackage.qx2, defpackage.nk3
    public ak3 Y() {
        switch (this.h0) {
            case 1:
                return (ak3) this.l0;
            default:
                return super.Y();
        }
    }

    @Override // defpackage.qx2, defpackage.nk3
    public final int a() {
        switch (this.h0) {
        }
        return this.j0;
    }

    @Override // defpackage.qx2, defpackage.nk3
    public final int b() {
        switch (this.h0) {
        }
        return this.i0;
    }

    @Override // defpackage.qx2, defpackage.nk3, defpackage.tj9
    public Object e(Class cls) {
        switch (this.h0) {
            case 0:
                return null;
            default:
                return super.e(cls);
        }
    }

    @Override // defpackage.qx2, defpackage.nk3
    public mk3[] k() {
        switch (this.h0) {
            case 0:
                return (mk3[]) this.k0;
            default:
                return super.k();
        }
    }

    @Override // defpackage.qx2, defpackage.nk3
    public List w0() {
        switch (this.h0) {
            case 0:
                return (List) this.l0;
            default:
                return super.w0();
        }
    }

    public lk3(nk3 nk3Var, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i, int i2) {
        super(nk3Var);
        mk3[] mk3VarArr = {new kk3(i, byteBuffer), new kk3(byteBuffer2, i), new kk3(byteBuffer3, i)};
        this.k0 = mk3VarArr;
        this.l0 = Arrays.asList(mk3VarArr);
        this.i0 = i;
        this.j0 = i2;
    }
}
