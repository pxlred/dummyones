package defpackage;

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ag7 {
    public final /* synthetic */ byte a;
    public final LinkedHashSet b;

    public ag7() {
        this.a = (byte) 1;
        this.b = new LinkedHashSet();
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return "ResolvedFeatureGroup(features=" + this.b + ")";
            default:
                return super.toString();
        }
    }

    public ag7(LinkedHashSet linkedHashSet) {
        this.a = (byte) 0;
        this.b = linkedHashSet;
    }
}
