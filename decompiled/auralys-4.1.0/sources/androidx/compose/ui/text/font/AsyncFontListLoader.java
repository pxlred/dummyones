package androidx.compose.ui.text.font;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.State;
import androidx.compose.ui.text.font.TypefaceResult;
import androidx.emoji2.text.EmojiProcessor;
import androidx.navigation.internal.NavContext;
import com.google.common.math.IntMath;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.AwaitKt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class AsyncFontListLoader implements State {
    public boolean cacheable = true;
    public final List fontList;
    public final Function1 onCompletion;
    public final TypefaceRequest typefaceRequest;
    public final ParcelableSnapshotMutableState value$delegate;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.compose.ui.text.font.AsyncFontListLoader$load$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public int I$0;
        public int I$1;
        public List L$0;
        public ResourceFont L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AsyncFontListLoader.this.load(this);
        }
    }

    public AsyncFontListLoader(List list, Object obj, TypefaceRequest typefaceRequest, EmojiProcessor emojiProcessor, Function1 function1, NavContext navContext) {
        this.fontList = list;
        this.typefaceRequest = typefaceRequest;
        this.onCompletion = function1;
        this.value$delegate = Stack.mutableStateOf$default(obj);
    }

    @Override // androidx.compose.runtime.State
    public final Object getValue() {
        return this.value$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0095 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #0 {all -> 0x0036, blocks: (B:14:0x0032, B:35:0x0095, B:21:0x0047, B:23:0x004c, B:27:0x0072, B:33:0x008b), top: B:40:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0095 -> B:36:0x009e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object load(ContinuationImpl continuationImpl) {
        AnonymousClass1 anonymousClass1;
        int size;
        List list;
        int i;
        TypefaceResult.Immutable immutable;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuationImpl);
            }
        }
        Object obj = anonymousClass1.result;
        int i3 = anonymousClass1.label;
        Unit unit = Unit.INSTANCE;
        Function1 function1 = this.onCompletion;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.value$delegate;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    size = anonymousClass1.I$1;
                    int i4 = anonymousClass1.I$0;
                    ResourceFont resourceFont = anonymousClass1.L$1;
                    List list2 = anonymousClass1.L$0;
                    ResultKt.throwOnFailure(obj);
                    if (obj != null) {
                        TypefaceRequest typefaceRequest = this.typefaceRequest;
                        parcelableSnapshotMutableState.setValue(IntMath.m904synthesizeTypefaceFxwP2eA(typefaceRequest.fontSynthesis, obj, resourceFont, typefaceRequest.fontWeight, typefaceRequest.fontStyle));
                        boolean zIsActive = AwaitKt.isActive(anonymousClass1.getContext());
                        this.cacheable = false;
                        immutable = new TypefaceResult.Immutable(parcelableSnapshotMutableState.getValue(), zIsActive);
                        function1.invoke(immutable);
                        return unit;
                    }
                    anonymousClass1.L$0 = list2;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.I$0 = i4;
                    anonymousClass1.I$1 = size;
                    anonymousClass1.label = 2;
                    Object objYield = AwaitKt.yield(anonymousClass1);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (objYield == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    i = i4;
                    list = list2;
                } else {
                    if (i3 != 2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    size = anonymousClass1.I$1;
                    i = anonymousClass1.I$0;
                    list = anonymousClass1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                i++;
                if (i < size) {
                    ((ResourceFont) list.get(i)).getClass();
                    i++;
                    if (i < size) {
                        boolean zIsActive2 = AwaitKt.isActive(anonymousClass1.getContext());
                        this.cacheable = false;
                        immutable = new TypefaceResult.Immutable(parcelableSnapshotMutableState.getValue(), zIsActive2);
                        function1.invoke(immutable);
                        return unit;
                    }
                }
            } else {
                ResultKt.throwOnFailure(obj);
                List list3 = this.fontList;
                size = list3.size();
                list = list3;
                i = 0;
                if (i < size) {
                }
            }
        } catch (Throwable th) {
            boolean zIsActive3 = AwaitKt.isActive(anonymousClass1.getContext());
            this.cacheable = false;
            function1.invoke(new TypefaceResult.Immutable(parcelableSnapshotMutableState.getValue(), zIsActive3));
            throw th;
        }
    }
}
