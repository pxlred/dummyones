package defpackage;

import android.view.WindowInsetsAnimation;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fz9 extends gz9 {
    public final WindowInsetsAnimation e;

    public fz9(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    @Override // defpackage.gz9
    public final float a() {
        return this.e.getAlpha();
    }

    @Override // defpackage.gz9
    public final long b() {
        return this.e.getDurationMillis();
    }

    @Override // defpackage.gz9
    public final float c() {
        return this.e.getInterpolatedFraction();
    }

    @Override // defpackage.gz9
    public final int d() {
        return this.e.getTypeMask();
    }

    @Override // defpackage.gz9
    public final void e(float f) {
        this.e.setFraction(f);
    }
}
