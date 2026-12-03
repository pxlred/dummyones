package defpackage;

import android.view.textclassifier.TextClassification;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s39 {
    public final CharSequence a;
    public final long b;
    public final TextClassification c;
    public final ArrayList d;

    public s39(CharSequence charSequence, long j, TextClassification textClassification, ArrayList arrayList) {
        this.a = charSequence;
        this.b = j;
        this.c = textClassification;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s39)) {
            return false;
        }
        s39 s39Var = (s39) obj;
        return tt3.o0(this.a, s39Var.a) && q79.b(this.b, s39Var.b) && tt3.o0(this.c, s39Var.c) && this.d.equals(s39Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        int i = q79.c;
        return this.d.hashCode() + ((this.c.hashCode() + wl1.c(this.b, iHashCode, 31)) * 31);
    }

    public final String toString() {
        return "TextClassificationResult(text=" + ((Object) this.a) + ", selection=" + q79.h(this.b) + ", textClassification=" + this.c + ", icons=" + this.d + ")";
    }
}
