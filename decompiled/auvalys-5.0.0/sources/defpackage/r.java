package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class r implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ r(int i, ja4 ja4Var, Object obj) {
        this.X = (byte) 11;
        this.Z = ja4Var;
        this.Y = i;
        this.h0 = obj;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.Y;
        Object obj3 = this.h0;
        Object obj4 = this.Z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ((t) obj4).d((yz7) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 1:
                ((Integer) obj2).intValue();
                sg0.b((f13) obj4, (f13) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                ((t) obj4).g((yz7) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                ep.a((cp) obj4, (List) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 4:
                ((Integer) obj2).intValue();
                l80.a((ll5) obj4, (h13) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                ((ce1) obj4).g(obj3, (lf1) obj, o42.t0(i) | 1);
                break;
            case 6:
                ((Integer) obj2).intValue();
                st3.d((zz6) obj4, (v13) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                st3.e((zz6[]) obj4, (v13) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                ((t) obj4).d((yz7) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 9:
                et etVar = (et) obj4;
                zc7 zc7Var = (zc7) obj3;
                int iIntValue = ((Integer) obj).intValue();
                pn3 pn3Var = (pn3) obj2;
                List listZ = r55.Z(pn3Var.a, i81.Q0(pn3Var.b, ", ", null, null, null, 62));
                ArrayList arrayList = new ArrayList();
                for (Object obj5 : listZ) {
                    if (!rp8.e0((String) obj5)) {
                        arrayList.add(obj5);
                    }
                }
                etVar.addLast(i81.Q0(arrayList, " - ", null, null, null, 62));
                while (etVar.Z > 3) {
                    etVar.removeFirst();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - zc7Var.X > 80) {
                    zc7Var.X = jCurrentTimeMillis;
                    e86 e86Var = bo3.a;
                    bo3.b(new tn3(iIntValue / i, i81.s1(etVar)));
                    break;
                }
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((Integer) obj2).getClass();
                ((q84) obj4).b(i, obj3, (lf1) obj, o42.t0(1));
                break;
            case DictionaryEntry.READING /* 11 */:
                ja4 ja4Var = (ja4) obj4;
                lf1 lf1Var = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ja4Var.b(i, obj3, b33Var, 0);
                    break;
                } else {
                    b33Var.V();
                    break;
                }
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((Integer) obj2).getClass();
                ((mb4) obj4).b(i, obj3, (lf1) obj, o42.t0(1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                ((kh4) obj4).a((yz7) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                ju4.c((du4) obj4, (ll5) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                ((zy4) obj4).a((yz7) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                k75.l((yz7) obj3, (ce1) obj4, (lf1) obj, o42.t0(i | 1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                yd5.g((u15) obj4, (ej6) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                rr5.f((th6) obj4, (ll5) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 19:
                ((Integer) obj2).getClass();
                ((s35) obj4).e((yz7) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 20:
                ((Integer) obj2).getClass();
                ((l66) obj4).b(i, obj3, (lf1) obj, o42.t0(1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                ((kb6) obj4).b((yz7) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 22:
                ((Integer) obj2).getClass();
                o42.u((fl7) obj4, (String) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 23:
                ((Integer) obj2).getClass();
                k07.k(i, (sx6) obj4, (f13) obj3, (lf1) obj, o42.t0(1));
                break;
            case 24:
                ((Integer) obj2).getClass();
                ps7.f(i, (oc9) obj4, (f13) obj3, (lf1) obj, o42.t0(1));
                break;
            case 25:
                ((Integer) obj2).getClass();
                y12.t((List) obj4, i, (h13) obj3, (lf1) obj, o42.t0(385));
                break;
            case 26:
                ((Integer) obj2).getClass();
                t32.a((f88) obj4, (ll5) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 27:
                ((Integer) obj2).getClass();
                gf8.x((oe0) obj4, (fk7) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 28:
                ((Integer) obj2).getClass();
                ((um8) obj4).a((yz7) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                kn8.c((in8) obj4, (f13) obj3, (lf1) obj, o42.t0(i | 1));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ r(byte b, int i, int i2, Object obj, Object obj2) {
        this.X = b;
        this.Z = obj;
        this.Y = i;
        this.h0 = obj2;
    }

    public /* synthetic */ r(int i, Object obj, f13 f13Var, int i2, byte b) {
        this.X = b;
        this.Y = i;
        this.Z = obj;
        this.h0 = f13Var;
    }

    public /* synthetic */ r(yz7 yz7Var, ce1 ce1Var, int i) {
        this.X = (byte) 16;
        this.h0 = yz7Var;
        this.Z = ce1Var;
        this.Y = i;
    }

    public /* synthetic */ r(Object obj, Object obj2, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.Y = i;
    }
}
