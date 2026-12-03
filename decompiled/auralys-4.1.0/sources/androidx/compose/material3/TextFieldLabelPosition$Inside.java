package androidx.compose.material3;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class TextFieldLabelPosition$Inside extends ScrimKt {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextFieldLabelPosition$Inside)) {
            return false;
        }
        BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
        return horizontal.equals(horizontal) && horizontal.equals(horizontal);
    }

    public final int hashCode() {
        return Float.hashCode(-1.0f) + IntIntPair$$ExternalSyntheticOutline0.m(-1.0f, Boolean.hashCode(false) * 31, 31);
    }

    public final String toString() {
        BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
        return "Inside(isAlwaysMinimized=false, minimizedAlignment=" + horizontal + ", expandedAlignment=" + horizontal + ")";
    }
}
