package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface yr2 extends qo {
    @Override // defpackage.qo
    default uo9 a(bh9 bh9Var) {
        return new aj0(this);
    }

    long b(float f, float f2, float f3);

    float c(float f, float f2, float f3, long j);

    default float d(float f, float f2, float f3) {
        return c(f, f2, f3, b(f, f2, f3));
    }

    float e(float f, float f2, float f3, long j);
}
