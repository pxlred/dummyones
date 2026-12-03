package androidx.compose.material3;

import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;
import kotlin.uuid.UuidKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class TooltipPositionProviderImpl implements PopupPositionProvider {
    public final int tooltipAnchorSpacing;
    public final long windowContainerSize;

    public TooltipPositionProviderImpl(int i, long j) {
        this.tooltipAnchorSpacing = i;
        this.windowContainerSize = j;
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* renamed from: calculatePosition-llwVHH4 */
    public final long mo210calculatePositionllwVHH4(long j, long j2, IntRect intRect, LayoutDirection layoutDirection) {
        int i = (int) (j2 >> 32);
        int iCoerceIn = UuidKt.coerceIn(((intRect.getWidth() - i) / 2) + intRect.left, 0, Math.max(0, ((int) (this.windowContainerSize >> 32)) - i));
        int i2 = intRect.top - ((int) (j2 & 4294967295L));
        int i3 = this.tooltipAnchorSpacing;
        int i4 = i2 - i3;
        if (i4 < 0) {
            i4 = intRect.bottom + i3;
        }
        return (iCoerceIn << 32) | (UuidKt.coerceIn(i4, 0, Math.max(0, ((int) (r1 & 4294967295L)) - r8)) & 4294967295L);
    }
}
