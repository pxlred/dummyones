package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.SparseBooleanArray;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class as0 implements f43, e43, gu5 {
    public boolean X;
    public Object Y;

    public as0(Context context, oq0 oq0Var) {
        context.getClass();
        boolean z = false;
        this.X = Build.VERSION.SDK_INT >= 34 && context.getDeviceId() != 0;
        PackageManager packageManager = context.getPackageManager();
        Integer numB = oq0Var != null ? oq0Var.b() : null;
        boolean zHasSystemFeature = packageManager.hasSystemFeature("android.hardware.camera");
        boolean zHasSystemFeature2 = packageManager.hasSystemFeature("android.hardware.camera.front");
        boolean z2 = zHasSystemFeature && (numB == null || numB.intValue() == 1);
        if (zHasSystemFeature2 && (numB == null || numB.intValue() == 0)) {
            z = true;
        }
        this.Y = new zr0(z2, z);
    }

    public static boolean f(Set set, oq0 oq0Var) {
        try {
            oq0Var.c(new LinkedHashSet(set));
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    @Override // defpackage.gu5
    public long U0(long j, long j2, int i) {
        if (!this.X) {
            return 0L;
        }
        er7 er7Var = (er7) this.Y;
        if (er7Var.a.a()) {
            return 0L;
        }
        return er7Var.i(er7Var.e(er7Var.a.e(er7Var.e(er7Var.h(j2)))));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.gu5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object Y0(long j, long j2, ek1 ek1Var) {
        sq7 sq7Var;
        long jD;
        if (ek1Var instanceof sq7) {
            sq7Var = (sq7) ek1Var;
            int i = sq7Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                sq7Var.k0 = i - Integer.MIN_VALUE;
            } else {
                sq7Var = new sq7(this, (fk1) ek1Var);
            }
        }
        Object objA = sq7Var.i0;
        int i2 = sq7Var.k0;
        if (i2 == 0) {
            x32.R(objA);
            jD = 0;
            if (this.X) {
                er7 er7Var = (er7) this.Y;
                if (!er7Var.i) {
                    sq7Var.h0 = j2;
                    sq7Var.k0 = 1;
                    objA = er7Var.a(j2, sq7Var);
                    jm1 jm1Var = jm1.X;
                    if (objA == jm1Var) {
                        return jm1Var;
                    }
                }
                jD = gp9.d(j2, jD);
            }
            return new gp9(jD);
        }
        if (i2 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j2 = sq7Var.h0;
        x32.R(objA);
        jD = ((gp9) objA).a;
        jD = gp9.d(j2, jD);
        return new gp9(jD);
    }

    public void a(int i) {
        w02.L(!this.X);
        ((SparseBooleanArray) this.Y).append(i, true);
    }

    public void b(wq2 wq2Var) {
        for (int i = 0; i < wq2Var.a.size(); i++) {
            a(wq2Var.b(i));
        }
    }

    public void c(int... iArr) {
        for (int i : iArr) {
            a(i);
        }
    }

    public wq2 d() {
        w02.L(!this.X);
        this.X = true;
        return new wq2((SparseBooleanArray) this.Y);
    }

    @Override // defpackage.f43
    public synchronized void e() {
        if (this.X) {
            ((eq) this.Y).e();
        }
    }

    public boolean g(LinkedHashSet linkedHashSet, Set set) {
        zr0 zr0Var = (zr0) this.Y;
        boolean z = zr0Var.b;
        boolean z2 = zr0Var.a;
        if (!this.X && (z2 || z)) {
            oq0 oq0Var = oq0.e;
            oq0Var.getClass();
            boolean zF = f(linkedHashSet, oq0Var);
            oq0 oq0Var2 = oq0.d;
            oq0Var2.getClass();
            boolean zF2 = f(linkedHashSet, oq0Var2);
            Set set2 = set;
            ArrayList arrayList = new ArrayList(j81.r0(set2, 10));
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                arrayList.add(((xo0) it.next()).a());
            }
            Set setX1 = i81.x1(arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : linkedHashSet) {
                if (!setX1.contains(((ep0) obj).r().i())) {
                    arrayList2.add(obj);
                }
            }
            Set setX12 = i81.x1(arrayList2);
            oq0 oq0Var3 = oq0.e;
            oq0Var3.getClass();
            boolean zF3 = f(setX12, oq0Var3);
            oq0 oq0Var4 = oq0.d;
            oq0Var4.getClass();
            boolean zF4 = f(setX12, oq0Var4);
            boolean z3 = z2 && zF && !zF3;
            boolean z4 = z && zF2 && !zF4;
            if (z3 || z4) {
                return true;
            }
        }
        return false;
    }

    public void h() {
        this.X = false;
    }

    public void i(byte b) {
        ((jd1) this.Y).B(String.valueOf(b));
    }

    @Override // defpackage.e43
    public void j() {
        if (this.X) {
            ((eq) this.Y).j();
        }
    }

    @Override // defpackage.f43
    public synchronized void k(h43 h43Var, long j) {
        if (this.X) {
            ((eq) this.Y).k(h43Var, j);
        }
    }

    @Override // defpackage.e43
    public void l(h43 h43Var) {
        if (this.X) {
            ((eq) this.Y).l(h43Var);
        }
    }

    public void m(char c) {
        jd1 jd1Var = (jd1) this.Y;
        jd1Var.l(jd1Var.Y, 1);
        char[] cArr = (char[]) jd1Var.Z;
        int i = jd1Var.Y;
        jd1Var.Y = i + 1;
        cArr[i] = c;
    }

    public void n(int i) {
        ((jd1) this.Y).B(String.valueOf(i));
    }

    public void o(long j) {
        ((jd1) this.Y).B(String.valueOf(j));
    }

    public void p(short s) {
        ((jd1) this.Y).B(String.valueOf(s));
    }

    public void q(String str) {
        byte b;
        str.getClass();
        jd1 jd1Var = (jd1) this.Y;
        jd1Var.l(jd1Var.Y, str.length() + 2);
        char[] cArr = (char[]) jd1Var.Z;
        int i = jd1Var.Y;
        int i2 = i + 1;
        cArr[i] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i2);
        int i3 = length + i2;
        int i4 = i2;
        while (i4 < i3) {
            char c = cArr[i4];
            byte[] bArr = mp8.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i5 = i4 - i2; i5 < length2; i5++) {
                    jd1Var.l(i4, 2);
                    char cCharAt = str.charAt(i5);
                    byte[] bArr2 = mp8.b;
                    if (cCharAt >= bArr2.length || (b = bArr2[cCharAt]) == 0) {
                        int i6 = i4 + 1;
                        ((char[]) jd1Var.Z)[i4] = cCharAt;
                        i4 = i6;
                    } else {
                        if (b == 1) {
                            String str2 = mp8.a[cCharAt];
                            str2.getClass();
                            jd1Var.l(i4, str2.length());
                            str2.getChars(0, str2.length(), (char[]) jd1Var.Z, i4);
                            int length3 = str2.length() + i4;
                            jd1Var.Y = length3;
                            i4 = length3;
                        } else {
                            char[] cArr2 = (char[]) jd1Var.Z;
                            cArr2[i4] = '\\';
                            cArr2[i4 + 1] = (char) b;
                            i4 += 2;
                            jd1Var.Y = i4;
                        }
                    }
                }
                jd1Var.l(i4, 1);
                ((char[]) jd1Var.Z)[i4] = '\"';
                jd1Var.Y = i4 + 1;
                return;
            }
            i4++;
        }
        cArr[i3] = '\"';
        jd1Var.Y = i3 + 1;
    }

    public String r() throws IOException {
        Reader reader = (Reader) this.Y;
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i = reader.read();
            if (i < 0) {
                return sb.toString();
            }
            char c = (char) i;
            if (c == '\"') {
                return sb.toString();
            }
            if (c != '\\') {
                sb.append(c);
            } else {
                int i2 = reader.read();
                if (i2 < 0) {
                    return sb.toString();
                }
                char c2 = (char) i2;
                if (c2 == 'b') {
                    sb.append('\b');
                } else if (c2 == 'f') {
                    sb.append('\f');
                } else if (c2 == 'n') {
                    sb.append('\n');
                } else if (c2 == 'r') {
                    sb.append('\r');
                } else if (c2 == 't') {
                    sb.append('\t');
                } else if (c2 != 'u') {
                    sb.append(c2);
                } else {
                    int i3 = 0;
                    for (int i4 = 0; i4 < 4; i4++) {
                        int i5 = reader.read();
                        int i6 = i3 * 16;
                        if (i5 < 0) {
                            i5 = 0;
                        }
                        int iDigit = Character.digit(i5, 16);
                        if (iDigit < 0) {
                            iDigit = 0;
                        }
                        i3 = i6 + iDigit;
                    }
                    sb.append((char) i3);
                }
            }
        }
    }

    public void u(mq0 mq0Var) throws yr0 {
        zr0 zr0Var = (zr0) this.Y;
        mq0Var.getClass();
        if (this.X) {
            o32.z("CameraValidator", "Virtual device with " + mq0Var.c().size() + " cameras. Skipping validation.");
            return;
        }
        o32.z("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE);
        if (zr0Var.a) {
            try {
                oq0.e.c(mq0Var.c()).getClass();
                e = null;
            } catch (RuntimeException e) {
                e = e;
                o32.f0("CameraValidator", "Camera LENS_FACING_BACK verification failed", e);
            }
        } else {
            e = null;
        }
        if (zr0Var.b) {
            try {
                oq0.d.c(mq0Var.c()).getClass();
            } catch (RuntimeException e2) {
                o32.f0("CameraValidator", "Camera LENS_FACING_FRONT verification failed", e2);
                if (e == null) {
                    e = e2;
                }
            }
        }
        if (e != null) {
            throw new yr0(mq0Var.c().size(), e);
        }
    }

    @Override // defpackage.e43
    public synchronized void y() {
        if (this.X) {
            ((eq) this.Y).y();
        }
    }

    public void s() {
    }

    public void t() {
    }

    public as0(jd1 jd1Var) {
        this.Y = jd1Var;
        this.X = true;
    }

    public as0(byte b) {
        switch (b) {
            case 3:
                this.X = true;
                this.Y = Collections.singletonList(null);
                break;
            default:
                this.Y = new SparseBooleanArray();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public as0(uf9 uf9Var, int i) {
        this.Y = uf9Var;
        this.X = i;
    }

    public /* synthetic */ as0(Object obj, boolean z) {
        this.Y = obj;
        this.X = z;
    }

    public as0(Reader reader) {
        this.Y = reader;
    }
}
