package com.metrolist.music.viewmodels;

import com.metrolist.music.lyrics.LyricsEntry;
import com.metrolist.music.lyrics.LyricsUtils;
import com.metrolist.music.lyrics.WordTimestamp;
import com.metrolist.music.ui.component.LyricsListItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class LyricsViewModel$processLyrics$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ List $enabledLanguages;
    public final /* synthetic */ String $lyrics;
    public final /* synthetic */ boolean $romanizeCyrillicByLine;
    public final /* synthetic */ boolean $showIntervalIndicator;
    public /* synthetic */ Object L$0;
    public boolean label;
    public final /* synthetic */ LyricsViewModel this$0;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: com.metrolist.music.viewmodels.LyricsViewModel$processLyrics$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ List $enabledLanguages;
        public final /* synthetic */ String $lyrics;
        public final /* synthetic */ List $processedLines;
        public final /* synthetic */ boolean $romanizeCyrillicByLine;
        public String L$1;
        public List L$2;
        public Iterator L$3;
        public MutableStateFlow L$6;
        public boolean Z$0;
        public boolean label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List list, String str, List list2, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$processedLines = list;
            this.$lyrics = str;
            this.$enabledLanguages = list2;
            this.$romanizeCyrillicByLine = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$processedLines, this.$lyrics, this.$enabledLanguages, this.$romanizeCyrillicByLine, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x0162 -> B:89:0x0165). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            String str;
            List list;
            boolean z;
            Iterator it;
            boolean z2 = this.label;
            if (!z2) {
                ResultKt.throwOnFailure(obj);
                Iterator it2 = this.$processedLines.iterator();
                str = this.$lyrics;
                list = this.$enabledLanguages;
                z = this.$romanizeCyrillicByLine;
                it = it2;
                while (it.hasNext()) {
                }
                return Unit.INSTANCE;
            }
            if (!z2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = this.Z$0;
            MutableStateFlow mutableStateFlow = this.L$6;
            it = this.L$3;
            list = this.L$2;
            str = this.L$1;
            ResultKt.throwOnFailure(obj);
            ((StateFlowImpl) mutableStateFlow).setValue(obj);
            while (it.hasNext()) {
                LyricsEntry lyricsEntry = (LyricsEntry) it.next();
                if (!Intrinsics.areEqual(lyricsEntry, LyricsEntry.HEAD_LYRICS_ENTRY)) {
                    mutableStateFlow = lyricsEntry.romanizedTextFlow;
                    LyricsUtils lyricsUtils = LyricsUtils.INSTANCE;
                    String str2 = lyricsEntry.text;
                    this.L$1 = str;
                    this.L$2 = list;
                    this.L$3 = it;
                    this.L$6 = mutableStateFlow;
                    this.Z$0 = z;
                    this.label = true;
                    String str3 = z ? str2 : str;
                    boolean zContains = list.contains("Japanese");
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (zContains && LyricsUtils.isJapanese(str3) && !LyricsUtils.isChinese(str3)) {
                        obj = AwaitKt.withContext(Dispatchers.Default, new LyricsUtils.AnonymousClass2(str2, null, (byte) 3), this);
                        if (obj != coroutineSingletons) {
                            obj = (String) obj;
                        }
                    } else if (list.contains("Korean") && LyricsUtils.isKorean(str3)) {
                        obj = lyricsUtils.romanizeKorean(str2, this);
                        if (obj != coroutineSingletons) {
                            obj = (String) obj;
                        }
                    } else if (list.contains("Chinese") && LyricsUtils.isChinese(str3)) {
                        obj = AwaitKt.withContext(Dispatchers.Default, new LyricsUtils.AnonymousClass2(str2, null, (byte) 2), this);
                        if (obj != coroutineSingletons) {
                            obj = (String) obj;
                        }
                    } else if (list.contains("Hindi") && LyricsUtils.isHindi(str3)) {
                        obj = lyricsUtils.romanizeHindi(str2, this);
                        if (obj != coroutineSingletons) {
                            obj = (String) obj;
                        }
                    } else {
                        obj = (list.contains("Ukrainian") && LyricsUtils.isUkrainian(str3)) ? LyricsUtils.romanizeCyrillic(str2, "Ukrainian", this) : (list.contains("Russian") && LyricsUtils.isRussian(str3)) ? LyricsUtils.romanizeCyrillic(str2, "Russian", this) : (list.contains("Serbian") && LyricsUtils.isSerbian(str3)) ? LyricsUtils.romanizeCyrillic(str2, "Serbian", this) : (list.contains("Bulgarian") && LyricsUtils.isBulgarian(str3)) ? LyricsUtils.romanizeCyrillic(str2, "Bulgarian", this) : (list.contains("Belarusian") && LyricsUtils.isBelarusian(str3)) ? LyricsUtils.romanizeCyrillic(str2, "Belarusian", this) : (list.contains("Kyrgyz") && LyricsUtils.isKyrgyz(str3)) ? LyricsUtils.romanizeCyrillic(str2, "Kyrgyz", this) : (list.contains("Macedonian") && LyricsUtils.isMacedonian(str3)) ? LyricsUtils.romanizeCyrillic(str2, "Macedonian", this) : null;
                    }
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    ((StateFlowImpl) mutableStateFlow).setValue(obj);
                    while (it.hasNext()) {
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LyricsViewModel$processLyrics$1(LyricsViewModel lyricsViewModel, boolean z, String str, List list, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = lyricsViewModel;
        this.$showIntervalIndicator = z;
        this.$lyrics = str;
        this.$enabledLanguages = list;
        this.$romanizeCyrillicByLine = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LyricsViewModel$processLyrics$1 lyricsViewModel$processLyrics$1 = new LyricsViewModel$processLyrics$1(this.this$0, this.$showIntervalIndicator, this.$lyrics, this.$enabledLanguages, this.$romanizeCyrillicByLine, continuation);
        lyricsViewModel$processLyrics$1.L$0 = obj;
        return lyricsViewModel$processLyrics$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LyricsViewModel$processLyrics$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objWithContext;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        boolean z = this.label;
        String str = this.$lyrics;
        if (!z) {
            ResultKt.throwOnFailure(obj);
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            LyricsUtils.AnonymousClass2 anonymousClass2 = new LyricsUtils.AnonymousClass2(str, null, (byte) 6);
            this.L$0 = coroutineScope;
            this.label = true;
            objWithContext = AwaitKt.withContext(defaultScheduler, anonymousClass2, this);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objWithContext == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (!z) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            objWithContext = obj;
        }
        List list = (List) objWithContext;
        LyricsViewModel lyricsViewModel = this.this$0;
        lyricsViewModel._lines.setValue(list);
        StateFlowImpl stateFlowImpl = lyricsViewModel._mergedLyricsList;
        ArrayList arrayList = new ArrayList();
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            int i = 0;
            while (true) {
                int i2 = i;
                if (!it.hasNext()) {
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, arrayList);
                    break;
                }
                Object next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__IterablesKt.throwIndexOverflow();
                    throw null;
                }
                LyricsEntry lyricsEntry = (LyricsEntry) next;
                String str2 = lyricsEntry.text;
                List list2 = lyricsEntry.words;
                if (!StringsKt.isBlank(str2)) {
                    arrayList.add(new LyricsListItem.Line(i2, lyricsEntry));
                }
                if (this.$showIntervalIndicator && i2 < list.size() - 1) {
                    long j = ((LyricsEntry) list.get(i3)).time;
                    Long lValueOf = (list2 == null || list2.isEmpty()) ? StringsKt.isBlank(lyricsEntry.text) ? Long.valueOf(lyricsEntry.time) : null : Long.valueOf((long) (((WordTimestamp) CollectionsKt.last(list2)).endTime * 1000.0d));
                    if (lValueOf != null && lValueOf.longValue() < j) {
                        long jLongValue = j - lValueOf.longValue();
                        if (jLongValue > 4000) {
                            i = i3;
                            arrayList.add(new LyricsListItem.Indicator(i2, jLongValue, lValueOf.longValue(), j, ((LyricsEntry) list.get(i3)).agent));
                        }
                    }
                }
                i = i3;
            }
        } else {
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, arrayList);
        }
        if (str != null && !str.equals("LYRICS_NOT_FOUND") && !this.$enabledLanguages.isEmpty()) {
            AwaitKt.launch$default(coroutineScope, Dispatchers.Default, null, new AnonymousClass1(list, this.$lyrics, this.$enabledLanguages, this.$romanizeCyrillicByLine, null), 2);
        }
        return Unit.INSTANCE;
    }
}
