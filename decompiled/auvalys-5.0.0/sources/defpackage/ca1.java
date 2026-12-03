package defpackage;

import ai.onnxruntime.R;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ca1 {
    public static final ThreadLocal a = new ThreadLocal();

    public static ColorStateList a(Resources resources, XmlResourceParser xmlResourceParser, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return b(resources, xmlResourceParser, attributeSetAsAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0092  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v41, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.content.res.TypedArray] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, Resources.NotFoundException, IOException {
        int depth;
        int color;
        int i;
        int[] iArr;
        int i2;
        int iF;
        float f;
        int i3;
        float fCbrt;
        float f2;
        float f3;
        TypedValue typedValue;
        ?? r0 = resources;
        AttributeSet attributeSet2 = attributeSet;
        Resources.Theme theme2 = theme;
        String name = xmlPullParser.getName();
        if (!name.equals("selector")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
        }
        boolean z = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        int[][] iArr2 = new int[20][];
        int[] iArr3 = new int[20];
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == z || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                int[] iArr4 = i57.a;
                ?? ObtainAttributes = theme2 == null ? r0.obtainAttributes(attributeSet2, iArr4) : theme2.obtainStyledAttributes(attributeSet2, iArr4, i4, i4);
                int resourceId = ObtainAttributes.getResourceId(i4, -1);
                if (resourceId != -1) {
                    ThreadLocal threadLocal = a;
                    TypedValue typedValue2 = (TypedValue) threadLocal.get();
                    if (typedValue2 == null) {
                        typedValue = new TypedValue();
                        threadLocal.set(typedValue);
                    } else {
                        typedValue = typedValue2;
                    }
                    r0.getValue(resourceId, typedValue, z);
                    int i6 = typedValue.type;
                    if (i6 < 28 || i6 > 31) {
                        try {
                            color = a(r0, r0.getXml(resourceId), theme2).getDefaultColor();
                        } catch (Exception unused) {
                            color = ObtainAttributes.getColor(i4, -65281);
                        }
                    } else {
                        color = ObtainAttributes.getColor(i4, -65281);
                    }
                    float f4 = ObtainAttributes.hasValue(z) ? ObtainAttributes.getFloat(z, 1.0f) : ObtainAttributes.hasValue(3) ? ObtainAttributes.getFloat(3, 1.0f) : 1.0f;
                    char c = z;
                    float f5 = (Build.VERSION.SDK_INT < 31 || !ObtainAttributes.hasValue(2)) ? ObtainAttributes.getFloat(4, -1.0f) : ObtainAttributes.getFloat(2, -1.0f);
                    ObtainAttributes.recycle();
                    int attributeCount = attributeSet2.getAttributeCount();
                    int[] iArr5 = new int[attributeCount];
                    int i7 = i4;
                    int i8 = i7;
                    while (i7 < attributeCount) {
                        int attributeNameResource = attributeSet2.getAttributeNameResource(i7);
                        if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R.attr.alpha && attributeNameResource != R.attr.lStar) {
                            int i9 = i8 + 1;
                            if (!attributeSet2.getAttributeBooleanValue(i7, false)) {
                                attributeNameResource = -attributeNameResource;
                            }
                            iArr5[i8] = attributeNameResource;
                            i8 = i9;
                        }
                        i7++;
                    }
                    int[] iArrTrimStateSet = StateSet.trimStateSet(iArr5, i8);
                    float f6 = 0.0f;
                    char c2 = (f5 < 0.0f || f5 > 100.0f) ? (char) 0 : c;
                    if (f4 == 1.0f && c2 == 0) {
                        iArr = iArrTrimStateSet;
                        i2 = depth2;
                    } else {
                        int iAlpha = (int) ((Color.alpha(color) * f4) + 0.5f);
                        if (iAlpha < 0) {
                            i = 0;
                        } else {
                            i = 255;
                            if (iAlpha <= 255) {
                                i = iAlpha;
                            }
                        }
                        if (c2 != 0) {
                            zj0 zj0VarA = zj0.a(color);
                            float f7 = zj0VarA.a;
                            float f8 = zj0VarA.b;
                            nv9 nv9Var = nv9.k;
                            if (f8 < 1.0d || Math.round(f5) <= 0.0d || Math.round(f5) >= 100.0d) {
                                iArr = iArrTrimStateSet;
                                i2 = depth2;
                                iF = yd5.F(f5);
                            } else {
                                float fMin = f7 < 0.0f ? 0.0f : Math.min(360.0f, f7);
                                float fB = f8;
                                char c3 = c;
                                zj0 zj0Var = null;
                                while (true) {
                                    if (Math.abs(f6 - f8) >= 0.4f) {
                                        float f9 = 1000.0f;
                                        iArr = iArrTrimStateSet;
                                        float f10 = 0.0f;
                                        float f11 = 100.0f;
                                        float f12 = 1000.0f;
                                        zj0 zj0Var2 = null;
                                        while (true) {
                                            if (Math.abs(f10 - f11) <= 0.01f) {
                                                i2 = depth2;
                                                f = f5;
                                                break;
                                            }
                                            float fB2 = wl1.B(f11, f10, 2.0f, f10);
                                            float f13 = f11;
                                            int iD = zj0.b(fB2, fB, fMin).d(nv9.k);
                                            float fH = yd5.H(Color.red(iD));
                                            float fH2 = yd5.H(Color.green(iD));
                                            float fH3 = yd5.H(Color.blue(iD));
                                            float[] fArr = yd5.e[c];
                                            float f14 = ((fH3 * fArr[2]) + ((fH2 * fArr[c]) + (fH * fArr[0]))) / 100.0f;
                                            if (f14 <= 0.008856452f) {
                                                fCbrt = f14 * 903.2963f;
                                                i3 = iD;
                                            } else {
                                                i3 = iD;
                                                fCbrt = (((float) Math.cbrt(f14)) * 116.0f) - 16.0f;
                                            }
                                            float fAbs = Math.abs(f5 - fCbrt);
                                            if (fAbs < 0.2f) {
                                                zj0 zj0VarA2 = zj0.a(i3);
                                                f2 = fCbrt;
                                                f3 = fB2;
                                                zj0 zj0VarB = zj0.b(zj0VarA2.c, zj0VarA2.b, fMin);
                                                float f15 = zj0VarA2.d - zj0VarB.d;
                                                float f16 = zj0VarA2.e - zj0VarB.e;
                                                float f17 = zj0VarA2.f - zj0VarB.f;
                                                i2 = depth2;
                                                f = f5;
                                                float fPow = (float) (Math.pow(Math.sqrt((f17 * f17) + (f16 * f16) + (f15 * f15)), 0.63d) * 1.41d);
                                                if (fPow <= 1.0f) {
                                                    zj0Var2 = zj0VarA2;
                                                    f12 = fPow;
                                                    f9 = fAbs;
                                                }
                                            } else {
                                                f2 = fCbrt;
                                                f3 = fB2;
                                                i2 = depth2;
                                                f = f5;
                                            }
                                            if (f9 == 0.0f && f12 == 0.0f) {
                                                break;
                                            }
                                            if (f2 < f) {
                                                f11 = f13;
                                                f10 = f3;
                                            } else {
                                                f11 = f3;
                                            }
                                            depth2 = i2;
                                            f5 = f;
                                        }
                                        zj0 zj0Var3 = zj0Var2;
                                        if (c3 == 0) {
                                            if (zj0Var3 == null) {
                                                f8 = fB;
                                            } else {
                                                zj0Var = zj0Var3;
                                                f6 = fB;
                                            }
                                            fB = wl1.B(f8, f6, 2.0f, f6);
                                            iArrTrimStateSet = iArr;
                                            depth2 = i2;
                                            f5 = f;
                                        } else {
                                            if (zj0Var3 != null) {
                                                iF = zj0Var3.d(nv9Var);
                                                break;
                                            }
                                            fB = wl1.B(f8, f6, 2.0f, f6);
                                            iArrTrimStateSet = iArr;
                                            depth2 = i2;
                                            f5 = f;
                                            c3 = 0;
                                        }
                                    } else {
                                        iArr = iArrTrimStateSet;
                                        i2 = depth2;
                                        iF = zj0Var == null ? yd5.F(f5) : zj0Var.d(nv9Var);
                                    }
                                }
                            }
                            color = iF;
                        } else {
                            iArr = iArrTrimStateSet;
                            i2 = depth2;
                        }
                        color = (16777215 & color) | (i << 24);
                    }
                    int i10 = i5 + 1;
                    if (i10 > iArr3.length) {
                        int[] iArr6 = new int[i5 <= 4 ? 8 : i5 * 2];
                        System.arraycopy(iArr3, 0, iArr6, 0, i5);
                        iArr3 = iArr6;
                    }
                    iArr3[i5] = color;
                    if (i10 > iArr2.length) {
                        ?? r1 = (Object[]) Array.newInstance(iArr2.getClass().getComponentType(), i5 > 4 ? i5 * 2 : 8);
                        System.arraycopy(iArr2, 0, r1, 0, i5);
                        iArr2 = r1;
                    }
                    iArr2[i5] = iArr;
                    iArr2 = iArr2;
                    attributeSet2 = attributeSet;
                    theme2 = theme;
                    i5 = i10;
                    z = c;
                    depth2 = i2;
                    i4 = 0;
                    r0 = resources;
                }
            } else {
                r0 = resources;
                attributeSet2 = attributeSet;
                theme2 = theme;
                z = z;
                depth2 = depth2;
                i4 = 0;
            }
        }
        int[] iArr7 = new int[i5];
        int[][] iArr8 = new int[i5][];
        System.arraycopy(iArr3, 0, iArr7, 0, i5);
        System.arraycopy(iArr2, 0, iArr8, 0, i5);
        return new ColorStateList(iArr8, iArr7);
    }
}
