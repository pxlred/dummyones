package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.collection.ArrayMap;
import androidx.collection.internal.Lock;
import androidx.core.os.CancellationSignal;
import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupCompat;
import androidx.datastore.preferences.PreferencesProto$Value$ValueCase$EnumUnboxingSharedUtility;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import coil3.util.UtilsKt;
import com.yalantis.ucrop.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class DefaultSpecialEffectsController {
    public final ViewGroup mContainer;
    public final ArrayList mPendingOperations = new ArrayList();
    public final ArrayList mRunningOperations = new ArrayList();
    public boolean mOperationDirectionIsPop = false;
    public boolean mIsContainerPostponed = false;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class AnimationInfo extends SpecialEffectsInfo {
        public FragmentAnim$AnimationOrAnimator mAnimation;
        public boolean mIsPop;
        public boolean mLoadedAnim;

        public final FragmentAnim$AnimationOrAnimator getAnimation(Context context) throws Resources.NotFoundException {
            Animation animationLoadAnimation;
            FragmentAnim$AnimationOrAnimator fragmentAnim$AnimationOrAnimator;
            if (this.mLoadedAnim) {
                return this.mAnimation;
            }
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = this.mOperation;
            Fragment fragment = specialEffectsController$FragmentStateManagerOperation.mFragment;
            boolean z = specialEffectsController$FragmentStateManagerOperation.mFinalState == 2;
            boolean z2 = this.mIsPop;
            int nextTransition = fragment.getNextTransition();
            int popEnterAnim = z2 ? z ? fragment.getPopEnterAnim() : fragment.getPopExitAnim() : z ? fragment.getEnterAnim() : fragment.getExitAnim();
            fragment.setAnimations(0, 0, 0, 0);
            ViewGroup viewGroup = fragment.mContainer;
            FragmentAnim$AnimationOrAnimator fragmentAnim$AnimationOrAnimator2 = null;
            if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
                fragment.mContainer.setTag(R.id.visible_removing_fragment_view_tag, null);
            }
            ViewGroup viewGroup2 = fragment.mContainer;
            if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
                Animation animationOnCreateAnimation = fragment.onCreateAnimation(nextTransition, z, popEnterAnim);
                if (animationOnCreateAnimation != null) {
                    fragmentAnim$AnimationOrAnimator2 = new FragmentAnim$AnimationOrAnimator(animationOnCreateAnimation);
                } else {
                    Animator animatorOnCreateAnimator = fragment.onCreateAnimator(nextTransition, z, popEnterAnim);
                    if (animatorOnCreateAnimator != null) {
                        fragmentAnim$AnimationOrAnimator2 = new FragmentAnim$AnimationOrAnimator(animatorOnCreateAnimator);
                    } else {
                        if (popEnterAnim == 0 && nextTransition != 0) {
                            popEnterAnim = nextTransition != 4097 ? nextTransition != 8194 ? nextTransition != 8197 ? nextTransition != 4099 ? nextTransition != 4100 ? -1 : z ? UtilsKt.toActivityTransitResId(context, android.R.attr.activityOpenEnterAnimation) : UtilsKt.toActivityTransitResId(context, android.R.attr.activityOpenExitAnimation) : z ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit : z ? UtilsKt.toActivityTransitResId(context, android.R.attr.activityCloseEnterAnimation) : UtilsKt.toActivityTransitResId(context, android.R.attr.activityCloseExitAnimation) : z ? R.animator.fragment_close_enter : R.animator.fragment_close_exit : z ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
                        }
                        if (popEnterAnim != 0) {
                            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(popEnterAnim));
                            if (zEquals) {
                                try {
                                    animationLoadAnimation = AnimationUtils.loadAnimation(context, popEnterAnim);
                                } catch (Resources.NotFoundException e) {
                                    throw e;
                                } catch (RuntimeException unused) {
                                }
                                if (animationLoadAnimation != null) {
                                    fragmentAnim$AnimationOrAnimator = new FragmentAnim$AnimationOrAnimator(animationLoadAnimation);
                                    fragmentAnim$AnimationOrAnimator2 = fragmentAnim$AnimationOrAnimator;
                                }
                            } else {
                                try {
                                    Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, popEnterAnim);
                                    if (animatorLoadAnimator != null) {
                                        fragmentAnim$AnimationOrAnimator = new FragmentAnim$AnimationOrAnimator(animatorLoadAnimator);
                                        fragmentAnim$AnimationOrAnimator2 = fragmentAnim$AnimationOrAnimator;
                                    }
                                } catch (RuntimeException e2) {
                                    if (zEquals) {
                                        throw e2;
                                    }
                                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, popEnterAnim);
                                    if (animationLoadAnimation2 != null) {
                                        fragmentAnim$AnimationOrAnimator2 = new FragmentAnim$AnimationOrAnimator(animationLoadAnimation2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            this.mAnimation = fragmentAnim$AnimationOrAnimator2;
            this.mLoadedAnim = true;
            return fragmentAnim$AnimationOrAnimator2;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public abstract class SpecialEffectsInfo {
        public final SpecialEffectsController$FragmentStateManagerOperation mOperation;
        public final CancellationSignal mSignal;

        public SpecialEffectsInfo(SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation, CancellationSignal cancellationSignal) {
            this.mOperation = specialEffectsController$FragmentStateManagerOperation;
            this.mSignal = cancellationSignal;
        }

        public final void completeSpecialEffect() {
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = this.mOperation;
            HashSet hashSet = specialEffectsController$FragmentStateManagerOperation.mSpecialEffectsSignals;
            if (hashSet.remove(this.mSignal) && hashSet.isEmpty()) {
                specialEffectsController$FragmentStateManagerOperation.complete();
            }
        }

        public final boolean isVisibilityUnchanged() {
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = this.mOperation;
            int i_from = Fragment$5$$ExternalSyntheticOutline0._from(specialEffectsController$FragmentStateManagerOperation.mFragment.mView);
            int i = specialEffectsController$FragmentStateManagerOperation.mFinalState;
            if (i_from != i) {
                return (i_from == 2 || i == 2) ? false : true;
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class TransitionInfo extends SpecialEffectsInfo {
        public final boolean mOverlapAllowed;
        public final Object mSharedElementTransition;
        public final Object mTransition;

        public TransitionInfo(SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation, CancellationSignal cancellationSignal, boolean z, boolean z2) {
            super(specialEffectsController$FragmentStateManagerOperation, cancellationSignal);
            int i = specialEffectsController$FragmentStateManagerOperation.mFinalState;
            Fragment fragment = specialEffectsController$FragmentStateManagerOperation.mFragment;
            if (i == 2) {
                this.mTransition = z ? fragment.getReenterTransition() : fragment.getEnterTransition();
                this.mOverlapAllowed = z ? fragment.getAllowReturnTransitionOverlap() : fragment.getAllowEnterTransitionOverlap();
            } else {
                this.mTransition = z ? fragment.getReturnTransition() : fragment.getExitTransition();
                this.mOverlapAllowed = true;
            }
            if (!z2) {
                this.mSharedElementTransition = null;
            } else if (z) {
                this.mSharedElementTransition = fragment.getSharedElementReturnTransition();
            } else {
                this.mSharedElementTransition = fragment.getSharedElementEnterTransition();
            }
        }

        public final FragmentTransitionCompat21 getHandlingImpl(Object obj) {
            if (obj == null) {
                return null;
            }
            FragmentTransitionCompat21 fragmentTransitionCompat21 = FragmentTransition.PLATFORM_IMPL;
            boolean z = obj instanceof Transition;
            if (z) {
                return fragmentTransitionCompat21;
            }
            FragmentTransitionCompat21 fragmentTransitionCompat212 = FragmentTransition.SUPPORT_IMPL;
            if (fragmentTransitionCompat212 != null && z) {
                return fragmentTransitionCompat212;
            }
            StringBuilder sb = new StringBuilder("Transition ");
            sb.append(obj);
            Fragment fragment = this.mOperation.mFragment;
            sb.append(" for fragment ");
            sb.append(fragment);
            sb.append(" is not a valid framework Transition or AndroidX Transition");
            throw new IllegalArgumentException(sb.toString());
        }
    }

    public DefaultSpecialEffectsController(ViewGroup viewGroup) {
        this.mContainer = viewGroup;
    }

    public static void captureTransitioningViews(View view, ArrayList arrayList) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i = ViewGroupCompat.$r8$clinit;
        if (viewGroup.isTransitionGroup()) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.getVisibility() == 0) {
                captureTransitioningViews(childAt, arrayList);
            }
        }
    }

    public static void findNamedViews(ArrayMap arrayMap, View view) {
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            arrayMap.put(transitionName, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    findNamedViews(arrayMap, childAt);
                }
            }
        }
    }

    public static DefaultSpecialEffectsController getOrCreateController(ViewGroup viewGroup, Lock lock) {
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof DefaultSpecialEffectsController) {
            return (DefaultSpecialEffectsController) tag;
        }
        lock.getClass();
        DefaultSpecialEffectsController defaultSpecialEffectsController = new DefaultSpecialEffectsController(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, defaultSpecialEffectsController);
        return defaultSpecialEffectsController;
    }

    public static void retainMatchingViews(ArrayMap arrayMap, Collection collection) {
        Iterator it = ((ArrayMap.EntrySet) arrayMap.entrySet()).iterator();
        while (true) {
            ArrayMap.MapIterator mapIterator = (ArrayMap.MapIterator) it;
            if (!mapIterator.hasNext()) {
                return;
            }
            mapIterator.next();
            View view = (View) mapIterator.getValue();
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            if (!collection.contains(view.getTransitionName())) {
                mapIterator.remove();
            }
        }
    }

    public final void enqueue(int i, int i2, FragmentStateManager fragmentStateManager) {
        synchronized (this.mPendingOperations) {
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperationFindPendingOperation = findPendingOperation(fragmentStateManager.mFragment);
                if (specialEffectsController$FragmentStateManagerOperationFindPendingOperation != null) {
                    specialEffectsController$FragmentStateManagerOperationFindPendingOperation.mergeWith(i, i2);
                    return;
                }
                final SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = new SpecialEffectsController$FragmentStateManagerOperation(i, i2, fragmentStateManager, cancellationSignal);
                this.mPendingOperations.add(specialEffectsController$FragmentStateManagerOperation);
                final byte b = 0;
                specialEffectsController$FragmentStateManagerOperation.mCompletionListeners.add(new Runnable(this) { // from class: androidx.fragment.app.SpecialEffectsController$1
                    public final /* synthetic */ DefaultSpecialEffectsController this$0;

                    {
                        this.this$0 = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation2 = specialEffectsController$FragmentStateManagerOperation;
                        DefaultSpecialEffectsController defaultSpecialEffectsController = this.this$0;
                        switch (b2) {
                            case 0:
                                if (defaultSpecialEffectsController.mPendingOperations.contains(specialEffectsController$FragmentStateManagerOperation2)) {
                                    Fragment$5$$ExternalSyntheticOutline0._applyState(specialEffectsController$FragmentStateManagerOperation2.mFragment.mView, specialEffectsController$FragmentStateManagerOperation2.mFinalState);
                                    break;
                                }
                                break;
                            default:
                                defaultSpecialEffectsController.mPendingOperations.remove(specialEffectsController$FragmentStateManagerOperation2);
                                defaultSpecialEffectsController.mRunningOperations.remove(specialEffectsController$FragmentStateManagerOperation2);
                                break;
                        }
                    }
                });
                final byte b2 = 1;
                specialEffectsController$FragmentStateManagerOperation.mCompletionListeners.add(new Runnable(this) { // from class: androidx.fragment.app.SpecialEffectsController$1
                    public final /* synthetic */ DefaultSpecialEffectsController this$0;

                    {
                        this.this$0 = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation2 = specialEffectsController$FragmentStateManagerOperation;
                        DefaultSpecialEffectsController defaultSpecialEffectsController = this.this$0;
                        switch (b22) {
                            case 0:
                                if (defaultSpecialEffectsController.mPendingOperations.contains(specialEffectsController$FragmentStateManagerOperation2)) {
                                    Fragment$5$$ExternalSyntheticOutline0._applyState(specialEffectsController$FragmentStateManagerOperation2.mFragment.mView, specialEffectsController$FragmentStateManagerOperation2.mFinalState);
                                    break;
                                }
                                break;
                            default:
                                defaultSpecialEffectsController.mPendingOperations.remove(specialEffectsController$FragmentStateManagerOperation2);
                                defaultSpecialEffectsController.mRunningOperations.remove(specialEffectsController$FragmentStateManagerOperation2);
                                break;
                        }
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x07d8  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0852 A[LOOP:7: B:323:0x0850->B:324:0x0852, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x086f  */
    /* JADX WARN: Removed duplicated region for block: B:419:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v8, types: [androidx.collection.SimpleArrayMap] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void executeOperations(ArrayList arrayList, boolean z) throws Resources.NotFoundException {
        byte b;
        byte b2;
        ArrayList arrayList2;
        HashMap map;
        ArrayList arrayList3;
        TransitionSet transitionSet;
        SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation;
        int i;
        ?? r8;
        int i2;
        SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation2;
        TransitionSet transitionSet2;
        View view;
        byte b3;
        View view2;
        HashMap map2;
        View view3;
        Rect rect;
        ArrayList arrayList4;
        FragmentTransitionCompat21 fragmentTransitionCompat21;
        ArrayList arrayList5;
        ArrayList arrayList6;
        int i3;
        boolean z2;
        TransitionSet transitionSet3;
        View view4;
        boolean z3;
        int i4;
        int i5;
        int i6;
        View view5;
        int size;
        int i7;
        int size2;
        int i8;
        int size3;
        int i9;
        boolean z4;
        boolean z5 = z;
        int size4 = arrayList.size();
        byte b4 = 0;
        int i10 = 0;
        SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation3 = null;
        SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation4 = null;
        while (true) {
            b = 2;
            b2 = 1;
            if (i10 >= size4) {
                break;
            }
            Object obj = arrayList.get(i10);
            i10++;
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation5 = (SpecialEffectsController$FragmentStateManagerOperation) obj;
            int i_from = Fragment$5$$ExternalSyntheticOutline0._from(specialEffectsController$FragmentStateManagerOperation5.mFragment.mView);
            int iOrdinal = PreferencesProto$Value$ValueCase$EnumUnboxingSharedUtility.ordinal(specialEffectsController$FragmentStateManagerOperation5.mFinalState);
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal == 2 || iOrdinal == 3) {
                    }
                } else if (i_from != 2) {
                    specialEffectsController$FragmentStateManagerOperation4 = specialEffectsController$FragmentStateManagerOperation5;
                }
            }
            if (i_from == 2 && specialEffectsController$FragmentStateManagerOperation3 == null) {
                specialEffectsController$FragmentStateManagerOperation3 = specialEffectsController$FragmentStateManagerOperation5;
            }
        }
        if (FragmentManager.isLoggingEnabled(2)) {
            Objects.toString(specialEffectsController$FragmentStateManagerOperation3);
            Objects.toString(specialEffectsController$FragmentStateManagerOperation4);
        }
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList(arrayList);
        Fragment fragment = ((SpecialEffectsController$FragmentStateManagerOperation) arrayList.get(arrayList.size() - 1)).mFragment;
        int size5 = arrayList.size();
        int i11 = 0;
        while (i11 < size5) {
            Object obj2 = arrayList.get(i11);
            i11++;
            Fragment.AnimationInfo animationInfo = ((SpecialEffectsController$FragmentStateManagerOperation) obj2).mFragment.mAnimationInfo;
            byte b5 = b;
            Fragment.AnimationInfo animationInfo2 = fragment.mAnimationInfo;
            animationInfo.mEnterAnim = animationInfo2.mEnterAnim;
            animationInfo.mExitAnim = animationInfo2.mExitAnim;
            animationInfo.mPopEnterAnim = animationInfo2.mPopEnterAnim;
            animationInfo.mPopExitAnim = animationInfo2.mPopExitAnim;
            b = b5;
        }
        byte b6 = b;
        int size6 = arrayList.size();
        int i12 = 0;
        while (i12 < size6) {
            Object obj3 = arrayList.get(i12);
            i12++;
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation6 = (SpecialEffectsController$FragmentStateManagerOperation) obj3;
            CancellationSignal cancellationSignal = new CancellationSignal();
            specialEffectsController$FragmentStateManagerOperation6.onStart();
            HashSet hashSet = specialEffectsController$FragmentStateManagerOperation6.mSpecialEffectsSignals;
            hashSet.add(cancellationSignal);
            AnimationInfo animationInfo3 = new AnimationInfo(specialEffectsController$FragmentStateManagerOperation6, cancellationSignal);
            animationInfo3.mLoadedAnim = false;
            animationInfo3.mIsPop = z5;
            arrayList7.add(animationInfo3);
            CancellationSignal cancellationSignal2 = new CancellationSignal();
            specialEffectsController$FragmentStateManagerOperation6.onStart();
            hashSet.add(cancellationSignal2);
            arrayList8.add(new TransitionInfo(specialEffectsController$FragmentStateManagerOperation6, cancellationSignal2, z5, !z5 ? specialEffectsController$FragmentStateManagerOperation6 != specialEffectsController$FragmentStateManagerOperation4 : specialEffectsController$FragmentStateManagerOperation6 != specialEffectsController$FragmentStateManagerOperation3));
            specialEffectsController$FragmentStateManagerOperation6.mCompletionListeners.add(new AnonymousClass1(this, arrayList9, specialEffectsController$FragmentStateManagerOperation6, b4));
        }
        HashMap map3 = new HashMap();
        int size7 = arrayList8.size();
        int i13 = 0;
        FragmentTransitionCompat21 fragmentTransitionCompat212 = null;
        while (i13 < size7) {
            Object obj4 = arrayList8.get(i13);
            i13++;
            TransitionInfo transitionInfo = (TransitionInfo) obj4;
            boolean zIsVisibilityUnchanged = transitionInfo.isVisibilityUnchanged();
            Fragment fragment2 = transitionInfo.mOperation.mFragment;
            byte b7 = b2;
            Object obj5 = transitionInfo.mTransition;
            if (zIsVisibilityUnchanged) {
                b2 = b7;
            } else {
                FragmentTransitionCompat21 handlingImpl = transitionInfo.getHandlingImpl(obj5);
                Object obj6 = transitionInfo.mSharedElementTransition;
                FragmentTransitionCompat21 handlingImpl2 = transitionInfo.getHandlingImpl(obj6);
                int i14 = size7;
                if (handlingImpl != null && handlingImpl2 != null && handlingImpl != handlingImpl2) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + fragment2 + " returned Transition " + obj5 + " which uses a different Transition  type than its shared element transition " + obj6);
                }
                if (handlingImpl == null) {
                    handlingImpl = handlingImpl2;
                }
                if (fragmentTransitionCompat212 == null) {
                    fragmentTransitionCompat212 = handlingImpl;
                } else if (handlingImpl != null && fragmentTransitionCompat212 != handlingImpl) {
                    DifferentialMotionFlingController$$ExternalSyntheticLambda0.m("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ", fragment2, " returned Transition ", obj5, " which uses a different Transition  type than other Fragments.");
                    return;
                }
                size7 = i14;
                i13 = i13;
                b2 = b7;
            }
        }
        byte b8 = b2;
        ViewGroup viewGroup = this.mContainer;
        if (fragmentTransitionCompat212 == null) {
            int size8 = arrayList8.size();
            int i15 = 0;
            while (i15 < size8) {
                Object obj7 = arrayList8.get(i15);
                i15++;
                TransitionInfo transitionInfo2 = (TransitionInfo) obj7;
                map3.put(transitionInfo2.mOperation, Boolean.FALSE);
                transitionInfo2.completeSpecialEffect();
            }
            map = map3;
            arrayList2 = arrayList7;
            specialEffectsController$FragmentStateManagerOperation = specialEffectsController$FragmentStateManagerOperation4;
            arrayList3 = arrayList9;
        } else {
            View view6 = new View(viewGroup.getContext());
            Rect rect2 = new Rect();
            final ArrayList arrayList10 = new ArrayList();
            ArrayList arrayList11 = new ArrayList();
            ArrayMap arrayMap = new ArrayMap(0);
            int size9 = arrayList8.size();
            arrayList2 = arrayList7;
            boolean z6 = false;
            View view7 = null;
            int i16 = 0;
            TransitionSet transitionSet4 = null;
            while (i16 < size9) {
                Object obj8 = arrayList8.get(i16);
                int i17 = i16 + 1;
                Object obj9 = ((TransitionInfo) obj8).mSharedElementTransition;
                if (obj9 == null || specialEffectsController$FragmentStateManagerOperation3 == null) {
                    Rect rect3 = rect2;
                    map2 = map3;
                    view3 = view6;
                    rect = rect3;
                    arrayList4 = arrayList8;
                    fragmentTransitionCompat21 = fragmentTransitionCompat212;
                    arrayList5 = arrayList11;
                    arrayList6 = arrayList9;
                    i3 = size9;
                    z2 = z6;
                    transitionSet3 = transitionSet4;
                    view4 = view7;
                } else {
                    Fragment fragment3 = specialEffectsController$FragmentStateManagerOperation3.mFragment;
                    if (specialEffectsController$FragmentStateManagerOperation4 != null) {
                        Fragment fragment4 = specialEffectsController$FragmentStateManagerOperation4.mFragment;
                        i3 = size9;
                        Transition transitionClone = ((Transition) obj9).clone();
                        if (transitionClone == null) {
                            arrayList6 = arrayList9;
                            transitionSet3 = null;
                        } else {
                            arrayList6 = arrayList9;
                            transitionSet3 = new TransitionSet();
                            transitionSet3.addTransition(transitionClone);
                        }
                        ArrayList<String> sharedElementSourceNames = fragment4.getSharedElementSourceNames();
                        arrayList4 = arrayList8;
                        ArrayList<String> sharedElementSourceNames2 = fragment3.getSharedElementSourceNames();
                        HashMap map4 = map3;
                        ArrayList<String> sharedElementTargetNames = fragment3.getSharedElementTargetNames();
                        View view8 = view6;
                        Rect rect4 = rect2;
                        int i18 = 0;
                        while (i18 < sharedElementTargetNames.size()) {
                            int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i18));
                            ArrayList<String> arrayList12 = sharedElementTargetNames;
                            if (iIndexOf != -1) {
                                sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i18));
                            }
                            i18++;
                            sharedElementTargetNames = arrayList12;
                        }
                        ArrayList<String> sharedElementTargetNames2 = fragment4.getSharedElementTargetNames();
                        if (z5) {
                            fragment3.getEnterTransitionCallback();
                            fragment4.getExitTransitionCallback();
                        } else {
                            fragment3.getExitTransitionCallback();
                            fragment4.getEnterTransitionCallback();
                        }
                        int i19 = 0;
                        for (int size10 = sharedElementSourceNames.size(); i19 < size10; size10 = size10) {
                            arrayMap.put(sharedElementSourceNames.get(i19), sharedElementTargetNames2.get(i19));
                            i19++;
                        }
                        if (FragmentManager.isLoggingEnabled(b6)) {
                            int size11 = sharedElementTargetNames2.size();
                            for (int i20 = 0; i20 < size11; i20++) {
                                sharedElementTargetNames2.get(i20);
                            }
                            int size12 = sharedElementSourceNames.size();
                            for (int i21 = 0; i21 < size12; i21++) {
                                sharedElementSourceNames.get(i21);
                            }
                        }
                        ArrayMap arrayMap2 = new ArrayMap(0);
                        findNamedViews(arrayMap2, fragment3.mView);
                        arrayMap2.retainAll(sharedElementSourceNames);
                        arrayMap.retainAll(arrayMap2.keySet());
                        ArrayMap arrayMap3 = new ArrayMap(0);
                        findNamedViews(arrayMap3, fragment4.mView);
                        arrayMap3.retainAll(sharedElementTargetNames2);
                        arrayMap3.retainAll(arrayMap.values());
                        FragmentTransitionCompat21 fragmentTransitionCompat213 = FragmentTransition.PLATFORM_IMPL;
                        int i22 = arrayMap.size - 1;
                        while (i22 >= 0) {
                            Fragment fragment5 = fragment3;
                            if (!arrayMap3.containsKey((String) arrayMap.valueAt(i22))) {
                                arrayMap.removeAt(i22);
                            }
                            i22--;
                            fragment3 = fragment5;
                        }
                        Fragment fragment6 = fragment3;
                        retainMatchingViews(arrayMap2, arrayMap.keySet());
                        retainMatchingViews(arrayMap3, arrayMap.values());
                        if (arrayMap.isEmpty()) {
                            arrayList10.clear();
                            arrayList11.clear();
                            z2 = z6;
                            view4 = view7;
                            fragmentTransitionCompat21 = fragmentTransitionCompat212;
                            arrayList5 = arrayList11;
                            view3 = view8;
                            rect = rect4;
                            map2 = map4;
                            transitionSet3 = null;
                        } else {
                            if (z5) {
                                fragment6.getEnterTransitionCallback();
                            } else {
                                fragment4.getEnterTransitionCallback();
                            }
                            OneShotPreDrawListener.add(viewGroup, new AnonymousClass6(specialEffectsController$FragmentStateManagerOperation4, specialEffectsController$FragmentStateManagerOperation3, z5, arrayMap3));
                            arrayList10.addAll(arrayMap2.values());
                            if (sharedElementSourceNames.isEmpty()) {
                                view4 = view7;
                            } else {
                                view4 = (View) arrayMap2.get(sharedElementSourceNames.get(0));
                                if (view4 != null) {
                                    Rect rect5 = new Rect();
                                    FragmentTransitionCompat21.getBoundsOnScreen(view4, rect5);
                                    transitionSet3.setEpicenterCallback(new Transition.EpicenterCallback() { // from class: androidx.fragment.app.FragmentTransitionCompat21.1
                                        public final /* synthetic */ byte $r8$classId;
                                        public final /* synthetic */ Rect val$epicenter;

                                        public /* synthetic */ AnonymousClass1(Rect rect52, byte b9) {
                                            b = b9;
                                            rect = rect52;
                                        }

                                        @Override // android.transition.Transition.EpicenterCallback
                                        public final Rect onGetEpicenter(Transition transition) {
                                            byte b9 = b;
                                            Rect rect6 = rect;
                                            switch (b9) {
                                                case 0:
                                                    break;
                                                default:
                                                    if (rect6.isEmpty()) {
                                                    }
                                                    break;
                                            }
                                            return rect6;
                                        }
                                    });
                                }
                            }
                            arrayList11.addAll(arrayMap3.values());
                            if (sharedElementTargetNames2.isEmpty() || (view5 = (View) arrayMap3.get(sharedElementTargetNames2.get(0))) == null) {
                                rect = rect4;
                                z3 = z6;
                            } else {
                                rect = rect4;
                                OneShotPreDrawListener.add(viewGroup, new AnonymousClass1(fragmentTransitionCompat212, view5, rect, b8));
                                z3 = true;
                            }
                            List<View> targets = transitionSet3.getTargets();
                            targets.clear();
                            int size13 = arrayList10.size();
                            int i23 = 0;
                            while (i23 < size13) {
                                View view9 = (View) arrayList10.get(i23);
                                boolean z7 = z3;
                                int size14 = targets.size();
                                int i24 = 0;
                                while (true) {
                                    if (i24 < size14) {
                                        i4 = size13;
                                        if (targets.get(i24) == view9) {
                                            break;
                                        }
                                        i24++;
                                        size13 = i4;
                                    } else {
                                        i4 = size13;
                                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                                        if (view9.getTransitionName() != null) {
                                            targets.add(view9);
                                        }
                                        int i25 = size14;
                                        while (i25 < targets.size()) {
                                            View view10 = targets.get(i25);
                                            if (view10 instanceof ViewGroup) {
                                                ViewGroup viewGroup2 = (ViewGroup) view10;
                                                int childCount = viewGroup2.getChildCount();
                                                i5 = i25;
                                                int i26 = 0;
                                                while (i26 < childCount) {
                                                    int i27 = i23;
                                                    View childAt = viewGroup2.getChildAt(i26);
                                                    int i28 = i26;
                                                    int i29 = 0;
                                                    while (true) {
                                                        if (i29 < size14) {
                                                            i6 = size14;
                                                            if (targets.get(i29) == childAt) {
                                                                break;
                                                            }
                                                            i29++;
                                                            size14 = i6;
                                                        } else {
                                                            i6 = size14;
                                                            if (childAt.getTransitionName() != null) {
                                                                targets.add(childAt);
                                                            }
                                                        }
                                                    }
                                                    i26 = i28 + 1;
                                                    i23 = i27;
                                                    size14 = i6;
                                                }
                                            } else {
                                                i5 = i25;
                                            }
                                            i25 = i5 + 1;
                                            i23 = i23;
                                            size14 = size14;
                                        }
                                    }
                                }
                                i23++;
                                z3 = z7;
                                size13 = i4;
                            }
                            boolean z8 = z3;
                            view3 = view8;
                            targets.add(view3);
                            arrayList10.add(view3);
                            FragmentTransitionCompat21.addTargets(transitionSet3, arrayList10);
                            fragmentTransitionCompat21 = fragmentTransitionCompat212;
                            ArrayList arrayList13 = arrayList11;
                            arrayList5 = arrayList13;
                            transitionSet3.addListener((Transition.TransitionListener) new Transition.TransitionListener(fragmentTransitionCompat21, null, null, transitionSet3, arrayList13) { // from class: androidx.fragment.app.FragmentTransitionCompat21.3
                                public final /* synthetic */ Object val$enterTransition;
                                public final /* synthetic */ ArrayList val$enteringViews;
                                public final /* synthetic */ Object val$sharedElementTransition;
                                public final /* synthetic */ ArrayList val$sharedElementsIn;

                                public AnonymousClass3(FragmentTransitionCompat21 fragmentTransitionCompat214, Object obj10, ArrayList arrayList14, Object transitionSet32, ArrayList arrayList132) {
                                    this.val$enterTransition = obj10;
                                    this.val$enteringViews = arrayList14;
                                    this.val$sharedElementTransition = transitionSet32;
                                    this.val$sharedElementsIn = arrayList132;
                                }

                                @Override // android.transition.Transition.TransitionListener
                                public final void onTransitionEnd(Transition transition) {
                                    transition.removeListener(this);
                                }

                                @Override // android.transition.Transition.TransitionListener
                                public final void onTransitionStart(Transition transition) {
                                    Object obj10 = this.val$enterTransition;
                                    if (obj10 != null) {
                                        FragmentTransitionCompat21.replaceTargets(obj10, this.val$enteringViews, null);
                                    }
                                    Object obj11 = this.val$sharedElementTransition;
                                    if (obj11 != null) {
                                        FragmentTransitionCompat21.replaceTargets(obj11, this.val$sharedElementsIn, null);
                                    }
                                }

                                @Override // android.transition.Transition.TransitionListener
                                public final void onTransitionCancel(Transition transition) {
                                }

                                @Override // android.transition.Transition.TransitionListener
                                public final void onTransitionPause(Transition transition) {
                                }

                                @Override // android.transition.Transition.TransitionListener
                                public final void onTransitionResume(Transition transition) {
                                }
                            });
                            Boolean bool = Boolean.TRUE;
                            map2 = map4;
                            map2.put(specialEffectsController$FragmentStateManagerOperation3, bool);
                            map2.put(specialEffectsController$FragmentStateManagerOperation4, bool);
                            z2 = z8;
                        }
                    }
                }
                Rect rect6 = rect;
                view6 = view3;
                map3 = map2;
                rect2 = rect6;
                arrayList11 = arrayList5;
                z6 = z2;
                view7 = view4;
                fragmentTransitionCompat212 = fragmentTransitionCompat214;
                i16 = i17;
                size9 = i3;
                arrayList8 = arrayList4;
                b8 = 1;
                z5 = z;
                transitionSet4 = transitionSet32;
                arrayList9 = arrayList6;
            }
            Rect rect7 = rect2;
            map = map3;
            View view11 = view6;
            ArrayList arrayList14 = arrayList8;
            FragmentTransitionCompat21 fragmentTransitionCompat214 = fragmentTransitionCompat212;
            final ArrayList arrayList15 = arrayList11;
            arrayList3 = arrayList9;
            ArrayList arrayList16 = new ArrayList();
            int size15 = arrayList14.size();
            TransitionSet transitionSet5 = null;
            TransitionSet transitionSet6 = null;
            int i30 = 0;
            while (i30 < size15) {
                ArrayList arrayList17 = arrayList14;
                Object obj10 = arrayList17.get(i30);
                int i31 = i30 + 1;
                int i32 = size15;
                TransitionInfo transitionInfo3 = (TransitionInfo) obj10;
                boolean zIsVisibilityUnchanged2 = transitionInfo3.isVisibilityUnchanged();
                SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation7 = transitionInfo3.mOperation;
                if (zIsVisibilityUnchanged2) {
                    map.put(specialEffectsController$FragmentStateManagerOperation7, Boolean.FALSE);
                    transitionInfo3.completeSpecialEffect();
                    size15 = i32;
                    arrayList14 = arrayList17;
                    i30 = i31;
                    arrayMap = arrayMap;
                } else {
                    ArrayMap arrayMap4 = arrayMap;
                    Object obj11 = transitionInfo3.mTransition;
                    Transition transitionClone2 = obj11 != null ? ((Transition) obj11).clone() : null;
                    boolean z9 = transitionSet4 != null && (specialEffectsController$FragmentStateManagerOperation7 == specialEffectsController$FragmentStateManagerOperation3 || specialEffectsController$FragmentStateManagerOperation7 == specialEffectsController$FragmentStateManagerOperation4);
                    if (transitionClone2 == null) {
                        if (!z9) {
                            map.put(specialEffectsController$FragmentStateManagerOperation7, Boolean.FALSE);
                            transitionInfo3.completeSpecialEffect();
                        }
                        view = view11;
                        specialEffectsController$FragmentStateManagerOperation2 = specialEffectsController$FragmentStateManagerOperation4;
                        arrayList14 = arrayList17;
                        transitionSet2 = transitionSet4;
                        view2 = view7;
                    } else {
                        specialEffectsController$FragmentStateManagerOperation2 = specialEffectsController$FragmentStateManagerOperation4;
                        ArrayList arrayList18 = new ArrayList();
                        arrayList14 = arrayList17;
                        Fragment fragment7 = specialEffectsController$FragmentStateManagerOperation7.mFragment;
                        transitionSet2 = transitionSet4;
                        captureTransitioningViews(fragment7.mView, arrayList18);
                        if (z9) {
                            if (specialEffectsController$FragmentStateManagerOperation7 == specialEffectsController$FragmentStateManagerOperation3) {
                                arrayList18.removeAll(arrayList10);
                            } else {
                                arrayList18.removeAll(arrayList15);
                            }
                        }
                        if (arrayList18.isEmpty()) {
                            transitionClone2.addTarget(view11);
                            view = view11;
                        } else {
                            FragmentTransitionCompat21.addTargets(transitionClone2, arrayList18);
                            transitionClone2.addListener(new Transition.TransitionListener(fragmentTransitionCompat214, transitionClone2, arrayList18, null, null) { // from class: androidx.fragment.app.FragmentTransitionCompat21.3
                                public final /* synthetic */ Object val$enterTransition;
                                public final /* synthetic */ ArrayList val$enteringViews;
                                public final /* synthetic */ Object val$sharedElementTransition;
                                public final /* synthetic */ ArrayList val$sharedElementsIn;

                                public AnonymousClass3(FragmentTransitionCompat21 fragmentTransitionCompat2142, Object transitionClone22, ArrayList arrayList182, Object transitionSet32, ArrayList arrayList132) {
                                    this.val$enterTransition = transitionClone22;
                                    this.val$enteringViews = arrayList182;
                                    this.val$sharedElementTransition = transitionSet32;
                                    this.val$sharedElementsIn = arrayList132;
                                }

                                @Override // android.transition.Transition.TransitionListener
                                public final void onTransitionEnd(Transition transition) {
                                    transition.removeListener(this);
                                }

                                @Override // android.transition.Transition.TransitionListener
                                public final void onTransitionStart(Transition transition) {
                                    Object obj102 = this.val$enterTransition;
                                    if (obj102 != null) {
                                        FragmentTransitionCompat21.replaceTargets(obj102, this.val$enteringViews, null);
                                    }
                                    Object obj112 = this.val$sharedElementTransition;
                                    if (obj112 != null) {
                                        FragmentTransitionCompat21.replaceTargets(obj112, this.val$sharedElementsIn, null);
                                    }
                                }

                                @Override // android.transition.Transition.TransitionListener
                                public final void onTransitionCancel(Transition transition) {
                                }

                                @Override // android.transition.Transition.TransitionListener
                                public final void onTransitionPause(Transition transition) {
                                }

                                @Override // android.transition.Transition.TransitionListener
                                public final void onTransitionResume(Transition transition) {
                                }
                            });
                            view = view11;
                            if (specialEffectsController$FragmentStateManagerOperation7.mFinalState == 3) {
                                arrayList3.remove(specialEffectsController$FragmentStateManagerOperation7);
                                ArrayList arrayList19 = new ArrayList(arrayList182);
                                arrayList19.remove(fragment7.mView);
                                transitionClone22.addListener(new Transition.TransitionListener() { // from class: androidx.fragment.app.FragmentTransitionCompat21.2
                                    public final /* synthetic */ ArrayList val$exitingViews;
                                    public final /* synthetic */ View val$fragmentView;

                                    public AnonymousClass2(View view12, ArrayList arrayList192) {
                                        view = view12;
                                        arrayList = arrayList192;
                                    }

                                    @Override // android.transition.Transition.TransitionListener
                                    public final void onTransitionEnd(Transition transition) {
                                        transition.removeListener(this);
                                        view.setVisibility(8);
                                        ArrayList arrayList20 = arrayList;
                                        int size16 = arrayList20.size();
                                        for (int i33 = 0; i33 < size16; i33++) {
                                            ((View) arrayList20.get(i33)).setVisibility(0);
                                        }
                                    }

                                    @Override // android.transition.Transition.TransitionListener
                                    public final void onTransitionStart(Transition transition) {
                                        transition.removeListener(this);
                                        transition.addListener(this);
                                    }

                                    @Override // android.transition.Transition.TransitionListener
                                    public final void onTransitionCancel(Transition transition) {
                                    }

                                    @Override // android.transition.Transition.TransitionListener
                                    public final void onTransitionPause(Transition transition) {
                                    }

                                    @Override // android.transition.Transition.TransitionListener
                                    public final void onTransitionResume(Transition transition) {
                                    }
                                });
                                b3 = b6;
                                OneShotPreDrawListener.add(viewGroup, new Fragment.AnonymousClass1(b3, arrayList182));
                            }
                            if (specialEffectsController$FragmentStateManagerOperation7.mFinalState != b3) {
                                arrayList16.addAll(arrayList182);
                                if (z6) {
                                    transitionClone22.setEpicenterCallback(new Transition.EpicenterCallback() { // from class: androidx.fragment.app.FragmentTransitionCompat21.1
                                        public final /* synthetic */ byte $r8$classId;
                                        public final /* synthetic */ Rect val$epicenter;

                                        public /* synthetic */ AnonymousClass1(Rect rect72, byte b9) {
                                            b = b9;
                                            rect = rect72;
                                        }

                                        @Override // android.transition.Transition.EpicenterCallback
                                        public final Rect onGetEpicenter(Transition transition) {
                                            byte b9 = b;
                                            Rect rect62 = rect;
                                            switch (b9) {
                                                case 0:
                                                    break;
                                                default:
                                                    if (rect62.isEmpty()) {
                                                    }
                                                    break;
                                            }
                                            return rect62;
                                        }
                                    });
                                }
                            } else {
                                if (view7 != null) {
                                    Rect rect8 = new Rect();
                                    view2 = view7;
                                    FragmentTransitionCompat21.getBoundsOnScreen(view2, rect8);
                                    transitionClone22.setEpicenterCallback(new Transition.EpicenterCallback() { // from class: androidx.fragment.app.FragmentTransitionCompat21.1
                                        public final /* synthetic */ byte $r8$classId;
                                        public final /* synthetic */ Rect val$epicenter;

                                        public /* synthetic */ AnonymousClass1(Rect rect82, byte b9) {
                                            b = b9;
                                            rect = rect82;
                                        }

                                        @Override // android.transition.Transition.EpicenterCallback
                                        public final Rect onGetEpicenter(Transition transition) {
                                            byte b9 = b;
                                            Rect rect62 = rect;
                                            switch (b9) {
                                                case 0:
                                                    break;
                                                default:
                                                    if (rect62.isEmpty()) {
                                                    }
                                                    break;
                                            }
                                            return rect62;
                                        }
                                    });
                                }
                                map.put(specialEffectsController$FragmentStateManagerOperation7, Boolean.TRUE);
                                if (transitionInfo3.mOverlapAllowed) {
                                    TransitionSet transitionSet7 = new TransitionSet();
                                    if (transitionSet5 != null) {
                                        transitionSet7.addTransition(transitionSet5);
                                    }
                                    transitionSet7.addTransition(transitionClone22);
                                    transitionSet5 = transitionSet7;
                                } else {
                                    TransitionSet transitionSet8 = new TransitionSet();
                                    if (transitionSet6 != null) {
                                        transitionSet8.addTransition(transitionSet6);
                                    }
                                    transitionSet8.addTransition(transitionClone22);
                                    transitionSet6 = transitionSet8;
                                }
                            }
                            view2 = view7;
                            map.put(specialEffectsController$FragmentStateManagerOperation7, Boolean.TRUE);
                            if (transitionInfo3.mOverlapAllowed) {
                            }
                        }
                        b3 = b6;
                        if (specialEffectsController$FragmentStateManagerOperation7.mFinalState != b3) {
                        }
                        view2 = view7;
                        map.put(specialEffectsController$FragmentStateManagerOperation7, Boolean.TRUE);
                        if (transitionInfo3.mOverlapAllowed) {
                        }
                    }
                    size15 = i32;
                    view7 = view2;
                    view11 = view;
                    i30 = i31;
                    arrayMap = arrayMap4;
                    transitionSet4 = transitionSet2;
                    specialEffectsController$FragmentStateManagerOperation4 = specialEffectsController$FragmentStateManagerOperation2;
                    b6 = 2;
                }
            }
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation8 = specialEffectsController$FragmentStateManagerOperation4;
            ArrayMap arrayMap5 = arrayMap;
            TransitionSet transitionSet9 = transitionSet4;
            TransitionSet ordering = (transitionSet5 == null || transitionSet6 == null) ? transitionSet5 != null ? transitionSet5 : transitionSet6 != null ? transitionSet6 : null : new TransitionSet().addTransition(transitionSet5).addTransition(transitionSet6).setOrdering(1);
            if (transitionSet9 != null) {
                TransitionSet transitionSet10 = new TransitionSet();
                if (ordering != null) {
                    transitionSet10.addTransition(ordering);
                }
                transitionSet = transitionSet9;
                transitionSet10.addTransition(transitionSet);
                ordering = transitionSet10;
            } else {
                transitionSet = transitionSet9;
            }
            if (ordering != null) {
                int size16 = arrayList14.size();
                int i33 = 0;
                while (i33 < size16) {
                    ArrayList arrayList20 = arrayList14;
                    Object obj12 = arrayList20.get(i33);
                    i33++;
                    TransitionInfo transitionInfo4 = (TransitionInfo) obj12;
                    boolean zIsVisibilityUnchanged3 = transitionInfo4.isVisibilityUnchanged();
                    SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation9 = transitionInfo4.mOperation;
                    if (zIsVisibilityUnchanged3) {
                        arrayList14 = arrayList20;
                    } else {
                        Object obj13 = transitionInfo4.mTransition;
                        SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation10 = specialEffectsController$FragmentStateManagerOperation8;
                        boolean z10 = transitionSet != null && (specialEffectsController$FragmentStateManagerOperation9 == specialEffectsController$FragmentStateManagerOperation3 || specialEffectsController$FragmentStateManagerOperation9 == specialEffectsController$FragmentStateManagerOperation10);
                        if (obj13 != null || z10) {
                            WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                            if (viewGroup.isLaidOut()) {
                                ordering.addListener((Transition.TransitionListener) new Transition.TransitionListener() { // from class: androidx.fragment.app.FragmentTransitionCompat21.4
                                    public AnonymousClass4() {
                                    }

                                    @Override // android.transition.Transition.TransitionListener
                                    public final void onTransitionEnd(Transition transition) {
                                        anonymousClass1.run();
                                    }

                                    @Override // android.transition.Transition.TransitionListener
                                    public final void onTransitionCancel(Transition transition) {
                                    }

                                    @Override // android.transition.Transition.TransitionListener
                                    public final void onTransitionPause(Transition transition) {
                                    }

                                    @Override // android.transition.Transition.TransitionListener
                                    public final void onTransitionResume(Transition transition) {
                                    }

                                    @Override // android.transition.Transition.TransitionListener
                                    public final void onTransitionStart(Transition transition) {
                                    }
                                });
                            } else {
                                if (FragmentManager.isLoggingEnabled(2)) {
                                    Objects.toString(viewGroup);
                                    Objects.toString(specialEffectsController$FragmentStateManagerOperation9);
                                }
                                transitionInfo4.completeSpecialEffect();
                            }
                        }
                        arrayList14 = arrayList20;
                        specialEffectsController$FragmentStateManagerOperation8 = specialEffectsController$FragmentStateManagerOperation10;
                    }
                }
                specialEffectsController$FragmentStateManagerOperation = specialEffectsController$FragmentStateManagerOperation8;
                WeakHashMap weakHashMap3 = ViewCompat.sViewPropertyAnimatorMap;
                if (viewGroup.isLaidOut()) {
                    FragmentTransition.setViewVisibility(4, arrayList16);
                    final ArrayList arrayList21 = new ArrayList();
                    int size17 = arrayList15.size();
                    for (int i34 = 0; i34 < size17; i34++) {
                        View view12 = (View) arrayList15.get(i34);
                        WeakHashMap weakHashMap4 = ViewCompat.sViewPropertyAnimatorMap;
                        arrayList21.add(view12.getTransitionName());
                        view12.setTransitionName(null);
                    }
                    if (FragmentManager.isLoggingEnabled(2)) {
                        int size18 = arrayList10.size();
                        int i35 = 0;
                        while (i35 < size18) {
                            Object obj14 = arrayList10.get(i35);
                            i35++;
                            View view13 = (View) obj14;
                            Objects.toString(view13);
                            view13.getTransitionName();
                        }
                        int size19 = arrayList15.size();
                        int i36 = 0;
                        while (i36 < size19) {
                            Object obj15 = arrayList15.get(i36);
                            i36++;
                            View view14 = (View) obj15;
                            Objects.toString(view14);
                            view14.getTransitionName();
                        }
                    }
                    TransitionManager.beginDelayedTransition(viewGroup, ordering);
                    int size20 = arrayList15.size();
                    final ArrayList arrayList22 = new ArrayList();
                    int i37 = 0;
                    while (i37 < size20) {
                        View view15 = (View) arrayList10.get(i37);
                        WeakHashMap weakHashMap5 = ViewCompat.sViewPropertyAnimatorMap;
                        String transitionName = view15.getTransitionName();
                        arrayList22.add(transitionName);
                        if (transitionName == null) {
                            i2 = size20;
                            r8 = arrayMap5;
                        } else {
                            view15.setTransitionName(null);
                            r8 = arrayMap5;
                            String str = (String) r8.get(transitionName);
                            int i38 = 0;
                            while (true) {
                                i2 = size20;
                                if (i38 >= size20) {
                                    break;
                                }
                                if (str.equals(arrayList21.get(i38))) {
                                    ((View) arrayList15.get(i38)).setTransitionName(transitionName);
                                    break;
                                } else {
                                    i38++;
                                    size20 = i2;
                                }
                            }
                        }
                        i37++;
                        arrayMap5 = r8;
                        size20 = i2;
                    }
                    final int i39 = size20;
                    OneShotPreDrawListener.add(viewGroup, new Runnable() { // from class: androidx.fragment.app.FragmentTransitionImpl$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            for (int i40 = 0; i40 < i39; i40++) {
                                View view16 = (View) arrayList15.get(i40);
                                String str2 = (String) arrayList21.get(i40);
                                WeakHashMap weakHashMap6 = ViewCompat.sViewPropertyAnimatorMap;
                                view16.setTransitionName(str2);
                                ((View) arrayList10.get(i40)).setTransitionName((String) arrayList22.get(i40));
                            }
                        }
                    });
                    i = 0;
                    FragmentTransition.setViewVisibility(0, arrayList16);
                    if (transitionSet != null) {
                        transitionSet.getTargets().clear();
                        transitionSet.getTargets().addAll(arrayList15);
                        FragmentTransitionCompat21.replaceTargets(transitionSet, arrayList10, arrayList15);
                    }
                }
                boolean zContainsValue = map.containsValue(Boolean.TRUE);
                Context context = viewGroup.getContext();
                ArrayList arrayList23 = new ArrayList();
                size = arrayList2.size();
                int i40 = i;
                i7 = i40;
                while (i7 < size) {
                    ArrayList arrayList24 = arrayList2;
                    Object obj16 = arrayList24.get(i7);
                    i7++;
                    final AnimationInfo animationInfo4 = (AnimationInfo) obj16;
                    if (animationInfo4.isVisibilityUnchanged()) {
                        animationInfo4.completeSpecialEffect();
                    } else {
                        FragmentAnim$AnimationOrAnimator animation = animationInfo4.getAnimation(context);
                        if (animation == null) {
                            animationInfo4.completeSpecialEffect();
                        } else {
                            Animator animator = (Animator) animation.animator;
                            if (animator == null) {
                                arrayList23.add(animationInfo4);
                            } else {
                                final SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation11 = animationInfo4.mOperation;
                                Fragment fragment8 = specialEffectsController$FragmentStateManagerOperation11.mFragment;
                                z4 = zContainsValue;
                                if (Boolean.TRUE.equals(map.get(specialEffectsController$FragmentStateManagerOperation11))) {
                                    if (FragmentManager.isLoggingEnabled(2)) {
                                        Objects.toString(fragment8);
                                    }
                                    animationInfo4.completeSpecialEffect();
                                    zContainsValue = z4;
                                    arrayList2 = arrayList24;
                                } else {
                                    final boolean z11 = specialEffectsController$FragmentStateManagerOperation11.mFinalState == 3;
                                    ArrayList arrayList25 = arrayList3;
                                    if (z11) {
                                        arrayList25.remove(specialEffectsController$FragmentStateManagerOperation11);
                                    }
                                    final View view16 = fragment8.mView;
                                    viewGroup.startViewTransition(view16);
                                    final ViewGroup viewGroup3 = viewGroup;
                                    animator.addListener(new AnimatorListenerAdapter() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.2
                                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                        public final void onAnimationEnd(Animator animator2) {
                                            ViewGroup viewGroup4 = viewGroup3;
                                            View view17 = view16;
                                            viewGroup4.endViewTransition(view17);
                                            boolean z12 = z11;
                                            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation12 = specialEffectsController$FragmentStateManagerOperation11;
                                            if (z12) {
                                                Fragment$5$$ExternalSyntheticOutline0._applyState(view17, specialEffectsController$FragmentStateManagerOperation12.mFinalState);
                                            }
                                            animationInfo4.completeSpecialEffect();
                                            if (FragmentManager.isLoggingEnabled(2)) {
                                                Objects.toString(specialEffectsController$FragmentStateManagerOperation12);
                                            }
                                        }
                                    });
                                    animator.setTarget(view16);
                                    animator.start();
                                    if (FragmentManager.isLoggingEnabled(2)) {
                                        specialEffectsController$FragmentStateManagerOperation11.toString();
                                    }
                                    animationInfo4.mSignal.setOnCancelListener(new FragmentAnim$AnimationOrAnimator(animator, specialEffectsController$FragmentStateManagerOperation11));
                                    arrayList3 = arrayList25;
                                    arrayList2 = arrayList24;
                                    viewGroup = viewGroup3;
                                    i40 = 1;
                                    zContainsValue = z4;
                                }
                            }
                        }
                    }
                    z4 = zContainsValue;
                    zContainsValue = z4;
                    arrayList2 = arrayList24;
                }
                ViewGroup viewGroup4 = viewGroup;
                boolean z12 = zContainsValue;
                ArrayList arrayList26 = arrayList3;
                size2 = arrayList23.size();
                i8 = 0;
                while (i8 < size2) {
                    Object obj17 = arrayList23.get(i8);
                    i8++;
                    AnimationInfo animationInfo5 = (AnimationInfo) obj17;
                    SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation12 = animationInfo5.mOperation;
                    Fragment fragment9 = specialEffectsController$FragmentStateManagerOperation12.mFragment;
                    if (z12) {
                        if (FragmentManager.isLoggingEnabled(2)) {
                            Objects.toString(fragment9);
                        }
                        animationInfo5.completeSpecialEffect();
                    } else if (i40 != 0) {
                        if (FragmentManager.isLoggingEnabled(2)) {
                            Objects.toString(fragment9);
                        }
                        animationInfo5.completeSpecialEffect();
                    } else {
                        View view17 = fragment9.mView;
                        FragmentAnim$AnimationOrAnimator animation2 = animationInfo5.getAnimation(context);
                        animation2.getClass();
                        Animation animation3 = (Animation) animation2.animation;
                        animation3.getClass();
                        if (specialEffectsController$FragmentStateManagerOperation12.mFinalState != 1) {
                            view17.startAnimation(animation3);
                            animationInfo5.completeSpecialEffect();
                        } else {
                            viewGroup4.startViewTransition(view17);
                            FragmentAnim$EndViewTransitionAnimation fragmentAnim$EndViewTransitionAnimation = new FragmentAnim$EndViewTransitionAnimation(animation3, viewGroup4, view17);
                            fragmentAnim$EndViewTransitionAnimation.setAnimationListener(new AnonymousClass4(view17, viewGroup4, animationInfo5, specialEffectsController$FragmentStateManagerOperation12));
                            view17.startAnimation(fragmentAnim$EndViewTransitionAnimation);
                            if (FragmentManager.isLoggingEnabled(2)) {
                                specialEffectsController$FragmentStateManagerOperation12.toString();
                            }
                        }
                        animationInfo5.mSignal.setOnCancelListener(new FragmentStore(view17, viewGroup4, animationInfo5, specialEffectsController$FragmentStateManagerOperation12));
                    }
                }
                size3 = arrayList26.size();
                i9 = 0;
                while (i9 < size3) {
                    Object obj18 = arrayList26.get(i9);
                    i9++;
                    SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation13 = (SpecialEffectsController$FragmentStateManagerOperation) obj18;
                    Fragment$5$$ExternalSyntheticOutline0._applyState(specialEffectsController$FragmentStateManagerOperation13.mFragment.mView, specialEffectsController$FragmentStateManagerOperation13.mFinalState);
                }
                arrayList26.clear();
                if (FragmentManager.isLoggingEnabled(2)) {
                    return;
                }
                Objects.toString(specialEffectsController$FragmentStateManagerOperation3);
                Objects.toString(specialEffectsController$FragmentStateManagerOperation);
                return;
            }
            specialEffectsController$FragmentStateManagerOperation = specialEffectsController$FragmentStateManagerOperation8;
        }
        i = 0;
        boolean zContainsValue2 = map.containsValue(Boolean.TRUE);
        Context context2 = viewGroup.getContext();
        ArrayList arrayList232 = new ArrayList();
        size = arrayList2.size();
        int i402 = i;
        i7 = i402;
        while (i7 < size) {
        }
        ViewGroup viewGroup42 = viewGroup;
        boolean z122 = zContainsValue2;
        ArrayList arrayList262 = arrayList3;
        size2 = arrayList232.size();
        i8 = 0;
        while (i8 < size2) {
        }
        size3 = arrayList262.size();
        i9 = 0;
        while (i9 < size3) {
        }
        arrayList262.clear();
        if (FragmentManager.isLoggingEnabled(2)) {
        }
    }

    public final void executePendingOperations() {
        if (this.mIsContainerPostponed) {
            return;
        }
        ViewGroup viewGroup = this.mContainer;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        if (!viewGroup.isAttachedToWindow()) {
            forceCompleteAllOperations();
            this.mOperationDirectionIsPop = false;
            return;
        }
        synchronized (this.mPendingOperations) {
            try {
                if (!this.mPendingOperations.isEmpty()) {
                    ArrayList arrayList = new ArrayList(this.mRunningOperations);
                    this.mRunningOperations.clear();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) obj;
                        if (FragmentManager.isLoggingEnabled(2)) {
                            Objects.toString(specialEffectsController$FragmentStateManagerOperation);
                        }
                        specialEffectsController$FragmentStateManagerOperation.cancel();
                        if (!specialEffectsController$FragmentStateManagerOperation.mIsComplete) {
                            this.mRunningOperations.add(specialEffectsController$FragmentStateManagerOperation);
                        }
                    }
                    updateFinalState();
                    ArrayList arrayList2 = new ArrayList(this.mPendingOperations);
                    this.mPendingOperations.clear();
                    this.mRunningOperations.addAll(arrayList2);
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        ((SpecialEffectsController$FragmentStateManagerOperation) obj2).onStart();
                    }
                    executeOperations(arrayList2, this.mOperationDirectionIsPop);
                    this.mOperationDirectionIsPop = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final SpecialEffectsController$FragmentStateManagerOperation findPendingOperation(Fragment fragment) {
        ArrayList arrayList = this.mPendingOperations;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) obj;
            if (specialEffectsController$FragmentStateManagerOperation.mFragment.equals(fragment) && !specialEffectsController$FragmentStateManagerOperation.mIsCanceled) {
                return specialEffectsController$FragmentStateManagerOperation;
            }
        }
        return null;
    }

    public final void forceCompleteAllOperations() {
        ViewGroup viewGroup = this.mContainer;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        boolean zIsAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.mPendingOperations) {
            try {
                updateFinalState();
                ArrayList arrayList = this.mPendingOperations;
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((SpecialEffectsController$FragmentStateManagerOperation) obj).onStart();
                }
                ArrayList arrayList2 = new ArrayList(this.mRunningOperations);
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) obj2;
                    if (FragmentManager.isLoggingEnabled(2)) {
                        if (!zIsAttachedToWindow) {
                            Objects.toString(this.mContainer);
                        }
                        Objects.toString(specialEffectsController$FragmentStateManagerOperation);
                    }
                    specialEffectsController$FragmentStateManagerOperation.cancel();
                }
                ArrayList arrayList3 = new ArrayList(this.mPendingOperations);
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation2 = (SpecialEffectsController$FragmentStateManagerOperation) obj3;
                    if (FragmentManager.isLoggingEnabled(2)) {
                        if (!zIsAttachedToWindow) {
                            Objects.toString(this.mContainer);
                        }
                        Objects.toString(specialEffectsController$FragmentStateManagerOperation2);
                    }
                    specialEffectsController$FragmentStateManagerOperation2.cancel();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void markPostponedState() {
        synchronized (this.mPendingOperations) {
            try {
                updateFinalState();
                this.mIsContainerPostponed = false;
                int size = this.mPendingOperations.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) this.mPendingOperations.get(size);
                    int i_from = Fragment$5$$ExternalSyntheticOutline0._from(specialEffectsController$FragmentStateManagerOperation.mFragment.mView);
                    if (specialEffectsController$FragmentStateManagerOperation.mFinalState == 2 && i_from != 2) {
                        this.mIsContainerPostponed = specialEffectsController$FragmentStateManagerOperation.mFragment.isPostponed();
                        break;
                    }
                    size--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void updateFinalState() {
        ArrayList arrayList = this.mPendingOperations;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) obj;
            if (specialEffectsController$FragmentStateManagerOperation.mLifecycleImpact == 2) {
                specialEffectsController$FragmentStateManagerOperation.mergeWith(Fragment$5$$ExternalSyntheticOutline0._from(specialEffectsController$FragmentStateManagerOperation.mFragment.requireView().getVisibility()), 1);
            }
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.fragment.app.DefaultSpecialEffectsController$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ byte $r8$classId;
        public final /* synthetic */ Object val$awaitingContainerChanges;
        public final /* synthetic */ Object val$operation;

        public AnonymousClass1(TransitionInfo transitionInfo, SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation) {
            this.$r8$classId = (byte) 2;
            this.val$awaitingContainerChanges = transitionInfo;
            this.val$operation = specialEffectsController$FragmentStateManagerOperation;
        }

        @Override // java.lang.Runnable
        public final void run() {
            byte b = this.$r8$classId;
            Object obj = this.val$operation;
            Object obj2 = this.val$awaitingContainerChanges;
            switch (b) {
                case 0:
                    ArrayList arrayList = (ArrayList) obj2;
                    SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) obj;
                    if (arrayList.contains(specialEffectsController$FragmentStateManagerOperation)) {
                        arrayList.remove(specialEffectsController$FragmentStateManagerOperation);
                        Fragment$5$$ExternalSyntheticOutline0._applyState(specialEffectsController$FragmentStateManagerOperation.mFragment.mView, specialEffectsController$FragmentStateManagerOperation.mFinalState);
                        break;
                    }
                    break;
                case 1:
                    FragmentTransitionCompat21.getBoundsOnScreen((View) obj2, (Rect) obj);
                    break;
                default:
                    ((TransitionInfo) obj2).completeSpecialEffect();
                    if (FragmentManager.isLoggingEnabled(2)) {
                        Objects.toString((SpecialEffectsController$FragmentStateManagerOperation) obj);
                        break;
                    }
                    break;
            }
        }

        public /* synthetic */ AnonymousClass1(Object obj, Object obj2, Object obj3, byte b) {
            this.$r8$classId = b;
            this.val$awaitingContainerChanges = obj2;
            this.val$operation = obj3;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.fragment.app.DefaultSpecialEffectsController$6, reason: invalid class name */
    public final class AnonymousClass6 implements Runnable {
        public final /* synthetic */ byte $r8$classId = 0;
        public final Object val$firstOut;
        public boolean val$isPop;
        public final Object val$lastIn;

        public AnonymousClass6(LifecycleRegistry lifecycleRegistry, Lifecycle.Event event) {
            event.getClass();
            this.val$lastIn = lifecycleRegistry;
            this.val$firstOut = event;
        }

        @Override // java.lang.Runnable
        public final void run() {
            byte b = this.$r8$classId;
            Object obj = this.val$firstOut;
            Object obj2 = this.val$lastIn;
            switch (b) {
                case 0:
                    Fragment fragment = ((SpecialEffectsController$FragmentStateManagerOperation) obj2).mFragment;
                    Fragment fragment2 = ((SpecialEffectsController$FragmentStateManagerOperation) obj).mFragment;
                    boolean z = this.val$isPop;
                    FragmentTransitionCompat21 fragmentTransitionCompat21 = FragmentTransition.PLATFORM_IMPL;
                    if (!z) {
                        fragment.getEnterTransitionCallback();
                        break;
                    } else {
                        fragment2.getEnterTransitionCallback();
                        break;
                    }
                default:
                    if (!this.val$isPop) {
                        ((LifecycleRegistry) obj2).handleLifecycleEvent((Lifecycle.Event) obj);
                        this.val$isPop = true;
                        break;
                    }
                    break;
            }
        }

        public AnonymousClass6(SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation, SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation2, boolean z, ArrayMap arrayMap) {
            this.val$lastIn = specialEffectsController$FragmentStateManagerOperation;
            this.val$firstOut = specialEffectsController$FragmentStateManagerOperation2;
            this.val$isPop = z;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.fragment.app.DefaultSpecialEffectsController$4, reason: invalid class name */
    public final class AnonymousClass4 implements Animation.AnimationListener {
        public final /* synthetic */ AnimationInfo val$animationInfo;
        public final /* synthetic */ ViewGroup val$container;
        public final /* synthetic */ SpecialEffectsController$FragmentStateManagerOperation val$operation;
        public final /* synthetic */ View val$viewToAnimate;

        public AnonymousClass4(View view, ViewGroup viewGroup, AnimationInfo animationInfo, SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation) {
            this.val$operation = specialEffectsController$FragmentStateManagerOperation;
            this.val$container = viewGroup;
            this.val$viewToAnimate = view;
            this.val$animationInfo = animationInfo;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            this.val$container.post(new Fragment.AnonymousClass1((byte) 1, this));
            if (FragmentManager.isLoggingEnabled(2)) {
                Objects.toString(this.val$operation);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            if (FragmentManager.isLoggingEnabled(2)) {
                Objects.toString(this.val$operation);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }
    }

    public static DefaultSpecialEffectsController getOrCreateController(ViewGroup viewGroup, FragmentManager fragmentManager) {
        return getOrCreateController(viewGroup, fragmentManager.getSpecialEffectsControllerFactory());
    }
}
