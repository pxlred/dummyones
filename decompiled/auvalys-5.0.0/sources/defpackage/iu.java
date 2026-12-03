package defpackage;

import android.util.Rational;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class iu implements Comparator {
    public final /* synthetic */ byte X;
    public final Object Y;

    public /* synthetic */ iu(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        boolean z;
        boolean z2 = true;
        switch (this.X) {
            case 0:
                int iCompare = ((vv2) this.Y).compare(obj, obj2);
                if (iCompare == 0) {
                    break;
                }
                break;
            case 1:
                int iCompare2 = ((vv2) this.Y).compare(obj, obj2);
                if (iCompare2 == 0) {
                    break;
                }
                break;
            case 2:
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.Y;
                List list = ((bc) obj2).c;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (i81.D0(linkedHashSet, ((fv) it.next()).b)) {
                            z = true;
                        }
                    }
                    z = false;
                } else {
                    z = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                List list2 = ((bc) obj).c;
                if (list2 == null || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (i81.D0(linkedHashSet, ((fv) it2.next()).b)) {
                        }
                    }
                    z2 = false;
                } else {
                    z2 = false;
                }
                break;
            case 3:
                break;
            case 4:
                int iIntValue = ((Number) obj).intValue();
                List list3 = ((wp6) this.Y).b;
                break;
            case 5:
                int iCompare3 = ((sg5) this.Y).compare(obj, obj2);
                if (iCompare3 == 0) {
                    break;
                }
                break;
            case 6:
                int iCompare4 = ((iu) this.Y).compare(obj, obj2);
                if (iCompare4 == 0) {
                    break;
                }
                break;
            case 7:
                int iCompare5 = ((iu) this.Y).compare(obj, obj2);
                if (iCompare5 == 0) {
                    break;
                }
                break;
            case 8:
                int iCompare6 = ((iu) this.Y).compare(obj, obj2);
                if (iCompare6 == 0) {
                    String str = ((qz8) obj).e;
                    if (str == null) {
                        str = "";
                    }
                    String str2 = ((qz8) obj2).e;
                    break;
                }
                break;
            case 9:
                int iCompare7 = ((iu) this.Y).compare(obj, obj2);
                if (iCompare7 == 0) {
                    Integer num = ((qz8) obj).i;
                    if (num == null) {
                        num = num;
                    }
                    Integer num2 = ((qz8) obj2).i;
                    break;
                }
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                int iCompare8 = ((iu) this.Y).compare(obj, obj2);
                if (iCompare8 == 0) {
                    String str3 = ((qz8) obj).g;
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str4 = ((qz8) obj2).g;
                    break;
                }
                break;
            case DictionaryEntry.READING /* 11 */:
                int iCompare9 = ((iu) this.Y).compare(obj, obj2);
                if (iCompare9 == 0) {
                    String str5 = ((qz8) obj).h;
                    if (str5 == null) {
                        str5 = "";
                    }
                    String str6 = ((qz8) obj2).h;
                    break;
                }
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                int iCompare10 = ((sg5) this.Y).compare(obj, obj2);
                if (iCompare10 == 0) {
                    break;
                }
                break;
            case 13:
                int iCompare11 = ((sg5) this.Y).compare(obj, obj2);
                if (iCompare11 == 0) {
                    break;
                }
                break;
            case 14:
                int iCompare12 = ((sg5) this.Y).compare(obj, obj2);
                if (iCompare12 == 0) {
                    break;
                }
                break;
            case 15:
                int iCompare13 = ((sg5) this.Y).compare(obj, obj2);
                if (iCompare13 == 0) {
                    break;
                }
                break;
            case 16:
                Rational rational = (Rational) obj2;
                Rational rational2 = (Rational) this.Y;
                float fFloatValue = ((Rational) obj).floatValue();
                float fFloatValue2 = rational2.floatValue();
                float f = fFloatValue > fFloatValue2 ? fFloatValue2 / fFloatValue : fFloatValue / fFloatValue2;
                float fFloatValue3 = rational.floatValue();
                float fFloatValue4 = rational2.floatValue();
                break;
            case 17:
                long jLongValue = ((Number) obj).longValue();
                cq5 cq5Var = (cq5) this.Y;
                break;
            case 18:
                int iCompare14 = ((Comparator) this.Y).compare(obj, obj2);
                if (iCompare14 == 0) {
                    p74 p74Var = ((qw7) obj).c;
                    p74 p74Var2 = ((qw7) obj2).c;
                    if (p74Var.x() != p74Var2.x()) {
                        break;
                    } else {
                        break;
                    }
                }
                break;
            case 19:
                int iCompare15 = ((iu) this.Y).compare(obj, obj2);
                if (iCompare15 == 0) {
                    break;
                }
                break;
            case 20:
                int iCompare16 = ((sp7) this.Y).compare(obj, obj2);
                if (iCompare16 == 0) {
                    break;
                }
                break;
            case 21:
                h13 h13Var = (h13) this.Y;
                Long l = (Long) h13Var.b((xb8) obj);
                if (l == null) {
                    l = l;
                }
                Long l2 = (Long) h13Var.b((xb8) obj2);
                break;
            case 22:
                ArrayList arrayList = ((sn8) this.Y).l0;
                Iterator it3 = ((qn8) obj).m.iterator();
                if (it3.hasNext()) {
                    Integer numValueOf = Integer.valueOf(arrayList.indexOf((ir0) it3.next()));
                    while (it3.hasNext()) {
                        Integer numValueOf2 = Integer.valueOf(arrayList.indexOf((ir0) it3.next()));
                        if (numValueOf.compareTo(numValueOf2) > 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                    Iterator it4 = ((qn8) obj2).m.iterator();
                    if (it4.hasNext()) {
                        Integer numValueOf3 = Integer.valueOf(arrayList.indexOf((ir0) it4.next()));
                        while (it4.hasNext()) {
                            Integer numValueOf4 = Integer.valueOf(arrayList.indexOf((ir0) it4.next()));
                            if (numValueOf3.compareTo(numValueOf4) > 0) {
                                numValueOf3 = numValueOf4;
                            }
                        }
                        break;
                    }
                }
                ju1.p();
                break;
            case 23:
                int iCompare17 = ((sp7) this.Y).compare(obj, obj2);
                if (iCompare17 == 0) {
                    break;
                }
                break;
            case 24:
                int iCompare18 = ((sp7) this.Y).compare(obj, obj2);
                if (iCompare18 == 0) {
                    break;
                }
                break;
            case 25:
                yz8 yz8Var = (yz8) this.Y;
                break;
            case 26:
                HashMap map = (HashMap) this.Y;
                break;
            case 27:
                int iCompare19 = ((sp7) this.Y).compare(obj, obj2);
                if (iCompare19 == 0) {
                    break;
                }
                break;
            case 28:
                int iCompare20 = ((l19) this.Y).compare(obj, obj2);
                if (iCompare20 == 0) {
                    break;
                }
                break;
            default:
                int iCompare21 = ((iu) this.Y).compare(obj, obj2);
                if (iCompare21 == 0) {
                    break;
                }
                break;
        }
        return eh9.d0(((j19) obj).a, ((j19) obj2).a);
    }
}
