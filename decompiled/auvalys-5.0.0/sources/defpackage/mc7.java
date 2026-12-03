package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mc7 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ mc7(lj7 lj7Var) {
        this.X = (byte) 7;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        g08 g08Var = null;
        ke8Var = null;
        ke8 ke8Var = null;
        g08Var = null;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                th.getClass();
                return th.getCause();
            case 1:
                m38 m38Var = (m38) obj;
                m38Var.getClass();
                List list = m38Var.b;
                list.getClass();
                return new tt(list, (byte) 1);
            case 2:
                oc9 oc9Var = (oc9) obj;
                oc9Var.getClass();
                return oc9Var.a;
            case 3:
                y5a y5aVar = (y5a) obj;
                y5aVar.getClass();
                v86 v86Var = dg7.j0;
                return Boolean.valueOf(e32.B(y5aVar.a));
            case 4:
                ((dj9) obj).getClass();
                return Boolean.TRUE;
            case 5:
                return new hi7();
            case 6:
                a34 a34Var = (a34) obj;
                a34Var.getClass();
                a34Var.c = true;
                return dj9Var;
            case 7:
                ((zs1) obj).getClass();
                throw new ow5(0);
            case 8:
                return dj9Var;
            case 9:
                return new on7((Map) obj);
            case DictionaryEntry.BASE_FORM /* 10 */:
                jk jkVar = jk.o0;
                obj.getClass();
                List list2 = (List) obj;
                Object obj2 = list2.get(0);
                Boolean bool = Boolean.FALSE;
                tt3.o0(obj2, bool);
                p81 p81Var = obj2 != null ? (p81) jkVar.b(obj2) : null;
                p81Var.getClass();
                long j = p81Var.a;
                Object obj3 = list2.get(1);
                h13 h13Var = yo7.x.Y;
                tt3.o0(obj3, bool);
                e89 e89Var = obj3 != null ? (e89) h13Var.b(obj3) : null;
                e89Var.getClass();
                long j2 = e89Var.a;
                Object obj4 = list2.get(2);
                ax2 ax2Var = ax2.Y;
                ax2 ax2Var2 = (tt3.o0(obj4, bool) || obj4 == null) ? null : (ax2) ((h13) yo7.o.Y).b(obj4);
                Object obj5 = list2.get(3);
                ww2 ww2Var = (tt3.o0(obj5, bool) || obj5 == null) ? null : (ww2) ((h13) yo7.v.Y).b(obj5);
                Object obj6 = list2.get(4);
                xw2 xw2Var = (tt3.o0(obj6, bool) || obj6 == null) ? null : (xw2) ((h13) yo7.w.Y).b(obj6);
                Object obj7 = list2.get(6);
                String str = obj7 != null ? (String) obj7 : null;
                Object obj8 = list2.get(7);
                tt3.o0(obj8, bool);
                e89 e89Var2 = obj8 != null ? (e89) h13Var.b(obj8) : null;
                e89Var2.getClass();
                long j3 = e89Var2.a;
                Object obj9 = list2.get(8);
                la0 la0Var = (tt3.o0(obj9, bool) || obj9 == null) ? null : (la0) ((h13) yo7.p.Y).b(obj9);
                Object obj10 = list2.get(9);
                m69 m69Var = (tt3.o0(obj10, bool) || obj10 == null) ? null : (m69) ((h13) yo7.m.Y).b(obj10);
                Object obj11 = list2.get(10);
                vw4 vw4Var = vw4.Z;
                vw4 vw4Var2 = (tt3.o0(obj11, bool) || obj11 == null) ? null : (vw4) ((h13) yo7.A.Y).b(obj11);
                Object obj12 = list2.get(11);
                tt3.o0(obj12, bool);
                p81 p81Var2 = obj12 != null ? (p81) jkVar.b(obj12) : null;
                p81Var2.getClass();
                long j4 = p81Var2.a;
                Object obj13 = list2.get(12);
                l49 l49Var = (tt3.o0(obj13, bool) || obj13 == null) ? null : (l49) ((h13) yo7.l.Y).b(obj13);
                Object obj14 = list2.get(13);
                ya4 ya4Var = yo7.q;
                if (!tt3.o0(obj14, bool) && obj14 != null) {
                    g08Var = (g08) ((h13) ya4Var.Y).b(obj14);
                }
                return new ke8(j, j2, ax2Var2, ww2Var, xw2Var, (aw2) null, str, j3, la0Var, m69Var, vw4Var2, j4, l49Var, g08Var, 49184);
            case DictionaryEntry.READING /* 11 */:
                obj.getClass();
                List list3 = (List) obj;
                Object obj15 = list3.get(1);
                List list4 = (tt3.o0(obj15, Boolean.FALSE) || obj15 == null) ? null : (List) ((h13) yo7.b.Y).b(obj15);
                Object obj16 = list3.get(0);
                String str2 = obj16 != null ? (String) obj16 : null;
                str2.getClass();
                return new cp(list4, str2);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                obj.getClass();
                List list5 = (List) obj;
                Object obj17 = list5.get(0);
                h13 h13Var2 = (h13) yo7.j.Y;
                Boolean bool2 = Boolean.FALSE;
                ke8 ke8Var2 = (tt3.o0(obj17, bool2) || obj17 == null) ? null : (ke8) h13Var2.b(obj17);
                Object obj18 = list5.get(1);
                ke8 ke8Var3 = (tt3.o0(obj18, bool2) || obj18 == null) ? null : (ke8) h13Var2.b(obj18);
                Object obj19 = list5.get(2);
                ke8 ke8Var4 = (tt3.o0(obj19, bool2) || obj19 == null) ? null : (ke8) h13Var2.b(obj19);
                Object obj20 = list5.get(3);
                if (!tt3.o0(obj20, bool2) && obj20 != null) {
                    ke8Var = (ke8) h13Var2.b(obj20);
                }
                return new h79(ke8Var2, ke8Var3, ke8Var4, ke8Var);
            case 13:
                obj.getClass();
                return new l49(((Integer) obj).intValue());
            case 14:
                obj.getClass();
                List list6 = (List) obj;
                return new m69(((Number) list6.get(0)).floatValue(), ((Number) list6.get(1)).floatValue());
            case 15:
                obj.getClass();
                List list7 = (List) obj;
                Object obj21 = list7.get(0);
                h13 h13Var3 = yo7.x.Y;
                Boolean bool3 = Boolean.FALSE;
                tt3.o0(obj21, bool3);
                e89 e89Var3 = obj21 != null ? (e89) h13Var3.b(obj21) : null;
                e89Var3.getClass();
                long j5 = e89Var3.a;
                Object obj22 = list7.get(1);
                tt3.o0(obj22, bool3);
                e89 e89Var4 = obj22 != null ? (e89) h13Var3.b(obj22) : null;
                e89Var4.getClass();
                return new o69(j5, e89Var4.a);
            case 16:
                obj.getClass();
                return new ax2(((Integer) obj).intValue());
            case 17:
                obj.getClass();
                return new la0(((Float) obj).floatValue());
            case 18:
                obj.getClass();
                List list8 = (List) obj;
                Object obj23 = list8.get(0);
                Integer num = obj23 != null ? (Integer) obj23 : null;
                num.getClass();
                int iIntValue = num.intValue();
                Object obj24 = list8.get(1);
                Integer num2 = obj24 != null ? (Integer) obj24 : null;
                num2.getClass();
                return new q79(or8.a(iIntValue, num2.intValue()));
            case 19:
                obj.getClass();
                List list9 = (List) obj;
                Object obj25 = list9.get(0);
                Boolean bool4 = Boolean.FALSE;
                tt3.o0(obj25, bool4);
                p81 p81Var3 = obj25 != null ? tt3.o0(obj25, Boolean.FALSE) ? new p81(k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u)) : new p81(((Integer) obj25).intValue() << 32) : null;
                p81Var3.getClass();
                long j6 = p81Var3.a;
                Object obj26 = list9.get(1);
                xo7 xo7Var = yo7.z;
                tt3.o0(obj26, bool4);
                dy5 dy5Var = obj26 != null ? (dy5) xo7Var.Y.b(obj26) : null;
                dy5Var.getClass();
                long j7 = dy5Var.a;
                Object obj27 = list9.get(2);
                Float f = obj27 != null ? (Float) obj27 : null;
                f.getClass();
                return new g08(j6, j7, f.floatValue());
            case 20:
                String str3 = obj != null ? (String) obj : null;
                str3.getClass();
                return new gl9(str3);
            case 21:
                obj.getClass();
                return new k39(((Integer) obj).intValue());
            case 22:
                obj.getClass();
                return new n49(((Integer) obj).intValue());
            case 23:
                obj.getClass();
                List list10 = (List) obj;
                ArrayList arrayList = new ArrayList(list10.size());
                int size = list10.size();
                for (int i = 0; i < size; i++) {
                    Object obj28 = list10.get(i);
                    bp bpVar = (tt3.o0(obj28, Boolean.FALSE) || obj28 == null) ? null : (bp) ((h13) yo7.c.Y).b(obj28);
                    bpVar.getClass();
                    arrayList.add(bpVar);
                }
                return arrayList;
            case 24:
                obj.getClass();
                return new dh3(((Integer) obj).intValue());
            case 25:
                obj.getClass();
                return new ww2(((Integer) obj).intValue());
            case 26:
                obj.getClass();
                return new xw2(((Integer) obj).intValue());
            case 27:
                Boolean bool5 = Boolean.FALSE;
                if (tt3.o0(obj, bool5)) {
                    return new e89(hk8.m(0L, Float.NaN));
                }
                obj.getClass();
                List list11 = (List) obj;
                Object obj29 = list11.get(0);
                Float f2 = obj29 != null ? (Float) obj29 : null;
                f2.getClass();
                float fFloatValue = f2.floatValue();
                Object obj30 = list11.get(1);
                xo7 xo7Var2 = yo7.y;
                tt3.o0(obj30, bool5);
                f89 f89Var = obj30 != null ? (f89) xo7Var2.Y.b(obj30) : null;
                f89Var.getClass();
                return new e89(hk8.m(f89Var.a, fFloatValue));
            case 28:
                return tt3.o0(obj, 0) ? new f89(8589934592L) : tt3.o0(obj, 1) ? new f89(4294967296L) : new f89(0L);
            default:
                if (tt3.o0(obj, Boolean.FALSE)) {
                    return new dy5(9205357640488583168L);
                }
                obj.getClass();
                List list12 = (List) obj;
                Object obj31 = list12.get(0);
                Float f3 = obj31 != null ? (Float) obj31 : null;
                f3.getClass();
                float fFloatValue2 = f3.floatValue();
                Object obj32 = list12.get(1);
                (obj32 != null ? (Float) obj32 : null).getClass();
                return new dy5((Float.floatToRawIntBits(fFloatValue2) << 32) | (Float.floatToRawIntBits(r8.floatValue()) & 4294967295L));
        }
    }

    public /* synthetic */ mc7(byte b) {
        this.X = b;
    }
}
