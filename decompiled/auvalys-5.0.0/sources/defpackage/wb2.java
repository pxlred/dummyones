package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import android.util.Log;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wb2 implements vb2 {
    public final DynamicRangeProfiles a;

    public wb2(DynamicRangeProfiles dynamicRangeProfiles) {
        this.a = dynamicRangeProfiles;
    }

    public static Set d(Set set) {
        if (set.isEmpty()) {
            return le2.X;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            sb2 sb2Var = (sb2) tb2.a.get(Long.valueOf(jLongValue));
            if (sb2Var == null && o32.P(5, "CXCP")) {
                Log.w("CXCP", "Dynamic range profile cannot be converted to a DynamicRange object: " + jLongValue);
            }
            if (sb2Var != null) {
                linkedHashSet.add(sb2Var);
            }
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(linkedHashSet);
        setUnmodifiableSet.getClass();
        return setUnmodifiableSet;
    }

    @Override // defpackage.vb2
    public final DynamicRangeProfiles a() {
        return this.a;
    }

    @Override // defpackage.vb2
    public final Set b() {
        Set<Long> supportedProfiles = this.a.getSupportedProfiles();
        supportedProfiles.getClass();
        return d(supportedProfiles);
    }

    @Override // defpackage.vb2
    public final Set c(sb2 sb2Var) {
        sb2Var.getClass();
        LinkedHashMap linkedHashMap = tb2.a;
        Long lA = tb2.a(sb2Var, this.a);
        if (lA == null) {
            w57.o("DynamicRange is not supported: ", sb2Var);
            return null;
        }
        Set<Long> profileCaptureRequestConstraints = this.a.getProfileCaptureRequestConstraints(lA.longValue());
        profileCaptureRequestConstraints.getClass();
        return d(profileCaptureRequestConstraints);
    }
}
