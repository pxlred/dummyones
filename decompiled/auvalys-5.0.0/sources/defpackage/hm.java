package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hm extends d71 {
    public final /* synthetic */ byte Z;
    public final /* synthetic */ ViewGroup h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hm(ViewGroup viewGroup, byte b) {
        super(1);
        this.Z = b;
        this.h0 = viewGroup;
    }

    @Override // defpackage.d71
    public final b0a g(b0a b0aVar, List list) {
        byte b = this.Z;
        ViewGroup viewGroup = this.h0;
        switch (b) {
            case 0:
                return ((du9) viewGroup).e(b0aVar);
            default:
                g22 g22Var = (g22) viewGroup;
                if (g22Var.t0) {
                    return b0aVar;
                }
                View childAt = g22Var.getChildAt(0);
                int iMax = Math.max(0, childAt.getLeft());
                int iMax2 = Math.max(0, childAt.getTop());
                int iMax3 = Math.max(0, g22Var.getWidth() - childAt.getRight());
                int iMax4 = Math.max(0, g22Var.getHeight() - childAt.getBottom());
                return (iMax == 0 && iMax2 == 0 && iMax3 == 0 && iMax4 == 0) ? b0aVar : b0aVar.a.r(iMax, iMax2, iMax3, iMax4);
        }
    }

    @Override // defpackage.d71
    public final ka4 h(hz9 hz9Var, ka4 ka4Var) {
        byte b = this.Z;
        byte b2 = 28;
        ViewGroup viewGroup = this.h0;
        switch (b) {
            case 0:
                lq3 lq3Var = (lq3) ((du9) viewGroup).G0.J0.d;
                if (!lq3Var.g1.r0) {
                    return ka4Var;
                }
                long jI = t32.I(lq3Var.m0(0L));
                int i = (int) (jI >> 32);
                if (i < 0) {
                    i = 0;
                }
                int i2 = (int) (jI & 4294967295L);
                if (i2 < 0) {
                    i2 = 0;
                }
                long jD = w02.T(lq3Var).D();
                int i3 = (int) (jD >> 32);
                int i4 = (int) (jD & 4294967295L);
                long j = lq3Var.Z;
                long jI2 = t32.I(lq3Var.m0((Float.floatToRawIntBits((int) (j >> 32)) << 32) | (Float.floatToRawIntBits((int) (j & 4294967295L)) & 4294967295L)));
                int i5 = i3 - ((int) (jI2 >> 32));
                if (i5 < 0) {
                    i5 = 0;
                }
                int i6 = i4 - ((int) (jI2 & 4294967295L));
                int i7 = i6 >= 0 ? i6 : 0;
                return (i == 0 && i2 == 0 && i5 == 0 && i7 == 0) ? ka4Var : new ka4(km.d((lr3) ka4Var.Y, i, i2, i5, i7), km.d((lr3) ka4Var.Z, i, i2, i5, i7), b2);
            default:
                g22 g22Var = (g22) viewGroup;
                if (g22Var.t0) {
                    return ka4Var;
                }
                View childAt = g22Var.getChildAt(0);
                int iMax = Math.max(0, childAt.getLeft());
                int iMax2 = Math.max(0, childAt.getTop());
                int iMax3 = Math.max(0, g22Var.getWidth() - childAt.getRight());
                int iMax4 = Math.max(0, g22Var.getHeight() - childAt.getBottom());
                if (iMax == 0 && iMax2 == 0 && iMax3 == 0 && iMax4 == 0) {
                    return ka4Var;
                }
                lr3 lr3VarC = lr3.c(iMax, iMax2, iMax3, iMax4);
                int i8 = lr3VarC.a;
                lr3 lr3Var = (lr3) ka4Var.Y;
                int i9 = lr3VarC.b;
                int i10 = lr3VarC.c;
                int i11 = lr3VarC.d;
                return new ka4(b0a.a(lr3Var, i8, i9, i10, i11), b0a.a((lr3) ka4Var.Z, i8, i9, i10, i11), b2);
        }
    }
}
