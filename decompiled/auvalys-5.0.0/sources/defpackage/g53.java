package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g53 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ h13 Y;

    public /* synthetic */ g53(h13 h13Var, byte b) {
        this.X = b;
        this.Y = h13Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        long j;
        switch (this.X) {
            case 0:
                d98 d98Var = (d98) obj;
                synchronized (g98.c) {
                    j = g98.e;
                    g98.e = 1 + j;
                }
                return new x67(j, d98Var, this.Y);
            default:
                return this.Y.b(Long.valueOf(((Number) obj).longValue() / 1000000));
        }
    }
}
