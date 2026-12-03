package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class im8 implements hf0 {
    public final f13 b;
    public final boolean c;
    public final y64 d;
    public final boolean e;
    public final hf0 f;

    public im8(f13 f13Var, boolean z, y64 y64Var, boolean z2, hf0 hf0Var) {
        this.b = f13Var;
        this.c = z;
        this.d = y64Var;
        this.e = z2;
        this.f = hf0Var;
    }

    @Override // defpackage.hf0
    public final float a(float f, float f2, float f3) {
        float fIntValue = ((Number) this.b.a()).intValue();
        boolean z = false;
        boolean z2 = this.d == y64.Y;
        if (!this.e && z2) {
            z = true;
        }
        if (this.c == z) {
            f -= fIntValue;
        }
        return this.f.a(f, f2, f3 - fIntValue);
    }
}
