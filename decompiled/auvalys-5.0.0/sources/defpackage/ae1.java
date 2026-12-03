package defpackage;

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ae1 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ ae1(byte b, int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = obj3;
        this.j0 = obj4;
        this.Y = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        int i = this.Y;
        Object obj3 = this.h0;
        Object obj4 = this.j0;
        Object obj5 = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj6 = this.Z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i) | 1;
                ((ce1) obj6).o(this.h0, this.i0, this.j0, (lf1) obj, iT0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                s38.z((kz2) obj6, (ce3) obj3, (ny3) obj5, (v13) obj4, (lf1) obj, o42.t0(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                s38.m((pc1) obj6, (ce3) obj3, (wp7) obj5, (ny3) obj4, (lf1) obj, o42.t0(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                s38.v((sp5) obj6, (ce3) obj3, (ny3) obj5, (v13) obj4, (lf1) obj, o42.t0(i | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                kz7.a((bc) obj6, (wp7) obj3, (f13) obj5, (h13) obj4, (lf1) obj, o42.t0(i | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                f72.g((Boolean) obj6, this.h0, (bi4) obj5, (h13) obj4, (lf1) obj, iT02);
                break;
            case 6:
                ((Integer) obj2).getClass();
                ym4.h((gp4) obj6, (fx0) obj3, (xk7) obj5, (ll5) obj4, (lf1) obj, o42.t0(i | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                t32.c((wp7) obj6, (ArrayList) obj3, (f13) obj5, (f13) obj4, (lf1) obj, o42.t0(i | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                y12.y((String) obj6, (String) obj3, (ll5) obj5, (f13) obj4, (lf1) obj, o42.t0(i | 1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                int iT03 = o42.t0(27649);
                hl8.a((ob6) obj6, (ArrayList) obj3, this.Y, (h13) obj5, (h13) obj4, (lf1) obj, iT03);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT04 = o42.t0(1);
                l80.n((ky9) obj6, (g76) obj3, this.Y, (h13) obj5, (f13) obj4, (lf1) obj, iT04);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ ae1(Object obj, Serializable serializable, int i, h13 h13Var, w13 w13Var, int i2, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = serializable;
        this.Y = i;
        this.i0 = h13Var;
        this.j0 = w13Var;
    }
}
