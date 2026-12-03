package androidx.compose.ui.semantics;

import kotlin.jvm.functions.Function0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class ScrollAxisRange {
    public final Function0 maxValue;
    public final Function0 value;

    public ScrollAxisRange(Function0 function0, Function0 function02) {
        this.value = function0;
        this.maxValue = function02;
    }

    public final String toString() {
        return "ScrollAxisRange(value=" + this.value.invoke() + ", maxValue=" + this.maxValue.invoke() + ", reverseScrolling=false)";
    }
}
