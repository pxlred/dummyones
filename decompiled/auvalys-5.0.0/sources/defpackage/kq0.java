package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kq0 implements ph7 {
    public final /* synthetic */ byte b;
    public final ph7 c;

    public kq0(long j, byte b) {
        this.b = b;
        switch (b) {
            case 1:
                this.c = new sa9(j, new jq0(j));
                break;
            default:
                this.c = new kq0(j, (byte) 1);
                break;
        }
    }

    @Override // defpackage.ph7
    public final long a() {
        byte b = this.b;
        ph7 ph7Var = this.c;
        switch (b) {
            case 0:
                return ((sa9) ((kq0) ph7Var).c).b;
            default:
                return ((sa9) ph7Var).b;
        }
    }

    @Override // defpackage.ph7
    public final oh7 b(iq0 iq0Var) {
        byte b = this.b;
        ph7 ph7Var = this.c;
        switch (b) {
            case 0:
                if (((sa9) ((kq0) ph7Var).c).b(iq0Var).b) {
                    return oh7.e;
                }
                Throwable th = iq0Var.c;
                if (th instanceof yr0) {
                    o32.D("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                    if (((yr0) th).X > 0) {
                        return oh7.f;
                    }
                }
                return oh7.d;
            default:
                return ((sa9) ph7Var).b(iq0Var);
        }
    }
}
