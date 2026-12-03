package defpackage;

import java.util.ArrayList;
import java.util.Collection;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gt extends z1 {
    public final transient byte k0;

    public gt() {
        super(tc1.b(12));
        dt1.J(3, "expectedValuesPerKey");
        this.k0 = (byte) 3;
    }

    @Override // defpackage.o2
    public final Collection n() {
        return new ArrayList(this.k0);
    }
}
