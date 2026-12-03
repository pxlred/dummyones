package defpackage;

import android.media.AudioDeviceInfo;
import android.media.AudioProfile;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class oe8 {
    public static final jd7 a = fm3.n(12);

    public static fm3 a(AudioDeviceInfo audioDeviceInfo) {
        List audioProfiles = audioDeviceInfo.getAudioProfiles();
        TreeSet treeSet = new TreeSet(Comparator.comparing(new az((byte) 0)).reversed());
        Iterator it = audioProfiles.iterator();
        while (it.hasNext()) {
            AudioProfile audioProfileJ = hb.j(it.next());
            if (audioProfileJ.getEncapsulationType() != 1 && ao9.E(audioProfileJ.getFormat())) {
                for (int i : audioProfileJ.getChannelMasks()) {
                    treeSet.add(Integer.valueOf(i));
                }
            }
        }
        return fm3.k(treeSet);
    }
}
