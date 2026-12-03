package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jq7 implements q46 {
    public final int X;
    public final List Y;
    public Float Z = null;
    public Float h0 = null;
    public yp7 i0 = null;
    public yp7 j0 = null;

    public jq7(int i, ArrayList arrayList) {
        this.X = i;
        this.Y = arrayList;
    }

    @Override // defpackage.q46
    public final boolean K() {
        return this.Y.contains(this);
    }
}
