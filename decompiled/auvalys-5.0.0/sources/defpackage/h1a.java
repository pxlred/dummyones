package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h1a implements rt7 {
    public final Object a;
    public final Object b;

    public /* synthetic */ h1a(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // defpackage.rt7
    public int a(int i) {
        CharSequence charSequence = (CharSequence) this.a;
        do {
            i = ((n86) this.b).l(i);
            if (i == -1 || i == charSequence.length()) {
                return -1;
            }
        } while (Character.isWhitespace(charSequence.charAt(i)));
        return i;
    }

    @Override // defpackage.rt7
    public int b(int i) {
        do {
            i = ((n86) this.b).p(i);
            if (i == -1 || i == 0) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.a).charAt(i - 1)));
        return i;
    }

    @Override // defpackage.rt7
    public int c(int i) {
        do {
            i = ((n86) this.b).p(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.a).charAt(i)));
        return i;
    }

    @Override // defpackage.rt7
    public int d(int i) {
        do {
            i = ((n86) this.b).l(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.a).charAt(i - 1)));
        return i;
    }
}
