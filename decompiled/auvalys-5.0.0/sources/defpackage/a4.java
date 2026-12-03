package defpackage;

import java.text.BreakIterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a4 extends z3 {
    public static a4 e;
    public static a4 f;
    public static a4 g;
    public static final bg7 h = bg7.Y;
    public static final bg7 i = bg7.X;
    public final /* synthetic */ byte c;
    public Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a4(byte b) {
        super((byte) 0);
        this.c = b;
    }

    @Override // defpackage.z3
    public final int[] b(int i2) {
        int iD;
        switch (this.c) {
            case 0:
                int length = e().length();
                if (length <= 0 || i2 >= length) {
                    return null;
                }
                if (i2 < 0) {
                    i2 = 0;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.d;
                    if (breakIterator == null) {
                        tt3.N0("impl");
                        throw null;
                    }
                    boolean zIsBoundary = breakIterator.isBoundary(i2);
                    BreakIterator breakIterator2 = (BreakIterator) this.d;
                    if (zIsBoundary) {
                        if (breakIterator2 == null) {
                            tt3.N0("impl");
                            throw null;
                        }
                        int iFollowing = breakIterator2.following(i2);
                        if (iFollowing == -1) {
                            return null;
                        }
                        return c(i2, iFollowing);
                    }
                    if (breakIterator2 == null) {
                        tt3.N0("impl");
                        throw null;
                    }
                    i2 = breakIterator2.following(i2);
                } while (i2 != -1);
                return null;
            case 1:
                if (e().length() <= 0 || i2 >= e().length()) {
                    return null;
                }
                if (i2 < 0) {
                    i2 = 0;
                }
                while (!p(i2) && (!p(i2) || (i2 != 0 && p(i2 - 1)))) {
                    BreakIterator breakIterator3 = (BreakIterator) this.d;
                    if (breakIterator3 == null) {
                        tt3.N0("impl");
                        throw null;
                    }
                    i2 = breakIterator3.following(i2);
                    if (i2 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = (BreakIterator) this.d;
                if (breakIterator4 == null) {
                    tt3.N0("impl");
                    throw null;
                }
                int iFollowing2 = breakIterator4.following(i2);
                if (iFollowing2 == -1 || !o(iFollowing2)) {
                    return null;
                }
                return c(i2, iFollowing2);
            default:
                if (e().length() <= 0 || i2 >= e().length()) {
                    return null;
                }
                c79 c79Var = (c79) this.d;
                bg7 bg7Var = h;
                if (i2 < 0) {
                    if (c79Var == null) {
                        tt3.N0("layoutResult");
                        throw null;
                    }
                    iD = c79Var.b.d(0);
                } else {
                    if (c79Var == null) {
                        tt3.N0("layoutResult");
                        throw null;
                    }
                    int iD2 = c79Var.b.d(i2);
                    iD = m(iD2, bg7Var) == i2 ? iD2 : iD2 + 1;
                }
                c79 c79Var2 = (c79) this.d;
                if (c79Var2 == null) {
                    tt3.N0("layoutResult");
                    throw null;
                }
                if (iD >= c79Var2.b.f) {
                    return null;
                }
                return c(m(iD, bg7Var), m(iD, i) + 1);
        }
    }

    @Override // defpackage.z3
    public final int[] k(int i2) {
        int iD;
        switch (this.c) {
            case 0:
                int length = e().length();
                if (length <= 0 || i2 <= 0) {
                    return null;
                }
                if (i2 > length) {
                    i2 = length;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.d;
                    if (breakIterator == null) {
                        tt3.N0("impl");
                        throw null;
                    }
                    boolean zIsBoundary = breakIterator.isBoundary(i2);
                    BreakIterator breakIterator2 = (BreakIterator) this.d;
                    if (zIsBoundary) {
                        if (breakIterator2 == null) {
                            tt3.N0("impl");
                            throw null;
                        }
                        int iPreceding = breakIterator2.preceding(i2);
                        if (iPreceding == -1) {
                            return null;
                        }
                        return c(iPreceding, i2);
                    }
                    if (breakIterator2 == null) {
                        tt3.N0("impl");
                        throw null;
                    }
                    i2 = breakIterator2.preceding(i2);
                } while (i2 != -1);
                return null;
            case 1:
                int length2 = e().length();
                if (length2 <= 0 || i2 <= 0) {
                    return null;
                }
                if (i2 > length2) {
                    i2 = length2;
                }
                while (i2 > 0 && !p(i2 - 1) && !o(i2)) {
                    BreakIterator breakIterator3 = (BreakIterator) this.d;
                    if (breakIterator3 == null) {
                        tt3.N0("impl");
                        throw null;
                    }
                    i2 = breakIterator3.preceding(i2);
                    if (i2 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = (BreakIterator) this.d;
                if (breakIterator4 == null) {
                    tt3.N0("impl");
                    throw null;
                }
                int iPreceding2 = breakIterator4.preceding(i2);
                if (iPreceding2 == -1 || !p(iPreceding2)) {
                    return null;
                }
                if (iPreceding2 == 0 || !p(iPreceding2 - 1)) {
                    return c(iPreceding2, i2);
                }
                return null;
            default:
                if (e().length() <= 0 || i2 <= 0) {
                    return null;
                }
                int length3 = e().length();
                c79 c79Var = (c79) this.d;
                bg7 bg7Var = i;
                if (i2 > length3) {
                    if (c79Var == null) {
                        tt3.N0("layoutResult");
                        throw null;
                    }
                    iD = c79Var.b.d(e().length());
                } else {
                    if (c79Var == null) {
                        tt3.N0("layoutResult");
                        throw null;
                    }
                    int iD2 = c79Var.b.d(i2);
                    iD = m(iD2, bg7Var) + 1 == i2 ? iD2 : iD2 - 1;
                }
                if (iD < 0) {
                    return null;
                }
                return c(m(iD, h), m(iD, bg7Var) + 1);
        }
    }

    public int m(int i2, bg7 bg7Var) {
        c79 c79Var = (c79) this.d;
        if (c79Var == null) {
            tt3.N0("layoutResult");
            throw null;
        }
        int i3 = c79Var.i(i2);
        c79 c79Var2 = (c79) this.d;
        if (c79Var2 == null) {
            tt3.N0("layoutResult");
            throw null;
        }
        bg7 bg7VarJ = c79Var2.j(i3);
        c79 c79Var3 = (c79) this.d;
        if (bg7Var != bg7VarJ) {
            if (c79Var3 != null) {
                return c79Var3.i(i2);
            }
            tt3.N0("layoutResult");
            throw null;
        }
        if (c79Var3 != null) {
            return c79Var3.b.c(i2, false) - 1;
        }
        tt3.N0("layoutResult");
        throw null;
    }

    public void n(String str) {
        switch (this.c) {
            case 0:
                this.a = str;
                BreakIterator breakIterator = (BreakIterator) this.d;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    tt3.N0("impl");
                    throw null;
                }
            default:
                this.a = str;
                BreakIterator breakIterator2 = (BreakIterator) this.d;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    tt3.N0("impl");
                    throw null;
                }
        }
    }

    public boolean o(int i2) {
        if (i2 <= 0 || !p(i2 - 1)) {
            return false;
        }
        return i2 == e().length() || !p(i2);
    }

    public boolean p(int i2) {
        if (i2 < 0 || i2 >= e().length()) {
            return false;
        }
        return Character.isLetterOrDigit(e().codePointAt(i2));
    }
}
