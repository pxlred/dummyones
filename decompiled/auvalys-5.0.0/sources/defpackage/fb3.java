package defpackage;

import android.util.Log;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fb3 {
    public static final fb3 a = new fb3();
    public static final sj8 b;
    public static final sj8 c;
    public static final or5 d;
    public static yi8 e;
    public static final g5a f;
    public static final Map g;
    public static final List h;

    static {
        sj8 sj8VarK = k75.k(ya3.a);
        b = sj8VarK;
        c = sj8VarK;
        d = new or5();
        f = new g5a("en", "US");
        DayOfWeek dayOfWeek = DayOfWeek.MONDAY;
        g76 g76Var = new g76("monday", dayOfWeek);
        DayOfWeek dayOfWeek2 = DayOfWeek.TUESDAY;
        g76 g76Var2 = new g76("tuesday", dayOfWeek2);
        DayOfWeek dayOfWeek3 = DayOfWeek.WEDNESDAY;
        g76 g76Var3 = new g76("wednesday", dayOfWeek3);
        DayOfWeek dayOfWeek4 = DayOfWeek.THURSDAY;
        g76 g76Var4 = new g76("thursday", dayOfWeek4);
        DayOfWeek dayOfWeek5 = DayOfWeek.FRIDAY;
        g76 g76Var5 = new g76("friday", dayOfWeek5);
        DayOfWeek dayOfWeek6 = DayOfWeek.SATURDAY;
        g76 g76Var6 = new g76("saturday", dayOfWeek6);
        DayOfWeek dayOfWeek7 = DayOfWeek.SUNDAY;
        g = q65.i0(g76Var, g76Var2, g76Var3, g76Var4, g76Var5, g76Var6, new g76("sunday", dayOfWeek7), new g76("senin", dayOfWeek), new g76("selasa", dayOfWeek2), new g76("rabu", dayOfWeek3), new g76("kamis", dayOfWeek4), new g76("jumat", dayOfWeek5), new g76("sabtu", dayOfWeek6), new g76("minggu", dayOfWeek7));
        h = r55.Z(r55.Z("jan", "january", "januari"), r55.Z("feb", "february", "februari"), r55.Z("mar", "march", "maret"), r55.Z("apr", "april"), r55.Z("may", "mei"), r55.Z("jun", "june", "juni"), r55.Z("jul", "july", "juli"), r55.Z("aug", "august", "agu", "agustus", "agt"), r55.Z("sep", "sept", "september"), r55.Z("oct", "october", "okt", "oktober"), r55.Z("nov", "november"), r55.Z("dec", "december", "des", "desember"));
    }

    public static Integer b(String str) {
        Iterator it = h.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (((List) it.next()).contains(rp8.G0(str, '.'))) {
                break;
            }
            i++;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (i < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return Integer.valueOf(numValueOf.intValue() + 1);
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't wrap try/catch for region: R(7:(1:91)(1:92)|239|93|97|(1:99)|100|(2:(1:106)|107)) */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x05f6, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x05f7, code lost:
    
        r0 = new defpackage.tg7(r0);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Path cross not found for [B:102:0x0607, B:87:0x05d5], limit reached: 261 */
    /* JADX WARN: Path cross not found for [B:102:0x0607, B:90:0x05de], limit reached: 261 */
    /* JADX WARN: Path cross not found for [B:59:0x0518, B:66:0x053b], limit reached: 261 */
    /* JADX WARN: Path cross not found for [B:66:0x053b, B:59:0x0518], limit reached: 261 */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x067d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0727  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x077d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x08d2  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x08d5  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0916  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0941  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0975  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0a37  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0a3c  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0a70  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0c65  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0cae A[Catch: all -> 0x014f, TryCatch #2 {all -> 0x014f, blocks: (B:214:0x0c9e, B:216:0x0cae, B:219:0x0cba, B:218:0x0cb7, B:14:0x0113), top: B:243:0x0113 }] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0cb7 A[Catch: all -> 0x014f, TryCatch #2 {all -> 0x014f, blocks: (B:214:0x0c9e, B:216:0x0cae, B:219:0x0cba, B:218:0x0cb7, B:14:0x0113), top: B:243:0x0113 }] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0d75  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0d7a  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0df2  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0673 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:270:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0602  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:139:0x0727 -> B:140:0x073b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:226:0x0d7a -> B:227:0x0d8c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:235:0x0df2 -> B:142:0x0777). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(bq bqVar, boolean z, fk1 fk1Var) {
        db3 db3Var;
        long j;
        int i;
        ZoneId zoneIdSystemDefault;
        LocalDate localDateNow;
        long jLongValue;
        long jLongValue2;
        long jMax;
        LinkedHashMap linkedHashMap;
        long jCurrentTimeMillis;
        Object objB0;
        Object obj;
        bq bqVar2;
        boolean z2;
        long j2;
        long j3;
        int i2;
        gb3 gb3Var;
        Object obj2;
        bq bqVar3;
        int i3;
        boolean z3;
        ZoneId zoneId;
        int i4;
        LocalDate localDate;
        db3 db3Var2;
        LinkedHashMap linkedHashMap2;
        long j4;
        long j5;
        long j6;
        long j7;
        bq bqVar4;
        String str;
        int i5;
        Object obj3;
        int i6;
        long j8;
        long j9;
        long j10;
        boolean z4;
        long j11;
        Object objC0;
        Object obj4;
        long j12;
        ZoneId zoneId2;
        LocalDate localDate2;
        long j13;
        long j14;
        ArrayList arrayList;
        long j15;
        int size;
        int size2;
        long j16;
        int i7;
        long j17;
        int i8;
        long jLongValue3;
        long j18;
        f6 f6VarC;
        Object obj5;
        int i9;
        boolean z5;
        int i10;
        long j19;
        long j20;
        long j21;
        int i11;
        int i12;
        db3 db3Var3;
        Iterator it;
        long j22;
        DayOfWeek dayOfWeek;
        int i13;
        List listR0;
        int i14;
        Integer numValueOf;
        Integer numO;
        Integer num;
        Long lValueOf;
        int iIntValue;
        Object tg7Var;
        LocalDate localDateMinusYears;
        long j23;
        long j24;
        long j25;
        long j26;
        int i15;
        int i16;
        boolean z6;
        long j27;
        long j28;
        long j29;
        long j30;
        LocalDate localDateOfEpochDay;
        List list;
        int i17;
        Iterator it2;
        f6 f6Var;
        Object obj6;
        int i18;
        byte b2;
        bq bqVar5;
        long j31;
        long j32;
        int i19;
        int i20;
        long j33;
        int i21;
        int i22;
        boolean z7;
        long j34;
        long j35;
        long j36;
        long j37;
        long j38;
        List list2;
        ZoneId zoneId3;
        f6 f6Var2;
        Object obj7;
        db3 db3Var4;
        Map map;
        Iterator it3;
        byte b3;
        long j39;
        int i23;
        Map map2;
        Iterator it4;
        ZoneId zoneId4;
        Object obj8;
        long j40;
        int i24;
        long j41;
        bq bqVar6;
        Map map3;
        LocalDate localDate3;
        int i25;
        LinkedHashMap linkedHashMap3;
        int i26;
        boolean z8;
        long j42;
        long j43;
        long j44;
        int i27;
        long j45;
        int i28;
        int i29;
        long j46;
        long j47;
        long j48;
        int i30;
        long j49;
        long j50;
        int i31;
        long j51;
        long j52;
        long j53;
        long j54;
        long j55;
        boolean z9;
        List list3;
        String str2;
        Iterator it5;
        Map map4;
        ZoneId zoneId5;
        bq bqVar7;
        mr5 mr5Var;
        Object obj9;
        db3 db3Var5;
        int i32;
        Iterator it6;
        f6 f6Var3;
        mr5 mr5Var2;
        List list4;
        Object obj10;
        int i33;
        long j56;
        long j57;
        long j58;
        long j59;
        long j60;
        int i34;
        long j61;
        long j62;
        Map map5;
        Map map6;
        Iterator it7;
        ZoneId zoneId6;
        bq bqVar8;
        Object obj11;
        int i35;
        int i36;
        boolean z10;
        long j63;
        long j64;
        String str3;
        int i37;
        long j65;
        int i38;
        long j66;
        Iterator it8;
        long j67;
        long j68;
        long j69;
        long j70;
        Iterator it9;
        long j71;
        long j72;
        Map map7;
        int i39;
        long j73;
        long j74;
        int i40;
        db3 db3Var6;
        int i41;
        Iterator it10;
        LinkedHashMap linkedHashMap4;
        int size3;
        int i42;
        int i43;
        Object objV;
        Throwable th;
        long j75;
        long j76;
        long j77;
        long j78;
        long j79;
        int i44;
        int i45;
        long j80;
        int i46;
        int i47;
        Object objV2;
        Object obj12;
        Iterator it11;
        int i48;
        int i49;
        Object objV3;
        int i50;
        int iMin;
        Object obj13 = jm1.X;
        if (fk1Var instanceof db3) {
            db3Var = (db3) fk1Var;
            int i51 = db3Var.Q0;
            if ((i51 & Integer.MIN_VALUE) != 0) {
                db3Var.Q0 = i51 - Integer.MIN_VALUE;
            } else {
                db3Var = new db3(this, fk1Var);
            }
        }
        Object objV4 = db3Var.O0;
        switch (db3Var.Q0) {
            case 0:
                j = 1;
                i = 0;
                x32.R(objV4);
                aj0 aj0Var = bqVar.e;
                zoneIdSystemDefault = ZoneId.systemDefault();
                localDateNow = LocalDate.now(zoneIdSystemDefault);
                jLongValue = ((Number) aj0Var.T0(i2a.d)).longValue();
                jLongValue2 = ((Number) aj0Var.T0(vh5.e)).longValue();
                jMax = (z || jLongValue2 < 0) ? Long.MIN_VALUE : Math.max(jLongValue2 - 3, jLongValue + 1);
                linkedHashMap = new LinkedHashMap();
                jCurrentTimeMillis = System.currentTimeMillis();
                aj0 aj0Var2 = bqVar.f;
                g5a g5aVar = f;
                db3Var.h0 = bqVar;
                db3Var.i0 = zoneIdSystemDefault;
                db3Var.j0 = localDateNow;
                db3Var.k0 = linkedHashMap;
                db3Var.w0 = z;
                db3Var.x0 = jLongValue;
                db3Var.y0 = jLongValue2;
                db3Var.z0 = jMax;
                db3Var.A0 = jCurrentTimeMillis;
                db3Var.Q0 = 1;
                objB0 = aj0Var2.B0(g5aVar, db3Var);
                obj = obj13;
                if (objB0 == obj) {
                    return obj;
                }
                bqVar2 = bqVar;
                z2 = z;
                j2 = jCurrentTimeMillis;
                j3 = Long.MAX_VALUE;
                i2 = 1;
                gb3Var = (gb3) objB0;
                obj2 = obj;
                bqVar3 = bqVar2;
                i3 = i;
                z3 = z2;
                zoneId = zoneIdSystemDefault;
                i4 = i3;
                localDate = localDateNow;
                long j81 = jMax;
                db3Var2 = db3Var;
                linkedHashMap2 = linkedHashMap;
                j4 = jLongValue2;
                j5 = jLongValue;
                j6 = j81;
                arrayList = gb3Var.a;
                j15 = j6;
                size = arrayList.size();
                size2 = i4;
                j16 = j4;
                i7 = i;
                while (true) {
                    if (i7 >= size) {
                        int i52 = i7 + 1;
                        nb3 nb3Var = (nb3) arrayList.get(i7);
                        String str4 = nb3Var.a;
                        localDate.getClass();
                        String lowerCase = rp8.D0(str4).toString().toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        ArrayList arrayList2 = arrayList;
                        String strL = zp8.L(lowerCase, ",", " ");
                        Pattern patternCompile = Pattern.compile("\\s+");
                        patternCompile.getClass();
                        String strReplaceAll = patternCompile.matcher(strL).replaceAll(" ");
                        strReplaceAll.getClass();
                        switch (strReplaceAll.hashCode()) {
                            case -1621979774:
                                if (strReplaceAll.equals("yesterday")) {
                                    j17 = j5;
                                    j23 = 1;
                                    i13 = size;
                                    lValueOf = Long.valueOf(localDate.minusDays(j23).toEpochDay());
                                    break;
                                }
                                dayOfWeek = (DayOfWeek) g.get(strReplaceAll);
                                j17 = j5;
                                if (dayOfWeek != null) {
                                    long j82 = j;
                                    while (j82 < 8) {
                                        LocalDate localDateMinusDays = localDate.minusDays(j82);
                                        i13 = size;
                                        if (localDateMinusDays.getDayOfWeek() == dayOfWeek) {
                                            lValueOf = Long.valueOf(localDateMinusDays.toEpochDay());
                                            break;
                                        } else {
                                            j82 += j;
                                            size = i13;
                                        }
                                    }
                                }
                                i13 = size;
                                char[] cArr = new char[1];
                                cArr[i] = ' ';
                                listR0 = rp8.r0(strReplaceAll, cArr);
                                if (listR0.size() >= 2) {
                                    int i53 = i;
                                    if (zp8.P((String) listR0.get(i53)) != null) {
                                        Integer numValueOf2 = Integer.valueOf(Integer.parseInt((String) listR0.get(i53)));
                                        Integer numB = b((String) listR0.get(1));
                                        String str5 = (String) i81.M0(2, listR0);
                                        numO = str5 != null ? zp8.O(10, str5) : null;
                                        num = numB;
                                        numValueOf = numValueOf2;
                                        if (num != null && 1 <= (iIntValue = numValueOf.intValue()) && iIntValue < 32) {
                                            tg7Var = LocalDate.of(numO == null ? numO.intValue() : localDate.getYear(), num.intValue(), numValueOf.intValue());
                                            if (tg7Var instanceof tg7) {
                                                tg7Var = null;
                                            }
                                            localDateMinusYears = (LocalDate) tg7Var;
                                            if (localDateMinusYears != null) {
                                                if (numO == null && localDateMinusYears.isAfter(localDate)) {
                                                    localDateMinusYears = localDateMinusYears.minusYears(j);
                                                }
                                                lValueOf = Long.valueOf(localDateMinusYears.toEpochDay());
                                                break;
                                            }
                                        }
                                        lValueOf = null;
                                        break;
                                    } else {
                                        i14 = 2;
                                    }
                                } else {
                                    i14 = 2;
                                }
                                if (listR0.size() >= i14 && zp8.P((String) listR0.get(1)) != null) {
                                    Integer numB2 = b((String) listR0.get(0));
                                    numValueOf = Integer.valueOf(Integer.parseInt((String) listR0.get(1)));
                                    String str6 = (String) i81.M0(2, listR0);
                                    numO = str6 == null ? zp8.O(10, str6) : null;
                                    num = numB2;
                                    if (num != null) {
                                        tg7Var = LocalDate.of(numO == null ? numO.intValue() : localDate.getYear(), num.intValue(), numValueOf.intValue());
                                        if (tg7Var instanceof tg7) {
                                        }
                                        localDateMinusYears = (LocalDate) tg7Var;
                                        if (localDateMinusYears != null) {
                                        }
                                    }
                                }
                                lValueOf = null;
                                break;
                            case -826143255:
                                if (strReplaceAll.equals("kemarin")) {
                                    j17 = j5;
                                    j23 = j;
                                    i13 = size;
                                    lValueOf = Long.valueOf(localDate.minusDays(j23).toEpochDay());
                                    break;
                                }
                                dayOfWeek = (DayOfWeek) g.get(strReplaceAll);
                                j17 = j5;
                                if (dayOfWeek != null) {
                                }
                                i13 = size;
                                char[] cArr2 = new char[1];
                                cArr2[i] = ' ';
                                listR0 = rp8.r0(strReplaceAll, cArr2);
                                if (listR0.size() >= 2) {
                                }
                                if (listR0.size() >= i14) {
                                    Integer numB22 = b((String) listR0.get(0));
                                    numValueOf = Integer.valueOf(Integer.parseInt((String) listR0.get(1)));
                                    String str62 = (String) i81.M0(2, listR0);
                                    numO = str62 == null ? zp8.O(10, str62) : null;
                                    num = numB22;
                                    if (num != null) {
                                    }
                                    break;
                                }
                                lValueOf = null;
                                break;
                            case 110534465:
                                if (!strReplaceAll.equals("today")) {
                                    dayOfWeek = (DayOfWeek) g.get(strReplaceAll);
                                    j17 = j5;
                                    if (dayOfWeek != null) {
                                    }
                                    i13 = size;
                                    char[] cArr22 = new char[1];
                                    cArr22[i] = ' ';
                                    listR0 = rp8.r0(strReplaceAll, cArr22);
                                    if (listR0.size() >= 2) {
                                    }
                                    if (listR0.size() >= i14) {
                                    }
                                    lValueOf = null;
                                    break;
                                } else {
                                    lValueOf = Long.valueOf(localDate.toEpochDay());
                                    i13 = size;
                                    j17 = j5;
                                    break;
                                }
                                break;
                            case 118942900:
                                if (!strReplaceAll.equals("hari ini")) {
                                }
                                break;
                        }
                        if (lValueOf != null) {
                            jLongValue3 = lValueOf.longValue();
                            if (jLongValue3 > j3) {
                                continue;
                            } else if (jLongValue3 < j15) {
                                i8 = 1;
                            } else {
                                Long l = new Long(jLongValue3);
                                Object arrayList3 = linkedHashMap2.get(l);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    linkedHashMap2.put(l, arrayList3);
                                }
                                n81.v0((Collection) arrayList3, nb3Var.b);
                                size2 += nb3Var.b.size();
                                j3 = jLongValue3;
                            }
                        }
                        i7 = i52;
                        arrayList = arrayList2;
                        j5 = j17;
                        size = i13;
                        j = 1;
                        i = 0;
                    } else {
                        j17 = j5;
                        i8 = i3;
                        jLongValue3 = j3;
                    }
                }
                String str7 = gb3Var.b;
                if (i8 != 0 && str7 != null && i2 < 40 && size2 < 2000 && System.currentTimeMillis() - j2 <= 60000) {
                    db3Var2.h0 = bqVar3;
                    db3Var2.i0 = zoneId;
                    db3Var2.j0 = localDate;
                    db3Var2.k0 = linkedHashMap2;
                    db3Var2.l0 = str7;
                    db3Var2.w0 = z3;
                    long j83 = j17;
                    db3Var2.x0 = j83;
                    z4 = z3;
                    db3Var2.y0 = j16;
                    db3Var2.z0 = j15;
                    long j84 = j2;
                    db3Var2.A0 = j84;
                    db3Var2.I0 = i2;
                    db3Var2.J0 = size2;
                    db3Var2.B0 = jLongValue3;
                    db3Var2.K0 = i8;
                    db3Var2.Q0 = 2;
                    Object obj14 = obj2;
                    if (s38.z0(400L, db3Var2) == obj14) {
                        return obj14;
                    }
                    i5 = i8;
                    obj3 = obj14;
                    str = str7;
                    i6 = size2;
                    j10 = j83;
                    bqVar4 = bqVar3;
                    j7 = j84;
                    j8 = j15;
                    j11 = jLongValue3;
                    j9 = j16;
                    aj0 aj0Var3 = bqVar4.f;
                    g5a g5aVar2 = f;
                    db3Var2.h0 = bqVar4;
                    db3Var2.i0 = zoneId;
                    db3Var2.j0 = localDate;
                    db3Var2.k0 = linkedHashMap2;
                    LinkedHashMap linkedHashMap5 = linkedHashMap2;
                    db3Var2.l0 = null;
                    db3Var2.w0 = z4;
                    db3Var2.x0 = j10;
                    db3Var2.y0 = j9;
                    db3Var2.z0 = j8;
                    db3Var2.A0 = j7;
                    db3Var2.I0 = i2;
                    int i54 = i6;
                    db3Var2.J0 = i54;
                    bq bqVar9 = bqVar4;
                    long j85 = j8;
                    db3Var2.B0 = j11;
                    int i55 = i5;
                    db3Var2.K0 = i55;
                    db3Var2.Q0 = 3;
                    objC0 = aj0Var3.C0(str, g5aVar2, db3Var2);
                    obj4 = obj3;
                    if (objC0 != obj4) {
                        j12 = j9;
                        zoneId2 = zoneId;
                        bqVar3 = bqVar9;
                        localDate2 = localDate;
                        j13 = j10;
                        j6 = j85;
                        objV4 = objC0;
                        i4 = i54;
                        linkedHashMap2 = linkedHashMap5;
                        j14 = j11;
                        i3 = i55;
                        gb3Var = (gb3) objV4;
                        i2++;
                        obj2 = obj4;
                        z3 = z4;
                        j2 = j7;
                        j4 = j12;
                        j5 = j13;
                        localDate = localDate2;
                        zoneId = zoneId2;
                        j3 = j14;
                        j = 1;
                        i = 0;
                        arrayList = gb3Var.a;
                        j15 = j6;
                        size = arrayList.size();
                        size2 = i4;
                        j16 = j4;
                        i7 = i;
                        while (true) {
                            if (i7 >= size) {
                            }
                            i7 = i52;
                            arrayList = arrayList2;
                            j5 = j17;
                            size = i13;
                            j = 1;
                            i = 0;
                        }
                        String str72 = gb3Var.b;
                        if (i8 != 0) {
                        }
                        long j86 = j2;
                        boolean z11 = z3;
                        Object obj15 = obj2;
                        j18 = j17;
                        f6VarC = bqVar3.a().C();
                        Iterator it12 = linkedHashMap2.entrySet().iterator();
                        obj5 = obj15;
                        i9 = i2;
                        z5 = z11;
                        i10 = size2;
                        j19 = jLongValue3;
                        j20 = j86;
                        j21 = j16;
                        i11 = 0;
                        i12 = i8;
                        db3Var3 = db3Var2;
                        it = it12;
                        j22 = j15;
                        while (it.hasNext()) {
                        }
                        return new Integer(i11);
                    }
                    return obj4;
                }
                long j862 = j2;
                boolean z112 = z3;
                Object obj152 = obj2;
                j18 = j17;
                f6VarC = bqVar3.a().C();
                Iterator it122 = linkedHashMap2.entrySet().iterator();
                obj5 = obj152;
                i9 = i2;
                z5 = z112;
                i10 = size2;
                j19 = jLongValue3;
                j20 = j862;
                j21 = j16;
                i11 = 0;
                i12 = i8;
                db3Var3 = db3Var2;
                it = it122;
                j22 = j15;
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    long j87 = j20;
                    long jLongValue4 = ((Number) entry.getKey()).longValue();
                    list = (List) entry.getValue();
                    if (jLongValue4 > j18) {
                        localDateOfEpochDay = LocalDate.ofEpochDay(jLongValue4);
                        long j88 = j22;
                        long epochMilli = localDateOfEpochDay.atStartOfDay(zoneId).toInstant().toEpochMilli();
                        int i56 = i10;
                        long epochMilli2 = localDateOfEpochDay.plusDays(1L).atStartOfDay(zoneId).toInstant().toEpochMilli();
                        db3Var3.h0 = bqVar3;
                        db3Var3.i0 = zoneId;
                        db3Var3.j0 = null;
                        db3Var3.k0 = null;
                        db3Var3.l0 = f6VarC;
                        db3Var3.m0 = it;
                        db3Var3.n0 = list;
                        db3Var3.o0 = localDateOfEpochDay;
                        db3Var3.p0 = null;
                        db3Var3.q0 = null;
                        db3Var3.r0 = null;
                        db3Var3.s0 = null;
                        db3Var3.t0 = null;
                        db3Var3.u0 = null;
                        db3Var3.w0 = z5;
                        db3Var3.x0 = j18;
                        db3Var3.y0 = j21;
                        Iterator it13 = it;
                        db3Var3.z0 = j88;
                        db3Var3.A0 = j87;
                        db3Var3.I0 = i9;
                        db3Var3.J0 = i56;
                        long j89 = j19;
                        db3Var3.B0 = j89;
                        int i57 = i12;
                        db3Var3.K0 = i57;
                        int i58 = i11;
                        db3Var3.L0 = i58;
                        long j90 = j21;
                        db3Var3.C0 = jLongValue4;
                        db3Var3.D0 = epochMilli;
                        db3Var3.E0 = epochMilli2;
                        db3Var3.Q0 = 4;
                        f6 f6Var4 = f6VarC;
                        b2 = 0;
                        objV4 = sd0.V(db3Var3, new x5((byte) 0, epochMilli - 43200000, epochMilli2 + 43200000), f6VarC.a, true, false);
                        obj6 = obj5;
                        if (objV4 == obj6) {
                            return obj6;
                        }
                        j25 = jLongValue4;
                        j27 = epochMilli2;
                        i16 = i9;
                        z6 = z5;
                        i15 = i56;
                        j30 = j90;
                        i17 = i57;
                        f6Var = f6Var4;
                        j28 = j87;
                        j29 = j88;
                        j26 = j89;
                        j24 = epochMilli;
                        i18 = i58;
                        it2 = it13;
                        Object obj16 = obj6;
                        Map mapQ = m52.q(new cb3((Iterable) objV4, b2));
                        db3Var3.h0 = bqVar3;
                        db3Var3.i0 = zoneId;
                        db3Var3.j0 = null;
                        db3Var3.k0 = null;
                        db3Var3.l0 = f6Var;
                        db3Var3.m0 = it2;
                        db3Var3.n0 = list;
                        db3Var3.o0 = localDateOfEpochDay;
                        db3Var3.p0 = mapQ;
                        boolean z12 = z6;
                        db3Var3.w0 = z12;
                        db3Var3.x0 = j18;
                        db3Var3.y0 = j30;
                        Iterator it14 = it2;
                        long j91 = j29;
                        db3Var3.z0 = j91;
                        long j92 = j28;
                        db3Var3.A0 = j92;
                        int i59 = i16;
                        db3Var3.I0 = i59;
                        int i60 = i15;
                        db3Var3.J0 = i60;
                        long j93 = j26;
                        db3Var3.B0 = j93;
                        db3Var3.K0 = i17;
                        db3Var3.L0 = i18;
                        long j94 = j25;
                        db3Var3.C0 = j94;
                        long j95 = j24;
                        db3Var3.D0 = j95;
                        long j96 = j27;
                        db3Var3.E0 = j96;
                        db3Var3.Q0 = 5;
                        b3 = 1;
                        objV = sd0.V(db3Var3, new x5((byte) 1, j94, j94), f6Var.a, true, false);
                        obj13 = obj16;
                        if (objV != obj13) {
                            return obj13;
                        }
                        it3 = it14;
                        j38 = j18;
                        i19 = i18;
                        bqVar5 = bqVar3;
                        i20 = i17;
                        zoneId3 = zoneId;
                        j36 = j91;
                        z7 = z12;
                        j32 = j94;
                        j35 = j92;
                        i22 = i59;
                        j33 = j93;
                        j31 = j95;
                        f6Var2 = f6Var;
                        obj7 = objV;
                        j37 = j30;
                        list2 = list;
                        j34 = j96;
                        map = mapQ;
                        db3Var4 = db3Var3;
                        i21 = i60;
                        List list5 = list2;
                        Map mapQ2 = m52.q(new cb3((Iterable) obj7, b3));
                        ArrayList arrayList4 = new ArrayList();
                        it10 = list5.iterator();
                        while (it10.hasNext()) {
                            Iterator it15 = it10;
                            Object next = it15.next();
                            Object obj17 = obj13;
                            if (!xk1.c(((oc9) next).a)) {
                                arrayList4.add(next);
                            }
                            it10 = it15;
                            obj13 = obj17;
                        }
                        obj5 = obj13;
                        linkedHashMap4 = new LinkedHashMap();
                        size3 = arrayList4.size();
                        j41 = j34;
                        i42 = 0;
                        while (i42 < size3) {
                            Object obj18 = arrayList4.get(i42);
                            int i61 = i42 + 1;
                            ArrayList arrayList5 = arrayList4;
                            String str8 = ((oc9) obj18).a;
                            Object obj19 = linkedHashMap4.get(str8);
                            if (obj19 == null) {
                                i43 = i61;
                                ArrayList arrayList6 = new ArrayList();
                                linkedHashMap4.put(str8, arrayList6);
                                obj19 = arrayList6;
                            } else {
                                i43 = i61;
                            }
                            ((List) obj19).add(obj18);
                            arrayList4 = arrayList5;
                            i42 = i43;
                        }
                        if (linkedHashMap4.isEmpty()) {
                            Collection collectionValues = linkedHashMap4.values();
                            ArrayList arrayList7 = new ArrayList(j81.r0(collectionValues, 10));
                            Iterator it16 = collectionValues.iterator();
                            while (it16.hasNext()) {
                                arrayList7.add((oc9) i81.J0((List) it16.next()));
                            }
                            bqVar6 = bqVar5;
                            db3Var4.h0 = bqVar6;
                            ZoneId zoneId7 = zoneId3;
                            db3Var4.i0 = zoneId7;
                            db3Var4.j0 = null;
                            db3Var4.k0 = null;
                            db3Var4.l0 = f6Var2;
                            db3Var4.m0 = it3;
                            db3Var4.n0 = null;
                            db3Var4.o0 = localDateOfEpochDay;
                            db3Var4.p0 = map;
                            db3Var4.q0 = mapQ2;
                            db3Var4.r0 = linkedHashMap4;
                            boolean z13 = z7;
                            db3Var4.w0 = z13;
                            Iterator it17 = it3;
                            long j97 = j38;
                            db3Var4.x0 = j97;
                            db3Var4.y0 = j37;
                            db3Var4.z0 = j36;
                            j43 = j97;
                            long j98 = j35;
                            db3Var4.A0 = j98;
                            j42 = j98;
                            int i62 = i22;
                            db3Var4.I0 = i62;
                            db3Var4.J0 = i21;
                            i26 = i62;
                            long j99 = j33;
                            db3Var4.B0 = j99;
                            j44 = j99;
                            int i63 = i20;
                            db3Var4.K0 = i63;
                            int i64 = i19;
                            db3Var4.L0 = i64;
                            i25 = i64;
                            long j100 = j32;
                            db3Var4.C0 = j100;
                            long j101 = j31;
                            db3Var4.D0 = j101;
                            j40 = j101;
                            db3Var4.E0 = j41;
                            db3Var4.Q0 = 6;
                            px1 px1Var = w32.a;
                            Map map8 = map;
                            obj8 = obj5;
                            if (rr5.x0(mw1.Z, new el8(bqVar6, arrayList7, null, (byte) 1), db3Var4) == obj8) {
                                return obj8;
                            }
                            map3 = mapQ2;
                            linkedHashMap3 = linkedHashMap4;
                            localDate3 = localDateOfEpochDay;
                            i24 = i63;
                            map2 = map8;
                            i23 = i21;
                            zoneId4 = zoneId7;
                            db3Var = db3Var4;
                            it4 = it17;
                            z8 = z13;
                            j39 = j100;
                            if (tt3.o0(localDate3, LocalDate.now(zoneId4))) {
                                long j102 = j41;
                                Iterator it18 = linkedHashMap3.entrySet().iterator();
                                j67 = j36;
                                j68 = j43;
                                j69 = j102;
                                j70 = j41;
                                it9 = it18;
                                j71 = j42;
                                j72 = j44;
                                map7 = map2;
                                i39 = i25;
                                j73 = j40;
                                obj5 = obj8;
                                j74 = j39;
                                z9 = z8;
                                i40 = i26;
                                db3Var6 = db3Var;
                                bqVar7 = bqVar6;
                                it6 = it4;
                                i41 = i24;
                                zoneId5 = zoneId4;
                            } else {
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                Iterator it19 = linkedHashMap3.entrySet().iterator();
                                j67 = j36;
                                j68 = j43;
                                j69 = jCurrentTimeMillis2;
                                j70 = j41;
                                it9 = it19;
                                j71 = j42;
                                j72 = j44;
                                map7 = map2;
                                i39 = i25;
                                j73 = j40;
                                obj5 = obj8;
                                j74 = j39;
                                z9 = z8;
                                i40 = i26;
                                db3Var6 = db3Var;
                                bqVar7 = bqVar6;
                                it6 = it4;
                                i41 = i24;
                                zoneId5 = zoneId4;
                            }
                            while (it9.hasNext()) {
                                Map.Entry entry2 = (Map.Entry) it9.next();
                                int i65 = i41;
                                String str9 = (String) entry2.getKey();
                                List list6 = (List) entry2.getValue();
                                int size4 = list6.size();
                                Integer num2 = (Integer) map7.get(str9);
                                int iIntValue2 = size4 - (num2 != null ? num2.intValue() : 0);
                                Integer num3 = (Integer) map3.get(str9);
                                int iIntValue3 = iIntValue2 - (num3 != null ? num3.intValue() : 0);
                                if (iIntValue3 > 0) {
                                    i27 = i23;
                                    Integer num4 = ((oc9) i81.J0(list6)).e;
                                    if (num4 != null) {
                                        i50 = i40;
                                        iMin = Math.min(num4.intValue(), 360);
                                    } else {
                                        i50 = i40;
                                        iMin = 180;
                                    }
                                    long j103 = j37;
                                    long j104 = iMin * 1000;
                                    long j105 = (j69 - j73) / (iIntValue3 + 1);
                                    ps3 ps3Var = new ps3(1, iIntValue3, 1);
                                    int i66 = iMin;
                                    ArrayList arrayList8 = new ArrayList(j81.r0(ps3Var, 10));
                                    Iterator it20 = ps3Var.iterator();
                                    while (true) {
                                        if (!((os3) it20).Z) {
                                            long j106 = j68;
                                            str2 = str9;
                                            or5 or5Var = gf6.b;
                                            db3Var6.h0 = bqVar7;
                                            db3Var6.i0 = zoneId5;
                                            db3Var6.j0 = null;
                                            db3Var6.k0 = null;
                                            db3Var6.l0 = f6Var2;
                                            db3Var6.m0 = it6;
                                            db3Var6.n0 = null;
                                            db3Var6.o0 = null;
                                            db3Var6.p0 = map7;
                                            db3Var6.q0 = map3;
                                            db3Var6.r0 = null;
                                            db3Var6.s0 = it9;
                                            db3Var6.t0 = str2;
                                            db3Var6.u0 = arrayList8;
                                            db3Var6.v0 = or5Var;
                                            db3Var6.w0 = z9;
                                            it5 = it9;
                                            Map map9 = map7;
                                            db3Var6.x0 = j106;
                                            db3Var6.y0 = j103;
                                            db3Var6.z0 = j67;
                                            long j107 = j71;
                                            db3Var6.A0 = j107;
                                            db3Var6.I0 = i50;
                                            db3Var6.J0 = i27;
                                            long j108 = j72;
                                            db3Var6.B0 = j108;
                                            db3Var6.K0 = i65;
                                            db3Var6.L0 = i39;
                                            db3Var6.C0 = j74;
                                            db3Var6.D0 = j73;
                                            long j109 = j70;
                                            db3Var6.E0 = j109;
                                            long j110 = j69;
                                            db3Var6.F0 = j110;
                                            db3Var6.M0 = iIntValue3;
                                            db3Var6.N0 = i66;
                                            db3Var6.G0 = j104;
                                            db3Var6.H0 = j105;
                                            db3Var6.Q0 = 7;
                                            obj4 = obj5;
                                            if (or5Var.d(db3Var6) != obj4) {
                                                try {
                                                    obj9 = obj4;
                                                    i29 = iIntValue3;
                                                    f6Var3 = f6Var2;
                                                    db3Var5 = db3Var6;
                                                    j45 = j104;
                                                    j50 = j74;
                                                    i28 = i66;
                                                    j53 = j67;
                                                    j48 = j73;
                                                    i30 = i39;
                                                    i32 = i50;
                                                    i31 = i65;
                                                    j52 = j107;
                                                    j51 = j108;
                                                    j54 = j103;
                                                    j49 = j105;
                                                    j55 = j106;
                                                    j47 = j109;
                                                    j46 = j110;
                                                    mr5Var = or5Var;
                                                    map4 = map9;
                                                    list3 = arrayList8;
                                                    db3Var5.h0 = bqVar7;
                                                    db3Var5.i0 = zoneId5;
                                                    ZoneId zoneId8 = zoneId5;
                                                    db3Var5.j0 = null;
                                                    db3Var5.k0 = null;
                                                    db3Var5.l0 = f6Var3;
                                                    db3Var5.m0 = it6;
                                                    db3Var5.n0 = null;
                                                    db3Var5.o0 = null;
                                                    db3Var5.p0 = map4;
                                                    db3Var5.q0 = map3;
                                                    db3Var5.r0 = null;
                                                    db3Var5.s0 = it5;
                                                    db3Var5.t0 = str2;
                                                    db3Var5.u0 = list3;
                                                    db3Var5.v0 = mr5Var;
                                                    db3Var5.w0 = z9;
                                                    db3Var5.x0 = j55;
                                                    Map map10 = map4;
                                                    Map map11 = map3;
                                                    long j111 = j54;
                                                    db3Var5.y0 = j111;
                                                    long j112 = j53;
                                                    db3Var5.z0 = j112;
                                                    long j113 = j52;
                                                    db3Var5.A0 = j113;
                                                    db3Var5.I0 = i32;
                                                    db3Var5.J0 = i49;
                                                    int i67 = i32;
                                                    long j114 = j51;
                                                    db3Var5.B0 = j114;
                                                    int i68 = i31;
                                                    db3Var5.K0 = i68;
                                                    int i69 = i30;
                                                    db3Var5.L0 = i69;
                                                    long j115 = j50;
                                                    db3Var5.C0 = j115;
                                                    long j116 = j48;
                                                    db3Var5.D0 = j116;
                                                    long j117 = j47;
                                                    db3Var5.E0 = j117;
                                                    long j118 = j46;
                                                    db3Var5.F0 = j118;
                                                    int i70 = i29;
                                                    db3Var5.M0 = i70;
                                                    int i71 = i28;
                                                    db3Var5.N0 = i71;
                                                    long j119 = j45;
                                                    db3Var5.G0 = j119;
                                                    long j120 = j49;
                                                    db3Var5.H0 = j120;
                                                    db3Var5.Q0 = 8;
                                                    Iterator it21 = it6;
                                                    objV3 = sd0.V(db3Var5, new y(f6Var3, list3, (byte) 6), f6Var3.a, false, true);
                                                    obj4 = obj9;
                                                    if (objV3 != obj4) {
                                                        Iterator it22 = it5;
                                                        z10 = z9;
                                                        it8 = it22;
                                                        obj11 = obj4;
                                                        str3 = str2;
                                                        mr5Var2 = mr5Var;
                                                        zoneId6 = zoneId8;
                                                        map5 = map11;
                                                        j61 = j113;
                                                        j60 = j115;
                                                        j58 = j116;
                                                        j57 = j117;
                                                        j56 = j118;
                                                        i33 = i71;
                                                        i37 = i68;
                                                        obj10 = objV3;
                                                        list4 = list3;
                                                        j63 = j55;
                                                        it7 = it21;
                                                        map6 = map10;
                                                        bqVar8 = bqVar7;
                                                        j66 = j111;
                                                        j62 = j112;
                                                        i34 = i67;
                                                        j65 = j119;
                                                        i35 = i69;
                                                        j59 = j120;
                                                        i36 = i49;
                                                        i38 = i70;
                                                        j64 = j114;
                                                        gf6 gf6Var = gf6.a;
                                                        j75 = j66;
                                                        long j121 = gf6.c;
                                                        Long l2 = (Long) i81.T0((List) obj10);
                                                        long j122 = j63;
                                                        gf6.c = Math.max(j121, l2 == null ? l2.longValue() : gf6.c);
                                                        mr5Var2.j(null);
                                                        long j123 = ((ef6) i81.R0(list4)).c;
                                                        db3Var5.h0 = bqVar8;
                                                        db3Var5.i0 = zoneId6;
                                                        db3Var5.j0 = null;
                                                        db3Var5.k0 = null;
                                                        db3Var5.l0 = f6Var3;
                                                        db3Var5.m0 = it7;
                                                        db3Var5.n0 = null;
                                                        db3Var5.o0 = null;
                                                        db3Var5.p0 = map6;
                                                        db3Var5.q0 = map5;
                                                        db3Var5.r0 = null;
                                                        db3Var5.s0 = it8;
                                                        db3Var5.t0 = null;
                                                        db3Var5.u0 = null;
                                                        db3Var5.v0 = null;
                                                        db3Var5.w0 = z10;
                                                        db3Var5.x0 = j122;
                                                        db3Var5.y0 = j75;
                                                        long j124 = j62;
                                                        db3Var5.z0 = j124;
                                                        bq bqVar10 = bqVar8;
                                                        ZoneId zoneId9 = zoneId6;
                                                        long j125 = j61;
                                                        db3Var5.A0 = j125;
                                                        db3Var5.I0 = i34;
                                                        int i72 = i36;
                                                        db3Var5.J0 = i72;
                                                        j76 = j124;
                                                        db3Var5.B0 = j64;
                                                        int i73 = i37;
                                                        db3Var5.K0 = i73;
                                                        int i74 = i35;
                                                        db3Var5.L0 = i74;
                                                        long j126 = j60;
                                                        db3Var5.C0 = j126;
                                                        j77 = j126;
                                                        long j127 = j58;
                                                        db3Var5.D0 = j127;
                                                        j78 = j127;
                                                        long j128 = j57;
                                                        db3Var5.E0 = j128;
                                                        j79 = j56;
                                                        db3Var5.F0 = j79;
                                                        db3Var5.M0 = i38;
                                                        i44 = i73;
                                                        db3Var5.N0 = i33;
                                                        db3Var5.G0 = j65;
                                                        db3Var5.H0 = j59;
                                                        db3Var5.Q0 = 9;
                                                        db3 db3Var7 = db3Var5;
                                                        f6 f6Var5 = f6Var3;
                                                        i45 = i74;
                                                        long j129 = j64;
                                                        j80 = j122;
                                                        i46 = i72;
                                                        i47 = i34;
                                                        Iterator it23 = it8;
                                                        int i75 = i38;
                                                        objV2 = sd0.V(db3Var7, new v5(i38 * j65, i75, j123, str3, (byte) 0), f6Var3.a, false, true);
                                                        obj12 = obj11;
                                                        if (objV2 != obj12) {
                                                            objV2 = dj9.a;
                                                        }
                                                        if (objV2 != obj12) {
                                                            return obj12;
                                                        }
                                                        it6 = it7;
                                                        z9 = z10;
                                                        f6Var2 = f6Var5;
                                                        bqVar7 = bqVar10;
                                                        j72 = j129;
                                                        it11 = it23;
                                                        j71 = j125;
                                                        j70 = j128;
                                                        db3Var6 = db3Var7;
                                                        i48 = i75;
                                                        zoneId5 = zoneId9;
                                                        i39 = i45 + i48;
                                                        it9 = it11;
                                                        obj5 = obj12;
                                                        j69 = j79;
                                                        map7 = map6;
                                                        map3 = map5;
                                                        i41 = i44;
                                                        j68 = j80;
                                                        i23 = i46;
                                                        i40 = i47;
                                                        j37 = j75;
                                                        j67 = j76;
                                                        j74 = j77;
                                                        j73 = j78;
                                                        while (it9.hasNext()) {
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    mr5Var2 = mr5Var;
                                                    mr5Var2.j(null);
                                                    throw th;
                                                }
                                                i49 = i27;
                                            }
                                            return obj4;
                                        }
                                        arrayList8.add(new ef6((r13.nextInt() * j105) + j73, j104, str9));
                                        j68 = j68;
                                    }
                                } else {
                                    i41 = i65;
                                    j68 = j68;
                                }
                            }
                            int i76 = i40;
                            long j130 = j37;
                            long j131 = j68;
                            it = it6;
                            zoneId = zoneId5;
                            bqVar3 = bqVar7;
                            z5 = z9;
                            f6VarC = f6Var2;
                            db3Var3 = db3Var6;
                            j22 = j67;
                            i11 = i39;
                            i9 = i76;
                            i10 = i23;
                            i12 = i41;
                            j20 = j71;
                            j19 = j72;
                            j21 = j130;
                            j18 = j131;
                            while (it.hasNext()) {
                            }
                        } else {
                            Iterator it24 = it3;
                            zoneId = zoneId3;
                            j21 = j37;
                            bqVar3 = bqVar5;
                            j22 = j36;
                            i10 = i21;
                            z5 = z7;
                            f6VarC = f6Var2;
                            db3Var3 = db3Var4;
                            it = it24;
                            j18 = j38;
                            j20 = j35;
                            i9 = i22;
                            j19 = j33;
                            i12 = i20;
                            i11 = i19;
                            while (it.hasNext()) {
                            }
                        }
                    } else {
                        i12 = i12;
                        j20 = j87;
                        i11 = i11;
                        i10 = i10;
                    }
                }
                return new Integer(i11);
            case 1:
                j = 1;
                i = 0;
                long j132 = db3Var.A0;
                jMax = db3Var.z0;
                jLongValue2 = db3Var.y0;
                jLongValue = db3Var.x0;
                boolean z14 = db3Var.w0;
                linkedHashMap = db3Var.k0;
                localDateNow = db3Var.j0;
                zoneIdSystemDefault = db3Var.i0;
                bqVar2 = db3Var.h0;
                x32.R(objV4);
                objB0 = objV4;
                z2 = z14;
                obj = obj13;
                jCurrentTimeMillis = j132;
                j2 = jCurrentTimeMillis;
                j3 = Long.MAX_VALUE;
                i2 = 1;
                gb3Var = (gb3) objB0;
                obj2 = obj;
                bqVar3 = bqVar2;
                i3 = i;
                z3 = z2;
                zoneId = zoneIdSystemDefault;
                i4 = i3;
                localDate = localDateNow;
                long j812 = jMax;
                db3Var2 = db3Var;
                linkedHashMap2 = linkedHashMap;
                j4 = jLongValue2;
                j5 = jLongValue;
                j6 = j812;
                arrayList = gb3Var.a;
                j15 = j6;
                size = arrayList.size();
                size2 = i4;
                j16 = j4;
                i7 = i;
                while (true) {
                    if (i7 >= size) {
                    }
                    i7 = i52;
                    arrayList = arrayList2;
                    j5 = j17;
                    size = i13;
                    j = 1;
                    i = 0;
                }
                String str722 = gb3Var.b;
                if (i8 != 0) {
                }
                long j8622 = j2;
                boolean z1122 = z3;
                Object obj1522 = obj2;
                j18 = j17;
                f6VarC = bqVar3.a().C();
                Iterator it1222 = linkedHashMap2.entrySet().iterator();
                obj5 = obj1522;
                i9 = i2;
                z5 = z1122;
                i10 = size2;
                j19 = jLongValue3;
                j20 = j8622;
                j21 = j16;
                i11 = 0;
                i12 = i8;
                db3Var3 = db3Var2;
                it = it1222;
                j22 = j15;
                while (it.hasNext()) {
                }
                return new Integer(i11);
            case 2:
                int i77 = db3Var.K0;
                long j133 = db3Var.B0;
                int i78 = db3Var.J0;
                int i79 = db3Var.I0;
                j7 = db3Var.A0;
                long j134 = db3Var.z0;
                long j135 = db3Var.y0;
                long j136 = db3Var.x0;
                boolean z15 = db3Var.w0;
                String str10 = (String) db3Var.l0;
                LinkedHashMap linkedHashMap6 = db3Var.k0;
                LocalDate localDate4 = db3Var.j0;
                ZoneId zoneId10 = db3Var.i0;
                bqVar4 = db3Var.h0;
                x32.R(objV4);
                str = str10;
                i5 = i77;
                obj3 = obj13;
                i2 = i79;
                i6 = i78;
                j8 = j134;
                j9 = j135;
                linkedHashMap2 = linkedHashMap6;
                db3Var2 = db3Var;
                j10 = j136;
                z4 = z15;
                localDate = localDate4;
                zoneId = zoneId10;
                j11 = j133;
                aj0 aj0Var32 = bqVar4.f;
                g5a g5aVar22 = f;
                db3Var2.h0 = bqVar4;
                db3Var2.i0 = zoneId;
                db3Var2.j0 = localDate;
                db3Var2.k0 = linkedHashMap2;
                LinkedHashMap linkedHashMap52 = linkedHashMap2;
                db3Var2.l0 = null;
                db3Var2.w0 = z4;
                db3Var2.x0 = j10;
                db3Var2.y0 = j9;
                db3Var2.z0 = j8;
                db3Var2.A0 = j7;
                db3Var2.I0 = i2;
                int i542 = i6;
                db3Var2.J0 = i542;
                bq bqVar92 = bqVar4;
                long j852 = j8;
                db3Var2.B0 = j11;
                int i552 = i5;
                db3Var2.K0 = i552;
                db3Var2.Q0 = 3;
                objC0 = aj0Var32.C0(str, g5aVar22, db3Var2);
                obj4 = obj3;
                if (objC0 != obj4) {
                }
                return obj4;
            case 3:
                int i80 = db3Var.K0;
                long j137 = db3Var.B0;
                int i81 = db3Var.J0;
                int i82 = db3Var.I0;
                j7 = db3Var.A0;
                long j138 = db3Var.z0;
                j12 = db3Var.y0;
                j13 = db3Var.x0;
                boolean z16 = db3Var.w0;
                LinkedHashMap linkedHashMap7 = db3Var.k0;
                localDate2 = db3Var.j0;
                zoneId2 = db3Var.i0;
                bq bqVar11 = db3Var.h0;
                x32.R(objV4);
                j14 = j137;
                db3Var2 = db3Var;
                z4 = z16;
                i3 = i80;
                bqVar3 = bqVar11;
                i4 = i81;
                obj4 = obj13;
                i2 = i82;
                j6 = j138;
                linkedHashMap2 = linkedHashMap7;
                gb3Var = (gb3) objV4;
                i2++;
                obj2 = obj4;
                z3 = z4;
                j2 = j7;
                j4 = j12;
                j5 = j13;
                localDate = localDate2;
                zoneId = zoneId2;
                j3 = j14;
                j = 1;
                i = 0;
                arrayList = gb3Var.a;
                j15 = j6;
                size = arrayList.size();
                size2 = i4;
                j16 = j4;
                i7 = i;
                while (true) {
                    if (i7 >= size) {
                    }
                    i7 = i52;
                    arrayList = arrayList2;
                    j5 = j17;
                    size = i13;
                    j = 1;
                    i = 0;
                }
                String str7222 = gb3Var.b;
                if (i8 != 0) {
                }
                long j86222 = j2;
                boolean z11222 = z3;
                Object obj15222 = obj2;
                j18 = j17;
                f6VarC = bqVar3.a().C();
                Iterator it12222 = linkedHashMap2.entrySet().iterator();
                obj5 = obj15222;
                i9 = i2;
                z5 = z11222;
                i10 = size2;
                j19 = jLongValue3;
                j20 = j86222;
                j21 = j16;
                i11 = 0;
                i12 = i8;
                db3Var3 = db3Var2;
                it = it12222;
                j22 = j15;
                while (it.hasNext()) {
                }
                return new Integer(i11);
            case 4:
                long j139 = db3Var.E0;
                long j140 = db3Var.D0;
                long j141 = db3Var.C0;
                int i83 = db3Var.L0;
                int i84 = db3Var.K0;
                long j142 = db3Var.B0;
                int i85 = db3Var.J0;
                int i86 = db3Var.I0;
                long j143 = db3Var.A0;
                long j144 = db3Var.z0;
                long j145 = db3Var.y0;
                long j146 = db3Var.x0;
                boolean z17 = db3Var.w0;
                LocalDate localDate5 = db3Var.o0;
                List list7 = db3Var.n0;
                Iterator it25 = db3Var.m0;
                f6 f6Var6 = (f6) db3Var.l0;
                ZoneId zoneId11 = db3Var.i0;
                bq bqVar12 = db3Var.h0;
                x32.R(objV4);
                j24 = j140;
                j25 = j141;
                j26 = j142;
                i15 = i85;
                i16 = i86;
                z6 = z17;
                j27 = j139;
                j28 = j143;
                j29 = j144;
                j30 = j145;
                localDateOfEpochDay = localDate5;
                zoneId = zoneId11;
                bqVar3 = bqVar12;
                list = list7;
                db3Var3 = db3Var;
                i17 = i84;
                it2 = it25;
                f6Var = f6Var6;
                obj6 = obj13;
                i18 = i83;
                b2 = 0;
                j18 = j146;
                Object obj162 = obj6;
                Map mapQ3 = m52.q(new cb3((Iterable) objV4, b2));
                db3Var3.h0 = bqVar3;
                db3Var3.i0 = zoneId;
                db3Var3.j0 = null;
                db3Var3.k0 = null;
                db3Var3.l0 = f6Var;
                db3Var3.m0 = it2;
                db3Var3.n0 = list;
                db3Var3.o0 = localDateOfEpochDay;
                db3Var3.p0 = mapQ3;
                boolean z122 = z6;
                db3Var3.w0 = z122;
                db3Var3.x0 = j18;
                db3Var3.y0 = j30;
                Iterator it142 = it2;
                long j912 = j29;
                db3Var3.z0 = j912;
                long j922 = j28;
                db3Var3.A0 = j922;
                int i592 = i16;
                db3Var3.I0 = i592;
                int i602 = i15;
                db3Var3.J0 = i602;
                long j932 = j26;
                db3Var3.B0 = j932;
                db3Var3.K0 = i17;
                db3Var3.L0 = i18;
                long j942 = j25;
                db3Var3.C0 = j942;
                long j952 = j24;
                db3Var3.D0 = j952;
                long j962 = j27;
                db3Var3.E0 = j962;
                db3Var3.Q0 = 5;
                b3 = 1;
                objV = sd0.V(db3Var3, new x5((byte) 1, j942, j942), f6Var.a, true, false);
                obj13 = obj162;
                if (objV != obj13) {
                }
                break;
            case 5:
                long j147 = db3Var.E0;
                long j148 = db3Var.D0;
                long j149 = db3Var.C0;
                int i87 = db3Var.L0;
                int i88 = db3Var.K0;
                long j150 = db3Var.B0;
                int i89 = db3Var.J0;
                int i90 = db3Var.I0;
                long j151 = db3Var.A0;
                long j152 = db3Var.z0;
                long j153 = db3Var.y0;
                long j154 = db3Var.x0;
                boolean z18 = db3Var.w0;
                Map map12 = db3Var.p0;
                LocalDate localDate6 = db3Var.o0;
                List list8 = db3Var.n0;
                Iterator it26 = db3Var.m0;
                f6 f6Var7 = (f6) db3Var.l0;
                ZoneId zoneId12 = db3Var.i0;
                bq bqVar13 = db3Var.h0;
                x32.R(objV4);
                bqVar5 = bqVar13;
                j31 = j148;
                j32 = j149;
                i19 = i87;
                i20 = i88;
                j33 = j150;
                i21 = i89;
                i22 = i90;
                z7 = z18;
                j34 = j147;
                j35 = j151;
                j36 = j152;
                j37 = j153;
                j38 = j154;
                list2 = list8;
                zoneId3 = zoneId12;
                f6Var2 = f6Var7;
                localDateOfEpochDay = localDate6;
                obj7 = objV4;
                db3Var4 = db3Var;
                map = map12;
                it3 = it26;
                b3 = 1;
                List list52 = list2;
                Map mapQ22 = m52.q(new cb3((Iterable) obj7, b3));
                ArrayList arrayList42 = new ArrayList();
                it10 = list52.iterator();
                while (it10.hasNext()) {
                }
                obj5 = obj13;
                linkedHashMap4 = new LinkedHashMap();
                size3 = arrayList42.size();
                j41 = j34;
                i42 = 0;
                while (i42 < size3) {
                }
                if (linkedHashMap4.isEmpty()) {
                }
                break;
            case 6:
                long j155 = db3Var.E0;
                long j156 = db3Var.D0;
                j39 = db3Var.C0;
                int i91 = db3Var.L0;
                int i92 = db3Var.K0;
                long j157 = db3Var.B0;
                i23 = db3Var.J0;
                int i93 = db3Var.I0;
                long j158 = db3Var.A0;
                long j159 = db3Var.z0;
                long j160 = db3Var.y0;
                long j161 = db3Var.x0;
                boolean z19 = db3Var.w0;
                LinkedHashMap linkedHashMap8 = db3Var.r0;
                Map map13 = db3Var.q0;
                map2 = db3Var.p0;
                LocalDate localDate7 = db3Var.o0;
                it4 = db3Var.m0;
                f6 f6Var8 = (f6) db3Var.l0;
                zoneId4 = db3Var.i0;
                bq bqVar14 = db3Var.h0;
                x32.R(objV4);
                obj8 = obj13;
                j40 = j156;
                i24 = i92;
                j41 = j155;
                bqVar6 = bqVar14;
                map3 = map13;
                localDate3 = localDate7;
                i25 = i91;
                f6Var2 = f6Var8;
                linkedHashMap3 = linkedHashMap8;
                i26 = i93;
                z8 = z19;
                j36 = j159;
                j37 = j160;
                j42 = j158;
                j43 = j161;
                j44 = j157;
                if (tt3.o0(localDate3, LocalDate.now(zoneId4))) {
                }
                while (it9.hasNext()) {
                }
                int i762 = i40;
                long j1302 = j37;
                long j1312 = j68;
                it = it6;
                zoneId = zoneId5;
                bqVar3 = bqVar7;
                z5 = z9;
                f6VarC = f6Var2;
                db3Var3 = db3Var6;
                j22 = j67;
                i11 = i39;
                i9 = i762;
                i10 = i23;
                i12 = i41;
                j20 = j71;
                j19 = j72;
                j21 = j1302;
                j18 = j1312;
                while (it.hasNext()) {
                }
                return new Integer(i11);
            case 7:
                long j162 = db3Var.H0;
                long j163 = db3Var.G0;
                int i94 = db3Var.N0;
                int i95 = db3Var.M0;
                long j164 = db3Var.F0;
                long j165 = db3Var.E0;
                long j166 = db3Var.D0;
                long j167 = db3Var.C0;
                int i96 = db3Var.L0;
                int i97 = db3Var.K0;
                long j168 = db3Var.B0;
                int i98 = db3Var.J0;
                int i99 = db3Var.I0;
                i27 = i98;
                long j169 = db3Var.A0;
                long j170 = db3Var.z0;
                long j171 = db3Var.y0;
                long j172 = db3Var.x0;
                boolean z20 = db3Var.w0;
                mr5 mr5Var3 = db3Var.v0;
                List list9 = db3Var.u0;
                String str11 = db3Var.t0;
                Iterator it27 = db3Var.s0;
                Map map14 = db3Var.q0;
                Map map15 = db3Var.p0;
                Iterator it28 = db3Var.m0;
                f6 f6Var9 = (f6) db3Var.l0;
                ZoneId zoneId13 = db3Var.i0;
                bq bqVar15 = db3Var.h0;
                x32.R(objV4);
                j45 = j163;
                i28 = i94;
                i29 = i95;
                j46 = j164;
                j47 = j165;
                j48 = j166;
                i30 = i96;
                j49 = j162;
                j50 = j167;
                i31 = i97;
                j51 = j168;
                j52 = j169;
                j53 = j170;
                j54 = j171;
                j55 = j172;
                z9 = z20;
                list3 = list9;
                str2 = str11;
                it5 = it27;
                map4 = map15;
                zoneId5 = zoneId13;
                bqVar7 = bqVar15;
                mr5Var = mr5Var3;
                obj9 = obj13;
                db3Var5 = db3Var;
                i32 = i99;
                map3 = map14;
                it6 = it28;
                f6Var3 = f6Var9;
                i49 = i27;
                db3Var5.h0 = bqVar7;
                db3Var5.i0 = zoneId5;
                ZoneId zoneId82 = zoneId5;
                db3Var5.j0 = null;
                db3Var5.k0 = null;
                db3Var5.l0 = f6Var3;
                db3Var5.m0 = it6;
                db3Var5.n0 = null;
                db3Var5.o0 = null;
                db3Var5.p0 = map4;
                db3Var5.q0 = map3;
                db3Var5.r0 = null;
                db3Var5.s0 = it5;
                db3Var5.t0 = str2;
                db3Var5.u0 = list3;
                db3Var5.v0 = mr5Var;
                db3Var5.w0 = z9;
                db3Var5.x0 = j55;
                Map map102 = map4;
                Map map112 = map3;
                long j1112 = j54;
                db3Var5.y0 = j1112;
                long j1122 = j53;
                db3Var5.z0 = j1122;
                long j1132 = j52;
                db3Var5.A0 = j1132;
                db3Var5.I0 = i32;
                db3Var5.J0 = i49;
                int i672 = i32;
                long j1142 = j51;
                db3Var5.B0 = j1142;
                int i682 = i31;
                db3Var5.K0 = i682;
                int i692 = i30;
                db3Var5.L0 = i692;
                long j1152 = j50;
                db3Var5.C0 = j1152;
                long j1162 = j48;
                db3Var5.D0 = j1162;
                long j1172 = j47;
                db3Var5.E0 = j1172;
                long j1182 = j46;
                db3Var5.F0 = j1182;
                int i702 = i29;
                db3Var5.M0 = i702;
                int i712 = i28;
                db3Var5.N0 = i712;
                long j1192 = j45;
                db3Var5.G0 = j1192;
                long j1202 = j49;
                db3Var5.H0 = j1202;
                db3Var5.Q0 = 8;
                Iterator it212 = it6;
                objV3 = sd0.V(db3Var5, new y(f6Var3, list3, (byte) 6), f6Var3.a, false, true);
                obj4 = obj9;
                if (objV3 != obj4) {
                }
                return obj4;
            case 8:
                long j173 = db3Var.H0;
                long j174 = db3Var.G0;
                int i100 = db3Var.N0;
                int i101 = db3Var.M0;
                long j175 = db3Var.F0;
                long j176 = db3Var.E0;
                long j177 = db3Var.D0;
                long j178 = db3Var.C0;
                int i102 = db3Var.L0;
                int i103 = db3Var.K0;
                long j179 = db3Var.B0;
                int i104 = db3Var.J0;
                int i105 = db3Var.I0;
                long j180 = db3Var.A0;
                long j181 = db3Var.z0;
                long j182 = db3Var.y0;
                long j183 = db3Var.x0;
                boolean z21 = db3Var.w0;
                mr5Var2 = db3Var.v0;
                list4 = db3Var.u0;
                String str12 = db3Var.t0;
                Iterator it29 = db3Var.s0;
                Map map16 = db3Var.q0;
                Map map17 = db3Var.p0;
                Iterator it30 = db3Var.m0;
                f6 f6Var10 = (f6) db3Var.l0;
                ZoneId zoneId14 = db3Var.i0;
                bq bqVar16 = db3Var.h0;
                try {
                    x32.R(objV4);
                    obj10 = objV4;
                    i33 = i100;
                    j56 = j175;
                    j57 = j176;
                    j58 = j177;
                    j59 = j173;
                    j60 = j178;
                    i34 = i105;
                    j61 = j180;
                    j62 = j181;
                    map5 = map16;
                    map6 = map17;
                    it7 = it30;
                    zoneId6 = zoneId14;
                    bqVar8 = bqVar16;
                    obj11 = obj13;
                    db3Var5 = db3Var;
                    i35 = i102;
                    i36 = i104;
                    z10 = z21;
                    f6Var3 = f6Var10;
                    j63 = j183;
                    j64 = j179;
                    str3 = str12;
                    i37 = i103;
                    j65 = j174;
                    i38 = i101;
                    j66 = j182;
                    it8 = it29;
                    gf6 gf6Var2 = gf6.a;
                    j75 = j66;
                    long j1212 = gf6.c;
                    Long l22 = (Long) i81.T0((List) obj10);
                    long j1222 = j63;
                    gf6.c = Math.max(j1212, l22 == null ? l22.longValue() : gf6.c);
                    mr5Var2.j(null);
                    long j1232 = ((ef6) i81.R0(list4)).c;
                    db3Var5.h0 = bqVar8;
                    db3Var5.i0 = zoneId6;
                    db3Var5.j0 = null;
                    db3Var5.k0 = null;
                    db3Var5.l0 = f6Var3;
                    db3Var5.m0 = it7;
                    db3Var5.n0 = null;
                    db3Var5.o0 = null;
                    db3Var5.p0 = map6;
                    db3Var5.q0 = map5;
                    db3Var5.r0 = null;
                    db3Var5.s0 = it8;
                    db3Var5.t0 = null;
                    db3Var5.u0 = null;
                    db3Var5.v0 = null;
                    db3Var5.w0 = z10;
                    db3Var5.x0 = j1222;
                    db3Var5.y0 = j75;
                    long j1242 = j62;
                    db3Var5.z0 = j1242;
                    bq bqVar102 = bqVar8;
                    ZoneId zoneId92 = zoneId6;
                    long j1252 = j61;
                    db3Var5.A0 = j1252;
                    db3Var5.I0 = i34;
                    int i722 = i36;
                    db3Var5.J0 = i722;
                    j76 = j1242;
                    db3Var5.B0 = j64;
                    int i732 = i37;
                    db3Var5.K0 = i732;
                    int i742 = i35;
                    db3Var5.L0 = i742;
                    long j1262 = j60;
                    db3Var5.C0 = j1262;
                    j77 = j1262;
                    long j1272 = j58;
                    db3Var5.D0 = j1272;
                    j78 = j1272;
                    long j1282 = j57;
                    db3Var5.E0 = j1282;
                    j79 = j56;
                    db3Var5.F0 = j79;
                    db3Var5.M0 = i38;
                    i44 = i732;
                    db3Var5.N0 = i33;
                    db3Var5.G0 = j65;
                    db3Var5.H0 = j59;
                    db3Var5.Q0 = 9;
                    db3 db3Var72 = db3Var5;
                    f6 f6Var52 = f6Var3;
                    i45 = i742;
                    long j1292 = j64;
                    j80 = j1222;
                    i46 = i722;
                    i47 = i34;
                    Iterator it232 = it8;
                    int i752 = i38;
                    objV2 = sd0.V(db3Var72, new v5(i38 * j65, i752, j1232, str3, (byte) 0), f6Var3.a, false, true);
                    obj12 = obj11;
                    if (objV2 != obj12) {
                    }
                    if (objV2 != obj12) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    mr5Var2.j(null);
                    throw th;
                }
                break;
            case 9:
                int i106 = db3Var.M0;
                long j184 = db3Var.F0;
                long j185 = db3Var.E0;
                long j186 = db3Var.D0;
                long j187 = db3Var.C0;
                int i107 = db3Var.L0;
                int i108 = db3Var.K0;
                long j188 = db3Var.B0;
                int i109 = db3Var.J0;
                int i110 = db3Var.I0;
                long j189 = db3Var.A0;
                long j190 = db3Var.z0;
                long j191 = db3Var.y0;
                long j192 = db3Var.x0;
                boolean z22 = db3Var.w0;
                it11 = db3Var.s0;
                Map map18 = db3Var.q0;
                Map map19 = db3Var.p0;
                Iterator it31 = db3Var.m0;
                f6 f6Var11 = (f6) db3Var.l0;
                ZoneId zoneId15 = db3Var.i0;
                bq bqVar17 = db3Var.h0;
                x32.R(objV4);
                obj12 = obj13;
                j72 = j188;
                j77 = j187;
                j70 = j185;
                j78 = j186;
                i45 = i107;
                j71 = j189;
                j76 = j190;
                j80 = j192;
                z9 = z22;
                map5 = map18;
                map6 = map19;
                f6Var2 = f6Var11;
                bqVar7 = bqVar17;
                db3Var6 = db3Var;
                i44 = i108;
                i47 = i110;
                i48 = i106;
                it6 = it31;
                zoneId5 = zoneId15;
                j75 = j191;
                i46 = i109;
                j79 = j184;
                i39 = i45 + i48;
                it9 = it11;
                obj5 = obj12;
                j69 = j79;
                map7 = map6;
                map3 = map5;
                i41 = i44;
                j68 = j80;
                i23 = i46;
                i40 = i47;
                j37 = j75;
                j67 = j76;
                j74 = j77;
                j73 = j78;
                while (it9.hasNext()) {
                }
                int i7622 = i40;
                long j13022 = j37;
                long j13122 = j68;
                it = it6;
                zoneId = zoneId5;
                bqVar3 = bqVar7;
                z5 = z9;
                f6VarC = f6Var2;
                db3Var3 = db3Var6;
                j22 = j67;
                i11 = i39;
                i9 = i7622;
                i10 = i23;
                i12 = i41;
                j20 = j71;
                j19 = j72;
                j21 = j13022;
                j18 = j13122;
                while (it.hasNext()) {
                }
                return new Integer(i11);
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0246 A[Catch: Exception -> 0x0042, CancellationException -> 0x0045, all -> 0x02b2, TryCatch #1 {CancellationException -> 0x0045, blocks: (B:13:0x0039, B:120:0x029b, B:22:0x0052, B:117:0x0273, B:25:0x0067, B:106:0x0240, B:108:0x0246, B:110:0x024a, B:114:0x0252, B:28:0x007c, B:103:0x0220, B:31:0x008f, B:99:0x01ee, B:34:0x00a8, B:92:0x01be, B:95:0x01cf, B:37:0x00b8, B:46:0x00e7, B:50:0x00f5, B:54:0x0104, B:56:0x0112, B:60:0x0120, B:62:0x012e, B:64:0x0132, B:67:0x0138, B:70:0x0148, B:72:0x0156, B:75:0x0165, B:81:0x0180, B:88:0x019d, B:42:0x00cc), top: B:132:0x002e, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f5 A[Catch: Exception -> 0x0042, CancellationException -> 0x0045, all -> 0x02b2, TRY_ENTER, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x0045, blocks: (B:13:0x0039, B:120:0x029b, B:22:0x0052, B:117:0x0273, B:25:0x0067, B:106:0x0240, B:108:0x0246, B:110:0x024a, B:114:0x0252, B:28:0x007c, B:103:0x0220, B:31:0x008f, B:99:0x01ee, B:34:0x00a8, B:92:0x01be, B:95:0x01cf, B:37:0x00b8, B:46:0x00e7, B:50:0x00f5, B:54:0x0104, B:56:0x0112, B:60:0x0120, B:62:0x012e, B:64:0x0132, B:67:0x0138, B:70:0x0148, B:72:0x0156, B:75:0x0165, B:81:0x0180, B:88:0x019d, B:42:0x00cc), top: B:132:0x002e, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(bq bqVar, boolean z, fk1 fk1Var) {
        eb3 eb3Var;
        Object obj;
        boolean z2;
        aj0 aj0Var;
        j5a j5aVar;
        boolean z3;
        String str;
        long jCurrentTimeMillis;
        j5a j5aVar2;
        boolean z4;
        bq bqVar2;
        int i;
        int i2;
        boolean z5;
        long j;
        aj0 aj0Var2;
        du6 du6Var;
        jm1 jm1Var;
        Long l;
        boolean z6;
        int i3;
        j5a j5aVar3;
        du6 du6Var2;
        Integer num;
        du6 du6Var3;
        String str2;
        String strValueOf;
        du6 du6Var4;
        Long l2;
        bq bqVar3 = bqVar;
        if (fk1Var instanceof eb3) {
            eb3Var = (eb3) fk1Var;
            int i4 = eb3Var.q0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                eb3Var.q0 = i4 - Integer.MIN_VALUE;
            } else {
                eb3Var = new eb3(this, fk1Var);
            }
        }
        Object objX0 = eb3Var.o0;
        int i5 = eb3Var.q0;
        byte b2 = 7;
        int i6 = 2;
        sj8 sj8Var = b;
        or5 or5Var = d;
        ek1 ek1Var = null;
        jm1 jm1Var2 = jm1.X;
        try {
            try {
                try {
                    try {
                        switch (i5) {
                            case 0:
                                x32.R(objX0);
                                aj0 aj0Var3 = bqVar3.e;
                                if (!or5Var.f()) {
                                    return null;
                                }
                                b7 b7Var = new b7(i6, ek1Var, b2);
                                eb3Var.h0 = bqVar3;
                                eb3Var.i0 = aj0Var3;
                                z2 = z;
                                eb3Var.k0 = z2;
                                eb3Var.q0 = 1;
                                if (c0a.x(10000L, b7Var, eb3Var) != jm1Var2) {
                                    aj0Var = aj0Var3;
                                    j5aVar = (j5a) k5a.b.getValue();
                                    if (j5aVar != null) {
                                        or5Var.j(null);
                                        return null;
                                    }
                                    z3 = false;
                                    if (!rp8.R(j5aVar.a, "SAPISID", false)) {
                                        or5Var.j(null);
                                        return null;
                                    }
                                    if (((Boolean) aj0Var.T0(i2a.a)).booleanValue()) {
                                        za3 za3Var = za3.a;
                                        sj8Var.getClass();
                                        sj8Var.n(null, za3Var);
                                        or5Var.j(null);
                                        return null;
                                    }
                                    str = "";
                                    jCurrentTimeMillis = System.currentTimeMillis();
                                    Object objT0 = aj0Var.T0(vh5.d);
                                    String str3 = j5aVar.c;
                                    if (str3 == null && (str3 = j5aVar.f) == null && (str3 = j5aVar.e) == null) {
                                        str3 = str;
                                    }
                                    boolean zO0 = tt3.o0(objT0, String.valueOf(str3.hashCode()));
                                    int i7 = !zO0 ? 1 : 0;
                                    if (!z2) {
                                        if (((Boolean) aj0Var.T0(l7.c)).booleanValue() && ((Boolean) xh1.b.getValue()).booleanValue()) {
                                            if (jCurrentTimeMillis - ((Number) aj0Var.T0(vh5.b)).longValue() < 900000) {
                                                or5Var.j(null);
                                                return null;
                                            }
                                            if (zO0 && jCurrentTimeMillis - ((Number) aj0Var.T0(vh5.a)).longValue() < 21600000) {
                                                or5Var.j(null);
                                                return null;
                                            }
                                        }
                                        or5Var.j(null);
                                        return null;
                                    }
                                    du6 du6Var5 = vh5.b;
                                    Long l3 = new Long(jCurrentTimeMillis);
                                    eb3Var.h0 = bqVar3;
                                    eb3Var.i0 = aj0Var;
                                    eb3Var.j0 = j5aVar;
                                    eb3Var.k0 = z2;
                                    eb3Var.l0 = jCurrentTimeMillis;
                                    eb3Var.m0 = i7;
                                    eb3Var.q0 = 2;
                                    if (aj0Var.q1(du6Var5, l3, eb3Var) != jm1Var2) {
                                        j5aVar2 = j5aVar;
                                        z4 = z2;
                                        bqVar2 = bqVar3;
                                        i = i7;
                                        ab3 ab3Var = ab3.a;
                                        sj8Var.getClass();
                                        sj8Var.n(null, ab3Var);
                                        px1 px1Var = w32.a;
                                        mw1 mw1Var = mw1.Z;
                                        if (i != 0) {
                                            z3 = true;
                                        }
                                        c8 c8Var = new c8(bqVar2, z4, z3, null);
                                        eb3Var.h0 = null;
                                        eb3Var.i0 = aj0Var;
                                        eb3Var.j0 = j5aVar2;
                                        eb3Var.k0 = z4;
                                        eb3Var.l0 = jCurrentTimeMillis;
                                        eb3Var.m0 = i;
                                        eb3Var.q0 = 3;
                                        objX0 = rr5.x0(mw1Var, c8Var, eb3Var);
                                        if (objX0 == jm1Var2) {
                                            boolean z7 = z4;
                                            i2 = i;
                                            z5 = z7;
                                            j = jCurrentTimeMillis;
                                            aj0Var2 = aj0Var;
                                            int iIntValue = ((Number) objX0).intValue();
                                            du6Var = vh5.a;
                                            jm1Var = jm1Var2;
                                            l = new Long(System.currentTimeMillis());
                                            eb3Var.h0 = null;
                                            eb3Var.i0 = aj0Var2;
                                            eb3Var.j0 = j5aVar2;
                                            eb3Var.k0 = z5;
                                            eb3Var.l0 = j;
                                            eb3Var.m0 = i2;
                                            eb3Var.n0 = iIntValue;
                                            eb3Var.q0 = 4;
                                            if (aj0Var2.q1(du6Var, l, eb3Var) != jm1Var) {
                                                return jm1Var;
                                            }
                                            j5a j5aVar4 = j5aVar2;
                                            z6 = z5;
                                            i3 = iIntValue;
                                            j5aVar3 = j5aVar4;
                                            du6Var2 = vh5.c;
                                            num = new Integer(i3);
                                            eb3Var.h0 = null;
                                            eb3Var.i0 = aj0Var2;
                                            eb3Var.j0 = j5aVar3;
                                            eb3Var.k0 = z6;
                                            eb3Var.l0 = j;
                                            eb3Var.m0 = i2;
                                            eb3Var.n0 = i3;
                                            eb3Var.q0 = 5;
                                            if (aj0Var2.q1(du6Var2, num, eb3Var) == jm1Var) {
                                                return jm1Var;
                                            }
                                            du6Var3 = vh5.d;
                                            str2 = j5aVar3.c;
                                            if (str2 == null && (str2 = j5aVar3.f) == null) {
                                                String str4 = j5aVar3.e;
                                                str2 = str4 != null ? str : str4;
                                            }
                                            strValueOf = String.valueOf(str2.hashCode());
                                            eb3Var.h0 = null;
                                            eb3Var.i0 = aj0Var2;
                                            eb3Var.j0 = null;
                                            eb3Var.k0 = z6;
                                            eb3Var.l0 = j;
                                            eb3Var.m0 = i2;
                                            eb3Var.n0 = i3;
                                            eb3Var.q0 = 6;
                                            if (aj0Var2.q1(du6Var3, strValueOf, eb3Var) == jm1Var) {
                                                return jm1Var;
                                            }
                                            du6Var4 = vh5.e;
                                            l2 = new Long(LocalDate.now().toEpochDay());
                                            eb3Var.h0 = null;
                                            eb3Var.i0 = null;
                                            eb3Var.j0 = null;
                                            eb3Var.k0 = z6;
                                            eb3Var.l0 = j;
                                            eb3Var.m0 = i2;
                                            eb3Var.n0 = i3;
                                            eb3Var.q0 = 7;
                                            if (aj0Var2.q1(du6Var4, l2, eb3Var) == jm1Var) {
                                                return jm1Var;
                                            }
                                            wa3 wa3Var = new wa3(i3);
                                            sj8Var.getClass();
                                            sj8Var.n(null, wa3Var);
                                            Integer num2 = new Integer(i3);
                                            or5Var.j(null);
                                            return num2;
                                        }
                                    }
                                }
                                return jm1Var2;
                            case 1:
                                boolean z8 = eb3Var.k0;
                                aj0 aj0Var4 = eb3Var.i0;
                                bq bqVar4 = eb3Var.h0;
                                x32.R(objX0);
                                z2 = z8;
                                bqVar3 = bqVar4;
                                aj0Var = aj0Var4;
                                j5aVar = (j5a) k5a.b.getValue();
                                if (j5aVar != null) {
                                }
                                break;
                            case 2:
                                i = eb3Var.m0;
                                long j2 = eb3Var.l0;
                                z4 = eb3Var.k0;
                                j5a j5aVar5 = eb3Var.j0;
                                aj0Var = eb3Var.i0;
                                bqVar2 = eb3Var.h0;
                                x32.R(objX0);
                                str = "";
                                j5aVar2 = j5aVar5;
                                jCurrentTimeMillis = j2;
                                z3 = false;
                                ab3 ab3Var2 = ab3.a;
                                sj8Var.getClass();
                                sj8Var.n(null, ab3Var2);
                                px1 px1Var2 = w32.a;
                                mw1 mw1Var2 = mw1.Z;
                                if (i != 0) {
                                }
                                c8 c8Var2 = new c8(bqVar2, z4, z3, null);
                                eb3Var.h0 = null;
                                eb3Var.i0 = aj0Var;
                                eb3Var.j0 = j5aVar2;
                                eb3Var.k0 = z4;
                                eb3Var.l0 = jCurrentTimeMillis;
                                eb3Var.m0 = i;
                                eb3Var.q0 = 3;
                                objX0 = rr5.x0(mw1Var2, c8Var2, eb3Var);
                                if (objX0 == jm1Var2) {
                                }
                                break;
                            case 3:
                                int i8 = eb3Var.m0;
                                j = eb3Var.l0;
                                boolean z9 = eb3Var.k0;
                                j5aVar2 = eb3Var.j0;
                                aj0 aj0Var5 = eb3Var.i0;
                                x32.R(objX0);
                                i2 = i8;
                                z5 = z9;
                                str = "";
                                aj0Var2 = aj0Var5;
                                int iIntValue2 = ((Number) objX0).intValue();
                                du6Var = vh5.a;
                                jm1Var = jm1Var2;
                                l = new Long(System.currentTimeMillis());
                                eb3Var.h0 = null;
                                eb3Var.i0 = aj0Var2;
                                eb3Var.j0 = j5aVar2;
                                eb3Var.k0 = z5;
                                eb3Var.l0 = j;
                                eb3Var.m0 = i2;
                                eb3Var.n0 = iIntValue2;
                                eb3Var.q0 = 4;
                                if (aj0Var2.q1(du6Var, l, eb3Var) != jm1Var) {
                                }
                                break;
                            case 4:
                                i3 = eb3Var.n0;
                                i2 = eb3Var.m0;
                                j = eb3Var.l0;
                                z6 = eb3Var.k0;
                                j5a j5aVar6 = eb3Var.j0;
                                aj0Var2 = eb3Var.i0;
                                x32.R(objX0);
                                str = "";
                                j5aVar3 = j5aVar6;
                                jm1Var = jm1Var2;
                                du6Var2 = vh5.c;
                                num = new Integer(i3);
                                eb3Var.h0 = null;
                                eb3Var.i0 = aj0Var2;
                                eb3Var.j0 = j5aVar3;
                                eb3Var.k0 = z6;
                                eb3Var.l0 = j;
                                eb3Var.m0 = i2;
                                eb3Var.n0 = i3;
                                eb3Var.q0 = 5;
                                if (aj0Var2.q1(du6Var2, num, eb3Var) == jm1Var) {
                                }
                                du6Var3 = vh5.d;
                                str2 = j5aVar3.c;
                                if (str2 == null) {
                                    String str42 = j5aVar3.e;
                                    if (str42 != null) {
                                    }
                                    break;
                                }
                                strValueOf = String.valueOf(str2.hashCode());
                                eb3Var.h0 = null;
                                eb3Var.i0 = aj0Var2;
                                eb3Var.j0 = null;
                                eb3Var.k0 = z6;
                                eb3Var.l0 = j;
                                eb3Var.m0 = i2;
                                eb3Var.n0 = i3;
                                eb3Var.q0 = 6;
                                if (aj0Var2.q1(du6Var3, strValueOf, eb3Var) == jm1Var) {
                                }
                                du6Var4 = vh5.e;
                                l2 = new Long(LocalDate.now().toEpochDay());
                                eb3Var.h0 = null;
                                eb3Var.i0 = null;
                                eb3Var.j0 = null;
                                eb3Var.k0 = z6;
                                eb3Var.l0 = j;
                                eb3Var.m0 = i2;
                                eb3Var.n0 = i3;
                                eb3Var.q0 = 7;
                                if (aj0Var2.q1(du6Var4, l2, eb3Var) == jm1Var) {
                                }
                                wa3 wa3Var2 = new wa3(i3);
                                sj8Var.getClass();
                                sj8Var.n(null, wa3Var2);
                                Integer num22 = new Integer(i3);
                                or5Var.j(null);
                                return num22;
                            case 5:
                                i3 = eb3Var.n0;
                                i2 = eb3Var.m0;
                                j = eb3Var.l0;
                                z6 = eb3Var.k0;
                                j5a j5aVar7 = eb3Var.j0;
                                aj0Var2 = eb3Var.i0;
                                x32.R(objX0);
                                str = "";
                                j5aVar3 = j5aVar7;
                                jm1Var = jm1Var2;
                                du6Var3 = vh5.d;
                                str2 = j5aVar3.c;
                                if (str2 == null) {
                                }
                                strValueOf = String.valueOf(str2.hashCode());
                                eb3Var.h0 = null;
                                eb3Var.i0 = aj0Var2;
                                eb3Var.j0 = null;
                                eb3Var.k0 = z6;
                                eb3Var.l0 = j;
                                eb3Var.m0 = i2;
                                eb3Var.n0 = i3;
                                eb3Var.q0 = 6;
                                if (aj0Var2.q1(du6Var3, strValueOf, eb3Var) == jm1Var) {
                                }
                                du6Var4 = vh5.e;
                                l2 = new Long(LocalDate.now().toEpochDay());
                                eb3Var.h0 = null;
                                eb3Var.i0 = null;
                                eb3Var.j0 = null;
                                eb3Var.k0 = z6;
                                eb3Var.l0 = j;
                                eb3Var.m0 = i2;
                                eb3Var.n0 = i3;
                                eb3Var.q0 = 7;
                                if (aj0Var2.q1(du6Var4, l2, eb3Var) == jm1Var) {
                                }
                                wa3 wa3Var22 = new wa3(i3);
                                sj8Var.getClass();
                                sj8Var.n(null, wa3Var22);
                                Integer num222 = new Integer(i3);
                                or5Var.j(null);
                                return num222;
                            case 6:
                                i3 = eb3Var.n0;
                                i2 = eb3Var.m0;
                                long j3 = eb3Var.l0;
                                boolean z10 = eb3Var.k0;
                                aj0 aj0Var6 = eb3Var.i0;
                                x32.R(objX0);
                                aj0Var2 = aj0Var6;
                                jm1Var = jm1Var2;
                                z6 = z10;
                                j = j3;
                                du6Var4 = vh5.e;
                                l2 = new Long(LocalDate.now().toEpochDay());
                                eb3Var.h0 = null;
                                eb3Var.i0 = null;
                                eb3Var.j0 = null;
                                eb3Var.k0 = z6;
                                eb3Var.l0 = j;
                                eb3Var.m0 = i2;
                                eb3Var.n0 = i3;
                                eb3Var.q0 = 7;
                                if (aj0Var2.q1(du6Var4, l2, eb3Var) == jm1Var) {
                                }
                                wa3 wa3Var222 = new wa3(i3);
                                sj8Var.getClass();
                                sj8Var.n(null, wa3Var222);
                                Integer num2222 = new Integer(i3);
                                or5Var.j(null);
                                return num2222;
                            case 7:
                                i3 = eb3Var.n0;
                                x32.R(objX0);
                                wa3 wa3Var2222 = new wa3(i3);
                                sj8Var.getClass();
                                sj8Var.n(null, wa3Var2222);
                                Integer num22222 = new Integer(i3);
                                or5Var.j(null);
                                return num22222;
                            default:
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                        }
                    } catch (CancellationException e2) {
                        throw e2;
                    }
                } catch (Exception e3) {
                    Log.w("Auvalys", "history merge failed", e3);
                    xa3 xa3Var = xa3.a;
                    sj8Var.getClass();
                    sj8Var.n(null, xa3Var);
                    or5Var.j(null);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                obj = null;
                or5Var.j(obj);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            obj = null;
            or5Var.j(obj);
            throw th;
        }
    }
}
