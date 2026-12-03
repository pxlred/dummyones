package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oc7 implements po7 {
    public final LinkedHashSet a = new LinkedHashSet();

    public oc7(ya4 ya4Var) {
        ya4Var.O("androidx.savedstate.Restarter", this);
    }

    @Override // defpackage.po7
    public final Bundle a() {
        Bundle bundleR0 = s38.r0((g76[]) Arrays.copyOf(new g76[0], 0));
        List listS1 = i81.s1(this.a);
        bundleR0.putStringArrayList("classes_to_restore", listS1 instanceof ArrayList ? (ArrayList) listS1 : new ArrayList<>(listS1));
        return bundleR0;
    }
}
