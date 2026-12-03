package androidx.compose.material3.internal;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.collection.MutableIntList;
import androidx.compose.foundation.ScrollState$$ExternalSyntheticLambda3;
import androidx.compose.material3.MenuAnchorPosition;
import androidx.compose.material3.MenuKt;
import androidx.compose.material3.MenuPositionScopeImpl;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.Stack;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;
import com.metrolist.music.db.DatabaseDao_Impl;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.uuid.UuidKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class DropdownMenuPositionProvider implements PopupPositionProvider {
    public final long contentOffset;
    public final Density density;
    public final ScrollState$$ExternalSyntheticLambda3 onPositionCalculated;
    public final ParcelableSnapshotMutableState transformOrigin$delegate;
    public final int verticalMargin;

    public DropdownMenuPositionProvider(long j, Density density) {
        int i = MenuKt.$r8$clinit;
        int iMo75roundToPx0680j_4 = density.mo75roundToPx0680j_4(48.0f);
        ScrollState$$ExternalSyntheticLambda3 scrollState$$ExternalSyntheticLambda3 = new ScrollState$$ExternalSyntheticLambda3((byte) 24);
        this.contentOffset = j;
        this.density = density;
        this.verticalMargin = iMo75roundToPx0680j_4;
        this.onPositionCalculated = scrollState$$ExternalSyntheticLambda3;
        this.transformOrigin$delegate = Stack.mutableStateOf$default(new TransformOrigin(ColorKt.TransformOrigin(0.5f, 0.5f)));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ba A[LOOP:1: B:32:0x00ba->B:46:0x00f9, LOOP_START, PHI: r3 r7
      0x00ba: PHI (r3v6 int) = (r3v3 int), (r3v9 int) binds: [B:31:0x00b8, B:46:0x00f9] A[DONT_GENERATE, DONT_INLINE]
      0x00ba: PHI (r7v2 long) = (r7v1 long), (r7v5 long) binds: [B:31:0x00b8, B:46:0x00f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fe  */
    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* renamed from: calculatePosition-llwVHH4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo210calculatePositionllwVHH4(long j, long j2, IntRect intRect, LayoutDirection layoutDirection) {
        int i;
        float f;
        float f2;
        int i2;
        int i3;
        int i4;
        long j3;
        int iRound;
        int i5;
        int iCoerceIn;
        MenuPositionScopeImpl menuPositionScopeImpl = new MenuPositionScopeImpl(j, j2, intRect, layoutDirection);
        MenuAnchorPosition menuAnchorPosition = MenuAnchorPosition.Below;
        MutableIntList mutableIntList = (MutableIntList) menuAnchorPosition.xCandidates.invoke(menuPositionScopeImpl);
        MutableIntList mutableIntList2 = (MutableIntList) menuAnchorPosition.yCandidates.invoke(menuPositionScopeImpl);
        long j4 = this.contentOffset;
        float fM798getXD9Ej5fM = DpOffset.m798getXD9Ej5fM(j4);
        Density density = this.density;
        int iMo75roundToPx0680j_4 = density.mo75roundToPx0680j_4(fM798getXD9Ej5fM);
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        int i6 = iMo75roundToPx0680j_4 * (layoutDirection == layoutDirection2 ? 1 : -1);
        int iMo75roundToPx0680j_42 = density.mo75roundToPx0680j_4(DpOffset.m799getYD9Ej5fM(j4));
        IntRange intRangeUntil = UuidKt.until(0, mutableIntList._size);
        int i7 = intRangeUntil.first;
        int i8 = intRangeUntil.last;
        if (i7 <= i8) {
            while (true) {
                int i9 = mutableIntList.get(i7) + i6;
                if (i9 >= 0) {
                    f = 1.0f;
                    f2 = 2.0f;
                    i5 = i9;
                    if (((int) (j2 >> 32)) + i9 <= ((int) (j >> 32))) {
                        i2 = i5;
                        i = 0;
                        break;
                    }
                } else {
                    i5 = i9;
                    f = 1.0f;
                    f2 = 2.0f;
                }
                if (i7 != mutableIntList._size - 1) {
                    i = 0;
                    if (i7 == i8) {
                        break;
                    }
                    i7++;
                } else {
                    int i10 = (int) (j2 >> 32);
                    int i11 = (int) (j >> 32);
                    if (i10 >= i11) {
                        iCoerceIn = Math.round((f + (layoutDirection == layoutDirection2 ? CropImageView.DEFAULT_ASPECT_RATIO : -0.0f)) * ((i11 - i10) / f2));
                        i = 0;
                    } else {
                        i = 0;
                        iCoerceIn = UuidKt.coerceIn(i5, 0, i11 - i10);
                    }
                    i2 = iCoerceIn;
                }
            }
            IntRange intRangeUntil2 = UuidKt.until(i, mutableIntList2._size);
            i3 = intRangeUntil2.first;
            i4 = intRangeUntil2.last;
            long j5 = 4294967295L;
            if (i3 > i4) {
                while (true) {
                    iRound = mutableIntList2.get(i3) + iMo75roundToPx0680j_42;
                    int i12 = this.verticalMargin;
                    if (iRound >= i12) {
                        j3 = j5;
                        if (((int) (j2 & j5)) + iRound > ((int) (j & j3)) - i12) {
                            break;
                            break;
                        }
                        break;
                    }
                    j3 = j5;
                    if (i3 != mutableIntList2._size - 1) {
                        if (i3 == i4) {
                            break;
                        }
                        i3++;
                        j5 = j3;
                    } else {
                        int i13 = (int) (j2 & j3);
                        int i14 = (int) (j & j3);
                        iRound = i13 >= i14 - (i12 * 2) ? Math.round(((i14 - i13) / f2) * f) : UuidKt.coerceIn(iRound, i12, (i14 - i12) - i13);
                    }
                }
            } else {
                j3 = 4294967295L;
            }
            iRound = i;
            long j6 = (i2 << 32) | (iRound & j3);
            this.transformOrigin$delegate.setValue(new TransformOrigin(MenuKt.calculateTransformOrigin(intRect, DatabaseDao_Impl.AnonymousClass17.m1058IntRectVbeCjmY(j6, j2))));
            return j6;
        }
        i = 0;
        f = 1.0f;
        f2 = 2.0f;
        i2 = i;
        IntRange intRangeUntil22 = UuidKt.until(i, mutableIntList2._size);
        i3 = intRangeUntil22.first;
        i4 = intRangeUntil22.last;
        long j52 = 4294967295L;
        if (i3 > i4) {
        }
        iRound = i;
        long j62 = (i2 << 32) | (iRound & j3);
        this.transformOrigin$delegate.setValue(new TransformOrigin(MenuKt.calculateTransformOrigin(intRect, DatabaseDao_Impl.AnonymousClass17.m1058IntRectVbeCjmY(j62, j2))));
        return j62;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DropdownMenuPositionProvider) {
            DropdownMenuPositionProvider dropdownMenuPositionProvider = (DropdownMenuPositionProvider) obj;
            return this.contentOffset == dropdownMenuPositionProvider.contentOffset && Intrinsics.areEqual(this.density, dropdownMenuPositionProvider.density) && this.verticalMargin == dropdownMenuPositionProvider.verticalMargin && this.onPositionCalculated == dropdownMenuPositionProvider.onPositionCalculated;
        }
        return false;
    }

    public final int hashCode() {
        return this.onPositionCalculated.hashCode() + IntIntPair$$ExternalSyntheticOutline0.m(0, IntIntPair$$ExternalSyntheticOutline0.m(this.verticalMargin, (MenuAnchorPosition.Below.hashCode() + ((this.density.hashCode() + (Long.hashCode(this.contentOffset) * 31)) * 31)) * 31, 31), 31);
    }

    public final String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + DpOffset.m800toStringimpl(this.contentOffset) + ", density=" + this.density + ", dropdownMenuAnchorPosition=" + MenuAnchorPosition.Below + ", verticalMargin=" + this.verticalMargin + ", horizontalMargin=0, onPositionCalculated=" + this.onPositionCalculated + ")";
    }
}
