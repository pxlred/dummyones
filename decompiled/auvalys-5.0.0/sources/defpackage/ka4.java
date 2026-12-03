package defpackage;

import android.content.Context;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.PowerManager;
import android.os.RemoteException;
import android.support.v4.media.MediaDescriptionCompat;
import android.text.TextUtils;
import android.view.Surface;
import android.view.WindowInsetsAnimation;
import androidx.camera.core.internal.compat.quirk.ImageCaptureFailedForSpecificCombinationQuirk;
import androidx.camera.core.internal.compat.quirk.PreviewGreenTintQuirk;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.core.db.AuvalysDatabase;
import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ka4 implements xq8, z33, sr5, et0, tb0, sj5, ds8, kc0, k23, jr8 {
    public final /* synthetic */ byte X;
    public Object Y;
    public Object Z;

    public ka4(byte b) {
        this.X = b;
        switch (b) {
            case 6:
                break;
            case 7:
                this.Y = new yq3((byte) 17);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                this.Z = new float[64];
                break;
            case 20:
                this.Y = (ImageCaptureFailedForSpecificCombinationQuirk) u12.a.b(ImageCaptureFailedForSpecificCombinationQuirk.class);
                this.Z = (PreviewGreenTintQuirk) u12.a.b(PreviewGreenTintQuirk.class);
                break;
            case 23:
                this.Z = dc9.X;
                break;
            case 24:
                this.Y = new jm8((byte) 7);
                this.Z = new l78(16);
                break;
            case 25:
                this.Z = new LinkedHashSet();
                break;
            case 27:
                this.Y = new i86();
                this.Z = new hx9();
                break;
            default:
                this.Y = new HashSet();
                break;
        }
    }

    @Override // defpackage.kc0
    public tk4 A(wc5 wc5Var) {
        tk4 tk4VarA = ((kc0) this.Y).A(wc5Var);
        if (tk4VarA == null) {
            return null;
        }
        return o3.o(tk4VarA, new xe5(this, (byte) 1));
    }

    @Override // defpackage.ds8
    public String B() {
        return (String) this.Y;
    }

    @Override // defpackage.sj5
    public Object C(ArrayList arrayList, vt8 vt8Var) {
        ej5 ej5Var = (ej5) this.Z;
        Object objV = sd0.V(vt8Var, new cj5(ej5Var, arrayList, (byte) 4), ej5Var.a, false, true);
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (objV != jm1Var) {
            objV = dj9Var;
        }
        return objV == jm1Var ? objV : dj9Var;
    }

    @Override // defpackage.sj5
    public Object D(h13 h13Var, fk1 fk1Var) {
        return mj7.T0((AuvalysDatabase) this.Y, new al0(h13Var, null, (byte) 4), fk1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:205:0x03a3, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0363 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae  */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34, types: [int] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r14v11, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r4v32, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    @Override // defpackage.jr8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void E(byte[] bArr, int i, int i2, ir8 ir8Var, ui1 ui1Var) {
        jx9 jx9VarD;
        String strTrim;
        ?? r0;
        String string;
        int i3;
        char c;
        ka4 ka4Var = this;
        i86 i86Var = (i86) ka4Var.Y;
        i86Var.L(i + i2, bArr);
        i86Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            px9.c(i86Var);
            while (!TextUtils.isEmpty(i86Var.n(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                boolean z = false;
                int i4 = -1;
                int i5 = 0;
                char c2 = 65535;
                while (true) {
                    ?? r9 = 1;
                    if (c2 == 65535) {
                        i5 = i86Var.b;
                        String strN = i86Var.n(StandardCharsets.UTF_8);
                        c2 = strN == null ? (char) 0 : "STYLE".equals(strN) ? (char) 2 : strN.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        i86Var.N(i5);
                        if (c2 == 0) {
                            x32.S(new z44(arrayList2), ir8Var, ui1Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(i86Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    qi0.n("A style block was found after the first cue.");
                                    return;
                                }
                                i86Var.n(StandardCharsets.UTF_8);
                                hx9 hx9Var = (hx9) ka4Var.Z;
                                i86 i86Var2 = hx9Var.a;
                                StringBuilder sb = hx9Var.b;
                                sb.setLength(0);
                                int i6 = i86Var.b;
                                while (!TextUtils.isEmpty(i86Var.n(StandardCharsets.UTF_8))) {
                                }
                                i86Var2.L(i86Var.b, i86Var.a);
                                i86Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    hx9.c(i86Var2);
                                    if (i86Var2.a() >= 5 && "::cue".equals(i86Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = i86Var2.b;
                                        String strB = hx9.b(i86Var2, sb);
                                        if (strB != null) {
                                            if ("{".equals(strB)) {
                                                i86Var2.N(i7);
                                                strTrim = "";
                                            } else {
                                                if ("(".equals(strB)) {
                                                    int i8 = i86Var2.b;
                                                    int i9 = i86Var2.c;
                                                    boolean z2 = z ? 1 : 0;
                                                    while (i8 < i9 && z2 == 0) {
                                                        int i10 = i8 + 1;
                                                        z2 = ((char) i86Var2.a[i8]) == ')' ? r9 : z ? 1 : 0;
                                                        i8 = i10;
                                                    }
                                                    strTrim = i86Var2.y((i8 - 1) - i86Var2.b, StandardCharsets.UTF_8).trim();
                                                } else {
                                                    strTrim = str;
                                                }
                                                if (!")".equals(hx9.b(i86Var2, sb))) {
                                                    strTrim = str;
                                                }
                                            }
                                            if (strTrim != null && "{".equals(hx9.b(i86Var2, sb))) {
                                                ix9 ix9Var = new ix9();
                                                ix9Var.a = "";
                                                ix9Var.b = "";
                                                ix9Var.c = Collections.EMPTY_SET;
                                                ix9Var.d = "";
                                                ix9Var.e = str;
                                                ix9Var.g = z;
                                                ix9Var.i = z;
                                                ix9Var.j = i4;
                                                ix9Var.k = i4;
                                                ix9Var.l = i4;
                                                ix9Var.m = i4;
                                                ix9Var.n = i4;
                                                ix9Var.p = i4;
                                                ix9Var.q = z;
                                                if (!strTrim.isEmpty()) {
                                                    int iIndexOf = strTrim.indexOf(91);
                                                    if (iIndexOf != i4) {
                                                        ?? Matcher = hx9.c.matcher(strTrim.substring(iIndexOf));
                                                        if (Matcher.matches()) {
                                                            String strGroup = Matcher.group(r9);
                                                            strGroup.getClass();
                                                            ix9Var.d = strGroup;
                                                        }
                                                        strTrim = strTrim.substring(z ? 1 : 0, iIndexOf);
                                                    }
                                                    String str2 = ao9.a;
                                                    String[] strArrSplit = strTrim.split("\\.", i4);
                                                    String str3 = strArrSplit[z ? 1 : 0];
                                                    int iIndexOf2 = str3.indexOf(35);
                                                    if (iIndexOf2 != i4) {
                                                        ix9Var.b = str3.substring(z ? 1 : 0, iIndexOf2);
                                                        ix9Var.a = str3.substring(iIndexOf2 + 1);
                                                    } else {
                                                        ix9Var.b = str3;
                                                    }
                                                    if (strArrSplit.length > r9) {
                                                        int length = strArrSplit.length;
                                                        w02.A(length <= strArrSplit.length ? r9 : z ? 1 : 0);
                                                        ix9Var.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(strArrSplit, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z ? 1 : 0;
                                                String strB2 = str;
                                                boolean z4 = r9;
                                                while (z3 == 0) {
                                                    int i11 = i86Var2.b;
                                                    strB2 = hx9.b(i86Var2, sb);
                                                    boolean z5 = (strB2 == null || "}".equals(strB2)) ? z4 : z;
                                                    if (z5 == 0) {
                                                        i86Var2.N(i11);
                                                        hx9.c(i86Var2);
                                                        String strA = hx9.a(i86Var2, sb);
                                                        if (!strA.isEmpty() && ":".equals(hx9.b(i86Var2, sb))) {
                                                            hx9.c(i86Var2);
                                                            StringBuilder sb2 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    string = sb2.toString();
                                                                } else {
                                                                    int i12 = i86Var2.b;
                                                                    String strB3 = hx9.b(i86Var2, sb);
                                                                    if (strB3 == null) {
                                                                        string = null;
                                                                    } else if ("}".equals(strB3) || ";".equals(strB3)) {
                                                                        i86Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb2.append(strB3);
                                                                    }
                                                                }
                                                            }
                                                            if (string == null || string.isEmpty()) {
                                                                r0 = 1;
                                                            } else {
                                                                int i13 = i86Var2.b;
                                                                String strB4 = hx9.b(i86Var2, sb);
                                                                if (";".equals(strB4)) {
                                                                    if ("color".equals(strA)) {
                                                                    }
                                                                    r0 = i3;
                                                                } else {
                                                                    if ("}".equals(strB4)) {
                                                                        i86Var2.N(i13);
                                                                        if ("color".equals(strA)) {
                                                                            i3 = 1;
                                                                            if ("background-color".equals(strA)) {
                                                                                ix9Var.h = y81.a(string, true);
                                                                                ix9Var.i = true;
                                                                            } else if ("ruby-position".equals(strA)) {
                                                                                if ("over".equals(string)) {
                                                                                    ix9Var.p = 1;
                                                                                } else if ("under".equals(string)) {
                                                                                    ix9Var.p = 2;
                                                                                    r0 = 1;
                                                                                }
                                                                            } else if ("text-combine-upright".equals(strA)) {
                                                                                ix9Var.q = "all".equals(string) || string.startsWith("digits");
                                                                            } else if ("text-decoration".equals(strA)) {
                                                                                if ("underline".equals(string)) {
                                                                                    i3 = 1;
                                                                                    ix9Var.k = 1;
                                                                                }
                                                                            } else if ("font-family".equals(strA)) {
                                                                                ix9Var.e = s38.d1(string);
                                                                            } else if (!"font-weight".equals(strA)) {
                                                                                i3 = 1;
                                                                                if ("font-style".equals(strA)) {
                                                                                    if ("italic".equals(string)) {
                                                                                        ix9Var.m = 1;
                                                                                    }
                                                                                } else if ("font-size".equals(strA)) {
                                                                                    ?? Matcher2 = hx9.d.matcher(s38.d1(string));
                                                                                    if (Matcher2.matches()) {
                                                                                        String strGroup2 = Matcher2.group(2);
                                                                                        strGroup2.getClass();
                                                                                        switch (strGroup2.hashCode()) {
                                                                                            case 37:
                                                                                                if (strGroup2.equals("%")) {
                                                                                                    c = 0;
                                                                                                }
                                                                                                switch (c) {
                                                                                                    case 0:
                                                                                                        r0 = 1;
                                                                                                        ix9Var.n = 3;
                                                                                                        break;
                                                                                                    case 1:
                                                                                                        r0 = 1;
                                                                                                        ix9Var.n = 2;
                                                                                                        break;
                                                                                                    case 2:
                                                                                                        r0 = 1;
                                                                                                        ix9Var.n = 1;
                                                                                                        break;
                                                                                                    default:
                                                                                                        w57.m();
                                                                                                        return;
                                                                                                }
                                                                                                String strGroup3 = Matcher2.group(r0);
                                                                                                strGroup3.getClass();
                                                                                                ix9Var.o = Float.parseFloat(strGroup3);
                                                                                                break;
                                                                                            case 3240:
                                                                                                if (strGroup2.equals("em")) {
                                                                                                    c = 1;
                                                                                                }
                                                                                                switch (c) {
                                                                                                }
                                                                                                String strGroup32 = Matcher2.group(r0);
                                                                                                strGroup32.getClass();
                                                                                                ix9Var.o = Float.parseFloat(strGroup32);
                                                                                                break;
                                                                                            case 3592:
                                                                                                if (strGroup2.equals("px")) {
                                                                                                    c = 2;
                                                                                                }
                                                                                                switch (c) {
                                                                                                }
                                                                                                String strGroup322 = Matcher2.group(r0);
                                                                                                strGroup322.getClass();
                                                                                                ix9Var.o = Float.parseFloat(strGroup322);
                                                                                                break;
                                                                                        }
                                                                                        c = 65535;
                                                                                        switch (c) {
                                                                                        }
                                                                                        String strGroup3222 = Matcher2.group(r0);
                                                                                        strGroup3222.getClass();
                                                                                        ix9Var.o = Float.parseFloat(strGroup3222);
                                                                                    } else {
                                                                                        r55.p0("WebvttCssParser", "Invalid font-size: '" + string + "'.");
                                                                                    }
                                                                                }
                                                                            } else if ("bold".equals(string)) {
                                                                                i3 = 1;
                                                                                ix9Var.l = 1;
                                                                            }
                                                                        } else {
                                                                            i3 = 1;
                                                                            ix9Var.f = y81.a(string, true);
                                                                            ix9Var.g = true;
                                                                        }
                                                                        r0 = i3;
                                                                    }
                                                                    r0 = 1;
                                                                }
                                                            }
                                                        } else {
                                                            r0 = z4;
                                                        }
                                                    }
                                                    z4 = r0;
                                                    z3 = z5;
                                                    z = false;
                                                }
                                                boolean z7 = z4;
                                                if ("}".equals(strB2)) {
                                                    arrayList3.add(ix9Var);
                                                }
                                                r9 = z7;
                                                z = false;
                                                i4 = -1;
                                                str = null;
                                            }
                                        }
                                    }
                                }
                            } else if (c2 == 3) {
                                Pattern pattern = ox9.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String strN2 = i86Var.n(charset);
                                if (strN2 == null) {
                                    jx9VarD = null;
                                } else {
                                    Pattern pattern2 = ox9.a;
                                    Matcher matcher = pattern2.matcher(strN2);
                                    if (matcher.matches()) {
                                        jx9VarD = ox9.d(null, matcher, i86Var, arrayList);
                                    } else {
                                        jx9VarD = null;
                                        String strN3 = i86Var.n(charset);
                                        if (strN3 != null) {
                                            Matcher matcher2 = pattern2.matcher(strN3);
                                            if (matcher2.matches()) {
                                                jx9VarD = ox9.d(strN2.trim(), matcher2, i86Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (jx9VarD != null) {
                                    arrayList2.add(jx9VarD);
                                }
                            }
                            ka4Var = this;
                        }
                    }
                }
            }
        } catch (m86 e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // defpackage.ds8
    public void F(cs8 cs8Var) {
        Object[] objArr = (Object[]) this.Z;
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i = 0;
        while (i < length) {
            Object obj = objArr[i];
            i++;
            if (obj == null) {
                cs8Var.h(i);
            } else if (obj instanceof byte[]) {
                cs8Var.P(i, (byte[]) obj);
            } else if (obj instanceof Float) {
                cs8Var.a0(((Number) obj).floatValue(), i);
            } else if (obj instanceof Double) {
                cs8Var.a0(((Number) obj).doubleValue(), i);
            } else if (obj instanceof Long) {
                cs8Var.g(i, ((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                cs8Var.g(i, ((Number) obj).intValue());
            } else if (obj instanceof Short) {
                cs8Var.g(i, ((Number) obj).shortValue());
            } else if (obj instanceof Byte) {
                cs8Var.g(i, ((Number) obj).byteValue());
            } else if (obj instanceof String) {
                cs8Var.n(i, (String) obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                }
                cs8Var.g(i, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
    }

    @Override // defpackage.sj5
    public Object G(ArrayList arrayList, vt8 vt8Var) {
        ej5 ej5Var = (ej5) this.Z;
        Object objV = sd0.V(vt8Var, new cj5(ej5Var, arrayList, (byte) 2), ej5Var.a, false, true);
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (objV != jm1Var) {
            objV = dj9Var;
        }
        return objV == jm1Var ? objV : dj9Var;
    }

    @Override // defpackage.kc0
    public tk4 H(byte[] bArr) {
        return o3.o(((kc0) this.Y).H(bArr), new xe5(this, (byte) 1));
    }

    @Override // defpackage.sj5
    public Object I(ArrayList arrayList, vt8 vt8Var) {
        ej5 ej5Var = (ej5) this.Z;
        Object objV = sd0.V(vt8Var, new cj5(ej5Var, arrayList, (byte) 0), ej5Var.a, false, true);
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (objV != jm1Var) {
            objV = dj9Var;
        }
        return objV == jm1Var ? objV : dj9Var;
    }

    @Override // defpackage.z33
    public h43 J(int i, int i2, int i3) {
        return ((yq3) this.Y).J(i, i2, i3);
    }

    @Override // defpackage.sj5
    public Object K(List list, vt8 vt8Var) {
        if (list.isEmpty()) {
            return ge2.X;
        }
        ej5 ej5Var = (ej5) this.Z;
        ej5Var.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM song WHERE id IN (");
        String strQ = fo0.q(list, sb, ")");
        return sd0.V(vt8Var, new z5(strQ, list, (byte) 9), ej5Var.a, true, false);
    }

    @Override // defpackage.sj5
    public Object L(String str, fk1 fk1Var) {
        return sd0.V(fk1Var, new y05(str, (byte) 6), ((ej5) this.Z).a, true, false);
    }

    @Override // defpackage.z33
    public EGLSurface M(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return k75.A(eGLContext, eGLDisplay);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0056, code lost:
    
        if (r10 == r2) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.sj5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object N(fk6 fk6Var, ArrayList arrayList, ek1 ek1Var) {
        pj7 pj7Var;
        Iterator it;
        ej5 ej5Var = (ej5) this.Z;
        if (ek1Var instanceof pj7) {
            pj7Var = (pj7) ek1Var;
            int i = pj7Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                pj7Var.l0 = i - Integer.MIN_VALUE;
            } else {
                pj7Var = new pj7(this, (fk1) ek1Var);
            }
        }
        Object objV = pj7Var.j0;
        int i2 = pj7Var.l0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        byte b = 1;
        if (i2 == 0) {
            x32.R(objV);
            pj7Var.h0 = arrayList;
            pj7Var.l0 = 1;
            objV = sd0.V(pj7Var, new ac4(ej5Var, fk6Var, (byte) 15), ej5Var.a, false, true);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it = pj7Var.i0;
                x32.R(objV);
                while (it.hasNext()) {
                    List list = (List) it.next();
                    pj7Var.h0 = null;
                    pj7Var.i0 = it;
                    pj7Var.l0 = 2;
                    Object objV2 = sd0.V(pj7Var, new bj5(ej5Var, list, b), ej5Var.a, false, true);
                    if (objV2 != jm1Var) {
                        objV2 = dj9Var;
                    }
                    if (objV2 == jm1Var) {
                        return jm1Var;
                    }
                }
                return dj9Var;
            }
            arrayList = pj7Var.h0;
            x32.R(objV);
        }
        if (((Number) objV).longValue() != -1) {
            it = i81.C0(arrayList, 500).iterator();
            while (it.hasNext()) {
            }
        }
        return dj9Var;
    }

    @Override // defpackage.tb0
    public void O() {
        i86 i86Var = (i86) this.Z;
        byte[] bArr = ao9.b;
        i86Var.L(bArr.length, bArr);
    }

    @Override // defpackage.z33
    public void P(EGLDisplay eGLDisplay) throws k43 {
        EGLContext eGLContext = (EGLContext) this.Z;
        if (eGLContext != null) {
            k75.G(eGLContext, eGLDisplay);
        }
    }

    public void Q(pb5 pb5Var, int i) {
        ca5 ca5Var = (ca5) this.Y;
        if ((ca5Var.a.getFlags() & 4) == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION", o32.v(pb5Var, MediaDescriptionCompat.CREATOR));
        bundle.putInt("android.support.v4.media.session.command.ARGUMENT_INDEX", i);
        ca5Var.a.sendCommand("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT", bundle, null);
    }

    public Object R() {
        Object objRemoveLast;
        synchronized (this.Z) {
            objRemoveLast = ((ArrayDeque) this.Y).removeLast();
        }
        return objRemoveLast;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object S(List list, ek1 ek1Var) {
        nj7 nj7Var;
        if (ek1Var instanceof nj7) {
            nj7Var = (nj7) ek1Var;
            int i = nj7Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                nj7Var.j0 = i - Integer.MIN_VALUE;
            } else {
                nj7Var = new nj7(this, (fk1) ek1Var);
            }
        }
        Object objV = nj7Var.h0;
        int i2 = nj7Var.j0;
        byte b = 10;
        if (i2 == 0) {
            x32.R(objV);
            if (list.isEmpty()) {
                return he2.X;
            }
            ej5 ej5Var = (ej5) this.Z;
            nj7Var.j0 = 1;
            ej5Var.getClass();
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT songId, state FROM download WHERE songId IN (");
            objV = sd0.V(nj7Var, new z5(fo0.q(list, sb, ")"), list, b), ej5Var.a, true, false);
            jm1 jm1Var = jm1.X;
            if (objV == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objV);
        }
        Iterable<fj5> iterable = (Iterable) objV;
        int iG0 = r65.g0(j81.r0(iterable, 10));
        if (iG0 < 16) {
            iG0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
        for (fj5 fj5Var : iterable) {
            linkedHashMap.put(fj5Var.a, fj5Var.b);
        }
        return linkedHashMap;
    }

    public l78 T() {
        MediaController.PlaybackInfo playbackInfo = ((ca5) this.Y).a.getPlaybackInfo();
        if (playbackInfo != null) {
            return new l78(playbackInfo.getPlaybackType(), ty.b(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume(), Build.VERSION.SDK_INT >= 30 ? playbackInfo.getVolumeControlId() : null);
        }
        return null;
    }

    public zg6 U() {
        ca5 ca5Var = (ca5) this.Y;
        oh3 oh3VarA = ca5Var.e.a();
        if (oh3VarA != null) {
            try {
                return oh3VarA.i();
            } catch (RemoteException | SecurityException e) {
                r55.N("MediaControllerCompat", "Dead object in getPlaybackState.", e);
            }
        }
        PlaybackState playbackState = ca5Var.a.getPlaybackState();
        if (playbackState != null) {
            return zg6.a(playbackState);
        }
        return null;
    }

    public cj4 V() {
        MediaController.TransportControls transportControls = ((ca5) this.Y).a.getTransportControls();
        return Build.VERSION.SDK_INT >= 29 ? new ea5(transportControls) : new cj4(transportControls);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object W(List list, ek1 ek1Var) {
        oj7 oj7Var;
        if (ek1Var instanceof oj7) {
            oj7Var = (oj7) ek1Var;
            int i = oj7Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                oj7Var.j0 = i - Integer.MIN_VALUE;
            } else {
                oj7Var = new oj7(this, (fk1) ek1Var);
            }
        }
        Object obj = oj7Var.h0;
        int i2 = oj7Var.j0;
        if (i2 == 0) {
            x32.R(obj);
            ej5 ej5Var = (ej5) this.Z;
            oj7Var.j0 = 1;
            Object objV = sd0.V(oj7Var, new bj5(ej5Var, list, (byte) 4), ej5Var.a, false, true);
            jm1 jm1Var = jm1.X;
            if (objV == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }

    /* JADX WARN: Path cross not found for [B:22:0x006f, B:25:0x007a], limit reached: 43 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0066 -> B:20:0x0069). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object X(ArrayList arrayList, ek1 ek1Var) {
        qj7 qj7Var;
        Iterator it;
        int i;
        Iterator it2;
        int i2;
        if (ek1Var instanceof qj7) {
            qj7Var = (qj7) ek1Var;
            int i3 = qj7Var.l0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                qj7Var.l0 = i3 - Integer.MIN_VALUE;
            } else {
                qj7Var = new qj7(this, (fk1) ek1Var);
            }
        }
        Object objV = qj7Var.j0;
        int i4 = qj7Var.l0;
        if (i4 == 0) {
            x32.R(objV);
            it = i81.C0(arrayList, 500).iterator();
            i = 0;
            if (it.hasNext()) {
            }
        } else {
            if (i4 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = qj7Var.i0;
            it = qj7Var.h0;
            x32.R(objV);
            Iterable iterable = (Iterable) objV;
            if ((iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                it2 = iterable.iterator();
                i2 = 0;
                while (it2.hasNext()) {
                    if (((Number) it2.next()).longValue() != -1 && (i2 = i2 + 1) < 0) {
                        r55.k0();
                        throw null;
                    }
                }
            } else {
                i2 = 0;
            }
            i += i2;
            if (it.hasNext()) {
                List list = (List) it.next();
                ej5 ej5Var = (ej5) this.Z;
                qj7Var.h0 = it;
                qj7Var.i0 = i;
                qj7Var.l0 = 1;
                objV = sd0.V(qj7Var, new bj5(ej5Var, list, (byte) 3), ej5Var.a, false, true);
                jm1 jm1Var = jm1.X;
                if (objV == jm1Var) {
                    return jm1Var;
                }
                Iterable iterable2 = (Iterable) objV;
                if (iterable2 instanceof Collection) {
                }
                it2 = iterable2.iterator();
                i2 = 0;
                while (it2.hasNext()) {
                }
                i += i2;
                if (it.hasNext()) {
                    return new Integer(i);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object Y(ArrayList arrayList, fk1 fk1Var) {
        rj7 rj7Var;
        Iterator it;
        if (fk1Var instanceof rj7) {
            rj7Var = (rj7) fk1Var;
            int i = rj7Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                rj7Var.k0 = i - Integer.MIN_VALUE;
            } else {
                rj7Var = new rj7(this, fk1Var);
            }
        }
        Object obj = rj7Var.i0;
        int i2 = rj7Var.k0;
        if (i2 == 0) {
            x32.R(obj);
            it = i81.C0(arrayList, 500).iterator();
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = rj7Var.h0;
            x32.R(obj);
        }
        while (it.hasNext()) {
            List list = (List) it.next();
            ej5 ej5Var = (ej5) this.Z;
            rj7Var.h0 = it;
            rj7Var.k0 = 1;
            Object objV = sd0.V(rj7Var, new bj5(ej5Var, list, (byte) 0), ej5Var.a, false, true);
            jm1 jm1Var = jm1.X;
            if (objV == jm1Var) {
                return jm1Var;
            }
        }
        return dj9.a;
    }

    public boolean Z(ve5 ve5Var, String str) {
        int i = ve5Var.b;
        Context context = (Context) this.Y;
        return i < 0 ? context.getPackageManager().checkPermission(str, ve5Var.a) == 0 : context.checkPermission(str, i, ve5Var.c) == 0;
    }

    @Override // defpackage.sj5
    public Object a(LinkedHashMap linkedHashMap, fk1 fk1Var) {
        dj9 dj9Var = dj9.a;
        n85 n85Var = hl8.a;
        if (n85Var != null) {
            du6 du6Var = zt.a;
            aj0 aj0Var = (aj0) n85Var.Y;
            aj0Var.getClass();
            aj0Var.c1(zt.a, zt.b.c(zt.c, linkedHashMap));
        }
        return dj9Var;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public void a0(java.lang.String r23, java.util.ArrayList r24) {
        /*
            Method dump skipped, instructions count: 922
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ka4.a0(java.lang.String, java.util.ArrayList):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011d A[EDGE_INSN: B:68:0x011d->B:52:0x011d BREAK  A[LOOP:1: B:38:0x00e4->B:51:0x010c], SYNTHETIC] */
    @Override // defpackage.tb0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sb0 b(en2 en2Var, long j) {
        long position = en2Var.getPosition();
        int iMin = (int) Math.min(20000L, en2Var.f() - position);
        i86 i86Var = (i86) this.Z;
        i86Var.K(iMin);
        en2Var.z(i86Var.a, 0, iMin);
        int i = -1;
        int i2 = -1;
        long j2 = -9223372036854775807L;
        while (i86Var.a() >= 4) {
            if (sq2.b(i86Var.b, i86Var.a) != 442) {
                i86Var.O(1);
            } else {
                i86Var.O(4);
                long jC = d07.c(i86Var);
                if (jC != -9223372036854775807L) {
                    long jB = ((ta9) this.Y).b(jC);
                    if (jB > j) {
                        return j2 == -9223372036854775807L ? new sb0(jB, position, -1) : new sb0(-9223372036854775807L, position + i2, 0);
                    }
                    long j3 = jB + 100000;
                    int i3 = i86Var.b;
                    if (j3 > j) {
                        return new sb0(-9223372036854775807L, position + i3, 0);
                    }
                    i2 = i3;
                    j2 = jB;
                }
                int i4 = i86Var.c;
                if (i86Var.a() < 10) {
                    i86Var.N(i4);
                } else {
                    i86Var.O(9);
                    int iA = i86Var.A() & 7;
                    if (i86Var.a() < iA) {
                        i86Var.N(i4);
                    } else {
                        i86Var.O(iA);
                        if (i86Var.a() < 4) {
                            i86Var.N(i4);
                        } else {
                            if (sq2.b(i86Var.b, i86Var.a) == 443) {
                                i86Var.O(4);
                                int iH = i86Var.H();
                                if (i86Var.a() >= iH) {
                                    i86Var.O(iH);
                                    while (true) {
                                        if (i86Var.a() >= 4) {
                                            break;
                                        }
                                        int iB = sq2.b(i86Var.b, i86Var.a);
                                        if (iB == 442 || iB == 441 || (iB >>> 8) != 1) {
                                            break;
                                        }
                                        i86Var.O(4);
                                        if (i86Var.a() < 2) {
                                            i86Var.N(i4);
                                            break;
                                        }
                                        i86Var.N(Math.min(i86Var.c, i86Var.b + i86Var.H()));
                                    }
                                } else {
                                    i86Var.N(i4);
                                }
                            } else {
                                while (true) {
                                    if (i86Var.a() >= 4) {
                                    }
                                    i86Var.N(Math.min(i86Var.c, i86Var.b + i86Var.H()));
                                }
                            }
                        }
                    }
                }
                i = i86Var.b;
            }
        }
        return j2 != -9223372036854775807L ? new sb0(j2, position + i, -2) : sb0.d;
    }

    public void b0(Bundle bundle) {
        xb5 xb5Var = (xb5) this.Y;
        qo7 qo7Var = (qo7) xb5Var.d;
        if (!xb5Var.a) {
            xb5Var.a();
        }
        if (qo7Var.g().i.compareTo(oh4.h0) >= 0) {
            df5.l("performRestore cannot be called when owner is ", qo7Var.g().i);
            return;
        }
        if (xb5Var.b) {
            qi0.p("SavedStateRegistry was already restored.");
            return;
        }
        Bundle bundleZ = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            bundleZ = t32.z("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
        }
        xb5Var.h = bundleZ;
        xb5Var.b = true;
    }

    @Override // defpackage.sr5
    public fm3 c(int i) {
        if (i == 1) {
            return (fm3) this.Y;
        }
        if (i == 2) {
            return (fm3) this.Z;
        }
        xt2 xt2Var = fm3.Y;
        return jd7.i0;
    }

    public void c0(Bundle bundle) {
        xb5 xb5Var = (xb5) this.Y;
        Bundle bundleR0 = s38.r0((g76[]) Arrays.copyOf(new g76[0], 0));
        Bundle bundle2 = (Bundle) xb5Var.h;
        if (bundle2 != null) {
            bundleR0.putAll(bundle2);
        }
        synchronized (((jm8) xb5Var.f)) {
            for (Map.Entry entry : ((LinkedHashMap) xb5Var.g).entrySet()) {
                String str = (String) entry.getKey();
                Bundle bundleA = ((po7) entry.getValue()).a();
                str.getClass();
                bundleR0.putBundle(str, bundleA);
            }
        }
        if (bundleR0.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundleR0);
    }

    @Override // defpackage.et0
    public void cancel() {
        if (((ny) this.Z).compareAndSet(1, 1)) {
            return;
        }
        ((eb) this.Y).a();
    }

    @Override // defpackage.sj5
    public Object d(fk1 fk1Var) {
        return sd0.V(fk1Var, new n15((byte) 24), ((ej5) this.Z).a, true, false);
    }

    public void d0(zg7 zg7Var, Object obj) {
        EnumMap enumMap = (EnumMap) this.Z;
        if (enumMap == null) {
            enumMap = new EnumMap(zg7.class);
            this.Z = enumMap;
        }
        enumMap.put((EnumMap) zg7Var, (zg7) obj);
    }

    @Override // defpackage.k23
    public void e(Object obj) {
        switch (this.X) {
            case 21:
                it8 it8Var = (it8) obj;
                it8Var.getClass();
                ((yx1) ((z44) this.Z).Y).c(it8Var);
                break;
            default:
                ((vi1) this.Y).accept(new c40(0, (Surface) this.Z));
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object e0(ek1 ek1Var) {
        tj7 tj7Var;
        if (ek1Var instanceof tj7) {
            tj7Var = (tj7) ek1Var;
            int i = tj7Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                tj7Var.j0 = i - Integer.MIN_VALUE;
            } else {
                tj7Var = new tj7(this, (fk1) ek1Var);
            }
        }
        Object objV = tj7Var.h0;
        int i2 = tj7Var.j0;
        if (i2 == 0) {
            x32.R(objV);
            ej5 ej5Var = (ej5) this.Z;
            tj7Var.j0 = 1;
            objV = sd0.V(tj7Var, new n15((byte) 27), ej5Var.a, true, false);
            jm1 jm1Var = jm1.X;
            if (objV == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objV);
        }
        HashSet hashSet = new HashSet();
        for (ij5 ij5Var : (Iterable) objV) {
            Set set = qj5.a;
            long j = ij5Var.a;
            String str = ij5Var.b;
            str.getClass();
            hashSet.add(j + "|" + qj5.e(str));
        }
        return hashSet;
    }

    @Override // defpackage.sj5
    public Object f(ArrayList arrayList, vt8 vt8Var) {
        if (arrayList.isEmpty()) {
            return ge2.X;
        }
        ej5 ej5Var = (ej5) this.Z;
        ej5Var.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM artist WHERE id IN (");
        op8.c(arrayList.size(), sb);
        sb.append(")");
        String string = sb.toString();
        return sd0.V(vt8Var, new ed3(string, arrayList, (byte) 2), ej5Var.a, true, false);
    }

    public void f0(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (!((HashSet) this.Y).remove(mediaCodec) || (loudnessCodecController = (LoudnessCodecController) this.Z) == null) {
            return;
        }
        loudnessCodecController.removeMediaCodec(mediaCodec);
    }

    @Override // defpackage.sj5
    public Object g(ArrayList arrayList, vt8 vt8Var) {
        ej5 ej5Var = (ej5) this.Z;
        Object objV = sd0.V(vt8Var, new cj5(ej5Var, arrayList, (byte) 3), ej5Var.a, false, true);
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (objV != jm1Var) {
            objV = dj9Var;
        }
        return objV == jm1Var ? objV : dj9Var;
    }

    public void g0(pb5 pb5Var) {
        ca5 ca5Var = (ca5) this.Y;
        if ((ca5Var.a.getFlags() & 4) == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION", o32.v(pb5Var, MediaDescriptionCompat.CREATOR));
        ca5Var.a.sendCommand("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM", bundle, null);
    }

    @Override // defpackage.sj5
    public Object h(List list, vt8 vt8Var) {
        ej5 ej5Var = (ej5) this.Z;
        Object objV = sd0.V(vt8Var, new bj5(ej5Var, list, (byte) 5), ej5Var.a, false, true);
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (objV != jm1Var) {
            objV = dj9Var;
        }
        return objV == jm1Var ? objV : dj9Var;
    }

    public void h0(int i, Bundle bundle, Messenger messenger) throws RemoteException {
        Messenger messenger2 = (Messenger) this.Y;
        if (messenger2.getBinder().isBinderAlive()) {
            Message messageObtain = Message.obtain();
            messageObtain.what = i;
            messageObtain.arg1 = 1;
            if (bundle != null) {
                messageObtain.setData(bundle);
            }
            messageObtain.replyTo = messenger;
            messenger2.send(messageObtain);
        }
    }

    @Override // defpackage.k23
    public void i(Throwable th) {
        switch (this.X) {
            case 21:
                int i = ((at8) this.Y).f;
                if (i != 2 || !(th instanceof CancellationException)) {
                    o32.f0("SurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + lo8.c(i), th);
                    break;
                } else {
                    o32.z("SurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                    break;
                }
                break;
            default:
                d6.w("Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th, th instanceof mt8);
                ((vi1) this.Y).accept(new c40(1, (Surface) this.Z));
                break;
        }
    }

    public void i0(int i) {
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) this.Z;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
            this.Z = null;
        }
        LoudnessCodecController loudnessCodecControllerCreate = LoudnessCodecController.create(i, z22.X, new qz4());
        this.Z = loudnessCodecControllerCreate;
        Iterator it = ((HashSet) this.Y).iterator();
        while (it.hasNext()) {
            if (!loudnessCodecControllerCreate.addMediaCodec((MediaCodec) it.next())) {
                it.remove();
            }
        }
    }

    @Override // defpackage.sj5
    public Object j(fk1 fk1Var) {
        return sd0.V(fk1Var, new n15((byte) 25), ((ej5) this.Z).a, true, false);
    }

    public void j0() {
        e49 e49Var;
        if (((dc9) this.Z) == dc9.X) {
            jq3.c("ToolbarRequester is not initialized.");
        }
        k49 k49Var = (k49) this.Y;
        if (k49Var == null || !k49Var.r0) {
            return;
        }
        yi8 yi8Var = k49Var.y0;
        if ((yi8Var == null || !yi8Var.d()) && (e49Var = (e49) dt1.M(k49Var, f49.b)) != null) {
            k49Var.y0 = rr5.Y(k49Var.f1(), null, lm1.h0, new dl8(k49Var, e49Var, null, (byte) 4), 1);
        }
    }

    @Override // defpackage.xq8
    public void k(wq8 wq8Var) {
        hq5 hq5Var = (hq5) this.Z;
        hq5Var.a();
        nq5 nq5Var = (nq5) wq8Var.Y;
        Object[] objArr = nq5Var.b;
        long[] jArr = nq5Var.c;
        int i = nq5Var.e;
        while (i != Integer.MAX_VALUE) {
            int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
            Object obj = objArr[i];
            Object objB = ((ia4) this.Y).b(obj);
            int iD = hq5Var.d(objB);
            int i3 = iD >= 0 ? hq5Var.c[iD] : 0;
            if (i3 == 7) {
                wq8Var.remove(obj);
            } else {
                hq5Var.g(i3 + 1, objB);
            }
            i = i2;
        }
    }

    public synchronized List k0(String str, String str2, List list, boolean z) {
        list.getClass();
        if (str == null) {
            this.Y = null;
            ((LinkedHashSet) this.Z).clear();
            return ge2.X;
        }
        if (!str.equals((String) this.Y)) {
            this.Y = str;
            ((LinkedHashSet) this.Z).clear();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((LinkedHashSet) this.Z).add(((au4) it.next()).a);
            }
            return ge2.X;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            au4 au4Var = (au4) obj;
            if (!((LinkedHashSet) this.Z).contains(au4Var.a) && (str2 == null || !tt3.o0(au4Var.c.a, str2))) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((LinkedHashSet) this.Z).add(((au4) it2.next()).a);
        }
        while (((LinkedHashSet) this.Z).size() > 200) {
            LinkedHashSet linkedHashSet = (LinkedHashSet) this.Z;
            linkedHashSet.remove(i81.I0(linkedHashSet));
        }
        return z ? arrayList : ge2.X;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.sj5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object l(List list, ek1 ek1Var) {
        uj7 uj7Var;
        if (ek1Var instanceof uj7) {
            uj7Var = (uj7) ek1Var;
            int i = uj7Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                uj7Var.j0 = i - Integer.MIN_VALUE;
            } else {
                uj7Var = new uj7(this, (fk1) ek1Var);
            }
        }
        Object objV = uj7Var.h0;
        int i2 = uj7Var.j0;
        if (i2 == 0) {
            x32.R(objV);
            if (list.isEmpty()) {
                return le2.X;
            }
            ej5 ej5Var = (ej5) this.Z;
            uj7Var.j0 = 1;
            ej5Var.getClass();
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT songId, day FROM play_removal WHERE songId IN (");
            objV = sd0.V(uj7Var, new z5(fo0.q(list, sb, ")"), list, (byte) 12), ej5Var.a, true, false);
            jm1 jm1Var = jm1.X;
            if (objV == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objV);
        }
        HashSet hashSet = new HashSet();
        for (jj5 jj5Var : (Iterable) objV) {
            hashSet.add(jj5Var.a + "@" + jj5Var.b);
        }
        return hashSet;
    }

    public synchronized void l0(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.Z) == null) {
                if (((Context) this.Y).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    r55.p0("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.Y).getSystemService("power");
                if (powerManager == null) {
                    r55.p0("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                } else {
                    PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                    this.Z = wakeLockNewWakeLock;
                    wakeLockNewWakeLock.setReferenceCounted(false);
                }
            }
        }
        PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.Z;
        if (wakeLock == null) {
            return;
        }
        if (z && z2) {
            z3 = true;
        }
        if (z3) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    @Override // defpackage.sj5
    public Object n(ArrayList arrayList, vt8 vt8Var) {
        if (arrayList.isEmpty()) {
            return ge2.X;
        }
        ej5 ej5Var = (ej5) this.Z;
        ej5Var.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM lyrics WHERE songId IN (");
        op8.c(arrayList.size(), sb);
        sb.append(")");
        String string = sb.toString();
        return sd0.V(vt8Var, new ed3(string, arrayList, (byte) 4), ej5Var.a, true, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.sj5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object o(List list, fk1 fk1Var) {
        sj7 sj7Var;
        if (fk1Var instanceof sj7) {
            sj7Var = (sj7) fk1Var;
            int i = sj7Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                sj7Var.j0 = i - Integer.MIN_VALUE;
            } else {
                sj7Var = new sj7(this, fk1Var);
            }
        }
        Object objV = sj7Var.h0;
        int i2 = sj7Var.j0;
        if (i2 == 0) {
            x32.R(objV);
            if (list.isEmpty()) {
                return le2.X;
            }
            ej5 ej5Var = (ej5) this.Z;
            sj7Var.j0 = 1;
            ej5Var.getClass();
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT songId, startedAt FROM play_event WHERE startedAt IN (");
            objV = sd0.V(sj7Var, new z5(fo0.q(list, sb, ")"), list, (byte) 11), ej5Var.a, true, false);
            jm1 jm1Var = jm1.X;
            if (objV == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objV);
        }
        HashSet hashSet = new HashSet();
        for (hj5 hj5Var : (Iterable) objV) {
            hashSet.add(hj5Var.a + "@" + hj5Var.b);
        }
        return hashSet;
    }

    @Override // defpackage.sj5
    public Object p(fk1 fk1Var) {
        n85 n85Var = hl8.a;
        if (n85Var == null) {
            return null;
        }
        du6 du6Var = zt.a;
        return zt.b((aj0) n85Var.Y);
    }

    @Override // defpackage.z33
    public EGLContext q(EGLDisplay eGLDisplay, int i, int[] iArr) throws k43 {
        EGLContext eGLContext = (EGLContext) this.Z;
        if (eGLContext != null) {
            return eGLContext;
        }
        EGLContext eGLContextQ = ((yq3) this.Y).q(eGLDisplay, i, iArr);
        this.Z = eGLContextQ;
        return eGLContextQ;
    }

    @Override // defpackage.sj5
    public Object r(ArrayList arrayList, vt8 vt8Var) {
        if (arrayList.isEmpty()) {
            return ge2.X;
        }
        ej5 ej5Var = (ej5) this.Z;
        ej5Var.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM podcast WHERE id IN (");
        op8.c(arrayList.size(), sb);
        sb.append(")");
        String string = sb.toString();
        return sd0.V(vt8Var, new ed3(string, arrayList, (byte) 5), ej5Var.a, true, false);
    }

    @Override // defpackage.sj5
    public Object s(ArrayList arrayList, vt8 vt8Var) {
        ej5 ej5Var = (ej5) this.Z;
        Object objV = sd0.V(vt8Var, new cj5(ej5Var, arrayList, (byte) 1), ej5Var.a, false, true);
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (objV != jm1Var) {
            objV = dj9Var;
        }
        return objV == jm1Var ? objV : dj9Var;
    }

    @Override // defpackage.xq8
    public boolean t(Object obj, Object obj2) {
        ia4 ia4Var = (ia4) this.Y;
        return tt3.o0(ia4Var.b(obj), ia4Var.b(obj2));
    }

    public String toString() {
        switch (this.X) {
            case 13:
                return (String) this.Y;
            case 28:
                return "Bounds{lower=" + ((lr3) this.Y) + " upper=" + ((lr3) this.Z) + "}";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.sr5
    public tr5 u(String str) {
        return new sv5();
    }

    @Override // defpackage.kc0
    public tk4 v(Uri uri) {
        return o3.o(((kc0) this.Y).v(uri), new xe5(this, (byte) 1));
    }

    @Override // defpackage.sj5
    public Object w(String str, int i, long j, long j2, vt8 vt8Var) {
        Object objV = sd0.V(vt8Var, new v5(j, i, str, j2), ((ej5) this.Z).a, false, true);
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (objV != jm1Var) {
            objV = dj9Var;
        }
        return objV == jm1Var ? objV : dj9Var;
    }

    @Override // defpackage.z33
    public EGLSurface x(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        return ((yq3) this.Y).x(eGLDisplay, obj, i, z);
    }

    @Override // defpackage.sj5
    public Object y(ArrayList arrayList, vt8 vt8Var) {
        if (arrayList.isEmpty()) {
            return ge2.X;
        }
        ej5 ej5Var = (ej5) this.Z;
        ej5Var.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM album WHERE id IN (");
        op8.c(arrayList.size(), sb);
        sb.append(")");
        String string = sb.toString();
        return sd0.V(vt8Var, new ed3(string, arrayList, (byte) 3), ej5Var.a, true, false);
    }

    @Override // defpackage.kc0
    public boolean z(String str) {
        return ((kc0) this.Y).z(str);
    }

    public /* synthetic */ ka4(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    public ka4(xb5 xb5Var) {
        this.X = (byte) 15;
        this.Y = xb5Var;
        this.Z = new ya4(xb5Var);
    }

    public ka4(eb ebVar) {
        this.X = (byte) 9;
        this.Y = ebVar;
        this.Z = new ny(0);
    }

    public ka4(String str) {
        this.X = (byte) 13;
        System.currentTimeMillis();
        this.Y = str;
        this.Z = null;
    }

    public ka4(w57 w57Var) {
        this.X = (byte) 29;
        this.Z = new Object();
        this.Y = new ArrayDeque(3);
    }

    public ka4(ci8 ci8Var, String str) {
        this.X = (byte) 19;
        ci8Var.getClass();
        str.getClass();
        this.Y = ci8Var;
        this.Z = str;
    }

    public /* synthetic */ ka4(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    public ka4(ta9 ta9Var) {
        this.X = (byte) 12;
        this.Y = ta9Var;
        this.Z = new i86();
    }

    public ka4(File file) {
        this.X = (byte) 11;
        this.Y = file;
        this.Z = o32.e(new vg6((byte) 16));
    }

    public ka4(bq bqVar) {
        this.X = (byte) 14;
        bqVar.getClass();
        AuvalysDatabase auvalysDatabaseA = bqVar.a();
        this.Y = auvalysDatabaseA;
        this.Z = auvalysDatabaseA.u();
    }

    public ka4(ia4 ia4Var) {
        this.X = (byte) 0;
        this.Y = ia4Var;
        hq5 hq5Var = jx5.a;
        this.Z = new hq5();
    }

    public ka4(Context context, wd5 wd5Var) {
        this.X = (byte) 4;
        this.Z = Collections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.Y = new da5(context, wd5Var);
        } else {
            this.Y = new ca5(context, wd5Var);
        }
    }

    public ka4(WindowInsetsAnimation.Bounds bounds) {
        this.X = (byte) 28;
        this.Y = lr3.d(bounds.getLowerBound());
        this.Z = lr3.d(bounds.getUpperBound());
    }

    public ka4(z44 z44Var, at8 at8Var) {
        this.X = (byte) 21;
        this.Z = z44Var;
        this.Y = at8Var;
    }

    public ka4(IBinder iBinder, Bundle bundle) {
        this.X = (byte) 3;
        this.Y = new Messenger(iBinder);
        this.Z = bundle;
    }
}
