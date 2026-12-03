package com.metrolist.music.ui.screens;

import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import com.metrolist.music.constants.DensityScale;
import com.yalantis.ucrop.R;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class HomeScreenKt$$ExternalSyntheticLambda21 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ float f$0;

    public /* synthetic */ HomeScreenKt$$ExternalSyntheticLambda21(float f, byte b) {
        this.$r8$classId = b;
        this.f$0 = f;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object next;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        float f = this.f$0;
        switch (b) {
            case 0:
            case 1:
            case 2:
                break;
            case 3:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                GapComposer gapComposer = (GapComposer) composer;
                if (!gapComposer.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                    gapComposer.skipToGroupEnd();
                    break;
                } else {
                    TextKt.m352TextNvy7gAk(MathKt.stringResource(R.string.sensitivity_percentage, new Object[]{Integer.valueOf(MathKt.roundToInt(f * 100.0f))}, gapComposer), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, null, gapComposer, 0, 0, 262142);
                    break;
                }
            case 4:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                GapComposer gapComposer2 = (GapComposer) composer2;
                if (!gapComposer2.shouldExecute(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    gapComposer2.skipToGroupEnd();
                    break;
                } else {
                    TextKt.m352TextNvy7gAk(MathKt.roundToInt(f) + " sp", null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, null, gapComposer2, 0, 0, 262142);
                    break;
                }
            case 5:
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                GapComposer gapComposer3 = (GapComposer) composer3;
                if (!gapComposer3.shouldExecute(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    gapComposer3.skipToGroupEnd();
                    break;
                } else {
                    TextKt.m352TextNvy7gAk(String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1)), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, null, gapComposer3, 0, 0, 262142);
                    break;
                }
            case 6:
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                GapComposer gapComposer4 = (GapComposer) composer4;
                if (!gapComposer4.shouldExecute(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    gapComposer4.skipToGroupEnd();
                    break;
                } else {
                    DensityScale.Companion.getClass();
                    Iterator it = DensityScale.$ENTRIES.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((DensityScale) next).value == f) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    DensityScale densityScale = (DensityScale) next;
                    if (densityScale == null) {
                        densityScale = DensityScale.NATIVE;
                    }
                    TextKt.m352TextNvy7gAk(densityScale.label, null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, null, gapComposer4, 0, 0, 262142);
                    break;
                }
            default:
                Composer composer5 = (Composer) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                GapComposer gapComposer5 = (GapComposer) composer5;
                if (!gapComposer5.shouldExecute(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    gapComposer5.skipToGroupEnd();
                    break;
                } else {
                    TextKt.m352TextNvy7gAk(MathKt.stringResource(R.string.sensitivity_percentage, new Object[]{Integer.valueOf(MathKt.roundToInt(f * 100.0f))}, gapComposer5), null, 0L, 0L, null, null, null, 0L, null, 0L, 0, false, 0, 0, null, gapComposer5, 0, 0, 262142);
                    break;
                }
        }
        return unit;
    }
}
