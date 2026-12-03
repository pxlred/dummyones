package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tz7 implements gu5 {
    public final /* synthetic */ a86 X;

    public tz7(a86 a86Var) {
        this.X = a86Var;
    }

    @Override // defpackage.gu5
    public final long U0(long j, long j2, int i) {
        a86 a86Var = this.X;
        float fH = a86Var.h() - Float.intBitsToFloat((int) (j & 4294967295L));
        if (fH < 0.0f) {
            fH = 0.0f;
        }
        a86Var.i(fH);
        return 0L;
    }
}
