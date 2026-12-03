package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yw8 {
    public final int a;
    public final int b;
    public final byte c;
    public final h13 d;

    /* JADX WARN: Multi-variable type inference failed */
    public yw8(int i, int i2, int i3, h13 h13Var) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = h13Var;
    }

    public final int a(boolean z) {
        if (this.c == 0) {
            return 0;
        }
        return z ? this.b : this.a;
    }
}
