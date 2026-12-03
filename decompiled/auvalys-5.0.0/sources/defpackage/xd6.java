package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xd6 extends ReplacementSpan {
    public Paint.FontMetricsInt X;
    public boolean Y;

    public final Paint.FontMetricsInt a() {
        Paint.FontMetricsInt fontMetricsInt = this.X;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        tt3.N0("fontMetrics");
        throw null;
    }

    public final int b() {
        if (this.Y) {
            return 0;
        }
        hq3.b("PlaceholderSpan is not laid out yet.");
        return 0;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        this.Y = true;
        paint.getTextSize();
        this.X = paint.getFontMetricsInt();
        if (a().descent <= a().ascent) {
            hq3.a("Invalid fontMetrics: line height can not be negative.");
        }
        throw null;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }
}
