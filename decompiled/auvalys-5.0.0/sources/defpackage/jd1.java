package defpackage;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.database.sqlite.SQLiteDatabase;
import android.media.metrics.LogSessionId;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jd1 implements dr9, kc0, x98, x61 {
    public final /* synthetic */ byte X;
    public int Y;
    public Object Z;

    public jd1(byte b) {
        this.X = b;
        switch (b) {
            case DictionaryEntry.READING /* 11 */:
                this.Z = new i86(8);
                break;
            default:
                this.Z = new LinkedHashMap();
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e6, code lost:
    
        if (r9.size() <= 0) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01e8, code lost:
    
        r0 = new defpackage.xd5(r9, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01ee, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01ef, code lost:
    
        if (r0 == null) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01f3, code lost:
    
        if (r20 == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01f5, code lost:
    
        r0 = new defpackage.xd5(r6, r11, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01fb, code lost:
    
        r0 = new defpackage.xd5(r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0201, code lost:
    
        if (r12 == 1) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0204, code lost:
    
        if (r12 == 2) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0206, code lost:
    
        r17 = (int[]) r0.Y;
        r18 = (float[]) r0.Z;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0214, code lost:
    
        if (r13 == 1) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0216, code lost:
    
        if (r13 == 2) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0218, code lost:
    
        r0 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0223, code lost:
    
        r0 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0226, code lost:
    
        r0 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0229, code lost:
    
        r12 = new android.graphics.LinearGradient(r22, r25, r26, r16, r17, r18, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x022d, code lost:
    
        r12 = new android.graphics.SweepGradient(r8, r10, (int[]) r0.Y, (float[]) r0.Z);
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x023f, code lost:
    
        if (r24 <= 0.0f) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0241, code lost:
    
        r1 = (int[]) r0.Y;
        r22 = (float[]) r0.Z;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x024e, code lost:
    
        if (r13 == 1) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0251, code lost:
    
        if (r13 == 2) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0253, code lost:
    
        r0 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0260, code lost:
    
        r0 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0263, code lost:
    
        r0 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0266, code lost:
    
        r12 = new android.graphics.RadialGradient(r8, r10, r24, r1, r22, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x026b, code lost:
    
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0271, code lost:
    
        return new defpackage.jd1(r12, r13, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0279, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static jd1 i(Resources resources, int i, Resources.Theme theme) throws XmlPullParserException, Resources.NotFoundException, IOException {
        int next;
        float f;
        int i2;
        float f2;
        int i3;
        TypedArray typedArrayObtainStyledAttributes;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        byte b = 0;
        Object obj = null;
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                return new jd1(obj, ca1.b(resources, xml, attributeSetAsAttributeSet, theme).getDefaultColor(), b);
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        int[] iArr = i57.e;
        TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr) : theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr, 0, 0);
        float f3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null ? typedArrayObtainAttributes.getFloat(8, 0.0f) : 0.0f;
        float f4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? typedArrayObtainAttributes.getFloat(9, 0.0f) : 0.0f;
        float f5 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? typedArrayObtainAttributes.getFloat(10, 0.0f) : 0.0f;
        float f6 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? typedArrayObtainAttributes.getFloat(11, 0.0f) : 0.0f;
        float f7 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null ? typedArrayObtainAttributes.getFloat(3, 0.0f) : 0.0f;
        float f8 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? typedArrayObtainAttributes.getFloat(4, 0.0f) : 0.0f;
        int i4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "type") != null ? typedArrayObtainAttributes.getInt(2, 0) : 0;
        int color = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? typedArrayObtainAttributes.getColor(0, 0) : 0;
        boolean z = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
        int color2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? typedArrayObtainAttributes.getColor(7, 0) : 0;
        int color3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null ? typedArrayObtainAttributes.getColor(1, 0) : 0;
        if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null) {
            f = f3;
            i2 = typedArrayObtainAttributes.getInt(6, 0);
        } else {
            f = f3;
            i2 = 0;
        }
        float f9 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? typedArrayObtainAttributes.getFloat(5, 0.0f) : 0.0f;
        typedArrayObtainAttributes.recycle();
        int depth = xml.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        float f10 = f9;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            float f11 = f4;
            if (next2 == 1) {
                f2 = f5;
                break;
            }
            int depth2 = xml.getDepth();
            f2 = f5;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                int[] iArr2 = i57.f;
                if (theme == null) {
                    typedArrayObtainStyledAttributes = resources.obtainAttributes(attributeSetAsAttributeSet, iArr2);
                    i3 = 0;
                } else {
                    i3 = 0;
                    typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr2, 0, 0);
                }
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i3);
                boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    break;
                }
                int color4 = typedArrayObtainStyledAttributes.getColor(0, 0);
                float f12 = typedArrayObtainStyledAttributes.getFloat(1, 0.0f);
                typedArrayObtainStyledAttributes.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f12));
            }
            f4 = f11;
            f5 = f2;
        }
        throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
    }

    public static void j(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = tt3.s0(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        if (str.subSequence(i, length + 1).toString().length() == 0) {
            return;
        }
        Log.w("SupportSQLite", "deleting the database file: ".concat(str));
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception e) {
            Log.w("SupportSQLite", "delete failed: ", e);
        }
    }

    @Override // defpackage.kc0
    public tk4 A(wc5 wc5Var) {
        tk4 tk4VarA = ((kc0) this.Z).A(wc5Var);
        if (tk4VarA == null) {
            return null;
        }
        return o3.o(tk4VarA, new xe5(this, (byte) 2));
    }

    public void B(String str) {
        str.getClass();
        int length = str.length();
        if (length == 0) {
            return;
        }
        l(this.Y, length);
        str.getChars(0, str.length(), (char[]) this.Z, this.Y);
        this.Y += length;
    }

    @Override // defpackage.x61
    public y61 G(jx2 jx2Var, LogSessionId logSessionId) {
        uv1 uv1Var = (uv1) this.Z;
        float f = jx2Var.z;
        float f2 = this.Y;
        if (f != f2) {
            ix2 ix2VarA = jx2Var.a();
            ix2VarA.y = f2;
            jx2Var = new jx2(ix2VarA);
        }
        return uv1Var.G(jx2Var, logSessionId);
    }

    @Override // defpackage.kc0
    public tk4 H(byte[] bArr) {
        return o3.o(((kc0) this.Z).H(bArr), new xe5(this, (byte) 2));
    }

    @Override // defpackage.dr9
    public void a(vq9 vq9Var) {
        lp5 lp5Var = (lp5) this.Z;
        lp5Var.f.execute(new vl5((Object) lp5Var, (Object) vq9Var, (byte) 1));
    }

    public void b(float f) {
        int i = this.Y;
        float[] fArrCopyOf = (float[]) this.Z;
        if (i == fArrCopyOf.length) {
            fArrCopyOf = Arrays.copyOf(fArrCopyOf, fArrCopyOf.length * 2);
            this.Z = fArrCopyOf;
        }
        int i2 = this.Y;
        this.Y = i2 + 1;
        fArrCopyOf[i2] = f;
    }

    @Override // defpackage.x61
    public y61 d(jx2 jx2Var, LogSessionId logSessionId) {
        return ((uv1) this.Z).d(jx2Var, logSessionId);
    }

    @Override // defpackage.x61
    public boolean f() {
        return ((uv1) this.Z).f();
    }

    public void g() {
        int i = this.Y;
        this.Y = i + 1;
        if (i >= 10) {
            this.Y = 0;
            Iterator it = ((LinkedHashMap) this.Z).values().iterator();
            while (it.hasNext()) {
                ArrayList arrayList = (ArrayList) it.next();
                if (arrayList.size() <= 1) {
                    x77 x77Var = (x77) i81.L0(arrayList);
                    if ((x77Var != null ? (ti3) x77Var.a.get() : null) == null) {
                        it.remove();
                    }
                } else {
                    int size = arrayList.size();
                    int i2 = 0;
                    for (int i3 = 0; i3 < size; i3++) {
                        int i4 = i3 - i2;
                        if (((x77) arrayList.get(i4)).a.get() == null) {
                            arrayList.remove(i4);
                            i2++;
                        }
                    }
                    if (arrayList.isEmpty()) {
                        it.remove();
                    }
                }
            }
        }
    }

    public void k(int i) {
        int i2 = this.Y + i;
        byte[] bArr = (byte[]) this.Z;
        if (i2 <= bArr.length) {
            return;
        }
        int iMax = Math.max(bArr.length * 2, 16);
        while (iMax < this.Y + i) {
            iMax *= 2;
        }
        this.Z = Arrays.copyOf((byte[]) this.Z, iMax);
    }

    public void l(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = (char[]) this.Z;
        if (cArr.length <= i3) {
            int i4 = i * 2;
            if (i3 < i4) {
                i3 = i4;
            }
            this.Z = Arrays.copyOf(cArr, i3);
        }
    }

    public boolean m() {
        return this.Y < ((ArrayList) this.Z).size();
    }

    public void n(int i, yx yxVar) {
        while (true) {
            int i2 = i >> 1;
            if (i2 == 0) {
                break;
            }
            yx yxVar2 = ((yx[]) this.Z)[i2];
            yxVar2.getClass();
            if (tt3.t0(0L, yxVar.g - yxVar2.g) <= 0) {
                break;
            }
            yxVar2.f = i;
            ((yx[]) this.Z)[i] = yxVar2;
            i = i2;
        }
        ((yx[]) this.Z)[i] = yxVar;
        yxVar.f = i;
    }

    public void o(int i) {
        k(4);
        p(this.Y, i);
        this.Y += 4;
    }

    public void p(int i, int i2) {
        byte[] bArr = (byte[]) this.Z;
        bArr[i] = (byte) i2;
        bArr[i + 1] = (byte) (i2 >>> 8);
        bArr[i + 2] = (byte) (i2 >>> 16);
        bArr[i + 3] = (byte) (i2 >>> 24);
    }

    public void r(bz2 bz2Var, int i, int i2) {
        ((ro2) this.Z).q(new as8(bz2Var), i, i2);
    }

    public long s(aw1 aw1Var) {
        i86 i86Var = (i86) this.Z;
        int i = 0;
        aw1Var.l(i86Var.a, 0, 1, false);
        int i2 = i86Var.a[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        aw1Var.l(i86Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (i86Var.a[i] & 255) + (i5 << 8);
        }
        this.Y = i4 + 1 + this.Y;
        return i5;
    }

    public void t() {
        nw0 nw0Var = nw0.c;
        char[] cArr = (char[]) this.Z;
        nw0Var.getClass();
        cArr.getClass();
        synchronized (nw0Var) {
            int i = nw0Var.b;
            if (cArr.length + i < pt.a) {
                nw0Var.b = i + cArr.length;
                nw0Var.a.addLast(cArr);
            }
        }
    }

    public String toString() {
        switch (this.X) {
            case 2:
                return new String((char[]) this.Z, 0, this.Y);
            case 13:
                bm3 bm3Var = (bm3) this.Z;
                int i = bm3Var.Y;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    arrayList.add(ao9.X(bm3Var.b(i2)));
                }
                return "UnsupportedBrands{major=" + ao9.X(this.Y) + ", compatible=" + arrayList + "}";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.dr9
    public void u() {
        lp5 lp5Var = (lp5) this.Z;
        int i = this.Y;
        zy1 zy1Var = lp5Var.p;
        zy1Var.getClass();
        synchronized (zy1Var) {
            try {
                w02.L(ao9.j(zy1Var.f, i));
                boolean z = false;
                w02.L(zy1Var.o != -1);
                ((yy1) zy1Var.f.get(i)).b = true;
                int i2 = 0;
                while (true) {
                    if (i2 >= zy1Var.f.size()) {
                        z = true;
                        break;
                    } else if (!((yy1) zy1Var.f.valueAt(i2)).b) {
                        break;
                    } else {
                        i2++;
                    }
                }
                zy1Var.g = z;
                if (((yy1) zy1Var.f.get(zy1Var.o)).a.isEmpty()) {
                    if (i == zy1Var.o) {
                        zy1Var.c();
                    }
                    if (z) {
                        zy1Var.a.u();
                        return;
                    }
                }
                if (i != zy1Var.o && ((yy1) zy1Var.f.get(i)).a.size() == 1) {
                    zy1Var.e.f(new uy1(zy1Var, (byte) 2), true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.kc0
    public tk4 v(Uri uri) {
        return o3.o(((kc0) this.Z).v(uri), new xe5(this, (byte) 2));
    }

    public void w(yx yxVar) {
        yx yxVar2;
        int i = yxVar.f;
        if (i == -1) {
            qi0.n("Failed requirement.");
            return;
        }
        int i2 = this.Y;
        yx yxVar3 = ((yx[]) this.Z)[i2];
        yxVar3.getClass();
        yxVar.f = -1;
        ((yx[]) this.Z)[i2] = null;
        this.Y = i2 - 1;
        if (yxVar == yxVar3) {
            return;
        }
        int iT0 = tt3.t0(0L, yxVar3.g - yxVar.g);
        if (iT0 == 0) {
            ((yx[]) this.Z)[i] = yxVar3;
            yxVar3.f = i;
            return;
        }
        if (iT0 >= 0) {
            n(i, yxVar3);
            return;
        }
        while (true) {
            int i3 = i << 1;
            int i4 = i3 + 1;
            int i5 = this.Y;
            if (i4 > i5) {
                if (i3 > i5) {
                    break;
                }
                yxVar2 = ((yx[]) this.Z)[i3];
                yxVar2.getClass();
            } else {
                yxVar2 = ((yx[]) this.Z)[i3];
                yxVar2.getClass();
                yx yxVar4 = ((yx[]) this.Z)[i4];
                yxVar4.getClass();
                if (tt3.t0(0L, yxVar4.g - yxVar2.g) >= 0) {
                    yxVar2 = yxVar4;
                }
            }
            if (tt3.t0(0L, yxVar2.g - yxVar3.g) <= 0) {
                break;
            }
            int i6 = yxVar2.f;
            yxVar2.f = i;
            ((yx[]) this.Z)[i] = yxVar2;
            i = i6;
        }
        ((yx[]) this.Z)[i] = yxVar3;
        yxVar3.f = i;
    }

    @Override // defpackage.x61
    public boolean x() {
        return ((uv1) this.Z).x();
    }

    public void y(lg5 lg5Var, ti3 ti3Var, Map map, long j) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.Z;
        Object arrayList = linkedHashMap.get(lg5Var);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(lg5Var, arrayList);
        }
        ArrayList arrayList2 = (ArrayList) arrayList;
        x77 x77Var = new x77(new WeakReference(ti3Var), map, j);
        if (!arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                x77 x77Var2 = (x77) arrayList2.get(i);
                if (j < x77Var2.c) {
                    i++;
                } else if (x77Var2.a.get() == ti3Var) {
                    arrayList2.set(i, x77Var);
                } else {
                    arrayList2.add(i, x77Var);
                }
            }
        } else {
            arrayList2.add(x77Var);
        }
        g();
    }

    @Override // defpackage.kc0
    public boolean z(String str) {
        return ((kc0) this.Z).z(str);
    }

    public /* synthetic */ jd1(Object obj, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = i;
    }

    public jd1(int i, int[] iArr) {
        bm3 bm3Var;
        this.X = (byte) 13;
        this.Y = i;
        if (iArr != null) {
            bm3 bm3Var2 = bm3.Z;
            bm3Var = iArr.length == 0 ? bm3.Z : new bm3(Arrays.copyOf(iArr, iArr.length));
        } else {
            bm3Var = bm3.Z;
        }
        this.Z = bm3Var;
    }

    public /* synthetic */ jd1(byte b, boolean z) {
        this.X = b;
    }

    public jd1(rp0 rp0Var) {
        this.X = (byte) 12;
        this.Z = rp0Var;
        this.Y = Math.max(4, Runtime.getRuntime().availableProcessors() - 2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public jd1(ro2 ro2Var, int i) {
        this(i, (byte) 8);
        this.X = (byte) 8;
        this.Z = ro2Var;
    }

    public jd1(int i, byte b) {
        this.X = b;
        switch (b) {
            case 8:
                this.Y = i;
                break;
            default:
                this.Z = new float[i];
                break;
        }
    }

    public jd1(ArrayList arrayList) {
        this.X = (byte) 9;
        this.Z = arrayList;
    }

    public jd1(boolean z, boolean z2, boolean z3) {
        this.X = (byte) 4;
        this.Y = (z || z2 || z3) ? 1 : 0;
    }
}
