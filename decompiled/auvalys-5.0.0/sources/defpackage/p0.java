package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p0 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public final /* synthetic */ aq5 k0;
    public final /* synthetic */ gv6 l0;
    public final /* synthetic */ s0 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p0(aq5 aq5Var, gv6 gv6Var, s0 s0Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = aq5Var;
        this.l0 = gv6Var;
        this.m0 = s0Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((p0) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new p0(this.k0, this.l0, this.m0, ek1Var, (byte) 0);
            default:
                return new p0(this.k0, this.l0, this.m0, ek1Var, (byte) 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
    
        if (r3.a(r9, r10) == r6) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006d, code lost:
    
        if (r3.a(r9, r10) == r6) goto L31;
     */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        s0 s0Var = this.m0;
        aq5 aq5Var = this.k0;
        jm1 jm1Var = jm1.X;
        gv6 gv6Var = this.l0;
        switch (b) {
            case 0:
                byte b2 = this.j0;
                if (b2 == 0) {
                    x32.R(obj);
                    long j = u21.a;
                    this.j0 = (byte) 1;
                    if (s38.z0(j, this) != jm1Var) {
                    }
                    break;
                } else if (b2 == 1) {
                    x32.R(obj);
                } else if (b2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    s0Var.K0 = gv6Var;
                    break;
                }
                this.j0 = (byte) 2;
                break;
            default:
                byte b3 = this.j0;
                if (b3 == 0) {
                    x32.R(obj);
                    long j2 = u21.a;
                    this.j0 = (byte) 1;
                    if (s38.z0(j2, this) != jm1Var) {
                    }
                    break;
                } else if (b3 == 1) {
                    x32.R(obj);
                } else if (b3 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    s0Var.G0 = gv6Var;
                    break;
                }
                this.j0 = (byte) 2;
                break;
        }
        return dj9Var;
    }
}
