package defpackage;

import ai.onnxruntime.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class p64 {
    public static final List a = r55.Z(new o64(R.string.look_icon_default, R.mipmap.ic_launcher, "default", "LauncherDefault"), new o64(R.string.look_icon_night, R.mipmap.ic_launcher_night, "night", "LauncherNight"), new o64(R.string.look_icon_glass, R.mipmap.ic_launcher_glass, "glass", "LauncherGlass"), new o64(R.string.look_icon_gold, R.mipmap.ic_launcher_gold, "gold", "LauncherGold"), new o64(R.string.look_icon_forest, R.mipmap.ic_launcher_forest, "forest", "LauncherForest"), new o64(R.string.look_icon_ocean, R.mipmap.ic_launcher_ocean, "ocean", "LauncherOcean"), new o64(R.string.look_icon_senja, R.mipmap.ic_launcher_senja, "senja", "LauncherSenja"), new o64(R.string.look_icon_piringan, R.mipmap.ic_launcher_piringan, "piringan", "LauncherPiringan"), new o64(R.string.look_icon_neon, R.mipmap.ic_launcher_neon, "neon", "LauncherNeon"), new o64(R.string.look_icon_gema, R.mipmap.ic_launcher_gema, "gema", "LauncherGema"), new o64(R.string.look_icon_bintang, R.mipmap.ic_launcher_bintang, "bintang", "LauncherBintang"), new o64(R.string.look_icon_aurora, R.mipmap.ic_launcher_aurora, "aurora", "LauncherAurora"), new o64(R.string.look_icon_sakura, R.mipmap.ic_launcher_sakura, "sakura", "LauncherSakura"), new o64(R.string.look_icon_mono, R.mipmap.ic_launcher_mono, "mono", "LauncherMono"), new o64(R.string.look_icon_kopi, R.mipmap.ic_launcher_kopi, "kopi", "LauncherKopi"), new o64(R.string.look_icon_ruby, R.mipmap.ic_launcher_ruby, "ruby", "LauncherRuby"), new o64(R.string.look_icon_matcha, R.mipmap.ic_launcher_matcha, "matcha", "LauncherMatcha"), new o64(R.string.look_icon_lavender, R.mipmap.ic_launcher_lavender, "lavender", "LauncherLavender"), new o64(R.string.look_icon_mewah, R.mipmap.ic_launcher_mewah, "mewah", "LauncherMewah"), new o64(R.string.look_icon_cair, R.mipmap.ic_launcher_cair, "cair", "LauncherCair"));

    public static void a(Context context, String str, boolean z) {
        Object next;
        str.getClass();
        PackageManager packageManager = context.getPackageManager();
        List list = a;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((o64) next).a.equals(str)) {
                    break;
                }
            }
        }
        o64 o64Var = (o64) next;
        if (o64Var == null) {
            o64Var = (o64) i81.J0(list);
        }
        String str2 = (!o64Var.a.equals("default") || z) ? o64Var.b : "LauncherDefaultStatic";
        try {
            int componentEnabledSetting = packageManager.getComponentEnabledSetting(b(context, str2));
            if (!(componentEnabledSetting == 1 || (componentEnabledSetting == 0 && tt3.o0(str2, "LauncherDefault")))) {
                packageManager.setComponentEnabledSetting(b(context, str2), 1, 1);
            }
            ArrayList arrayList = new ArrayList(j81.r0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(((o64) it2.next()).b);
            }
            ArrayList arrayListA1 = i81.a1("LauncherDefaultStatic", arrayList);
            int size = arrayListA1.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListA1.get(i);
                i++;
                String str3 = (String) obj;
                if (!tt3.o0(str3, str2)) {
                    int componentEnabledSetting2 = packageManager.getComponentEnabledSetting(b(context, str3));
                    if (componentEnabledSetting2 == 1 || (componentEnabledSetting2 == 0 && tt3.o0(str3, "LauncherDefault"))) {
                        packageManager.setComponentEnabledSetting(b(context, str3), 2, 1);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static ComponentName b(Context context, String str) {
        return new ComponentName(context.getPackageName(), u06.m("com.auvalys.music.", str));
    }
}
