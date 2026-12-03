package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vs9 {
    public final float a;
    public final byte b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final RectF k;
    public final float l;
    public final float m;
    public final float n;
    public final RectF o;
    public final TextPaint p;
    public final TextPaint q;
    public final List r;
    public final float[] s;
    public final RectF t;
    public final /* synthetic */ ys9 u;

    public vs9(ys9 ys9Var) {
        List listY;
        y08 y08Var = ys9Var.f;
        this.u = ys9Var;
        float f = ys9Var.g;
        int i = ys9Var.b;
        float f2 = i / f;
        int i2 = ys9Var.c;
        float f3 = (i2 / f) - 120.0f;
        ct9 ct9Var = ys9Var.a;
        float fMin = Math.min(1.0f, Math.min(f3 / ((((((!ct9Var.g.isEmpty() ? 1129.72f : 1021.0f) + 58.0f) + 100.0f) + 160.0f) + 102.0f) + 108.0f), (f2 - 200.0f) / 865.0f)) * f;
        this.a = fMin;
        float f4 = 865.0f * fMin;
        float f5 = 64.0f * fMin;
        float f6 = f4 - (2.0f * f5);
        boolean zIsEmpty = ct9Var.g.isEmpty();
        this.b = (byte) 2;
        float f7 = 38.0f * fMin;
        float f8 = 2.0f * f7 * 1.22f;
        float f9 = 100.0f * fMin;
        float f10 = f9 + f5 + f6;
        this.c = f10;
        float f11 = 50.0f * fMin;
        float f12 = f11 + f10;
        this.d = f12;
        float f13 = (36.0f * fMin) + f12;
        this.e = f13;
        float f14 = !zIsEmpty ? f13 + f8 + f11 : (70.0f * fMin) + f12;
        this.f = f14;
        float f15 = (58.0f * fMin) + f14;
        this.g = f15;
        float f16 = f9 + f15;
        this.h = f16;
        float f17 = (160.0f * fMin) + f16;
        this.i = f17;
        float f18 = (102.0f * fMin) + f17;
        this.j = f18;
        float f19 = (108.0f * fMin) + f18;
        float f20 = i;
        float f21 = i2;
        RectF rectF = new RectF((f20 - f4) / 2.0f, (f21 - f19) / 2.0f, (f20 + f4) / 2.0f, (f21 + f19) / 2.0f);
        this.k = rectF;
        this.l = 72.0f * fMin;
        float f22 = rectF.left + f5;
        this.m = f22;
        float f23 = rectF.right - f5;
        this.n = f23;
        float f24 = rectF.top + f5;
        this.o = new RectF(f22, f24, f23, f6 + f24);
        String str = y08Var.c;
        float f25 = 28.0f * fMin;
        int i3 = ys9Var.l;
        this.p = ys9Var.i(str, 600, f25, Color.argb(k75.m0(140.25f), Color.red(i3), Color.green(i3), Color.blue(i3)));
        String str2 = y08Var.c;
        short s = y08Var.d.Y;
        TextPaint textPaintI = ys9Var.i(str2, s > 700 ? (short) 700 : s, f7, ys9Var.k);
        this.q = textPaintI;
        if (zIsEmpty) {
            listY = ge2.X;
        } else if (ys9Var.i) {
            ArrayList arrayList = ct9Var.g;
            ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                arrayList2.add(ys9.h(((ur9) obj).a, this.q, k75.m0(this.n - this.m), y08Var.e, this.b, 1.12f));
            }
            listY = arrayList2;
        } else {
            listY = r55.Y(ys9.h(i81.Q0(ct9Var.g, " / ", null, null, new nk9((byte) 28), 30), textPaintI, k75.m0(f23 - f22), y08Var.e, 3, 1.12f));
        }
        this.r = listY;
        this.s = new float[]{0.22f, 0.5f, 0.85f, 1.0f, 0.7f, 0.42f, 0.2f};
        this.t = new RectF();
    }

    public final void a(Canvas canvas, int i, float f, float f2, float f3, boolean z) {
        ys9 ys9Var = this.u;
        int i2 = ys9Var.k;
        ur9 ur9Var = (ur9) ys9Var.a.g.get(i);
        StaticLayout staticLayout = (StaticLayout) this.r.get(i);
        canvas.save();
        canvas.translate(this.m, f);
        TextPaint textPaint = this.q;
        if (!z || ur9Var.d.isEmpty()) {
            textPaint.setColor(Color.argb(k75.m0((z ? 1.0f : 0.38f) * f2 * 255.0f), Color.red(i2), Color.green(i2), Color.blue(i2)));
            staticLayout.draw(canvas);
        } else {
            textPaint.setColor(Color.argb(k75.m0(0.38f * f2 * 255.0f), Color.red(i2), Color.green(i2), Color.blue(i2)));
            staticLayout.draw(canvas);
            textPaint.setColor(Color.argb(k75.m0(f2 * 255.0f), Color.red(i2), Color.green(i2), Color.blue(i2)));
            ys9Var.d(canvas, staticLayout, ur9Var, f3);
        }
        canvas.restore();
    }

    public final void b(Canvas canvas, float f, float f2, int i, int i2) {
        Path path = new Path();
        float f3 = this.a;
        float f4 = 8.0f * f3;
        float f5 = f2 - f4;
        path.moveTo(f, f5);
        float f6 = (10.0f * f3) + f;
        path.lineTo(f6, f5);
        float f7 = (24.0f * f3) + f;
        float f8 = 19.0f * f3;
        path.lineTo(f7, f2 - f8);
        path.lineTo(f7, f8 + f2);
        float f9 = f4 + f2;
        path.lineTo(f6, f9);
        path.lineTo(f, f9);
        path.close();
        int i3 = 1;
        Paint paint = new Paint(1);
        paint.setColor(i2);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(3.0f * f3);
        canvas.drawPath(path, paint);
        Paint paint2 = new Paint(1);
        paint2.setColor(i2);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(4.0f * f3);
        if (1 > i) {
            return;
        }
        while (true) {
            float f10 = ((i3 * 8) + 6) * f3;
            float f11 = (26.0f * f3) + f;
            Canvas canvas2 = canvas;
            canvas2.drawArc(new RectF(f11 - f10, f2 - f10, f11 + f10, f10 + f2), -48.0f, 96.0f, false, paint2);
            if (i3 == i) {
                return;
            }
            i3++;
            canvas = canvas2;
        }
    }

    public final Path c(float f, float f2, boolean z) {
        float f3 = this.a;
        float f4 = 44.0f * f3;
        float f5 = 50.0f * f3;
        int i = z ? 1 : -1;
        Path path = new Path();
        for (int i2 = 0; i2 < 2; i2++) {
            float f6 = i;
            float f7 = (((i2 * f4) - f4) * f6) + f;
            float f8 = f5 / 2.0f;
            path.moveTo(f7, f2 - f8);
            path.lineTo((f6 * f4) + f7, f2);
            path.lineTo(f7, f8 + f2);
            path.close();
        }
        return path;
    }
}
