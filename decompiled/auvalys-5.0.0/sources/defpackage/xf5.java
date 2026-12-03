package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xf5 implements ui1 {
    public final /* synthetic */ yy2 X;
    public final /* synthetic */ qu4 Y;
    public final /* synthetic */ uc5 Z;
    public final /* synthetic */ IOException h0;
    public final /* synthetic */ boolean i0;

    public /* synthetic */ xf5(yy2 yy2Var, qu4 qu4Var, uc5 uc5Var, IOException iOException, boolean z) {
        this.X = yy2Var;
        this.Y = qu4Var;
        this.Z = uc5Var;
        this.h0 = iOException;
        this.i0 = z;
    }

    @Override // defpackage.ui1
    public final void accept(Object obj) {
        zf5 zf5Var = (zf5) obj;
        yy2 yy2Var = this.X;
        zf5Var.v(yy2Var.Y, (tf5) yy2Var.Z, this.Y, this.Z, this.h0, this.i0);
    }
}
