package androidx.compose.ui.scrollcapture;

import androidx.compose.material3.carousel.Keyline;
import androidx.compose.material3.carousel.KeylineListScopeImpl$TmpKeyline;
import androidx.compose.ui.text.android.StaticLayoutFactory;
import androidx.compose.ui.text.android.TextLayout;
import com.metrolist.music.playback.MusicService;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.IntIterator;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.ranges.IntProgressionIterator;
import kotlin.uuid.UuidKt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class RelativeScroller {
    public float scrollAmount;
    public final Object scrollBy;
    public int viewportSize;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.compose.ui.scrollcapture.RelativeScroller$scrollBy$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RelativeScroller.this.scrollBy(CropImageView.DEFAULT_ASPECT_RATIO, this);
        }
    }

    public RelativeScroller() {
        this.viewportSize = -1;
        this.scrollBy = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List createKeylinesWithPivot(int i, float f, int i2, int i3, float f2, float f3, float f4, ArrayList arrayList) {
        float f5;
        float f6;
        IntProgressionIterator intProgressionIterator;
        Iterator it;
        if (arrayList.isEmpty() || i < 0 || i >= arrayList.size()) {
            return EmptyList.INSTANCE;
        }
        KeylineListScopeImpl$TmpKeyline keylineListScopeImpl$TmpKeyline = (KeylineListScopeImpl$TmpKeyline) arrayList.get(i);
        ArrayList arrayList2 = new ArrayList();
        float f7 = keylineListScopeImpl$TmpKeyline.size;
        float f8 = f7 / 2.0f;
        if (f - f8 >= CropImageView.DEFAULT_ASPECT_RATIO || f + f8 <= CropImageView.DEFAULT_ASPECT_RATIO) {
            float f9 = f7 / 2.0f;
            if (f - f9 >= f3 || f + f9 <= f3) {
                f5 = 0.0f;
                arrayList2.add(new Keyline(f7, f, f, i2 > i && i <= i3, keylineListScopeImpl$TmpKeyline.isAnchor, true, f5));
                float f10 = f2 / 2.0f;
                float f11 = (f - f10) - f4;
                int i4 = i - 1;
                intProgressionIterator = new IntProgressionIterator(i4, UuidKt.getProgressionLastElement(i4, 0, -1), -1);
                float f12 = f11;
                while (intProgressionIterator.hasNext) {
                    int iNextInt = intProgressionIterator.nextInt();
                    KeylineListScopeImpl$TmpKeyline keylineListScopeImpl$TmpKeyline2 = (KeylineListScopeImpl$TmpKeyline) arrayList.get(iNextInt);
                    float f13 = keylineListScopeImpl$TmpKeyline2.size;
                    float f14 = f13 / 2.0f;
                    float f15 = f11 - f14;
                    arrayList2.add(0, new Keyline(keylineListScopeImpl$TmpKeyline2.size, f15, f12 - f10, i2 <= iNextInt && iNextInt <= i3, keylineListScopeImpl$TmpKeyline2.isAnchor, false, (f15 - f14 >= CropImageView.DEFAULT_ASPECT_RATIO || f15 + f14 <= CropImageView.DEFAULT_ASPECT_RATIO) ? 0.0f : Math.abs(f15 - (f13 / 2.0f))));
                    f11 -= f13 + f4;
                    f12 -= f2 + f4;
                }
                float f16 = f + f10 + f4;
                it = UuidKt.until(i + 1, arrayList.size()).iterator();
                float f17 = f16;
                while (((IntProgressionIterator) it).hasNext) {
                    int iNextInt2 = ((IntIterator) it).nextInt();
                    KeylineListScopeImpl$TmpKeyline keylineListScopeImpl$TmpKeyline3 = (KeylineListScopeImpl$TmpKeyline) arrayList.get(iNextInt2);
                    float f18 = keylineListScopeImpl$TmpKeyline3.size;
                    float f19 = f18 / 2.0f;
                    float f20 = f19 + f16;
                    arrayList2.add(new Keyline(f18, f20, f17 + f10, i2 <= iNextInt2 && iNextInt2 <= i3, keylineListScopeImpl$TmpKeyline3.isAnchor, false, (f20 - f19 >= f3 || f20 + f19 <= f3) ? 0.0f : ((f18 / 2.0f) + f20) - f3));
                    f16 += f18 + f4;
                    f17 += f2 + f4;
                }
                return arrayList2;
            }
            f6 = (f9 + f) - f3;
        } else {
            f6 = f - (f7 / 2.0f);
        }
        f5 = f6;
        arrayList2.add(new Keyline(f7, f, f, i2 > i && i <= i3, keylineListScopeImpl$TmpKeyline.isAnchor, true, f5));
        float f102 = f2 / 2.0f;
        float f112 = (f - f102) - f4;
        int i42 = i - 1;
        intProgressionIterator = new IntProgressionIterator(i42, UuidKt.getProgressionLastElement(i42, 0, -1), -1);
        float f122 = f112;
        while (intProgressionIterator.hasNext) {
        }
        float f162 = f + f102 + f4;
        it = UuidKt.until(i + 1, arrayList.size()).iterator();
        float f172 = f162;
        while (((IntProgressionIterator) it).hasNext) {
        }
        return arrayList2;
    }

    public void add(float f, boolean z) {
        ((ArrayList) this.scrollBy).add(new KeylineListScopeImpl$TmpKeyline(f, z));
        if (z || f <= this.scrollAmount) {
            return;
        }
        this.viewportSize = r0.size() - 1;
        this.scrollAmount = f;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float get(int i, boolean z, boolean z2, boolean z3) {
        boolean z4;
        TextLayout textLayout = (TextLayout) this.scrollBy;
        int i2 = 1;
        if (z) {
            int lineForOffset = StaticLayoutFactory.getLineForOffset(textLayout.layout, i, z);
            z4 = i == textLayout.layout.getLineStart(lineForOffset) || i == textLayout.getLineEnd(lineForOffset);
        }
        int i3 = i * 4;
        if (!z3) {
            i2 = z4 ? 2 : 3;
        } else if (z4) {
            i2 = 0;
        }
        int i4 = i3 + i2;
        if (this.viewportSize == i4) {
            return this.scrollAmount;
        }
        float primaryHorizontal = z3 ? textLayout.getPrimaryHorizontal(i, z) : textLayout.getSecondaryHorizontal(i, z);
        if (z2) {
            this.viewportSize = i4;
            this.scrollAmount = primaryHorizontal;
        }
        return primaryHorizontal;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object scrollBy(float f, ContinuationImpl continuationImpl) {
        AnonymousClass1 anonymousClass1;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuationImpl);
            }
        }
        Object objInvoke = anonymousClass1.result;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            MusicService.AnonymousClass14 anonymousClass14 = (MusicService.AnonymousClass14) this.scrollBy;
            Float f2 = new Float(f);
            anonymousClass1.label = 1;
            objInvoke = anonymousClass14.invoke(f2, anonymousClass1);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objInvoke == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(objInvoke);
        }
        this.scrollAmount += ((Number) objInvoke).floatValue();
        return Unit.INSTANCE;
    }

    public RelativeScroller(int i, MusicService.AnonymousClass14 anonymousClass14) {
        this.viewportSize = i;
        this.scrollBy = anonymousClass14;
    }

    public RelativeScroller(TextLayout textLayout) {
        this.scrollBy = textLayout;
        this.viewportSize = -1;
    }
}
