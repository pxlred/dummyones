package com.metrolist.music.ui.screens.settings.integrations;

import android.content.Context;
import com.metrolist.music.App$Companion$forgetAccount$2;
import com.metrolist.music.App$observeSettingsChanges$1$2$2$1;
import com.metrolist.music.utils.UtilsKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class DiscordSettingsKt$DiscordSettings$6$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ String $value;
    public byte label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DiscordSettingsKt$DiscordSettings$6$1$1(Context context, String str, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$context = context;
        this.$value = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        String str = this.$value;
        Context context = this.$context;
        switch (b) {
            case 0:
                return new DiscordSettingsKt$DiscordSettings$6$1$1(context, str, continuation, (byte) 0);
            case 1:
                return new DiscordSettingsKt$DiscordSettings$6$1$1(context, str, continuation, (byte) 1);
            case 2:
                return new DiscordSettingsKt$DiscordSettings$6$1$1(context, str, continuation, (byte) 2);
            case 3:
                return new DiscordSettingsKt$DiscordSettings$6$1$1(context, str, continuation, (byte) 3);
            case 4:
                return new DiscordSettingsKt$DiscordSettings$6$1$1(context, str, continuation, (byte) 4);
            case 5:
                return new DiscordSettingsKt$DiscordSettings$6$1$1(context, str, continuation, (byte) 5);
            case 6:
                return new DiscordSettingsKt$DiscordSettings$6$1$1(context, str, continuation, (byte) 6);
            case 7:
                return new DiscordSettingsKt$DiscordSettings$6$1$1(context, str, continuation, (byte) 7);
            default:
                return new DiscordSettingsKt$DiscordSettings$6$1$1(context, str, continuation, (byte) 8);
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
        return ((DiscordSettingsKt$DiscordSettings$6$1$1) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        String str = this.$value;
        Context context = this.$context;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (b) {
            case 0:
                byte b2 = this.label;
                if (b2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    App$observeSettingsChanges$1$2$2$1 app$observeSettingsChanges$1$2$2$1 = new App$observeSettingsChanges$1$2$2$1(str, null, (byte) 10);
                    this.label = (byte) 1;
                    if (UtilsKt.safeDataStoreEdit(context, app$observeSettingsChanges$1$2$2$1, this) != coroutineSingletons) {
                    }
                    break;
                } else if (b2 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (b2 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj);
                    break;
                }
                DefaultScheduler defaultScheduler = Dispatchers.Default;
                HandlerContext handlerContext = MainDispatcherLoader.dispatcher;
                App$Companion$forgetAccount$2 app$Companion$forgetAccount$2 = new App$Companion$forgetAccount$2(2, null, (byte) 19);
                this.label = (byte) 2;
                if (AwaitKt.withContext(handlerContext, app$Companion$forgetAccount$2, this) != coroutineSingletons) {
                }
                break;
            case 1:
                byte b3 = this.label;
                if (b3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    App$observeSettingsChanges$1$2$2$1 app$observeSettingsChanges$1$2$2$12 = new App$observeSettingsChanges$1$2$2$1(str, null, (byte) 3);
                    this.label = (byte) 1;
                    if (UtilsKt.safeDataStoreEdit(context, app$observeSettingsChanges$1$2$2$12, this) != coroutineSingletons) {
                    }
                    break;
                } else if (b3 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (b3 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj);
                    break;
                }
                DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                HandlerContext handlerContext2 = MainDispatcherLoader.dispatcher;
                App$Companion$forgetAccount$2 app$Companion$forgetAccount$22 = new App$Companion$forgetAccount$2(2, null, (byte) 11);
                this.label = (byte) 2;
                if (AwaitKt.withContext(handlerContext2, app$Companion$forgetAccount$22, this) != coroutineSingletons) {
                }
                break;
            case 2:
                byte b4 = this.label;
                if (b4 == 0) {
                    ResultKt.throwOnFailure(obj);
                    App$observeSettingsChanges$1$2$2$1 app$observeSettingsChanges$1$2$2$13 = new App$observeSettingsChanges$1$2$2$1(str, null, (byte) 4);
                    this.label = (byte) 1;
                    if (UtilsKt.safeDataStoreEdit(context, app$observeSettingsChanges$1$2$2$13, this) != coroutineSingletons) {
                    }
                    break;
                } else if (b4 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (b4 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj);
                    break;
                }
                DefaultScheduler defaultScheduler3 = Dispatchers.Default;
                HandlerContext handlerContext3 = MainDispatcherLoader.dispatcher;
                App$Companion$forgetAccount$2 app$Companion$forgetAccount$23 = new App$Companion$forgetAccount$2(2, null, (byte) 12);
                this.label = (byte) 2;
                if (AwaitKt.withContext(handlerContext3, app$Companion$forgetAccount$23, this) != coroutineSingletons) {
                }
                break;
            case 3:
                byte b5 = this.label;
                if (b5 == 0) {
                    ResultKt.throwOnFailure(obj);
                    App$observeSettingsChanges$1$2$2$1 app$observeSettingsChanges$1$2$2$14 = new App$observeSettingsChanges$1$2$2$1(str, null, (byte) 5);
                    this.label = (byte) 1;
                    if (UtilsKt.safeDataStoreEdit(context, app$observeSettingsChanges$1$2$2$14, this) != coroutineSingletons) {
                    }
                    break;
                } else if (b5 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (b5 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj);
                    break;
                }
                DefaultScheduler defaultScheduler4 = Dispatchers.Default;
                HandlerContext handlerContext4 = MainDispatcherLoader.dispatcher;
                App$Companion$forgetAccount$2 app$Companion$forgetAccount$24 = new App$Companion$forgetAccount$2(2, null, (byte) 13);
                this.label = (byte) 2;
                if (AwaitKt.withContext(handlerContext4, app$Companion$forgetAccount$24, this) != coroutineSingletons) {
                }
                break;
            case 4:
                byte b6 = this.label;
                if (b6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    App$observeSettingsChanges$1$2$2$1 app$observeSettingsChanges$1$2$2$15 = new App$observeSettingsChanges$1$2$2$1(str, null, (byte) 6);
                    this.label = (byte) 1;
                    if (UtilsKt.safeDataStoreEdit(context, app$observeSettingsChanges$1$2$2$15, this) != coroutineSingletons) {
                    }
                    break;
                } else if (b6 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (b6 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj);
                    break;
                }
                DefaultScheduler defaultScheduler5 = Dispatchers.Default;
                HandlerContext handlerContext5 = MainDispatcherLoader.dispatcher;
                App$Companion$forgetAccount$2 app$Companion$forgetAccount$25 = new App$Companion$forgetAccount$2(2, null, (byte) 14);
                this.label = (byte) 2;
                if (AwaitKt.withContext(handlerContext5, app$Companion$forgetAccount$25, this) != coroutineSingletons) {
                }
                break;
            case 5:
                byte b7 = this.label;
                if (b7 == 0) {
                    ResultKt.throwOnFailure(obj);
                    App$observeSettingsChanges$1$2$2$1 app$observeSettingsChanges$1$2$2$16 = new App$observeSettingsChanges$1$2$2$1(str, null, (byte) 7);
                    this.label = (byte) 1;
                    if (UtilsKt.safeDataStoreEdit(context, app$observeSettingsChanges$1$2$2$16, this) != coroutineSingletons) {
                    }
                    break;
                } else if (b7 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (b7 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj);
                    break;
                }
                DefaultScheduler defaultScheduler6 = Dispatchers.Default;
                HandlerContext handlerContext6 = MainDispatcherLoader.dispatcher;
                App$Companion$forgetAccount$2 app$Companion$forgetAccount$26 = new App$Companion$forgetAccount$2(2, null, (byte) 15);
                this.label = (byte) 2;
                if (AwaitKt.withContext(handlerContext6, app$Companion$forgetAccount$26, this) != coroutineSingletons) {
                }
                break;
            case 6:
                byte b8 = this.label;
                if (b8 == 0) {
                    ResultKt.throwOnFailure(obj);
                    App$observeSettingsChanges$1$2$2$1 app$observeSettingsChanges$1$2$2$17 = new App$observeSettingsChanges$1$2$2$1(str, null, (byte) 8);
                    this.label = (byte) 1;
                    if (UtilsKt.safeDataStoreEdit(context, app$observeSettingsChanges$1$2$2$17, this) != coroutineSingletons) {
                    }
                    break;
                } else if (b8 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (b8 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj);
                    break;
                }
                DefaultScheduler defaultScheduler7 = Dispatchers.Default;
                HandlerContext handlerContext7 = MainDispatcherLoader.dispatcher;
                App$Companion$forgetAccount$2 app$Companion$forgetAccount$27 = new App$Companion$forgetAccount$2(2, null, (byte) 16);
                this.label = (byte) 2;
                if (AwaitKt.withContext(handlerContext7, app$Companion$forgetAccount$27, this) != coroutineSingletons) {
                }
                break;
            case 7:
                byte b9 = this.label;
                if (b9 == 0) {
                    ResultKt.throwOnFailure(obj);
                    App$observeSettingsChanges$1$2$2$1 app$observeSettingsChanges$1$2$2$18 = new App$observeSettingsChanges$1$2$2$1(str, null, (byte) 9);
                    this.label = (byte) 1;
                    if (UtilsKt.safeDataStoreEdit(context, app$observeSettingsChanges$1$2$2$18, this) != coroutineSingletons) {
                    }
                    break;
                } else if (b9 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (b9 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj);
                    break;
                }
                DefaultScheduler defaultScheduler8 = Dispatchers.Default;
                HandlerContext handlerContext8 = MainDispatcherLoader.dispatcher;
                App$Companion$forgetAccount$2 app$Companion$forgetAccount$28 = new App$Companion$forgetAccount$2(2, null, (byte) 17);
                this.label = (byte) 2;
                if (AwaitKt.withContext(handlerContext8, app$Companion$forgetAccount$28, this) != coroutineSingletons) {
                }
                break;
            default:
                byte b10 = this.label;
                if (b10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    App$observeSettingsChanges$1$2$2$1 app$observeSettingsChanges$1$2$2$19 = new App$observeSettingsChanges$1$2$2$1(str, null, (byte) 11);
                    this.label = (byte) 1;
                    if (UtilsKt.safeDataStoreEdit(context, app$observeSettingsChanges$1$2$2$19, this) != coroutineSingletons) {
                    }
                    break;
                } else if (b10 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (b10 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj);
                    break;
                }
                DefaultScheduler defaultScheduler9 = Dispatchers.Default;
                HandlerContext handlerContext9 = MainDispatcherLoader.dispatcher;
                App$Companion$forgetAccount$2 app$Companion$forgetAccount$29 = new App$Companion$forgetAccount$2(2, null, (byte) 20);
                this.label = (byte) 2;
                if (AwaitKt.withContext(handlerContext9, app$Companion$forgetAccount$29, this) != coroutineSingletons) {
                }
                break;
        }
        return coroutineSingletons;
    }
}
