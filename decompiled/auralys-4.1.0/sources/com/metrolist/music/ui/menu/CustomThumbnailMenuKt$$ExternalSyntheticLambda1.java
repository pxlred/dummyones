package com.metrolist.music.ui.menu;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Stack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class CustomThumbnailMenuKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ Function0 f$0;
    public final /* synthetic */ Function0 f$1;
    public final /* synthetic */ Function0 f$2;

    public /* synthetic */ CustomThumbnailMenuKt$$ExternalSyntheticLambda1(Function0 function0, Function0 function02, Function0 function03, int i, byte b) {
        this.$r8$classId = b;
        this.f$0 = function0;
        this.f$1 = function02;
        this.f$2 = function03;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Function0 function0 = this.f$2;
        Function0 function02 = this.f$1;
        Function0 function03 = this.f$0;
        Composer composer = (Composer) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                AlbumMenuKt.CustomThumbnailMenu(function03, function02, function0, composer, Stack.updateChangedFlags(1));
                break;
            default:
                AlbumMenuKt.CachePlaylistMenu(function03, function02, function0, composer, Stack.updateChangedFlags(7));
                break;
        }
        return unit;
    }
}
