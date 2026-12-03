package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class a25 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ rc8 Y;
    public final /* synthetic */ zq5 Z;
    public final /* synthetic */ c86 h0;
    public final /* synthetic */ im1 i0;
    public final /* synthetic */ k35 j0;

    public /* synthetic */ a25(rc8 rc8Var, zq5 zq5Var, c86 c86Var, im1 im1Var, k35 k35Var, byte b) {
        this.X = b;
        this.Y = rc8Var;
        this.Z = zq5Var;
        this.h0 = c86Var;
        this.i0 = im1Var;
        this.j0 = k35Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        im1 im1Var = this.i0;
        c86 c86Var = this.h0;
        zq5 zq5Var = this.Z;
        Long l = (Long) obj;
        long jLongValue = l.longValue();
        switch (b) {
            case 0:
                zq5Var.setValue(l);
                c86Var.i(System.currentTimeMillis());
                rc8 rc8Var = this.Y;
                if (rc8Var != null) {
                    rr5.Y(im1Var, null, null, new f25(this.j0, rc8Var, jLongValue, null, (byte) 1), 3);
                    break;
                }
                break;
            default:
                zq5Var.setValue(l);
                c86Var.i(System.currentTimeMillis());
                rc8 rc8Var2 = this.Y;
                if (rc8Var2 != null) {
                    rr5.Y(im1Var, null, null, new f25(this.j0, rc8Var2, jLongValue, null, (byte) 0), 3);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
