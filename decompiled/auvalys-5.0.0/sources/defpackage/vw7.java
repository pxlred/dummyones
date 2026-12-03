package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vw7 {
    public final String a;
    public final v13 b;
    public final boolean c;

    public /* synthetic */ vw7(String str) {
        this(str, new hs7((byte) 22));
    }

    public final String toString() {
        return u06.m("AccessibilityKey: ", this.a);
    }

    public vw7(String str, v13 v13Var) {
        this.a = str;
        this.b = v13Var;
    }

    public vw7(String str, int i) {
        this(str);
        this.c = true;
    }

    public vw7(String str, boolean z, v13 v13Var) {
        this(str, v13Var);
        this.c = z;
    }
}
