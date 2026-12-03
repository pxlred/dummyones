package defpackage;

import java.text.BreakIterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s63 extends o42 {
    public final BreakIterator g;

    public s63(CharSequence charSequence) {
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(charSequence.toString());
        this.g = characterInstance;
    }

    @Override // defpackage.o42
    public final int g0(int i) {
        return this.g.following(i);
    }

    @Override // defpackage.o42
    public final int l0(int i) {
        return this.g.preceding(i);
    }
}
