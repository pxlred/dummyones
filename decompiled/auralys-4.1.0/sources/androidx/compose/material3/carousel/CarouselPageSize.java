package androidx.compose.material3.carousel;

import androidx.compose.foundation.pager.PageSize;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.Stack;
import com.metrolist.music.db.DatabaseDao_Impl;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.uuid.UuidKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class CarouselPageSize implements PageSize {
    public final float afterContentPadding;
    public final float beforeContentPadding;
    public final Function2 keylineList;
    public final ParcelableSnapshotMutableState strategyState$delegate = Stack.mutableStateOf$default(Strategy.Empty);

    public CarouselPageSize(Function2 function2, float f, float f2) {
        this.keylineList = function2;
        this.beforeContentPadding = f;
        this.afterContentPadding = f2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.ArrayList, java.util.List] */
    @Override // androidx.compose.foundation.pager.PageSize
    public final int calculateMainAxisPageSize(int i, int i2) {
        float f;
        KeylineList keylineList;
        List list;
        float f2;
        float f3;
        int i3;
        float f4;
        Object next;
        int i4;
        List list2;
        int iIntValue;
        Object next2;
        float f5 = i;
        float f6 = i2;
        KeylineList keylineList2 = (KeylineList) this.keylineList.invoke(Float.valueOf(f5), Float.valueOf(f6));
        List list3 = keylineList2.$$delegate_0;
        List list4 = keylineList2.$$delegate_0;
        int i5 = keylineList2.firstNonAnchorIndex;
        boolean zIsEmpty = list3.isEmpty();
        float f7 = this.beforeContentPadding;
        EmptyList emptyList = EmptyList.INSTANCE;
        float f8 = CropImageView.DEFAULT_ASPECT_RATIO;
        int i6 = 1;
        if (zIsEmpty) {
            keylineList = keylineList2;
            f2 = f7;
            list = emptyList;
            f3 = 0.0f;
            f = 2.0f;
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(keylineList2);
            f = 2.0f;
            if (keylineList2.getFirstFocal().offset - (keylineList2.getFirstFocal().size / 2.0f) < CropImageView.DEFAULT_ASPECT_RATIO || !keylineList2.getFirstFocal().equals(keylineList2.get(i5))) {
                keylineList = keylineList2;
                list = arrayList;
                int i7 = keylineList.firstFocalIndex - i5;
                if (i7 > 0 || keylineList.getFirstFocal().cutoff <= CropImageView.DEFAULT_ASPECT_RATIO) {
                    int i8 = 0;
                    while (i8 < i7) {
                        float f9 = f8;
                        KeylineList keylineList3 = (KeylineList) CollectionsKt.last(list);
                        int i9 = i5 + i8;
                        int size = list4.size() - 1;
                        if (i9 > 0) {
                            float f10 = keylineList.get(i9 - 1).size;
                            int i10 = i6;
                            int i11 = keylineList3.lastFocalIndex;
                            List list5 = keylineList3.$$delegate_0;
                            i3 = i7;
                            f4 = f7;
                            Iterator it = new IntRange(i11, list5.size() - 1, i10).iterator();
                            while (true) {
                                if (!((IntProgressionIterator) it).hasNext) {
                                    next = null;
                                    break;
                                }
                                next = ((IntIterator) it).next();
                                if (keylineList3.get(((Number) next).intValue()).size == f10) {
                                    break;
                                }
                            }
                            Integer num = (Integer) next;
                            size = (num != null ? num.intValue() : list5.size() - 1) - 1;
                        } else {
                            i3 = i7;
                            f4 = f7;
                        }
                        list.add(DatabaseDao_Impl.AnonymousClass17.moveKeylineAndCreateShiftedKeylineList(keylineList3, i5, size, f5, f6));
                        i8++;
                        f8 = f9;
                        i7 = i3;
                        f7 = f4;
                        i6 = 1;
                    }
                    f2 = f7;
                    f3 = f8;
                    if (f2 != f3) {
                        list.set(list.size() - 1, DatabaseDao_Impl.AnonymousClass17.createShiftedKeylineListForContentPadding((KeylineList) CollectionsKt.last(list), f5, f6, f2, ((KeylineList) CollectionsKt.last(list)).getFirstFocal(), ((KeylineList) CollectionsKt.last(list)).firstFocalIndex));
                    }
                } else {
                    list.add(DatabaseDao_Impl.AnonymousClass17.moveKeylineAndCreateShiftedKeylineList(keylineList, 0, 0, f5, f6));
                }
            } else if (f7 == CropImageView.DEFAULT_ASPECT_RATIO) {
                keylineList = keylineList2;
                f2 = f7;
                list = arrayList;
                f3 = 0.0f;
            } else {
                list = arrayList;
                keylineList = keylineList2;
                list.add(DatabaseDao_Impl.AnonymousClass17.createShiftedKeylineListForContentPadding(keylineList2, f5, f6, f7, keylineList2.getFirstFocal(), keylineList2.firstFocalIndex));
            }
            f2 = f7;
            f3 = 0.0f;
        }
        int i12 = keylineList.lastNonAnchorIndex;
        boolean zIsEmpty2 = list4.isEmpty();
        List list6 = list4;
        float f11 = this.afterContentPadding;
        EmptyList emptyList2 = emptyList;
        if (!zIsEmpty2) {
            ?? arrayList2 = new ArrayList();
            arrayList2.add(keylineList);
            if ((keylineList.getLastFocal().size / f) + keylineList.getLastFocal().offset > f5 || !keylineList.getLastFocal().equals(keylineList.get(i12))) {
                int i13 = i12 - keylineList.lastFocalIndex;
                if (i13 > 0 || keylineList.getLastFocal().cutoff <= f3) {
                    int i14 = 0;
                    while (i14 < i13) {
                        KeylineList keylineList4 = (KeylineList) CollectionsKt.last(arrayList2);
                        int i15 = i12 - i14;
                        if (i15 < list6.size() - 1) {
                            float f12 = keylineList.get(i15 + 1).size;
                            int i16 = keylineList4.firstFocalIndex - 1;
                            i4 = i13;
                            list2 = list6;
                            IntProgressionIterator intProgressionIterator = new IntProgressionIterator(i16, UuidKt.getProgressionLastElement(i16, 0, -1), -1);
                            while (true) {
                                if (!intProgressionIterator.hasNext) {
                                    next2 = null;
                                    break;
                                }
                                next2 = intProgressionIterator.next();
                                if (keylineList4.get(((Number) next2).intValue()).size == f12) {
                                    break;
                                }
                            }
                            Integer num2 = (Integer) next2;
                            iIntValue = (num2 != null ? num2.intValue() : 0) + 1;
                        } else {
                            i4 = i13;
                            list2 = list6;
                            iIntValue = 0;
                        }
                        arrayList2.add(DatabaseDao_Impl.AnonymousClass17.moveKeylineAndCreateShiftedKeylineList(keylineList4, i12, iIntValue, f5, f6));
                        i14++;
                        i13 = i4;
                        list6 = list2;
                    }
                    emptyList2 = arrayList2;
                    if (f11 != f3) {
                        arrayList2.set(arrayList2.size() - 1, DatabaseDao_Impl.AnonymousClass17.createShiftedKeylineListForContentPadding((KeylineList) CollectionsKt.last(arrayList2), f5, f6, -f11, ((KeylineList) CollectionsKt.last(arrayList2)).getLastFocal(), ((KeylineList) CollectionsKt.last(arrayList2)).lastFocalIndex));
                        emptyList2 = arrayList2;
                    }
                } else {
                    arrayList2.add(DatabaseDao_Impl.AnonymousClass17.moveKeylineAndCreateShiftedKeylineList(keylineList, 0, 0, f5, f6));
                    emptyList2 = arrayList2;
                }
            } else {
                emptyList2 = arrayList2;
                if (f11 != f3) {
                    arrayList2.add(DatabaseDao_Impl.AnonymousClass17.createShiftedKeylineListForContentPadding(keylineList, f5, f6, -f11, keylineList.getLastFocal(), keylineList.lastFocalIndex));
                    emptyList2 = arrayList2;
                }
            }
        }
        this.strategyState$delegate.setValue(new Strategy(keylineList, list, emptyList2, f5, f6, f2, f11));
        return getStrategyState().isValid ? MathKt.roundToInt(getStrategyState().getItemMainAxisSize()) : i;
    }

    public final Strategy getStrategyState() {
        return (Strategy) this.strategyState$delegate.getValue();
    }
}
