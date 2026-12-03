package defpackage;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c08 extends CharacterStyle implements UpdateAppearance {
    public final b08 X;
    public final float Y;
    public final e86 Z = n62.N(new f68(9205357640488583168L));
    public final j12 h0 = o98.b(new vy5(this, (byte) 27));

    public c08(b08 b08Var, float f) {
        this.X = b08Var;
        this.Y = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        mj7.O0(textPaint, this.Y);
        textPaint.setShader((Shader) this.h0.getValue());
    }
}
