package com.metrolist.music;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.material3.ExposedDropdownMenuAnchorType;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.layout.LayoutCoordinates;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class MainActivity$$ExternalSyntheticLambda29 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ MutableState f$0;

    public /* synthetic */ MainActivity$$ExternalSyntheticLambda29(MutableState mutableState, byte b) {
        this.$r8$classId = b;
        this.f$0 = mutableState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        MutableState mutableState = this.f$0;
        switch (b) {
            case 0:
                int i = MainActivity.$r8$clinit;
                mutableState.setValue(Boolean.FALSE);
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                if (mutableState != null) {
                    break;
                }
                break;
            case 5:
                Boolean bool = (Boolean) mutableState.getValue();
                bool.booleanValue();
                break;
            case 6:
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) mutableState.getValue();
                if (layoutCoordinates == null) {
                    InlineClassHelperKt.throwIllegalStateExceptionForNullCheck("Required value was null.");
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2();
                    break;
                } else {
                    break;
                }
            case 7:
                LayoutCoordinates layoutCoordinates2 = (LayoutCoordinates) mutableState.getValue();
                if (layoutCoordinates2 == null) {
                    InlineClassHelperKt.throwIllegalStateExceptionForNullCheck("Required value was null.");
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2();
                    break;
                } else {
                    break;
                }
            case 8:
                LayoutCoordinates layoutCoordinates3 = (LayoutCoordinates) mutableState.getValue();
                if (layoutCoordinates3 == null) {
                    InlineClassHelperKt.throwIllegalStateExceptionForNullCheck("Required value was null.");
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2();
                    break;
                } else {
                    break;
                }
            case 9:
                mutableState.setValue(unit);
                break;
            case 10:
                ((ExposedDropdownMenuAnchorType) mutableState.getValue()).getClass();
                mutableState.setValue(new ExposedDropdownMenuAnchorType());
                break;
            case 11:
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                int i2 = MainActivity.$r8$clinit;
                mutableState.setValue(null);
                break;
            case 13:
                int i3 = MainActivity.$r8$clinit;
                mutableState.setValue(null);
                break;
            case 14:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                break;
            case 15:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 16:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 17:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 18:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 19:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 20:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 21:
                mutableState.setValue(null);
                break;
            case 22:
                mutableState.setValue("daily");
                break;
            case 23:
                mutableState.setValue("custom");
                break;
            case 24:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                break;
            case 25:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                break;
            case 26:
                mutableState.setValue("global_start");
                break;
            case 27:
                mutableState.setValue("global_end");
                break;
            case 28:
                mutableState.setValue("weekends_start");
                break;
            default:
                mutableState.setValue("weekends_end");
                break;
        }
        return unit;
    }
}
