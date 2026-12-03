package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n36 {
    public final int a;

    public final boolean equals(Object obj) {
        if (obj instanceof n36) {
            return this.a == ((n36) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        int i = this.a;
        if (i == 0) {
            return "PENDING";
        }
        if (i == 1) {
            return "AVAILABLE";
        }
        if (i == 2) {
            return "UNAVAILABLE";
        }
        switch (i) {
            case DictionaryEntry.BASE_FORM /* 10 */:
                return "ERROR_OUTPUT_FAILED";
            case DictionaryEntry.READING /* 11 */:
                return "ERROR_OUTPUT_ABORTED";
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return "ERROR_OUTPUT_MISSING";
            case 13:
                return "ERROR_OUTPUT_DROPPED";
            default:
                return u06.l("OutputStatus(value=", i, ")");
        }
    }
}
