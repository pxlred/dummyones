package defpackage;

import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qc6 {
    public final bq a;

    public qc6(bq bqVar, byte b) {
        bqVar.getClass();
        switch (b) {
            case 1:
                this.a = bqVar;
                break;
            case 2:
                this.a = bqVar;
                break;
            default:
                this.a = bqVar;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0097, code lost:
    
        if (r0 == r9) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(Map map, fk1 fk1Var) {
        wu8 wu8Var;
        Object tg7Var;
        Throwable thA;
        n85 n85Var;
        dj9 dj9Var = dj9.a;
        if (fk1Var instanceof wu8) {
            wu8Var = (wu8) fk1Var;
            int i = wu8Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                wu8Var.l0 = i - Integer.MIN_VALUE;
            } else {
                wu8Var = new wu8(this, fk1Var);
            }
        }
        Object obj = wu8Var.j0;
        jm1 jm1Var = jm1.X;
        int i2 = wu8Var.l0;
        try {
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (i2 == 0) {
            x32.R(obj);
            n85 n85Var2 = hl8.a;
            if (n85Var2 != null && !map.isEmpty()) {
                wu8Var.h0 = map;
                wu8Var.i0 = n85Var2;
                wu8Var.l0 = 1;
                du6 du6Var = zt.a;
                Map mapB = zt.b((aj0) n85Var2.Y);
                if (mapB == jm1Var) {
                    return jm1Var;
                }
                n85Var = n85Var2;
                obj = mapB;
            }
            return dj9Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
            tg7Var = dj9Var;
            thA = ug7.a(tg7Var);
            if (thA != null) {
                Log.w("AuvalysSync", "aliases not merged: ".concat(thA.getClass().getSimpleName()));
            }
            return dj9Var;
        }
        n85 n85Var3 = wu8Var.i0;
        Map map2 = wu8Var.h0;
        x32.R(obj);
        n85Var = n85Var3;
        map = map2;
        Map map3 = (Map) obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map3);
        if (!linkedHashMap.equals(map3)) {
            wu8Var.h0 = null;
            wu8Var.i0 = null;
            wu8Var.l0 = 2;
            n85Var.getClass();
            du6 du6Var2 = zt.a;
            aj0 aj0Var = (aj0) n85Var.Y;
            aj0Var.getClass();
            aj0Var.c1(zt.a, zt.b.c(zt.c, linkedHashMap));
        }
        tg7Var = dj9Var;
        thA = ug7.a(tg7Var);
        if (thA != null) {
        }
        return dj9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:422:0x16fb, code lost:
    
        if (r3.equals("artist") == false) goto L423;
     */
    /* JADX WARN: Code restructure failed: missing block: B:548:0x1362, code lost:
    
        r26 = r7;
        r64 = r1;
        r36 = r3;
        r9 = r31;
        r49 = r49;
        r3 = r29;
        r4 = r67;
        r13 = r30;
        r7 = r64;
        r14 = r28;
        r6 = r6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:133:0x0c08, B:130:0x0bfa], limit reached: 597 */
    /* JADX WARN: Path cross not found for [B:182:0x0df8, B:185:0x0e03], limit reached: 597 */
    /* JADX WARN: Path cross not found for [B:220:0x0e85, B:224:0x0e8e], limit reached: 597 */
    /* JADX WARN: Path cross not found for [B:392:0x15bc, B:397:0x15d3], limit reached: 597 */
    /* JADX WARN: Path cross not found for [B:472:0x1985, B:469:0x1977], limit reached: 597 */
    /* JADX WARN: Path cross not found for [B:93:0x0ae2, B:96:0x0aed], limit reached: 597 */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0b29  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0b8f A[LOOP:15: B:116:0x0b89->B:118:0x0b8f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0bbd  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0be4  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0d05  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0d69  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0e06  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0e47  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0e5a  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0e7e  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0eab  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0edd  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0f73  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0f96  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x100d  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x1016  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x1037  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x10cf  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x10d5  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x1143  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x1171  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x11b3  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x1292  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x1340  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x136a  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x1385  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x13ae  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x15d5  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x166c  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x178e  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x180f  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x1893  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x18fd A[LOOP:5: B:461:0x18f7->B:463:0x18fd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:467:0x195c  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x1a98  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x1ada  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x1b42 A[LOOP:4: B:493:0x1b3c->B:495:0x1b42, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:498:0x1ba2  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x1ba5  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x1bb0  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x1bb5  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x1bd7 A[LOOP:0: B:505:0x1bd1->B:507:0x1bd7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:510:0x1bef  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x1c31  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x1c65  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x1caa  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x1d35  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x1d3e  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x1d58  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x098d  */
    /* JADX WARN: Removed duplicated region for block: B:576:0x0ed8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x09d6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0a05  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0a83  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0af8  */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v39, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v44 */
    /* JADX WARN: Type inference failed for: r14v45 */
    /* JADX WARN: Type inference failed for: r14v46, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r26v43 */
    /* JADX WARN: Type inference failed for: r26v44 */
    /* JADX WARN: Type inference failed for: r26v45, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:148:0x0c80 -> B:149:0x0c8d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:156:0x0ce1 -> B:42:0x0844). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:158:0x0cfe -> B:150:0x0c97). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:288:0x1153 -> B:324:0x1362). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:289:0x1171 -> B:324:0x1362). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:319:0x1337 -> B:320:0x1338). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:322:0x1340 -> B:321:0x133b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:374:0x14eb -> B:21:0x026b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:378:0x150b -> B:376:0x1503). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:420:0x16df -> B:455:0x188e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:423:0x16fd -> B:377:0x1508). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:454:0x1889 -> B:455:0x188e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:483:0x1a98 -> B:16:0x0161). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:487:0x1ac6 -> B:485:0x1ab2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:537:0x1d22 -> B:538:0x1d2b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x0aca -> B:91:0x0ada). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(jv8 jv8Var, Map map, String str, fk1 fk1Var) {
        xu8 xu8Var;
        nu8 nu8VarB;
        long jCurrentTimeMillis;
        yc7 yc7Var;
        Map map2;
        Object objR;
        jv8 jv8Var2;
        String str2;
        HashSet hashSet;
        Iterator it;
        int size;
        int i;
        int size2;
        int i2;
        ArrayList arrayList;
        jv8 jv8Var3;
        String str3;
        xu8 xu8Var2;
        yc7 yc7Var2;
        nu8 nu8Var;
        dj9 dj9Var;
        yc7 yc7Var3;
        Iterator it2;
        long j;
        String str4;
        String str5;
        String str6;
        HashMap map3;
        Object obj;
        yc7 yc7Var4;
        HashMap map4;
        String str7;
        String str8;
        String str9;
        yc7 yc7Var5;
        yc7 yc7Var6;
        nu8 nu8Var2;
        String str10;
        ArrayList arrayList2;
        Iterator it3;
        Object obj2;
        jv8 jv8Var4;
        int i3;
        long j2;
        Iterable iterable;
        Iterator it4;
        int i4;
        Iterator it5;
        yc7 yc7Var7;
        String str11;
        HashSet hashSet2;
        xu8 xu8Var3;
        int i5;
        long j3;
        tu8 tu8Var;
        HashMap map5;
        String str12;
        Map map6;
        jm1 jm1Var;
        String str13;
        xu8 xu8Var4;
        jv8 jv8Var5;
        long j4;
        int i6;
        long j5;
        yc7 yc7Var8;
        xu8 xu8Var5;
        String str14;
        long j6;
        Object objV;
        xu8 xu8Var6;
        nu8 nu8Var3;
        yc7 yc7Var9;
        jv8 jv8Var6;
        Map map7;
        yc7 yc7Var10;
        HashMap map8;
        tu8 tu8Var2;
        xu8 xu8Var7;
        long j7;
        Set setW1;
        Iterator it6;
        yc7 yc7Var11;
        Collection collection;
        jm1 jm1Var2;
        int i7;
        int i8;
        int size3;
        Collection collection2;
        long j8;
        int i9;
        jm1 jm1Var3;
        fk6 fk6Var;
        int i10;
        int i11;
        int i12;
        Iterator it7;
        int i13;
        xu8 xu8Var8;
        Map map9;
        fk6 fk6Var2;
        List list;
        Object obj3;
        zu8 zu8Var;
        long j9;
        List list2;
        int i14;
        int i15;
        jm1 jm1Var4;
        fk6 fk6Var3;
        int i16;
        Object obj4;
        zu8 zu8Var2;
        int i17;
        jv8 jv8Var7;
        nu8 nu8Var4;
        int i18;
        List list3;
        int i19;
        int i20;
        long j10;
        xu8 xu8Var9;
        int i21;
        yc7 yc7Var12;
        Map map10;
        fk6 fk6Var4;
        int i22;
        jv8 jv8Var8;
        int i23;
        int i24;
        jm1 jm1Var5;
        int i25;
        fk6 fk6Var5;
        nu8 nu8Var5;
        String str15;
        Map map11;
        long j11;
        yc7 yc7Var13;
        jv8 jv8Var9;
        int i26;
        List list4;
        Iterator it8;
        long j12;
        xu8 xu8Var10;
        jm1 jm1Var6;
        Map map12;
        int i27;
        HashSet hashSet3;
        int i28;
        int i29;
        fk6 fk6Var6;
        int i30;
        int i31;
        yc7 yc7Var14;
        Collection collection3;
        zu8 zu8Var3;
        List list5;
        Iterator it9;
        Map map13;
        int i32;
        int i33;
        jm1 jm1Var7;
        zu8 zu8Var4;
        zu8 zu8Var5;
        jv8 jv8Var10;
        Collection collection4;
        jv8 jv8Var11;
        long j13;
        int i34;
        Object objS;
        Iterator it10;
        Object objV2;
        jm1 jm1Var8;
        ArrayList arrayList3;
        int i35;
        jm1 jm1Var9;
        int i36;
        Collection collection5;
        Iterator it11;
        xu8 xu8Var11;
        long j14;
        int i37;
        yc7 yc7Var15;
        int i38;
        HashSet hashSet4;
        int i39;
        int i40;
        String strM0;
        fk6 fk6Var7;
        jm1 jm1Var10;
        Iterator it12;
        fk6 fk6Var8;
        Iterator it13;
        String str16;
        fk6 next;
        fk6 next2;
        jv8 jv8Var12;
        cv8 cv8Var;
        jm1 jm1Var11;
        long j15;
        String str17;
        int i41;
        int i42;
        int i43;
        Iterator it14;
        Object obj5;
        int i44;
        int i45;
        int i46;
        int i47;
        int i48;
        int i49;
        Iterator it15;
        long j16;
        int i50;
        int i51;
        jm1 jm1Var12;
        long j17;
        int i52;
        jv8 jv8Var13;
        jm1 jm1Var13;
        long j18;
        cv8 cv8Var2;
        int i53;
        Iterator it16;
        Object obj6;
        int i54;
        int i55;
        int i56;
        Collection collection6;
        int i57;
        int i58;
        int i59;
        jm1 jm1Var14;
        long j19;
        int i60;
        int i61;
        int i62;
        jv8 jv8Var14;
        Iterator it17;
        long j20;
        int i63;
        int i64;
        jv8 jv8Var15;
        dc dcVar;
        String str18;
        int i65;
        bu buVar;
        String str19;
        int i66;
        HashSet hashSet5;
        int i67;
        jv8 jv8Var16;
        int i68;
        int i69;
        long j21;
        yc7 yc7Var16;
        HashSet hashSet6;
        int i70;
        String str20;
        int i71;
        jm1 jm1Var15;
        int i72;
        long j22;
        int i73;
        jm1 jm1Var16;
        int i74;
        int i75;
        int i76;
        jm1 jm1Var17;
        int i77;
        int i78;
        String str21;
        long j23;
        fk6 fk6Var9;
        xu8 xu8Var12;
        Iterator it18;
        Collection collection7;
        Iterator it19;
        String str22;
        HashSet hashSet7;
        Iterator it20;
        yc7 yc7Var17;
        jm1 jm1Var18;
        HashSet hashSet8;
        jv8 jv8Var17;
        nu8 nu8Var6;
        int i79;
        long j24;
        int i80;
        yc7 yc7Var18;
        int i81;
        int i82;
        int i83;
        int i84;
        int i85;
        int i86;
        int i87;
        int i88;
        long j25;
        jm1 jm1Var19;
        String str23;
        String str24;
        Iterator it21;
        int i89;
        int i90;
        yu8 yu8Var;
        HashSet hashSet9;
        int i91;
        int i92;
        HashSet hashSet10;
        nu8 nu8Var7;
        Object objA;
        int i93;
        int i94;
        int i95;
        int i96;
        int i97;
        int i98;
        nu8 nu8Var8;
        jv8 jv8Var18;
        int i99;
        yc7 yc7Var19;
        int i100;
        long j26;
        Iterator it22;
        long j27;
        String str25;
        int i101;
        int i102;
        int i103;
        int i104;
        Iterator it23;
        Object objL;
        jm1 jm1Var20;
        HashSet hashSet11;
        jv8 jv8Var19;
        yc7 yc7Var20;
        Iterator it24;
        int size4;
        int i105;
        int size5;
        int i106;
        int size6;
        int i107;
        xu8 xu8Var13;
        int i108;
        jm1 jm1Var21;
        int i109;
        int i110;
        long j28;
        long j29;
        int i111;
        Iterator it25;
        int i112;
        yc7 yc7Var21;
        int i113;
        yc7 yc7Var22;
        yc7 yc7Var23;
        int i114;
        int i115;
        ArrayList arrayList4;
        int i116;
        int i117;
        int i118;
        int i119;
        long j30;
        long j31;
        jm1 jm1Var22;
        int i120;
        yc7 yc7Var24;
        int i121;
        xu8 xu8Var14;
        yc7 yc7Var25;
        if (fk1Var instanceof xu8) {
            xu8Var = (xu8) fk1Var;
            int i122 = xu8Var.M0;
            if ((i122 & Integer.MIN_VALUE) != 0) {
                xu8Var.M0 = i122 - Integer.MIN_VALUE;
            } else {
                xu8Var = new xu8(this, fk1Var);
            }
        }
        Object objM = xu8Var.K0;
        int i123 = xu8Var.M0;
        dj9 dj9Var2 = dj9.a;
        jm1 jm1Var23 = jm1.X;
        String str26 = "local:";
        String str27 = "@";
        String str28 = "VL";
        switch (i123) {
            case 0:
                x32.R(objM);
                nu8VarB = this.a.a().B();
                jCurrentTimeMillis = System.currentTimeMillis();
                yc7Var = new yc7();
                xu8Var.h0 = jv8Var;
                map2 = map;
                xu8Var.i0 = map2;
                xu8Var.j0 = str;
                xu8Var.k0 = nu8VarB;
                xu8Var.l0 = yc7Var;
                xu8Var.A0 = jCurrentTimeMillis;
                xu8Var.M0 = 1;
                objR = nu8VarB.r(xu8Var);
                if (objR != jm1Var23) {
                    jv8Var2 = jv8Var;
                    str2 = str;
                    hashSet = new HashSet((Collection) objR);
                    List list6 = jv8Var2.a;
                    long j32 = jCurrentTimeMillis;
                    ArrayList arrayList5 = new ArrayList();
                    it = list6.iterator();
                    while (it.hasNext()) {
                        Object next3 = it.next();
                        Iterator it26 = it;
                        kv8 kv8Var = (kv8) next3;
                        xu8 xu8Var15 = xu8Var;
                        String str29 = kv8Var.a;
                        yc7 yc7Var26 = yc7Var;
                        if (!rp8.e0(str29) && !zp8.N(str29, "local:", false) && !rp8.e0(kv8Var.b) && !hashSet.contains(str29)) {
                            arrayList5.add(next3);
                        }
                        it = it26;
                        yc7Var = yc7Var26;
                        xu8Var = xu8Var15;
                    }
                    xu8 xu8Var16 = xu8Var;
                    yc7 yc7Var27 = yc7Var;
                    HashSet hashSet12 = new HashSet();
                    ArrayList arrayList6 = new ArrayList();
                    size = arrayList5.size();
                    i = 0;
                    while (i < size) {
                        int i124 = size;
                        Object obj7 = arrayList5.get(i);
                        i++;
                        ArrayList arrayList7 = arrayList5;
                        if (hashSet12.add(((kv8) obj7).a)) {
                            arrayList6.add(obj7);
                        }
                        size = i124;
                        arrayList5 = arrayList7;
                    }
                    ArrayList arrayList8 = new ArrayList(j81.r0(arrayList6, 10));
                    size2 = arrayList6.size();
                    i2 = 0;
                    while (i2 < size2) {
                        Object obj8 = arrayList6.get(i2);
                        i2++;
                        kv8 kv8Var2 = (kv8) obj8;
                        int i125 = size2;
                        String str30 = kv8Var2.a;
                        String str31 = kv8Var2.b;
                        String str32 = kv8Var2.c;
                        String str33 = kv8Var2.d;
                        String str34 = str33 == null ? "" : str33;
                        String str35 = kv8Var2.f;
                        String str36 = kv8Var2.e;
                        Integer num = kv8Var2.g;
                        arrayList8.add(new xb8(str30, str31, str32, str34, str35, str36, (num == null || num.intValue() <= 0) ? null : num, kv8Var2.h, false, false, null, null, null, false, false, false, 524032));
                        size2 = i125;
                    }
                    yc7 yc7Var28 = new yc7();
                    Iterator it27 = i81.C0(arrayList8, 500).iterator();
                    arrayList = arrayList8;
                    jv8Var3 = jv8Var2;
                    str3 = "";
                    xu8Var2 = xu8Var16;
                    yc7Var2 = yc7Var28;
                    nu8Var = nu8VarB;
                    dj9Var = dj9Var2;
                    yc7Var3 = yc7Var27;
                    it2 = it27;
                    j = j32;
                    if (!it2.hasNext()) {
                        str7 = str27;
                        List list7 = (List) it2.next();
                        str8 = str28;
                        int i126 = yc7Var2.X;
                        xu8Var2.h0 = jv8Var3;
                        xu8Var2.i0 = map2;
                        xu8Var2.j0 = str2;
                        xu8Var2.k0 = nu8Var;
                        xu8Var2.l0 = yc7Var3;
                        xu8Var2.m0 = hashSet;
                        xu8Var2.n0 = arrayList;
                        xu8Var2.o0 = yc7Var2;
                        str9 = str26;
                        xu8Var2.p0 = null;
                        xu8Var2.q0 = it2;
                        xu8Var2.r0 = null;
                        xu8Var2.s0 = null;
                        xu8Var2.t0 = yc7Var2;
                        xu8Var2.A0 = j;
                        xu8Var2.C0 = i126;
                        xu8Var2.M0 = 2;
                        Iterator it28 = it2;
                        Object objV3 = sd0.V(xu8Var2, new rm8((Object) nu8Var, (Object) list7, (byte) 2), nu8Var.a, false, true);
                        if (objV3 != jm1Var23) {
                            yc7Var5 = yc7Var3;
                            yc7Var6 = yc7Var2;
                            nu8Var2 = nu8Var;
                            str10 = str2;
                            arrayList2 = arrayList;
                            it3 = it28;
                            obj2 = objV3;
                            long j33 = j;
                            jv8Var4 = jv8Var3;
                            xu8Var = xu8Var2;
                            i3 = i126;
                            j2 = j33;
                            iterable = (Iterable) obj2;
                            int i127 = i3;
                            if ((iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                                it4 = iterable.iterator();
                                i4 = 0;
                                while (it4.hasNext()) {
                                    if (((Number) it4.next()).longValue() != -1 && (i4 = i4 + 1) < 0) {
                                        r55.k0();
                                        throw null;
                                    }
                                }
                            } else {
                                i4 = 0;
                            }
                            yc7Var2.X = i127 + i4;
                            jv8Var3 = jv8Var4;
                            yc7Var2 = yc7Var6;
                            arrayList = arrayList2;
                            nu8Var = nu8Var2;
                            str28 = str8;
                            str27 = str7;
                            long j34 = j2;
                            xu8Var2 = xu8Var;
                            j = j34;
                            it2 = it3;
                            str2 = str10;
                            yc7Var3 = yc7Var5;
                            str26 = str9;
                            if (!it2.hasNext()) {
                                str4 = str26;
                                str5 = str27;
                                str6 = str28;
                                ArrayList arrayList9 = new ArrayList(j81.r0(arrayList, 10));
                                Iterator it29 = arrayList.iterator();
                                while (it29.hasNext()) {
                                    arrayList9.add(((xb8) it29.next()).a);
                                }
                                n81.v0(hashSet, arrayList9);
                                map3 = new HashMap();
                                xu8Var2.h0 = jv8Var3;
                                xu8Var2.i0 = map2;
                                xu8Var2.j0 = str2;
                                xu8Var2.k0 = nu8Var;
                                xu8Var2.l0 = yc7Var3;
                                xu8Var2.m0 = hashSet;
                                xu8Var2.n0 = null;
                                xu8Var2.o0 = yc7Var2;
                                xu8Var2.p0 = map3;
                                xu8Var2.q0 = map3;
                                xu8Var2.r0 = null;
                                xu8Var2.s0 = null;
                                xu8Var2.t0 = null;
                                xu8Var2.A0 = j;
                                xu8Var2.M0 = 3;
                                Object objJ = nu8Var.j(xu8Var2);
                                if (objJ != jm1Var23) {
                                    obj = objJ;
                                    yc7Var4 = yc7Var3;
                                    map4 = map3;
                                    for (ri4 ri4Var : (Iterable) obj) {
                                        map3.put(ri4Var.a, tt3.r0(ri4Var.b));
                                        j = j;
                                    }
                                    long j35 = j;
                                    List list8 = jv8Var3.b;
                                    HashSet hashSet13 = new HashSet();
                                    ArrayList arrayList10 = new ArrayList();
                                    for (Object obj9 : list8) {
                                        if (hashSet13.add(((tu8) obj9).a)) {
                                            arrayList10.add(obj9);
                                        }
                                    }
                                    yc7 yc7Var29 = yc7Var2;
                                    it5 = arrayList10.iterator();
                                    yc7Var7 = yc7Var29;
                                    HashSet hashSet14 = hashSet;
                                    str11 = str2;
                                    hashSet2 = hashSet14;
                                    xu8Var3 = xu8Var2;
                                    i5 = 0;
                                    j3 = j35;
                                    if (!it5.hasNext()) {
                                        tu8 tu8Var3 = (tu8) it5.next();
                                        String str37 = tu8Var3.a;
                                        jm1 jm1Var24 = jm1Var23;
                                        String str38 = str4;
                                        i6 = i5;
                                        if (!zp8.N(str37, str38, false)) {
                                            if (hashSet2.contains(str37)) {
                                                long j36 = j3;
                                                Long lR0 = tt3.r0(tu8Var3.b);
                                                if (lR0.longValue() <= 0) {
                                                    lR0 = null;
                                                }
                                                long jLongValue = lR0 != null ? lR0.longValue() : j36;
                                                Long l = (Long) map4.get(str37);
                                                if (l == null) {
                                                    xu8Var3.h0 = jv8Var3;
                                                    xu8Var3.i0 = map2;
                                                    xu8Var3.j0 = str11;
                                                    xu8Var3.k0 = nu8Var;
                                                    xu8Var3.l0 = yc7Var4;
                                                    xu8Var3.m0 = hashSet2;
                                                    xu8Var3.n0 = null;
                                                    xu8Var3.o0 = yc7Var7;
                                                    xu8Var3.p0 = map4;
                                                    xu8Var3.q0 = it5;
                                                    xu8Var3.r0 = tu8Var3;
                                                    xu8Var3.s0 = null;
                                                    HashMap map14 = map4;
                                                    str13 = str38;
                                                    j5 = j36;
                                                    xu8Var3.A0 = j5;
                                                    xu8Var3.C0 = i6;
                                                    xu8Var3.B0 = jLongValue;
                                                    xu8Var3.M0 = 4;
                                                    Object objI = nu8Var.i(str37, jLongValue, xu8Var3);
                                                    jm1Var = jm1Var24;
                                                    if (objI != jm1Var) {
                                                        map6 = map2;
                                                        tu8Var = tu8Var3;
                                                        str12 = str11;
                                                        map5 = map14;
                                                        xu8Var4 = xu8Var3;
                                                        jv8Var5 = jv8Var3;
                                                        long j37 = jLongValue;
                                                        yc7Var8 = yc7Var7;
                                                        j4 = j37;
                                                        xu8Var5 = xu8Var4;
                                                        map5.put(tu8Var.a, tt3.r0(j4));
                                                        i5 = i6 + 1;
                                                        jv8Var3 = jv8Var5;
                                                        yc7Var7 = yc7Var8;
                                                        xu8Var3 = xu8Var5;
                                                        j3 = j5;
                                                        jm1Var23 = jm1Var;
                                                        map4 = map5;
                                                        str11 = str12;
                                                        map2 = map6;
                                                        str4 = str13;
                                                        if (!it5.hasNext()) {
                                                            jm1Var = jm1Var23;
                                                            str14 = str4;
                                                            j6 = j3;
                                                            xu8Var3.h0 = jv8Var3;
                                                            xu8Var3.i0 = map2;
                                                            xu8Var3.j0 = str11;
                                                            xu8Var3.k0 = nu8Var;
                                                            xu8Var3.l0 = yc7Var4;
                                                            xu8Var3.m0 = hashSet2;
                                                            xu8Var3.n0 = null;
                                                            xu8Var3.o0 = yc7Var7;
                                                            xu8Var3.p0 = null;
                                                            xu8Var3.q0 = null;
                                                            xu8Var3.r0 = null;
                                                            xu8Var3.s0 = null;
                                                            xu8Var3.A0 = j6;
                                                            xu8Var3.C0 = i5;
                                                            xu8Var3.M0 = 6;
                                                            objV = sd0.V(xu8Var3, new mu8((byte) 5), nu8Var.a, true, false);
                                                            if (objV != jm1Var) {
                                                                xu8Var6 = xu8Var3;
                                                                nu8Var3 = nu8Var;
                                                                yc7Var9 = yc7Var7;
                                                                jv8Var6 = jv8Var3;
                                                                map7 = map2;
                                                                yc7Var10 = yc7Var4;
                                                                Collection collectionU1 = i81.u1((Collection) objV);
                                                                setW1 = i81.w1(map7.values());
                                                                it6 = jv8Var6.c.iterator();
                                                                yc7Var11 = yc7Var9;
                                                                xu8Var = xu8Var6;
                                                                collection = collectionU1;
                                                                jm1Var2 = jm1Var;
                                                                i7 = 0;
                                                                i8 = 0;
                                                                size3 = 0;
                                                                if (it6.hasNext()) {
                                                                    int i128 = i7;
                                                                    zu8Var = (zu8) it6.next();
                                                                    int i129 = i8;
                                                                    ArrayList arrayList11 = zu8Var.d;
                                                                    int i130 = i5;
                                                                    String str39 = zu8Var.b;
                                                                    String str40 = zu8Var.a;
                                                                    j13 = j6;
                                                                    ArrayList arrayList12 = new ArrayList();
                                                                    int size7 = arrayList11.size();
                                                                    Iterator it30 = it6;
                                                                    int i131 = 0;
                                                                    while (i131 < size7) {
                                                                        int i132 = size7;
                                                                        Object obj10 = arrayList11.get(i131);
                                                                        int i133 = i131 + 1;
                                                                        Collection collection8 = collection;
                                                                        ArrayList arrayList13 = arrayList11;
                                                                        String str41 = str14;
                                                                        if (!zp8.N((String) obj10, str41, false)) {
                                                                            arrayList12.add(obj10);
                                                                        }
                                                                        size7 = i132;
                                                                        i131 = i133;
                                                                        collection = collection8;
                                                                        str14 = str41;
                                                                        arrayList11 = arrayList13;
                                                                    }
                                                                    Collection collection9 = collection;
                                                                    String str42 = str14;
                                                                    ArrayList arrayList14 = new ArrayList();
                                                                    int size8 = arrayList12.size();
                                                                    int i134 = 0;
                                                                    while (i134 < size8) {
                                                                        int i135 = size8;
                                                                        Object obj11 = arrayList12.get(i134);
                                                                        i134++;
                                                                        ArrayList arrayList15 = arrayList12;
                                                                        boolean zContains = hashSet2.contains((String) obj11);
                                                                        if (!zContains) {
                                                                            yc7Var10.X++;
                                                                        }
                                                                        if (zContains) {
                                                                            arrayList14.add(obj11);
                                                                        }
                                                                        size8 = i135;
                                                                        arrayList12 = arrayList15;
                                                                    }
                                                                    List listE0 = i81.E0(arrayList14);
                                                                    String str43 = zu8Var.e;
                                                                    String str44 = str6;
                                                                    if (str43 != null) {
                                                                        strM0 = rp8.m0(str43, str44);
                                                                        if (rp8.e0(strM0)) {
                                                                        }
                                                                        if (strM0 == null) {
                                                                            Iterator it31 = collection9.iterator();
                                                                            while (true) {
                                                                                if (it31.hasNext()) {
                                                                                    next2 = it31.next();
                                                                                    Iterator it32 = it31;
                                                                                    fk6 fk6Var10 = (fk6) next2;
                                                                                    str14 = str42;
                                                                                    String str45 = fk6Var10.e;
                                                                                    if (!tt3.o0(str45 != null ? rp8.m0(str45, str44) : null, strM0) && !tt3.o0(rp8.m0(fk6Var10.a, str44), strM0)) {
                                                                                        it31 = it32;
                                                                                        str42 = str14;
                                                                                    }
                                                                                } else {
                                                                                    str14 = str42;
                                                                                    next2 = 0;
                                                                                }
                                                                            }
                                                                            fk6Var7 = next2;
                                                                        } else {
                                                                            str14 = str42;
                                                                            fk6Var7 = null;
                                                                        }
                                                                        if (fk6Var7 == null && !rp8.e0(str40)) {
                                                                            str16 = (String) map7.get(str40);
                                                                            if (str16 == null) {
                                                                                Iterator it33 = collection9.iterator();
                                                                                while (true) {
                                                                                    if (it33.hasNext()) {
                                                                                        next = it33.next();
                                                                                        Iterator it34 = it33;
                                                                                        if (!tt3.o0(((fk6) next).a, str16)) {
                                                                                            it33 = it34;
                                                                                        }
                                                                                    } else {
                                                                                        next = 0;
                                                                                    }
                                                                                }
                                                                                fk6Var7 = next;
                                                                            } else {
                                                                                fk6Var7 = null;
                                                                            }
                                                                        }
                                                                        int i136 = (rp8.e0(str40) && map7.containsKey(str40)) ? 0 : 1;
                                                                        if (fk6Var7 == null && i136 != 0 && !rp8.e0(str39)) {
                                                                            String string = rp8.D0(str39).toString();
                                                                            it12 = collection9.iterator();
                                                                            while (true) {
                                                                                if (it12.hasNext()) {
                                                                                    fk6Var8 = null;
                                                                                } else {
                                                                                    ?? next4 = it12.next();
                                                                                    it13 = it12;
                                                                                    fk6 fk6Var11 = (fk6) next4;
                                                                                    if (fk6Var11.f && !setW1.contains(fk6Var11.a) && zp8.G(rp8.D0(fk6Var11.b).toString(), string)) {
                                                                                        fk6Var8 = next4;
                                                                                    } else {
                                                                                        it12 = it13;
                                                                                    }
                                                                                }
                                                                            }
                                                                            fk6Var7 = fk6Var8;
                                                                        }
                                                                        if (fk6Var7 == null) {
                                                                            it8 = it30;
                                                                            collection3 = collection9;
                                                                            list4 = listE0;
                                                                            str6 = str44;
                                                                            int i137 = i136;
                                                                            int i138 = size3;
                                                                            String str46 = str14;
                                                                            String str47 = str46 + UUID.randomUUID();
                                                                            String string2 = rp8.D0(str39).toString();
                                                                            String str48 = rp8.e0(string2) ? str11 : string2;
                                                                            Long l2 = zu8Var.c;
                                                                            fk6 fk6Var12 = new fk6(str47, str48, null, null, null, false, false, l2 != null ? l2.longValue() : j13, j13, null, null, 1660);
                                                                            str14 = str46;
                                                                            xu8Var.h0 = jv8Var6;
                                                                            xu8Var.i0 = map7;
                                                                            xu8Var.j0 = str11;
                                                                            xu8Var.k0 = nu8Var3;
                                                                            xu8Var.l0 = yc7Var10;
                                                                            xu8Var.m0 = hashSet2;
                                                                            Map map15 = map7;
                                                                            xu8Var.n0 = null;
                                                                            xu8Var.o0 = yc7Var11;
                                                                            xu8Var.p0 = null;
                                                                            xu8Var.q0 = collection3;
                                                                            xu8Var.r0 = setW1;
                                                                            xu8Var.s0 = it8;
                                                                            xu8Var.t0 = zu8Var;
                                                                            xu8Var.u0 = list4;
                                                                            xu8Var.v0 = null;
                                                                            xu8Var.w0 = null;
                                                                            xu8Var.x0 = null;
                                                                            xu8Var.y0 = fk6Var12;
                                                                            xu8Var.z0 = null;
                                                                            xu8Var.A0 = j13;
                                                                            xu8Var.C0 = i130;
                                                                            xu8Var.D0 = i129;
                                                                            xu8Var.E0 = i128;
                                                                            xu8Var.F0 = i138;
                                                                            xu8Var.G0 = i137;
                                                                            xu8Var.M0 = 11;
                                                                            yc7 yc7Var30 = yc7Var11;
                                                                            HashSet hashSet15 = hashSet2;
                                                                            jm1Var7 = jm1Var2;
                                                                            if (sd0.V(xu8Var, new rm8((Object) nu8Var3, (Object) fk6Var12, (byte) 5), nu8Var3.a, false, true) != jm1Var7) {
                                                                                jm1Var6 = jm1Var7;
                                                                                j12 = j13;
                                                                                i31 = i129;
                                                                                fk6Var6 = fk6Var12;
                                                                                yc7Var14 = yc7Var30;
                                                                                i28 = i130;
                                                                                hashSet3 = hashSet15;
                                                                                zu8Var3 = zu8Var;
                                                                                xu8Var10 = xu8Var;
                                                                                map12 = map15;
                                                                                i27 = i128;
                                                                                i30 = i138;
                                                                                i29 = i137;
                                                                                list5 = list4;
                                                                                it9 = it8;
                                                                                if (list5.isEmpty()) {
                                                                                    i32 = i31;
                                                                                    i33 = i28;
                                                                                    zu8 zu8Var6 = zu8Var3;
                                                                                    ArrayList arrayList16 = new ArrayList(j81.r0(list5, 10));
                                                                                    int i139 = 0;
                                                                                    for (Object obj12 : list5) {
                                                                                        int i140 = i139 + 1;
                                                                                        if (i139 < 0) {
                                                                                            r55.l0();
                                                                                            throw null;
                                                                                        }
                                                                                        arrayList16.add(new jm6(i139, j12, fk6Var6.a, (String) obj12));
                                                                                        i139 = i140;
                                                                                    }
                                                                                    long j38 = j12;
                                                                                    xu8Var10.h0 = jv8Var6;
                                                                                    xu8Var10.i0 = map12;
                                                                                    xu8Var10.j0 = str11;
                                                                                    xu8Var10.k0 = nu8Var3;
                                                                                    xu8Var10.l0 = yc7Var10;
                                                                                    xu8Var10.m0 = hashSet3;
                                                                                    xu8Var10.n0 = null;
                                                                                    xu8Var10.o0 = yc7Var14;
                                                                                    xu8Var10.p0 = null;
                                                                                    xu8Var10.q0 = collection3;
                                                                                    xu8Var10.r0 = setW1;
                                                                                    xu8Var10.s0 = it9;
                                                                                    zu8Var5 = zu8Var6;
                                                                                    xu8Var10.t0 = zu8Var5;
                                                                                    xu8Var10.u0 = null;
                                                                                    xu8Var10.v0 = null;
                                                                                    xu8Var10.w0 = null;
                                                                                    xu8Var10.x0 = null;
                                                                                    xu8Var10.y0 = fk6Var6;
                                                                                    jv8Var10 = jv8Var6;
                                                                                    xu8Var10.A0 = j38;
                                                                                    j12 = j38;
                                                                                    xu8Var10.C0 = i33;
                                                                                    xu8Var10.D0 = i32;
                                                                                    xu8Var10.E0 = i27;
                                                                                    xu8Var10.F0 = i30;
                                                                                    xu8Var10.G0 = i29;
                                                                                    xu8Var10.M0 = 12;
                                                                                    map13 = map12;
                                                                                    Object objV4 = sd0.V(xu8Var10, new rm8((Object) nu8Var3, (Object) arrayList16, (byte) 8), nu8Var3.a, false, true);
                                                                                    jm1Var7 = jm1Var6;
                                                                                    if (objV4 != jm1Var7) {
                                                                                        objV4 = dj9Var;
                                                                                    }
                                                                                    if (objV4 != jm1Var7) {
                                                                                        collection4 = collection3;
                                                                                        collection3 = collection4;
                                                                                        zu8Var4 = zu8Var5;
                                                                                        jv8Var6 = jv8Var10;
                                                                                        i34 = i27;
                                                                                        i5 = i33;
                                                                                        collection3.add(fk6Var6);
                                                                                        jv8Var11 = jv8Var6;
                                                                                        xu8Var = xu8Var10;
                                                                                        size3 = i30;
                                                                                        j13 = j12;
                                                                                        zu8Var = zu8Var4;
                                                                                        yc7Var13 = yc7Var14;
                                                                                        map7 = map13;
                                                                                        hashSet2 = hashSet3;
                                                                                        collection = collection3;
                                                                                        i8 = i32 + 1;
                                                                                        if (!rp8.e0(zu8Var.a)) {
                                                                                            map7.put(zu8Var.a, fk6Var6.a);
                                                                                            setW1.add(fk6Var6.a);
                                                                                        }
                                                                                        jv8Var6 = jv8Var11;
                                                                                        jm1Var2 = jm1Var7;
                                                                                        i7 = i34;
                                                                                        yc7Var11 = yc7Var13;
                                                                                        it6 = it9;
                                                                                        j6 = j13;
                                                                                        if (it6.hasNext()) {
                                                                                            yc7 yc7Var31 = yc7Var11;
                                                                                            HashSet hashSet16 = hashSet2;
                                                                                            int i141 = i5;
                                                                                            i35 = i8;
                                                                                            jm1Var9 = jm1Var2;
                                                                                            i36 = size3;
                                                                                            collection5 = collection;
                                                                                            it11 = jv8Var6.d.iterator();
                                                                                            xu8Var11 = xu8Var;
                                                                                            j14 = j6;
                                                                                            i37 = i7;
                                                                                            yc7Var15 = yc7Var31;
                                                                                            i38 = i141;
                                                                                            hashSet4 = hashSet16;
                                                                                            i39 = 0;
                                                                                            i40 = 0;
                                                                                            int i142 = i36;
                                                                                            if (it11.hasNext()) {
                                                                                                cv8Var = (cv8) it11.next();
                                                                                                jm1 jm1Var25 = jm1Var9;
                                                                                                String str49 = cv8Var.a;
                                                                                                i70 = i39;
                                                                                                String str50 = cv8Var.c;
                                                                                                String str51 = cv8Var.b;
                                                                                                switch (str49.hashCode()) {
                                                                                                    case -1409097913:
                                                                                                        str20 = str51;
                                                                                                        i36 = i142;
                                                                                                        i71 = i37;
                                                                                                        jm1Var15 = jm1Var25;
                                                                                                        str17 = str6;
                                                                                                        i72 = i40;
                                                                                                        j22 = j14;
                                                                                                        break;
                                                                                                    case 92896879:
                                                                                                        i73 = i37;
                                                                                                        jm1Var16 = jm1Var25;
                                                                                                        i74 = i142;
                                                                                                        str17 = str6;
                                                                                                        i72 = i40;
                                                                                                        j22 = j14;
                                                                                                        if (str49.equals("album")) {
                                                                                                            xu8Var11.h0 = jv8Var6;
                                                                                                            xu8Var11.i0 = null;
                                                                                                            xu8Var11.j0 = null;
                                                                                                            xu8Var11.k0 = nu8Var3;
                                                                                                            xu8Var11.l0 = yc7Var10;
                                                                                                            xu8Var11.m0 = hashSet4;
                                                                                                            xu8Var11.n0 = null;
                                                                                                            xu8Var11.o0 = yc7Var15;
                                                                                                            xu8Var11.p0 = null;
                                                                                                            xu8Var11.q0 = collection5;
                                                                                                            xu8Var11.r0 = null;
                                                                                                            xu8Var11.s0 = it11;
                                                                                                            xu8Var11.t0 = cv8Var;
                                                                                                            xu8Var11.u0 = null;
                                                                                                            xu8Var11.v0 = null;
                                                                                                            xu8Var11.w0 = null;
                                                                                                            xu8Var11.x0 = null;
                                                                                                            xu8Var11.y0 = null;
                                                                                                            xu8Var11.z0 = null;
                                                                                                            xu8Var11.A0 = j22;
                                                                                                            xu8Var11.C0 = i38;
                                                                                                            xu8Var11.D0 = i35;
                                                                                                            xu8Var11.E0 = i73;
                                                                                                            xu8Var11.F0 = i74;
                                                                                                            xu8Var11.G0 = i72;
                                                                                                            xu8Var11.H0 = i70;
                                                                                                            xu8Var11.M0 = 13;
                                                                                                            Object objB = nu8Var3.b(str51, xu8Var11);
                                                                                                            if (objB == jm1Var16) {
                                                                                                                return jm1Var16;
                                                                                                            }
                                                                                                            jv8 jv8Var20 = jv8Var6;
                                                                                                            i44 = i70;
                                                                                                            obj5 = objB;
                                                                                                            it14 = it11;
                                                                                                            jv8Var12 = jv8Var20;
                                                                                                            j15 = j22;
                                                                                                            jm1Var11 = jm1Var16;
                                                                                                            i42 = i74;
                                                                                                            i41 = i73;
                                                                                                            i43 = i72;
                                                                                                            dcVar = (dc) obj5;
                                                                                                            if (dcVar != null && ((str18 = cv8Var.c) == null || rp8.e0(str18))) {
                                                                                                                jv8Var15 = jv8Var12;
                                                                                                                it11 = it14;
                                                                                                                i37 = i41;
                                                                                                                i64 = i42;
                                                                                                                i40 = i43;
                                                                                                                i39 = i44 + 1;
                                                                                                                jm1Var12 = jm1Var11;
                                                                                                            } else {
                                                                                                                if (dcVar != null) {
                                                                                                                    String str52 = cv8Var.b;
                                                                                                                    String str53 = cv8Var.c;
                                                                                                                    String str54 = str53 == null ? str3 : str53;
                                                                                                                    String str55 = cv8Var.d;
                                                                                                                    dc dcVar2 = new dc(str52, str54, str55 == null ? str3 : str55, null, cv8Var.g, cv8Var.e, cv8Var.f, null, tt3.r0(j15), j15, false, 1160);
                                                                                                                    int i143 = i42;
                                                                                                                    int i144 = i41;
                                                                                                                    long j39 = j15;
                                                                                                                    xu8Var11.h0 = jv8Var12;
                                                                                                                    xu8Var11.i0 = null;
                                                                                                                    xu8Var11.j0 = null;
                                                                                                                    xu8Var11.k0 = nu8Var3;
                                                                                                                    xu8Var11.l0 = yc7Var10;
                                                                                                                    xu8Var11.m0 = hashSet4;
                                                                                                                    xu8Var11.n0 = null;
                                                                                                                    xu8Var11.o0 = yc7Var15;
                                                                                                                    xu8Var11.p0 = null;
                                                                                                                    xu8Var11.q0 = collection5;
                                                                                                                    xu8Var11.r0 = null;
                                                                                                                    xu8Var11.s0 = it14;
                                                                                                                    xu8Var11.t0 = null;
                                                                                                                    xu8Var11.u0 = null;
                                                                                                                    xu8Var11.A0 = j39;
                                                                                                                    xu8Var11.C0 = i38;
                                                                                                                    xu8Var11.D0 = i35;
                                                                                                                    xu8Var11.E0 = i144;
                                                                                                                    xu8Var11.F0 = i143;
                                                                                                                    xu8Var11.G0 = i43;
                                                                                                                    xu8Var11.H0 = i44;
                                                                                                                    int i145 = i44;
                                                                                                                    xu8Var11.M0 = 14;
                                                                                                                    jm1Var10 = jm1Var11;
                                                                                                                    if (nu8Var3.e(dcVar2, xu8Var11) != jm1Var10) {
                                                                                                                        int i146 = i35;
                                                                                                                        it15 = it14;
                                                                                                                        i45 = i43;
                                                                                                                        i46 = i143;
                                                                                                                        j16 = j39;
                                                                                                                        i47 = i146;
                                                                                                                        i49 = i144;
                                                                                                                        i48 = i145;
                                                                                                                        i63 = i45 + 1;
                                                                                                                        j15 = j16;
                                                                                                                        i37 = i49;
                                                                                                                        i64 = i46;
                                                                                                                        jm1Var12 = jm1Var10;
                                                                                                                        i39 = i48;
                                                                                                                        jv8Var15 = jv8Var12;
                                                                                                                        it11 = it15;
                                                                                                                        i35 = i47;
                                                                                                                        i40 = i63;
                                                                                                                    }
                                                                                                                    return jm1Var10;
                                                                                                                }
                                                                                                                int i147 = i44;
                                                                                                                int i148 = i42;
                                                                                                                int i149 = i41;
                                                                                                                jm1 jm1Var26 = jm1Var11;
                                                                                                                long j40 = j15;
                                                                                                                if (dcVar.i == null) {
                                                                                                                    String str56 = cv8Var.b;
                                                                                                                    xu8Var11.h0 = jv8Var12;
                                                                                                                    xu8Var11.i0 = null;
                                                                                                                    xu8Var11.j0 = null;
                                                                                                                    xu8Var11.k0 = nu8Var3;
                                                                                                                    xu8Var11.l0 = yc7Var10;
                                                                                                                    xu8Var11.m0 = hashSet4;
                                                                                                                    xu8Var11.n0 = null;
                                                                                                                    xu8Var11.o0 = yc7Var15;
                                                                                                                    xu8Var11.p0 = null;
                                                                                                                    xu8Var11.q0 = collection5;
                                                                                                                    xu8Var11.r0 = null;
                                                                                                                    xu8Var11.s0 = it14;
                                                                                                                    xu8Var11.t0 = null;
                                                                                                                    xu8Var11.u0 = null;
                                                                                                                    xu8Var11.A0 = j40;
                                                                                                                    xu8Var11.C0 = i38;
                                                                                                                    xu8Var11.D0 = i35;
                                                                                                                    i52 = i149;
                                                                                                                    xu8Var11.E0 = i52;
                                                                                                                    xu8Var11.F0 = i148;
                                                                                                                    xu8Var11.G0 = i43;
                                                                                                                    jv8 jv8Var21 = jv8Var12;
                                                                                                                    xu8Var11.H0 = i147;
                                                                                                                    xu8Var11.M0 = 15;
                                                                                                                    Object objO = nu8Var3.o(str56, j40, xu8Var11);
                                                                                                                    jm1Var12 = jm1Var26;
                                                                                                                    if (objO == jm1Var12) {
                                                                                                                        return jm1Var12;
                                                                                                                    }
                                                                                                                    int i150 = i35;
                                                                                                                    it15 = it14;
                                                                                                                    i50 = i43;
                                                                                                                    i51 = i148;
                                                                                                                    j17 = j40;
                                                                                                                    i47 = i150;
                                                                                                                    jv8Var12 = jv8Var21;
                                                                                                                    i48 = i147;
                                                                                                                    i63 = i50 + 1;
                                                                                                                    j15 = j17;
                                                                                                                    i37 = i52;
                                                                                                                    i64 = i51;
                                                                                                                    i39 = i48;
                                                                                                                    jv8Var15 = jv8Var12;
                                                                                                                    it11 = it15;
                                                                                                                    i35 = i47;
                                                                                                                    i40 = i63;
                                                                                                                } else {
                                                                                                                    jm1Var12 = jm1Var26;
                                                                                                                    jv8Var15 = jv8Var12;
                                                                                                                    it11 = it14;
                                                                                                                    j15 = j40;
                                                                                                                    i64 = i148;
                                                                                                                    i37 = i149;
                                                                                                                    i40 = i43;
                                                                                                                    i39 = i147;
                                                                                                                }
                                                                                                            }
                                                                                                            i36 = i64;
                                                                                                            j14 = j15;
                                                                                                            jm1Var23 = jm1Var12;
                                                                                                            jv8Var6 = jv8Var15;
                                                                                                            jm1Var9 = jm1Var23;
                                                                                                            str6 = str17;
                                                                                                            int i1422 = i36;
                                                                                                            if (it11.hasNext()) {
                                                                                                                jm1Var10 = jm1Var9;
                                                                                                                int i151 = i39;
                                                                                                                i66 = i40;
                                                                                                                int i152 = i37;
                                                                                                                long j41 = j14;
                                                                                                                hashSet5 = new HashSet();
                                                                                                                xu8Var11.h0 = jv8Var6;
                                                                                                                jv8 jv8Var22 = jv8Var6;
                                                                                                                xu8Var11.i0 = null;
                                                                                                                xu8Var11.j0 = null;
                                                                                                                xu8Var11.k0 = nu8Var3;
                                                                                                                xu8Var11.l0 = yc7Var10;
                                                                                                                xu8Var11.m0 = hashSet4;
                                                                                                                xu8Var11.n0 = null;
                                                                                                                xu8Var11.o0 = yc7Var15;
                                                                                                                xu8Var11.p0 = null;
                                                                                                                xu8Var11.q0 = null;
                                                                                                                xu8Var11.r0 = null;
                                                                                                                xu8Var11.s0 = hashSet5;
                                                                                                                xu8Var11.t0 = hashSet5;
                                                                                                                xu8Var11.u0 = null;
                                                                                                                xu8Var11.v0 = null;
                                                                                                                xu8Var11.w0 = null;
                                                                                                                xu8Var11.x0 = null;
                                                                                                                xu8Var11.y0 = null;
                                                                                                                xu8Var11.z0 = null;
                                                                                                                xu8Var11.A0 = j41;
                                                                                                                xu8Var11.C0 = i38;
                                                                                                                xu8Var11.D0 = i35;
                                                                                                                xu8Var11.E0 = i152;
                                                                                                                xu8Var11.F0 = i1422;
                                                                                                                xu8Var11.G0 = i66;
                                                                                                                xu8Var11.H0 = i151;
                                                                                                                xu8Var11.M0 = 20;
                                                                                                                objM = nu8Var3.m(xu8Var11);
                                                                                                                if (objM != jm1Var10) {
                                                                                                                    i67 = i151;
                                                                                                                    jv8Var16 = jv8Var22;
                                                                                                                    i68 = i152;
                                                                                                                    i69 = i1422;
                                                                                                                    j21 = j41;
                                                                                                                    yc7Var16 = yc7Var15;
                                                                                                                    hashSet6 = hashSet5;
                                                                                                                    it19 = ((Iterable) objM).iterator();
                                                                                                                    while (it19.hasNext()) {
                                                                                                                        Iterator it35 = it19;
                                                                                                                        ff6 ff6Var = (ff6) it19.next();
                                                                                                                        HashSet hashSet17 = hashSet4;
                                                                                                                        int i153 = i66;
                                                                                                                        hashSet5.add(ff6Var.a + str5 + ff6Var.b);
                                                                                                                        it19 = it35;
                                                                                                                        i66 = i153;
                                                                                                                        i69 = i69;
                                                                                                                        hashSet4 = hashSet17;
                                                                                                                    }
                                                                                                                    HashSet hashSet18 = hashSet4;
                                                                                                                    int i154 = i66;
                                                                                                                    int i155 = i69;
                                                                                                                    str22 = str5;
                                                                                                                    hashSet7 = hashSet18;
                                                                                                                    it20 = jv8Var16.e.iterator();
                                                                                                                    yc7Var17 = yc7Var10;
                                                                                                                    jm1Var18 = jm1Var10;
                                                                                                                    hashSet8 = hashSet6;
                                                                                                                    jv8Var17 = jv8Var16;
                                                                                                                    nu8Var6 = nu8Var3;
                                                                                                                    i79 = i38;
                                                                                                                    j24 = j21;
                                                                                                                    i80 = i35;
                                                                                                                    yc7Var18 = yc7Var16;
                                                                                                                    i81 = i155;
                                                                                                                    i82 = i68;
                                                                                                                    i83 = i67;
                                                                                                                    i84 = 0;
                                                                                                                    i85 = i154;
                                                                                                                    if (!it20.hasNext()) {
                                                                                                                        int i156 = i85;
                                                                                                                        yu8 yu8Var2 = (yu8) it20.next();
                                                                                                                        int i157 = i81;
                                                                                                                        String str57 = yu8Var2.a;
                                                                                                                        int i158 = i82;
                                                                                                                        int i159 = i80;
                                                                                                                        String str58 = str14;
                                                                                                                        if (!zp8.N(str57, str58, false)) {
                                                                                                                            if (hashSet7.contains(str57)) {
                                                                                                                                long j42 = j24;
                                                                                                                                if (hashSet8.add(str57 + str22 + yu8Var2.b)) {
                                                                                                                                    ef6 ef6Var = new ef6(yu8Var2.b, yu8Var2.c, yu8Var2.a);
                                                                                                                                    xu8Var11.h0 = jv8Var17;
                                                                                                                                    xu8Var11.i0 = null;
                                                                                                                                    xu8Var11.j0 = null;
                                                                                                                                    xu8Var11.k0 = nu8Var6;
                                                                                                                                    xu8Var11.l0 = yc7Var17;
                                                                                                                                    xu8Var11.m0 = hashSet7;
                                                                                                                                    xu8Var11.n0 = null;
                                                                                                                                    xu8Var11.o0 = yc7Var18;
                                                                                                                                    xu8Var11.p0 = null;
                                                                                                                                    xu8Var11.q0 = null;
                                                                                                                                    xu8Var11.r0 = null;
                                                                                                                                    xu8Var11.s0 = hashSet8;
                                                                                                                                    xu8Var11.t0 = it20;
                                                                                                                                    xu8Var11.u0 = yu8Var2;
                                                                                                                                    xu8Var11.A0 = j42;
                                                                                                                                    xu8Var11.C0 = i79;
                                                                                                                                    xu8Var11.D0 = i159;
                                                                                                                                    str24 = str22;
                                                                                                                                    xu8Var11.E0 = i158;
                                                                                                                                    Iterator it36 = it20;
                                                                                                                                    xu8Var11.F0 = i157;
                                                                                                                                    HashSet hashSet19 = hashSet7;
                                                                                                                                    i86 = i156;
                                                                                                                                    xu8Var11.G0 = i86;
                                                                                                                                    int i160 = i83;
                                                                                                                                    xu8Var11.H0 = i160;
                                                                                                                                    str23 = str58;
                                                                                                                                    int i161 = i84;
                                                                                                                                    xu8Var11.I0 = i161;
                                                                                                                                    HashSet hashSet20 = hashSet8;
                                                                                                                                    xu8Var11.M0 = 21;
                                                                                                                                    jm1Var10 = jm1Var18;
                                                                                                                                    if (nu8Var6.g(ef6Var, xu8Var11) != jm1Var10) {
                                                                                                                                        i91 = i157;
                                                                                                                                        hashSet9 = hashSet20;
                                                                                                                                        i89 = i160;
                                                                                                                                        i90 = i158;
                                                                                                                                        jm1Var19 = jm1Var10;
                                                                                                                                        hashSet10 = hashSet19;
                                                                                                                                        it21 = it36;
                                                                                                                                        i87 = i159;
                                                                                                                                        i92 = i161;
                                                                                                                                        i88 = i79;
                                                                                                                                        yu8Var = yu8Var2;
                                                                                                                                        j25 = j42;
                                                                                                                                        int i162 = i86;
                                                                                                                                        String str59 = yu8Var.a;
                                                                                                                                        int i163 = i87;
                                                                                                                                        long j43 = yu8Var.c;
                                                                                                                                        long j44 = yu8Var.b;
                                                                                                                                        xu8Var11.h0 = jv8Var17;
                                                                                                                                        xu8Var11.i0 = null;
                                                                                                                                        xu8Var11.j0 = null;
                                                                                                                                        xu8Var11.k0 = nu8Var6;
                                                                                                                                        xu8Var11.l0 = yc7Var17;
                                                                                                                                        xu8Var11.m0 = hashSet10;
                                                                                                                                        xu8Var11.n0 = null;
                                                                                                                                        xu8Var11.o0 = yc7Var18;
                                                                                                                                        xu8Var11.p0 = null;
                                                                                                                                        xu8Var11.q0 = null;
                                                                                                                                        xu8Var11.r0 = null;
                                                                                                                                        xu8Var11.s0 = hashSet9;
                                                                                                                                        xu8Var11.t0 = it21;
                                                                                                                                        xu8Var11.u0 = null;
                                                                                                                                        xu8Var11.A0 = j25;
                                                                                                                                        i79 = i88;
                                                                                                                                        xu8Var11.C0 = i79;
                                                                                                                                        nu8Var7 = nu8Var6;
                                                                                                                                        xu8Var11.D0 = i163;
                                                                                                                                        xu8Var11.E0 = i90;
                                                                                                                                        xu8Var11.F0 = i91;
                                                                                                                                        xu8Var11.G0 = i162;
                                                                                                                                        xu8Var11.H0 = i89;
                                                                                                                                        int i164 = i92;
                                                                                                                                        xu8Var11.I0 = i164;
                                                                                                                                        xu8Var11.M0 = 22;
                                                                                                                                        xu8 xu8Var17 = xu8Var11;
                                                                                                                                        objA = nu8Var7.a(str59, j43, j44, xu8Var17);
                                                                                                                                        jm1Var17 = jm1Var19;
                                                                                                                                        if (objA != jm1Var17) {
                                                                                                                                            j24 = j25;
                                                                                                                                            i80 = i163;
                                                                                                                                            i93 = i164;
                                                                                                                                            xu8Var11 = xu8Var17;
                                                                                                                                            hashSet8 = hashSet9;
                                                                                                                                            it20 = it21;
                                                                                                                                            i82 = i90;
                                                                                                                                            i81 = i91;
                                                                                                                                            i85 = i162;
                                                                                                                                            i83 = i89;
                                                                                                                                            i84 = i93 + 1;
                                                                                                                                            str14 = str23;
                                                                                                                                            nu8Var6 = nu8Var7;
                                                                                                                                            jm1Var18 = jm1Var17;
                                                                                                                                            hashSet7 = hashSet10;
                                                                                                                                            str22 = str24;
                                                                                                                                            if (!it20.hasNext()) {
                                                                                                                                                i94 = i85;
                                                                                                                                                int i165 = i81;
                                                                                                                                                int i166 = i82;
                                                                                                                                                long j45 = j24;
                                                                                                                                                int i167 = i80;
                                                                                                                                                i95 = i84;
                                                                                                                                                int i168 = i83;
                                                                                                                                                jm1Var10 = jm1Var18;
                                                                                                                                                xu8Var11.h0 = jv8Var17;
                                                                                                                                                xu8Var11.i0 = null;
                                                                                                                                                xu8Var11.j0 = null;
                                                                                                                                                xu8Var11.k0 = nu8Var6;
                                                                                                                                                xu8Var11.l0 = yc7Var17;
                                                                                                                                                xu8Var11.m0 = null;
                                                                                                                                                xu8Var11.n0 = null;
                                                                                                                                                xu8Var11.o0 = yc7Var18;
                                                                                                                                                xu8Var11.p0 = null;
                                                                                                                                                xu8Var11.q0 = null;
                                                                                                                                                xu8Var11.r0 = null;
                                                                                                                                                xu8Var11.s0 = null;
                                                                                                                                                xu8Var11.t0 = null;
                                                                                                                                                xu8Var11.u0 = null;
                                                                                                                                                xu8Var11.A0 = j45;
                                                                                                                                                xu8Var11.C0 = i79;
                                                                                                                                                xu8Var11.D0 = i167;
                                                                                                                                                xu8Var11.E0 = i166;
                                                                                                                                                xu8Var11.F0 = i165;
                                                                                                                                                xu8Var11.G0 = i94;
                                                                                                                                                xu8Var11.H0 = i168;
                                                                                                                                                xu8Var11.I0 = i95;
                                                                                                                                                xu8Var11.M0 = 23;
                                                                                                                                                Object objP = nu8Var6.p(xu8Var11);
                                                                                                                                                if (objP != jm1Var10) {
                                                                                                                                                    i96 = i166;
                                                                                                                                                    xu8Var = xu8Var11;
                                                                                                                                                    i97 = i165;
                                                                                                                                                    i98 = i168;
                                                                                                                                                    nu8Var8 = nu8Var6;
                                                                                                                                                    jv8Var18 = jv8Var17;
                                                                                                                                                    objM = objP;
                                                                                                                                                    i99 = i167;
                                                                                                                                                    yc7Var19 = yc7Var17;
                                                                                                                                                    i100 = i79;
                                                                                                                                                    j26 = j45;
                                                                                                                                                    Iterable iterable2 = (Iterable) objM;
                                                                                                                                                    HashSet hashSet21 = new HashSet();
                                                                                                                                                    it23 = iterable2.iterator();
                                                                                                                                                    while (it23.hasNext()) {
                                                                                                                                                        int i169 = i95;
                                                                                                                                                        String lowerCase = rp8.D0((String) it23.next()).toString().toLowerCase(Locale.ROOT);
                                                                                                                                                        lowerCase.getClass();
                                                                                                                                                        hashSet21.add(lowerCase);
                                                                                                                                                        i95 = i169;
                                                                                                                                                        jm1Var10 = jm1Var10;
                                                                                                                                                    }
                                                                                                                                                    jm1 jm1Var27 = jm1Var10;
                                                                                                                                                    xu8Var.h0 = jv8Var18;
                                                                                                                                                    xu8Var.i0 = null;
                                                                                                                                                    xu8Var.j0 = null;
                                                                                                                                                    xu8Var.k0 = nu8Var8;
                                                                                                                                                    xu8Var.l0 = yc7Var19;
                                                                                                                                                    xu8Var.m0 = null;
                                                                                                                                                    xu8Var.n0 = null;
                                                                                                                                                    xu8Var.o0 = yc7Var18;
                                                                                                                                                    xu8Var.p0 = null;
                                                                                                                                                    xu8Var.q0 = null;
                                                                                                                                                    xu8Var.r0 = null;
                                                                                                                                                    xu8Var.s0 = null;
                                                                                                                                                    xu8Var.t0 = hashSet21;
                                                                                                                                                    xu8Var.A0 = j26;
                                                                                                                                                    xu8Var.C0 = i100;
                                                                                                                                                    xu8Var.D0 = i99;
                                                                                                                                                    xu8Var.E0 = i96;
                                                                                                                                                    xu8Var.F0 = i97;
                                                                                                                                                    xu8Var.G0 = i94;
                                                                                                                                                    xu8Var.H0 = i98;
                                                                                                                                                    xu8Var.I0 = i95;
                                                                                                                                                    xu8Var.M0 = 24;
                                                                                                                                                    objL = nu8Var8.l(xu8Var);
                                                                                                                                                    jv8 jv8Var23 = jv8Var18;
                                                                                                                                                    jm1Var20 = jm1Var27;
                                                                                                                                                    if (objL != jm1Var20) {
                                                                                                                                                        return jm1Var20;
                                                                                                                                                    }
                                                                                                                                                    yc7 yc7Var32 = yc7Var19;
                                                                                                                                                    hashSet11 = hashSet21;
                                                                                                                                                    jv8Var19 = jv8Var23;
                                                                                                                                                    yc7Var20 = yc7Var32;
                                                                                                                                                    Long l3 = (Long) objL;
                                                                                                                                                    long jLongValue2 = l3 == null ? l3.longValue() : j26;
                                                                                                                                                    yc7 yc7Var33 = new yc7();
                                                                                                                                                    List list9 = jv8Var19.f;
                                                                                                                                                    xu8 xu8Var18 = xu8Var;
                                                                                                                                                    int i170 = i98;
                                                                                                                                                    ArrayList arrayList17 = new ArrayList(j81.r0(list9, 10));
                                                                                                                                                    it24 = list9.iterator();
                                                                                                                                                    while (it24.hasNext()) {
                                                                                                                                                        um2.u((String) it24.next(), arrayList17);
                                                                                                                                                    }
                                                                                                                                                    ArrayList arrayList18 = new ArrayList();
                                                                                                                                                    size4 = arrayList17.size();
                                                                                                                                                    int i171 = i94;
                                                                                                                                                    i105 = 0;
                                                                                                                                                    while (i105 < size4) {
                                                                                                                                                        int i172 = size4;
                                                                                                                                                        Object obj13 = arrayList17.get(i105);
                                                                                                                                                        int i173 = i105 + 1;
                                                                                                                                                        String str60 = (String) obj13;
                                                                                                                                                        if (str60.length() > 0) {
                                                                                                                                                            arrayList4 = arrayList17;
                                                                                                                                                            int length = str60.length();
                                                                                                                                                            i116 = i173;
                                                                                                                                                            if (length <= 500) {
                                                                                                                                                                arrayList18.add(obj13);
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                            arrayList4 = arrayList17;
                                                                                                                                                            i116 = i173;
                                                                                                                                                        }
                                                                                                                                                        size4 = i172;
                                                                                                                                                        i105 = i116;
                                                                                                                                                        arrayList17 = arrayList4;
                                                                                                                                                    }
                                                                                                                                                    HashSet hashSet22 = new HashSet();
                                                                                                                                                    ArrayList arrayList19 = new ArrayList();
                                                                                                                                                    size5 = arrayList18.size();
                                                                                                                                                    int i174 = i97;
                                                                                                                                                    i106 = 0;
                                                                                                                                                    while (i106 < size5) {
                                                                                                                                                        int i175 = size5;
                                                                                                                                                        Object obj14 = arrayList18.get(i106);
                                                                                                                                                        int i176 = i106 + 1;
                                                                                                                                                        ArrayList arrayList20 = arrayList18;
                                                                                                                                                        String lowerCase2 = ((String) obj14).toLowerCase(Locale.ROOT);
                                                                                                                                                        lowerCase2.getClass();
                                                                                                                                                        if (hashSet22.add(lowerCase2)) {
                                                                                                                                                            arrayList19.add(obj14);
                                                                                                                                                        }
                                                                                                                                                        size5 = i175;
                                                                                                                                                        arrayList18 = arrayList20;
                                                                                                                                                        i106 = i176;
                                                                                                                                                    }
                                                                                                                                                    ArrayList arrayList21 = new ArrayList();
                                                                                                                                                    size6 = arrayList19.size();
                                                                                                                                                    i107 = 0;
                                                                                                                                                    while (i107 < size6) {
                                                                                                                                                        Object obj15 = arrayList19.get(i107);
                                                                                                                                                        i107++;
                                                                                                                                                        int i177 = size6;
                                                                                                                                                        ArrayList arrayList22 = arrayList19;
                                                                                                                                                        String lowerCase3 = ((String) obj15).toLowerCase(Locale.ROOT);
                                                                                                                                                        lowerCase3.getClass();
                                                                                                                                                        if (!hashSet11.contains(lowerCase3)) {
                                                                                                                                                            arrayList21.add(obj15);
                                                                                                                                                        }
                                                                                                                                                        size6 = i177;
                                                                                                                                                        arrayList19 = arrayList22;
                                                                                                                                                    }
                                                                                                                                                    xu8Var13 = xu8Var18;
                                                                                                                                                    i108 = i171;
                                                                                                                                                    jm1Var21 = jm1Var20;
                                                                                                                                                    i109 = i99;
                                                                                                                                                    i110 = i95;
                                                                                                                                                    j28 = j26;
                                                                                                                                                    j29 = jLongValue2;
                                                                                                                                                    i111 = i174;
                                                                                                                                                    it25 = arrayList21.iterator();
                                                                                                                                                    i112 = i96;
                                                                                                                                                    yc7Var21 = yc7Var18;
                                                                                                                                                    i113 = i100;
                                                                                                                                                    yc7Var22 = yc7Var33;
                                                                                                                                                    yc7Var23 = yc7Var20;
                                                                                                                                                    i114 = 0;
                                                                                                                                                    i115 = i170;
                                                                                                                                                    if (!it25.hasNext()) {
                                                                                                                                                        Object next5 = it25.next();
                                                                                                                                                        int i178 = i110;
                                                                                                                                                        int i179 = i114 + 1;
                                                                                                                                                        if (i114 < 0) {
                                                                                                                                                            r55.l0();
                                                                                                                                                            throw null;
                                                                                                                                                        }
                                                                                                                                                        int i180 = i115;
                                                                                                                                                        i117 = i111;
                                                                                                                                                        wr7 wr7Var = new wr7((String) next5, (j29 - 1) - i114);
                                                                                                                                                        xu8Var13.h0 = null;
                                                                                                                                                        xu8Var13.i0 = null;
                                                                                                                                                        xu8Var13.j0 = null;
                                                                                                                                                        xu8Var13.k0 = nu8Var8;
                                                                                                                                                        xu8Var13.l0 = yc7Var23;
                                                                                                                                                        xu8Var13.m0 = null;
                                                                                                                                                        xu8Var13.n0 = null;
                                                                                                                                                        xu8Var13.o0 = yc7Var21;
                                                                                                                                                        xu8Var13.p0 = null;
                                                                                                                                                        xu8Var13.q0 = null;
                                                                                                                                                        xu8Var13.r0 = null;
                                                                                                                                                        xu8Var13.s0 = null;
                                                                                                                                                        xu8Var13.t0 = null;
                                                                                                                                                        xu8Var13.u0 = yc7Var22;
                                                                                                                                                        xu8Var13.v0 = null;
                                                                                                                                                        xu8Var13.w0 = it25;
                                                                                                                                                        xu8Var13.x0 = null;
                                                                                                                                                        xu8Var13.y0 = null;
                                                                                                                                                        xu8Var13.A0 = j28;
                                                                                                                                                        xu8Var13.C0 = i113;
                                                                                                                                                        xu8Var13.D0 = i109;
                                                                                                                                                        xu8Var13.E0 = i112;
                                                                                                                                                        xu8Var13.F0 = i117;
                                                                                                                                                        i108 = i108;
                                                                                                                                                        xu8Var13.G0 = i108;
                                                                                                                                                        i118 = i180;
                                                                                                                                                        xu8Var13.H0 = i118;
                                                                                                                                                        i119 = i178;
                                                                                                                                                        xu8Var13.I0 = i119;
                                                                                                                                                        j30 = j28;
                                                                                                                                                        j31 = j29;
                                                                                                                                                        xu8Var13.B0 = j31;
                                                                                                                                                        xu8Var13.J0 = i179;
                                                                                                                                                        int i181 = i109;
                                                                                                                                                        xu8Var13.M0 = 25;
                                                                                                                                                        Object objH = nu8Var8.h(wr7Var, xu8Var13);
                                                                                                                                                        jm1Var22 = jm1Var21;
                                                                                                                                                        if (objH == jm1Var22) {
                                                                                                                                                            return jm1Var22;
                                                                                                                                                        }
                                                                                                                                                        i120 = i112;
                                                                                                                                                        yc7Var24 = yc7Var21;
                                                                                                                                                        i121 = i179;
                                                                                                                                                        xu8Var14 = xu8Var13;
                                                                                                                                                        yc7Var25 = yc7Var23;
                                                                                                                                                        objM = objH;
                                                                                                                                                        i109 = i181;
                                                                                                                                                        if (((Number) objM).longValue() == -1) {
                                                                                                                                                            yc7Var22.X++;
                                                                                                                                                        }
                                                                                                                                                        yc7Var23 = yc7Var25;
                                                                                                                                                        j29 = j31;
                                                                                                                                                        xu8Var13 = xu8Var14;
                                                                                                                                                        jm1Var21 = jm1Var22;
                                                                                                                                                        i115 = i118;
                                                                                                                                                        i110 = i119;
                                                                                                                                                        i114 = i121;
                                                                                                                                                        yc7Var21 = yc7Var24;
                                                                                                                                                        j28 = j30;
                                                                                                                                                        i112 = i120;
                                                                                                                                                        i111 = i117;
                                                                                                                                                        if (!it25.hasNext()) {
                                                                                                                                                            return new wh5(yc7Var21.X, i113, i109, i112, i111, i108, i115, i110, yc7Var22.X, yc7Var23.X);
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        return jm1Var17;
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    it22 = it20;
                                                                                                                                    str25 = str58;
                                                                                                                                    i101 = i159;
                                                                                                                                    i102 = i84;
                                                                                                                                    i103 = i83;
                                                                                                                                    i104 = i157;
                                                                                                                                    j27 = j42;
                                                                                                                                    str24 = str22;
                                                                                                                                    i81 = i104;
                                                                                                                                    i83 = i103;
                                                                                                                                    jm1Var18 = jm1Var18;
                                                                                                                                    hashSet8 = hashSet8;
                                                                                                                                    str14 = str25;
                                                                                                                                    it20 = it22;
                                                                                                                                    i85 = i156;
                                                                                                                                    i84 = i102;
                                                                                                                                    hashSet7 = hashSet7;
                                                                                                                                    i80 = i101;
                                                                                                                                    j24 = j27;
                                                                                                                                    i82 = i158;
                                                                                                                                    str22 = str24;
                                                                                                                                    if (!it20.hasNext()) {
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                yc7Var17.X++;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        it22 = it20;
                                                                                                                        j27 = j24;
                                                                                                                        str25 = str58;
                                                                                                                        i101 = i159;
                                                                                                                        i102 = i84;
                                                                                                                        i103 = i83;
                                                                                                                        i104 = i157;
                                                                                                                        str24 = str22;
                                                                                                                        i81 = i104;
                                                                                                                        i83 = i103;
                                                                                                                        jm1Var18 = jm1Var18;
                                                                                                                        hashSet8 = hashSet8;
                                                                                                                        str14 = str25;
                                                                                                                        it20 = it22;
                                                                                                                        i85 = i156;
                                                                                                                        i84 = i102;
                                                                                                                        hashSet7 = hashSet7;
                                                                                                                        i80 = i101;
                                                                                                                        j24 = j27;
                                                                                                                        i82 = i158;
                                                                                                                        str22 = str24;
                                                                                                                        if (!it20.hasNext()) {
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                                return jm1Var10;
                                                                                                            }
                                                                                                        }
                                                                                                        i71 = i73;
                                                                                                        jm1Var15 = jm1Var16;
                                                                                                        i36 = i74;
                                                                                                        i78 = i70 + 1;
                                                                                                        tt3.q0(i70);
                                                                                                        i37 = i71;
                                                                                                        j14 = j22;
                                                                                                        i40 = i72;
                                                                                                        jm1Var23 = jm1Var15;
                                                                                                        i39 = i78;
                                                                                                        jm1Var9 = jm1Var23;
                                                                                                        str6 = str17;
                                                                                                        int i14222 = i36;
                                                                                                        if (it11.hasNext()) {
                                                                                                        }
                                                                                                        break;
                                                                                                    case 738950403:
                                                                                                        i73 = i37;
                                                                                                        jm1Var16 = jm1Var25;
                                                                                                        i74 = i14222;
                                                                                                        str17 = str6;
                                                                                                        i72 = i40;
                                                                                                        j22 = j14;
                                                                                                        if (str49.equals("channel")) {
                                                                                                            str20 = str51;
                                                                                                            i71 = i73;
                                                                                                            jm1Var15 = jm1Var16;
                                                                                                            i36 = i74;
                                                                                                            xu8Var11.h0 = jv8Var6;
                                                                                                            xu8Var11.i0 = null;
                                                                                                            xu8Var11.j0 = null;
                                                                                                            xu8Var11.k0 = nu8Var3;
                                                                                                            xu8Var11.l0 = yc7Var10;
                                                                                                            xu8Var11.m0 = hashSet4;
                                                                                                            xu8Var11.n0 = null;
                                                                                                            xu8Var11.o0 = yc7Var15;
                                                                                                            xu8Var11.p0 = null;
                                                                                                            xu8Var11.q0 = collection5;
                                                                                                            xu8Var11.r0 = null;
                                                                                                            xu8Var11.s0 = it11;
                                                                                                            xu8Var11.t0 = cv8Var;
                                                                                                            xu8Var11.u0 = null;
                                                                                                            xu8Var11.v0 = null;
                                                                                                            xu8Var11.w0 = null;
                                                                                                            xu8Var11.x0 = null;
                                                                                                            xu8Var11.y0 = null;
                                                                                                            xu8Var11.z0 = null;
                                                                                                            xu8Var11.A0 = j22;
                                                                                                            xu8Var11.C0 = i38;
                                                                                                            xu8Var11.D0 = i35;
                                                                                                            xu8Var11.E0 = i71;
                                                                                                            i53 = i36;
                                                                                                            xu8Var11.F0 = i53;
                                                                                                            int i182 = i72;
                                                                                                            xu8Var11.G0 = i182;
                                                                                                            Iterator it37 = it11;
                                                                                                            xu8Var11.H0 = i70;
                                                                                                            xu8Var11.M0 = 16;
                                                                                                            Object objC = nu8Var3.c(str20, xu8Var11);
                                                                                                            Collection collection10 = collection5;
                                                                                                            jm1Var14 = jm1Var15;
                                                                                                            if (objC != jm1Var14) {
                                                                                                                j18 = j22;
                                                                                                                jm1Var13 = jm1Var14;
                                                                                                                cv8Var2 = cv8Var;
                                                                                                                i55 = i71;
                                                                                                                obj6 = objC;
                                                                                                                it16 = it37;
                                                                                                                i54 = i182;
                                                                                                                i56 = i70;
                                                                                                                jv8Var13 = jv8Var6;
                                                                                                                collection6 = collection10;
                                                                                                                buVar = (bu) obj6;
                                                                                                                if (buVar != null && ((str19 = cv8Var2.c) == null || rp8.e0(str19))) {
                                                                                                                    int i183 = i54;
                                                                                                                    i39 = i56 + 1;
                                                                                                                    i65 = i55;
                                                                                                                    i40 = i183;
                                                                                                                    collection5 = collection6;
                                                                                                                    jm1Var23 = jm1Var13;
                                                                                                                    jv8Var6 = jv8Var13;
                                                                                                                    it11 = it16;
                                                                                                                    i36 = i53;
                                                                                                                    j14 = j18;
                                                                                                                    i37 = i65;
                                                                                                                    jm1Var9 = jm1Var23;
                                                                                                                    str6 = str17;
                                                                                                                    int i142222 = i36;
                                                                                                                    if (it11.hasNext()) {
                                                                                                                    }
                                                                                                                } else if (buVar != null) {
                                                                                                                    String str61 = cv8Var2.b;
                                                                                                                    String str62 = cv8Var2.c;
                                                                                                                    bu buVar2 = new bu(str61, str62 == null ? str3 : str62, cv8Var2.e, false, tt3.r0(j18), j18, false, 72);
                                                                                                                    int i184 = i56;
                                                                                                                    int i185 = i54;
                                                                                                                    long j46 = j18;
                                                                                                                    xu8Var11.h0 = jv8Var13;
                                                                                                                    xu8Var11.i0 = null;
                                                                                                                    xu8Var11.j0 = null;
                                                                                                                    xu8Var11.k0 = nu8Var3;
                                                                                                                    xu8Var11.l0 = yc7Var10;
                                                                                                                    xu8Var11.m0 = hashSet4;
                                                                                                                    xu8Var11.n0 = null;
                                                                                                                    xu8Var11.o0 = yc7Var15;
                                                                                                                    xu8Var11.p0 = null;
                                                                                                                    xu8Var11.q0 = collection6;
                                                                                                                    xu8Var11.r0 = null;
                                                                                                                    xu8Var11.s0 = it16;
                                                                                                                    xu8Var11.t0 = null;
                                                                                                                    xu8Var11.u0 = null;
                                                                                                                    xu8Var11.A0 = j46;
                                                                                                                    xu8Var11.C0 = i38;
                                                                                                                    xu8Var11.D0 = i35;
                                                                                                                    xu8Var11.E0 = i55;
                                                                                                                    xu8Var11.F0 = i53;
                                                                                                                    xu8Var11.G0 = i185;
                                                                                                                    xu8Var11.H0 = i184;
                                                                                                                    xu8Var11.M0 = 17;
                                                                                                                    jm1Var14 = jm1Var13;
                                                                                                                    if (nu8Var3.f(buVar2, xu8Var11) != jm1Var14) {
                                                                                                                        i58 = i53;
                                                                                                                        j19 = j46;
                                                                                                                        i59 = i184;
                                                                                                                        i57 = i185;
                                                                                                                        int i186 = i55;
                                                                                                                        i40 = i57 + 1;
                                                                                                                        i65 = i186;
                                                                                                                        j18 = j19;
                                                                                                                        jm1Var23 = jm1Var14;
                                                                                                                        collection5 = collection6;
                                                                                                                        i53 = i58;
                                                                                                                        i39 = i59;
                                                                                                                        jv8Var6 = jv8Var13;
                                                                                                                        it11 = it16;
                                                                                                                        i36 = i53;
                                                                                                                        j14 = j18;
                                                                                                                        i37 = i65;
                                                                                                                        jm1Var9 = jm1Var23;
                                                                                                                        str6 = str17;
                                                                                                                        int i1422222 = i36;
                                                                                                                        if (it11.hasNext()) {
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    int i187 = i56;
                                                                                                                    int i188 = i54;
                                                                                                                    long j47 = j18;
                                                                                                                    if (buVar.e == null) {
                                                                                                                        String str63 = cv8Var2.b;
                                                                                                                        xu8Var11.h0 = jv8Var13;
                                                                                                                        xu8Var11.i0 = null;
                                                                                                                        xu8Var11.j0 = null;
                                                                                                                        xu8Var11.k0 = nu8Var3;
                                                                                                                        xu8Var11.l0 = yc7Var10;
                                                                                                                        xu8Var11.m0 = hashSet4;
                                                                                                                        xu8Var11.n0 = null;
                                                                                                                        xu8Var11.o0 = yc7Var15;
                                                                                                                        xu8Var11.p0 = null;
                                                                                                                        xu8Var11.q0 = collection6;
                                                                                                                        xu8Var11.r0 = null;
                                                                                                                        xu8Var11.s0 = it16;
                                                                                                                        xu8Var11.t0 = null;
                                                                                                                        xu8Var11.u0 = null;
                                                                                                                        xu8Var11.A0 = j47;
                                                                                                                        xu8Var11.C0 = i38;
                                                                                                                        xu8Var11.D0 = i35;
                                                                                                                        xu8Var11.E0 = i55;
                                                                                                                        xu8Var11.F0 = i53;
                                                                                                                        xu8Var11.G0 = i188;
                                                                                                                        jv8 jv8Var24 = jv8Var13;
                                                                                                                        xu8Var11.H0 = i187;
                                                                                                                        xu8Var11.M0 = 18;
                                                                                                                        Object objD = nu8Var3.d(str63, j47, xu8Var11);
                                                                                                                        jm1Var23 = jm1Var13;
                                                                                                                        if (objD != jm1Var23) {
                                                                                                                            jv8Var14 = jv8Var24;
                                                                                                                            i62 = i187;
                                                                                                                            i61 = i53;
                                                                                                                            it17 = it16;
                                                                                                                            i60 = i188;
                                                                                                                            j20 = j47;
                                                                                                                            int i189 = i55;
                                                                                                                            i40 = i60 + 1;
                                                                                                                            i65 = i189;
                                                                                                                            j18 = j20;
                                                                                                                            collection5 = collection6;
                                                                                                                            jv8Var6 = jv8Var14;
                                                                                                                            it11 = it17;
                                                                                                                            i53 = i61;
                                                                                                                            i39 = i62;
                                                                                                                            i36 = i53;
                                                                                                                            j14 = j18;
                                                                                                                            i37 = i65;
                                                                                                                            jm1Var9 = jm1Var23;
                                                                                                                            str6 = str17;
                                                                                                                            int i14222222 = i36;
                                                                                                                            if (it11.hasNext()) {
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        jv8 jv8Var25 = jv8Var13;
                                                                                                                        jm1Var23 = jm1Var13;
                                                                                                                        j18 = j47;
                                                                                                                        i65 = i55;
                                                                                                                        it11 = it16;
                                                                                                                        i40 = i188;
                                                                                                                        i39 = i187;
                                                                                                                        collection5 = collection6;
                                                                                                                        jv8Var6 = jv8Var25;
                                                                                                                        i36 = i53;
                                                                                                                        j14 = j18;
                                                                                                                        i37 = i65;
                                                                                                                        jm1Var9 = jm1Var23;
                                                                                                                        str6 = str17;
                                                                                                                        int i142222222 = i36;
                                                                                                                        if (it11.hasNext()) {
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            return jm1Var14;
                                                                                                        }
                                                                                                        i71 = i73;
                                                                                                        jm1Var15 = jm1Var16;
                                                                                                        i36 = i74;
                                                                                                        i78 = i70 + 1;
                                                                                                        tt3.q0(i70);
                                                                                                        i37 = i71;
                                                                                                        j14 = j22;
                                                                                                        i40 = i72;
                                                                                                        jm1Var23 = jm1Var15;
                                                                                                        i39 = i78;
                                                                                                        jm1Var9 = jm1Var23;
                                                                                                        str6 = str17;
                                                                                                        int i1422222222 = i36;
                                                                                                        if (it11.hasNext()) {
                                                                                                        }
                                                                                                        break;
                                                                                                    case 1879474642:
                                                                                                        if (str49.equals("playlist")) {
                                                                                                            String str64 = cv8Var.f;
                                                                                                            String str65 = str64 == null ? str51 : str64;
                                                                                                            String str66 = str6;
                                                                                                            String string3 = rp8.D0(rp8.m0(str65, str66)).toString();
                                                                                                            i75 = i40;
                                                                                                            if (string3.length() == 0 || tt3.o0(string3, "LM")) {
                                                                                                                i39 = i70 + 1;
                                                                                                                tt3.q0(i70);
                                                                                                                i36 = i1422222222;
                                                                                                                i40 = i75;
                                                                                                                jm1Var23 = jm1Var25;
                                                                                                                str17 = str66;
                                                                                                            } else {
                                                                                                                if (collection5 == null || !collection5.isEmpty()) {
                                                                                                                    Iterator it38 = collection5.iterator();
                                                                                                                    while (it38.hasNext()) {
                                                                                                                        Iterator it39 = it38;
                                                                                                                        fk6 fk6Var13 = (fk6) it38.next();
                                                                                                                        i36 = i1422222222;
                                                                                                                        if (!tt3.o0(rp8.m0(fk6Var13.a, str66), string3)) {
                                                                                                                            String str67 = fk6Var13.e;
                                                                                                                            if (!tt3.o0(str67 != null ? rp8.m0(str67, str66) : null, string3)) {
                                                                                                                                it38 = it39;
                                                                                                                                i1422222222 = i36;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        i39 = i70;
                                                                                                                        i40 = i75;
                                                                                                                        jm1Var23 = jm1Var25;
                                                                                                                        str17 = str66;
                                                                                                                    }
                                                                                                                }
                                                                                                                int i190 = i1422222222;
                                                                                                                if (str50 != null && !rp8.e0(str50)) {
                                                                                                                    fk6 fk6Var14 = new fk6(string3, str50, cv8Var.d, cv8Var.e, string3, false, false, j14, j14, null, null, 1600);
                                                                                                                    long j48 = j14;
                                                                                                                    xu8Var11.h0 = jv8Var6;
                                                                                                                    xu8Var11.i0 = null;
                                                                                                                    xu8Var11.j0 = null;
                                                                                                                    xu8Var11.k0 = nu8Var3;
                                                                                                                    xu8Var11.l0 = yc7Var10;
                                                                                                                    xu8Var11.m0 = hashSet4;
                                                                                                                    xu8Var11.n0 = null;
                                                                                                                    xu8Var11.o0 = yc7Var15;
                                                                                                                    xu8Var11.p0 = null;
                                                                                                                    xu8Var11.q0 = collection5;
                                                                                                                    xu8Var11.r0 = null;
                                                                                                                    xu8Var11.s0 = it11;
                                                                                                                    xu8Var11.t0 = null;
                                                                                                                    xu8Var11.u0 = null;
                                                                                                                    xu8Var11.v0 = fk6Var14;
                                                                                                                    xu8Var11.w0 = null;
                                                                                                                    xu8Var11.x0 = null;
                                                                                                                    xu8Var11.y0 = null;
                                                                                                                    xu8Var11.z0 = null;
                                                                                                                    xu8Var11.A0 = j48;
                                                                                                                    xu8Var11.C0 = i38;
                                                                                                                    xu8Var11.D0 = i35;
                                                                                                                    xu8Var11.E0 = i37;
                                                                                                                    xu8Var11.F0 = i190;
                                                                                                                    i77 = i37;
                                                                                                                    xu8Var11.G0 = i75;
                                                                                                                    xu8Var11.H0 = i70;
                                                                                                                    str21 = str66;
                                                                                                                    xu8Var11.M0 = 19;
                                                                                                                    i76 = i190;
                                                                                                                    jm1Var17 = jm1Var25;
                                                                                                                    if (sd0.V(xu8Var11, new rm8((Object) nu8Var3, (Object) fk6Var14, (byte) 5), nu8Var3.a, false, true) != jm1Var17) {
                                                                                                                        j23 = j48;
                                                                                                                        fk6Var9 = fk6Var14;
                                                                                                                        xu8Var12 = xu8Var11;
                                                                                                                        it18 = it11;
                                                                                                                        collection7 = collection5;
                                                                                                                        i78 = i70;
                                                                                                                        collection7.add(fk6Var9);
                                                                                                                        tt3.q0(i75);
                                                                                                                        collection5 = collection7;
                                                                                                                        it11 = it18;
                                                                                                                        xu8Var11 = xu8Var12;
                                                                                                                        j14 = j23;
                                                                                                                        i40 = i75 + 1;
                                                                                                                        str17 = str21;
                                                                                                                        i37 = i77;
                                                                                                                        i36 = i76;
                                                                                                                        jm1Var23 = jm1Var17;
                                                                                                                        i39 = i78;
                                                                                                                    }
                                                                                                                    return jm1Var17;
                                                                                                                }
                                                                                                                i76 = i190;
                                                                                                                jm1Var17 = jm1Var25;
                                                                                                                long j49 = j14;
                                                                                                                i77 = i37;
                                                                                                                i78 = i70 + 1;
                                                                                                                tt3.q0(i70);
                                                                                                                j14 = j49;
                                                                                                                str17 = str66;
                                                                                                                i40 = i75;
                                                                                                                i37 = i77;
                                                                                                                i36 = i76;
                                                                                                                jm1Var23 = jm1Var17;
                                                                                                                i39 = i78;
                                                                                                            }
                                                                                                            jm1Var9 = jm1Var23;
                                                                                                            str6 = str17;
                                                                                                            int i14222222222 = i36;
                                                                                                            if (it11.hasNext()) {
                                                                                                            }
                                                                                                        }
                                                                                                        break;
                                                                                                    default:
                                                                                                        i36 = i14222222222;
                                                                                                        i71 = i37;
                                                                                                        jm1Var15 = jm1Var25;
                                                                                                        str17 = str6;
                                                                                                        i72 = i40;
                                                                                                        j22 = j14;
                                                                                                        i78 = i70 + 1;
                                                                                                        tt3.q0(i70);
                                                                                                        i37 = i71;
                                                                                                        j14 = j22;
                                                                                                        i40 = i72;
                                                                                                        jm1Var23 = jm1Var15;
                                                                                                        i39 = i78;
                                                                                                        jm1Var9 = jm1Var23;
                                                                                                        str6 = str17;
                                                                                                        int i142222222222 = i36;
                                                                                                        if (it11.hasNext()) {
                                                                                                        }
                                                                                                        break;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    map13 = map12;
                                                                                    i32 = i31;
                                                                                    i33 = i28;
                                                                                    jm1Var7 = jm1Var6;
                                                                                    zu8Var4 = zu8Var3;
                                                                                    i34 = i27;
                                                                                    i5 = i33;
                                                                                    collection3.add(fk6Var6);
                                                                                    jv8Var11 = jv8Var6;
                                                                                    xu8Var = xu8Var10;
                                                                                    size3 = i30;
                                                                                    j13 = j12;
                                                                                    zu8Var = zu8Var4;
                                                                                    yc7Var13 = yc7Var14;
                                                                                    map7 = map13;
                                                                                    hashSet2 = hashSet3;
                                                                                    collection = collection3;
                                                                                    i8 = i32 + 1;
                                                                                    if (!rp8.e0(zu8Var.a)) {
                                                                                    }
                                                                                    jv8Var6 = jv8Var11;
                                                                                    jm1Var2 = jm1Var7;
                                                                                    i7 = i34;
                                                                                    yc7Var11 = yc7Var13;
                                                                                    it6 = it9;
                                                                                    j6 = j13;
                                                                                    if (it6.hasNext()) {
                                                                                    }
                                                                                }
                                                                            }
                                                                            return jm1Var7;
                                                                        }
                                                                        if (fk6Var7.f && !listE0.isEmpty()) {
                                                                            String str68 = fk6Var7.a;
                                                                            xu8Var.h0 = jv8Var6;
                                                                            xu8Var.i0 = map7;
                                                                            xu8Var.j0 = str11;
                                                                            xu8Var.k0 = nu8Var3;
                                                                            xu8Var.l0 = yc7Var10;
                                                                            xu8Var.m0 = hashSet2;
                                                                            xu8Var.n0 = null;
                                                                            xu8Var.o0 = yc7Var11;
                                                                            xu8Var.p0 = null;
                                                                            collection2 = collection9;
                                                                            xu8Var.q0 = collection2;
                                                                            xu8Var.r0 = setW1;
                                                                            str6 = str44;
                                                                            xu8Var.s0 = it30;
                                                                            xu8Var.t0 = zu8Var;
                                                                            xu8Var.u0 = listE0;
                                                                            list = listE0;
                                                                            xu8Var.v0 = null;
                                                                            xu8Var.w0 = fk6Var7;
                                                                            xu8Var.x0 = fk6Var7;
                                                                            xu8Var.y0 = null;
                                                                            xu8Var.z0 = null;
                                                                            fk6 fk6Var15 = fk6Var7;
                                                                            xu8Var.A0 = j13;
                                                                            xu8Var.C0 = i130;
                                                                            xu8Var.D0 = i129;
                                                                            xu8Var.E0 = i128;
                                                                            int i191 = size3;
                                                                            xu8Var.F0 = i191;
                                                                            xu8Var.G0 = i136;
                                                                            int i192 = i136;
                                                                            xu8Var.M0 = 7;
                                                                            Object objN = nu8Var3.n(str68, xu8Var);
                                                                            jm1Var10 = jm1Var2;
                                                                            if (objN != jm1Var10) {
                                                                                i13 = i192;
                                                                                jm1Var3 = jm1Var10;
                                                                                i10 = i128;
                                                                                j8 = j13;
                                                                                fk6Var = fk6Var15;
                                                                                i9 = i191;
                                                                                i11 = i129;
                                                                                obj3 = objN;
                                                                                fk6Var2 = fk6Var;
                                                                                xu8Var8 = xu8Var;
                                                                                map9 = map7;
                                                                                i12 = i130;
                                                                                it7 = it30;
                                                                                int i193 = i11;
                                                                                HashSet hashSetQ1 = i81.q1((Iterable) obj3);
                                                                                int i194 = i12;
                                                                                arrayList3 = new ArrayList();
                                                                                for (Object obj16 : list) {
                                                                                    fk6 fk6Var16 = fk6Var2;
                                                                                    zu8 zu8Var7 = zu8Var;
                                                                                    if (!hashSetQ1.contains((String) obj16)) {
                                                                                        arrayList3.add(obj16);
                                                                                    }
                                                                                    fk6Var2 = fk6Var16;
                                                                                    zu8Var = zu8Var7;
                                                                                }
                                                                                fk6 fk6Var17 = fk6Var2;
                                                                                zu8 zu8Var8 = zu8Var;
                                                                                if (arrayList3.isEmpty()) {
                                                                                    String str69 = fk6Var.a;
                                                                                    xu8Var8.h0 = jv8Var6;
                                                                                    xu8Var8.i0 = map9;
                                                                                    xu8Var8.j0 = str11;
                                                                                    xu8Var8.k0 = nu8Var3;
                                                                                    xu8Var8.l0 = yc7Var10;
                                                                                    xu8Var8.m0 = hashSet2;
                                                                                    xu8Var8.n0 = null;
                                                                                    xu8Var8.o0 = yc7Var11;
                                                                                    xu8Var8.p0 = null;
                                                                                    xu8Var8.q0 = collection2;
                                                                                    xu8Var8.r0 = setW1;
                                                                                    xu8Var8.s0 = it7;
                                                                                    zu8Var2 = zu8Var8;
                                                                                    xu8Var8.t0 = zu8Var2;
                                                                                    xu8Var8.u0 = null;
                                                                                    xu8Var8.v0 = null;
                                                                                    fk6Var3 = fk6Var17;
                                                                                    xu8Var8.w0 = fk6Var3;
                                                                                    xu8Var8.x0 = fk6Var;
                                                                                    jv8 jv8Var26 = jv8Var6;
                                                                                    xu8Var8.y0 = null;
                                                                                    xu8Var8.z0 = arrayList3;
                                                                                    long j50 = j8;
                                                                                    xu8Var8.A0 = j50;
                                                                                    j9 = j50;
                                                                                    xu8Var8.C0 = i194;
                                                                                    xu8Var8.D0 = i193;
                                                                                    xu8Var8.E0 = i10;
                                                                                    xu8Var8.F0 = i9;
                                                                                    xu8Var8.G0 = i13;
                                                                                    xu8Var8.M0 = 8;
                                                                                    Object objK = nu8Var3.k(str69, xu8Var8);
                                                                                    jm1Var8 = jm1Var3;
                                                                                    if (objK != jm1Var8) {
                                                                                        nu8 nu8Var9 = nu8Var3;
                                                                                        list2 = arrayList3;
                                                                                        obj4 = objK;
                                                                                        nu8Var4 = nu8Var9;
                                                                                        jm1Var4 = jm1Var8;
                                                                                        i14 = i13;
                                                                                        i17 = i9;
                                                                                        i18 = i10;
                                                                                        i16 = i194;
                                                                                        i15 = i193;
                                                                                        jv8Var7 = jv8Var26;
                                                                                        Integer num2 = (Integer) obj4;
                                                                                        int i195 = i16;
                                                                                        int iIntValue = (num2 == null ? num2.intValue() : -1) + 1;
                                                                                        fk6 fk6Var18 = fk6Var3;
                                                                                        zu8 zu8Var9 = zu8Var2;
                                                                                        ArrayList arrayList23 = new ArrayList(j81.r0(list2, 10));
                                                                                        it10 = list2.iterator();
                                                                                        int i196 = 0;
                                                                                        while (it10.hasNext()) {
                                                                                            Object next6 = it10.next();
                                                                                            int i197 = i196 + 1;
                                                                                            if (i196 < 0) {
                                                                                                r55.l0();
                                                                                                throw null;
                                                                                            }
                                                                                            arrayList23.add(new jm6(iIntValue + i196, j9, fk6Var.a, (String) next6));
                                                                                            it10 = it10;
                                                                                            i196 = i197;
                                                                                        }
                                                                                        long j51 = j9;
                                                                                        xu8Var8.h0 = jv8Var7;
                                                                                        xu8Var8.i0 = map9;
                                                                                        xu8Var8.j0 = str11;
                                                                                        xu8Var8.k0 = nu8Var4;
                                                                                        xu8Var8.l0 = yc7Var10;
                                                                                        xu8Var8.m0 = hashSet2;
                                                                                        xu8Var8.n0 = null;
                                                                                        xu8Var8.o0 = yc7Var11;
                                                                                        xu8Var8.p0 = null;
                                                                                        xu8Var8.q0 = collection2;
                                                                                        xu8Var8.r0 = setW1;
                                                                                        xu8Var8.s0 = it7;
                                                                                        zu8Var = zu8Var9;
                                                                                        xu8Var8.t0 = zu8Var;
                                                                                        xu8Var8.u0 = null;
                                                                                        xu8Var8.v0 = null;
                                                                                        xu8Var8.w0 = fk6Var18;
                                                                                        xu8Var8.x0 = fk6Var;
                                                                                        jv8 jv8Var27 = jv8Var7;
                                                                                        xu8Var8.y0 = null;
                                                                                        xu8Var8.z0 = list2;
                                                                                        Map map16 = map9;
                                                                                        xu8Var8.A0 = j51;
                                                                                        j10 = j51;
                                                                                        xu8Var8.C0 = i195;
                                                                                        int i198 = i15;
                                                                                        xu8Var8.D0 = i198;
                                                                                        xu8Var8.E0 = i18;
                                                                                        xu8Var8.F0 = i17;
                                                                                        int i199 = i14;
                                                                                        xu8Var8.G0 = i199;
                                                                                        xu8Var8.H0 = iIntValue;
                                                                                        xu8Var8.M0 = 9;
                                                                                        i19 = i198;
                                                                                        yc7 yc7Var34 = yc7Var11;
                                                                                        objV2 = sd0.V(xu8Var8, new rm8((Object) nu8Var4, (Object) arrayList23, (byte) 8), nu8Var4.a, false, true);
                                                                                        jm1Var8 = jm1Var4;
                                                                                        if (objV2 != jm1Var8) {
                                                                                            objV2 = dj9Var;
                                                                                        }
                                                                                        if (objV2 != jm1Var8) {
                                                                                            List list10 = list2;
                                                                                            xu8Var9 = xu8Var8;
                                                                                            list3 = list10;
                                                                                            jm1Var5 = jm1Var8;
                                                                                            fk6Var4 = fk6Var18;
                                                                                            jv8Var8 = jv8Var27;
                                                                                            map10 = map16;
                                                                                            yc7Var12 = yc7Var34;
                                                                                            i20 = i195;
                                                                                            i23 = i18;
                                                                                            i21 = i199;
                                                                                            i24 = i17;
                                                                                            i22 = iIntValue;
                                                                                            String str70 = fk6Var.a;
                                                                                            xu8Var9.h0 = jv8Var8;
                                                                                            xu8Var9.i0 = map10;
                                                                                            xu8Var9.j0 = str11;
                                                                                            xu8Var9.k0 = nu8Var4;
                                                                                            xu8Var9.l0 = yc7Var10;
                                                                                            xu8Var9.m0 = hashSet2;
                                                                                            xu8Var9.n0 = null;
                                                                                            xu8Var9.o0 = yc7Var12;
                                                                                            xu8Var9.p0 = null;
                                                                                            xu8Var9.q0 = collection2;
                                                                                            xu8Var9.r0 = setW1;
                                                                                            xu8Var9.s0 = it7;
                                                                                            xu8Var9.t0 = zu8Var;
                                                                                            xu8Var9.u0 = null;
                                                                                            xu8Var9.v0 = null;
                                                                                            xu8Var9.w0 = fk6Var4;
                                                                                            xu8Var9.x0 = null;
                                                                                            xu8Var9.y0 = null;
                                                                                            xu8Var9.z0 = list3;
                                                                                            jv8Var9 = jv8Var8;
                                                                                            Map map17 = map10;
                                                                                            long j52 = j10;
                                                                                            xu8Var9.A0 = j52;
                                                                                            yc7Var13 = yc7Var12;
                                                                                            xu8Var9.C0 = i20;
                                                                                            xu8Var9.D0 = i19;
                                                                                            xu8Var9.E0 = i23;
                                                                                            xu8Var9.F0 = i24;
                                                                                            xu8Var9.G0 = i21;
                                                                                            xu8Var9.H0 = i22;
                                                                                            xu8Var9.M0 = 10;
                                                                                            objS = nu8Var4.s(str70, j52, xu8Var9);
                                                                                            jm1Var23 = jm1Var5;
                                                                                            if (objS != jm1Var23) {
                                                                                                nu8Var5 = nu8Var4;
                                                                                                str15 = str11;
                                                                                                i26 = i24;
                                                                                                i25 = i23;
                                                                                                map11 = map17;
                                                                                                j11 = j52;
                                                                                                fk6Var5 = fk6Var4;
                                                                                                xu8Var = xu8Var9;
                                                                                                size3 = list3.size() + i26;
                                                                                                jv8Var11 = jv8Var9;
                                                                                                fk6Var6 = fk6Var5;
                                                                                                nu8Var3 = nu8Var5;
                                                                                                str11 = str15;
                                                                                                map7 = map11;
                                                                                                j13 = j11;
                                                                                                i5 = i20;
                                                                                                i34 = i25 + 1;
                                                                                                jm1Var7 = jm1Var23;
                                                                                                it9 = it7;
                                                                                                collection = collection2;
                                                                                                i8 = i19;
                                                                                                if (!rp8.e0(zu8Var.a)) {
                                                                                                }
                                                                                                jv8Var6 = jv8Var11;
                                                                                                jm1Var2 = jm1Var7;
                                                                                                i7 = i34;
                                                                                                yc7Var11 = yc7Var13;
                                                                                                it6 = it9;
                                                                                                j6 = j13;
                                                                                                if (it6.hasNext()) {
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    return jm1Var8;
                                                                                }
                                                                                zu8Var = zu8Var8;
                                                                                map7 = map9;
                                                                                fk6Var6 = fk6Var17;
                                                                                xu8Var = xu8Var8;
                                                                                size3 = i9;
                                                                                i34 = i10;
                                                                                i5 = i194;
                                                                                jv8Var11 = jv8Var6;
                                                                                j13 = j8;
                                                                                yc7Var13 = yc7Var11;
                                                                                it9 = it7;
                                                                                collection = collection2;
                                                                                jm1Var7 = jm1Var3;
                                                                                i8 = i193;
                                                                                if (!rp8.e0(zu8Var.a)) {
                                                                                }
                                                                                jv8Var6 = jv8Var11;
                                                                                jm1Var2 = jm1Var7;
                                                                                i7 = i34;
                                                                                yc7Var11 = yc7Var13;
                                                                                it6 = it9;
                                                                                j6 = j13;
                                                                                if (it6.hasNext()) {
                                                                                }
                                                                            }
                                                                            return jm1Var10;
                                                                        }
                                                                        str6 = str44;
                                                                        jv8Var11 = jv8Var6;
                                                                        yc7Var13 = yc7Var11;
                                                                        i5 = i130;
                                                                        size3 = size3;
                                                                        jm1Var7 = jm1Var2;
                                                                        collection = collection9;
                                                                        i34 = i128;
                                                                        it9 = it30;
                                                                        i8 = i129;
                                                                        fk6Var6 = fk6Var7;
                                                                        if (!rp8.e0(zu8Var.a)) {
                                                                        }
                                                                        jv8Var6 = jv8Var11;
                                                                        jm1Var2 = jm1Var7;
                                                                        i7 = i34;
                                                                        yc7Var11 = yc7Var13;
                                                                        it6 = it9;
                                                                        j6 = j13;
                                                                        if (it6.hasNext()) {
                                                                        }
                                                                    }
                                                                    strM0 = null;
                                                                    if (strM0 == null) {
                                                                    }
                                                                    if (fk6Var7 == null) {
                                                                        str16 = (String) map7.get(str40);
                                                                        if (str16 == null) {
                                                                        }
                                                                    }
                                                                    if (rp8.e0(str40)) {
                                                                    }
                                                                    if (fk6Var7 == null) {
                                                                        String string4 = rp8.D0(str39).toString();
                                                                        it12 = collection9.iterator();
                                                                        while (true) {
                                                                            if (it12.hasNext()) {
                                                                            }
                                                                            it12 = it13;
                                                                        }
                                                                        fk6Var7 = fk6Var8;
                                                                    }
                                                                    if (fk6Var7 == null) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    map8 = map4;
                                                    str13 = str38;
                                                    i5 = i6;
                                                    j5 = j36;
                                                    jm1Var = jm1Var24;
                                                    if (jLongValue < l.longValue()) {
                                                        xu8Var3.h0 = jv8Var3;
                                                        xu8Var3.i0 = map2;
                                                        xu8Var3.j0 = str11;
                                                        xu8Var3.k0 = nu8Var;
                                                        xu8Var3.l0 = yc7Var4;
                                                        xu8Var3.m0 = hashSet2;
                                                        HashSet hashSet23 = hashSet2;
                                                        xu8Var3.n0 = null;
                                                        xu8Var3.o0 = yc7Var7;
                                                        xu8Var3.p0 = map8;
                                                        xu8Var3.q0 = it5;
                                                        xu8Var3.r0 = tu8Var3;
                                                        xu8Var3.s0 = null;
                                                        xu8Var3.A0 = j5;
                                                        xu8Var3.C0 = i5;
                                                        xu8Var3.B0 = jLongValue;
                                                        xu8Var3.M0 = 5;
                                                        if (nu8Var.q(str37, jLongValue, xu8Var3) != jm1Var) {
                                                            map6 = map2;
                                                            tu8Var2 = tu8Var3;
                                                            hashSet2 = hashSet23;
                                                            str12 = str11;
                                                            map5 = map8;
                                                            xu8Var7 = xu8Var3;
                                                            jv8Var5 = jv8Var3;
                                                            long j53 = jLongValue;
                                                            yc7Var8 = yc7Var7;
                                                            j7 = j53;
                                                            xu8Var5 = xu8Var7;
                                                            map5.put(tu8Var2.a, tt3.r0(j7));
                                                            jv8Var3 = jv8Var5;
                                                            yc7Var7 = yc7Var8;
                                                            xu8Var3 = xu8Var5;
                                                            j3 = j5;
                                                            jm1Var23 = jm1Var;
                                                            map4 = map5;
                                                            str11 = str12;
                                                            map2 = map6;
                                                            str4 = str13;
                                                            if (!it5.hasNext()) {
                                                            }
                                                        }
                                                    }
                                                    j3 = j5;
                                                    jm1Var23 = jm1Var;
                                                    hashSet2 = hashSet2;
                                                    map4 = map8;
                                                    str4 = str13;
                                                    if (!it5.hasNext()) {
                                                    }
                                                }
                                            } else {
                                                yc7Var4.X++;
                                            }
                                        }
                                        map8 = map4;
                                        str13 = str38;
                                        i5 = i6;
                                        jm1Var = jm1Var24;
                                        j5 = j3;
                                        j3 = j5;
                                        jm1Var23 = jm1Var;
                                        hashSet2 = hashSet2;
                                        map4 = map8;
                                        str4 = str13;
                                        if (!it5.hasNext()) {
                                        }
                                    }
                                    return jm1Var;
                                }
                            }
                        }
                    }
                }
                return jm1Var23;
            case 1:
                objR = objM;
                jCurrentTimeMillis = xu8Var.A0;
                yc7Var = xu8Var.l0;
                nu8VarB = xu8Var.k0;
                str2 = xu8Var.j0;
                map2 = xu8Var.i0;
                jv8Var2 = xu8Var.h0;
                x32.R(objR);
                hashSet = new HashSet((Collection) objR);
                List list62 = jv8Var2.a;
                long j322 = jCurrentTimeMillis;
                ArrayList arrayList52 = new ArrayList();
                it = list62.iterator();
                while (it.hasNext()) {
                }
                xu8 xu8Var162 = xu8Var;
                yc7 yc7Var272 = yc7Var;
                HashSet hashSet122 = new HashSet();
                ArrayList arrayList62 = new ArrayList();
                size = arrayList52.size();
                i = 0;
                while (i < size) {
                }
                ArrayList arrayList82 = new ArrayList(j81.r0(arrayList62, 10));
                size2 = arrayList62.size();
                i2 = 0;
                while (i2 < size2) {
                }
                yc7 yc7Var282 = new yc7();
                Iterator it272 = i81.C0(arrayList82, 500).iterator();
                arrayList = arrayList82;
                jv8Var3 = jv8Var2;
                str3 = "";
                xu8Var2 = xu8Var162;
                yc7Var2 = yc7Var282;
                nu8Var = nu8VarB;
                dj9Var = dj9Var2;
                yc7Var3 = yc7Var272;
                it2 = it272;
                j = j322;
                if (!it2.hasNext()) {
                }
                return jm1Var23;
            case 2:
                obj2 = objM;
                int i200 = xu8Var.C0;
                j2 = xu8Var.A0;
                yc7 yc7Var35 = (yc7) xu8Var.t0;
                it3 = (Iterator) xu8Var.q0;
                yc7 yc7Var36 = xu8Var.o0;
                ?? r11 = xu8Var.n0;
                hashSet = xu8Var.m0;
                yc7 yc7Var37 = xu8Var.l0;
                nu8 nu8Var10 = xu8Var.k0;
                String str71 = xu8Var.j0;
                Map map18 = xu8Var.i0;
                jv8 jv8Var28 = xu8Var.h0;
                x32.R(obj2);
                jv8Var4 = jv8Var28;
                i3 = i200;
                dj9Var = dj9Var2;
                str10 = str71;
                str7 = "@";
                yc7Var6 = yc7Var36;
                map2 = map18;
                str9 = "local:";
                yc7Var5 = yc7Var37;
                str3 = "";
                arrayList2 = r11;
                yc7Var2 = yc7Var35;
                str8 = "VL";
                nu8Var2 = nu8Var10;
                iterable = (Iterable) obj2;
                int i1272 = i3;
                if (iterable instanceof Collection) {
                    break;
                }
                it4 = iterable.iterator();
                i4 = 0;
                while (it4.hasNext()) {
                }
                yc7Var2.X = i1272 + i4;
                jv8Var3 = jv8Var4;
                yc7Var2 = yc7Var6;
                arrayList = arrayList2;
                nu8Var = nu8Var2;
                str28 = str8;
                str27 = str7;
                long j342 = j2;
                xu8Var2 = xu8Var;
                j = j342;
                it2 = it3;
                str2 = str10;
                yc7Var3 = yc7Var5;
                str26 = str9;
                if (!it2.hasNext()) {
                }
                return jm1Var23;
            case 3:
                obj = objM;
                long j54 = xu8Var.A0;
                HashMap map19 = (HashMap) xu8Var.q0;
                HashMap map20 = xu8Var.p0;
                yc7 yc7Var38 = xu8Var.o0;
                HashSet hashSet24 = xu8Var.m0;
                yc7 yc7Var39 = xu8Var.l0;
                nu8 nu8Var11 = xu8Var.k0;
                String str72 = xu8Var.j0;
                Map map21 = xu8Var.i0;
                jv8Var3 = xu8Var.h0;
                x32.R(obj);
                str4 = "local:";
                str5 = "@";
                yc7Var4 = yc7Var39;
                yc7Var2 = yc7Var38;
                str2 = str72;
                str6 = "VL";
                map2 = map21;
                xu8Var2 = xu8Var;
                j = j54;
                dj9Var = dj9Var2;
                str3 = "";
                nu8Var = nu8Var11;
                map4 = map20;
                hashSet = hashSet24;
                map3 = map19;
                while (r9.hasNext()) {
                }
                long j352 = j;
                List list82 = jv8Var3.b;
                HashSet hashSet132 = new HashSet();
                ArrayList arrayList102 = new ArrayList();
                while (r1.hasNext()) {
                }
                yc7 yc7Var292 = yc7Var2;
                it5 = arrayList102.iterator();
                yc7Var7 = yc7Var292;
                HashSet hashSet142 = hashSet;
                str11 = str2;
                hashSet2 = hashSet142;
                xu8Var3 = xu8Var2;
                i5 = 0;
                j3 = j352;
                if (!it5.hasNext()) {
                }
                return jm1Var;
            case 4:
                long j55 = xu8Var.B0;
                int i201 = xu8Var.C0;
                long j56 = xu8Var.A0;
                tu8Var = (tu8) xu8Var.r0;
                it5 = (Iterator) xu8Var.q0;
                map5 = xu8Var.p0;
                yc7 yc7Var40 = xu8Var.o0;
                HashSet hashSet25 = xu8Var.m0;
                yc7 yc7Var41 = xu8Var.l0;
                nu8 nu8Var12 = xu8Var.k0;
                str12 = xu8Var.j0;
                map6 = xu8Var.i0;
                jv8 jv8Var29 = xu8Var.h0;
                x32.R(objM);
                jm1Var = jm1Var23;
                str13 = "local:";
                yc7Var4 = yc7Var41;
                str5 = "@";
                xu8Var4 = xu8Var;
                jv8Var5 = jv8Var29;
                hashSet2 = hashSet25;
                j4 = j55;
                dj9Var = dj9Var2;
                str3 = "";
                nu8Var = nu8Var12;
                i6 = i201;
                j5 = j56;
                yc7Var8 = yc7Var40;
                str6 = "VL";
                xu8Var5 = xu8Var4;
                map5.put(tu8Var.a, tt3.r0(j4));
                i5 = i6 + 1;
                jv8Var3 = jv8Var5;
                yc7Var7 = yc7Var8;
                xu8Var3 = xu8Var5;
                j3 = j5;
                jm1Var23 = jm1Var;
                map4 = map5;
                str11 = str12;
                map2 = map6;
                str4 = str13;
                if (!it5.hasNext()) {
                }
                return jm1Var;
            case 5:
                long j57 = xu8Var.B0;
                int i202 = xu8Var.C0;
                long j58 = xu8Var.A0;
                tu8Var2 = (tu8) xu8Var.r0;
                it5 = (Iterator) xu8Var.q0;
                map5 = xu8Var.p0;
                yc7 yc7Var42 = xu8Var.o0;
                HashSet hashSet26 = xu8Var.m0;
                yc7 yc7Var43 = xu8Var.l0;
                nu8 nu8Var13 = xu8Var.k0;
                str12 = xu8Var.j0;
                map6 = xu8Var.i0;
                jv8 jv8Var30 = xu8Var.h0;
                x32.R(objM);
                jm1Var = jm1Var23;
                str13 = "local:";
                yc7Var4 = yc7Var43;
                str5 = "@";
                i5 = i202;
                yc7Var8 = yc7Var42;
                str6 = "VL";
                xu8Var7 = xu8Var;
                jv8Var5 = jv8Var30;
                hashSet2 = hashSet26;
                j7 = j57;
                dj9Var = dj9Var2;
                str3 = "";
                nu8Var = nu8Var13;
                j5 = j58;
                xu8Var5 = xu8Var7;
                map5.put(tu8Var2.a, tt3.r0(j7));
                jv8Var3 = jv8Var5;
                yc7Var7 = yc7Var8;
                xu8Var3 = xu8Var5;
                j3 = j5;
                jm1Var23 = jm1Var;
                map4 = map5;
                str11 = str12;
                map2 = map6;
                str4 = str13;
                if (!it5.hasNext()) {
                }
                return jm1Var;
            case 6:
                int i203 = xu8Var.C0;
                long j59 = xu8Var.A0;
                yc7 yc7Var44 = xu8Var.o0;
                hashSet2 = xu8Var.m0;
                yc7Var10 = xu8Var.l0;
                nu8Var3 = xu8Var.k0;
                str11 = xu8Var.j0;
                Map map22 = xu8Var.i0;
                jv8 jv8Var31 = xu8Var.h0;
                x32.R(objM);
                str14 = "local:";
                str5 = "@";
                str6 = "VL";
                i5 = i203;
                dj9Var = dj9Var2;
                jv8Var6 = jv8Var31;
                map7 = map22;
                str3 = "";
                xu8 xu8Var19 = xu8Var;
                yc7Var9 = yc7Var44;
                xu8Var6 = xu8Var19;
                objV = objM;
                jm1Var = jm1Var23;
                j6 = j59;
                Collection collectionU12 = i81.u1((Collection) objV);
                setW1 = i81.w1(map7.values());
                it6 = jv8Var6.c.iterator();
                yc7Var11 = yc7Var9;
                xu8Var = xu8Var6;
                collection = collectionU12;
                jm1Var2 = jm1Var;
                i7 = 0;
                i8 = 0;
                size3 = 0;
                if (it6.hasNext()) {
                }
                break;
            case 7:
                int i204 = xu8Var.G0;
                int i205 = xu8Var.F0;
                int i206 = xu8Var.E0;
                int i207 = xu8Var.D0;
                int i208 = xu8Var.C0;
                long j60 = xu8Var.A0;
                fk6 fk6Var19 = xu8Var.x0;
                fk6 fk6Var20 = (fk6) xu8Var.w0;
                List list11 = (List) xu8Var.u0;
                zu8 zu8Var10 = (zu8) xu8Var.t0;
                Iterator it40 = (Iterator) xu8Var.s0;
                Set set = (Set) xu8Var.r0;
                Collection collection11 = (List) xu8Var.q0;
                yc7 yc7Var45 = xu8Var.o0;
                HashSet hashSet27 = xu8Var.m0;
                yc7 yc7Var46 = xu8Var.l0;
                nu8 nu8Var14 = xu8Var.k0;
                String str73 = xu8Var.j0;
                Map map23 = xu8Var.i0;
                jv8 jv8Var32 = xu8Var.h0;
                x32.R(objM);
                str6 = "VL";
                collection2 = collection11;
                str14 = "local:";
                j8 = j60;
                setW1 = set;
                yc7Var10 = yc7Var46;
                nu8Var3 = nu8Var14;
                i9 = i205;
                jm1Var3 = jm1Var23;
                str3 = "";
                fk6Var = fk6Var19;
                str11 = str73;
                jv8Var6 = jv8Var32;
                i10 = i206;
                i11 = i207;
                i12 = i208;
                yc7Var11 = yc7Var45;
                hashSet2 = hashSet27;
                it7 = it40;
                str5 = "@";
                i13 = i204;
                xu8Var8 = xu8Var;
                dj9Var = dj9Var2;
                map9 = map23;
                fk6Var2 = fk6Var20;
                list = list11;
                obj3 = objM;
                zu8Var = zu8Var10;
                int i1932 = i11;
                HashSet hashSetQ12 = i81.q1((Iterable) obj3);
                int i1942 = i12;
                arrayList3 = new ArrayList();
                while (r35.hasNext()) {
                }
                fk6 fk6Var172 = fk6Var2;
                zu8 zu8Var82 = zu8Var;
                if (arrayList3.isEmpty()) {
                }
                break;
            case 8:
                int i209 = xu8Var.G0;
                int i210 = xu8Var.F0;
                int i211 = xu8Var.E0;
                int i212 = xu8Var.D0;
                int i213 = xu8Var.C0;
                long j61 = xu8Var.A0;
                List list12 = xu8Var.z0;
                fk6 fk6Var21 = xu8Var.x0;
                fk6 fk6Var22 = (fk6) xu8Var.w0;
                zu8 zu8Var11 = (zu8) xu8Var.t0;
                Iterator it41 = (Iterator) xu8Var.s0;
                Set set2 = (Set) xu8Var.r0;
                Collection collection12 = (List) xu8Var.q0;
                yc7 yc7Var47 = xu8Var.o0;
                HashSet hashSet28 = xu8Var.m0;
                yc7 yc7Var48 = xu8Var.l0;
                nu8 nu8Var15 = xu8Var.k0;
                String str74 = xu8Var.j0;
                Map map24 = xu8Var.i0;
                jv8 jv8Var33 = xu8Var.h0;
                x32.R(objM);
                str3 = "";
                fk6Var = fk6Var21;
                str6 = "VL";
                collection2 = collection12;
                str14 = "local:";
                j9 = j61;
                list2 = list12;
                i14 = i209;
                yc7Var10 = yc7Var48;
                str11 = str74;
                setW1 = set2;
                i15 = i212;
                dj9Var = dj9Var2;
                jm1Var4 = jm1Var23;
                fk6Var3 = fk6Var22;
                it7 = it41;
                i16 = i213;
                obj4 = objM;
                hashSet2 = hashSet28;
                zu8Var2 = zu8Var11;
                i17 = i210;
                jv8Var7 = jv8Var33;
                nu8Var4 = nu8Var15;
                i18 = i211;
                yc7Var11 = yc7Var47;
                str5 = "@";
                xu8Var8 = xu8Var;
                map9 = map24;
                Integer num22 = (Integer) obj4;
                int i1952 = i16;
                int iIntValue2 = (num22 == null ? num22.intValue() : -1) + 1;
                fk6 fk6Var182 = fk6Var3;
                zu8 zu8Var92 = zu8Var2;
                ArrayList arrayList232 = new ArrayList(j81.r0(list2, 10));
                it10 = list2.iterator();
                int i1962 = 0;
                while (it10.hasNext()) {
                }
                long j512 = j9;
                xu8Var8.h0 = jv8Var7;
                xu8Var8.i0 = map9;
                xu8Var8.j0 = str11;
                xu8Var8.k0 = nu8Var4;
                xu8Var8.l0 = yc7Var10;
                xu8Var8.m0 = hashSet2;
                xu8Var8.n0 = null;
                xu8Var8.o0 = yc7Var11;
                xu8Var8.p0 = null;
                xu8Var8.q0 = collection2;
                xu8Var8.r0 = setW1;
                xu8Var8.s0 = it7;
                zu8Var = zu8Var92;
                xu8Var8.t0 = zu8Var;
                xu8Var8.u0 = null;
                xu8Var8.v0 = null;
                xu8Var8.w0 = fk6Var182;
                xu8Var8.x0 = fk6Var;
                jv8 jv8Var272 = jv8Var7;
                xu8Var8.y0 = null;
                xu8Var8.z0 = list2;
                Map map162 = map9;
                xu8Var8.A0 = j512;
                j10 = j512;
                xu8Var8.C0 = i1952;
                int i1982 = i15;
                xu8Var8.D0 = i1982;
                xu8Var8.E0 = i18;
                xu8Var8.F0 = i17;
                int i1992 = i14;
                xu8Var8.G0 = i1992;
                xu8Var8.H0 = iIntValue2;
                xu8Var8.M0 = 9;
                i19 = i1982;
                yc7 yc7Var342 = yc7Var11;
                objV2 = sd0.V(xu8Var8, new rm8((Object) nu8Var4, (Object) arrayList232, (byte) 8), nu8Var4.a, false, true);
                jm1Var8 = jm1Var4;
                if (objV2 != jm1Var8) {
                }
                if (objV2 != jm1Var8) {
                }
                return jm1Var8;
            case 9:
                int i214 = xu8Var.H0;
                int i215 = xu8Var.G0;
                int i216 = xu8Var.F0;
                int i217 = xu8Var.E0;
                int i218 = xu8Var.D0;
                int i219 = xu8Var.C0;
                long j62 = xu8Var.A0;
                List list13 = xu8Var.z0;
                fk6 fk6Var23 = xu8Var.x0;
                fk6 fk6Var24 = (fk6) xu8Var.w0;
                zu8 zu8Var12 = (zu8) xu8Var.t0;
                Iterator it42 = (Iterator) xu8Var.s0;
                Set set3 = (Set) xu8Var.r0;
                Collection collection13 = (List) xu8Var.q0;
                yc7 yc7Var49 = xu8Var.o0;
                HashSet hashSet29 = xu8Var.m0;
                yc7 yc7Var50 = xu8Var.l0;
                nu8 nu8Var16 = xu8Var.k0;
                String str75 = xu8Var.j0;
                Map map25 = xu8Var.i0;
                jv8 jv8Var34 = xu8Var.h0;
                x32.R(objM);
                str5 = "@";
                list3 = list13;
                str6 = "VL";
                collection2 = collection13;
                zu8Var = zu8Var12;
                i19 = i218;
                i20 = i219;
                j10 = j62;
                yc7Var10 = yc7Var50;
                xu8Var9 = xu8Var;
                i21 = i215;
                dj9Var = dj9Var2;
                str3 = "";
                yc7Var12 = yc7Var49;
                map10 = map25;
                fk6Var4 = fk6Var24;
                fk6Var = fk6Var23;
                str14 = "local:";
                i22 = i214;
                str11 = str75;
                setW1 = set3;
                jv8Var8 = jv8Var34;
                i23 = i217;
                hashSet2 = hashSet29;
                nu8Var4 = nu8Var16;
                i24 = i216;
                jm1Var5 = jm1Var23;
                it7 = it42;
                String str702 = fk6Var.a;
                xu8Var9.h0 = jv8Var8;
                xu8Var9.i0 = map10;
                xu8Var9.j0 = str11;
                xu8Var9.k0 = nu8Var4;
                xu8Var9.l0 = yc7Var10;
                xu8Var9.m0 = hashSet2;
                xu8Var9.n0 = null;
                xu8Var9.o0 = yc7Var12;
                xu8Var9.p0 = null;
                xu8Var9.q0 = collection2;
                xu8Var9.r0 = setW1;
                xu8Var9.s0 = it7;
                xu8Var9.t0 = zu8Var;
                xu8Var9.u0 = null;
                xu8Var9.v0 = null;
                xu8Var9.w0 = fk6Var4;
                xu8Var9.x0 = null;
                xu8Var9.y0 = null;
                xu8Var9.z0 = list3;
                jv8Var9 = jv8Var8;
                Map map172 = map10;
                long j522 = j10;
                xu8Var9.A0 = j522;
                yc7Var13 = yc7Var12;
                xu8Var9.C0 = i20;
                xu8Var9.D0 = i19;
                xu8Var9.E0 = i23;
                xu8Var9.F0 = i24;
                xu8Var9.G0 = i21;
                xu8Var9.H0 = i22;
                xu8Var9.M0 = 10;
                objS = nu8Var4.s(str702, j522, xu8Var9);
                jm1Var23 = jm1Var5;
                if (objS != jm1Var23) {
                }
                return jm1Var23;
            case DictionaryEntry.BASE_FORM /* 10 */:
                int i220 = xu8Var.F0;
                i25 = xu8Var.E0;
                int i221 = xu8Var.D0;
                int i222 = xu8Var.C0;
                long j63 = xu8Var.A0;
                List list14 = xu8Var.z0;
                fk6Var5 = (fk6) xu8Var.w0;
                zu8 zu8Var13 = (zu8) xu8Var.t0;
                Iterator it43 = (Iterator) xu8Var.s0;
                Set set4 = (Set) xu8Var.r0;
                Collection collection14 = (List) xu8Var.q0;
                yc7 yc7Var51 = xu8Var.o0;
                HashSet hashSet30 = xu8Var.m0;
                yc7 yc7Var52 = xu8Var.l0;
                nu8Var5 = xu8Var.k0;
                str15 = xu8Var.j0;
                map11 = xu8Var.i0;
                jv8 jv8Var35 = xu8Var.h0;
                x32.R(objM);
                i19 = i221;
                i20 = i222;
                str14 = "local:";
                j11 = j63;
                yc7Var13 = yc7Var51;
                hashSet2 = hashSet30;
                yc7Var10 = yc7Var52;
                it7 = it43;
                setW1 = set4;
                str5 = "@";
                list3 = list14;
                str3 = "";
                str6 = "VL";
                zu8Var = zu8Var13;
                collection2 = collection14;
                jv8Var9 = jv8Var35;
                i26 = i220;
                dj9Var = dj9Var2;
                size3 = list3.size() + i26;
                jv8Var11 = jv8Var9;
                fk6Var6 = fk6Var5;
                nu8Var3 = nu8Var5;
                str11 = str15;
                map7 = map11;
                j13 = j11;
                i5 = i20;
                i34 = i25 + 1;
                jm1Var7 = jm1Var23;
                it9 = it7;
                collection = collection2;
                i8 = i19;
                if (!rp8.e0(zu8Var.a)) {
                }
                jv8Var6 = jv8Var11;
                jm1Var2 = jm1Var7;
                i7 = i34;
                yc7Var11 = yc7Var13;
                it6 = it9;
                j6 = j13;
                if (it6.hasNext()) {
                }
                break;
            case DictionaryEntry.READING /* 11 */:
                int i223 = xu8Var.G0;
                int i224 = xu8Var.F0;
                int i225 = xu8Var.E0;
                int i226 = xu8Var.D0;
                int i227 = xu8Var.C0;
                long j64 = xu8Var.A0;
                fk6 fk6Var25 = xu8Var.y0;
                list4 = (List) xu8Var.u0;
                zu8 zu8Var14 = (zu8) xu8Var.t0;
                it8 = (Iterator) xu8Var.s0;
                Set set5 = (Set) xu8Var.r0;
                Collection collection15 = (List) xu8Var.q0;
                yc7 yc7Var53 = xu8Var.o0;
                HashSet hashSet31 = xu8Var.m0;
                yc7 yc7Var54 = xu8Var.l0;
                nu8 nu8Var17 = xu8Var.k0;
                String str76 = xu8Var.j0;
                Map map26 = xu8Var.i0;
                jv8 jv8Var36 = xu8Var.h0;
                x32.R(objM);
                jv8Var6 = jv8Var36;
                str14 = "local:";
                j12 = j64;
                nu8Var3 = nu8Var17;
                setW1 = set5;
                xu8Var10 = xu8Var;
                jm1Var6 = jm1Var23;
                map12 = map26;
                i27 = i225;
                hashSet3 = hashSet31;
                str5 = "@";
                i28 = i227;
                yc7Var10 = yc7Var54;
                i29 = i223;
                dj9Var = dj9Var2;
                fk6Var6 = fk6Var25;
                str11 = str76;
                i30 = i224;
                i31 = i226;
                yc7Var14 = yc7Var53;
                str6 = "VL";
                collection3 = collection15;
                str3 = "";
                zu8Var3 = zu8Var14;
                list5 = list4;
                it9 = it8;
                if (list5.isEmpty()) {
                }
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                int i228 = xu8Var.F0;
                int i229 = xu8Var.E0;
                int i230 = xu8Var.D0;
                int i231 = xu8Var.C0;
                long j65 = xu8Var.A0;
                fk6 fk6Var26 = xu8Var.y0;
                zu8 zu8Var15 = (zu8) xu8Var.t0;
                Iterator it44 = (Iterator) xu8Var.s0;
                Set set6 = (Set) xu8Var.r0;
                Collection collection16 = (List) xu8Var.q0;
                yc7 yc7Var55 = xu8Var.o0;
                HashSet hashSet32 = xu8Var.m0;
                yc7 yc7Var56 = xu8Var.l0;
                nu8 nu8Var18 = xu8Var.k0;
                String str77 = xu8Var.j0;
                Map map27 = xu8Var.i0;
                jv8 jv8Var37 = xu8Var.h0;
                x32.R(objM);
                i27 = i229;
                i32 = i230;
                i33 = i231;
                jm1Var7 = jm1Var23;
                str14 = "local:";
                j12 = j65;
                i30 = i228;
                yc7Var14 = yc7Var55;
                yc7Var10 = yc7Var56;
                nu8Var3 = nu8Var18;
                it9 = it44;
                setW1 = set6;
                hashSet3 = hashSet32;
                dj9Var = dj9Var2;
                str5 = "@";
                fk6Var6 = fk6Var26;
                str3 = "";
                str6 = "VL";
                zu8Var5 = zu8Var15;
                str11 = str77;
                map13 = map27;
                jv8Var10 = jv8Var37;
                xu8Var10 = xu8Var;
                collection4 = collection16;
                collection3 = collection4;
                zu8Var4 = zu8Var5;
                jv8Var6 = jv8Var10;
                i34 = i27;
                i5 = i33;
                collection3.add(fk6Var6);
                jv8Var11 = jv8Var6;
                xu8Var = xu8Var10;
                size3 = i30;
                j13 = j12;
                zu8Var = zu8Var4;
                yc7Var13 = yc7Var14;
                map7 = map13;
                hashSet2 = hashSet3;
                collection = collection3;
                i8 = i32 + 1;
                if (!rp8.e0(zu8Var.a)) {
                }
                jv8Var6 = jv8Var11;
                jm1Var2 = jm1Var7;
                i7 = i34;
                yc7Var11 = yc7Var13;
                it6 = it9;
                j6 = j13;
                if (it6.hasNext()) {
                }
                break;
            case 13:
                int i232 = xu8Var.H0;
                int i233 = xu8Var.G0;
                int i234 = xu8Var.F0;
                int i235 = xu8Var.E0;
                int i236 = xu8Var.D0;
                int i237 = xu8Var.C0;
                long j66 = xu8Var.A0;
                cv8 cv8Var3 = (cv8) xu8Var.t0;
                Iterator it45 = (Iterator) xu8Var.s0;
                Collection collection17 = (List) xu8Var.q0;
                yc7 yc7Var57 = xu8Var.o0;
                HashSet hashSet33 = xu8Var.m0;
                yc7 yc7Var58 = xu8Var.l0;
                nu8 nu8Var19 = xu8Var.k0;
                jv8Var12 = xu8Var.h0;
                x32.R(objM);
                str3 = "";
                cv8Var = cv8Var3;
                yc7Var15 = yc7Var57;
                jm1Var11 = jm1Var23;
                str14 = "local:";
                str5 = "@";
                j15 = j66;
                str17 = "VL";
                collection5 = collection17;
                nu8Var3 = nu8Var19;
                i41 = i235;
                i35 = i236;
                i38 = i237;
                yc7Var10 = yc7Var58;
                xu8Var11 = xu8Var;
                i42 = i234;
                hashSet4 = hashSet33;
                i43 = i233;
                it14 = it45;
                obj5 = objM;
                i44 = i232;
                dcVar = (dc) obj5;
                if (dcVar != null) {
                    break;
                }
                if (dcVar != null) {
                }
                break;
            case 14:
                int i238 = xu8Var.H0;
                i45 = xu8Var.G0;
                i46 = xu8Var.F0;
                int i239 = xu8Var.E0;
                i47 = xu8Var.D0;
                int i240 = xu8Var.C0;
                long j67 = xu8Var.A0;
                Iterator it46 = (Iterator) xu8Var.s0;
                i48 = i238;
                Collection collection18 = (List) xu8Var.q0;
                yc7 yc7Var59 = xu8Var.o0;
                HashSet hashSet34 = xu8Var.m0;
                yc7 yc7Var60 = xu8Var.l0;
                nu8 nu8Var20 = xu8Var.k0;
                jv8Var12 = xu8Var.h0;
                x32.R(objM);
                i49 = i239;
                str14 = "local:";
                str5 = "@";
                str17 = "VL";
                it15 = it46;
                yc7Var15 = yc7Var59;
                collection5 = collection18;
                xu8Var11 = xu8Var;
                str3 = "";
                hashSet4 = hashSet34;
                jm1Var10 = jm1Var23;
                j16 = j67;
                nu8Var3 = nu8Var20;
                i38 = i240;
                yc7Var10 = yc7Var60;
                i63 = i45 + 1;
                j15 = j16;
                i37 = i49;
                i64 = i46;
                jm1Var12 = jm1Var10;
                i39 = i48;
                jv8Var15 = jv8Var12;
                it11 = it15;
                i35 = i47;
                i40 = i63;
                i36 = i64;
                j14 = j15;
                jm1Var23 = jm1Var12;
                jv8Var6 = jv8Var15;
                jm1Var9 = jm1Var23;
                str6 = str17;
                int i1422222222222 = i36;
                if (it11.hasNext()) {
                }
                break;
            case 15:
                int i241 = xu8Var.H0;
                i50 = xu8Var.G0;
                i51 = xu8Var.F0;
                int i242 = xu8Var.E0;
                i47 = xu8Var.D0;
                int i243 = xu8Var.C0;
                long j68 = xu8Var.A0;
                Iterator it47 = (Iterator) xu8Var.s0;
                i48 = i241;
                Collection collection19 = (List) xu8Var.q0;
                yc7 yc7Var61 = xu8Var.o0;
                HashSet hashSet35 = xu8Var.m0;
                yc7 yc7Var62 = xu8Var.l0;
                nu8 nu8Var21 = xu8Var.k0;
                jv8Var12 = xu8Var.h0;
                x32.R(objM);
                jm1Var12 = jm1Var23;
                str14 = "local:";
                str5 = "@";
                j17 = j68;
                str17 = "VL";
                it15 = it47;
                yc7Var15 = yc7Var61;
                collection5 = collection19;
                nu8Var3 = nu8Var21;
                i38 = i243;
                str3 = "";
                yc7Var10 = yc7Var62;
                i52 = i242;
                xu8Var11 = xu8Var;
                hashSet4 = hashSet35;
                i63 = i50 + 1;
                j15 = j17;
                i37 = i52;
                i64 = i51;
                i39 = i48;
                jv8Var15 = jv8Var12;
                it11 = it15;
                i35 = i47;
                i40 = i63;
                i36 = i64;
                j14 = j15;
                jm1Var23 = jm1Var12;
                jv8Var6 = jv8Var15;
                jm1Var9 = jm1Var23;
                str6 = str17;
                int i14222222222222 = i36;
                if (it11.hasNext()) {
                }
                break;
            case 16:
                int i244 = xu8Var.H0;
                int i245 = xu8Var.G0;
                int i246 = xu8Var.F0;
                int i247 = xu8Var.E0;
                int i248 = xu8Var.D0;
                int i249 = xu8Var.C0;
                long j69 = xu8Var.A0;
                cv8 cv8Var4 = (cv8) xu8Var.t0;
                Iterator it48 = (Iterator) xu8Var.s0;
                Collection collection20 = (List) xu8Var.q0;
                yc7 yc7Var63 = xu8Var.o0;
                HashSet hashSet36 = xu8Var.m0;
                yc7 yc7Var64 = xu8Var.l0;
                nu8 nu8Var22 = xu8Var.k0;
                jv8Var13 = xu8Var.h0;
                x32.R(objM);
                jm1Var13 = jm1Var23;
                str14 = "local:";
                str5 = "@";
                j18 = j69;
                str17 = "VL";
                cv8Var2 = cv8Var4;
                yc7Var15 = yc7Var63;
                nu8Var3 = nu8Var22;
                i53 = i246;
                i35 = i248;
                i38 = i249;
                str3 = "";
                it16 = it48;
                yc7Var10 = yc7Var64;
                obj6 = objM;
                i54 = i245;
                i55 = i247;
                i56 = i244;
                collection6 = collection20;
                xu8Var11 = xu8Var;
                hashSet4 = hashSet36;
                buVar = (bu) obj6;
                if (buVar != null) {
                    break;
                }
                if (buVar != null) {
                }
                break;
            case 17:
                int i250 = xu8Var.H0;
                i57 = xu8Var.G0;
                i58 = xu8Var.F0;
                int i251 = xu8Var.E0;
                int i252 = xu8Var.D0;
                int i253 = xu8Var.C0;
                long j70 = xu8Var.A0;
                Iterator it49 = (Iterator) xu8Var.s0;
                i59 = i250;
                Collection collection21 = (List) xu8Var.q0;
                yc7 yc7Var65 = xu8Var.o0;
                HashSet hashSet37 = xu8Var.m0;
                yc7 yc7Var66 = xu8Var.l0;
                nu8 nu8Var23 = xu8Var.k0;
                jv8Var13 = xu8Var.h0;
                x32.R(objM);
                str3 = "";
                it16 = it49;
                yc7Var15 = yc7Var65;
                collection6 = collection21;
                str14 = "local:";
                str5 = "@";
                str17 = "VL";
                i35 = i252;
                jm1Var14 = jm1Var23;
                j19 = j70;
                nu8Var3 = nu8Var23;
                i55 = i251;
                i38 = i253;
                yc7Var10 = yc7Var66;
                xu8Var11 = xu8Var;
                hashSet4 = hashSet37;
                int i1862 = i55;
                i40 = i57 + 1;
                i65 = i1862;
                j18 = j19;
                jm1Var23 = jm1Var14;
                collection5 = collection6;
                i53 = i58;
                i39 = i59;
                jv8Var6 = jv8Var13;
                it11 = it16;
                i36 = i53;
                j14 = j18;
                i37 = i65;
                jm1Var9 = jm1Var23;
                str6 = str17;
                int i142222222222222 = i36;
                if (it11.hasNext()) {
                }
                break;
            case 18:
                int i254 = xu8Var.H0;
                i60 = xu8Var.G0;
                i61 = xu8Var.F0;
                int i255 = xu8Var.E0;
                int i256 = xu8Var.D0;
                int i257 = xu8Var.C0;
                long j71 = xu8Var.A0;
                Iterator it50 = (Iterator) xu8Var.s0;
                i62 = i254;
                Collection collection22 = (List) xu8Var.q0;
                yc7 yc7Var67 = xu8Var.o0;
                HashSet hashSet38 = xu8Var.m0;
                yc7 yc7Var68 = xu8Var.l0;
                nu8 nu8Var24 = xu8Var.k0;
                jv8Var14 = xu8Var.h0;
                x32.R(objM);
                collection6 = collection22;
                str14 = "local:";
                str5 = "@";
                str17 = "VL";
                it17 = it50;
                yc7Var15 = yc7Var67;
                i35 = i256;
                str3 = "";
                i55 = i255;
                j20 = j71;
                nu8Var3 = nu8Var24;
                xu8Var11 = xu8Var;
                i38 = i257;
                hashSet4 = hashSet38;
                yc7Var10 = yc7Var68;
                int i1892 = i55;
                i40 = i60 + 1;
                i65 = i1892;
                j18 = j20;
                collection5 = collection6;
                jv8Var6 = jv8Var14;
                it11 = it17;
                i53 = i61;
                i39 = i62;
                i36 = i53;
                j14 = j18;
                i37 = i65;
                jm1Var9 = jm1Var23;
                str6 = str17;
                int i1422222222222222 = i36;
                if (it11.hasNext()) {
                }
                break;
            case 19:
                int i258 = xu8Var.H0;
                int i259 = xu8Var.G0;
                int i260 = xu8Var.F0;
                int i261 = xu8Var.E0;
                int i262 = xu8Var.D0;
                int i263 = xu8Var.C0;
                long j72 = xu8Var.A0;
                fk6 fk6Var27 = xu8Var.v0;
                i70 = i258;
                Iterator it51 = (Iterator) xu8Var.s0;
                Collection collection23 = (List) xu8Var.q0;
                yc7 yc7Var69 = xu8Var.o0;
                HashSet hashSet39 = xu8Var.m0;
                yc7 yc7Var70 = xu8Var.l0;
                nu8 nu8Var25 = xu8Var.k0;
                jv8 jv8Var38 = xu8Var.h0;
                x32.R(objM);
                i38 = i263;
                nu8Var3 = nu8Var25;
                str3 = "";
                fk6Var9 = fk6Var27;
                jv8Var6 = jv8Var38;
                i75 = i259;
                i76 = i260;
                jm1Var17 = jm1Var23;
                str14 = "local:";
                str5 = "@";
                i35 = i262;
                i77 = i261;
                yc7Var10 = yc7Var70;
                collection7 = collection23;
                yc7Var15 = yc7Var69;
                j23 = j72;
                str21 = "VL";
                it18 = it51;
                xu8Var12 = xu8Var;
                hashSet4 = hashSet39;
                i78 = i70;
                collection7.add(fk6Var9);
                tt3.q0(i75);
                collection5 = collection7;
                it11 = it18;
                xu8Var11 = xu8Var12;
                j14 = j23;
                i40 = i75 + 1;
                str17 = str21;
                i37 = i77;
                i36 = i76;
                jm1Var23 = jm1Var17;
                i39 = i78;
                jm1Var9 = jm1Var23;
                str6 = str17;
                int i14222222222222222 = i36;
                if (it11.hasNext()) {
                }
                break;
            case 20:
                int i264 = xu8Var.H0;
                i66 = xu8Var.G0;
                i69 = xu8Var.F0;
                int i265 = xu8Var.E0;
                int i266 = xu8Var.D0;
                int i267 = xu8Var.C0;
                long j73 = xu8Var.A0;
                HashSet hashSet40 = (HashSet) xu8Var.t0;
                HashSet hashSet41 = (HashSet) xu8Var.s0;
                yc7 yc7Var71 = xu8Var.o0;
                i67 = i264;
                HashSet hashSet42 = xu8Var.m0;
                yc7 yc7Var72 = xu8Var.l0;
                nu8 nu8Var26 = xu8Var.k0;
                jv8Var16 = xu8Var.h0;
                x32.R(objM);
                str14 = "local:";
                str5 = "@";
                yc7Var16 = yc7Var71;
                i35 = i266;
                hashSet6 = hashSet41;
                i68 = i265;
                hashSet5 = hashSet40;
                xu8Var11 = xu8Var;
                jm1Var10 = jm1Var23;
                j21 = j73;
                hashSet4 = hashSet42;
                nu8Var3 = nu8Var26;
                i38 = i267;
                yc7Var10 = yc7Var72;
                it19 = ((Iterable) objM).iterator();
                while (it19.hasNext()) {
                }
                HashSet hashSet182 = hashSet4;
                int i1542 = i66;
                int i1552 = i69;
                str22 = str5;
                hashSet7 = hashSet182;
                it20 = jv8Var16.e.iterator();
                yc7Var17 = yc7Var10;
                jm1Var18 = jm1Var10;
                hashSet8 = hashSet6;
                jv8Var17 = jv8Var16;
                nu8Var6 = nu8Var3;
                i79 = i38;
                j24 = j21;
                i80 = i35;
                yc7Var18 = yc7Var16;
                i81 = i1552;
                i82 = i68;
                i83 = i67;
                i84 = 0;
                i85 = i1542;
                if (!it20.hasNext()) {
                }
                return jm1Var10;
            case 21:
                int i268 = xu8Var.I0;
                int i269 = xu8Var.H0;
                i86 = xu8Var.G0;
                int i270 = xu8Var.F0;
                int i271 = xu8Var.E0;
                i87 = xu8Var.D0;
                i88 = xu8Var.C0;
                j25 = xu8Var.A0;
                yu8 yu8Var3 = (yu8) xu8Var.u0;
                Iterator it52 = (Iterator) xu8Var.t0;
                HashSet hashSet43 = (HashSet) xu8Var.s0;
                yc7 yc7Var73 = xu8Var.o0;
                HashSet hashSet44 = xu8Var.m0;
                yc7 yc7Var74 = xu8Var.l0;
                nu8 nu8Var27 = xu8Var.k0;
                jv8 jv8Var39 = xu8Var.h0;
                x32.R(objM);
                jv8Var17 = jv8Var39;
                jm1Var19 = jm1Var23;
                str23 = "local:";
                str24 = "@";
                it21 = it52;
                nu8Var6 = nu8Var27;
                yc7Var18 = yc7Var73;
                i89 = i269;
                i90 = i271;
                yu8Var = yu8Var3;
                hashSet9 = hashSet43;
                yc7Var17 = yc7Var74;
                i91 = i270;
                i92 = i268;
                xu8Var11 = xu8Var;
                hashSet10 = hashSet44;
                int i1622 = i86;
                String str592 = yu8Var.a;
                int i1632 = i87;
                long j432 = yu8Var.c;
                long j442 = yu8Var.b;
                xu8Var11.h0 = jv8Var17;
                xu8Var11.i0 = null;
                xu8Var11.j0 = null;
                xu8Var11.k0 = nu8Var6;
                xu8Var11.l0 = yc7Var17;
                xu8Var11.m0 = hashSet10;
                xu8Var11.n0 = null;
                xu8Var11.o0 = yc7Var18;
                xu8Var11.p0 = null;
                xu8Var11.q0 = null;
                xu8Var11.r0 = null;
                xu8Var11.s0 = hashSet9;
                xu8Var11.t0 = it21;
                xu8Var11.u0 = null;
                xu8Var11.A0 = j25;
                i79 = i88;
                xu8Var11.C0 = i79;
                nu8Var7 = nu8Var6;
                xu8Var11.D0 = i1632;
                xu8Var11.E0 = i90;
                xu8Var11.F0 = i91;
                xu8Var11.G0 = i1622;
                xu8Var11.H0 = i89;
                int i1642 = i92;
                xu8Var11.I0 = i1642;
                xu8Var11.M0 = 22;
                xu8 xu8Var172 = xu8Var11;
                objA = nu8Var7.a(str592, j432, j442, xu8Var172);
                jm1Var17 = jm1Var19;
                if (objA != jm1Var17) {
                }
                return jm1Var17;
            case 22:
                int i272 = xu8Var.I0;
                int i273 = xu8Var.H0;
                int i274 = xu8Var.G0;
                int i275 = xu8Var.F0;
                int i276 = xu8Var.E0;
                int i277 = xu8Var.D0;
                int i278 = xu8Var.C0;
                long j74 = xu8Var.A0;
                Iterator it53 = (Iterator) xu8Var.t0;
                HashSet hashSet45 = (HashSet) xu8Var.s0;
                yc7 yc7Var75 = xu8Var.o0;
                HashSet hashSet46 = xu8Var.m0;
                yc7 yc7Var76 = xu8Var.l0;
                nu8 nu8Var28 = xu8Var.k0;
                jv8 jv8Var40 = xu8Var.h0;
                x32.R(objM);
                nu8Var7 = nu8Var28;
                jv8Var17 = jv8Var40;
                i83 = i273;
                str23 = "local:";
                str24 = "@";
                it20 = it53;
                i93 = i272;
                yc7Var17 = yc7Var76;
                i81 = i275;
                i82 = i276;
                xu8Var11 = xu8Var;
                i85 = i274;
                jm1Var17 = jm1Var23;
                yc7Var18 = yc7Var75;
                hashSet10 = hashSet46;
                i80 = i277;
                hashSet8 = hashSet45;
                i79 = i278;
                j24 = j74;
                i84 = i93 + 1;
                str14 = str23;
                nu8Var6 = nu8Var7;
                jm1Var18 = jm1Var17;
                hashSet7 = hashSet10;
                str22 = str24;
                if (!it20.hasNext()) {
                }
                return jm1Var10;
            case 23:
                int i279 = xu8Var.I0;
                i98 = xu8Var.H0;
                i94 = xu8Var.G0;
                i97 = xu8Var.F0;
                i96 = xu8Var.E0;
                i99 = xu8Var.D0;
                i100 = xu8Var.C0;
                long j75 = xu8Var.A0;
                yc7 yc7Var77 = xu8Var.o0;
                yc7 yc7Var78 = xu8Var.l0;
                nu8 nu8Var29 = xu8Var.k0;
                jv8 jv8Var41 = xu8Var.h0;
                x32.R(objM);
                i95 = i279;
                jv8Var18 = jv8Var41;
                jm1Var10 = jm1Var23;
                yc7Var18 = yc7Var77;
                yc7Var19 = yc7Var78;
                nu8Var8 = nu8Var29;
                j26 = j75;
                Iterable iterable22 = (Iterable) objM;
                HashSet hashSet212 = new HashSet();
                it23 = iterable22.iterator();
                while (it23.hasNext()) {
                }
                jm1 jm1Var272 = jm1Var10;
                xu8Var.h0 = jv8Var18;
                xu8Var.i0 = null;
                xu8Var.j0 = null;
                xu8Var.k0 = nu8Var8;
                xu8Var.l0 = yc7Var19;
                xu8Var.m0 = null;
                xu8Var.n0 = null;
                xu8Var.o0 = yc7Var18;
                xu8Var.p0 = null;
                xu8Var.q0 = null;
                xu8Var.r0 = null;
                xu8Var.s0 = null;
                xu8Var.t0 = hashSet212;
                xu8Var.A0 = j26;
                xu8Var.C0 = i100;
                xu8Var.D0 = i99;
                xu8Var.E0 = i96;
                xu8Var.F0 = i97;
                xu8Var.G0 = i94;
                xu8Var.H0 = i98;
                xu8Var.I0 = i95;
                xu8Var.M0 = 24;
                objL = nu8Var8.l(xu8Var);
                jv8 jv8Var232 = jv8Var18;
                jm1Var20 = jm1Var272;
                if (objL != jm1Var20) {
                }
                break;
            case 24:
                int i280 = xu8Var.I0;
                i98 = xu8Var.H0;
                i94 = xu8Var.G0;
                i97 = xu8Var.F0;
                i96 = xu8Var.E0;
                i99 = xu8Var.D0;
                i100 = xu8Var.C0;
                long j76 = xu8Var.A0;
                hashSet11 = (HashSet) xu8Var.t0;
                yc7 yc7Var79 = xu8Var.o0;
                yc7 yc7Var80 = xu8Var.l0;
                nu8Var8 = xu8Var.k0;
                jv8 jv8Var42 = xu8Var.h0;
                x32.R(objM);
                yc7Var20 = yc7Var80;
                j26 = j76;
                objL = objM;
                jv8Var19 = jv8Var42;
                jm1Var20 = jm1Var23;
                yc7Var18 = yc7Var79;
                i95 = i280;
                Long l32 = (Long) objL;
                if (l32 == null) {
                }
                yc7 yc7Var332 = new yc7();
                List list92 = jv8Var19.f;
                xu8 xu8Var182 = xu8Var;
                int i1702 = i98;
                ArrayList arrayList172 = new ArrayList(j81.r0(list92, 10));
                it24 = list92.iterator();
                while (it24.hasNext()) {
                }
                ArrayList arrayList182 = new ArrayList();
                size4 = arrayList172.size();
                int i1712 = i94;
                i105 = 0;
                while (i105 < size4) {
                }
                HashSet hashSet222 = new HashSet();
                ArrayList arrayList192 = new ArrayList();
                size5 = arrayList182.size();
                int i1742 = i97;
                i106 = 0;
                while (i106 < size5) {
                }
                ArrayList arrayList212 = new ArrayList();
                size6 = arrayList192.size();
                i107 = 0;
                while (i107 < size6) {
                }
                xu8Var13 = xu8Var182;
                i108 = i1712;
                jm1Var21 = jm1Var20;
                i109 = i99;
                i110 = i95;
                j28 = j26;
                j29 = jLongValue2;
                i111 = i1742;
                it25 = arrayList212.iterator();
                i112 = i96;
                yc7Var21 = yc7Var18;
                i113 = i100;
                yc7Var22 = yc7Var332;
                yc7Var23 = yc7Var20;
                i114 = 0;
                i115 = i1702;
                if (!it25.hasNext()) {
                }
                break;
            case 25:
                int i281 = xu8Var.J0;
                long j77 = xu8Var.B0;
                int i282 = xu8Var.I0;
                int i283 = xu8Var.H0;
                int i284 = xu8Var.G0;
                int i285 = xu8Var.F0;
                int i286 = xu8Var.E0;
                int i287 = xu8Var.D0;
                int i288 = xu8Var.C0;
                long j78 = xu8Var.A0;
                Iterator it54 = (Iterator) xu8Var.w0;
                yc7 yc7Var81 = (yc7) xu8Var.u0;
                yc7 yc7Var82 = xu8Var.o0;
                yc7 yc7Var83 = xu8Var.l0;
                nu8 nu8Var30 = xu8Var.k0;
                x32.R(objM);
                jm1Var22 = jm1Var23;
                yc7Var22 = yc7Var81;
                yc7Var24 = yc7Var82;
                i108 = i284;
                j30 = j78;
                i117 = i285;
                i120 = i286;
                nu8Var8 = nu8Var30;
                xu8Var14 = xu8Var;
                i118 = i283;
                i109 = i287;
                yc7Var25 = yc7Var83;
                i119 = i282;
                it25 = it54;
                i113 = i288;
                j31 = j77;
                i121 = i281;
                if (((Number) objM).longValue() == -1) {
                }
                yc7Var23 = yc7Var25;
                j29 = j31;
                xu8Var13 = xu8Var14;
                jm1Var21 = jm1Var22;
                i115 = i118;
                i110 = i119;
                i114 = i121;
                yc7Var21 = yc7Var24;
                j28 = j30;
                i112 = i120;
                i111 = i117;
                if (!it25.hasNext()) {
                }
                break;
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    public Object c(hv8 hv8Var) {
        px1 px1Var = w32.a;
        return rr5.x0(mw1.Z, new pc6(this, null), hv8Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object d(fk1 fk1Var) {
        dj7 dj7Var;
        if (fk1Var instanceof dj7) {
            dj7Var = (dj7) fk1Var;
            int i = dj7Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                dj7Var.j0 = i - Integer.MIN_VALUE;
            } else {
                dj7Var = new dj7(this, fk1Var);
            }
        }
        Object objX = dj7Var.h0;
        int i2 = dj7Var.j0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(objX);
            c07 c07Var = new c07((Object) this, ek1Var, (byte) 4);
            dj7Var.j0 = 1;
            objX = c0a.x(5000L, c07Var, dj7Var);
            jm1 jm1Var = jm1.X;
            if (objX == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objX);
        }
        qq5 qq5Var = (qq5) objX;
        if (qq5Var == null) {
            return null;
        }
        return s57.T(qq5Var).toString();
    }
}
