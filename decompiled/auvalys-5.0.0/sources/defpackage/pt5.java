package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pt5 {
    public final float a;
    public final float b;
    public final e86 c;
    public final e86 d;
    public float e;
    public float f;
    public final cj4 g;

    public pt5(float f, float f2) {
        this.a = f;
        this.b = f2;
        Boolean bool = Boolean.FALSE;
        this.c = n62.N(bool);
        this.d = n62.N(bool);
        this.g = new cj4(this);
    }

    public final boolean a() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    public final void b(boolean z) {
        this.c.setValue(Boolean.valueOf(z));
    }
}
