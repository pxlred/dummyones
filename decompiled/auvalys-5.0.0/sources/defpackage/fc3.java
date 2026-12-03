package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class fc3 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ fc3(ad7 ad7Var, um umVar, float f, im1 im1Var) {
        this.X = (byte) 1;
        this.Z = ad7Var;
        this.h0 = umVar;
        this.Y = f;
        this.i0 = im1Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.i0;
        Object obj4 = this.h0;
        Object obj5 = this.Z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                s38.u((c22) obj5, this.Y, (wp7) obj4, (ny3) obj3, (lf1) obj, o42.t0(513));
                break;
            case 1:
                um umVar = (um) obj4;
                im1 im1Var = (im1) obj3;
                rn6 rn6Var = (rn6) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                rn6Var.getClass();
                ((jp9) ((ad7) obj5).X).a(rn6Var.b, rn6Var.c);
                float fFloatValue2 = ((Number) umVar.e()).floatValue();
                float f = fFloatValue2 + fFloatValue;
                if (f >= 0.0f) {
                    float f2 = (fFloatValue * 0.3f) + fFloatValue2;
                    float f3 = this.Y * 0.3f;
                    f = f2 > f3 ? f3 : f2;
                }
                rr5.Y(im1Var, null, null, new da0(umVar, f, null, (byte) 2), 3);
                break;
            default:
                ((Integer) obj2).getClass();
                gf8.i((f13) obj5, this.Y, (ll5) obj4, (ce1) obj3, (lf1) obj, o42.t0(24583));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ fc3(Object obj, float f, Object obj2, Object obj3, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = f;
        this.h0 = obj2;
        this.i0 = obj3;
    }
}
