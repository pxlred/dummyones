package defpackage;

import android.graphics.Paint;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q1a {
    public static final q1a a = new q1a();

    public final long a(Paint paint) {
        long colorLong = paint.getColorLong();
        long j = 63 & colorLong;
        return j < 16 ? colorLong : (colorLong & (-64)) | (j + 1);
    }

    public final void b(Paint paint, int i) {
        paint.setBlendMode(eh9.G0(i));
    }

    public final void c(Paint paint, long j) {
        paint.setColor(l6a.F(j));
    }
}
