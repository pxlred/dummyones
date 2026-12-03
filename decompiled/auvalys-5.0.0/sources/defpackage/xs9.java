package defpackage;

import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xs9 {
    public final boolean a;
    public final RectF b;
    public final float c;
    public final float d;
    public final RectF e;
    public final float f;
    public final float g;
    public final TextPaint h;
    public final ArrayList i;
    public final float[] j;
    public final float k;
    public final /* synthetic */ ys9 l;

    /* JADX WARN: Multi-variable type inference failed */
    public xs9(ys9 ys9Var) {
        float f;
        ArrayList arrayList;
        float f2;
        float f3;
        int i = ys9Var.c;
        int i2 = ys9Var.b;
        this.l = ys9Var;
        float f4 = ys9Var.g;
        float f5 = 84.0f * f4;
        y08 y08Var = ys9Var.f;
        boolean z = y08Var.a == x08.Y;
        this.a = z;
        float f6 = 0.6f * f5;
        RectF rectF = new RectF(f6, f6, i2 - f6, i - f6);
        this.b = rectF;
        float f7 = z ? (f5 * 0.7f) + rectF.left : f5;
        this.c = f7;
        float f8 = i2 - f7;
        this.d = f8;
        float f9 = z ? (f5 * 0.7f) + rectF.top : f5;
        float f10 = 132.0f * f4;
        RectF rectF2 = new RectF(f7, f9, f10 + f7, f10 + f9);
        this.e = rectF2;
        if (z) {
            f = rectF.bottom;
            f5 *= 0.7f;
        } else {
            f = i;
        }
        float f11 = f - f5;
        this.f = f11;
        float f12 = (60.0f * f4) + rectF2.bottom;
        this.g = f12;
        float f13 = f11 - (140.0f * f4);
        this.h = ys9Var.i(y08Var.c, y08Var.d.Y, 40.0f * f4, ys9Var.k);
        this.k = 28.0f * f4;
        float f14 = i / i2;
        float f15 = (f14 < 1.7f ? f14 >= 1.2f ? 124.0f : 118.0f : 132.0f) * (tt3.o0(y08Var.c, "caveat") ? 1.18f : 1.0f);
        int iM0 = k75.m0(f8 - f7);
        float f16 = f13 - ((f4 * 90.0f) + f12);
        ge2 ge2Var = ge2.X;
        while (true) {
            f15 = ge2Var.isEmpty() ? f15 : f15 - 4.0f;
            this.h.setTextSize(this.l.g * f15);
            ys9 ys9Var2 = this.l;
            ArrayList arrayList2 = ys9Var2.a.g;
            arrayList = new ArrayList(j81.r0(arrayList2, 10));
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                arrayList.add(ys9.h(((ur9) obj).a, this.h, iM0, ys9Var2.f.e, Integer.MAX_VALUE, 1.18f));
            }
            f2 = this.l.g * f15 * 0.32f;
            int size2 = arrayList.size();
            int height = 0;
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList.get(i4);
                i4++;
                height += ((StaticLayout) obj2).getHeight();
            }
            f3 = ((arrayList.size() - 1 < 0 ? 0 : r5) * f2) + height;
            if (f3 <= f16 || f15 <= 36.0f || arrayList.isEmpty()) {
                break;
            } else {
                ge2Var = arrayList;
            }
        }
        this.i = arrayList;
        float fB = wl1.B(f16, f3, 2.0f, (90.0f * this.l.g) + this.g);
        this.j = new float[arrayList.size()];
        int size3 = arrayList.size();
        for (int i5 = 0; i5 < size3; i5++) {
            this.j[i5] = fB;
            fB += ((StaticLayout) arrayList.get(i5)).getHeight() + f2;
        }
    }
}
