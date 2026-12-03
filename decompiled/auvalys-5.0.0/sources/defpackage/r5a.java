package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class r5a implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ud6 Y;
    public final /* synthetic */ kl5 Z;

    public /* synthetic */ r5a(ud6 ud6Var, kl5 kl5Var, byte b) {
        this.X = b;
        this.Y = ud6Var;
        this.Z = kl5Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        kl5 kl5Var = this.Z;
        ud6 ud6Var = this.Y;
        switch (b) {
            case 0:
                ((td6) obj).x(ud6Var, 0, 0, ((s5a) kl5Var).s0);
                break;
            default:
                ((td6) obj).x(ud6Var, 0, 0, ((t5a) kl5Var).s0);
                break;
        }
        return dj9Var;
    }
}
