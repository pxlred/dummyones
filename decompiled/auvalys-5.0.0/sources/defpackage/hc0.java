package defpackage;

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hc0 extends e58 {
    public final Context n;
    public final int o;

    public hc0(Context context) {
        super(new ut1[1], new gc0[1]);
        this.n = context;
        this.o = -1;
    }

    @Override // defpackage.e58
    public final vt1 h() {
        return new gc0(this);
    }

    @Override // defpackage.e58
    public final st1 j(ut1 ut1Var, vt1 vt1Var, boolean z) throws NumberFormatException {
        gc0 gc0Var = (gc0) vt1Var;
        ByteBuffer byteBuffer = ut1Var.i0;
        byteBuffer.getClass();
        w02.L(byteBuffer.hasArray());
        w02.A(byteBuffer.arrayOffset() == 0);
        try {
            int iMax = this.o;
            if (iMax == -1) {
                Context context = this.n;
                if (context != null) {
                    Point pointS = ao9.s(context);
                    int i = pointS.x;
                    int i2 = pointS.y;
                    jx2 jx2Var = ut1Var.Z;
                    if (jx2Var != null) {
                        int i3 = jx2Var.N;
                        if (i3 != -1) {
                            i *= i3;
                        }
                        int i4 = jx2Var.O;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                    }
                    iMax = (Math.max(i, i2) * 2) - 1;
                } else {
                    iMax = 4096;
                }
            }
            gc0Var.i0 = l6a.t(byteBuffer.array(), byteBuffer.remaining(), null, iMax);
            gc0Var.Z = ut1Var.k0;
            return null;
        } catch (m86 e) {
            return new wj3("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new wj3(e2);
        }
    }
}
