package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class r11 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ int h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ r11(ll5 ll5Var, long j, p08 p08Var, ce1 ce1Var, int i) {
        this.X = (byte) 1;
        this.Y = ll5Var;
        this.Z = j;
        this.i0 = p08Var;
        this.j0 = ce1Var;
        this.h0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.h0;
        Object obj3 = this.Y;
        Object obj4 = this.j0;
        Object obj5 = this.i0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                s55.e((th6) obj5, (fc5) obj4, this.Z, (ll5) obj3, (lf1) obj, iT0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                n62.f((ll5) obj3, this.Z, (p08) obj5, (ce1) obj4, (lf1) obj, iT02);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iT03 = o42.t0(i | 1);
                fi3.b((d76) obj5, (String) obj4, (ll5) obj3, this.Z, (lf1) obj, iT03);
                break;
            default:
                ((Integer) obj2).intValue();
                int iT04 = o42.t0(i | 1);
                ps7.g((hl3) obj5, (String) obj4, this.Z, (f13) obj3, (lf1) obj, iT04);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ r11(d76 d76Var, String str, ll5 ll5Var, long j, int i) {
        this.X = (byte) 2;
        this.i0 = d76Var;
        this.j0 = str;
        this.Y = ll5Var;
        this.Z = j;
        this.h0 = i;
    }

    public /* synthetic */ r11(Object obj, Object obj2, long j, Object obj3, int i, byte b) {
        this.X = b;
        this.i0 = obj;
        this.j0 = obj2;
        this.Z = j;
        this.Y = obj3;
        this.h0 = i;
    }
}
