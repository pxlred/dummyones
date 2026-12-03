package defpackage;

import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qy7 {
    public static final List c = r55.Z("official music video", "official video", "official audio", "official lyric video", "lyric video", "lyrics video", "lyrics", "lyric", "music video", "video clip", "official", "audio", "visualizer", "visualiser", "hd", "hq", "4k", "mv", "m/v");
    public final LinkedHashSet a = new LinkedHashSet();
    public final LinkedHashSet b = new LinkedHashSet();

    public final void a(String str, String str2) {
        str.getClass();
        LinkedHashSet linkedHashSet = this.a;
        linkedHashSet.remove(str);
        linkedHashSet.add(str);
        LinkedHashSet linkedHashSet2 = this.b;
        linkedHashSet2.remove(str2);
        linkedHashSet2.add(str2);
        while (linkedHashSet.size() > 600) {
            linkedHashSet.remove(i81.I0(linkedHashSet));
        }
        while (linkedHashSet2.size() > 600) {
            linkedHashSet2.remove(i81.I0(linkedHashSet2));
        }
    }
}
