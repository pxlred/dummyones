package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h02 implements z81 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h02(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.z81
    public final long a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                i02 i02Var = (i02) obj;
                long j = ((xi7) i02Var.x0.b).c;
                if (j != 16) {
                    return j;
                }
                hi7 hi7Var = (hi7) dt1.M(i02Var, li7.b);
                if (hi7Var != null) {
                    long j2 = hi7Var.a;
                    if (j2 != 16) {
                        return j2;
                    }
                }
                return ((p81) dt1.M(i02Var, yi1.a)).a;
            case 1:
                i02 i02Var2 = (i02) obj;
                return ((h75) dt1.M(i02Var2, j75.b)).a.g;
            case 2:
                i02 i02Var3 = (i02) obj;
                return ((h75) dt1.M(i02Var3, j75.b)).a.f;
            default:
                return ((xi7) obj).c;
        }
    }
}
