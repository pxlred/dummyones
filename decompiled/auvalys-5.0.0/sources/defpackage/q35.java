package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class q35 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ q35(float f, r98 r98Var, z83 z83Var, a86 a86Var, b86 b86Var) {
        this.X = (byte) 0;
        this.Y = f;
        this.Z = r98Var;
        this.h0 = z83Var;
        this.i0 = a86Var;
        this.j0 = b86Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.j0;
        Object obj4 = this.i0;
        Object obj5 = this.h0;
        Object obj6 = this.Z;
        switch (b) {
            case 0:
                r98 r98Var = (r98) obj6;
                z83 z83Var = (z83) obj5;
                a86 a86Var = (a86) obj4;
                b86 b86Var = (b86) obj3;
                rn6 rn6Var = (rn6) obj;
                rn6Var.getClass();
                rn6Var.a();
                s35 s35Var = s35.a;
                a86Var.i(Float.intBitsToFloat((int) (((dy5) obj2).a & 4294967295L)) + a86Var.h());
                int iH = b86Var.h();
                if (iH >= 0) {
                    float fH = a86Var.h();
                    float f = this.Y;
                    if (fH > f / 2.0f && iH < r55.R(r98Var)) {
                        int i = iH + 1;
                        r98Var.add(i, r98Var.remove(iH));
                        b86Var.i(i);
                        a86Var.i(a86Var.h() - f);
                        ((de6) z83Var).a(9);
                        break;
                    } else if (a86Var.h() < (-f) / 2.0f && iH > 0) {
                        int i2 = iH - 1;
                        r98Var.add(i2, r98Var.remove(iH));
                        b86Var.i(i2);
                        a86Var.i(a86Var.h() + f);
                        ((de6) z83Var).a(9);
                        break;
                    }
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                ot5.i((zt5) obj6, (lx8) obj5, (ll5) obj4, this.Y, (h13) obj3, (lf1) obj, o42.t0(1));
                break;
            default:
                ((Integer) obj2).getClass();
                n72.d((it6) obj6, (cs6) obj5, (ym5) obj4, this.Y, (ll5) obj3, (lf1) obj, o42.t0(521));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ q35(Object obj, Object obj2, Object obj3, float f, Object obj4, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = obj3;
        this.Y = f;
        this.j0 = obj4;
    }
}
