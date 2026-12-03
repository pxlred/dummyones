package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mo7 implements po7 {
    public final ya4 a;
    public boolean b;
    public Bundle c;
    public final sw8 d;

    public mo7(ya4 ya4Var, td1 td1Var) {
        ya4Var.getClass();
        this.a = ya4Var;
        this.d = new sw8(new ld1(td1Var, (byte) 5));
    }

    @Override // defpackage.po7
    public final Bundle a() {
        Bundle bundleR0 = s38.r0((g76[]) Arrays.copyOf(new g76[0], 0));
        Bundle bundle = this.c;
        if (bundle != null) {
            bundleR0.putAll(bundle);
        }
        for (Map.Entry entry : ((no7) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleA = ((nd1) ((jo7) entry.getValue()).a.i0).a();
            if (!bundleA.isEmpty()) {
                str.getClass();
                bundleR0.putBundle(str, bundleA);
            }
        }
        this.b = false;
        return bundleR0;
    }

    public final void b() {
        if (this.b) {
            return;
        }
        Bundle bundleF = this.a.F("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundleR0 = s38.r0((g76[]) Arrays.copyOf(new g76[0], 0));
        Bundle bundle = this.c;
        if (bundle != null) {
            bundleR0.putAll(bundle);
        }
        if (bundleF != null) {
            bundleR0.putAll(bundleF);
        }
        this.c = bundleR0;
        this.b = true;
    }
}
