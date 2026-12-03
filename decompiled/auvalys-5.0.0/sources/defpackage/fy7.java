package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fy7 {
    public static final fy7 b = new fy7(new HashSet());
    public static final String c;
    public final qm3 a;

    static {
        String str = ao9.a;
        c = Integer.toString(0, 36);
    }

    public fy7(HashSet hashSet) {
        this.a = qm3.k(hashSet);
    }

    public static fy7 a(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(c);
        if (parcelableArrayList == null) {
            r55.p0("SessionCommands", "Missing commands. Creating an empty SessionCommands");
            return b;
        }
        HashSet hashSet = new HashSet();
        for (int i = 0; i < parcelableArrayList.size(); i++) {
            hashSet.add(ey7.a((Bundle) parcelableArrayList.get(i)));
        }
        return new fy7(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fy7) {
            return this.a.equals(((fy7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
