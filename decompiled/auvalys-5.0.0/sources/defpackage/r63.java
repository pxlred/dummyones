package defpackage;

import android.text.TextPaint;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r63 extends o42 {
    public final CharSequence g;
    public final TextPaint h;

    public r63(CharSequence charSequence, TextPaint textPaint) {
        this.g = charSequence;
        this.h = textPaint;
    }

    @Override // defpackage.o42
    public final int g0(int i) {
        CharSequence charSequence = this.g;
        return this.h.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 0);
    }

    @Override // defpackage.o42
    public final int l0(int i) {
        CharSequence charSequence = this.g;
        return this.h.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 2);
    }
}
