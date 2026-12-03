package defpackage;

import java.util.HashSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i79 {
    public final String a;
    public final HashSet b;
    public final HashSet c;

    public i79(String str, HashSet hashSet, HashSet hashSet2) {
        this.a = str;
        this.b = hashSet;
        this.c = hashSet2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i79)) {
            return false;
        }
        i79 i79Var = (i79) obj;
        return this.a.equals(i79Var.a) && this.b.equals(i79Var.b) && this.c.equals(i79Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TitleParts(core=" + this.a + ", markers=" + this.b + ", extras=" + this.c + ")";
    }
}
