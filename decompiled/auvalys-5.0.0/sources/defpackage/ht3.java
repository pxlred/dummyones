package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ht3 {
    public final int a;
    public final int b;
    public final y94 c;

    public ht3(int i, int i2, y94 y94Var) {
        this.a = i;
        this.b = i2;
        this.c = y94Var;
        if (i < 0) {
            jq3.a("startIndex should be >= 0");
        }
        if (i2 > 0) {
            return;
        }
        jq3.a("size should be > 0");
    }
}
