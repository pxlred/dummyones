package androidx.camera.core.internal.compat.quirk;

import defpackage.d57;
import defpackage.im9;
import defpackage.jl9;
import defpackage.km9;
import defpackage.lv6;
import defpackage.tj3;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ImageCaptureFailedForSpecificCombinationQuirk implements d57 {
    public static final HashSet a = new HashSet(Arrays.asList("pixel 4a", "pixel 4a (5g)", "pixel 5", "pixel 5a"));

    public static boolean b(LinkedHashSet linkedHashSet) {
        if (linkedHashSet.size() == 3) {
            Iterator it = linkedHashSet.iterator();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            while (it.hasNext()) {
                jl9 jl9Var = (jl9) it.next();
                if (jl9Var instanceof lv6) {
                    z = true;
                } else if (jl9Var instanceof tj3) {
                    z3 = true;
                } else if (jl9Var.h.g(im9.b0)) {
                    z2 = jl9Var.h.o() == km9.h0;
                }
            }
            if (z && z2 && z3) {
                return true;
            }
        }
        return false;
    }
}
