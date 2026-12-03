package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class x68 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ short h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ w13 j0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ x68(String str, boolean z, Object obj, w13 w13Var, int i, byte b) {
        this.X = b;
        this.Y = str;
        this.Z = z;
        this.i0 = obj;
        this.j0 = w13Var;
        this.h0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        short s = this.h0;
        w13 w13Var = this.j0;
        Object obj3 = this.i0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(s | 1);
                y12.j(this.Y, this.Z, (h13) obj3, (ce1) w13Var, (lf1) obj, iT0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(s | 1);
                gf8.B(this.Y, this.Z, (ll5) obj3, (f13) w13Var, (lf1) obj, iT02);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT03 = o42.t0(s | 1);
                tt3.F(this.Y, this.Z, (List) obj3, (f13) w13Var, (lf1) obj, iT03);
                break;
        }
        return dj9Var;
    }
}
