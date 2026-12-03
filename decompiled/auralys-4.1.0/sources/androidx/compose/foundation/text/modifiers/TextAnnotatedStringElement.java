package androidx.compose.foundation.text.modifiers;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.HitTestResultKt;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class TextAnnotatedStringElement extends ModifierNodeElement {
    public final FontFamily.Resolver fontFamilyResolver;
    public final int maxLines;
    public final int minLines;
    public final Function1 onPlaceholderLayout;
    public final Function1 onShowTranslation;
    public final Function1 onTextLayout;
    public final int overflow;
    public final List placeholders;
    public final boolean softWrap;
    public final TextStyle style;
    public final AnnotatedString text;

    public TextAnnotatedStringElement(AnnotatedString annotatedString, TextStyle textStyle, FontFamily.Resolver resolver, Function1 function1, int i, boolean z, int i2, int i3, List list, Function1 function12, Function1 function13) {
        this.text = annotatedString;
        this.style = textStyle;
        this.fontFamilyResolver = resolver;
        this.onTextLayout = function1;
        this.overflow = i;
        this.softWrap = z;
        this.maxLines = i2;
        this.minLines = i3;
        this.placeholders = list;
        this.onPlaceholderLayout = function12;
        this.onShowTranslation = function13;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        TextAnnotatedStringNode textAnnotatedStringNode = new TextAnnotatedStringNode();
        textAnnotatedStringNode.text = this.text;
        textAnnotatedStringNode.style = this.style;
        textAnnotatedStringNode.fontFamilyResolver = this.fontFamilyResolver;
        textAnnotatedStringNode.onTextLayout = this.onTextLayout;
        textAnnotatedStringNode.overflow = this.overflow;
        textAnnotatedStringNode.softWrap = this.softWrap;
        textAnnotatedStringNode.maxLines = this.maxLines;
        textAnnotatedStringNode.minLines = this.minLines;
        textAnnotatedStringNode.placeholders = this.placeholders;
        textAnnotatedStringNode.onPlaceholderLayout = this.onPlaceholderLayout;
        textAnnotatedStringNode.onShowTranslation = this.onShowTranslation;
        return textAnnotatedStringNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextAnnotatedStringElement)) {
            return false;
        }
        TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) obj;
        return Intrinsics.areEqual(this.text, textAnnotatedStringElement.text) && Intrinsics.areEqual(this.style, textAnnotatedStringElement.style) && Intrinsics.areEqual(this.placeholders, textAnnotatedStringElement.placeholders) && Intrinsics.areEqual(this.fontFamilyResolver, textAnnotatedStringElement.fontFamilyResolver) && this.onTextLayout == textAnnotatedStringElement.onTextLayout && this.onShowTranslation == textAnnotatedStringElement.onShowTranslation && this.overflow == textAnnotatedStringElement.overflow && this.softWrap == textAnnotatedStringElement.softWrap && this.maxLines == textAnnotatedStringElement.maxLines && this.minLines == textAnnotatedStringElement.minLines && this.onPlaceholderLayout == textAnnotatedStringElement.onPlaceholderLayout;
    }

    public final int hashCode() {
        int iHashCode = (this.fontFamilyResolver.hashCode() + Fragment$5$$ExternalSyntheticOutline0.m(this.style, this.text.hashCode() * 31, 31)) * 31;
        Function1 function1 = this.onTextLayout;
        int iM = (((IntIntPair$$ExternalSyntheticOutline0.m(IntIntPair$$ExternalSyntheticOutline0.m(this.overflow, (iHashCode + (function1 != null ? function1.hashCode() : 0)) * 31, 31), this.softWrap, 31) + this.maxLines) * 31) + this.minLines) * 31;
        List list = this.placeholders;
        int iHashCode2 = (iM + (list != null ? list.hashCode() : 0)) * 31;
        Function1 function12 = this.onPlaceholderLayout;
        int iHashCode3 = (iHashCode2 + (function12 != null ? function12.hashCode() : 0)) * 29791;
        Function1 function13 = this.onShowTranslation;
        return iHashCode3 + (function13 != null ? function13.hashCode() : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void update(Modifier.Node node) {
        boolean z;
        boolean zAreEqual;
        boolean z2;
        List list;
        List list2;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z3;
        boolean z4;
        FontFamily.Resolver resolver;
        FontFamily.Resolver resolver2;
        int i5;
        int i6;
        Function1 function1;
        Function1 function12;
        Function1 function13;
        Function1 function14;
        Function1 function15;
        Function1 function16;
        TextAnnotatedStringNode textAnnotatedStringNode = (TextAnnotatedStringNode) node;
        TextStyle textStyle = textAnnotatedStringNode.style;
        boolean z5 = false;
        boolean z6 = true;
        TextStyle textStyle2 = this.style;
        if (textStyle2 != textStyle) {
            if (!textStyle2.spanStyle.hasSameNonLayoutAttributes$ui_text(textStyle.spanStyle)) {
                z = true;
            }
            String str = textAnnotatedStringNode.text.text;
            AnnotatedString annotatedString = this.text;
            zAreEqual = Intrinsics.areEqual(str, annotatedString.text);
            z2 = zAreEqual || !Intrinsics.areEqual(textAnnotatedStringNode.text.annotations, annotatedString.annotations);
            if (z2) {
                textAnnotatedStringNode.text = annotatedString;
            }
            if (!zAreEqual) {
                textAnnotatedStringNode.textSubstitution = null;
            }
            boolean z7 = !textAnnotatedStringNode.style.hasSameLayoutAffectingAttributes(textStyle2);
            textAnnotatedStringNode.style = textStyle2;
            list = textAnnotatedStringNode.placeholders;
            list2 = this.placeholders;
            if (!Intrinsics.areEqual(list, list2)) {
                textAnnotatedStringNode.placeholders = list2;
                z7 = true;
            }
            i = textAnnotatedStringNode.minLines;
            i2 = this.minLines;
            if (i != i2) {
                textAnnotatedStringNode.minLines = i2;
                z7 = true;
            }
            i3 = textAnnotatedStringNode.maxLines;
            i4 = this.maxLines;
            if (i3 != i4) {
                textAnnotatedStringNode.maxLines = i4;
                z7 = true;
            }
            z3 = textAnnotatedStringNode.softWrap;
            z4 = this.softWrap;
            if (z3 != z4) {
                textAnnotatedStringNode.softWrap = z4;
                z7 = true;
            }
            resolver = textAnnotatedStringNode.fontFamilyResolver;
            resolver2 = this.fontFamilyResolver;
            if (!Intrinsics.areEqual(resolver, resolver2)) {
                textAnnotatedStringNode.fontFamilyResolver = resolver2;
                z7 = true;
            }
            i5 = textAnnotatedStringNode.overflow;
            i6 = this.overflow;
            if (i5 != i6) {
                textAnnotatedStringNode.overflow = i6;
                z7 = true;
            }
            function1 = textAnnotatedStringNode.onTextLayout;
            function12 = this.onTextLayout;
            if (function1 != function12) {
                textAnnotatedStringNode.onTextLayout = function12;
                z5 = true;
            }
            function13 = textAnnotatedStringNode.onPlaceholderLayout;
            function14 = this.onPlaceholderLayout;
            if (function13 != function14) {
                textAnnotatedStringNode.onPlaceholderLayout = function14;
                z5 = true;
            }
            function15 = textAnnotatedStringNode.onShowTranslation;
            function16 = this.onShowTranslation;
            if (function15 == function16) {
                textAnnotatedStringNode.onShowTranslation = function16;
            } else {
                z6 = z5;
            }
            if (!z2 || z7 || z6) {
                textAnnotatedStringNode.getLayoutCache().m222updateJ2qo7bo(textAnnotatedStringNode.text, textAnnotatedStringNode.style, textAnnotatedStringNode.fontFamilyResolver, textAnnotatedStringNode.overflow, textAnnotatedStringNode.softWrap, textAnnotatedStringNode.maxLines, textAnnotatedStringNode.minLines, textAnnotatedStringNode.placeholders);
            }
            if (textAnnotatedStringNode.isAttached) {
                return;
            }
            if (z2 || (z && textAnnotatedStringNode.semanticsTextLayoutResult != null)) {
                HitTestResultKt.invalidateSemantics(textAnnotatedStringNode);
            }
            if (z2 || z7 || z6) {
                HitTestResultKt.invalidateMeasurement(textAnnotatedStringNode);
                HitTestResultKt.invalidateDraw(textAnnotatedStringNode);
            }
            if (z) {
                HitTestResultKt.invalidateDraw(textAnnotatedStringNode);
                return;
            }
            return;
        }
        textStyle2.getClass();
        z = false;
        String str2 = textAnnotatedStringNode.text.text;
        AnnotatedString annotatedString2 = this.text;
        zAreEqual = Intrinsics.areEqual(str2, annotatedString2.text);
        if (zAreEqual) {
        }
        if (z2) {
        }
        if (!zAreEqual) {
        }
        boolean z72 = !textAnnotatedStringNode.style.hasSameLayoutAffectingAttributes(textStyle2);
        textAnnotatedStringNode.style = textStyle2;
        list = textAnnotatedStringNode.placeholders;
        list2 = this.placeholders;
        if (!Intrinsics.areEqual(list, list2)) {
        }
        i = textAnnotatedStringNode.minLines;
        i2 = this.minLines;
        if (i != i2) {
        }
        i3 = textAnnotatedStringNode.maxLines;
        i4 = this.maxLines;
        if (i3 != i4) {
        }
        z3 = textAnnotatedStringNode.softWrap;
        z4 = this.softWrap;
        if (z3 != z4) {
        }
        resolver = textAnnotatedStringNode.fontFamilyResolver;
        resolver2 = this.fontFamilyResolver;
        if (!Intrinsics.areEqual(resolver, resolver2)) {
        }
        i5 = textAnnotatedStringNode.overflow;
        i6 = this.overflow;
        if (i5 != i6) {
        }
        function1 = textAnnotatedStringNode.onTextLayout;
        function12 = this.onTextLayout;
        if (function1 != function12) {
        }
        function13 = textAnnotatedStringNode.onPlaceholderLayout;
        function14 = this.onPlaceholderLayout;
        if (function13 != function14) {
        }
        function15 = textAnnotatedStringNode.onShowTranslation;
        function16 = this.onShowTranslation;
        if (function15 == function16) {
        }
        if (!z2) {
            textAnnotatedStringNode.getLayoutCache().m222updateJ2qo7bo(textAnnotatedStringNode.text, textAnnotatedStringNode.style, textAnnotatedStringNode.fontFamilyResolver, textAnnotatedStringNode.overflow, textAnnotatedStringNode.softWrap, textAnnotatedStringNode.maxLines, textAnnotatedStringNode.minLines, textAnnotatedStringNode.placeholders);
        }
        if (textAnnotatedStringNode.isAttached) {
        }
    }
}
