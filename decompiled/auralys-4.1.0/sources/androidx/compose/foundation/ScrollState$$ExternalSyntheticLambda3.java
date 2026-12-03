package androidx.compose.foundation;

import androidx.compose.animation.EnterExitState;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.foundation.layout.LimitInsets;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.layout.LazySaveableStateHolder;
import androidx.compose.foundation.pager.DefaultPagerState;
import androidx.compose.foundation.text.TextFieldScrollerPosition;
import androidx.compose.material3.SegmentedButtonDefaults;
import androidx.compose.material3.TimePickerStateImpl;
import androidx.compose.material3.TopAppBarState;
import androidx.compose.material3.carousel.CarouselPagerState;
import androidx.compose.material3.carousel.CarouselState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.ui.layout.Measurable;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class ScrollState$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ byte $r8$classId;

    public /* synthetic */ ScrollState$$ExternalSyntheticLambda3(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case 0:
                break;
            case 1:
                Map map = VisibilityThresholdsKt.VisibilityThresholdMap;
                break;
            case 2:
                EnterExitState enterExitState = (EnterExitState) obj2;
                if (((EnterExitState) obj) == enterExitState && enterExitState == EnterExitState.PostExit) {
                    z = true;
                }
                break;
            case 3:
                LazyListState lazyListState = (LazyListState) obj2;
                break;
            case 4:
                ((Integer) obj2).intValue();
                break;
            case 5:
                LazyGridState lazyGridState = (LazyGridState) obj2;
                break;
            case 6:
                Map mapPerformSave = ((LazySaveableStateHolder) obj2).performSave();
                if (mapPerformSave.isEmpty()) {
                }
                break;
            case 7:
                DefaultPagerState defaultPagerState = (DefaultPagerState) obj2;
                break;
            case 8:
                TextFieldScrollerPosition textFieldScrollerPosition = (TextFieldScrollerPosition) obj2;
                break;
            case 9:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                GapComposer gapComposer = (GapComposer) composer;
                if (!gapComposer.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                    gapComposer.skipToGroupEnd();
                    break;
                }
                break;
            case 10:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                GapComposer gapComposer2 = (GapComposer) composer2;
                if (!gapComposer2.shouldExecute(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    gapComposer2.skipToGroupEnd();
                    break;
                }
                break;
            case 11:
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                GapComposer gapComposer3 = (GapComposer) composer3;
                if (!gapComposer3.shouldExecute(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    gapComposer3.skipToGroupEnd();
                    break;
                }
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                GapComposer gapComposer4 = (GapComposer) composer4;
                if (!gapComposer4.shouldExecute(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    gapComposer4.skipToGroupEnd();
                    break;
                }
                break;
            case 13:
                Composer composer5 = (Composer) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                GapComposer gapComposer5 = (GapComposer) composer5;
                if (!gapComposer5.shouldExecute(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    gapComposer5.skipToGroupEnd();
                    break;
                }
                break;
            case 14:
                Composer composer6 = (Composer) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                GapComposer gapComposer6 = (GapComposer) composer6;
                if (!gapComposer6.shouldExecute(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    gapComposer6.skipToGroupEnd();
                    break;
                } else {
                    SegmentedButtonDefaults.INSTANCE.ActiveIcon(6, gapComposer6);
                    break;
                }
            case 15:
            case 24:
                break;
            case 16:
                ((Integer) obj2).getClass();
                GapComposer gapComposer7 = (GapComposer) ((Composer) obj);
                gapComposer7.startReplaceGroup(-511854661);
                WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
                LimitInsets limitInsets = new LimitInsets(OffsetKt.current(gapComposer7).safeDrawing, 48);
                gapComposer7.end(false);
                break;
            case 17:
                break;
            case 18:
                break;
            case 19:
                break;
            case 20:
                TimePickerStateImpl timePickerStateImpl = (TimePickerStateImpl) obj2;
                break;
            case 21:
                TopAppBarState topAppBarState = (TopAppBarState) obj2;
                break;
            case 22:
                CarouselPagerState carouselPagerState = (CarouselPagerState) obj2;
                break;
            case 23:
                CarouselState carouselState = (CarouselState) obj2;
                Integer numValueOf = Integer.valueOf(carouselState.pagerState.getCurrentPage());
                CarouselPagerState carouselPagerState2 = carouselState.pagerState;
                break;
        }
        return Integer.valueOf(((Measurable) obj).maxIntrinsicHeight(((Integer) obj2).intValue()));
    }
}
