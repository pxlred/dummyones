package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dx implements ho2 {
    public final /* synthetic */ byte a;
    public final el9 b;
    public final j26 c;

    public /* synthetic */ dx(el9 el9Var, j26 j26Var, byte b) {
        this.a = b;
        this.b = el9Var;
        this.c = j26Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x05cf  */
    @Override // defpackage.ho2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(we2 we2Var) throws XmlPullParserException, Resources.NotFoundException, IOException {
        String mimeTypeFromExtension;
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        List listO;
        int size;
        Bundle bundle;
        int i;
        int i2;
        int i3;
        boolean z;
        Object obj;
        int[] iArr;
        int i4;
        Integer numO;
        String mimeTypeFromExtension2;
        Drawable drawable;
        gg7 gg7Var;
        char c = 6;
        String mimeTypeFromExtension3 = null;
        switch (this.a) {
            case 0:
                String strQ0 = i81.Q0(i81.F0(ym8.o(this.b), 1), "/", null, null, null, 62);
                j26 j26Var = this.c;
                ge8 ge8Var = new ge8(new a77(kz7.C0(j26Var.a.getAssets().open(strQ0))), j26Var.f, new bx(strQ0));
                if (rp8.e0(strQ0)) {
                    mimeTypeFromExtension = null;
                } else {
                    String strY0 = rp8.y0(rp8.y0(strQ0, '#'), '?');
                    String strV0 = rp8.v0('.', rp8.v0('/', strY0, strY0), "");
                    if (!rp8.e0(strV0)) {
                        String lowerCase = strV0.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        mimeTypeFromExtension = (String) uj5.a.get(lowerCase);
                        if (mimeTypeFromExtension == null) {
                            mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
                        }
                    }
                }
                return new ee8(ge8Var, mimeTypeFromExtension, zr1.Z);
            case 1:
                el9 el9Var = this.b;
                Uri uri = Uri.parse(el9Var.a);
                j26 j26Var2 = this.c;
                ContentResolver contentResolver = j26Var2.a.getContentResolver();
                String str = el9Var.d;
                if (tt3.o0(str, "com.android.contacts") && tt3.o0(i81.S0(ym8.o(el9Var)), "display_photo")) {
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
                    if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                        k91.e("Unable to find a contact photo associated with '", uri, "'.");
                        return null;
                    }
                    return new ee8(new ge8(new a77(kz7.C0(assetFileDescriptorOpenAssetFileDescriptor.createInputStream())), j26Var2.f, new ej1(assetFileDescriptorOpenAssetFileDescriptor)), contentResolver.getType(uri), zr1.Z);
                }
                if (Build.VERSION.SDK_INT < 29 || !tt3.o0(str, "media") || (size = (listO = ym8.o(el9Var)).size()) < 3 || !tt3.o0(listO.get(size - 3), "audio") || !tt3.o0(listO.get(size - 2), "albums")) {
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
                    if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                        k91.e("Unable to open '", uri, "'.");
                        return null;
                    }
                    return new ee8(new ge8(new a77(kz7.C0(assetFileDescriptorOpenAssetFileDescriptor.createInputStream())), j26Var2.f, new ej1(assetFileDescriptorOpenAssetFileDescriptor)), contentResolver.getType(uri), zr1.Z);
                }
                e68 e68Var = j26Var2.b;
                v22 v22Var = e68Var.a;
                t22 t22Var = v22Var instanceof t22 ? (t22) v22Var : null;
                if (t22Var != null) {
                    int i5 = t22Var.a;
                    v22 v22Var2 = e68Var.b;
                    t22 t22Var2 = v22Var2 instanceof t22 ? (t22) v22Var2 : null;
                    if (t22Var2 != null) {
                        int i6 = t22Var2.a;
                        bundle = new Bundle(1);
                        bundle.putParcelable("android.content.extra.SIZE", new Point(i5, i6));
                    }
                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFile(uri, "image/*", bundle, null);
                    if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                        k91.e("Unable to find a music thumbnail associated with '", uri, "'.");
                        return null;
                    }
                    return new ee8(new ge8(new a77(kz7.C0(assetFileDescriptorOpenAssetFileDescriptor.createInputStream())), j26Var2.f, new ej1(assetFileDescriptorOpenAssetFileDescriptor)), contentResolver.getType(uri), zr1.Z);
                }
                bundle = null;
                assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFile(uri, "image/*", bundle, null);
                if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                }
                return new ee8(new ge8(new a77(kz7.C0(assetFileDescriptorOpenAssetFileDescriptor.createInputStream())), j26Var2.f, new ej1(assetFileDescriptorOpenAssetFileDescriptor)), contentResolver.getType(uri), zr1.Z);
            case 2:
                el9 el9Var2 = this.b;
                String str2 = el9Var2.a;
                int iC0 = rp8.c0(str2, ";base64,", 0, false, 6);
                if (iC0 == -1) {
                    df5.l("invalid data uri: ", el9Var2);
                    return null;
                }
                int iB0 = rp8.b0(str2, ':', 0, 6);
                if (iB0 == -1) {
                    df5.l("invalid data uri: ", el9Var2);
                    return null;
                }
                String strSubstring = str2.substring(iB0 + 1, iC0);
                o90 o90Var = q90.c;
                int i7 = iC0 + 8;
                int length = str2.length();
                o90Var.getClass();
                boolean z2 = o90Var.b;
                l6a.o(i7, length, str2.length());
                byte[] bytes = str2.substring(i7, length).getBytes(cx0.c);
                bytes.getClass();
                int length2 = bytes.length;
                l6a.o(0, length2, bytes.length);
                int i8 = -2;
                if (length2 == 0) {
                    i2 = 0;
                } else {
                    if (length2 == 1) {
                        qi0.n(u06.k(length2, "Input should have at least 2 symbols for Base64 decoding, startIndex: 0, endIndex: "));
                        return null;
                    }
                    if (z2) {
                        i = length2;
                        int i9 = 0;
                        while (true) {
                            char c2 = c;
                            if (i9 < length2) {
                                int i10 = r90.a[bytes[i9] & 255];
                                if (i10 < 0) {
                                    if (i10 == -2) {
                                        i -= length2 - i9;
                                    } else {
                                        i--;
                                    }
                                }
                                i9++;
                                c = c2;
                            }
                        }
                    } else if (bytes[length2 - 1] == 61) {
                        i = length2 - 1;
                        if (bytes[length2 - 2] == 61) {
                            i = length2 - 2;
                        }
                    } else {
                        i = length2;
                    }
                    i2 = (int) ((i * 6) / 8);
                }
                byte[] bArr = new byte[i2];
                int[] iArr2 = o90Var.a ? r90.b : r90.a;
                int i11 = -8;
                int i12 = 8;
                int i13 = -8;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                while (true) {
                    if (i15 < length2) {
                        if (i13 != i11 || (i4 = i15 + 3) >= length2) {
                            iArr = iArr2;
                        } else {
                            iArr = iArr2;
                            int i17 = i15 + 4;
                            int i18 = (iArr[bytes[i15 + 2] & 255] << 6) | (iArr2[bytes[i15] & 255] << 18) | (iArr2[bytes[i15 + 1] & 255] << 12) | iArr[bytes[i4] & 255];
                            if (i18 >= 0) {
                                bArr[i14] = (byte) (i18 >> 16);
                                int i19 = i14 + 2;
                                bArr[i14 + 1] = (byte) (i18 >> 8);
                                i14 += 3;
                                bArr[i19] = (byte) i18;
                                iArr2 = iArr;
                                i15 = i17;
                            }
                            i11 = -8;
                            i8 = -2;
                        }
                        int i20 = bytes[i15] & 255;
                        int i21 = iArr[i20];
                        if (i21 >= 0) {
                            i15++;
                            i16 = (i16 << 6) | i21;
                            int i22 = i13 + 6;
                            if (i22 >= 0) {
                                bArr[i14] = (byte) (i16 >>> i22);
                                i16 &= (1 << i22) - 1;
                                i13 -= 2;
                                i14++;
                            } else {
                                i13 = i22;
                            }
                            iArr2 = iArr;
                            i11 = -8;
                            i8 = -2;
                            i12 = 8;
                        } else if (i21 == -2) {
                            if (i13 == -8) {
                                qi0.n(u06.k(i15, "Redundant pad character at index "));
                            } else if (i13 == -6) {
                                i15++;
                                z = true;
                                i3 = -2;
                            } else if (i13 != -4) {
                                if (i13 != -2) {
                                    qi0.p("Unreachable");
                                }
                                i15++;
                                z = true;
                                i3 = -2;
                            } else {
                                int i23 = i15 + 1;
                                if (z2) {
                                    while (i23 < length2) {
                                        if (r90.a[bytes[i23] & 255] == -1) {
                                            i23++;
                                        }
                                    }
                                }
                                if (i23 == length2 || bytes[i23] != 61) {
                                    qi0.n(u06.k(i23, "Missing one pad character at index "));
                                } else {
                                    i15 = i23 + 1;
                                    z = true;
                                    i3 = -2;
                                }
                            }
                        } else {
                            if (!z2) {
                                char c3 = (char) i20;
                                y76.q(i12);
                                String string = Integer.toString(i20, i12);
                                string.getClass();
                                throw new IllegalArgumentException("Invalid symbol '" + c3 + "'(" + string + ") at index " + i15);
                            }
                            i15++;
                            iArr2 = iArr;
                            i11 = -8;
                            i8 = -2;
                        }
                    } else {
                        i3 = i8;
                        z = false;
                    }
                }
                if (i13 == i3) {
                    obj = null;
                    qi0.n("The last unit of input does not have enough bits");
                } else {
                    if (i13 != -8 && !z) {
                        qi0.n("The padding option is set to PRESENT, but the input is not properly padded");
                        return null;
                    }
                    if (i16 == 0) {
                        if (z2) {
                            while (i15 < length2) {
                                if (r90.a[bytes[i15] & 255] == -1) {
                                    i15++;
                                }
                            }
                        }
                        if (i15 < length2) {
                            obj = null;
                            int i24 = bytes[i15] & 255;
                            StringBuilder sb = new StringBuilder("Symbol '");
                            sb.append((char) i24);
                            sb.append("'(");
                            y76.q(8);
                            String string2 = Integer.toString(i24, 8);
                            string2.getClass();
                            sb.append(string2);
                            sb.append(") at index ");
                            qi0.n(u06.p(sb, i15 - 1, " is prohibited after the pad character"));
                        } else {
                            if (i14 == i2) {
                                tf0 tf0Var = new tf0();
                                tf0Var.g0(i2, bArr);
                                return new ee8(new ge8(tf0Var, this.c.f, null), strSubstring, zr1.Y);
                            }
                            obj = null;
                            qi0.p("Check failed.");
                        }
                    } else {
                        obj = null;
                        qi0.n("The pad bits must be zeros");
                    }
                }
                return obj;
            case 3:
                String str3 = v86.Y;
                String strN = ym8.n(this.b);
                if (strN == null) {
                    qi0.p("filePath == null");
                    return null;
                }
                v86 v86VarX = r24.x(strN);
                qo2 qo2VarQ = o42.q(v86VarX, this.c.f, null, null, 28);
                String strV02 = rp8.v0('.', v86VarX.b(), "");
                if (!rp8.e0(strV02)) {
                    String lowerCase2 = strV02.toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                    mimeTypeFromExtension3 = (String) uj5.a.get(lowerCase2);
                    if (mimeTypeFromExtension3 == null) {
                        mimeTypeFromExtension3 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase2);
                    }
                }
                return new ee8(qo2VarQ, mimeTypeFromExtension3, zr1.Z);
            case 4:
                el9 el9Var3 = this.b;
                String str4 = el9Var3.e;
                if (str4 == null) {
                    str4 = "";
                }
                int iB02 = rp8.b0(str4, '!', 0, 6);
                if (iB02 == -1) {
                    df5.l("Invalid jar:file URI: ", el9Var3);
                    return null;
                }
                String str5 = v86.Y;
                v86 v86VarX2 = r24.x(str4.substring(0, iB02));
                v86 v86VarX3 = r24.x(str4.substring(iB02 + 1, str4.length()));
                ap2 ap2Var = this.c.f;
                ap2Var.getClass();
                qo2 qo2VarQ2 = o42.q(v86VarX3, kl8.s(v86VarX2, ap2Var, new x4a((byte) 11)), null, null, 28);
                String strV03 = rp8.v0('.', v86VarX3.b(), "");
                if (!rp8.e0(strV03)) {
                    String lowerCase3 = strV03.toLowerCase(Locale.ROOT);
                    lowerCase3.getClass();
                    mimeTypeFromExtension3 = (String) uj5.a.get(lowerCase3);
                    if (mimeTypeFromExtension3 == null) {
                        mimeTypeFromExtension3 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase3);
                    }
                }
                return new ee8(qo2VarQ2, mimeTypeFromExtension3, zr1.Z);
            default:
                String str6 = this.b.d;
                if (str6 != null) {
                    if (rp8.e0(str6)) {
                        str6 = null;
                    }
                    if (str6 != null) {
                        String str7 = (String) i81.S0(ym8.o(this.b));
                        if (str7 == null || (numO = zp8.O(10, str7)) == null) {
                            df5.t("Invalid android.resource URI: ", this.b);
                            return null;
                        }
                        int iIntValue = numO.intValue();
                        Context context = this.c.a;
                        Resources resources = str6.equals(context.getPackageName()) ? context.getResources() : context.getPackageManager().getResourcesForApplication(str6);
                        TypedValue typedValue = new TypedValue();
                        resources.getValue(iIntValue, typedValue, true);
                        String string3 = typedValue.string.toString();
                        if (rp8.e0(string3)) {
                            mimeTypeFromExtension2 = null;
                        } else {
                            String strY02 = rp8.y0(rp8.y0(string3, '#'), '?');
                            String strV04 = rp8.v0('.', rp8.v0('/', strY02, strY02), "");
                            if (!rp8.e0(strV04)) {
                                String lowerCase4 = strV04.toLowerCase(Locale.ROOT);
                                lowerCase4.getClass();
                                mimeTypeFromExtension2 = (String) uj5.a.get(lowerCase4);
                                if (mimeTypeFromExtension2 == null) {
                                    mimeTypeFromExtension2 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase4);
                                }
                            }
                        }
                        if (!tt3.o0(mimeTypeFromExtension2, "text/xml")) {
                            return new ee8(new ge8(new a77(kz7.C0(resources.openRawResource(iIntValue, new TypedValue()))), this.c.f, new hg7(str6, iIntValue)), mimeTypeFromExtension2, zr1.Z);
                        }
                        if (str6.equals(context.getPackageName())) {
                            gg7 gg7Var2 = gg7.d;
                            synchronized (gg7.class) {
                                gg7Var = gg7.d;
                                if (gg7Var == null) {
                                    gg7Var = new gg7();
                                    gg7.d = gg7Var;
                                }
                            }
                            drawable = gg7Var.b(iIntValue, context);
                            if (drawable == null) {
                                w57.d(u06.k(iIntValue, "Invalid resource ID: "));
                                return null;
                            }
                        } else {
                            XmlResourceParser xml = resources.getXml(iIntValue);
                            int next = xml.next();
                            while (next != 2 && next != 1) {
                                next = xml.next();
                            }
                            if (next != 2) {
                                throw new XmlPullParserException("No start tag found.");
                            }
                            Resources.Theme theme = context.getTheme();
                            int i25 = ig7.a;
                            drawable = resources.getDrawable(iIntValue, theme);
                            if (drawable == null) {
                                w57.d(u06.k(iIntValue, "Invalid resource ID: "));
                                return null;
                            }
                        }
                        Drawable bitmapDrawable = drawable;
                        Bitmap.Config[] configArr = fo9.a;
                        boolean z3 = bitmapDrawable instanceof VectorDrawable;
                        if (z3) {
                            Bitmap.Config configB = bl3.b(this.c);
                            j26 j26Var3 = this.c;
                            bitmapDrawable = new BitmapDrawable(context.getResources(), w22.q(bitmapDrawable, configB, j26Var3.b, j26Var3.c, (e68) y12.X(j26Var3, al3.b), this.c.d == nt6.Y));
                        }
                        return new yj3(q42.l(bitmapDrawable), z3, zr1.Z);
                    }
                }
                df5.t("Invalid android.resource URI: ", this.b);
                return null;
        }
    }
}
