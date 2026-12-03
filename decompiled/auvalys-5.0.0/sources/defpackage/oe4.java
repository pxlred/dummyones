package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class oe4 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ short h0;
    public final /* synthetic */ Object i0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ oe4(boolean z, f13 f13Var, f13 f13Var2, int i) {
        this.X = (byte) 2;
        this.Z = z;
        this.Y = f13Var;
        this.i0 = f13Var2;
        this.h0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        short s = this.h0;
        Object obj3 = this.i0;
        Object obj4 = this.Y;
        boolean z = this.Z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                oz.a((wp7) obj4, (ec) obj3, z, (lf1) obj, o42.t0(s | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                oz.f((wp7) obj4, (cu) obj3, z, (lf1) obj, o42.t0(s | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                k02.i(z, (f13) obj4, (f13) obj3, (lf1) obj, o42.t0(s | 1));
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ oe4(wp7 wp7Var, zc4 zc4Var, boolean z, int i, byte b) {
        this.X = b;
        this.Y = wp7Var;
        this.i0 = zc4Var;
        this.Z = z;
        this.h0 = i;
    }
}
