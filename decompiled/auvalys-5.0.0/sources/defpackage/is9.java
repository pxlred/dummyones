package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class is9 {
    public static final Set a = rt.i1(new String[]{"live", "remix", "instrumental", "acoustic", "slowed", "reverb", "sped", "nightcore", "8d", "karaoke", "cover", "lofi", "unplugged", "demo", "mashup", "reprise", "bassboosted", "koplo", "dj", "extended"});
    public static final Set b = rt.i1(new String[]{"lyric", "lyrics", "lirik", "lyrical", "letra", "paroles"});

    public static HashSet a(String str, ArrayList arrayList) {
        str.getClass();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            n81.v0(arrayList2, j79.n(j79.e((String) obj)));
        }
        Set setX1 = i81.x1(arrayList2);
        ArrayList arrayListN = j79.n(j79.e(str));
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayListN.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayListN.get(i3);
            i3++;
            if (!setX1.contains((String) obj2)) {
                arrayList3.add(obj2);
            }
        }
        HashSet hashSet = new HashSet();
        int size3 = arrayList3.size();
        while (i < size3) {
            String str2 = (String) arrayList3.get(i);
            i++;
            String str3 = (String) i81.M0(i, arrayList3);
            if (tt3.o0(str2, "sped") || (tt3.o0(str2, "speed") && tt3.o0(str3, "up"))) {
                hashSet.add("sped");
            } else if (tt3.o0(str2, "rmx") || tt3.o0(str2, "remixed")) {
                hashSet.add("remix");
            } else if (tt3.o0(str2, "bass") && (tt3.o0(str3, "boosted") || tt3.o0(str3, "boost"))) {
                hashSet.add("bassboosted");
            } else if (tt3.o0(str2, "lo") && tt3.o0(str3, "fi")) {
                hashSet.add("lofi");
            } else if (a.contains(str2)) {
                hashSet.add(str2);
            }
        }
        n81.v0(hashSet, j79.j(str, arrayList).b);
        return hashSet;
    }
}
