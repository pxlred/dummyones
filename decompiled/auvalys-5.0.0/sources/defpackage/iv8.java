package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class iv8 {
    public final bq a;
    public final im1 b;
    public final sj8 c;
    public final sj8 d;
    public volatile Socket e;
    public yi8 f;

    public iv8(bq bqVar, im1 im1Var) {
        bqVar.getClass();
        im1Var.getClass();
        this.a = bqVar;
        this.b = im1Var;
        sj8 sj8VarK = k75.k(ov8.a);
        this.c = sj8VarK;
        this.d = sj8VarK;
    }

    public static Object b(f13 f13Var, fk1 fk1Var) {
        px1 px1Var = w32.a;
        return rr5.x0(mw1.Z, new hr((Object) f13Var, (ek1) null, (byte) 18), fk1Var);
    }

    public static ou8 c(ia6 ia6Var) {
        String str = ia6Var.a;
        ArrayList arrayListJ0 = rt.J0(new String[]{str, ia6Var.b});
        if (!arrayListJ0.isEmpty()) {
            int size = arrayListJ0.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListJ0.get(i);
                i++;
                if (rp8.R((String) obj, "version", true)) {
                    return new ou8(pu8.h0, null);
                }
            }
        }
        return new ou8(pu8.i0, str != null ? rp8.A0(200, str) : null);
    }

    public static final void f(iv8 iv8Var, ad7 ad7Var, rv8 rv8Var) {
        iv8Var.c.n(null, new pv8(rv8Var, (String) ad7Var.X));
    }

    public final void a() {
        Socket socket = this.e;
        if (socket == null) {
            return;
        }
        this.e = null;
        ck1 ck1Var = this.a.b;
        px1 px1Var = w32.a;
        rr5.Y(ck1Var, mw1.Z, null, new nj8((Object) socket, (ek1) null, (byte) 4), 2);
    }

    public final void d() {
        yi8 yi8Var = this.f;
        if (yi8Var == null || !yi8Var.d()) {
            this.c.n(null, ov8.a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:169:0x034d, code lost:
    
        if (defpackage.rr5.x0(r9, r0, r11) == r12) goto L217;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x00fb: MOVE (r3 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:252), block:B:64:0x00f7 */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x0100: MOVE (r3 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:257), block:B:65:0x00fe */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x0105: MOVE (r3 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:262), block:B:66:0x0103 */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x010a: MOVE (r3 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:267), block:B:67:0x0108 */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x010f: MOVE (r3 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:272), block:B:68:0x010d */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x0115: MOVE (r3 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:278), block:B:70:0x0113 */
    /* JADX WARN: Removed duplicated region for block: B:102:0x019f A[Catch: all -> 0x004a, CancellationException -> 0x006a, Exception -> 0x0131, IOException -> 0x0139, bv8 -> 0x013e, SocketTimeoutException -> 0x0143, fa6 -> 0x0148, ou8 -> 0x014d, TRY_ENTER, TRY_LEAVE, TryCatch #18 {CancellationException -> 0x006a, blocks: (B:14:0x0043, B:30:0x0073, B:163:0x02bc, B:165:0x02c8, B:168:0x033a, B:195:0x0388, B:197:0x038c, B:200:0x039e, B:202:0x03a2, B:203:0x03a8, B:204:0x03a9, B:205:0x03ae, B:46:0x00a4, B:159:0x0294, B:222:0x03eb, B:223:0x03f0, B:221:0x03e8, B:155:0x0271, B:214:0x03bd, B:226:0x03f4, B:61:0x00ea, B:125:0x020d, B:127:0x0213, B:129:0x021a, B:131:0x0221, B:137:0x022e, B:138:0x0235, B:139:0x0236, B:141:0x023c, B:146:0x0246, B:147:0x024e, B:228:0x03f6, B:230:0x03fa, B:231:0x0400, B:232:0x0401, B:233:0x0406, B:72:0x011e, B:121:0x01f0, B:75:0x012d, B:98:0x0184, B:99:0x0186, B:102:0x019f, B:106:0x01ac, B:108:0x01b7, B:117:0x01cb, B:114:0x01c1, B:116:0x01c7, B:105:0x01a6, B:255:0x0447, B:256:0x044e, B:93:0x0163, B:94:0x0168), top: B:282:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01c1 A[Catch: all -> 0x004a, CancellationException -> 0x006a, IOException -> 0x013b, bv8 -> 0x0140, SocketTimeoutException -> 0x0145, fa6 -> 0x014a, ou8 -> 0x01bf, Exception -> 0x0407, TRY_ENTER, TRY_LEAVE, TryCatch #18 {CancellationException -> 0x006a, blocks: (B:14:0x0043, B:30:0x0073, B:163:0x02bc, B:165:0x02c8, B:168:0x033a, B:195:0x0388, B:197:0x038c, B:200:0x039e, B:202:0x03a2, B:203:0x03a8, B:204:0x03a9, B:205:0x03ae, B:46:0x00a4, B:159:0x0294, B:222:0x03eb, B:223:0x03f0, B:221:0x03e8, B:155:0x0271, B:214:0x03bd, B:226:0x03f4, B:61:0x00ea, B:125:0x020d, B:127:0x0213, B:129:0x021a, B:131:0x0221, B:137:0x022e, B:138:0x0235, B:139:0x0236, B:141:0x023c, B:146:0x0246, B:147:0x024e, B:228:0x03f6, B:230:0x03fa, B:231:0x0400, B:232:0x0401, B:233:0x0406, B:72:0x011e, B:121:0x01f0, B:75:0x012d, B:98:0x0184, B:99:0x0186, B:102:0x019f, B:106:0x01ac, B:108:0x01b7, B:117:0x01cb, B:114:0x01c1, B:116:0x01c7, B:105:0x01a6, B:255:0x0447, B:256:0x044e, B:93:0x0163, B:94:0x0168), top: B:282:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0213 A[Catch: all -> 0x004a, CancellationException -> 0x006a, IOException -> 0x013b, bv8 -> 0x0140, SocketTimeoutException -> 0x0145, fa6 -> 0x014a, ou8 -> 0x01bf, Exception -> 0x0229, TryCatch #18 {CancellationException -> 0x006a, blocks: (B:14:0x0043, B:30:0x0073, B:163:0x02bc, B:165:0x02c8, B:168:0x033a, B:195:0x0388, B:197:0x038c, B:200:0x039e, B:202:0x03a2, B:203:0x03a8, B:204:0x03a9, B:205:0x03ae, B:46:0x00a4, B:159:0x0294, B:222:0x03eb, B:223:0x03f0, B:221:0x03e8, B:155:0x0271, B:214:0x03bd, B:226:0x03f4, B:61:0x00ea, B:125:0x020d, B:127:0x0213, B:129:0x021a, B:131:0x0221, B:137:0x022e, B:138:0x0235, B:139:0x0236, B:141:0x023c, B:146:0x0246, B:147:0x024e, B:228:0x03f6, B:230:0x03fa, B:231:0x0400, B:232:0x0401, B:233:0x0406, B:72:0x011e, B:121:0x01f0, B:75:0x012d, B:98:0x0184, B:99:0x0186, B:102:0x019f, B:106:0x01ac, B:108:0x01b7, B:117:0x01cb, B:114:0x01c1, B:116:0x01c7, B:105:0x01a6, B:255:0x0447, B:256:0x044e, B:93:0x0163, B:94:0x0168), top: B:282:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02c8 A[Catch: all -> 0x004a, CancellationException -> 0x006a, IOException -> 0x0086, bv8 -> 0x008b, SocketTimeoutException -> 0x0090, fa6 -> 0x0095, Exception -> 0x0381, ou8 -> 0x0383, TRY_LEAVE, TryCatch #18 {CancellationException -> 0x006a, blocks: (B:14:0x0043, B:30:0x0073, B:163:0x02bc, B:165:0x02c8, B:168:0x033a, B:195:0x0388, B:197:0x038c, B:200:0x039e, B:202:0x03a2, B:203:0x03a8, B:204:0x03a9, B:205:0x03ae, B:46:0x00a4, B:159:0x0294, B:222:0x03eb, B:223:0x03f0, B:221:0x03e8, B:155:0x0271, B:214:0x03bd, B:226:0x03f4, B:61:0x00ea, B:125:0x020d, B:127:0x0213, B:129:0x021a, B:131:0x0221, B:137:0x022e, B:138:0x0235, B:139:0x0236, B:141:0x023c, B:146:0x0246, B:147:0x024e, B:228:0x03f6, B:230:0x03fa, B:231:0x0400, B:232:0x0401, B:233:0x0406, B:72:0x011e, B:121:0x01f0, B:75:0x012d, B:98:0x0184, B:99:0x0186, B:102:0x019f, B:106:0x01ac, B:108:0x01b7, B:117:0x01cb, B:114:0x01c1, B:116:0x01c7, B:105:0x01a6, B:255:0x0447, B:256:0x044e, B:93:0x0163, B:94:0x0168), top: B:282:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x01b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v12, types: [fu8, java.net.Socket, vv8] */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [ad7] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18, types: [ad7] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v21, types: [ad7] */
    /* JADX WARN: Type inference failed for: r3v24, types: [ad7] */
    /* JADX WARN: Type inference failed for: r3v27, types: [ad7] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v30, types: [ad7] */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v56, types: [ad7] */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v74, types: [ad7] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fu8 fu8Var, fk1 fk1Var) throws Throwable {
        hv8 hv8Var;
        dj9 dj9Var;
        String str;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        ad7 ad7Var;
        Socket socket;
        InputStream inputStream;
        BufferedInputStream bufferedInputStream;
        OutputStream outputStream;
        BufferedOutputStream bufferedOutputStream;
        gv8 gv8Var;
        vv8 vv8Var;
        Object objB;
        vv8 vv8Var2;
        Socket socket2;
        ma6 ma6Var;
        qc6 qc6Var;
        String str2;
        ?? r15;
        Integer num;
        gv8 gv8Var2;
        w78 w78Var;
        Socket socket3;
        vv8 vv8Var3;
        Object objB2;
        Socket socket4;
        ma6 ma6Var2;
        iv8 iv8Var = this;
        fu8 fu8Var2 = fu8Var;
        pu8 pu8Var = pu8.k0;
        pu8 pu8Var2 = pu8.j0;
        dj9 dj9Var2 = dj9.a;
        String str3 = "sync failed: ";
        ?? r3 = "reading phone data failed: ";
        if (fk1Var instanceof hv8) {
            hv8Var = (hv8) fk1Var;
            int i = hv8Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                hv8Var.n0 = i - Integer.MIN_VALUE;
            } else {
                hv8Var = new hv8(iv8Var, fk1Var);
            }
        }
        hv8 hv8Var2 = hv8Var;
        Object objC = hv8Var2.l0;
        jm1 jm1Var = jm1.X;
        ?? r13 = 1;
        r13 = 1;
        r13 = 1;
        r13 = 1;
        r13 = 1;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    switch (hv8Var2.n0) {
                                        case 0:
                                            ad7 ad7VarE = yf9.e(objC);
                                            ad7VarE.X = fu8Var2.d;
                                            try {
                                                f(iv8Var, ad7VarE, rv8.X);
                                                try {
                                                    Context context = iv8Var.a.a;
                                                    hv8Var2.h0 = fu8Var2;
                                                    hv8Var2.i0 = ad7VarE;
                                                    hv8Var2.n0 = 1;
                                                    Object objG = r55.G(new un(context, fu8Var2, null), hv8Var2);
                                                    if (objG != jm1Var) {
                                                        ad7Var = ad7VarE;
                                                        objC = objG;
                                                        try {
                                                            try {
                                                                socket = (Socket) objC;
                                                                iv8Var.e = socket;
                                                                socket.setSoTimeout(60000);
                                                                inputStream = socket.getInputStream();
                                                                inputStream.getClass();
                                                                if (inputStream instanceof BufferedInputStream) {
                                                                    dj9Var = dj9Var2;
                                                                    try {
                                                                        try {
                                                                            bufferedInputStream = new BufferedInputStream(inputStream, 65536);
                                                                        } catch (Exception e) {
                                                                            e = e;
                                                                            str = "sync failed: ";
                                                                            str3 = "AuvalysSync";
                                                                            r3 = ad7Var;
                                                                            Log.w(str3, str.concat(e.getClass().getSimpleName()));
                                                                            iv8Var.c.m(new mv8(pu8Var, (String) r3.X));
                                                                            iv8Var.a();
                                                                            return dj9Var;
                                                                        }
                                                                    } catch (bv8 unused) {
                                                                        r3 = ad7Var;
                                                                        iv8Var.c.m(new mv8(pu8Var2, (String) r3.X));
                                                                        iv8Var.a();
                                                                        return dj9Var;
                                                                    } catch (fa6 unused2) {
                                                                        r3 = ad7Var;
                                                                        iv8Var.c.m(new mv8(pu8.Y, (String) r3.X));
                                                                        iv8Var.a();
                                                                        return dj9Var;
                                                                    } catch (SocketTimeoutException unused3) {
                                                                        r3 = ad7Var;
                                                                        iv8Var.c.m(new mv8(pu8.Z, (String) r3.X));
                                                                        iv8Var.a();
                                                                        return dj9Var;
                                                                    } catch (IOException unused4) {
                                                                        r3 = ad7Var;
                                                                        iv8Var.c.m(new mv8(pu8.m0, (String) r3.X));
                                                                        iv8Var.a();
                                                                        return dj9Var;
                                                                    } catch (ou8 e2) {
                                                                        e = e2;
                                                                        r3 = ad7Var;
                                                                        iv8Var.c.m(new mv8(e.X, (String) r3.X, e.Y));
                                                                        iv8Var.a();
                                                                        return dj9Var;
                                                                    }
                                                                } else {
                                                                    bufferedInputStream = (BufferedInputStream) inputStream;
                                                                    dj9Var = dj9Var2;
                                                                }
                                                                outputStream = socket.getOutputStream();
                                                                outputStream.getClass();
                                                                if (outputStream instanceof BufferedOutputStream) {
                                                                    str = "sync failed: ";
                                                                    try {
                                                                        bufferedOutputStream = new BufferedOutputStream(outputStream, 65536);
                                                                    } catch (Exception e3) {
                                                                        e = e3;
                                                                        str3 = "AuvalysSync";
                                                                        r3 = ad7Var;
                                                                        Log.w(str3, str.concat(e.getClass().getSimpleName()));
                                                                        iv8Var.c.m(new mv8(pu8Var, (String) r3.X));
                                                                        iv8Var.a();
                                                                        return dj9Var;
                                                                    }
                                                                } else {
                                                                    try {
                                                                        bufferedOutputStream = (BufferedOutputStream) outputStream;
                                                                        str = "sync failed: ";
                                                                    } catch (Exception e4) {
                                                                        e = e4;
                                                                        str = "sync failed: ";
                                                                        r3 = ad7Var;
                                                                        str3 = "AuvalysSync";
                                                                        Log.w(str3, str.concat(e.getClass().getSimpleName()));
                                                                        iv8Var.c.m(new mv8(pu8Var, (String) r3.X));
                                                                        iv8Var.a();
                                                                        return dj9Var;
                                                                    }
                                                                }
                                                                vv8 vv8Var4 = new vv8(bufferedInputStream, bufferedOutputStream, fu8Var2.c);
                                                                f(iv8Var, ad7Var, rv8.Y);
                                                                gv8Var = new gv8(vv8Var4, (byte) 0);
                                                                hv8Var2.h0 = null;
                                                                hv8Var2.i0 = ad7Var;
                                                                hv8Var2.j0 = socket;
                                                                hv8Var2.k0 = vv8Var4;
                                                                hv8Var2.n0 = 2;
                                                                if (b(gv8Var, hv8Var2) == jm1Var) {
                                                                    vv8Var = vv8Var4;
                                                                    gv8 gv8Var3 = new gv8(vv8Var, (byte) 1);
                                                                    hv8Var2.h0 = null;
                                                                    hv8Var2.i0 = ad7Var;
                                                                    hv8Var2.j0 = socket;
                                                                    hv8Var2.k0 = vv8Var;
                                                                    hv8Var2.n0 = 3;
                                                                    objB = b(gv8Var3, hv8Var2);
                                                                    if (objB == jm1Var) {
                                                                        vv8Var2 = vv8Var;
                                                                        socket2 = socket;
                                                                        objC = objB;
                                                                        ma6Var = (ma6) objC;
                                                                        if (ma6Var instanceof ja6) {
                                                                            if (ma6Var instanceof ia6) {
                                                                                throw c((ia6) ma6Var);
                                                                            }
                                                                            throw new ou8(pu8Var2);
                                                                        }
                                                                        if (((ja6) ma6Var).b != null && ((num = ((ja6) ma6Var).b) == null || num.intValue() != 1)) {
                                                                            throw new ou8(pu8.h0);
                                                                        }
                                                                        String str4 = ((ja6) ma6Var).a;
                                                                        if (str4 != null) {
                                                                            if (rp8.e0(str4)) {
                                                                                str4 = null;
                                                                            }
                                                                            if (str4 != null) {
                                                                                ad7Var.X = rp8.A0(80, str4);
                                                                            }
                                                                        }
                                                                        f(iv8Var, ad7Var, rv8.Z);
                                                                        try {
                                                                            try {
                                                                                qc6Var = new qc6(iv8Var.a, (byte) 0);
                                                                            } catch (CancellationException e5) {
                                                                                throw e5;
                                                                            }
                                                                        } catch (Exception e6) {
                                                                            e = e6;
                                                                            str2 = "AuvalysSync";
                                                                            r15 = 0;
                                                                        }
                                                                        try {
                                                                            hv8Var2.h0 = null;
                                                                            hv8Var2.i0 = ad7Var;
                                                                            hv8Var2.j0 = socket2;
                                                                            hv8Var2.k0 = vv8Var2;
                                                                            hv8Var2.n0 = 4;
                                                                            objC = qc6Var.c(hv8Var2);
                                                                            if (objC != jm1Var) {
                                                                                jv8 jv8Var = (jv8) objC;
                                                                                f(iv8Var, ad7Var, rv8.h0);
                                                                                w78Var = new w78(vv8Var2, jv8Var, (byte) 8);
                                                                                hv8Var2.h0 = null;
                                                                                hv8Var2.i0 = ad7Var;
                                                                                hv8Var2.j0 = socket2;
                                                                                hv8Var2.k0 = vv8Var2;
                                                                                hv8Var2.n0 = 6;
                                                                                if (b(w78Var, hv8Var2) != jm1Var) {
                                                                                    socket3 = socket2;
                                                                                    vv8Var3 = vv8Var2;
                                                                                    r3 = ad7Var;
                                                                                    try {
                                                                                        f(iv8Var, r3, rv8.i0);
                                                                                        socket3.setSoTimeout(300000);
                                                                                        gv8 gv8Var4 = new gv8(vv8Var3, (byte) 3);
                                                                                        hv8Var2.h0 = null;
                                                                                        hv8Var2.i0 = r3;
                                                                                        hv8Var2.j0 = socket3;
                                                                                        hv8Var2.k0 = vv8Var3;
                                                                                        hv8Var2.n0 = 7;
                                                                                        objB2 = b(gv8Var4, hv8Var2);
                                                                                        if (objB2 != jm1Var) {
                                                                                            r13 = r3;
                                                                                            socket4 = socket3;
                                                                                            objC = objB2;
                                                                                            try {
                                                                                                ma6Var2 = (ma6) objC;
                                                                                                socket4.setSoTimeout(60000);
                                                                                                if (ma6Var2 instanceof ka6) {
                                                                                                    ad7 ad7Var2 = r13;
                                                                                                    if (ma6Var2 instanceof ga6) {
                                                                                                        iv8Var.c.m(new lv8((String) ad7Var2.X));
                                                                                                        iv8Var.a();
                                                                                                        return dj9Var;
                                                                                                    }
                                                                                                    if (ma6Var2 instanceof ia6) {
                                                                                                        throw c((ia6) ma6Var2);
                                                                                                    }
                                                                                                    throw new ou8(pu8Var2);
                                                                                                }
                                                                                                jv8 jv8Var2 = ((ka6) ma6Var2).a;
                                                                                                try {
                                                                                                    Log.i("AuvalysSync", "PC data: " + jv8Var2.a.size() + " songs, " + jv8Var2.b.size() + " liked, " + jv8Var2.c.size() + " playlists, " + jv8Var2.d.size() + " saved, " + jv8Var2.e.size() + " plays, " + jv8Var2.f.size() + " searches");
                                                                                                    ew5 ew5Var = ew5.Y;
                                                                                                    ad7 ad7Var3 = r13;
                                                                                                    iv8Var = this;
                                                                                                    pv pvVar = new pv((Object) iv8Var, (Object) jv8Var2, (Object) ad7Var3, (Object) vv8Var3, (ek1) null, (byte) 8);
                                                                                                    hv8Var2.h0 = null;
                                                                                                    hv8Var2.i0 = ad7Var3;
                                                                                                    hv8Var2.j0 = null;
                                                                                                    hv8Var2.k0 = null;
                                                                                                    hv8Var2.n0 = 8;
                                                                                                    break;
                                                                                                } catch (bv8 unused5) {
                                                                                                    iv8Var = this;
                                                                                                    r3 = r13;
                                                                                                    iv8Var.c.m(new mv8(pu8Var2, (String) r3.X));
                                                                                                    iv8Var.a();
                                                                                                    return dj9Var;
                                                                                                } catch (fa6 unused6) {
                                                                                                    iv8Var = this;
                                                                                                    r3 = r13;
                                                                                                    iv8Var.c.m(new mv8(pu8.Y, (String) r3.X));
                                                                                                    iv8Var.a();
                                                                                                    return dj9Var;
                                                                                                } catch (SocketTimeoutException unused7) {
                                                                                                    iv8Var = this;
                                                                                                    r3 = r13;
                                                                                                    iv8Var.c.m(new mv8(pu8.Z, (String) r3.X));
                                                                                                    iv8Var.a();
                                                                                                    return dj9Var;
                                                                                                } catch (IOException unused8) {
                                                                                                    iv8Var = this;
                                                                                                    r3 = r13;
                                                                                                    iv8Var.c.m(new mv8(pu8.m0, (String) r3.X));
                                                                                                    iv8Var.a();
                                                                                                    return dj9Var;
                                                                                                } catch (CancellationException e7) {
                                                                                                    throw e7;
                                                                                                } catch (ou8 e8) {
                                                                                                    e = e8;
                                                                                                    iv8Var = this;
                                                                                                    r3 = r13;
                                                                                                    iv8Var.c.m(new mv8(e.X, (String) r3.X, e.Y));
                                                                                                    iv8Var.a();
                                                                                                    return dj9Var;
                                                                                                } catch (Exception e9) {
                                                                                                    e = e9;
                                                                                                    iv8Var = this;
                                                                                                    str3 = "AuvalysSync";
                                                                                                    r3 = r13;
                                                                                                    Log.w(str3, str.concat(e.getClass().getSimpleName()));
                                                                                                    iv8Var.c.m(new mv8(pu8Var, (String) r3.X));
                                                                                                    iv8Var.a();
                                                                                                    return dj9Var;
                                                                                                } catch (Throwable th) {
                                                                                                    th = th;
                                                                                                    iv8Var = this;
                                                                                                    iv8Var.a();
                                                                                                    throw th;
                                                                                                }
                                                                                            } catch (bv8 unused9) {
                                                                                            } catch (fa6 unused10) {
                                                                                            } catch (SocketTimeoutException unused11) {
                                                                                            } catch (IOException unused12) {
                                                                                            } catch (ou8 e10) {
                                                                                                e = e10;
                                                                                            } catch (Exception e11) {
                                                                                                e = e11;
                                                                                            }
                                                                                        }
                                                                                    } catch (Exception e12) {
                                                                                        e = e12;
                                                                                        str3 = "AuvalysSync";
                                                                                        Log.w(str3, str.concat(e.getClass().getSimpleName()));
                                                                                        iv8Var.c.m(new mv8(pu8Var, (String) r3.X));
                                                                                        iv8Var.a();
                                                                                        return dj9Var;
                                                                                    }
                                                                                }
                                                                            }
                                                                        } catch (Exception e13) {
                                                                            e = e13;
                                                                            str2 = "AuvalysSync";
                                                                            r15 = 0;
                                                                            Log.w(str2, "reading phone data failed: ".concat(e.getClass().getSimpleName()));
                                                                            try {
                                                                                gv8Var2 = new gv8(vv8Var2, (byte) 2);
                                                                                hv8Var2.h0 = r15;
                                                                                hv8Var2.i0 = ad7Var;
                                                                                hv8Var2.j0 = r15;
                                                                                hv8Var2.k0 = r15;
                                                                                hv8Var2.n0 = 5;
                                                                            } catch (Throwable th2) {
                                                                                th = th2;
                                                                                x32.i(th);
                                                                                throw new ou8(pu8Var);
                                                                            }
                                                                            if (b(gv8Var2, hv8Var2) != jm1Var) {
                                                                                throw new ou8(pu8Var);
                                                                            }
                                                                            return jm1Var;
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Exception e14) {
                                                                e = e14;
                                                                dj9Var = dj9Var2;
                                                            }
                                                        } catch (zg1 unused13) {
                                                            throw new ou8(pu8.X);
                                                        }
                                                    }
                                                    return jm1Var;
                                                } catch (zg1 unused14) {
                                                    throw new ou8(pu8.X);
                                                }
                                            } catch (bv8 unused15) {
                                                dj9Var = dj9Var2;
                                                r3 = ad7VarE;
                                                iv8Var.c.m(new mv8(pu8Var2, (String) r3.X));
                                                iv8Var.a();
                                                return dj9Var;
                                            } catch (fa6 unused16) {
                                                dj9Var = dj9Var2;
                                                r3 = ad7VarE;
                                                iv8Var.c.m(new mv8(pu8.Y, (String) r3.X));
                                                iv8Var.a();
                                                return dj9Var;
                                            } catch (SocketTimeoutException unused17) {
                                                dj9Var = dj9Var2;
                                                r3 = ad7VarE;
                                                iv8Var.c.m(new mv8(pu8.Z, (String) r3.X));
                                                iv8Var.a();
                                                return dj9Var;
                                            } catch (IOException unused18) {
                                                dj9Var = dj9Var2;
                                                r3 = ad7VarE;
                                                iv8Var.c.m(new mv8(pu8.m0, (String) r3.X));
                                                iv8Var.a();
                                                return dj9Var;
                                            } catch (ou8 e15) {
                                                e = e15;
                                                dj9Var = dj9Var2;
                                                r3 = ad7VarE;
                                                iv8Var.c.m(new mv8(e.X, (String) r3.X, e.Y));
                                                iv8Var.a();
                                                return dj9Var;
                                            } catch (Exception e16) {
                                                e = e16;
                                                dj9Var = dj9Var2;
                                                str = "sync failed: ";
                                                str3 = "AuvalysSync";
                                                r3 = ad7VarE;
                                                Log.w(str3, str.concat(e.getClass().getSimpleName()));
                                                iv8Var.c.m(new mv8(pu8Var, (String) r3.X));
                                                iv8Var.a();
                                                return dj9Var;
                                            }
                                        case 1:
                                            ad7Var = hv8Var2.i0;
                                            fu8Var2 = hv8Var2.h0;
                                            try {
                                                try {
                                                    try {
                                                        x32.R(objC);
                                                        socket = (Socket) objC;
                                                        iv8Var.e = socket;
                                                        socket.setSoTimeout(60000);
                                                        inputStream = socket.getInputStream();
                                                        inputStream.getClass();
                                                        if (inputStream instanceof BufferedInputStream) {
                                                        }
                                                        outputStream = socket.getOutputStream();
                                                        outputStream.getClass();
                                                        if (outputStream instanceof BufferedOutputStream) {
                                                        }
                                                        vv8 vv8Var42 = new vv8(bufferedInputStream, bufferedOutputStream, fu8Var2.c);
                                                        f(iv8Var, ad7Var, rv8.Y);
                                                        gv8Var = new gv8(vv8Var42, (byte) 0);
                                                        hv8Var2.h0 = null;
                                                        hv8Var2.i0 = ad7Var;
                                                        hv8Var2.j0 = socket;
                                                        hv8Var2.k0 = vv8Var42;
                                                        hv8Var2.n0 = 2;
                                                        if (b(gv8Var, hv8Var2) == jm1Var) {
                                                        }
                                                    } catch (zg1 unused19) {
                                                        throw new ou8(pu8.X);
                                                    }
                                                } catch (Exception e17) {
                                                    e = e17;
                                                    dj9Var = dj9Var2;
                                                    str = "sync failed: ";
                                                    r3 = ad7Var;
                                                    str3 = "AuvalysSync";
                                                    Log.w(str3, str.concat(e.getClass().getSimpleName()));
                                                    iv8Var.c.m(new mv8(pu8Var, (String) r3.X));
                                                    iv8Var.a();
                                                    return dj9Var;
                                                }
                                            } catch (bv8 unused20) {
                                                dj9Var = dj9Var2;
                                                r3 = ad7Var;
                                                iv8Var.c.m(new mv8(pu8Var2, (String) r3.X));
                                                iv8Var.a();
                                                return dj9Var;
                                            } catch (fa6 unused21) {
                                                dj9Var = dj9Var2;
                                                r3 = ad7Var;
                                                iv8Var.c.m(new mv8(pu8.Y, (String) r3.X));
                                                iv8Var.a();
                                                return dj9Var;
                                            } catch (SocketTimeoutException unused22) {
                                                dj9Var = dj9Var2;
                                                r3 = ad7Var;
                                                iv8Var.c.m(new mv8(pu8.Z, (String) r3.X));
                                                iv8Var.a();
                                                return dj9Var;
                                            } catch (IOException unused23) {
                                                dj9Var = dj9Var2;
                                                r3 = ad7Var;
                                                iv8Var.c.m(new mv8(pu8.m0, (String) r3.X));
                                                iv8Var.a();
                                                return dj9Var;
                                            } catch (ou8 e18) {
                                                e = e18;
                                                dj9Var = dj9Var2;
                                                r3 = ad7Var;
                                                iv8Var.c.m(new mv8(e.X, (String) r3.X, e.Y));
                                                iv8Var.a();
                                                return dj9Var;
                                            }
                                            break;
                                        case 2:
                                            vv8Var = hv8Var2.k0;
                                            Socket socket5 = hv8Var2.j0;
                                            ad7 ad7Var4 = hv8Var2.i0;
                                            x32.R(objC);
                                            dj9Var = dj9Var2;
                                            str = "sync failed: ";
                                            socket = socket5;
                                            ad7Var = ad7Var4;
                                            gv8 gv8Var32 = new gv8(vv8Var, (byte) 1);
                                            hv8Var2.h0 = null;
                                            hv8Var2.i0 = ad7Var;
                                            hv8Var2.j0 = socket;
                                            hv8Var2.k0 = vv8Var;
                                            hv8Var2.n0 = 3;
                                            objB = b(gv8Var32, hv8Var2);
                                            if (objB == jm1Var) {
                                            }
                                            break;
                                        case 3:
                                            vv8 vv8Var5 = hv8Var2.k0;
                                            Socket socket6 = hv8Var2.j0;
                                            ad7 ad7Var5 = hv8Var2.i0;
                                            x32.R(objC);
                                            vv8Var2 = vv8Var5;
                                            dj9Var = dj9Var2;
                                            str = "sync failed: ";
                                            socket2 = socket6;
                                            ad7Var = ad7Var5;
                                            ma6Var = (ma6) objC;
                                            if (ma6Var instanceof ja6) {
                                            }
                                            break;
                                        case 4:
                                            vv8Var2 = hv8Var2.k0;
                                            socket2 = hv8Var2.j0;
                                            ad7Var = hv8Var2.i0;
                                            try {
                                                x32.R(objC);
                                                dj9Var = dj9Var2;
                                                str = "sync failed: ";
                                                jv8 jv8Var3 = (jv8) objC;
                                                f(iv8Var, ad7Var, rv8.h0);
                                                w78Var = new w78(vv8Var2, jv8Var3, (byte) 8);
                                                hv8Var2.h0 = null;
                                                hv8Var2.i0 = ad7Var;
                                                hv8Var2.j0 = socket2;
                                                hv8Var2.k0 = vv8Var2;
                                                hv8Var2.n0 = 6;
                                                if (b(w78Var, hv8Var2) != jm1Var) {
                                                }
                                            } catch (CancellationException e19) {
                                                throw e19;
                                            } catch (Exception e20) {
                                                e = e20;
                                                r15 = 0;
                                                str2 = "AuvalysSync";
                                                Log.w(str2, "reading phone data failed: ".concat(e.getClass().getSimpleName()));
                                                gv8Var2 = new gv8(vv8Var2, (byte) 2);
                                                hv8Var2.h0 = r15;
                                                hv8Var2.i0 = ad7Var;
                                                hv8Var2.j0 = r15;
                                                hv8Var2.k0 = r15;
                                                hv8Var2.n0 = 5;
                                                if (b(gv8Var2, hv8Var2) != jm1Var) {
                                                }
                                                return jm1Var;
                                            }
                                            return jm1Var;
                                        case 5:
                                            ad7 ad7Var6 = hv8Var2.i0;
                                            try {
                                                x32.R(objC);
                                            } catch (Throwable th3) {
                                                th = th3;
                                                x32.i(th);
                                                throw new ou8(pu8Var);
                                            }
                                            throw new ou8(pu8Var);
                                        case 6:
                                            vv8Var3 = hv8Var2.k0;
                                            Socket socket7 = hv8Var2.j0;
                                            ad7 ad7Var7 = hv8Var2.i0;
                                            x32.R(objC);
                                            socket3 = socket7;
                                            dj9Var = dj9Var2;
                                            str = "sync failed: ";
                                            r3 = ad7Var7;
                                            f(iv8Var, r3, rv8.i0);
                                            socket3.setSoTimeout(300000);
                                            gv8 gv8Var42 = new gv8(vv8Var3, (byte) 3);
                                            hv8Var2.h0 = null;
                                            hv8Var2.i0 = r3;
                                            hv8Var2.j0 = socket3;
                                            hv8Var2.k0 = vv8Var3;
                                            hv8Var2.n0 = 7;
                                            objB2 = b(gv8Var42, hv8Var2);
                                            if (objB2 != jm1Var) {
                                            }
                                            return jm1Var;
                                        case 7:
                                            vv8Var3 = hv8Var2.k0;
                                            socket4 = hv8Var2.j0;
                                            ad7 ad7Var8 = hv8Var2.i0;
                                            x32.R(objC);
                                            dj9Var = dj9Var2;
                                            str = "sync failed: ";
                                            r13 = ad7Var8;
                                            ma6Var2 = (ma6) objC;
                                            socket4.setSoTimeout(60000);
                                            if (ma6Var2 instanceof ka6) {
                                            }
                                            break;
                                        case 8:
                                            r3 = hv8Var2.i0;
                                            try {
                                                x32.R(objC);
                                                dj9Var = dj9Var2;
                                                iv8Var.a();
                                                return dj9Var;
                                            } catch (bv8 unused24) {
                                                dj9Var = dj9Var2;
                                                iv8Var.c.m(new mv8(pu8Var2, (String) r3.X));
                                                iv8Var.a();
                                                return dj9Var;
                                            } catch (fa6 unused25) {
                                                dj9Var = dj9Var2;
                                                iv8Var.c.m(new mv8(pu8.Y, (String) r3.X));
                                                iv8Var.a();
                                                return dj9Var;
                                            } catch (SocketTimeoutException unused26) {
                                                dj9Var = dj9Var2;
                                                iv8Var.c.m(new mv8(pu8.Z, (String) r3.X));
                                                iv8Var.a();
                                                return dj9Var;
                                            } catch (IOException unused27) {
                                                dj9Var = dj9Var2;
                                                iv8Var.c.m(new mv8(pu8.m0, (String) r3.X));
                                                iv8Var.a();
                                                return dj9Var;
                                            } catch (ou8 e21) {
                                                e = e21;
                                                dj9Var = dj9Var2;
                                                iv8Var.c.m(new mv8(e.X, (String) r3.X, e.Y));
                                                iv8Var.a();
                                                return dj9Var;
                                            } catch (Exception e22) {
                                                e = e22;
                                                dj9Var = dj9Var2;
                                                str = "sync failed: ";
                                                str3 = "AuvalysSync";
                                                Log.w(str3, str.concat(e.getClass().getSimpleName()));
                                                iv8Var.c.m(new mv8(pu8Var, (String) r3.X));
                                                iv8Var.a();
                                                return dj9Var;
                                            }
                                        default:
                                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                    }
                                } catch (Exception e23) {
                                    e = e23;
                                }
                            } catch (CancellationException e24) {
                                throw e24;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Exception e25) {
                        e = e25;
                    }
                } catch (bv8 unused28) {
                } catch (fa6 unused29) {
                } catch (SocketTimeoutException unused30) {
                } catch (IOException unused31) {
                } catch (ou8 e26) {
                    e = e26;
                }
            } catch (bv8 unused32) {
                dj9Var = dj9Var2;
                r3 = obj6;
            } catch (fa6 unused33) {
                dj9Var = dj9Var2;
                r3 = obj5;
            } catch (SocketTimeoutException unused34) {
                dj9Var = dj9Var2;
                r3 = obj4;
            } catch (IOException unused35) {
                dj9Var = dj9Var2;
                r3 = obj3;
            } catch (ou8 e27) {
                e = e27;
                dj9Var = dj9Var2;
                r3 = obj2;
            } catch (Exception e28) {
                e = e28;
                dj9Var = dj9Var2;
                str = "sync failed: ";
                r3 = obj;
            }
        } catch (bv8 unused36) {
            dj9Var = dj9Var2;
        } catch (fa6 unused37) {
            dj9Var = dj9Var2;
        } catch (SocketTimeoutException unused38) {
            dj9Var = dj9Var2;
        } catch (IOException unused39) {
            dj9Var = dj9Var2;
        } catch (ou8 e29) {
            e = e29;
            dj9Var = dj9Var2;
        } catch (Exception e30) {
            e = e30;
            dj9Var = dj9Var2;
            str = "sync failed: ";
            r3 = 1;
        }
    }
}
