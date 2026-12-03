package androidx.compose.ui.window;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.foundation.text.TextMeasurePolicy;
import androidx.compose.material3.AlertDialogKt$$ExternalSyntheticLambda3;
import androidx.compose.material3.TextKt$$ExternalSyntheticLambda3;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.RulerKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import coil3.disk.UtilsKt$$ExternalSyntheticLambda0;
import com.dokar.quickjs.QuickJs$$ExternalSyntheticLambda1;
import com.metrolist.music.App;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda20;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda73;
import java.util.UUID;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class AndroidPopup_androidKt {
    public static final StaticProvidableCompositionLocal LocalPopupTestTag = new StaticProvidableCompositionLocal(new UtilsKt$$ExternalSyntheticLambda0(7), (byte) 1);
    public static final StaticProvidableCompositionLocal LocalIsInPopupLayout = new StaticProvidableCompositionLocal(new TextKt$$ExternalSyntheticLambda3((byte) 4), (byte) 1);

    /* JADX WARN: Removed duplicated region for block: B:104:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Popup(PopupPositionProvider popupPositionProvider, Function0 function0, PopupProperties popupProperties, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i, int i2) {
        int i3;
        Function0 function02;
        PopupProperties popupProperties2;
        int i4;
        Function0 function03;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        byte b;
        String str;
        Density density;
        int i5;
        LayoutDirection layoutDirection;
        PopupPositionProvider popupPositionProvider2 = popupPositionProvider;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1772091631);
        if ((i & 6) == 0) {
            i3 = (gapComposer.changed(popupPositionProvider2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                function02 = function0;
                i3 |= gapComposer.changedInstance(function02) ? 32 : 16;
            }
            if ((i & 384) != 0) {
                popupProperties2 = popupProperties;
                i3 |= gapComposer.changed(popupProperties2) ? 256 : 128;
            } else {
                popupProperties2 = popupProperties;
            }
            if ((i & 3072) == 0) {
                i3 |= gapComposer.changedInstance(composableLambdaImpl) ? 2048 : 1024;
            }
            i4 = i3;
            if (gapComposer.shouldExecute(i4 & 1, (i4 & 1171) == 1170)) {
                gapComposer.skipToGroupEnd();
                function03 = function02;
            } else {
                Function0 function04 = i6 != 0 ? null : function02;
                View view = (View) gapComposer.consume(AndroidCompositionLocals_androidKt.LocalView);
                Density density2 = (Density) gapComposer.consume(CompositionLocalsKt.LocalDensity);
                String str2 = (String) gapComposer.consume(LocalPopupTestTag);
                LayoutDirection layoutDirection2 = (LayoutDirection) gapComposer.consume(CompositionLocalsKt.LocalLayoutDirection);
                GapComposer.CompositionContextImpl compositionContextImplRememberCompositionContext = Stack.rememberCompositionContext(gapComposer);
                MutableState mutableStateRememberUpdatedState = Stack.rememberUpdatedState(composableLambdaImpl, gapComposer);
                Object[] objArr = new Object[0];
                Object objRememberedValue = gapComposer.rememberedValue();
                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                Object obj = objRememberedValue;
                if (objRememberedValue == neverEqualPolicy) {
                    UtilsKt$$ExternalSyntheticLambda0 utilsKt$$ExternalSyntheticLambda0 = new UtilsKt$$ExternalSyntheticLambda0((byte) 6);
                    gapComposer.updateRememberedValue(utilsKt$$ExternalSyntheticLambda0);
                    obj = utilsKt$$ExternalSyntheticLambda0;
                }
                UUID uuid = (UUID) SaverKt.rememberSaveable(objArr, (Function0) obj, gapComposer, 48);
                boolean zBooleanValue = ((Boolean) gapComposer.consume(LocalIsInPopupLayout)).booleanValue();
                Object objRememberedValue2 = gapComposer.rememberedValue();
                if (objRememberedValue2 == neverEqualPolicy) {
                    b = 0;
                    str = str2;
                    density = density2;
                    PopupLayout popupLayout = new PopupLayout(function04, popupProperties2, str, view, density, popupPositionProvider2, uuid, zBooleanValue);
                    popupPositionProvider2 = popupPositionProvider2;
                    popupLayout.setContent(compositionContextImplRememberCompositionContext, new ComposableLambdaImpl(true, -297523940, new AndroidPopup_androidKt$$ExternalSyntheticLambda1(popupLayout, mutableStateRememberUpdatedState, b)));
                    gapComposer.updateRememberedValue(popupLayout);
                    objRememberedValue2 = popupLayout;
                } else {
                    b = 0;
                    str = str2;
                    density = density2;
                }
                PopupLayout popupLayout2 = (PopupLayout) objRememberedValue2;
                int i7 = i4 & 112;
                int i8 = i4 & 896;
                int i9 = (gapComposer.changedInstance(popupLayout2) ? 1 : 0) | (i7 == 32 ? (byte) 1 : b) | (i8 == 256 ? (byte) 1 : b) | (gapComposer.changed(str) ? 1 : 0) | (gapComposer.changed(layoutDirection2.ordinal()) ? 1 : 0) | (gapComposer.changed(density) ? 1 : 0);
                Object objRememberedValue3 = gapComposer.rememberedValue();
                if (i9 != 0 || objRememberedValue3 == neverEqualPolicy) {
                    i5 = i4;
                    SongMenuKt$$ExternalSyntheticLambda20 songMenuKt$$ExternalSyntheticLambda20 = new SongMenuKt$$ExternalSyntheticLambda20(popupLayout2, function04, popupProperties, str, layoutDirection2, density);
                    gapComposer.updateRememberedValue(songMenuKt$$ExternalSyntheticLambda20);
                    objRememberedValue3 = songMenuKt$$ExternalSyntheticLambda20;
                } else {
                    i5 = i4;
                }
                Stack.DisposableEffect(popupLayout2, (Function1) objRememberedValue3, gapComposer);
                int i10 = (i7 == 32 ? (byte) 1 : b) | (gapComposer.changedInstance(popupLayout2) ? 1 : 0) | (i8 == 256 ? (byte) 1 : b) | (gapComposer.changed(str) ? 1 : 0) | (gapComposer.changed(layoutDirection2.ordinal()) ? 1 : 0) | (gapComposer.changed(density) ? 1 : 0);
                Object objRememberedValue4 = gapComposer.rememberedValue();
                if (i10 != 0 || objRememberedValue4 == neverEqualPolicy) {
                    SongMenuKt$$ExternalSyntheticLambda73 songMenuKt$$ExternalSyntheticLambda73 = new SongMenuKt$$ExternalSyntheticLambda73((Object) popupLayout2, (Object) function04, (Object) popupProperties, str, (Object) layoutDirection2, (Object) density, (byte) 3);
                    layoutDirection = layoutDirection2;
                    gapComposer.updateRememberedValue(songMenuKt$$ExternalSyntheticLambda73);
                    objRememberedValue4 = songMenuKt$$ExternalSyntheticLambda73;
                } else {
                    layoutDirection = layoutDirection2;
                }
                Stack.SideEffect((Function0) objRememberedValue4, gapComposer);
                boolean zChangedInstance = gapComposer.changedInstance(popupLayout2);
                byte b2 = 4;
                if ((i5 & 14) == 4) {
                    b = 1;
                }
                int i11 = (zChangedInstance ? 1 : 0) | b;
                Object objRememberedValue5 = gapComposer.rememberedValue();
                Object obj2 = objRememberedValue5;
                if (i11 != 0 || objRememberedValue5 == neverEqualPolicy) {
                    QuickJs$$ExternalSyntheticLambda1 quickJs$$ExternalSyntheticLambda1 = new QuickJs$$ExternalSyntheticLambda1(popupLayout2, popupPositionProvider2, b2);
                    gapComposer.updateRememberedValue(quickJs$$ExternalSyntheticLambda1);
                    obj2 = quickJs$$ExternalSyntheticLambda1;
                }
                Stack.DisposableEffect(popupPositionProvider2, (Function1) obj2, gapComposer);
                boolean zChangedInstance2 = gapComposer.changedInstance(popupLayout2);
                Object objRememberedValue6 = gapComposer.rememberedValue();
                Object obj3 = objRememberedValue6;
                if (zChangedInstance2 || objRememberedValue6 == neverEqualPolicy) {
                    App.C01391 c01391 = new App.C01391((Object) popupLayout2, (Continuation) null, (byte) 1);
                    gapComposer.updateRememberedValue(c01391);
                    obj3 = c01391;
                }
                Stack.LaunchedEffect(gapComposer, popupLayout2, (Function2) obj3);
                boolean zChangedInstance3 = gapComposer.changedInstance(popupLayout2);
                Object objRememberedValue7 = gapComposer.rememberedValue();
                Object obj4 = objRememberedValue7;
                if (zChangedInstance3 || objRememberedValue7 == neverEqualPolicy) {
                    PopupLayout$$ExternalSyntheticLambda3 popupLayout$$ExternalSyntheticLambda3 = new PopupLayout$$ExternalSyntheticLambda3(popupLayout2, (byte) 1);
                    gapComposer.updateRememberedValue(popupLayout$$ExternalSyntheticLambda3);
                    obj4 = popupLayout$$ExternalSyntheticLambda3;
                }
                Modifier modifierOnGloballyPositioned = RulerKt.onGloballyPositioned(Modifier.Companion.$$INSTANCE, (Function1) obj4);
                boolean zChangedInstance4 = gapComposer.changedInstance(popupLayout2) | gapComposer.changed(layoutDirection.ordinal());
                Object objRememberedValue8 = gapComposer.rememberedValue();
                Object obj5 = objRememberedValue8;
                if (zChangedInstance4 || objRememberedValue8 == neverEqualPolicy) {
                    TextMeasurePolicy textMeasurePolicy = new TextMeasurePolicy(popupLayout2, layoutDirection, (byte) 1);
                    gapComposer.updateRememberedValue(textMeasurePolicy);
                    obj5 = textMeasurePolicy;
                }
                MeasurePolicy measurePolicy = (MeasurePolicy) obj5;
                int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierOnGloballyPositioned);
                ComposeUiNode.Companion.getClass();
                gapComposer.startReusableNode();
                if (gapComposer.inserting) {
                    gapComposer.createNode(LayoutNode.Constructor);
                } else {
                    gapComposer.useNode();
                }
                Stack.m390setimpl(gapComposer, measurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                Stack.m390setimpl(gapComposer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                Stack.m389reconcileimpl(gapComposer);
                Stack.m390setimpl(gapComposer, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                gapComposer.end(true);
                function03 = function04;
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new AlertDialogKt$$ExternalSyntheticLambda3(popupPositionProvider2, function03, popupProperties, composableLambdaImpl, i, i2);
                return;
            }
            return;
        }
        i3 |= 48;
        function02 = function0;
        if ((i & 384) != 0) {
        }
        if ((i & 3072) == 0) {
        }
        i4 = i3;
        if (gapComposer.shouldExecute(i4 & 1, (i4 & 1171) == 1170)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    public static final boolean isFlagSecureEnabled(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}
