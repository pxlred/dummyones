package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class er1 {
    public static final List a;
    public static final Map b;
    public static final LinkedHashMap c;
    public static final LinkedHashMap d;
    public static final LinkedHashMap e;
    public static final LinkedHashMap f;
    public static final LinkedHashMap g;
    public static final LinkedHashMap h;
    public static final LinkedHashMap i;

    static {
        aj7 aj7Var = aj7.k0;
        aj7 aj7Var2 = aj7.l0;
        aj7 aj7Var3 = aj7.m0;
        aj7 aj7Var4 = aj7.n0;
        aj7 aj7Var5 = aj7.o0;
        aj7 aj7Var6 = aj7.p0;
        aj7 aj7Var7 = aj7.q0;
        a = r55.Z(aj7Var, aj7Var2, aj7Var3, aj7Var4, aj7Var5, aj7Var6, aj7Var7);
        b = q65.i0(new g76(aj7Var, rp8.C0("абвгґдеєжзиіїйклмнопрстуфхцчшщьюя")), new g76(aj7Var2, rp8.C0("абвгдеёжзийклмнопрстуфхцчшщъыьэюя")), new g76(aj7Var3, rp8.C0("абвгдђежзијклљмнњопрстћуфхцчџш")), new g76(aj7Var4, rp8.C0("абвгдежзийклмнопрстуфхцчшщъьюя")), new g76(aj7Var5, rp8.C0("абвгдеёжзійклмнопрстуўфхцчшыьэюя")), new g76(aj7Var6, rp8.C0("абвгдеёжзийклмнңоөпрстуүфхцчшщъыьэюя")), new g76(aj7Var7, rp8.C0("абвгдѓежзѕијклљмнњопрстќуфхцчџш")));
        c = a("аa бb вv гg дd еe ёyo жzh зz иi йy кk лl мm нn оo пp рr сs тt уu фf хkh цts чch шsh щshch ъ_ ыy ь_ эe юyu яya");
        d = a("аa бb вv гh ґg дd еe єie жzh зz иy іi їi йi кk лl мm нn оo пp рr сs тt уu фf хkh цts чch шsh щshch ь_ юiu яia");
        e = a("аa бb вv гg дd ђđ еe жž зz иi јj кk лl љlj мm нn њnj оo пp рr сs тt ћć уu фf хh цc чč џdž шš");
        f = a("аa бb вv гg дd еe жzh зz иi йy кk лl мm нn оo пp рr сs тt уu фf хh цts чch шsh щsht ъa ьy юyu яya");
        g = a("аa бb вv гh дd еie ёio жzh зz іi йy кk лl мm нn оo пp рr сs тt уu ўw фf хkh цts чch шsh ыy ь_ эe юiu яia");
        h = a("аa бb вv гg дd еe ёyo жj зz иi йy кk лl мm нn ңng оo өö пp рr сs тt уu үü фf хkh цts чch шsh щshch ъ_ ыy ь_ эe юyu яya");
        i = a("аa бb вv гg дd ѓgj еe жzh зz ѕdz иi јj кk лl љlj мm нn њnj оo пp рr сs тt ќkj уu фf хh цc чch џdzh шsh");
    }

    public static LinkedHashMap a(String str) {
        List listR0 = rp8.r0(str, new char[]{' '});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listR0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        int iG0 = r65.g0(j81.r0(arrayList, 10));
        if (iG0 < 16) {
            iG0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            String str2 = (String) obj2;
            linkedHashMap.put(Character.valueOf(str2.charAt(0)), zp8.L(str2.substring(1), "_", ""));
        }
        return linkedHashMap;
    }
}
