package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class i07 implements v13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ i07(byte b) {
        this.X = b;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x01da  */
    @Override // defpackage.v13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                k07.a(o42.t0(1), (lf1) obj);
                return dj9Var;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                vw6 vw6Var = (vw6) obj2;
                vw6Var.getClass();
                return iIntValue + ":" + vw6Var.a;
            case 2:
                return rw.f0(1.0f, 420.0f, null, 4);
            case 3:
                return (Float) ((b17) obj2).a.e();
            case 4:
                ((Integer) obj).getClass();
                n27 n27Var = (n27) obj2;
                n27Var.getClass();
                return n27Var.getKey();
            case 5:
                int iIntValue2 = ((Integer) obj).intValue();
                fc5 fc5Var = (fc5) obj2;
                fc5Var.getClass();
                return "s" + iIntValue2 + ":" + fc5Var.a;
            case 6:
                o81 o81Var = (o81) obj2;
                ((p57) obj).getClass();
                o81Var.getClass();
                return o81Var.c();
            case 7:
                p57 p57Var = (p57) obj;
                o81 o81Var2 = (o81) obj2;
                p57Var.getClass();
                o81Var2.getClass();
                return o81Var2 instanceof l57 ? ((l57) o81Var2).d(p57Var) : o81Var2.b().d(p57Var);
            case 8:
                p57 p57Var2 = (p57) obj;
                o81 o81Var3 = (o81) obj2;
                p57Var2.getClass();
                o81Var3.getClass();
                return o81Var3 instanceof l57 ? ((l57) o81Var3).d(p57Var2) : o81Var3.b().d(p57Var2);
            case 9:
                um umVar = (um) obj2;
                ((mn7) obj).getClass();
                umVar.getClass();
                return (Float) umVar.e();
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((Integer) obj2).getClass();
                ah.n(o42.t0(1), (lf1) obj);
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                ((Integer) obj2).getClass();
                am7.b(o42.t0(1), (lf1) obj);
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((Integer) obj2).getClass();
                am7.h(o42.t0(1), (lf1) obj);
                return dj9Var;
            case 13:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 14:
                on7 on7Var = (on7) obj2;
                tq5 tq5Var = on7Var.Y;
                Map map = on7Var.X;
                Object[] objArr = tq5Var.b;
                Object[] objArr2 = tq5Var.c;
                long[] jArr = tq5Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    int i4 = (i << 3) + i3;
                                    map.put(objArr[i4], ((qn7) objArr2[i4]).d());
                                }
                                j >>= 8;
                            }
                            if (i2 == 8) {
                                if (i != length) {
                                    i++;
                                }
                            }
                        }
                    }
                }
                Collection collectionValues = map.values();
                collectionValues.getClass();
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    if (((Map) it.next()).isEmpty()) {
                        it.remove();
                    }
                }
                if (map.isEmpty()) {
                    return null;
                }
                return map;
            case 15:
                return obj2;
            case 16:
                cp cpVar = (cp) obj2;
                return r55.x(cpVar.Y, yo7.a(cpVar.X, yo7.b, (mn7) obj));
            case 17:
                mn7 mn7Var = (mn7) obj;
                h79 h79Var = (h79) obj2;
                ke8 ke8Var = h79Var.a;
                ya4 ya4Var = yo7.j;
                return r55.x(yo7.a(ke8Var, ya4Var, mn7Var), yo7.a(h79Var.b, ya4Var, mn7Var), yo7.a(h79Var.c, ya4Var, mn7Var), yo7.a(h79Var.d, ya4Var, mn7Var));
            case 18:
                return Integer.valueOf(((l49) obj2).a);
            case 19:
                m69 m69Var = (m69) obj2;
                return r55.x(Float.valueOf(m69Var.a), Float.valueOf(m69Var.b));
            case 20:
                mn7 mn7Var2 = (mn7) obj;
                o69 o69Var = (o69) obj2;
                e89 e89Var = new e89(o69Var.a);
                xo7 xo7Var = yo7.x;
                return r55.x(yo7.a(e89Var, xo7Var, mn7Var2), yo7.a(new e89(o69Var.b), xo7Var, mn7Var2));
            case 21:
                return ((gl9) obj2).a;
            case 22:
                return Integer.valueOf(((ax2) obj2).X);
            case 23:
                mn7 mn7Var3 = (mn7) obj;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i5 = 0; i5 < size; i5++) {
                    arrayList.add(yo7.a((bp) list.get(i5), yo7.c, mn7Var3));
                }
                return arrayList;
            case 24:
                return Float.valueOf(((la0) obj2).a);
            case 25:
                q79 q79Var = (q79) obj2;
                return r55.x(Integer.valueOf((int) (q79Var.a >> 32)), Integer.valueOf((int) (q79Var.a & 4294967295L)));
            case 26:
                mn7 mn7Var4 = (mn7) obj;
                g08 g08Var = (g08) obj2;
                return r55.x(yo7.a(new p81(g08Var.a), yo7.r, mn7Var4), yo7.a(new dy5(g08Var.b), yo7.z, mn7Var4), Float.valueOf(g08Var.c));
            case 27:
                return Integer.valueOf(((k39) obj2).a);
            case 28:
                return Integer.valueOf(((n49) obj2).a);
            default:
                return Integer.valueOf(((dh3) obj2).a);
        }
    }

    public /* synthetic */ i07(int i, byte b) {
        this.X = b;
    }
}
