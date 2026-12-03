package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zv3 implements ks2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ im1 Y;
    public final /* synthetic */ um Z;

    public zv3(um umVar, im1 im1Var) {
        this.X = (byte) 2;
        this.Z = umVar;
        this.Y = im1Var;
    }

    @Override // defpackage.ks2
    public final Object h(Object obj, ek1 ek1Var) {
        byte b = this.X;
        um umVar = this.Z;
        ek1 ek1Var2 = null;
        im1 im1Var = this.Y;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                ws3 ws3Var = (ws3) obj;
                if (ws3Var instanceof gv6) {
                    rr5.Y(im1Var, null, null, new o60(umVar, ek1Var2, (byte) 10), 3);
                } else if ((ws3Var instanceof hv6) || (ws3Var instanceof fv6)) {
                    rr5.Y(im1Var, null, null, new o60(umVar, ek1Var2, (byte) 11), 3);
                }
                return dj9Var;
            case 1:
                ws3 ws3Var2 = (ws3) obj;
                if (ws3Var2 instanceof gv6) {
                    rr5.Y(im1Var, null, null, new o60(umVar, ek1Var2, (byte) 19), 3);
                } else if ((ws3Var2 instanceof hv6) || (ws3Var2 instanceof fv6)) {
                    rr5.Y(im1Var, null, null, new o60(umVar, ek1Var2, (byte) 20), 3);
                }
                return dj9Var;
            default:
                dy5 dy5Var = (dy5) obj;
                long j = dy5Var.a;
                um umVar2 = this.Z;
                if ((((dy5) umVar2.e()).a & 9223372034707292159L) == 9205357640488583168L || (j & 9223372034707292159L) == 9205357640488583168L || Float.intBitsToFloat((int) (((dy5) umVar2.e()).a & 4294967295L)) == Float.intBitsToFloat((int) (j & 4294967295L))) {
                    Object objG = umVar2.g(ek1Var, dy5Var);
                    return objG == jm1.X ? objG : dj9Var;
                }
                rr5.Y(im1Var, null, null, new e46(umVar2, j, null, (byte) 1), 3);
                return dj9Var;
        }
    }

    public /* synthetic */ zv3(im1 im1Var, um umVar, byte b) {
        this.X = b;
        this.Y = im1Var;
        this.Z = umVar;
    }
}
