package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ig7 {
    public static final /* synthetic */ int a = 0;

    static {
        new WeakHashMap(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ac A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ad  */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16, types: [int] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(int i, Context context) {
        ?? r4;
        XmlPullParserException xmlPullParserException;
        IOException iOException;
        if (context.isRestricted()) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceA = null;
        if (string.startsWith("res/")) {
            int i2 = typedValue.assetCookie;
            l78 l78Var = fh9.b;
            Typeface typeface = (Typeface) l78Var.d(fh9.b(resources, i, string, i2));
            if (typeface != null) {
                r4 = i;
                typefaceA = typeface;
            } else {
                try {
                    r4 = ".xml";
                    try {
                        if (string.toLowerCase().endsWith(".xml")) {
                            pw2 pw2VarP = n62.P(resources.getXml(i), resources);
                            if (pw2VarP == null) {
                                try {
                                    Log.e("ResourcesCompat", "Failed to find font-family tag");
                                    r4 = i;
                                } catch (IOException e) {
                                    iOException = e;
                                    r4 = i;
                                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), iOException);
                                    if (typefaceA != null) {
                                    }
                                } catch (XmlPullParserException e2) {
                                    xmlPullParserException = e2;
                                    r4 = i;
                                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), xmlPullParserException);
                                    if (typefaceA != null) {
                                    }
                                }
                            } else {
                                int i3 = i;
                                typefaceA = fh9.a(context, pw2VarP, resources, i3, string, typedValue.assetCookie, null);
                                r4 = i3;
                            }
                        } else {
                            int i4 = i;
                            int i5 = typedValue.assetCookie;
                            try {
                                Typeface typefaceN = fh9.a.n(context, resources, i4 == true ? 1 : 0, string);
                                if (typefaceN != null) {
                                    l78Var.f(fh9.b(resources, i4 == true ? 1 : 0, string, i5), typefaceN);
                                }
                                typefaceA = typefaceN;
                                r4 = i4;
                            } catch (IOException e3) {
                                iOException = e3;
                                r4 = i4;
                                Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), iOException);
                                if (typefaceA != null) {
                                }
                            } catch (XmlPullParserException e4) {
                                xmlPullParserException = e4;
                                r4 = i4;
                                Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), xmlPullParserException);
                                if (typefaceA != null) {
                                }
                            }
                        }
                    } catch (IOException e5) {
                        e = e5;
                        iOException = e;
                        r4 = r4;
                        Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), iOException);
                        if (typefaceA != null) {
                        }
                    } catch (XmlPullParserException e6) {
                        e = e6;
                        xmlPullParserException = e;
                        r4 = r4;
                        Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), xmlPullParserException);
                        if (typefaceA != null) {
                        }
                    }
                } catch (IOException e7) {
                    e = e7;
                    r4 = i;
                } catch (XmlPullParserException e8) {
                    e = e8;
                    r4 = i;
                }
            }
        } else {
            r4 = i;
        }
        if (typefaceA != null) {
            return typefaceA;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(r4) + " could not be retrieved.");
    }
}
