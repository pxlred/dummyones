package com.metrolist.music.ui.screens.search;

import androidx.compose.runtime.Stack;
import com.metrolist.music.recognition.MusicRecognitionService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class SearchScreenKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ byte $r8$classId;

    public /* synthetic */ SearchScreenKt$$ExternalSyntheticLambda0(byte b) {
        this.$r8$classId = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (b) {
            case 21:
                MusicRecognitionService musicRecognitionService = MusicRecognitionService.INSTANCE;
                MusicRecognitionService.reset();
                break;
        }
        return Stack.mutableStateOf$default(Boolean.FALSE);
    }
}
