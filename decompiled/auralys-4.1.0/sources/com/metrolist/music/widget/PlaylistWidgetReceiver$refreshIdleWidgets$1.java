package com.metrolist.music.widget;

import android.appwidget.AppWidgetManager;
import android.content.BroadcastReceiver;
import android.os.Bundle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.ConnectionPool;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class PlaylistWidgetReceiver$refreshIdleWidgets$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int[] $appWidgetIds;
    public final /* synthetic */ AppWidgetManager $appWidgetManager;
    public final /* synthetic */ BroadcastReceiver.PendingResult $pendingResult;
    public int I$0;
    public int I$1;
    public int[] L$0;
    public PlaylistWidgetReceiver L$1;
    public AppWidgetManager L$2;
    public boolean label;
    public final /* synthetic */ PlaylistWidgetReceiver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaylistWidgetReceiver$refreshIdleWidgets$1(int[] iArr, BroadcastReceiver.PendingResult pendingResult, PlaylistWidgetReceiver playlistWidgetReceiver, AppWidgetManager appWidgetManager, Continuation continuation) {
        super(2, continuation);
        this.$appWidgetIds = iArr;
        this.$pendingResult = pendingResult;
        this.this$0 = playlistWidgetReceiver;
        this.$appWidgetManager = appWidgetManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PlaylistWidgetReceiver$refreshIdleWidgets$1(this.$appWidgetIds, this.$pendingResult, this.this$0, this.$appWidgetManager, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PlaylistWidgetReceiver$refreshIdleWidgets$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032 A[Catch: all -> 0x0019, Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:6:0x0015, B:15:0x0032, B:17:0x0038, B:22:0x0056, B:23:0x005b, B:13:0x0024), top: B:31:0x0007, outer: #1 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0051 -> B:21:0x0054). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int[] iArr;
        PlaylistWidgetReceiver playlistWidgetReceiver;
        int length;
        AppWidgetManager appWidgetManager;
        int i;
        boolean z = this.label;
        BroadcastReceiver.PendingResult pendingResult = this.$pendingResult;
        try {
            try {
            } catch (Exception unused) {
                Timber.Forest.tag("PlaylistWidgetReceiver");
                ConnectionPool.e$1(new Object[0]);
            }
            if (!z) {
                ResultKt.throwOnFailure(obj);
                int[] iArr2 = this.$appWidgetIds;
                PlaylistWidgetReceiver playlistWidgetReceiver2 = this.this$0;
                AppWidgetManager appWidgetManager2 = this.$appWidgetManager;
                iArr = iArr2;
                playlistWidgetReceiver = playlistWidgetReceiver2;
                length = iArr2.length;
                appWidgetManager = appWidgetManager2;
                i = 0;
                if (i < length) {
                }
                return Unit.INSTANCE;
            }
            if (!z) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            length = this.I$1;
            i = this.I$0;
            appWidgetManager = this.L$2;
            playlistWidgetReceiver = this.L$1;
            iArr = this.L$0;
            ResultKt.throwOnFailure(obj);
            i++;
            if (i < length) {
                int i2 = iArr[i];
                PlaylistWidgetManager playlistWidgetManager = playlistWidgetReceiver.playlistWidgetManager;
                if (playlistWidgetManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playlistWidgetManager");
                    throw null;
                }
                Bundle appWidgetOptions = appWidgetManager.getAppWidgetOptions(i2);
                appWidgetOptions.getClass();
                this.L$0 = iArr;
                this.L$1 = playlistWidgetReceiver;
                this.L$2 = appWidgetManager;
                this.I$0 = i;
                this.I$1 = length;
                this.label = true;
                Object objUpdateIdleWidget = playlistWidgetManager.updateIdleWidget(i2, appWidgetOptions, this);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objUpdateIdleWidget == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i++;
                if (i < length) {
                }
            }
            return Unit.INSTANCE;
        } finally {
            pendingResult.finish();
        }
    }
}
