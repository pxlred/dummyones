package com.metrolist.music.ui.screens.search;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences$Key;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.metrolist.music.utils.UtilsKt;
import dev.chrisbanes.haze.RenderScriptBlurEffect$updateSurface$2$4;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$2 implements MutableState {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ CoroutineScope $coroutineScope;
    public final /* synthetic */ Preferences$Key $key;
    public final /* synthetic */ State $state;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.ui.screens.search.SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ Preferences$Key $key;
        public final /* synthetic */ byte $r8$classId;
        public final /* synthetic */ Enum $value;
        public boolean label;

        /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
        /* renamed from: com.metrolist.music.ui.screens.search.SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$2$1$1, reason: invalid class name and collision with other inner class name */
        public final class C00081 extends SuspendLambda implements Function2 {
            public final /* synthetic */ Preferences$Key $key;
            public final /* synthetic */ byte $r8$classId;
            public final /* synthetic */ Enum $value;
            public /* synthetic */ Object L$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public /* synthetic */ C00081(Preferences$Key preferences$Key, Enum r2, Continuation continuation, byte b) {
                super(2, continuation);
                this.$r8$classId = b;
                this.$key = preferences$Key;
                this.$value = r2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        C00081 c00081 = new C00081(this.$key, this.$value, continuation, (byte) 0);
                        c00081.L$0 = obj;
                        return c00081;
                    case 1:
                        C00081 c000812 = new C00081(this.$key, this.$value, continuation, (byte) 1);
                        c000812.L$0 = obj;
                        return c000812;
                    case 2:
                        C00081 c000813 = new C00081(this.$key, this.$value, continuation, (byte) 2);
                        c000813.L$0 = obj;
                        return c000813;
                    case 3:
                        C00081 c000814 = new C00081(this.$key, this.$value, continuation, (byte) 3);
                        c000814.L$0 = obj;
                        return c000814;
                    case 4:
                        C00081 c000815 = new C00081(this.$key, this.$value, continuation, (byte) 4);
                        c000815.L$0 = obj;
                        return c000815;
                    case 5:
                        C00081 c000816 = new C00081(this.$key, this.$value, continuation, (byte) 5);
                        c000816.L$0 = obj;
                        return c000816;
                    case 6:
                        C00081 c000817 = new C00081(this.$key, this.$value, continuation, (byte) 6);
                        c000817.L$0 = obj;
                        return c000817;
                    case 7:
                        C00081 c000818 = new C00081(this.$key, this.$value, continuation, (byte) 7);
                        c000818.L$0 = obj;
                        return c000818;
                    case 8:
                        C00081 c000819 = new C00081(this.$key, this.$value, continuation, (byte) 8);
                        c000819.L$0 = obj;
                        return c000819;
                    case 9:
                        C00081 c0008110 = new C00081(this.$key, this.$value, continuation, (byte) 9);
                        c0008110.L$0 = obj;
                        return c0008110;
                    case 10:
                        C00081 c0008111 = new C00081(this.$key, this.$value, continuation, (byte) 10);
                        c0008111.L$0 = obj;
                        return c0008111;
                    case 11:
                        C00081 c0008112 = new C00081(this.$key, this.$value, continuation, (byte) 11);
                        c0008112.L$0 = obj;
                        return c0008112;
                    case DictionaryEntry.PRONUNCIATION /* 12 */:
                        C00081 c0008113 = new C00081(this.$key, this.$value, continuation, (byte) 12);
                        c0008113.L$0 = obj;
                        return c0008113;
                    case 13:
                        C00081 c0008114 = new C00081(this.$key, this.$value, continuation, (byte) 13);
                        c0008114.L$0 = obj;
                        return c0008114;
                    case 14:
                        C00081 c0008115 = new C00081(this.$key, this.$value, continuation, (byte) 14);
                        c0008115.L$0 = obj;
                        return c0008115;
                    case 15:
                        C00081 c0008116 = new C00081(this.$key, this.$value, continuation, (byte) 15);
                        c0008116.L$0 = obj;
                        return c0008116;
                    case 16:
                        C00081 c0008117 = new C00081(this.$key, this.$value, continuation, (byte) 16);
                        c0008117.L$0 = obj;
                        return c0008117;
                    case 17:
                        C00081 c0008118 = new C00081(this.$key, this.$value, continuation, (byte) 17);
                        c0008118.L$0 = obj;
                        return c0008118;
                    case 18:
                        C00081 c0008119 = new C00081(this.$key, this.$value, continuation, (byte) 18);
                        c0008119.L$0 = obj;
                        return c0008119;
                    case 19:
                        C00081 c0008120 = new C00081(this.$key, this.$value, continuation, (byte) 19);
                        c0008120.L$0 = obj;
                        return c0008120;
                    case 20:
                        C00081 c0008121 = new C00081(this.$key, this.$value, continuation, (byte) 20);
                        c0008121.L$0 = obj;
                        return c0008121;
                    case 21:
                        C00081 c0008122 = new C00081(this.$key, this.$value, continuation, (byte) 21);
                        c0008122.L$0 = obj;
                        return c0008122;
                    case 22:
                        C00081 c0008123 = new C00081(this.$key, this.$value, continuation, (byte) 22);
                        c0008123.L$0 = obj;
                        return c0008123;
                    case 23:
                        C00081 c0008124 = new C00081(this.$key, this.$value, continuation, (byte) 23);
                        c0008124.L$0 = obj;
                        return c0008124;
                    case 24:
                        C00081 c0008125 = new C00081(this.$key, this.$value, continuation, (byte) 24);
                        c0008125.L$0 = obj;
                        return c0008125;
                    case 25:
                        C00081 c0008126 = new C00081(this.$key, this.$value, continuation, (byte) 25);
                        c0008126.L$0 = obj;
                        return c0008126;
                    case 26:
                        C00081 c0008127 = new C00081(this.$key, this.$value, continuation, (byte) 26);
                        c0008127.L$0 = obj;
                        return c0008127;
                    case 27:
                        C00081 c0008128 = new C00081(this.$key, this.$value, continuation, (byte) 27);
                        c0008128.L$0 = obj;
                        return c0008128;
                    case 28:
                        C00081 c0008129 = new C00081(this.$key, this.$value, continuation, (byte) 28);
                        c0008129.L$0 = obj;
                        return c0008129;
                    default:
                        C00081 c0008130 = new C00081(this.$key, this.$value, continuation, (byte) 29);
                        c0008130.L$0 = obj;
                        return c0008130;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                byte b = this.$r8$classId;
                Unit unit = Unit.INSTANCE;
                MutablePreferences mutablePreferences = (MutablePreferences) obj;
                Continuation continuation = (Continuation) obj2;
                switch (b) {
                    case 0:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 1:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 2:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 3:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 4:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 5:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 6:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 7:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 8:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 9:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 10:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 11:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case DictionaryEntry.PRONUNCIATION /* 12 */:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 13:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 14:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 15:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 16:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 17:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 18:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 19:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 20:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 21:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 22:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 23:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 24:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 25:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 26:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 27:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    case 28:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                    default:
                        ((C00081) create(mutablePreferences, continuation)).invokeSuspend(unit);
                        break;
                }
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                byte b = this.$r8$classId;
                Unit unit = Unit.INSTANCE;
                Enum r2 = this.$value;
                Preferences$Key preferences$Key = this.$key;
                MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
                switch (b) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 1:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 2:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 3:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 4:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 5:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 6:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 7:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 8:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 9:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 10:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 11:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case DictionaryEntry.PRONUNCIATION /* 12 */:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 13:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 14:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 15:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 16:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 17:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 18:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 19:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 20:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 21:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 22:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 23:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 24:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 25:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 26:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 27:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    case 28:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                    default:
                        ResultKt.throwOnFailure(obj);
                        mutablePreferences.set(preferences$Key, r2.name());
                        break;
                }
                return unit;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(Context context, Preferences$Key preferences$Key, Enum r3, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.$context = context;
            this.$key = preferences$Key;
            this.$value = r3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 0);
                case 1:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 1);
                case 2:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 2);
                case 3:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 3);
                case 4:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 4);
                case 5:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 5);
                case 6:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 6);
                case 7:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 7);
                case 8:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 8);
                case 9:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 9);
                case 10:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 10);
                case 11:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 11);
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 12);
                case 13:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 13);
                case 14:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 14);
                case 15:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 15);
                case 16:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 16);
                case 17:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 17);
                case 18:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 18);
                case 19:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 19);
                case 20:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 20);
                case 21:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 21);
                case 22:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 22);
                case 23:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 23);
                case 24:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 24);
                case 25:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 25);
                case 26:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 26);
                case 27:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 27);
                case 28:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 28);
                default:
                    return new AnonymousClass1(this.$context, this.$key, this.$value, continuation, (byte) 29);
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
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(unit);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            Enum r2 = this.$value;
            Preferences$Key preferences$Key = this.$key;
            Context context = this.$context;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            byte b2 = 1;
            Continuation continuation = null;
            switch (b) {
                case 0:
                    boolean z = this.label;
                    if (!z) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c00081 = new C00081(preferences$Key, r2, continuation, (byte) 0);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c00081, this) == coroutineSingletons) {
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
                        C00081 c000812 = new C00081(preferences$Key, r2, continuation, b2);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c000812, this) == coroutineSingletons) {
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
                        C00081 c000813 = new C00081(preferences$Key, r2, continuation, (byte) 2);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c000813, this) == coroutineSingletons) {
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
                        C00081 c000814 = new C00081(preferences$Key, r2, continuation, (byte) 3);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c000814, this) == coroutineSingletons) {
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
                        C00081 c000815 = new C00081(preferences$Key, r2, continuation, (byte) 4);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c000815, this) == coroutineSingletons) {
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
                        C00081 c000816 = new C00081(preferences$Key, r2, continuation, (byte) 5);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c000816, this) == coroutineSingletons) {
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
                case 6:
                    boolean z7 = this.label;
                    if (!z7) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c000817 = new C00081(preferences$Key, r2, continuation, (byte) 6);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c000817, this) == coroutineSingletons) {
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
                case 7:
                    boolean z8 = this.label;
                    if (!z8) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c000818 = new C00081(preferences$Key, r2, continuation, (byte) 7);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c000818, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z8) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 8:
                    boolean z9 = this.label;
                    if (!z9) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c000819 = new C00081(preferences$Key, r2, continuation, (byte) 8);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c000819, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z9) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 9:
                    boolean z10 = this.label;
                    if (!z10) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c0008110 = new C00081(preferences$Key, r2, continuation, (byte) 9);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c0008110, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z10) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 10:
                    boolean z11 = this.label;
                    if (!z11) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c0008111 = new C00081(preferences$Key, r2, continuation, (byte) 10);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c0008111, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z11) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 11:
                    boolean z12 = this.label;
                    if (!z12) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c0008112 = new C00081(preferences$Key, r2, continuation, (byte) 11);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c0008112, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z12) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    boolean z13 = this.label;
                    if (!z13) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c0008113 = new C00081(preferences$Key, r2, continuation, (byte) 12);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c0008113, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z13) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 13:
                    boolean z14 = this.label;
                    if (!z14) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c0008114 = new C00081(preferences$Key, r2, continuation, (byte) 13);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c0008114, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z14) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 14:
                    boolean z15 = this.label;
                    if (!z15) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c0008115 = new C00081(preferences$Key, r2, continuation, (byte) 14);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c0008115, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z15) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 15:
                    boolean z16 = this.label;
                    if (!z16) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c0008116 = new C00081(preferences$Key, r2, continuation, (byte) 15);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c0008116, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z16) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 16:
                    boolean z17 = this.label;
                    if (!z17) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c0008117 = new C00081(preferences$Key, r2, continuation, (byte) 16);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c0008117, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z17) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 17:
                    boolean z18 = this.label;
                    if (!z18) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c0008118 = new C00081(preferences$Key, r2, continuation, (byte) 17);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c0008118, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z18) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 18:
                    boolean z19 = this.label;
                    if (!z19) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c0008119 = new C00081(preferences$Key, r2, continuation, (byte) 18);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c0008119, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z19) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 19:
                    boolean z20 = this.label;
                    if (!z20) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c0008120 = new C00081(preferences$Key, r2, continuation, (byte) 19);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c0008120, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z20) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 20:
                    boolean z21 = this.label;
                    if (!z21) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c0008121 = new C00081(preferences$Key, r2, continuation, (byte) 20);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c0008121, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z21) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 21:
                    boolean z22 = this.label;
                    if (!z22) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c0008122 = new C00081(preferences$Key, r2, continuation, (byte) 21);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c0008122, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z22) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 22:
                    boolean z23 = this.label;
                    if (!z23) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c0008123 = new C00081(preferences$Key, r2, continuation, (byte) 22);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c0008123, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z23) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 23:
                    boolean z24 = this.label;
                    if (!z24) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c0008124 = new C00081(preferences$Key, r2, continuation, (byte) 23);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c0008124, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z24) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 24:
                    boolean z25 = this.label;
                    if (!z25) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c0008125 = new C00081(preferences$Key, r2, continuation, (byte) 24);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c0008125, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z25) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 25:
                    boolean z26 = this.label;
                    if (!z26) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c0008126 = new C00081(preferences$Key, r2, continuation, (byte) 25);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c0008126, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z26) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 26:
                    boolean z27 = this.label;
                    if (!z27) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c0008127 = new C00081(preferences$Key, r2, continuation, (byte) 26);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c0008127, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z27) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 27:
                    boolean z28 = this.label;
                    if (!z28) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c0008128 = new C00081(preferences$Key, r2, continuation, (byte) 27);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c0008128, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z28) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                case 28:
                    boolean z29 = this.label;
                    if (!z29) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c0008129 = new C00081(preferences$Key, r2, continuation, (byte) 28);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c0008129, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z29) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        break;
                    }
                    break;
                default:
                    boolean z30 = this.label;
                    if (!z30) {
                        ResultKt.throwOnFailure(obj);
                        C00081 c0008130 = new C00081(preferences$Key, r2, continuation, (byte) 29);
                        this.label = true;
                        if (UtilsKt.safeDataStoreEdit(context, c0008130, this) == coroutineSingletons) {
                            break;
                        }
                    } else if (!z30) {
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
    }

    public SearchScreenKt$SearchScreen$$inlined$rememberEnumPreference$2(MutableState mutableState, CoroutineScope coroutineScope, Context context, Preferences$Key preferences$Key) {
        this.$state = mutableState;
        this.$coroutineScope = coroutineScope;
        this.$context = context;
        this.$key = preferences$Key;
    }

    @Override // androidx.compose.runtime.MutableState
    public final Object component1() {
        return (Enum) this.$state.getValue();
    }

    @Override // androidx.compose.runtime.MutableState
    public final Function1 component2() {
        return new RenderScriptBlurEffect$updateSurface$2$4((byte) 3, this);
    }

    @Override // androidx.compose.runtime.State
    public final Object getValue() {
        return (Enum) this.$state.getValue();
    }

    @Override // androidx.compose.runtime.MutableState
    public final void setValue(Object obj) {
        Enum r3 = (Enum) obj;
        r3.getClass();
        AwaitKt.launch$default(this.$coroutineScope, null, null, new AnonymousClass1(this.$context, this.$key, r3, null, (byte) 0), 3);
    }
}
