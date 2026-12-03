package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t92 implements ti3 {
    public final Drawable a;

    public t92(Drawable drawable) {
        this.a = drawable;
    }

    @Override // defpackage.ti3
    public final int a() {
        return fo9.a(this.a);
    }

    @Override // defpackage.ti3
    public final int b() {
        return fo9.b(this.a);
    }

    @Override // defpackage.ti3
    public final long c() {
        Drawable drawable = this.a;
        long jB = fo9.b(drawable) * 4 * fo9.a(drawable);
        if (jB < 0) {
            return 0L;
        }
        return jB;
    }

    @Override // defpackage.ti3
    public final boolean d() {
        return false;
    }

    @Override // defpackage.ti3
    public final void e(Canvas canvas) {
        this.a.draw(canvas);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t92) && tt3.o0(this.a, ((t92) obj).a);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DrawableImage(drawable=" + this.a + ", shareable=false)";
    }
}
