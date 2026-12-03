package defpackage;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bj4 implements LineHeightSpan {
    public final float X;
    public final int Y;
    public final boolean Z;
    public final boolean h0;
    public final float i0;
    public final int j0;
    public int k0 = Integer.MIN_VALUE;
    public int l0 = Integer.MIN_VALUE;
    public int m0 = Integer.MIN_VALUE;
    public int n0 = Integer.MIN_VALUE;
    public int o0;
    public int p0;

    public bj4(float f, int i, boolean z, boolean z2, float f2, int i2) {
        this.X = f;
        this.Y = i;
        this.Z = z;
        this.h0 = z2;
        this.i0 = f2;
        this.j0 = i2;
        if ((0.0f > f2 || f2 > 1.0f) && f2 != -1.0f) {
            hq3.b("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int i5 = fontMetricsInt.descent;
        int i6 = fontMetricsInt.ascent;
        if (i5 - i6 <= 0) {
            return;
        }
        boolean z = i == 0;
        boolean z2 = i2 == this.Y;
        int i7 = this.j0;
        boolean z3 = this.h0;
        boolean z4 = this.Z;
        if (z && z2 && z4 && z3 && i7 != 2) {
            return;
        }
        if (this.k0 == Integer.MIN_VALUE) {
            int i8 = i5 - i6;
            int iCeil = (int) Math.ceil(this.X);
            int i9 = iCeil - i8;
            if (i7 != 1 || i9 > 0) {
                float fAbs = this.i0;
                if (fAbs == -1.0f) {
                    fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
                }
                int iCeil2 = (int) (i9 <= 0 ? Math.ceil(i9 * fAbs) : Math.ceil((1.0f - fAbs) * i9));
                int i10 = fontMetricsInt.descent;
                int i11 = iCeil2 + i10;
                this.m0 = i11;
                int i12 = i11 - iCeil;
                this.l0 = i12;
                if (i7 == 0 || i9 >= 0) {
                    if (z4) {
                        i12 = fontMetricsInt.ascent;
                    }
                    this.k0 = i12;
                    if (z3) {
                        i11 = i10;
                    }
                    this.n0 = i11;
                    this.o0 = fontMetricsInt.ascent - i12;
                    this.p0 = i11 - i10;
                } else if (i7 == 2) {
                    int i13 = fontMetricsInt.ascent;
                    this.k0 = z4 ? Math.max(i13, i12) : Math.min(i13, i12);
                    int i14 = fontMetricsInt.descent;
                    int i15 = this.m0;
                    this.n0 = z3 ? Math.min(i14, i15) : Math.max(i14, i15);
                    this.o0 = 0;
                    this.p0 = 0;
                }
            } else {
                int i16 = fontMetricsInt.ascent;
                this.l0 = i16;
                int i17 = fontMetricsInt.descent;
                this.m0 = i17;
                this.k0 = i16;
                this.n0 = i17;
                this.o0 = 0;
                this.p0 = 0;
            }
        }
        fontMetricsInt.ascent = z ? this.k0 : this.l0;
        fontMetricsInt.descent = z2 ? this.n0 : this.m0;
    }
}
