package defpackage;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p92 extends CharacterStyle implements UpdateAppearance {
    public final o92 X;

    public p92(o92 o92Var) {
        this.X = o92Var;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint != null) {
            lp2 lp2Var = lp2.a;
            o92 o92Var = this.X;
            if (tt3.o0(o92Var, lp2Var)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (!(o92Var instanceof bq8)) {
                k91.d();
                return;
            }
            textPaint.setStyle(Paint.Style.STROKE);
            bq8 bq8Var = (bq8) o92Var;
            textPaint.setStrokeWidth(bq8Var.a);
            textPaint.setStrokeMiter(bq8Var.b);
            int i = bq8Var.d;
            textPaint.setStrokeJoin(i == 0 ? Paint.Join.MITER : i == 1 ? Paint.Join.ROUND : i == 2 ? Paint.Join.BEVEL : Paint.Join.MITER);
            int i2 = bq8Var.c;
            textPaint.setStrokeCap(i2 == 0 ? Paint.Cap.BUTT : i2 == 1 ? Paint.Cap.ROUND : i2 == 2 ? Paint.Cap.SQUARE : Paint.Cap.BUTT);
            tj tjVar = bq8Var.e;
            textPaint.setPathEffect(tjVar != null ? tjVar.a : null);
        }
    }
}
