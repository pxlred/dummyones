package defpackage;

import android.view.View;
import android.widget.Magnifier;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class le6 implements he6 {
    public static final le6 a = new le6();

    @Override // defpackage.he6
    public final boolean a() {
        return true;
    }

    @Override // defpackage.he6
    public final ge6 b(View view, boolean z, long j, float f, float f2, boolean z2, r02 r02Var, float f3) {
        if (z) {
            return new ke6(new Magnifier(view));
        }
        long jS0 = r02Var.S0(j);
        float fD0 = r02Var.D0(f);
        float fD02 = r02Var.D0(f2);
        Magnifier.Builder builder = new Magnifier.Builder(view);
        if (jS0 != 9205357640488583168L) {
            builder.setSize(k75.m0(Float.intBitsToFloat((int) (jS0 >> 32))), k75.m0(Float.intBitsToFloat((int) (jS0 & 4294967295L))));
        }
        if (!Float.isNaN(fD0)) {
            builder.setCornerRadius(fD0);
        }
        if (!Float.isNaN(fD02)) {
            builder.setElevation(fD02);
        }
        if (!Float.isNaN(f3)) {
            builder.setInitialZoom(f3);
        }
        builder.setClippingEnabled(z2);
        return new ke6(builder.build());
    }
}
