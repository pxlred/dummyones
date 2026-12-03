package defpackage;

import android.net.Uri;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ri2 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ short Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ri2(byte b, int i, Object obj, Object obj2, Object obj3, Object obj4) {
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
        dj9 dj9Var = dj9.a;
        short s = this.Y;
        Object obj3 = this.j0;
        Object obj4 = this.i0;
        Object obj5 = this.h0;
        Object obj6 = this.Z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                o32.h((th6) obj6, (ri9) obj5, (ai6) obj4, (ll5) obj3, (lf1) obj, o42.t0(s | 1));
                break;
            case 1:
                f13 f13Var = (f13) obj3;
                lf1 lf1Var = (lf1) obj;
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(s | 1);
                ym4.a(iT0, lf1Var, f13Var, (hl3) obj4, (String) obj6, (String) obj5);
                break;
            case 2:
                ((Integer) obj2).getClass();
                d6.b((wp7) obj6, (Uri) obj5, (f13) obj4, (h13) obj3, (lf1) obj, o42.t0(s | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                j75.c((b91) obj6, (u08) obj5, (rh9) obj4, (v13) obj3, (lf1) obj, o42.t0(s | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                a66.a((hl3) obj6, (String) obj5, (f13) obj4, (f13) obj3, (lf1) obj, o42.t0(s | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                a66.j((String) obj6, (h13) obj5, (String) obj4, (f13) obj3, (lf1) obj, o42.t0(s | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                y32.f((String) obj6, (String) obj5, (String) obj4, (ce1) obj3, (lf1) obj, o42.t0(s | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                mj7.d0((String) obj6, (yq) obj5, (f13) obj4, (ce1) obj3, (lf1) obj, o42.t0(s | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                j18.e((y08) obj6, (List) obj5, (String) obj4, (h13) obj3, (lf1) obj, o42.t0(s | 1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                l6a.f((wp7) obj6, (String) obj5, (String) obj4, (f13) obj3, (lf1) obj, o42.t0(s | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                c0a.e((bq) obj6, (rn9) obj5, (f13) obj4, (f13) obj3, (lf1) obj, o42.t0(s | 1));
                break;
        }
        return dj9Var;
    }
}
