package androidx.compose.ui.text.style;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.ui.text.internal.InlineClassHelperKt;
import com.yalantis.ucrop.view.CropImageView;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class LineHeightStyle {
    public static final LineHeightStyle Default;
    public final float alignment;
    public final int mode;
    public final int trim;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class Alignment {
        public final float topRatio;

        public /* synthetic */ Alignment(float f) {
            this.topRatio = f;
        }

        /* renamed from: constructor-impl, reason: not valid java name */
        public static void m771constructorimpl(float f) {
            if ((CropImageView.DEFAULT_ASPECT_RATIO > f || f > 1.0f) && f != -1.0f) {
                InlineClassHelperKt.throwIllegalStateException("topRatio should be in [0..1] range or -1");
            }
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m772toStringimpl(float f) {
            m771constructorimpl(CropImageView.DEFAULT_ASPECT_RATIO);
            if (f == CropImageView.DEFAULT_ASPECT_RATIO) {
                return "LineHeightStyle.Alignment.Top";
            }
            m771constructorimpl(0.5f);
            if (f == 0.5f) {
                return "LineHeightStyle.Alignment.Center";
            }
            m771constructorimpl(-1.0f);
            if (f == -1.0f) {
                return "LineHeightStyle.Alignment.Proportional";
            }
            m771constructorimpl(1.0f);
            return f == 1.0f ? "LineHeightStyle.Alignment.Bottom" : IntIntPair$$ExternalSyntheticOutline0.m("LineHeightStyle.Alignment(topPercentage = ", f, ")");
        }

        public final boolean equals(Object obj) {
            if (obj instanceof Alignment) {
                return Float.compare(this.topRatio, ((Alignment) obj).topRatio) == 0;
            }
            return false;
        }

        public final int hashCode() {
            return Float.hashCode(this.topRatio);
        }

        public final String toString() {
            return m772toStringimpl(this.topRatio);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class Mode {
        public final int value;

        public /* synthetic */ Mode(int i) {
            this.value = i;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof Mode) {
                return this.value == ((Mode) obj).value;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.value);
        }

        public final String toString() {
            int i = this.value;
            return i == 0 ? "LineHeightStyle.Mode.Fixed" : i == 1 ? "LineHeightStyle.Mode.Minimum" : i == 2 ? "LineHeightStyle.Mode.Tight" : "Invalid";
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class Trim {
        public final int value;

        public /* synthetic */ Trim(int i) {
            this.value = i;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof Trim) {
                return this.value == ((Trim) obj).value;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.value);
        }

        public final String toString() {
            int i = this.value;
            return i == 1 ? "LineHeightStyle.Trim.FirstLineTop" : i == 16 ? "LineHeightStyle.Trim.LastLineBottom" : i == 17 ? "LineHeightStyle.Trim.Both" : i == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
        }
    }

    static {
        Alignment.m771constructorimpl(-1.0f);
        Default = new LineHeightStyle(-1.0f, 17, 0);
    }

    public LineHeightStyle(float f, int i, int i2) {
        this.alignment = f;
        this.trim = i;
        this.mode = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LineHeightStyle)) {
            return false;
        }
        LineHeightStyle lineHeightStyle = (LineHeightStyle) obj;
        return Float.compare(this.alignment, lineHeightStyle.alignment) == 0 && this.trim == lineHeightStyle.trim && this.mode == lineHeightStyle.mode;
    }

    public final int hashCode() {
        return Integer.hashCode(this.mode) + IntIntPair$$ExternalSyntheticOutline0.m(this.trim, Float.hashCode(this.alignment) * 31, 31);
    }

    public final String toString() {
        String strM772toStringimpl = Alignment.m772toStringimpl(this.alignment);
        String str = "Invalid";
        int i = this.trim;
        String str2 = i == 1 ? "LineHeightStyle.Trim.FirstLineTop" : i == 16 ? "LineHeightStyle.Trim.LastLineBottom" : i == 17 ? "LineHeightStyle.Trim.Both" : i == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
        int i2 = this.mode;
        if (i2 == 0) {
            str = "LineHeightStyle.Mode.Fixed";
        } else if (i2 == 1) {
            str = "LineHeightStyle.Mode.Minimum";
        } else if (i2 == 2) {
            str = "LineHeightStyle.Mode.Tight";
        }
        return IntIntPair$$ExternalSyntheticOutline0.m(IntIntPair$$ExternalSyntheticOutline0.m("LineHeightStyle(alignment=", strM772toStringimpl, ", trim=", str2, ",mode="), str, ")");
    }
}
