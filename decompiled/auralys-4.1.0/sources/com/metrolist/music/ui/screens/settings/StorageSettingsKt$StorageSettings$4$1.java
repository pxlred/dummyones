package com.metrolist.music.ui.screens.settings;

import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.media3.datasource.cache.SimpleCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class StorageSettingsKt$StorageSettings$4$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ SimpleCache $playerCache;
    public final /* synthetic */ ParcelableSnapshotMutableLongState $playerCacheSize$delegate;
    public final /* synthetic */ byte $r8$classId;
    public /* synthetic */ Object L$0;
    public boolean label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ StorageSettingsKt$StorageSettings$4$1(SimpleCache simpleCache, ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$playerCache = simpleCache;
        this.$playerCacheSize$delegate = parcelableSnapshotMutableLongState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState = this.$playerCacheSize$delegate;
        SimpleCache simpleCache = this.$playerCache;
        switch (b) {
            case 0:
                StorageSettingsKt$StorageSettings$4$1 storageSettingsKt$StorageSettings$4$1 = new StorageSettingsKt$StorageSettings$4$1(simpleCache, parcelableSnapshotMutableLongState, continuation, (byte) 0);
                storageSettingsKt$StorageSettings$4$1.L$0 = obj;
                return storageSettingsKt$StorageSettings$4$1;
            default:
                StorageSettingsKt$StorageSettings$4$1 storageSettingsKt$StorageSettings$4$12 = new StorageSettingsKt$StorageSettings$4$1(simpleCache, parcelableSnapshotMutableLongState, continuation, (byte) 1);
                storageSettingsKt$StorageSettings$4$12.L$0 = obj;
                return storageSettingsKt$StorageSettings$4$12;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (b) {
        }
        return ((StorageSettingsKt$StorageSettings$4$1) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0039 -> B:42:0x003d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0078 -> B:44:0x007c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Long lValueOf;
        Long lValueOf2;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        SimpleCache simpleCache = this.$playerCache;
        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState = this.$playerCacheSize$delegate;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (b) {
            case 0:
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                boolean z = this.label;
                if (!z) {
                    ResultKt.throwOnFailure(obj);
                    if (AwaitKt.isActive(coroutineScope)) {
                    }
                } else if (!z) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj);
                    try {
                    } catch (Exception unused) {
                        lValueOf = null;
                    }
                    lValueOf = Long.valueOf(simpleCache.getCacheSpace());
                    parcelableSnapshotMutableLongState.setLongValue(lValueOf == null ? lValueOf.longValue() : 0L);
                    if (AwaitKt.isActive(coroutineScope)) {
                        this.L$0 = coroutineScope;
                        this.label = true;
                        if (AwaitKt.delay(500L, this) == coroutineSingletons) {
                            break;
                        }
                        lValueOf = Long.valueOf(simpleCache.getCacheSpace());
                        parcelableSnapshotMutableLongState.setLongValue(lValueOf == null ? lValueOf.longValue() : 0L);
                        if (AwaitKt.isActive(coroutineScope)) {
                        }
                    }
                }
                break;
            default:
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                boolean z2 = this.label;
                if (!z2) {
                    ResultKt.throwOnFailure(obj);
                    if (AwaitKt.isActive(coroutineScope2)) {
                    }
                } else if (!z2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj);
                    try {
                    } catch (Exception unused2) {
                        lValueOf2 = null;
                    }
                    lValueOf2 = Long.valueOf(simpleCache.getCacheSpace());
                    parcelableSnapshotMutableLongState.setLongValue(lValueOf2 == null ? lValueOf2.longValue() : 0L);
                    if (AwaitKt.isActive(coroutineScope2)) {
                        this.L$0 = coroutineScope2;
                        this.label = true;
                        if (AwaitKt.delay(500L, this) == coroutineSingletons) {
                            break;
                        }
                        lValueOf2 = Long.valueOf(simpleCache.getCacheSpace());
                        parcelableSnapshotMutableLongState.setLongValue(lValueOf2 == null ? lValueOf2.longValue() : 0L);
                        if (AwaitKt.isActive(coroutineScope2)) {
                        }
                    }
                }
                break;
        }
        return null;
    }
}
