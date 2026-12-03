package defpackage;

import android.content.res.Resources;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class rh implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ rh(ja4 ja4Var, Object obj, int i, Object obj2, int i2) {
        this.X = (byte) 10;
        this.h0 = ja4Var;
        this.i0 = obj;
        this.Z = i;
        this.Y = obj2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Resources.NotFoundException {
        long j;
        byte b = this.X;
        int i = this.Z;
        Object obj3 = this.Y;
        Object obj4 = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj5 = this.h0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                bi1.a((f13) obj5, (h22) obj4, (ce1) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                rr5.d((iy5) obj5, (qd) obj4, (ce1) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                r55.q((ll5) obj5, (xz6) obj4, (ce1) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                r55.p((Throwable) obj4, (f13) obj5, (ll5) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                ((ce1) obj3).i(obj5, obj4, (lf1) obj, o42.t0(i) | 1);
                break;
            case 5:
                ((Integer) obj2).getClass();
                bk1.a((uj1) obj5, (ll5) obj4, (ce1) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 6:
                ((Integer) obj2).intValue();
                ey1.c((h49) obj4, (w39) obj3, (f13) obj5, (lf1) obj, o42.t0(i | 1));
                break;
            case 7:
                ((Integer) obj2).intValue();
                n62.b((oo6) obj5, (ll5) obj4, (h13) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                kz7.c((yt) obj4, (wp7) obj3, (f13) obj5, (lf1) obj, o42.t0(i | 1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                kz7.l((wp7) obj4, (jh5) obj3, (f13) obj5, (lf1) obj, o42.t0(i | 1));
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((Integer) obj2).getClass();
                n62.o((ja4) obj5, this.i0, this.Z, this.Y, (lf1) obj, o42.t0(1));
                break;
            case DictionaryEntry.READING /* 11 */:
                ((Integer) obj2).getClass();
                ((bc4) obj5).b(obj4, (ce1) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((Integer) obj2).intValue();
                f72.f((bi4) obj5, (gi4) obj4, (h13) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 13:
                ((Integer) obj2).intValue();
                f72.h((bi4) obj5, (ki4) obj4, (h13) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                e32.d((wp7) obj4, (f13) obj5, (ce1) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 15:
                ((Integer) obj2).intValue();
                ym4.o((vl4) obj4, (xk7) obj3, (f13) obj5, (lf1) obj, o42.t0(i | 1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                w02.b((wp7) obj4, (ArrayList) obj3, (f13) obj5, (lf1) obj, o42.t0(i | 1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                v62.q((bq) obj4, (fk6) obj3, (f13) obj5, (lf1) obj, o42.t0(i | 1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                y12.q((th6) obj4, (ax5) obj3, (f13) obj5, (lf1) obj, o42.t0(i | 1));
                break;
            case 19:
                ((Integer) obj2).getClass();
                o32.j(o42.t0(i | 1), (lf1) obj, (f13) obj5, (ll5) obj3, (String) obj4);
                break;
            case 20:
                ((Integer) obj2).getClass();
                o47.f((th6) obj4, (wb4) obj3, this.Z, (f13) obj5, (lf1) obj, o42.t0(9));
                break;
            case 21:
                ((Integer) obj2).getClass();
                ((on7) obj5).b(obj4, (ce1) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 22:
                ((Integer) obj2).getClass();
                s22.f((ll5) obj5, (jw7) obj4, (ce1) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 23:
                String str = (String) obj5;
                h13 h13Var = (h13) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    zh0 zh0Var = kf1.a;
                    if (str != null) {
                        b33Var.b0(-55235193);
                        boolean z = i == 0;
                        boolean zG = b33Var.g(h13Var);
                        Object objP = b33Var.P();
                        if (zG || objP == zh0Var) {
                            objP = new ep1(h13Var, (byte) 18);
                            b33Var.k0(objP);
                        }
                        j18.a(str, z, (f13) objP, b33Var, 0);
                    } else {
                        b33Var.b0(-1712241009);
                    }
                    b33Var.q(false);
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = arrayList.get(i2);
                        i2++;
                        int iIntValue2 = ((Number) obj6).intValue();
                        ll5 ll5VarM = l68.m(il5.b, 30.0f);
                        fk7 fk7Var = hk7.a;
                        ll5 ll5VarH = bi1.h(rr5.B(ll5VarM, fk7Var), iIntValue2 << 32, oz.z);
                        float f = i == iIntValue2 ? 2.0f : 1.0f;
                        if (i == iIntValue2) {
                            b33Var.b0(-55226727);
                            j = ((k76) b33Var.k(i89.a)).h;
                        } else {
                            b33Var.b0(-55226025);
                            j = ((k76) b33Var.k(i89.a)).d;
                        }
                        b33Var.q(false);
                        ll5 ll5VarJ = bi1.j(ll5VarH, f, j, fk7Var);
                        boolean zG2 = b33Var.g(h13Var) | b33Var.e(iIntValue2);
                        Object objP2 = b33Var.P();
                        if (zG2 || objP2 == zh0Var) {
                            objP2 = new an3(h13Var, iIntValue2, (byte) 3);
                            b33Var.k0(objP2);
                        }
                        de0.a(eh9.Z(ll5VarJ, false, null, null, (f13) objP2, 15), b33Var, 0);
                    }
                    break;
                }
            case 24:
                ((Integer) obj2).intValue();
                j18.d(o42.t0(i | 1), (lf1) obj, (h13) obj3, (String) obj5, (String) obj4);
                break;
            case 25:
                ((Integer) obj2).getClass();
                ym8.a((String) obj4, this.Z, (f13) obj5, (f13) obj3, (lf1) obj, o42.t0(385));
                break;
            case 26:
                ((Integer) obj2).getClass();
                mj7.h0((uq8) obj5, (ll5) obj4, (v13) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 27:
                ((Integer) obj2).getClass();
                ((g79) obj5).b((Object[]) obj4, (h13) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 28:
                ((Integer) obj2).getClass();
                tt3.c0((j89) obj5, this.Z, (j89) obj4, (h13) obj3, (lf1) obj, o42.t0(7));
                break;
            default:
                ((Integer) obj2).getClass();
                ym8.d((String) obj4, this.Z, (f13) obj5, (h13) obj3, (lf1) obj, o42.t0(385));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ rh(ce1 ce1Var, Object obj, Object obj2, int i) {
        this.X = (byte) 4;
        this.Y = ce1Var;
        this.h0 = obj;
        this.i0 = obj2;
        this.Z = i;
    }

    public /* synthetic */ rh(th6 th6Var, wb4 wb4Var, int i, f13 f13Var, int i2) {
        this.X = (byte) 20;
        this.i0 = th6Var;
        this.Y = wb4Var;
        this.Z = i;
        this.h0 = f13Var;
    }

    public /* synthetic */ rh(j89 j89Var, int i, j89 j89Var2, h13 h13Var, int i2) {
        this.X = (byte) 28;
        this.h0 = j89Var;
        this.Z = i;
        this.i0 = j89Var2;
        this.Y = h13Var;
    }

    public /* synthetic */ rh(Object obj, f13 f13Var, Object obj2, int i, byte b) {
        this.X = b;
        this.i0 = obj;
        this.h0 = f13Var;
        this.Y = obj2;
        this.Z = i;
    }

    public /* synthetic */ rh(Object obj, Object obj2, f13 f13Var, int i, byte b) {
        this.X = b;
        this.i0 = obj;
        this.Y = obj2;
        this.h0 = f13Var;
        this.Z = i;
    }

    public /* synthetic */ rh(Object obj, Object obj2, w13 w13Var, int i, byte b) {
        this.X = b;
        this.h0 = obj;
        this.i0 = obj2;
        this.Y = w13Var;
        this.Z = i;
    }

    public /* synthetic */ rh(String str, int i, f13 f13Var, w13 w13Var, int i2, byte b) {
        this.X = b;
        this.i0 = str;
        this.Z = i;
        this.h0 = f13Var;
        this.Y = w13Var;
    }

    public /* synthetic */ rh(String str, int i, h13 h13Var, ArrayList arrayList) {
        this.X = (byte) 23;
        this.h0 = str;
        this.Z = i;
        this.i0 = h13Var;
        this.Y = arrayList;
    }
}
