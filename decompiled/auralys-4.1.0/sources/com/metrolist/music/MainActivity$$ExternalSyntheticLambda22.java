package com.metrolist.music;

import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.foundation.text.selection.SelectionMagnifierKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.navigation.NavBackStackEntry;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.metrolist.music.db.entities.Song;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class MainActivity$$ExternalSyntheticLambda22 implements Function0 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ State f$0;

    public /* synthetic */ MainActivity$$ExternalSyntheticLambda22(State state, byte b) {
        this.$r8$classId = b;
        this.f$0 = state;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        float fFloatValue = CropImageView.DEFAULT_ASPECT_RATIO;
        State state = this.f$0;
        switch (b) {
            case 0:
                int i = MainActivity.$r8$clinit;
                NavBackStackEntry navBackStackEntry = (NavBackStackEntry) state.getValue();
                if (navBackStackEntry != null && (r5 = navBackStackEntry.destination) != null) {
                    break;
                }
                break;
            case 1:
                Offset offset = (Offset) state.getValue();
                long j = offset.packedValue;
                break;
            case 2:
                AnimationVector2D animationVector2D = SelectionMagnifierKt.UnspecifiedAnimationVector2D;
                Offset offset2 = (Offset) state.getValue();
                long j2 = offset2.packedValue;
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                if (state != null) {
                    fFloatValue = ((Number) state.getValue()).floatValue();
                }
                break;
            case 9:
                if (state != null) {
                    fFloatValue = ((Number) state.getValue()).floatValue();
                }
                break;
            case 10:
                break;
            case 11:
                List list = (List) state.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (Intrinsics.areEqual(((NavBackStackEntry) obj).destination.navigatorName, "composable")) {
                        arrayList.add(obj);
                    }
                }
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                int i2 = MainActivity.$r8$clinit;
                String str = (String) state.getValue();
                if (str != null && StringsKt__StringsJVMKt.startsWith(str, "search/", false)) {
                    z = true;
                }
                break;
            case 17:
                Song song = (Song) state.getValue();
                if (song != null) {
                    break;
                }
                break;
            case 18:
                Song song2 = (Song) state.getValue();
                if (song2 != null) {
                    break;
                }
                break;
        }
        return Float.valueOf(((Number) state.getValue()).floatValue());
    }
}
