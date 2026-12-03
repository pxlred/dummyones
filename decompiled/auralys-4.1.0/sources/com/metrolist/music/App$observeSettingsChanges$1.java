package com.metrolist.music;

import com.metrolist.innertube.YouTube;
import com.metrolist.music.db.DatabaseDao$songs$$inlined$map$1;
import com.metrolist.music.utils.UtilsKt;
import java.io.IOException;
import java.io.Serializable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.ConnectionPool;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class App$observeSettingsChanges$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ byte $r8$classId;
    public boolean label;
    public final /* synthetic */ App this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ App$observeSettingsChanges$1(App app, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.this$0 = app;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        App app = this.this$0;
        switch (b) {
            case 0:
                return new App$observeSettingsChanges$1(app, continuation, (byte) 0);
            case 1:
                return new App$observeSettingsChanges$1(app, continuation, (byte) 1);
            case 2:
                return new App$observeSettingsChanges$1(app, continuation, (byte) 2);
            case 3:
                return new App$observeSettingsChanges$1(app, continuation, (byte) 3);
            case 4:
                return new App$observeSettingsChanges$1(app, continuation, (byte) 4);
            case 5:
                return new App$observeSettingsChanges$1(app, continuation, (byte) 5);
            default:
                return new App$observeSettingsChanges$1(app, continuation, (byte) 6);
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
        return ((App$observeSettingsChanges$1) create(coroutineScope, continuation)).invokeSuspend(unit);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        App app = this.this$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        byte b2 = 1;
        switch (b) {
            case 0:
                boolean z = this.label;
                if (!z) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowDistinctUntilChanged = StateFlowKt.distinctUntilChanged(new DatabaseDao$songs$$inlined$map$1(UtilsKt.getDataStore(app).getData(), (byte) 2));
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(app, (byte) 0);
                    this.label = true;
                    if (flowDistinctUntilChanged.collect(anonymousClass2, this) == coroutineSingletons) {
                        break;
                    }
                } else if (!z) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj);
                    break;
                }
                break;
            case 1:
                boolean z2 = this.label;
                if (!z2) {
                    ResultKt.throwOnFailure(obj);
                    DatabaseDao$songs$$inlined$map$1 databaseDao$songs$$inlined$map$1 = new DatabaseDao$songs$$inlined$map$1(UtilsKt.getDataStore(app).getData(), (byte) 1);
                    this.label = true;
                    Object objFirst = StateFlowKt.first(databaseDao$songs$$inlined$map$1, this);
                    if (objFirst == coroutineSingletons) {
                        break;
                    }
                } else if (!z2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj);
                    break;
                }
                break;
            case 2:
                boolean z3 = this.label;
                if (!z3) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowDistinctUntilChanged2 = StateFlowKt.distinctUntilChanged(new DatabaseDao$songs$$inlined$map$1(UtilsKt.getDataStore(app).getData(), (byte) 3));
                    App$observeSettingsChanges$2$2 app$observeSettingsChanges$2$2 = App$observeSettingsChanges$2$2.INSTANCE;
                    this.label = true;
                    if (flowDistinctUntilChanged2.collect(app$observeSettingsChanges$2$2, this) == coroutineSingletons) {
                        break;
                    }
                } else if (!z3) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj);
                    break;
                }
                break;
            case 3:
                boolean z4 = this.label;
                if (!z4) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowDistinctUntilChanged3 = StateFlowKt.distinctUntilChanged(new DatabaseDao$songs$$inlined$map$1(UtilsKt.getDataStore(app).getData(), (byte) 4));
                    App$observeSettingsChanges$2$2 app$observeSettingsChanges$2$22 = App$observeSettingsChanges$2$2.INSTANCE$1;
                    this.label = true;
                    if (flowDistinctUntilChanged3.collect(app$observeSettingsChanges$2$22, this) == coroutineSingletons) {
                        break;
                    }
                } else if (!z4) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj);
                    break;
                }
                break;
            case 4:
                boolean z5 = this.label;
                if (!z5) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowDistinctUntilChanged4 = StateFlowKt.distinctUntilChanged(new DatabaseDao$songs$$inlined$map$1(UtilsKt.getDataStore(app).getData(), (byte) 5));
                    AnonymousClass2 anonymousClass22 = new AnonymousClass2(app, b2);
                    this.label = true;
                    if (flowDistinctUntilChanged4.collect(anonymousClass22, this) == coroutineSingletons) {
                        break;
                    }
                } else if (!z5) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj);
                    break;
                }
                break;
            case 5:
                boolean z6 = this.label;
                if (!z6) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowDistinctUntilChanged5 = StateFlowKt.distinctUntilChanged(new DatabaseDao$songs$$inlined$map$1(UtilsKt.getDataStore(app).getData(), (byte) 6));
                    App$observeSettingsChanges$2$2 app$observeSettingsChanges$2$23 = App$observeSettingsChanges$2$2.INSTANCE$2;
                    this.label = true;
                    if (flowDistinctUntilChanged5.collect(app$observeSettingsChanges$2$23, this) == coroutineSingletons) {
                        break;
                    }
                } else if (!z6) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj);
                    break;
                }
                break;
            default:
                boolean z7 = this.label;
                if (!z7) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowDistinctUntilChanged6 = StateFlowKt.distinctUntilChanged(new DatabaseDao$songs$$inlined$map$1(UtilsKt.getDataStore(app).getData(), (byte) 7));
                    App$observeSettingsChanges$2$2 app$observeSettingsChanges$2$24 = App$observeSettingsChanges$2$2.INSTANCE$3;
                    this.label = true;
                    if (flowDistinctUntilChanged6.collect(app$observeSettingsChanges$2$24, this) == coroutineSingletons) {
                        break;
                    }
                } else if (!z7) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ResultKt.throwOnFailure(obj);
                    break;
                }
                break;
        }
        return coroutineSingletons;
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.App$observeSettingsChanges$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public final /* synthetic */ byte $r8$classId;
        public final /* synthetic */ App this$0;

        public /* synthetic */ AnonymousClass2(App app, byte b) {
            this.$r8$classId = b;
            this.this$0 = app;
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
        
            if (r9 == null) goto L29;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object emit(String str, Continuation continuation) throws IOException {
            App$observeSettingsChanges$1$2$emit$1 app$observeSettingsChanges$1$2$emit$1;
            YouTube youTube;
            Object obj;
            YouTube youTube2;
            IOException e;
            YouTube youTube3;
            App$observeSettingsChanges$1$2$2$1 app$observeSettingsChanges$1$2$2$1;
            if (continuation instanceof App$observeSettingsChanges$1$2$emit$1) {
                app$observeSettingsChanges$1$2$emit$1 = (App$observeSettingsChanges$1$2$emit$1) continuation;
                int i = app$observeSettingsChanges$1$2$emit$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    app$observeSettingsChanges$1$2$emit$1.label = i - Integer.MIN_VALUE;
                } else {
                    app$observeSettingsChanges$1$2$emit$1 = new App$observeSettingsChanges$1$2$emit$1(this, continuation);
                }
            }
            Object obj2 = app$observeSettingsChanges$1$2$emit$1.result;
            int i2 = app$observeSettingsChanges$1$2$emit$1.label;
            String str2 = null;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj2);
                youTube = YouTube.INSTANCE;
                if (str != null) {
                    if (str.equals("null")) {
                        str = null;
                    }
                }
                app$observeSettingsChanges$1$2$emit$1.L$1 = youTube;
                app$observeSettingsChanges$1$2$emit$1.label = 1;
                Serializable serializableM1048visitorDataIoAF18A = youTube.m1048visitorDataIoAF18A(app$observeSettingsChanges$1$2$emit$1);
                if (serializableM1048visitorDataIoAF18A != coroutineSingletons) {
                    obj = serializableM1048visitorDataIoAF18A;
                    youTube2 = youTube;
                }
                return coroutineSingletons;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                youTube3 = app$observeSettingsChanges$1$2$emit$1.L$3;
                str = (String) app$observeSettingsChanges$1$2$emit$1.L$1;
                try {
                    ResultKt.throwOnFailure(obj2);
                } catch (IOException e2) {
                    e = e2;
                    Timber.Forest.getClass();
                    ConnectionPool.e$1(new Object[0]);
                    e.printStackTrace();
                    youTube = youTube3;
                    str2 = str;
                    youTube.getClass();
                    YouTube.setVisitorData(str2);
                    return Unit.INSTANCE;
                }
                youTube = youTube3;
                str2 = str;
                youTube.getClass();
                YouTube.setVisitorData(str2);
                return Unit.INSTANCE;
            }
            youTube2 = (YouTube) app$observeSettingsChanges$1$2$emit$1.L$1;
            ResultKt.throwOnFailure(obj2);
            obj = ((Result) obj2).value;
            if (obj instanceof Result.Failure) {
                obj = null;
            }
            String str3 = (String) obj;
            if (str3 == null) {
                youTube = youTube2;
                youTube.getClass();
                YouTube.setVisitorData(str2);
                return Unit.INSTANCE;
            }
            App app = this.this$0;
            try {
                app$observeSettingsChanges$1$2$2$1 = new App$observeSettingsChanges$1$2$2$1(str3, null, (byte) 0);
                app$observeSettingsChanges$1$2$emit$1.L$1 = str3;
                app$observeSettingsChanges$1$2$emit$1.L$3 = youTube2;
                app$observeSettingsChanges$1$2$emit$1.label = 2;
            } catch (IOException e3) {
                e = e3;
                youTube3 = youTube2;
                str = str3;
                Timber.Forest.getClass();
                ConnectionPool.e$1(new Object[0]);
                e.printStackTrace();
                youTube = youTube3;
                str2 = str;
                youTube.getClass();
                YouTube.setVisitorData(str2);
                return Unit.INSTANCE;
            }
            if (UtilsKt.safeDataStoreEdit(app, app$observeSettingsChanges$1$2$2$1, app$observeSettingsChanges$1$2$emit$1) != coroutineSingletons) {
                youTube3 = youTube2;
                str = str3;
                youTube = youTube3;
                str2 = str;
                youTube.getClass();
                YouTube.setVisitorData(str2);
                return Unit.INSTANCE;
            }
            return coroutineSingletons;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) throws IOException {
            switch (this.$r8$classId) {
                case 0:
                    return emit((String) obj, continuation);
                default:
                    String str = (String) obj;
                    try {
                        YouTube youTube = YouTube.INSTANCE;
                        YouTube.setCookie(str);
                    } catch (Exception unused) {
                        Timber.Forest.getClass();
                        ConnectionPool.e$1(new Object[0]);
                        Object objForgetAccount = App.Companion.forgetAccount(this.this$0, continuation);
                        if (objForgetAccount == CoroutineSingletons.COROUTINE_SUSPENDED) {
                            return objForgetAccount;
                        }
                    }
                    return Unit.INSTANCE;
            }
        }
    }
}
