package defpackage;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.media.metrics.LogSessionId;
import android.os.Looper;
import android.os.Trace;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lu1 implements yw {
    public Object X;
    public final Object Y;
    public Object Z;
    public Object h0;
    public Object i0;
    public Object j0;
    public Object k0;
    public Object l0;

    public lu1(sy5 sy5Var) {
        sy5Var.getClass();
        this.X = "Auvalys";
        this.Y = "https://auvalys.id/";
        ry5 ry5VarA = sy5Var.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ry5VarA.c(15L, timeUnit);
        ry5VarA.d(20L, timeUnit);
        this.Z = new sy5(ry5VarA);
        ry5 ry5VarA2 = sy5Var.a();
        ry5VarA2.c(30L, timeUnit);
        ry5VarA2.d(90L, timeUnit);
        ry5VarA2.e(30L, timeUnit);
        this.h0 = new sy5(ry5VarA2);
        ry5 ry5VarA3 = sy5Var.a();
        ry5VarA3.c(30L, timeUnit);
        ry5VarA3.d(120L, timeUnit);
        ry5VarA3.e(30L, timeUnit);
        this.i0 = new sy5(ry5VarA3);
        this.j0 = o32.e(new n15((byte) 18));
        Pattern pattern = ig5.c;
        this.k0 = k02.v("application/json");
        y34 y34Var = new y34();
        s22.b0(y34Var, "type", "object");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        c44 c44VarB = i34.b("array");
        c44VarB.getClass();
        y34 y34Var2 = new y34();
        s22.b0(y34Var2, "type", "string");
        y34Var.b(new x34(linkedHashMap), "properties");
        ArrayList arrayList = new ArrayList();
        c44 c44VarB2 = i34.b("lines");
        c44VarB2.getClass();
        arrayList.add(c44VarB2);
        y34Var.b(new w24(arrayList), "required");
        s22.Z(y34Var, "additionalProperties", Boolean.FALSE);
        this.l0 = y34Var.a();
    }

    public static String B(ze9 ze9Var, int i) {
        String str = ze9Var.h;
        if (rp8.e0(str)) {
            str = null;
        }
        if (str == null) {
            str = ze9Var.g == se9.X ? "You translate song lyrics into {language}.\nTranslate every line so it reads naturally and could be sung, keeping the meaning, the mood and the images.\nKeep names, places and made-up words as they are.\nLine N of your answer is the translation of line N of the input.\nReturn exactly {count} lines, never merge or split lines, and add no notes.\nAnswer only with JSON: {\"lines\": [\"...\"]}." : "You write how song lyrics are pronounced, using the script of {language}.\nDo not translate: write the sound of each line as a speaker of {language} would spell it.\nLine N of your answer is the pronunciation of line N of the input.\nReturn exactly {count} lines, never merge or split lines, and add no notes.\nAnswer only with JSON: {\"lines\": [\"...\"]}.";
        }
        String str2 = ze9Var.f;
        if (rp8.e0(str2)) {
            str2 = ze9Var.e;
        }
        return zp8.L(zp8.L(str, "{language}", str2), "{count}", String.valueOf(i));
    }

    public static String D(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        x24 x24Var = new x24();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            s22.j(x24Var, (String) it.next());
        }
        return new x34(linkedHashMap).toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b4 A[Catch: all -> 0x00b1, DONT_GENERATE, TRY_LEAVE, TryCatch #0 {all -> 0x00b1, blocks: (B:16:0x007d, B:18:0x0090, B:20:0x009c, B:22:0x00a0, B:26:0x00ab, B:27:0x00ae, B:31:0x00b4), top: B:81:0x007d, outer: #3 }] */
    /* JADX WARN: Type inference failed for: r18v1, types: [ep0, ja] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ph4 c(lu1 lu1Var, bi4 bi4Var, oq0 oq0Var, qc4 qc4Var) {
        ph4 ph4VarB;
        Collection collectionUnmodifiableCollection;
        Object obj;
        boolean zContains;
        ka kaVar;
        xd5 xd5Var = xd5.h0;
        Trace.beginSection(or8.o("CX:bindToLifecycle-internal"));
        try {
            kl8.h();
            oq0 oq0VarW = lu1Var.w(oq0Var);
            String str = oq0VarW.b;
            if (str != null) {
                List list = qc4Var.g;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((jl9) obj2).p == null) {
                        arrayList.add(obj2);
                    }
                }
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((jl9) obj3).p = str;
                }
            }
            cs0 cs0Var = (cs0) lu1Var.i0;
            cs0Var.getClass();
            ep0 ep0VarC = oq0VarW.c(cs0Var.a.c());
            ep0VarC.getClass();
            ep0VarC.q(true);
            ja jaVarG = lu1Var.g(oq0VarW);
            boolean z = false;
            Object obj4 = null;
            xo0 xo0VarP = y06.P(jaVarG, null);
            uh4 uh4Var = (uh4) lu1Var.j0;
            uh4Var.getClass();
            synchronized (uh4Var.a) {
                try {
                    ph4VarB = (ph4) uh4Var.b.get(new t30(System.identityHashCode(bi4Var), xo0VarP));
                    if (ph4VarB != null) {
                        wr0 wr0Var = ph4VarB.Z;
                        if (wr0Var.X.X.l() || ((kaVar = wr0Var.Y) != null && kaVar.X.l())) {
                            z = true;
                        }
                        if (z) {
                            uh4Var.l(ph4VarB);
                            ph4VarB = null;
                        }
                    }
                } finally {
                }
            }
            uh4 uh4Var2 = (uh4) lu1Var.j0;
            uh4Var2.getClass();
            synchronized (uh4Var2.a) {
                collectionUnmodifiableCollection = Collections.unmodifiableCollection(uh4Var2.b.values());
            }
            for (jl9 jl9Var : qc4Var.g) {
                for (Object obj5 : collectionUnmodifiableCollection) {
                    obj5.getClass();
                    ph4 ph4Var = (ph4) obj5;
                    synchronized (ph4Var.X) {
                        obj = obj4;
                        zContains = ((ArrayList) ph4Var.Z.z()).contains(jl9Var);
                    }
                    if (zContains && !tt3.o0(ph4Var.e(), bi4Var)) {
                        throw new IllegalStateException(String.format("Use case %s already bound to a different lifecycle.", Arrays.copyOf(new Object[]{jl9Var}, 1)));
                    }
                    obj4 = obj;
                }
            }
            ?? r18 = obj4;
            if (ph4VarB == null) {
                uh4 uh4Var3 = (uh4) lu1Var.j0;
                uh4Var3.getClass();
                cs0 cs0Var2 = (cs0) lu1Var.i0;
                cs0Var2.getClass();
                aj0 aj0Var = cs0Var2.k;
                if (aj0Var == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                wr0 wr0Var2 = new wr0(ep0VarC, r18, jaVarG, r18, xd5Var, xd5Var, (wn0) aj0Var.Y, (ya4) aj0Var.h0, (lm9) aj0Var.Z);
                cs0 cs0Var3 = (cs0) lu1Var.i0;
                cs0Var3.getClass();
                ph4VarB = uh4Var3.b(bi4Var, wr0Var2, (ck7) cs0Var3.o.getValue());
            }
            if (!qc4Var.g.isEmpty()) {
                uh4 uh4Var4 = (uh4) lu1Var.j0;
                uh4Var4.getClass();
                cs0 cs0Var4 = (cs0) lu1Var.i0;
                cs0Var4.getClass();
                go0 go0Var = cs0Var4.g;
                if (go0Var == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                uh4Var4.a(ph4VarB, qc4Var, (wn0) go0Var.g);
                ((HashSet) lu1Var.l0).add(new t30(System.identityHashCode(bi4Var), xo0VarP));
            }
            return ph4VarB;
        } finally {
            Trace.endSection();
        }
    }

    public static String i(String str) {
        String string = rp8.D0(str).toString();
        return (zp8.G(string, "zh") || zp8.G(string, "zh-CN") || zp8.G(string, "zh-Hans")) ? "zh-CN" : (zp8.G(string, "zh-TW") || zp8.G(string, "zh-Hant")) ? "zh-TW" : zp8.G(string, "he") ? "iw" : zp8.G(string, "in") ? "id" : string;
    }

    public static final x34 q(ze9 ze9Var, boolean z, List list, boolean z2, lu1 lu1Var, boolean z3) {
        y34 y34Var = new y34();
        String str = ze9Var.d;
        if (rp8.e0(str) && (str = (String) i81.L0(ze9Var.a.h0)) == null) {
            str = "";
        }
        s22.b0(y34Var, "model", str);
        ArrayList arrayList = new ArrayList();
        y34 y34Var2 = new y34();
        s22.b0(y34Var2, "role", "system");
        int size = list.size();
        lu1Var.getClass();
        s22.b0(y34Var2, "content", B(ze9Var, size));
        arrayList.add(y34Var2.a());
        ac4 ac4Var = new ac4(lu1Var, list, (byte) 14);
        y34 y34Var3 = new y34();
        ac4Var.b(y34Var3);
        arrayList.add(y34Var3.a());
        y34Var.b(new w24(arrayList), "messages");
        if (!z) {
            s22.a0(y34Var, "temperature", Double.valueOf(0.3d));
            s22.a0(y34Var, "max_tokens", Integer.valueOf(list.size() * 100));
        }
        if (z3) {
            s22.d0(y34Var, "response_format", new x45(lu1Var, (byte) 0));
        }
        if (z2) {
            s22.Z(y34Var, "stream", Boolean.TRUE);
        }
        return y34Var.a();
    }

    public static final df7 r(String str, lu1 lu1Var, ze9 ze9Var, x34 x34Var) {
        r81 r81Var = new r81((byte) 14);
        r81Var.P(str);
        r81Var.B("POST", ww6.b(x34Var.toString(), (ig5) lu1Var.k0));
        r81Var.z("Authorization", "Bearer " + rp8.D0(ze9Var.b).toString());
        r81Var.z("HTTP-Referer", (String) lu1Var.Y);
        String str2 = (String) lu1Var.X;
        r81Var.z("X-Title", str2);
        r81Var.z("User-Agent", str2.concat(" (Android)"));
        return r81Var.m();
    }

    public static ArrayList s(int i, List list) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            String str = (String) i81.M0(i2, list);
            if (str == null || rp8.e0(str)) {
                str = null;
            }
            arrayList.add(str);
        }
        return arrayList;
    }

    public static List u(String str) {
        int iB0 = rp8.b0(str, '[', 0, 6);
        if (iB0 < 0) {
            return ge2.X;
        }
        ArrayList arrayList = new ArrayList();
        int i = iB0 + 1;
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (z) {
                if (cCharAt == '\"') {
                    arrayList.add(sb.toString());
                    z = false;
                } else if (cCharAt == '\\') {
                    int i2 = i + 1;
                    if (i2 >= str.length()) {
                        break;
                    }
                    char cCharAt2 = str.charAt(i2);
                    if (cCharAt2 == 'n' || cCharAt2 == 't') {
                        sb.append(' ');
                    } else if (cCharAt2 != 'u') {
                        sb.append(cCharAt2);
                    } else if (i + 5 < str.length()) {
                        Integer numO = zp8.O(16, str.substring(i + 2, i + 6));
                        if (numO != null) {
                            sb.append((char) numO.intValue());
                        }
                        i += 4;
                    }
                    i++;
                } else {
                    sb.append(cCharAt);
                }
                i++;
            } else {
                if (cCharAt == '\"') {
                    sb.setLength(0);
                    z = true;
                } else if (cCharAt == ']') {
                    break;
                }
                i++;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0070, code lost:
    
        if (r9 == r7) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00cf, code lost:
    
        if (r12.l(r9, r1) == r7) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r11v0, types: [df7, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.io.Closeable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00b3 -> B:49:0x00d2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00cf -> B:49:0x00d2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A(sy5 sy5Var, df7 df7Var, v13 v13Var, fk1 fk1Var) {
        h55 h55Var;
        lg0 lg0VarS0;
        kg7 kg7Var;
        lg0 lg0Var;
        String str;
        kg7 kg7Var2;
        Object objX0;
        if (fk1Var instanceof h55) {
            h55Var = (h55) fk1Var;
            int i = h55Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                h55Var.n0 = i - Integer.MIN_VALUE;
            } else {
                h55Var = new h55(this, fk1Var);
            }
        }
        Object objX02 = h55Var.l0;
        int i2 = h55Var.n0;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        try {
            if (i2 == 0) {
                x32.R(objX02);
                e77 e77VarB = sy5Var.b(df7Var);
                px1 px1Var = w32.a;
                mw1 mw1Var = mw1.Z;
                hr hrVar = new hr((Object) e77VarB, ek1Var, (byte) 12);
                h55Var.h0 = v13Var;
                h55Var.n0 = 1;
                objX02 = rr5.x0(mw1Var, hrVar, h55Var);
            } else if (i2 == 1) {
                v13Var = h55Var.h0;
                x32.R(objX02);
            } else if (i2 == 2) {
                lg0Var = h55Var.j0;
                ?? r11 = h55Var.i0;
                v13Var = h55Var.h0;
                x32.R(objX02);
                kg7Var = r11;
                str = (String) objX02;
                if (str != null) {
                }
            } else {
                if (i2 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                lg0Var = h55Var.k0;
                ?? r112 = h55Var.i0;
                v13Var = h55Var.h0;
                x32.R(objX02);
                kg7 kg7Var3 = r112;
                lg0VarS0 = lg0Var;
                kg7Var2 = kg7Var3;
                px1 px1Var2 = w32.a;
                mw1 mw1Var2 = mw1.Z;
                hr hrVar2 = new hr((Object) lg0VarS0, ek1Var, (byte) 11);
                h55Var.h0 = v13Var;
                h55Var.i0 = kg7Var2;
                h55Var.j0 = lg0VarS0;
                h55Var.k0 = null;
                h55Var.n0 = 2;
                objX0 = rr5.x0(mw1Var2, hrVar2, h55Var);
                if (objX0 == jm1Var) {
                    return jm1Var;
                }
                lg0Var = lg0VarS0;
                objX02 = objX0;
                kg7Var = kg7Var2;
                str = (String) objX02;
                if (str != null) {
                    s38.w0(kg7Var, null);
                    return dj9Var;
                }
                kg7Var3 = kg7Var;
                if (zp8.N(str, "data:", false)) {
                    String string = rp8.D0(rp8.m0(str, "data:")).toString();
                    h55Var.h0 = v13Var;
                    h55Var.i0 = kg7Var;
                    h55Var.j0 = null;
                    h55Var.k0 = lg0Var;
                    h55Var.n0 = 3;
                    kg7Var3 = kg7Var;
                }
                lg0VarS0 = lg0Var;
                kg7Var2 = kg7Var3;
                px1 px1Var22 = w32.a;
                mw1 mw1Var22 = mw1.Z;
                hr hrVar22 = new hr((Object) lg0VarS0, ek1Var, (byte) 11);
                h55Var.h0 = v13Var;
                h55Var.i0 = kg7Var2;
                h55Var.j0 = lg0VarS0;
                h55Var.k0 = null;
                h55Var.n0 = 2;
                objX0 = rr5.x0(mw1Var22, hrVar22, h55Var);
                if (objX0 == jm1Var) {
                }
            }
            kg7 kg7Var4 = (kg7) objX02;
            if (!kg7Var4.j()) {
                throw new y45(kg7Var4.h0);
            }
            t77 t77Var = kg7Var4.k0;
            if (t77Var != null) {
                lg0VarS0 = t77Var.s0();
                kg7Var2 = kg7Var4;
                if (lg0VarS0 == null) {
                }
                px1 px1Var222 = w32.a;
                mw1 mw1Var222 = mw1.Z;
                hr hrVar222 = new hr((Object) lg0VarS0, ek1Var, (byte) 11);
                h55Var.h0 = v13Var;
                h55Var.i0 = kg7Var2;
                h55Var.j0 = lg0VarS0;
                h55Var.k0 = null;
                h55Var.n0 = 2;
                objX0 = rr5.x0(mw1Var222, hrVar222, h55Var);
                if (objX0 == jm1Var) {
                }
            }
            kg7Var4.close();
            return dj9Var;
        } finally {
        }
    }

    @Override // defpackage.yw
    public ax C(vc2 vc2Var, Looper looper, zw zwVar, oj2 oj2Var) {
        fc5 fc5Var = vc2Var.a;
        Context context = (Context) this.X;
        String strE = jl8.e(context, fc5Var);
        if (strE != null && tj5.h(strE)) {
            bc5 bc5Var = fc5Var.b;
            bc5Var.getClass();
            if (bc5Var.h != -9223372036854775807L) {
                xd5 xd5Var = (xd5) this.k0;
                if (xd5Var == null) {
                    xd5Var = new xd5((Object) context, this.i0, (byte) 25);
                    this.k0 = xd5Var;
                }
                return xd5Var.C(vc2Var, looper, zwVar, oj2Var);
            }
        }
        r81 r81Var = (r81) this.l0;
        if (r81Var == null) {
            Context context2 = (Context) this.X;
            ii iiVar = (ii) this.Y;
            zw8 zw8Var = (zw8) this.Z;
            cx1 cx1Var = (cx1) this.h0;
            LogSessionId logSessionId = (LogSessionId) this.j0;
            r81Var = new r81();
            r81Var.X = context2;
            r81Var.Y = iiVar;
            r81Var.Z = zw8Var;
            r81Var.h0 = cx1Var;
            r81Var.i0 = logSessionId;
            this.l0 = r81Var;
        }
        return r81Var.C(vc2Var, looper, zwVar, oj2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x021b A[Catch: y45 -> 0x0204, TryCatch #3 {y45 -> 0x0204, blocks: (B:60:0x0200, B:66:0x020f, B:68:0x021b, B:70:0x0221), top: B:105:0x01f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0221 A[Catch: y45 -> 0x0204, TRY_LEAVE, TryCatch #3 {y45 -> 0x0204, blocks: (B:60:0x0200, B:66:0x020f, B:68:0x021b, B:70:0x0221), top: B:105:0x01f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0275  */
    /* JADX WARN: Type inference failed for: r12v7, types: [v13] */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, lu1] */
    /* JADX WARN: Type inference failed for: r2v43, types: [qe9] */
    /* JADX WARN: Type inference failed for: r2v44, types: [qe9] */
    /* JADX WARN: Type inference failed for: r2v9, types: [qe9] */
    /* JADX WARN: Type inference failed for: r8v5, types: [qe9] */
    /* JADX WARN: Type inference failed for: r8v6, types: [qe9] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x01e7 -> B:101:0x01f2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(ArrayList arrayList, ze9 ze9Var, i55 i55Var, fk1 fk1Var) {
        c55 c55Var;
        ze9 ze9Var2;
        c55 c55Var2;
        int i;
        i55 i55Var2;
        Object obj;
        String str;
        int i2;
        ArrayList arrayList2;
        int i3;
        Object obj2;
        i55 i55Var3;
        StringBuilder sb;
        vc7 vc7Var;
        int i4;
        ArrayList arrayList3;
        ze9 ze9Var3;
        String str2;
        int i5;
        Object obj3;
        if (fk1Var instanceof c55) {
            c55Var = (c55) fk1Var;
            int i6 = c55Var.s0;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c55Var.s0 = i6 - Integer.MIN_VALUE;
            } else {
                c55Var = new c55(this, fk1Var);
            }
        }
        Object obj4 = c55Var.q0;
        int i7 = c55Var.s0;
        Object obj5 = qe9.i0;
        boolean z = false;
        boolean z2 = true;
        if (i7 != 0) {
            if (i7 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = c55Var.p0;
            i2 = c55Var.o0;
            i4 = c55Var.n0;
            vc7Var = c55Var.m0;
            sb = c55Var.l0;
            str2 = c55Var.k0;
            ?? r12 = c55Var.j0;
            ze9Var3 = c55Var.i0;
            ?? r14 = c55Var.h0;
            try {
                x32.R(obj4);
                obj2 = obj5;
                obj3 = obj4;
                i55Var3 = r12;
                arrayList3 = r14;
            } catch (y45 e) {
                e = e;
                c55Var2 = c55Var;
                i55Var2 = r12;
                i = i4;
                obj = obj5;
                arrayList2 = r14;
                str = str2;
                ze9Var2 = ze9Var3;
                i5 = e.X;
                if (i5 != 401) {
                }
                return new z45(qe9.X);
            }
            try {
            } catch (y45 e2) {
                e = e2;
                obj3 = obj2;
            }
            try {
            } catch (y45 e3) {
                e = e3;
                i55 i55Var4 = i55Var3;
                c55Var2 = c55Var;
                i55Var2 = i55Var4;
                i = i4;
                obj = obj3;
                arrayList2 = arrayList3;
                str = str2;
                ze9Var2 = ze9Var3;
                i5 = e.X;
                if (i5 != 401) {
                }
                return new z45(qe9.X);
            }
            if (!vc7Var.X && sb.length() == 0) {
                return new z45(obj2);
            }
            ?? r2 = obj2;
            ArrayList arrayListT = t(sb.toString());
            return arrayListT != null ? new z45(r2) : new a55(s(arrayList3.size(), arrayListT));
        }
        x32.R(obj4);
        String str3 = ze9Var.d;
        if (rp8.e0(str3)) {
            str3 = (String) i81.J0(ze9Var.a.h0);
        }
        ze9Var2 = ze9Var;
        c55Var2 = c55Var;
        i = (tt3.o0(str3, "claude-opus-5-5") || tt3.o0(str3, "claude-sonnet-5-5") || zp8.N(str3, "claude-fable-", false)) ? 1 : 0;
        int i8 = 0;
        int i9 = 1;
        ArrayList arrayList4 = arrayList;
        i55Var2 = i55Var;
        if (i8 < 2) {
            return new z45(obj5);
        }
        r81 r81Var = new r81((byte) 14);
        r81Var.P(ye9.l0.Z);
        boolean z3 = i != 0 ? z2 : z;
        y34 y34Var = new y34();
        s22.b0(y34Var, "model", str3);
        s22.a0(y34Var, "max_tokens", Integer.valueOf(v62.B(arrayList4.size() * 100, 1024, 16000)));
        s22.b0(y34Var, "system", B(ze9Var2, arrayList4.size()));
        ArrayList arrayList5 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c44 c44VarB = i34.b("user");
        c44VarB.getClass();
        String str4 = str3;
        c44 c44VarB2 = i34.b(D(arrayList4));
        c44VarB2.getClass();
        arrayList5.add(new x34(linkedHashMap));
        y34Var.b(new w24(arrayList5), "messages");
        s22.Z(y34Var, "stream", Boolean.TRUE);
        if (i9 != 0) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            c44 c44VarB3 = i34.b("low");
            c44VarB3.getClass();
            y34 y34Var2 = new y34();
            s22.b0(y34Var2, "type", "json_schema");
            y34Var2.b((x34) this.l0, "schema");
            y34Var.b(new x34(linkedHashMap2), "output_config");
        }
        if (z3) {
            s22.b0(y34Var, "fallbacks", "default");
        }
        r81Var.B("POST", ww6.b(y34Var.a().toString(), (ig5) this.k0));
        r81Var.z("x-api-key", rp8.D0(ze9Var2.b).toString());
        r81Var.z("anthropic-version", "2026-10-21");
        r81Var.z("User-Agent", ((String) this.X).concat(" (Android)"));
        if (i != 0) {
            r81Var.z("anthropic-beta", "server-side-fallback-2026-07-01");
        }
        df7 df7VarM = r81Var.m();
        try {
        } catch (y45 e4) {
            e = e4;
            obj = obj5;
            str = str4;
            i2 = i9;
            arrayList2 = arrayList4;
            i3 = i8;
        }
        StringBuilder sb2 = new StringBuilder();
        vc7 vc7Var2 = new vc7();
        sy5 sy5Var = (sy5) this.i0;
        obj2 = obj5;
        str = str4;
        try {
        } catch (y45 e5) {
            e = e5;
            obj = obj2;
            i2 = i9;
            arrayList2 = arrayList4;
            i3 = i8;
            i5 = e.X;
            if (i5 != 401 || i5 == 403) {
                return new z45(qe9.X);
            }
            if (i5 != 400 || i2 == 0) {
                return new z45((i5 >= 500 || i5 == 429) ? qe9.j0 : obj);
            }
            i8 = i3 + 1;
            String str5 = str;
            obj5 = obj;
            str3 = str5;
            arrayList4 = arrayList2;
            z2 = true;
            z = false;
            i9 = 0;
            if (i8 < 2) {
            }
        }
        f81 f81Var = new f81((Object) this, (Object) sb2, (Object) i55Var2, (Object) arrayList4, (Object) vc7Var2, (ek1) null, (byte) 11);
        c55Var2.h0 = arrayList4;
        c55Var2.i0 = ze9Var2;
        c55Var2.j0 = i55Var2;
        c55Var2.k0 = str;
        c55Var2.l0 = sb2;
        c55Var2.m0 = vc7Var2;
        c55Var2.n0 = i;
        c55Var2.o0 = i9;
        c55Var2.p0 = i8;
        c55Var2.s0 = 1;
        Object objA = A(sy5Var, df7VarM, f81Var, c55Var2);
        jm1 jm1Var = jm1.X;
        if (objA == jm1Var) {
            return jm1Var;
        }
        c55 c55Var3 = c55Var2;
        i55Var3 = i55Var2;
        c55Var = c55Var3;
        sb = sb2;
        vc7Var = vc7Var2;
        i2 = i9;
        i4 = i;
        arrayList3 = arrayList4;
        i3 = i8;
        ze9Var3 = ze9Var2;
        str2 = str;
        obj3 = sb2;
        if (!vc7Var.X) {
        }
        ?? r22 = obj2;
        ArrayList arrayListT2 = t(sb.toString());
        if (arrayListT2 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(yc8 yc8Var, fe8 fe8Var, long j, boolean z, fk1 fk1Var) {
        f15 f15Var;
        de8 de8Var;
        if (fk1Var instanceof f15) {
            f15Var = (f15) fk1Var;
            int i = f15Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                f15Var.l0 = i - Integer.MIN_VALUE;
            } else {
                f15Var = new f15(this, fk1Var);
            }
        }
        Object objX = f15Var.j0;
        jm1 jm1Var = jm1.X;
        int i2 = f15Var.l0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(objX);
            if (z) {
                synchronized (this.h0) {
                    Map map = (Map) ((vn) this.i0).get(yc8Var.c());
                    de8Var = map != null ? (de8) map.get(fe8Var) : null;
                }
                if (de8Var != null) {
                    return de8Var;
                }
            }
            o45 o45Var = (o45) ((LinkedHashMap) this.Z).get(fe8Var);
            if (o45Var == null) {
                return be8.a;
            }
            if (!kz7.O(fe8Var, yc8Var)) {
                return be8.a;
            }
            vs4 vs4Var = new vs4(o45Var, yc8Var, ek1Var, (byte) 5);
            f15Var.h0 = yc8Var;
            f15Var.i0 = fe8Var;
            f15Var.l0 = 1;
            objX = c0a.x(j, vs4Var, f15Var);
            if (objX == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fe8Var = f15Var.i0;
            yc8Var = f15Var.h0;
            x32.R(objX);
        }
        Object ce8Var = (de8) objX;
        if (ce8Var == null) {
            ce8Var = new ce8("timeout");
        }
        if (ce8Var instanceof ce8) {
            return ce8Var;
        }
        synchronized (this.h0) {
            try {
                vn vnVar = (vn) this.i0;
                String strC = yc8Var.c();
                Object map2 = vnVar.get(strC);
                if (map2 == null) {
                    map2 = new HashMap();
                    vnVar.put(strC, map2);
                }
                ((Map) map2).put(fe8Var, ce8Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        return ce8Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x01c7, code lost:
    
        if (r2 == r9) goto L72;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:30:0x00c0, B:29:0x00be], limit reached: 138 */
    /* JADX WARN: Path cross not found for [B:42:0x00e8, B:43:0x00ea], limit reached: 138 */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v30, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x01c7 -> B:73:0x01ca). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object d(ArrayList arrayList, ze9 ze9Var, fk1 fk1Var) {
        d55 d55Var;
        int i;
        String str;
        ArrayList arrayList2;
        int iOrdinal;
        x34 x34VarA;
        ?? r13;
        ze9 ze9Var2;
        String str2;
        x34 x34Var;
        int i2;
        int i3;
        String str3;
        ArrayList arrayList3;
        ?? r12;
        ze9 ze9Var3;
        String str4;
        int i4;
        ArrayList arrayList4;
        Object tg7Var;
        ArrayList arrayList5;
        String strA;
        h34 h34Var;
        ze9 ze9Var4 = ze9Var;
        if (fk1Var instanceof d55) {
            d55Var = (d55) fk1Var;
            int i5 = d55Var.o0;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                d55Var.o0 = i5 - Integer.MIN_VALUE;
            } else {
                d55Var = new d55(this, fk1Var);
            }
        }
        Object objX0 = d55Var.m0;
        int i6 = d55Var.o0;
        byte b = 2;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i6 == 0) {
            x32.R(objX0);
            i = 0;
            str = zp8.F(rp8.D0(ze9Var4.b).toString(), ":fx", false) ? "https://api-free.deepl.com/v2/translate" : "https://api.deepl.com/v2/translate";
            y34 y34Var = new y34();
            ArrayList arrayList6 = new ArrayList();
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                c44 c44VarB = i34.b((String) obj);
                c44VarB.getClass();
                arrayList6.add(c44VarB);
            }
            arrayList2 = arrayList;
            y34Var.b(new w24(arrayList6), "text");
            String upperCase = rp8.D0(ze9Var4.e).toString().toUpperCase(Locale.ROOT);
            upperCase.getClass();
            String str5 = "EN-US";
            if (!upperCase.equals("EN")) {
                if (!upperCase.equals("EN-GB") && !upperCase.equals("EN-US")) {
                    str5 = "PT-BR";
                    if (!upperCase.equals("PT") && !upperCase.equals("PT-BR")) {
                        String str6 = "PT-PT";
                        if (!upperCase.equals("PT-PT")) {
                            str6 = "ZH";
                            if (!zp8.N(upperCase, "ZH", false)) {
                                upperCase = upperCase.equals("IN") ? "ID" : rp8.w0(upperCase, '-');
                            }
                        }
                        upperCase = str6;
                    }
                }
                s22.b0(y34Var, "target_lang", upperCase);
                s22.Z(y34Var, "preserve_formatting", Boolean.TRUE);
                iOrdinal = ze9Var4.i.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        s22.b0(y34Var, "formality", "prefer_more");
                    } else {
                        if (iOrdinal != 2) {
                            k91.d();
                            return null;
                        }
                        s22.b0(y34Var, "formality", "prefer_less");
                    }
                }
                x34VarA = y34Var.a();
                if (i >= 3) {
                }
            }
            upperCase = str5;
            s22.b0(y34Var, "target_lang", upperCase);
            s22.Z(y34Var, "preserve_formatting", Boolean.TRUE);
            iOrdinal = ze9Var4.i.ordinal();
            if (iOrdinal != 0) {
            }
            x34VarA = y34Var.a();
            if (i >= 3) {
            }
        } else if (i6 == 1) {
            i4 = d55Var.l0;
            x34VarA = d55Var.k0;
            str4 = d55Var.j0;
            ze9Var3 = d55Var.i0;
            r12 = d55Var.h0;
            x32.R(objX0);
            arrayList3 = r12;
            ze9Var2 = ze9Var3;
            str2 = str4;
            x34Var = x34VarA;
            i2 = i4;
            r81 r81Var = new r81((byte) 14);
            r81Var.P(str2);
            r81Var.B("POST", ww6.b(x34Var.toString(), (ig5) this.k0));
            r81Var.z("Authorization", "DeepL-Auth-Key " + rp8.D0(ze9Var2.b).toString());
            r81Var.z("User-Agent", ((String) this.X).concat(" (Android)"));
            df7 df7VarM = r81Var.m();
            sy5 sy5Var = (sy5) this.h0;
            d55Var.h0 = arrayList3;
            d55Var.i0 = ze9Var2;
            d55Var.j0 = str2;
            d55Var.k0 = x34Var;
            d55Var.l0 = i2;
            d55Var.o0 = 2;
            px1 px1Var = w32.a;
            objX0 = rr5.x0(mw1.Z, new tq3(sy5Var, df7VarM, ek1Var, b), d55Var);
            r13 = arrayList3;
        } else {
            if (i6 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = d55Var.l0;
            x34Var = d55Var.k0;
            str2 = d55Var.j0;
            ze9Var2 = d55Var.i0;
            r13 = d55Var.h0;
            try {
                x32.R(objX0);
                r13 = r13;
            } catch (y45 e) {
                int i8 = e.X;
                if (i8 == 401 || i8 == 403) {
                    return new z45(qe9.X);
                }
                if (400 <= i8 && i8 < 500 && i8 != 429) {
                    return new z45(qe9.i0);
                }
                x34 x34Var2 = x34Var;
                i3 = i2;
                x34VarA = x34Var2;
                str3 = null;
                arrayList4 = r13;
                arrayList2 = arrayList4;
                if (str3 != null) {
                }
                i = i3 + 1;
                str = str2;
                ze9Var4 = ze9Var2;
                if (i >= 3) {
                }
            } catch (IOException unused) {
                x34 x34Var22 = x34Var;
                i3 = i2;
                x34VarA = x34Var22;
                str3 = null;
                arrayList4 = r13;
                arrayList2 = arrayList4;
                if (str3 != null) {
                }
                i = i3 + 1;
                str = str2;
                ze9Var4 = ze9Var2;
                if (i >= 3) {
                }
            }
            str3 = (String) objX0;
            x34 x34Var3 = x34Var;
            i3 = i2;
            x34VarA = x34Var3;
            arrayList4 = r13;
            arrayList2 = arrayList4;
            if (str3 != null) {
                try {
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                tg7Var = ((p34) this.j0).d(str3);
                if (tg7Var instanceof tg7) {
                    tg7Var = null;
                }
                x34 x34Var4 = tg7Var instanceof x34 ? (x34) tg7Var : null;
                if (x34Var4 != null) {
                    Object obj2 = x34Var4.get("translations");
                    w24 w24Var = obj2 instanceof w24 ? (w24) obj2 : null;
                    if (w24Var != null) {
                        arrayList5 = new ArrayList(j81.r0(w24Var, 10));
                        for (h34 h34Var2 : w24Var.X) {
                            x34 x34Var5 = h34Var2 instanceof x34 ? (x34) h34Var2 : null;
                            if (x34Var5 == null || (h34Var = (h34) x34Var5.get("text")) == null) {
                                strA = null;
                            } else {
                                c44 c44Var = h34Var instanceof c44 ? (c44) h34Var : null;
                                if (c44Var != null) {
                                    cq3 cq3Var = i34.a;
                                    if (!(c44Var instanceof u34)) {
                                        strA = c44Var.a();
                                    }
                                }
                            }
                            arrayList5.add(strA);
                        }
                    } else {
                        arrayList5 = null;
                    }
                    if (arrayList5 != null) {
                        return new a55(s(arrayList2.size(), arrayList5));
                    }
                }
            }
            i = i3 + 1;
            str = str2;
            ze9Var4 = ze9Var2;
            if (i >= 3) {
                return new z45(qe9.j0);
            }
            if (i > 0) {
                d55Var.h0 = arrayList2;
                d55Var.i0 = ze9Var4;
                d55Var.j0 = str;
                d55Var.k0 = x34VarA;
                d55Var.l0 = i;
                d55Var.o0 = 1;
                if (s38.z0(i * 1000, d55Var) != jm1Var) {
                    ze9Var3 = ze9Var4;
                    i4 = i;
                    r12 = arrayList2;
                    str4 = str;
                    arrayList3 = r12;
                    ze9Var2 = ze9Var3;
                    str2 = str4;
                    x34Var = x34VarA;
                    i2 = i4;
                    r81 r81Var2 = new r81((byte) 14);
                    r81Var2.P(str2);
                    r81Var2.B("POST", ww6.b(x34Var.toString(), (ig5) this.k0));
                    r81Var2.z("Authorization", "DeepL-Auth-Key " + rp8.D0(ze9Var2.b).toString());
                    r81Var2.z("User-Agent", ((String) this.X).concat(" (Android)"));
                    df7 df7VarM2 = r81Var2.m();
                    sy5 sy5Var2 = (sy5) this.h0;
                    d55Var.h0 = arrayList3;
                    d55Var.i0 = ze9Var2;
                    d55Var.j0 = str2;
                    d55Var.k0 = x34Var;
                    d55Var.l0 = i2;
                    d55Var.o0 = 2;
                    px1 px1Var2 = w32.a;
                    objX0 = rr5.x0(mw1.Z, new tq3(sy5Var2, df7VarM2, ek1Var, b), d55Var);
                    r13 = arrayList3;
                }
                return jm1Var;
            }
            int i9 = i;
            x34Var = x34VarA;
            i2 = i9;
            ze9Var2 = ze9Var4;
            str2 = str;
            arrayList3 = arrayList2;
            r81 r81Var22 = new r81((byte) 14);
            r81Var22.P(str2);
            r81Var22.B("POST", ww6.b(x34Var.toString(), (ig5) this.k0));
            r81Var22.z("Authorization", "DeepL-Auth-Key " + rp8.D0(ze9Var2.b).toString());
            r81Var22.z("User-Agent", ((String) this.X).concat(" (Android)"));
            df7 df7VarM22 = r81Var22.m();
            sy5 sy5Var22 = (sy5) this.h0;
            d55Var.h0 = arrayList3;
            d55Var.i0 = ze9Var2;
            d55Var.j0 = str2;
            d55Var.k0 = x34Var;
            d55Var.l0 = i2;
            d55Var.o0 = 2;
            px1 px1Var22 = w32.a;
            objX0 = rr5.x0(mw1.Z, new tq3(sy5Var22, df7VarM22, ek1Var, b), d55Var);
            r13 = arrayList3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0121 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object e(yc8 yc8Var, fq2 fq2Var, fe8 fe8Var, boolean z, fk1 fk1Var) {
        g15 g15Var;
        k67 k67Var;
        String str;
        e15 e15Var;
        String str2;
        if (fk1Var instanceof g15) {
            g15Var = (g15) fk1Var;
            int i = g15Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                g15Var.l0 = i - Integer.MIN_VALUE;
            } else {
                g15Var = new g15(this, fk1Var);
            }
        }
        g15 g15Var2 = g15Var;
        Object objG = g15Var2.j0;
        jm1 jm1Var = jm1.X;
        int i2 = g15Var2.l0;
        if (i2 != 0) {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            e15 e15Var2 = g15Var2.i0;
            str2 = g15Var2.h0;
            try {
                x32.R(objG);
                e15Var = e15Var2;
                synchronized (this.h0) {
                    try {
                        int i3 = e15Var.b - 1;
                        e15Var.b = i3;
                        if (i3 <= 0) {
                            if (!e15Var.a.V()) {
                                e15Var.a.j(null);
                            }
                            if (((HashMap) this.k0).get(str2) == e15Var) {
                                ((HashMap) this.k0).remove(str2);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return objG;
            } catch (Throwable th2) {
                th = th2;
                e15Var = e15Var2;
                synchronized (this.h0) {
                    try {
                        int i4 = e15Var.b - 1;
                        e15Var.b = i4;
                        if (i4 <= 0) {
                            if (!e15Var.a.V()) {
                                e15Var.a.j(null);
                            }
                            if (((HashMap) this.k0).get(str2) == e15Var) {
                                ((HashMap) this.k0).remove(str2);
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                throw th;
            }
        }
        x32.R(objG);
        if (fe8Var == null || z) {
            synchronized (this.h0) {
                k67Var = (k67) ((vn) this.j0).get(yc8Var.c());
            }
            if (k67Var != null) {
                return new yp2(k67Var, false);
            }
        }
        String strC = yc8Var.c();
        if (z) {
            str = "-";
        } else {
            str = fe8Var != null ? fe8Var.X : null;
            if (str == null) {
                str = "";
            }
        }
        String str3 = strC + "|" + str + "|" + fq2Var.hashCode();
        synchronized (this.h0) {
            try {
                e15 e15Var3 = (e15) ((HashMap) this.k0).get(str3);
                if (e15Var3 != null) {
                    if (e15Var3.a.V()) {
                        e15Var3 = null;
                    }
                    if (e15Var3 != null) {
                        e15Var = e15Var3;
                        e15Var.b++;
                    }
                }
                e15Var = new e15(rr5.v((im1) this.X, null, new qv(this, yc8Var, fq2Var, z, fe8Var, (ek1) null), 3));
                ((HashMap) this.k0).put(str3, e15Var);
                e15Var.b++;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        try {
            qz1 qz1Var = e15Var.a;
            g15Var2.h0 = str3;
            g15Var2.i0 = e15Var;
            g15Var2.l0 = 1;
            objG = qz1Var.g(g15Var2);
            if (objG == jm1Var) {
                return jm1Var;
            }
            str2 = str3;
            synchronized (this.h0) {
            }
        } catch (Throwable th5) {
            th = th5;
            str2 = str3;
            synchronized (this.h0) {
            }
        }
    }

    public nn0 f(oq0 oq0Var) {
        Iterator it = oq0Var.a.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            r30 r30Var = io0.a;
            if (!tt3.o0(r30Var, r30Var)) {
                synchronized (om2.a) {
                }
                ((Context) this.X).getClass();
            }
        }
        return on0.a;
    }

    public ja g(oq0 oq0Var) {
        Object jaVar;
        Trace.beginSection(or8.o("CX:getCameraInfo"));
        try {
            oq0 oq0VarW = w(oq0Var);
            cs0 cs0Var = (cs0) this.i0;
            cs0Var.getClass();
            cp0 cp0VarR = oq0VarW.c(cs0Var.a.c()).r();
            cp0VarR.getClass();
            nn0 nn0VarF = f(oq0VarW);
            String str = oq0VarW.b;
            String strI = cp0VarR.i();
            strI.getClass();
            xo0 xo0Var = new xo0(r55.Y(new wo0(strI, str)), nn0VarF.X);
            synchronized (this.Y) {
                jaVar = ((HashMap) this.k0).get(xo0Var);
                if (jaVar == null) {
                    jaVar = new ja(cp0VarR, str, nn0VarF);
                    ((HashMap) this.k0).put(xo0Var, jaVar);
                }
            }
            return (ja) jaVar;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object h(ArrayList arrayList, ze9 ze9Var, fk1 fk1Var) {
        e55 e55Var;
        ArrayList arrayList2;
        yc7 yc7Var;
        if (fk1Var instanceof e55) {
            e55Var = (e55) fk1Var;
            int i = e55Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                e55Var.l0 = i - Integer.MIN_VALUE;
            } else {
                e55Var = new e55(this, fk1Var);
            }
        }
        Object objG = e55Var.j0;
        int i2 = e55Var.l0;
        if (i2 == 0) {
            x32.R(objG);
            int i3 = cx7.a;
            bx7 bx7Var = new bx7(6);
            yc7 yc7Var2 = new yc7();
            f81 f81Var = new f81((Object) arrayList, (Object) bx7Var, (Object) this, (Object) ze9Var, (Object) yc7Var2, (ek1) null, (byte) 12);
            e55Var.h0 = arrayList;
            e55Var.i0 = yc7Var2;
            e55Var.l0 = 1;
            objG = r55.G(f81Var, e55Var);
            jm1 jm1Var = jm1.X;
            if (objG == jm1Var) {
                return jm1Var;
            }
            arrayList2 = arrayList;
            yc7Var = yc7Var2;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yc7Var = e55Var.i0;
            arrayList2 = e55Var.h0;
            x32.R(objG);
        }
        return yc7Var.X == arrayList2.size() ? new z45(qe9.j0) : new a55((List) objG);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:(1:33)|37|36|162|38|39|152|40|(1:42)(1:44)|43|45|(6:48|158|49|(0)(0)|148|(0)(0))|47) */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b3, code lost:
    
        if (defpackage.s38.z0(r3 * 300, r2) == r9) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x012a, code lost:
    
        r11 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x012c, code lost:
    
        r18 = r7;
     */
    /* JADX WARN: Path cross not found for [B:68:0x0155, B:69:0x0159], limit reached: 176 */
    /* JADX WARN: Path cross not found for [B:77:0x016c, B:117:0x01e0], limit reached: 176 */
    /* JADX WARN: Path cross not found for [B:88:0x0191, B:95:0x01a5], limit reached: 176 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0241 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x024a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0135 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f6 A[Catch: IOException -> 0x012a, TryCatch #0 {IOException -> 0x012a, blocks: (B:40:0x00d2, B:42:0x00f6, B:45:0x0108, B:44:0x00fb), top: B:152:0x00d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00fb A[Catch: IOException -> 0x012a, TryCatch #0 {IOException -> 0x012a, blocks: (B:40:0x00d2, B:42:0x00f6, B:45:0x0108, B:44:0x00fb), top: B:152:0x00d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0126 -> B:158:0x0127). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x012f -> B:54:0x0130). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object j(fk1 fk1Var, String str, String str2, boolean z) {
        f55 f55Var;
        zg3 zg3VarC;
        zg3 zg3VarC2;
        int i;
        boolean z2;
        byte b;
        boolean z3;
        String str3;
        LinkedHashMap linkedHashMap;
        Map mapUnmodifiableMap;
        Object tg7Var;
        int i2;
        String strA;
        c44 c44Var;
        if (fk1Var instanceof f55) {
            f55Var = (f55) fk1Var;
            int i3 = f55Var.m0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                f55Var.m0 = i3 - Integer.MIN_VALUE;
            } else {
                f55Var = new f55(this, fk1Var);
            }
        }
        Object objX0 = f55Var.k0;
        int i4 = f55Var.m0;
        int i5 = 3;
        byte b2 = 2;
        byte b3 = 1;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i4 != 0) {
            if (i4 == 1) {
                i = f55Var.j0;
                z3 = f55Var.i0;
                zg3VarC2 = f55Var.h0;
                x32.R(objX0);
                zg3 zg3Var = zg3VarC2;
                sy5 sy5Var = (sy5) this.Z;
                linkedHashMap = new LinkedHashMap();
                tl2 tl2Var = new tl2(b3);
                zg3Var.getClass();
                b = b3;
                tl2Var.r("User-Agent", ((String) this.X) + " (Android)");
                i93 i93VarK = tl2Var.k();
                byte[] bArr = zn9.a;
                if (linkedHashMap.isEmpty()) {
                }
                df7 df7Var = new df7(zg3Var, "GET", i93VarK, null, mapUnmodifiableMap);
                f55Var.h0 = zg3Var;
                f55Var.i0 = z3;
                f55Var.j0 = i;
                f55Var.m0 = 2;
                px1 px1Var = w32.a;
                objX0 = rr5.x0(mw1.Z, new tq3(sy5Var, df7Var, ek1Var, b2), f55Var);
                if (objX0 != jm1Var) {
                }
                return jm1Var;
            }
            if (i4 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = f55Var.j0;
            z3 = f55Var.i0;
            zg3VarC2 = f55Var.h0;
            try {
                x32.R(objX0);
                b = 1;
            } catch (IOException unused) {
                b = 1;
                str3 = null;
                if (str3 == null) {
                }
                i++;
                i5 = i2;
                z2 = z3;
                b3 = b;
                if (i >= i5) {
                }
            }
            try {
            } catch (IOException unused2) {
                str3 = null;
                if (str3 == null) {
                }
                i++;
                i5 = i2;
                z2 = z3;
                b3 = b;
                if (i >= i5) {
                }
            }
            str3 = (String) objX0;
            if (str3 == null) {
                i2 = 3;
            } else {
                try {
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                tg7Var = ((p34) this.j0).d(str3);
                if (tg7Var instanceof tg7) {
                    tg7Var = null;
                }
                w24 w24Var = tg7Var instanceof w24 ? (w24) tg7Var : null;
                if (w24Var != null) {
                    Object objM0 = i81.M0(0, w24Var);
                    w24 w24Var2 = objM0 instanceof w24 ? (w24) objM0 : null;
                    if (w24Var2 != null) {
                        List<h34> list = w24Var2.X;
                        if (z3) {
                            for (h34 h34Var : list) {
                                w24 w24Var3 = h34Var instanceof w24 ? (w24) h34Var : null;
                                if (w24Var3 != null) {
                                    h34 h34Var2 = (h34) i81.M0(0, w24Var3);
                                    if (h34Var2 instanceof c44) {
                                        c44 c44Var2 = (c44) h34Var2;
                                        cq3 cq3Var = i34.a;
                                        if ((c44Var2 instanceof u34 ? null : c44Var2.a()) != null) {
                                        }
                                        i2 = 3;
                                        Object objM02 = i81.M0(3, w24Var3);
                                        c44Var = !(objM02 instanceof c44) ? (c44) objM02 : null;
                                        if (c44Var == null) {
                                            cq3 cq3Var2 = i34.a;
                                            strA = c44Var instanceof u34 ? null : c44Var.a();
                                            if (strA != null) {
                                                if (rp8.e0(strA)) {
                                                    strA = null;
                                                }
                                                if (strA != null) {
                                                    break;
                                                }
                                            } else {
                                                continue;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                    if (h34Var2 == null || tt3.o0(h34Var2.toString(), "null")) {
                                        i2 = 3;
                                        Object objM022 = i81.M0(3, w24Var3);
                                        if (!(objM022 instanceof c44)) {
                                        }
                                        if (c44Var == null) {
                                        }
                                    }
                                }
                            }
                            i2 = 3;
                        } else {
                            i2 = 3;
                            StringBuilder sb = new StringBuilder();
                            for (h34 h34Var3 : list) {
                                w24 w24Var4 = h34Var3 instanceof w24 ? (w24) h34Var3 : null;
                                if (w24Var4 != null) {
                                    Object objM03 = i81.M0(0, w24Var4);
                                    c44 c44Var3 = objM03 instanceof c44 ? (c44) objM03 : null;
                                    if (c44Var3 != null) {
                                        if (!c44Var3.b()) {
                                            c44Var3 = null;
                                        }
                                        if (c44Var3 != null) {
                                            cq3 cq3Var3 = i34.a;
                                            String strA2 = c44Var3 instanceof u34 ? null : c44Var3.a();
                                            if (strA2 != null) {
                                                sb.append(strA2);
                                            }
                                        }
                                    }
                                }
                            }
                            String string = rp8.D0(sb.toString()).toString();
                            strA = string.length() > 0 ? string : null;
                        }
                    }
                    if (strA != null) {
                        return strA;
                    }
                }
                strA = null;
                i2 = 3;
                if (strA != null) {
                }
            }
            i++;
            i5 = i2;
            z2 = z3;
            b3 = b;
            if (i >= i5) {
                return null;
            }
            if (i > 0) {
                f55Var.h0 = zg3VarC2;
                f55Var.i0 = z2;
                f55Var.j0 = i;
                f55Var.m0 = b3;
            }
            z3 = z2;
            zg3 zg3Var2 = zg3VarC2;
            sy5 sy5Var2 = (sy5) this.Z;
            linkedHashMap = new LinkedHashMap();
            tl2 tl2Var2 = new tl2(b3);
            zg3Var2.getClass();
            b = b3;
            tl2Var2.r("User-Agent", ((String) this.X) + " (Android)");
            i93 i93VarK2 = tl2Var2.k();
            byte[] bArr2 = zn9.a;
            if (linkedHashMap.isEmpty()) {
                mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
                mapUnmodifiableMap.getClass();
            } else {
                mapUnmodifiableMap = he2.X;
            }
            df7 df7Var2 = new df7(zg3Var2, "GET", i93VarK2, null, mapUnmodifiableMap);
            f55Var.h0 = zg3Var2;
            f55Var.i0 = z3;
            f55Var.j0 = i;
            f55Var.m0 = 2;
            px1 px1Var2 = w32.a;
            objX0 = rr5.x0(mw1.Z, new tq3(sy5Var2, df7Var2, ek1Var, b2), f55Var);
            if (objX0 != jm1Var) {
                zg3VarC2 = zg3Var2;
                str3 = (String) objX0;
                if (str3 == null) {
                }
                i++;
                i5 = i2;
                z2 = z3;
                b3 = b;
                if (i >= i5) {
                }
            }
            return jm1Var;
        }
        x32.R(objX0);
        try {
            yg3 yg3Var = new yg3();
            yg3Var.f(null, "https://translate.googleapis.com/translate_a/single");
            zg3VarC = yg3Var.c();
        } catch (IllegalArgumentException unused3) {
            zg3VarC = null;
        }
        zg3VarC.getClass();
        yg3 yg3VarF = zg3VarC.f();
        yg3VarF.b("client", "gtx");
        yg3VarF.b("sl", "auto");
        yg3VarF.b("tl", str2);
        yg3VarF.b("dt", z ? "rm" : "t");
        if (z) {
            yg3VarF.b("dt", "t");
        }
        yg3VarF.b("q", str);
        zg3VarC2 = yg3VarF.c();
        i = 0;
        z2 = z;
        if (i >= i5) {
        }
    }

    public void k(cs0 cs0Var, Context context) {
        hq0 hq0Var;
        synchronized (this.Y) {
            this.i0 = cs0Var;
            this.X = context;
            if (cs0Var != null && (hq0Var = cs0Var.n) != null) {
                ScheduledExecutorService scheduledExecutorServiceB = s55.B();
                scheduledExecutorServiceB.getClass();
                hq0Var.n.add(new gq0(this, scheduledExecutorServiceB));
                ((u83) scheduledExecutorServiceB).execute(new cq0(hq0Var, this));
            }
        }
    }

    public boolean l() {
        return ((Boolean) ((e86) this.X).getValue()).booleanValue();
    }

    public boolean m() {
        return ((Boolean) ((e86) this.Z).getValue()).booleanValue();
    }

    public boolean n() {
        return ((Boolean) ((e86) this.k0).getValue()).booleanValue();
    }

    public Map o(yc8 yc8Var) {
        Map mapN0;
        yc8Var.getClass();
        synchronized (this.h0) {
            try {
                Map map = (Map) ((vn) this.i0).get(yc8Var.c());
                mapN0 = map != null ? q65.n0(map) : null;
                if (mapN0 == null) {
                    mapN0 = he2.X;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mapN0;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:114|243|115|(1:117)(1:118)|(1:120)(1:122)|121|253|123|259|124|125|251|126|(1:269)(23:129|245|130|237|131|132|135|(0)|138|(0)(0)|(0)(0)|148|(0)(0)|(0)(0)|159|(0)(0)|(0)(0)|166|(0)(0)|(0)(0)|173|(0)(0)|(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(23:(1:249)|65|(1:67)(1:68)|69|(1:71)(1:72)|247|73|74|257|75|76|264|77|78|239|79|80|241|81|82|83|84|(1:270)(11:87|261|88|89|186|(0)|188|189|190|229|(0)(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(23:249|65|(1:67)(1:68)|69|(1:71)(1:72)|247|73|74|257|75|76|264|77|78|239|79|80|241|81|82|83|84|(1:270)(11:87|261|88|89|186|(0)|188|189|190|229|(0)(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(34:13|14|15|(1:245)|130|237|131|132|135|(1:137)|138|(1:140)(1:144)|(1:146)(1:147)|148|(1:150)(1:152)|(3:154|255|155)(1:158)|159|(1:161)(1:162)|(1:164)(1:165)|166|(1:168)(1:169)|(1:171)(1:172)|173|(1:175)(1:176)|(2:178|(1:180)(9:181|(1:184)(1:185)|186|(2:191|192)|188|189|190|229|(2:232|233)(1:(2:63|(23:249|65|(1:67)(1:68)|69|(1:71)(1:72)|247|73|74|257|75|76|264|77|78|239|79|80|241|81|82|83|84|(1:270)(11:87|261|88|89|186|(0)|188|189|190|229|(0)(0)))(14:114|243|115|(1:117)(1:118)|(1:120)(1:122)|121|253|123|259|124|125|251|126|(1:269)(23:129|245|130|237|131|132|135|(0)|138|(0)(0)|(0)(0)|148|(0)(0)|(0)(0)|159|(0)(0)|(0)(0)|166|(0)(0)|(0)(0)|173|(0)(0)|(0))))(2:58|(2:60|128)(3:61|62|(0)(0))))))|182|(0)(0)|186|(0)|188|189|190|229|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x020c, code lost:
    
        r5 = r22;
        r1 = r23;
        r3 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0210, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0211, code lost:
    
        r5 = r22;
        r1 = r23;
        r3 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0215, code lost:
    
        r20 = r7;
        r10 = r13;
        r7 = r1;
        r13 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x021a, code lost:
    
        r1 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x021d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x021e, code lost:
    
        r20 = r7;
        r10 = r13;
        r7 = r1;
        r13 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0223, code lost:
    
        r1 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0226, code lost:
    
        r20 = r7;
        r10 = r13;
        r7 = r1;
        r13 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x022c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x022d, code lost:
    
        r20 = r7;
        r10 = r13;
        r7 = r1;
        r13 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x02a5, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02a6, code lost:
    
        r11 = new defpackage.tg7(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x034a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x034c, code lost:
    
        r19 = r7;
        r16 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0352, code lost:
    
        r4 = r7;
        r7 = r3;
        r3 = r9;
        r9 = r4;
        r4 = r11;
        r6 = r12;
        r12 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x035b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x035c, code lost:
    
        r19 = r7;
        r16 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0362, code lost:
    
        r4 = r7;
        r7 = r3;
        r3 = r9;
        r9 = r4;
        r4 = r11;
        r6 = r12;
        r12 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x036b, code lost:
    
        r19 = r7;
        r16 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0372, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0373, code lost:
    
        r19 = r7;
        r16 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0378, code lost:
    
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0396, code lost:
    
        return new defpackage.z45(defpackage.qe9.j0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x03a4, code lost:
    
        if (r0 != 400) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x03a8, code lost:
    
        r6 = r4;
        r0 = r7;
        r4 = r8;
        r8 = r13;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x03ad, code lost:
    
        if (400 > r0) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x03be, code lost:
    
        return new defpackage.z45(r20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x03bf, code lost:
    
        r1 = r20;
        r0 = r6;
        r6 = r4;
        r4 = r8;
        r8 = r0;
        r0 = r7;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0164, code lost:
    
        r11 = r6;
        r15 = r10;
        r14 = r12;
        r10 = r2;
        r12 = r8;
        r2 = r9;
        r9 = r3;
        r8 = r4;
        r3 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01e7, code lost:
    
        r10 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01e9, code lost:
    
        r4 = r11;
        r6 = r12;
        r16 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01ee, code lost:
    
        r12 = r7;
        r7 = r3;
        r3 = r9;
        r9 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01f5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01f6, code lost:
    
        r10 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01f8, code lost:
    
        r4 = r11;
        r6 = r12;
        r16 = r13;
        r13 = 0;
        r12 = r7;
        r7 = r3;
        r3 = r9;
        r9 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0204, code lost:
    
        r10 = r19;
        r4 = r11;
        r6 = r12;
        r16 = r13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0058: MOVE (r7 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]) (LINE:89), block:B:16:0x0056 */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0065: MOVE (r7 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]) (LINE:102), block:B:19:0x0063 */
    /* JADX WARN: Path cross not found for [B:114:0x0242, B:249:0x0166], limit reached: 266 */
    /* JADX WARN: Path cross not found for [B:178:0x0318, B:182:0x0324], limit reached: 266 */
    /* JADX WARN: Path cross not found for [B:182:0x0324, B:178:0x0318], limit reached: 266 */
    /* JADX WARN: Path cross not found for [B:249:0x0166, B:114:0x0242], limit reached: 266 */
    /* JADX WARN: Path cross not found for [B:42:0x00ef, B:35:0x00da], limit reached: 266 */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02b4 A[Catch: IOException -> 0x02b7, y45 -> 0x02ba, TryCatch #27 {y45 -> 0x02ba, IOException -> 0x02b7, blocks: (B:130:0x0299, B:135:0x02ab, B:138:0x02b0, B:140:0x02b4, B:146:0x02c1, B:148:0x02cc, B:150:0x02d0, B:134:0x02a6, B:131:0x029b), top: B:245:0x0299, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02c1 A[Catch: IOException -> 0x02b7, y45 -> 0x02ba, TryCatch #27 {y45 -> 0x02ba, IOException -> 0x02b7, blocks: (B:130:0x0299, B:135:0x02ab, B:138:0x02b0, B:140:0x02b4, B:146:0x02c1, B:148:0x02cc, B:150:0x02d0, B:134:0x02a6, B:131:0x029b), top: B:245:0x0299, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02d0 A[Catch: IOException -> 0x02b7, y45 -> 0x02ba, TRY_LEAVE, TryCatch #27 {y45 -> 0x02ba, IOException -> 0x02b7, blocks: (B:130:0x0299, B:135:0x02ab, B:138:0x02b0, B:140:0x02b4, B:146:0x02c1, B:148:0x02cc, B:150:0x02d0, B:134:0x02a6, B:131:0x029b), top: B:245:0x0299, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02e8 A[Catch: y45 -> 0x02df, IOException -> 0x038b, TryCatch #22 {y45 -> 0x02df, IOException -> 0x038b, blocks: (B:155:0x02d7, B:159:0x02e4, B:161:0x02e8, B:164:0x02ee, B:166:0x02f9, B:168:0x02fd, B:171:0x0303, B:173:0x030e, B:175:0x0312, B:178:0x0318, B:181:0x031f, B:186:0x032b, B:191:0x033c), top: B:255:0x02d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02ee A[Catch: y45 -> 0x02df, IOException -> 0x038b, TryCatch #22 {y45 -> 0x02df, IOException -> 0x038b, blocks: (B:155:0x02d7, B:159:0x02e4, B:161:0x02e8, B:164:0x02ee, B:166:0x02f9, B:168:0x02fd, B:171:0x0303, B:173:0x030e, B:175:0x0312, B:178:0x0318, B:181:0x031f, B:186:0x032b, B:191:0x033c), top: B:255:0x02d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02fd A[Catch: y45 -> 0x02df, IOException -> 0x038b, TryCatch #22 {y45 -> 0x02df, IOException -> 0x038b, blocks: (B:155:0x02d7, B:159:0x02e4, B:161:0x02e8, B:164:0x02ee, B:166:0x02f9, B:168:0x02fd, B:171:0x0303, B:173:0x030e, B:175:0x0312, B:178:0x0318, B:181:0x031f, B:186:0x032b, B:191:0x033c), top: B:255:0x02d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0303 A[Catch: y45 -> 0x02df, IOException -> 0x038b, TryCatch #22 {y45 -> 0x02df, IOException -> 0x038b, blocks: (B:155:0x02d7, B:159:0x02e4, B:161:0x02e8, B:164:0x02ee, B:166:0x02f9, B:168:0x02fd, B:171:0x0303, B:173:0x030e, B:175:0x0312, B:178:0x0318, B:181:0x031f, B:186:0x032b, B:191:0x033c), top: B:255:0x02d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0312 A[Catch: y45 -> 0x02df, IOException -> 0x038b, TryCatch #22 {y45 -> 0x02df, IOException -> 0x038b, blocks: (B:155:0x02d7, B:159:0x02e4, B:161:0x02e8, B:164:0x02ee, B:166:0x02f9, B:168:0x02fd, B:171:0x0303, B:173:0x030e, B:175:0x0312, B:178:0x0318, B:181:0x031f, B:186:0x032b, B:191:0x033c), top: B:255:0x02d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0318 A[Catch: y45 -> 0x02df, IOException -> 0x038b, TryCatch #22 {y45 -> 0x02df, IOException -> 0x038b, blocks: (B:155:0x02d7, B:159:0x02e4, B:161:0x02e8, B:164:0x02ee, B:166:0x02f9, B:168:0x02fd, B:171:0x0303, B:173:0x030e, B:175:0x0312, B:178:0x0318, B:181:0x031f, B:186:0x032b, B:191:0x033c), top: B:255:0x02d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x033c A[Catch: y45 -> 0x02df, IOException -> 0x038b, TRY_LEAVE, TryCatch #22 {y45 -> 0x02df, IOException -> 0x038b, blocks: (B:155:0x02d7, B:159:0x02e4, B:161:0x02e8, B:164:0x02ee, B:166:0x02f9, B:168:0x02fd, B:171:0x0303, B:173:0x030e, B:175:0x0312, B:178:0x0318, B:181:0x031f, B:186:0x032b, B:191:0x033c), top: B:255:0x02d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0166 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v42, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v44, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v46, types: [v13] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [x34] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20, types: [x34] */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24, types: [x34] */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28, types: [c44] */
    /* JADX WARN: Type inference failed for: r11v53 */
    /* JADX WARN: Type inference failed for: r11v55 */
    /* JADX WARN: Type inference failed for: r11v57 */
    /* JADX WARN: Type inference failed for: r11v59 */
    /* JADX WARN: Type inference failed for: r11v61 */
    /* JADX WARN: Type inference failed for: r14v28, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v46 */
    /* JADX WARN: Type inference failed for: r9v47 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0146 -> B:62:0x0151). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object p(ArrayList arrayList, ze9 ze9Var, i55 i55Var, fk1 fk1Var) {
        g55 g55Var;
        StringBuilder sb;
        int i;
        String str;
        int i2;
        boolean z;
        int i3;
        int i4;
        ze9 ze9Var2;
        g55 g55Var2;
        ArrayList arrayList2;
        i55 i55Var2;
        qe9 qe9Var;
        jm1 jm1Var;
        ArrayList arrayList3;
        int i5;
        int i6;
        boolean z2;
        String str2;
        g55 g55Var3;
        y45 e;
        int i7;
        int i8;
        boolean z3;
        ze9 ze9Var3;
        w13 w13Var;
        String str3;
        ArrayList arrayList4;
        StringBuilder sb2;
        String string;
        i55 i55Var3;
        int i9;
        int i10;
        ?? r10;
        int i11;
        boolean z4;
        int i12;
        ArrayList arrayList5;
        int i13;
        int i14;
        ArrayList arrayList6;
        int i15;
        int i16;
        boolean z5;
        String str4;
        ze9 ze9Var4;
        i55 i55Var4;
        ArrayList arrayListT;
        Object obj;
        String strA;
        ze9 ze9Var5;
        i55 i55Var5;
        boolean z6;
        ze9 ze9Var6;
        i55 i55Var6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        lu1 lu1Var = this;
        if (fk1Var instanceof g55) {
            g55Var = (g55) fk1Var;
            int i17 = g55Var.t0;
            i6 = Integer.MIN_VALUE;
            i5 = i17 & Integer.MIN_VALUE;
            if (i5 != 0) {
                g55Var.t0 = i17 - Integer.MIN_VALUE;
            } else {
                g55Var = new g55(lu1Var, fk1Var);
            }
        }
        Object obj2 = g55Var.r0;
        int i18 = g55Var.t0;
        qe9 qe9Var2 = qe9.i0;
        ?? r8 = 3;
        ?? r82 = 3;
        ?? r9 = 2;
        ?? r92 = 2;
        jm1 jm1Var2 = jm1.X;
        if (i18 == 0) {
            sb = null;
            x32.R(obj2);
            ye9 ye9Var = ze9Var.a;
            String str5 = ye9Var == ye9.n0 ? ze9Var.c : ye9Var.Z;
            str5.getClass();
            String string2 = rp8.D0(str5).toString();
            if (string2.length() > 8 && zp8.N(string2, "https://", true)) {
                for (int i19 = 0; i19 < string2.length(); i19++) {
                    if (!y76.L(string2.charAt(i19))) {
                    }
                }
                if (string2 != null) {
                    return new z45(qe9Var2);
                }
                int i20 = ze9Var.a != ye9.n0 ? 1 : 0;
                boolean zR = rp8.R(string2, "api.openai.com", false);
                i = i20 != 0 ? 2 : 3;
                str = string2;
                i2 = i20;
                z = zR;
                i3 = 1;
                i4 = 0;
                ze9Var2 = ze9Var;
                g55Var2 = g55Var;
                arrayList2 = arrayList;
                i55Var2 = i55Var;
                if (i4 >= i) {
                }
            }
            string2 = null;
            if (string2 != null) {
            }
        } else if (i18 != 1) {
            try {
            } catch (y45 e2) {
                e = e2;
                qe9Var = qe9Var2;
                arrayList3 = arrayList8;
                jm1Var = jm1Var2;
                z2 = z3;
                i7 = 0;
                str2 = r82;
                g55Var3 = g55Var;
                i55Var3 = r92;
                i9 = e.X;
                if (i9 != 401) {
                }
                return new z45(qe9.X);
            } catch (IOException unused) {
                qe9Var = qe9Var2;
                arrayList3 = arrayList7;
                jm1Var = jm1Var2;
                z2 = z3;
                str2 = r8;
                g55Var3 = g55Var;
                i55Var4 = r9;
                if (i18 == i6 - 1) {
                }
                int i21 = i5;
                i = i6;
                g55Var2 = g55Var3;
                i3 = i21;
                arrayList2 = arrayList3;
                i55 i55Var7 = i55Var4;
                qe9 qe9Var3 = qe9Var;
                i55 i55Var8 = i55Var7;
                i4 = i18 + 1;
                qe9Var2 = qe9Var3;
                i55Var2 = i55Var8;
                jm1Var2 = jm1Var;
                ze9Var2 = ze9Var3;
                str = str2;
                i2 = i8;
                z = z2;
                sb = null;
                if (i4 >= i) {
                }
            }
            if (i18 == 2) {
                i18 = g55Var.p0;
                i6 = g55Var.o0;
                i5 = g55Var.n0;
                z3 = g55Var.q0;
                i8 = g55Var.m0;
                sb2 = g55Var.l0;
                String str6 = g55Var.k0;
                w13 w13Var2 = g55Var.j0;
                ze9Var3 = g55Var.i0;
                ?? r102 = g55Var.h0;
                x32.R(obj2);
                qe9Var = qe9Var2;
                arrayList4 = r102;
                jm1Var = jm1Var2;
                str3 = str6;
                w13Var = w13Var2;
                string = sb2.toString();
                arrayList3 = arrayList4;
                z2 = z3;
                i7 = 0;
                str2 = str3;
                g55Var3 = g55Var;
                r9 = w13Var;
                arrayListT = lu1Var.t(string);
                i55Var4 = r9;
                if (arrayListT != null) {
                }
                int i212 = i5;
                i = i6;
                g55Var2 = g55Var3;
                i3 = i212;
                arrayList2 = arrayList3;
                i55 i55Var72 = i55Var4;
                qe9 qe9Var32 = qe9Var;
                i55 i55Var82 = i55Var72;
                i4 = i18 + 1;
                qe9Var2 = qe9Var32;
                i55Var2 = i55Var82;
                jm1Var2 = jm1Var;
                ze9Var2 = ze9Var3;
                str = str2;
                i2 = i8;
                z = z2;
                sb = null;
                if (i4 >= i) {
                }
            } else {
                if (i18 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i18 = g55Var.p0;
                i6 = g55Var.o0;
                i5 = g55Var.n0;
                boolean z7 = g55Var.q0;
                i8 = g55Var.m0;
                String str7 = g55Var.k0;
                v13 v13Var = g55Var.j0;
                ze9Var3 = g55Var.i0;
                ?? r103 = g55Var.h0;
                x32.R(obj2);
                Object objX0 = obj2;
                qe9Var = qe9Var2;
                arrayList3 = r103;
                jm1Var = jm1Var2;
                z2 = z7;
                String str8 = null;
                str2 = str7;
                g55Var3 = g55Var;
                r9 = v13Var;
                try {
                } catch (y45 e3) {
                    e = e3;
                    i7 = 0;
                    i55Var3 = r9;
                    i9 = e.X;
                    if (i9 != 401) {
                    }
                    return new z45(qe9.X);
                } catch (IOException unused2) {
                    i55Var4 = r9;
                    if (i18 == i6 - 1) {
                    }
                    int i2122 = i5;
                    i = i6;
                    g55Var2 = g55Var3;
                    i3 = i2122;
                    arrayList2 = arrayList3;
                    i55 i55Var722 = i55Var4;
                    qe9 qe9Var322 = qe9Var;
                    i55 i55Var822 = i55Var722;
                    i4 = i18 + 1;
                    qe9Var2 = qe9Var322;
                    i55Var2 = i55Var822;
                    jm1Var2 = jm1Var;
                    ze9Var2 = ze9Var3;
                    str = str2;
                    i2 = i8;
                    z = z2;
                    sb = null;
                    if (i4 >= i) {
                    }
                }
                Object objD = ((p34) lu1Var.j0).d((String) objX0);
                boolean z8 = objD instanceof tg7;
                Object obj3 = objD;
                if (z8) {
                    obj3 = str8;
                }
                ?? r11 = !(obj3 instanceof x34) ? (x34) obj3 : str8;
                Object obj4 = r11 == null ? (h34) r11.get("choices") : str8;
                ?? r112 = !(obj4 instanceof w24) ? (w24) obj4 : str8;
                if (r112 == null) {
                    i7 = 0;
                    try {
                    } catch (y45 e4) {
                        e = e4;
                        i55Var3 = r9;
                        i9 = e.X;
                        if (i9 != 401) {
                        }
                        return new z45(qe9.X);
                    } catch (IOException unused3) {
                        i55Var4 = r9;
                        if (i18 == i6 - 1) {
                        }
                        int i21222 = i5;
                        i = i6;
                        g55Var2 = g55Var3;
                        i3 = i21222;
                        arrayList2 = arrayList3;
                        i55 i55Var7222 = i55Var4;
                        qe9 qe9Var3222 = qe9Var;
                        i55 i55Var8222 = i55Var7222;
                        i4 = i18 + 1;
                        qe9Var2 = qe9Var3222;
                        i55Var2 = i55Var8222;
                        jm1Var2 = jm1Var;
                        ze9Var2 = ze9Var3;
                        str = str2;
                        i2 = i8;
                        z = z2;
                        sb = null;
                        if (i4 >= i) {
                        }
                    }
                    obj = (h34) i81.M0(0, r112);
                } else {
                    i7 = 0;
                    obj = str8;
                }
                ?? r113 = !(obj instanceof x34) ? (x34) obj : str8;
                Object obj5 = r113 == null ? (h34) r113.get("message") : str8;
                ?? r114 = !(obj5 instanceof x34) ? (x34) obj5 : str8;
                Object obj6 = r114 == null ? (h34) r114.get("content") : str8;
                ?? r115 = !(obj6 instanceof c44) ? (c44) obj6 : str8;
                if (r115 != null) {
                    cq3 cq3Var = i34.a;
                    if (!(r115 instanceof u34)) {
                        strA = r115.a();
                        if (strA != null) {
                            string = "";
                            r9 = r9;
                        } else {
                            string = strA;
                            r9 = r9;
                        }
                        arrayListT = lu1Var.t(string);
                        i55Var4 = r9;
                        if (arrayListT != null) {
                            return new a55(s(arrayList3.size(), arrayListT));
                        }
                        int i212222 = i5;
                        i = i6;
                        g55Var2 = g55Var3;
                        i3 = i212222;
                        arrayList2 = arrayList3;
                        i55 i55Var72222 = i55Var4;
                        qe9 qe9Var32222 = qe9Var;
                        i55 i55Var82222 = i55Var72222;
                        i4 = i18 + 1;
                        qe9Var2 = qe9Var32222;
                        i55Var2 = i55Var82222;
                        jm1Var2 = jm1Var;
                        ze9Var2 = ze9Var3;
                        str = str2;
                        i2 = i8;
                        z = z2;
                        sb = null;
                        if (i4 >= i) {
                            return new z45(qe9Var2);
                        }
                        if (i4 <= 0 || i2 != 0) {
                            i10 = i;
                            i8 = i2;
                            str2 = str;
                            r10 = i55Var2;
                            i11 = i3;
                            z4 = z;
                            i12 = i4;
                            g55Var3 = g55Var2;
                            arrayList5 = arrayList2;
                            if (i8 != 0) {
                                try {
                                } catch (y45 e5) {
                                    e = e5;
                                    qe9Var = qe9Var2;
                                    ze9Var5 = ze9Var2;
                                    i55Var5 = r10;
                                    jm1Var = jm1Var2;
                                    z6 = z4;
                                } catch (IOException unused4) {
                                    qe9Var = qe9Var2;
                                    ze9Var5 = ze9Var2;
                                    i55Var5 = r10;
                                    jm1Var = jm1Var2;
                                    z6 = z4;
                                }
                                StringBuilder sb3 = new StringBuilder();
                                sy5 sy5Var = (sy5) lu1Var.i0;
                                i55 i55Var9 = r10;
                                df7 df7VarR = r(str2, lu1Var, ze9Var2, q(ze9Var2, z4, arrayList5, i8 != 0, lu1Var, i11 != 0));
                                boolean z9 = z4;
                                jm1 jm1Var3 = jm1Var2;
                                z6 = z9;
                                qe9Var = qe9Var2;
                                ze9Var5 = ze9Var2;
                                ArrayList arrayList9 = arrayList5;
                                cj cjVar = new cj((Object) this, (Object) sb3, (Object) i55Var9, (Object) arrayList9, (ek1) null, (byte) 14);
                                lu1Var = this;
                                i55Var5 = i55Var9;
                                arrayList5 = arrayList9;
                                g55Var3.h0 = arrayList5;
                                g55Var3.i0 = ze9Var5;
                                g55Var3.j0 = i55Var5;
                                g55Var3.k0 = str2;
                                g55Var3.l0 = sb3;
                                g55Var3.m0 = i8;
                                g55Var3.q0 = z6;
                                g55Var3.n0 = i11;
                                g55Var3.o0 = i10;
                                g55Var3.p0 = i12;
                                g55Var3.t0 = 2;
                                jm1Var = jm1Var3;
                                if (lu1Var.A(sy5Var, df7VarR, cjVar, g55Var3) == jm1Var) {
                                    return jm1Var;
                                }
                                int i22 = i12;
                                w13Var = i55Var5;
                                arrayList4 = arrayList5;
                                i18 = i22;
                                sb2 = sb3;
                                g55Var = g55Var3;
                                i6 = i10;
                                i5 = i11;
                                str3 = str2;
                                ze9Var3 = ze9Var5;
                                z3 = z6;
                                try {
                                } catch (y45 e6) {
                                    e = e6;
                                    arrayList3 = arrayList4;
                                    r82 = str3;
                                    r92 = w13Var;
                                    z2 = z3;
                                    i7 = 0;
                                    str2 = r82;
                                    g55Var3 = g55Var;
                                    i55Var3 = r92;
                                    i9 = e.X;
                                    if (i9 != 401) {
                                    }
                                    return new z45(qe9.X);
                                } catch (IOException unused5) {
                                    arrayList3 = arrayList4;
                                    r8 = str3;
                                    r9 = w13Var;
                                    z2 = z3;
                                    str2 = r8;
                                    g55Var3 = g55Var;
                                    i55Var4 = r9;
                                    if (i18 == i6 - 1) {
                                    }
                                    int i2122222 = i5;
                                    i = i6;
                                    g55Var2 = g55Var3;
                                    i3 = i2122222;
                                    arrayList2 = arrayList3;
                                    i55 i55Var722222 = i55Var4;
                                    qe9 qe9Var322222 = qe9Var;
                                    i55 i55Var822222 = i55Var722222;
                                    i4 = i18 + 1;
                                    qe9Var2 = qe9Var322222;
                                    i55Var2 = i55Var822222;
                                    jm1Var2 = jm1Var;
                                    ze9Var2 = ze9Var3;
                                    str = str2;
                                    i2 = i8;
                                    z = z2;
                                    sb = null;
                                    if (i4 >= i) {
                                    }
                                }
                                string = sb2.toString();
                                arrayList3 = arrayList4;
                                z2 = z3;
                                i7 = 0;
                                str2 = str3;
                                g55Var3 = g55Var;
                                r9 = w13Var;
                                arrayListT = lu1Var.t(string);
                                i55Var4 = r9;
                                if (arrayListT != null) {
                                }
                                int i21222222 = i5;
                                i = i6;
                                g55Var2 = g55Var3;
                                i3 = i21222222;
                                arrayList2 = arrayList3;
                                i55 i55Var7222222 = i55Var4;
                                qe9 qe9Var3222222 = qe9Var;
                                i55 i55Var8222222 = i55Var7222222;
                                i4 = i18 + 1;
                                qe9Var2 = qe9Var3222222;
                                i55Var2 = i55Var8222222;
                                jm1Var2 = jm1Var;
                                ze9Var2 = ze9Var3;
                                str = str2;
                                i2 = i8;
                                z = z2;
                                sb = null;
                                if (i4 >= i) {
                                }
                            } else {
                                qe9Var = qe9Var2;
                                ze9 ze9Var7 = ze9Var2;
                                i55 i55Var10 = r10;
                                jm1Var = jm1Var2;
                                boolean z10 = z4;
                                try {
                                } catch (y45 e7) {
                                    e = e7;
                                    ze9Var6 = ze9Var7;
                                    z2 = z10;
                                    i7 = 0;
                                    i55Var6 = i55Var10;
                                } catch (IOException unused6) {
                                    ze9Var6 = ze9Var7;
                                    z2 = z10;
                                    i55Var6 = i55Var10;
                                }
                                sy5 sy5Var2 = (sy5) lu1Var.h0;
                                i55Var6 = i55Var10;
                                df7 df7VarR2 = r(str2, lu1Var, ze9Var7, q(ze9Var7, z10, arrayList5, i8 != 0, lu1Var, i11 != 0));
                                g55Var3.h0 = arrayList5;
                                g55Var3.i0 = ze9Var7;
                                g55Var3.j0 = i55Var6;
                                g55Var3.k0 = str2;
                                g55Var3.l0 = null;
                                g55Var3.m0 = i8;
                                g55Var3.q0 = z10;
                                g55Var3.n0 = i11;
                                g55Var3.o0 = i10;
                                g55Var3.p0 = i12;
                                g55Var3.t0 = 3;
                                px1 px1Var = w32.a;
                                ze9Var6 = ze9Var7;
                                z2 = z10;
                                str8 = null;
                                objX0 = rr5.x0(mw1.Z, new tq3(sy5Var2, df7VarR2, false ? 1 : 0, (byte) 2), g55Var3);
                                if (objX0 == jm1Var) {
                                    return jm1Var;
                                }
                                arrayList3 = arrayList5;
                                i18 = i12;
                                r9 = i55Var6;
                                i6 = i10;
                                i5 = i11;
                                ze9Var3 = ze9Var6;
                                Object objD2 = ((p34) lu1Var.j0).d((String) objX0);
                                boolean z82 = objD2 instanceof tg7;
                                Object obj32 = objD2;
                                if (z82) {
                                }
                                if (!(obj32 instanceof x34)) {
                                }
                                if (r11 == null) {
                                }
                                if (!(obj4 instanceof w24)) {
                                }
                                if (r112 == null) {
                                }
                                if (!(obj instanceof x34)) {
                                }
                                if (r113 == null) {
                                }
                                if (!(obj5 instanceof x34)) {
                                }
                                if (r114 == null) {
                                }
                                if (!(obj6 instanceof c44)) {
                                }
                                if (r115 != null) {
                                }
                            }
                        } else {
                            g55Var2.h0 = arrayList2;
                            g55Var2.i0 = ze9Var2;
                            g55Var2.j0 = i55Var2;
                            g55Var2.k0 = str;
                            g55Var2.l0 = sb;
                            g55Var2.m0 = i2;
                            g55Var2.q0 = z;
                            g55Var2.n0 = i3;
                            g55Var2.o0 = i;
                            g55Var2.p0 = i4;
                            g55Var2.t0 = 1;
                            if (s38.z0(i4 * 1000, g55Var2) == jm1Var2) {
                                return jm1Var2;
                            }
                            int i23 = i2;
                            r10 = i55Var2;
                            g55Var = g55Var2;
                            i13 = i3;
                            i14 = i23;
                            arrayList6 = arrayList2;
                            i15 = i4;
                            i16 = i;
                            z5 = z;
                            str4 = str;
                            ze9Var4 = ze9Var2;
                            i10 = i16;
                            i8 = i14;
                            ze9Var2 = ze9Var4;
                            arrayList5 = arrayList6;
                            g55Var3 = g55Var;
                            i11 = i13;
                            z4 = z5;
                            str2 = str4;
                            i12 = i15;
                            if (i8 != 0) {
                            }
                        }
                    }
                }
                strA = str8;
                if (strA != null) {
                }
                arrayListT = lu1Var.t(string);
                i55Var4 = r9;
                if (arrayListT != null) {
                }
                int i212222222 = i5;
                i = i6;
                g55Var2 = g55Var3;
                i3 = i212222222;
                arrayList2 = arrayList3;
                i55 i55Var72222222 = i55Var4;
                qe9 qe9Var32222222 = qe9Var;
                i55 i55Var82222222 = i55Var72222222;
                i4 = i18 + 1;
                qe9Var2 = qe9Var32222222;
                i55Var2 = i55Var82222222;
                jm1Var2 = jm1Var;
                ze9Var2 = ze9Var3;
                str = str2;
                i2 = i8;
                z = z2;
                sb = null;
                if (i4 >= i) {
                }
            }
        } else {
            i15 = g55Var.p0;
            i16 = g55Var.o0;
            i13 = g55Var.n0;
            z5 = g55Var.q0;
            i14 = g55Var.m0;
            str4 = g55Var.k0;
            r10 = g55Var.j0;
            ze9Var4 = g55Var.i0;
            ?? r14 = g55Var.h0;
            x32.R(obj2);
            arrayList6 = r14;
            i10 = i16;
            i8 = i14;
            ze9Var2 = ze9Var4;
            arrayList5 = arrayList6;
            g55Var3 = g55Var;
            i11 = i13;
            z4 = z5;
            str2 = str4;
            i12 = i15;
            if (i8 != 0) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList t(String str) {
        Object tg7Var;
        w24 w24Var;
        String strA;
        Object next;
        String string = rp8.D0(str).toString();
        if (string.length() == 0) {
            return null;
        }
        int i = 0;
        if (zp8.N(string, "```", false)) {
            String strT0 = rp8.t0('\n', string, string);
            int iH0 = rp8.h0(strT0, "```", 6);
            if (iH0 != -1) {
                strT0 = strT0.substring(0, iH0);
            }
            string = rp8.D0(strT0).toString();
        }
        try {
            tg7Var = ((p34) this.j0).d(string);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        h34 h34Var = (h34) tg7Var;
        if (h34Var instanceof x34) {
            x34 x34Var = (x34) h34Var;
            Object obj = x34Var.get("lines");
            w24Var = obj instanceof w24 ? (w24) obj : null;
            if (w24Var == null) {
                Iterator it = x34Var.X.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((h34) next) instanceof w24) {
                        break;
                    }
                }
                w24Var = next instanceof w24 ? (w24) next : null;
            }
        } else if (h34Var instanceof w24) {
            w24Var = (w24) h34Var;
        }
        if (w24Var != null) {
            ArrayList arrayList = new ArrayList(j81.r0(w24Var, 10));
            for (h34 h34Var2 : w24Var.X) {
                c44 c44Var = h34Var2 instanceof c44 ? (c44) h34Var2 : null;
                if (c44Var != null) {
                    cq3 cq3Var = i34.a;
                    strA = c44Var instanceof u34 ? null : c44Var.a();
                }
                arrayList.add(strA);
            }
            return arrayList;
        }
        List listR0 = rp8.r0(string, new char[]{'\n'});
        ArrayList arrayList2 = new ArrayList(j81.r0(listR0, 10));
        Iterator it2 = listR0.iterator();
        while (it2.hasNext()) {
            um2.u((String) it2.next(), arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            if (((String) obj2).length() > 0) {
                arrayList3.add(obj2);
            }
        }
        if (arrayList3.isEmpty()) {
            return null;
        }
        return arrayList3;
    }

    public void v() {
        ((a86) this.Y).i(1.0f);
        e86 e86Var = (e86) this.X;
        Boolean bool = Boolean.FALSE;
        e86Var.setValue(bool);
        ((a86) this.h0).i(1.0f);
        ((e86) this.Z).setValue(bool);
        ((e86) this.j0).setValue(new qd9(ut8.a(0.5f, 0.5f)));
        ((e86) this.i0).setValue(bool);
        ((e86) this.l0).setValue(new p81(0L));
        ((e86) this.k0).setValue(bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.lang.Object] */
    public oq0 w(oq0 oq0Var) {
        Object next;
        qh4 qh4Var;
        oq0 oq0VarD;
        String str;
        qh4 next2;
        qh4 next3;
        Object next4;
        Integer num = oq0Var.c;
        if (num == null) {
            return oq0Var;
        }
        int iIntValue = num.intValue();
        Trace.beginSection(or8.o("CX:getAvailableCameraInfos"));
        try {
            ArrayList arrayList = new ArrayList();
            cs0 cs0Var = (cs0) this.i0;
            cs0Var.getClass();
            Iterator it = cs0Var.a.c().iterator();
            while (it.hasNext()) {
                yo0 yo0VarB = ((ep0) it.next()).b();
                yo0VarB.getClass();
                arrayList.add(yo0VarB);
            }
            Trace.endSection();
            List<yo0> listA = oq0Var.a(arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (yo0 yo0Var : listA) {
                yo0Var.getClass();
                arrayList2.add(new qh4(yo0Var, false, null, null));
            }
            for (yo0 yo0Var2 : listA) {
                for (yo0 yo0Var3 : yo0Var2.n()) {
                    String strI = yo0Var3.d().b;
                    if (strI == null) {
                        cp0 cp0Var = yo0Var3 instanceof cp0 ? (cp0) yo0Var3 : null;
                        strI = cp0Var != null ? cp0Var.i() : null;
                    }
                    arrayList2.add(new qh4(yo0Var3, true, yo0Var2, strI));
                }
            }
            List listK1 = i81.k1(arrayList2, new d12((byte) 23));
            if (iIntValue == 0) {
                Iterator it2 = listK1.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    if (((qh4) next).a.I() < 1.0f) {
                        break;
                    }
                }
                qh4Var = (qh4) next;
            } else if (iIntValue == 1) {
                Iterator it3 = listK1.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next2 = 0;
                        break;
                    }
                    next2 = it3.next();
                    if (((qh4) next2).a.I() == 1.0f) {
                        break;
                    }
                }
                qh4Var = next2;
            } else if (iIntValue == 2) {
                Iterator it4 = listK1.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        next3 = 0;
                        break;
                    }
                    next3 = it4.next();
                    if (((qh4) next3).a.I() > 1.0f) {
                        break;
                    }
                }
                qh4Var = next3;
            } else if (iIntValue == 3) {
                qh4Var = (qh4) i81.L0(listK1);
            } else if (iIntValue != 4) {
                qh4Var = null;
            } else {
                Iterator it5 = listK1.iterator();
                if (it5.hasNext()) {
                    next4 = it5.next();
                    if (it5.hasNext()) {
                        float fI = ((qh4) next4).a.I();
                        do {
                            Object next5 = it5.next();
                            float fI2 = ((qh4) next5).a.I();
                            if (Float.compare(fI, fI2) < 0) {
                                next4 = next5;
                                fI = fI2;
                            }
                        } while (it5.hasNext());
                    }
                } else {
                    next4 = null;
                }
                qh4Var = (qh4) next4;
            }
            if (qh4Var == null) {
                throw new IllegalArgumentException("No available camera found for requested LensCategory " + iIntValue + " with selector " + oq0Var);
            }
            yo0 yo0Var4 = qh4Var.c;
            if (yo0Var4 == null || (oq0VarD = yo0Var4.d()) == null) {
                oq0VarD = qh4Var.a.d();
                oq0VarD.getClass();
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it6 = oq0Var.a.iterator();
            while (it6.hasNext()) {
                linkedHashSet.add((io0) it6.next());
            }
            Iterator it7 = oq0VarD.a.iterator();
            while (it7.hasNext()) {
                linkedHashSet.add((io0) it7.next());
            }
            if (qh4Var.b) {
                str = qh4Var.d;
                if (str == null) {
                    qi0.n("Physical camera ID cannot be determined");
                    return null;
                }
            } else {
                str = null;
            }
            return new oq0(linkedHashSet, str, null);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object x(yc8 yc8Var, fq2 fq2Var, fe8 fe8Var, fk1 fk1Var) {
        j15 j15Var;
        if (fk1Var instanceof j15) {
            j15Var = (j15) fk1Var;
            int i = j15Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                j15Var.j0 = i - Integer.MIN_VALUE;
            } else {
                j15Var = new j15(this, fk1Var);
            }
        }
        Object objG = j15Var.h0;
        int i2 = j15Var.j0;
        try {
            if (i2 == 0) {
                x32.R(objG);
                j15Var.j0 = 1;
                objG = r55.G(new i15(fe8Var, this, yc8Var, fq2Var, null), j15Var);
                jm1 jm1Var = jm1.X;
                if (objG == jm1Var) {
                    return jm1Var;
                }
            } else {
                if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(objG);
            }
            return (bq2) objG;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return zp2.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x011d A[LOOP:0: B:52:0x0117->B:54:0x011d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0167 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object y(yc8 yc8Var, fq2 fq2Var, fk1 fk1Var) {
        k15 k15Var;
        List list;
        String str;
        ArrayList arrayListS0;
        yc8 yc8Var2;
        ArrayList arrayList;
        String str2;
        ArrayList arrayList2;
        int size;
        List list2;
        Iterator it;
        yc8 yc8Var3 = yc8Var;
        if (fk1Var instanceof k15) {
            k15Var = (k15) fk1Var;
            int i = k15Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                k15Var.m0 = i - Integer.MIN_VALUE;
            } else {
                k15Var = new k15(this, fk1Var);
            }
        }
        Object obj = k15Var.k0;
        jm1 jm1Var = jm1.X;
        int i2 = k15Var.m0;
        int i3 = 0;
        Object[] objArr = 0;
        if (i2 == 0) {
            x32.R(obj);
            Map map = ab9.a;
            String strN = u06.n(ab9.h(yc8Var3.a()), "|", ab9.h(yc8Var3.a));
            synchronized (this.h0) {
                list = (List) ((vn) this.l0).get(strN);
            }
            if (list != null) {
                return list;
            }
            ArrayList arrayListA = fq2Var.a(yc8Var3);
            ArrayList arrayList3 = new ArrayList();
            int size2 = arrayListA.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayListA.get(i4);
                i4++;
                fe8 fe8Var = (fe8) obj2;
                if (((LinkedHashMap) this.Z).containsKey(fe8Var) && fe8Var != fe8.s0) {
                    arrayList3.add(obj2);
                }
            }
            un unVar = new un(arrayList3, this, yc8Var3, (ek1) null);
            k15Var.h0 = yc8Var3;
            k15Var.i0 = strN;
            k15Var.m0 = 1;
            Object objG = r55.G(unVar, k15Var);
            if (objG != jm1Var) {
                str = strN;
                obj = objG;
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList = k15Var.j0;
            str2 = k15Var.i0;
            yc8Var2 = k15Var.h0;
            x32.R(obj);
            de8 de8Var = (de8) obj;
            ae8 ae8Var = !(de8Var instanceof ae8) ? (ae8) de8Var : null;
            list2 = ae8Var != null ? ae8Var.a : null;
            if (list2 == null) {
                list2 = ge2.X;
            }
            ArrayList arrayList4 = new ArrayList(j81.r0(list2, 10));
            it = list2.iterator();
            while (it.hasNext()) {
                arrayList4.add(n72.R(yc8Var2, (ht0) it.next()));
            }
            arrayListS0 = i81.b1(arrayList, arrayList4);
            str = str2;
            arrayList2 = new ArrayList();
            size = arrayListS0.size();
            while (i3 < size) {
                Object obj3 = arrayListS0.get(i3);
                i3++;
                if (!((k67) obj3).a.b.c()) {
                    arrayList2.add(obj3);
                }
            }
            if (!arrayList2.isEmpty()) {
                return arrayList2;
            }
            synchronized (this.h0) {
                ((vn) this.l0).put(str, arrayList2);
            }
            return arrayList2;
        }
        String str3 = k15Var.i0;
        yc8 yc8Var4 = k15Var.h0;
        x32.R(obj);
        str = str3;
        yc8Var3 = yc8Var4;
        arrayListS0 = j81.s0((List) obj);
        if (arrayListS0.size() <= 2) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.Z;
            fe8 fe8Var2 = fe8.s0;
            if (linkedHashMap.containsKey(fe8Var2) && kz7.O(fe8Var2, yc8Var3)) {
                i53 i53Var = new i53(this, yc8Var3, objArr == true ? 1 : 0, (byte) 22);
                k15Var.h0 = yc8Var3;
                k15Var.i0 = str;
                k15Var.j0 = arrayListS0;
                k15Var.m0 = 2;
                Object objX = c0a.x(9000L, i53Var, k15Var);
                if (objX != jm1Var) {
                    yc8Var2 = yc8Var3;
                    arrayList = arrayListS0;
                    obj = objX;
                    str2 = str;
                    de8 de8Var2 = (de8) obj;
                    if (!(de8Var2 instanceof ae8)) {
                    }
                    if (ae8Var != null) {
                    }
                    if (list2 == null) {
                    }
                    ArrayList arrayList42 = new ArrayList(j81.r0(list2, 10));
                    it = list2.iterator();
                    while (it.hasNext()) {
                    }
                    arrayListS0 = i81.b1(arrayList, arrayList42);
                    str = str2;
                }
                return jm1Var;
            }
        }
        arrayList2 = new ArrayList();
        size = arrayListS0.size();
        while (i3 < size) {
        }
        if (!arrayList2.isEmpty()) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void z(int i) {
        mq0 mq0Var;
        cs0 cs0Var = (cs0) this.i0;
        if (cs0Var != null) {
            cs0Var.getClass();
            go0 go0Var = cs0Var.g;
            if (go0Var == null) {
                qi0.p("CameraX not initialized yet.");
                return;
            }
            wn0 wn0Var = (wn0) go0Var.g;
            synchronized (wn0Var.b) {
                wn0Var.e = i;
                mq0Var = wn0Var.c;
            }
            if (mq0Var == null) {
                return;
            }
            wn0Var.f = i == 2;
            Iterator it = mq0Var.c().iterator();
            it.getClass();
            while (it.hasNext()) {
                ep0 ep0Var = (ep0) it.next();
                gp0 gp0Var = ep0Var instanceof gp0 ? (gp0) ep0Var : null;
                if (gp0Var != null) {
                    if (i == 1) {
                        nm9 nm9Var = gp0Var.X;
                        synchronized (nm9Var.l) {
                            nm9Var.p = true;
                        }
                    } else if (i != 2) {
                        continue;
                    } else {
                        nm9 nm9Var2 = gp0Var.X;
                        synchronized (nm9Var2.l) {
                            nm9Var2.p = false;
                        }
                    }
                }
            }
        }
    }

    public lu1(String str, String str2, String str3, Integer num, Integer num2, Integer num3, Integer num4, Long l) {
        str.getClass();
        this.X = str;
        this.Y = str2;
        this.Z = str3;
        this.h0 = num;
        this.i0 = num2;
        this.j0 = num3;
        this.k0 = num4;
        this.l0 = l;
    }

    public lu1(List list, ck1 ck1Var) {
        bv4 bv4Var = new bv4((byte) 11);
        ck1Var.getClass();
        this.X = ck1Var;
        this.Y = bv4Var;
        int iG0 = r65.g0(j81.r0(list, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iG0 < 16 ? 16 : iG0);
        for (Object obj : list) {
            linkedHashMap.put(((o45) obj).getId(), obj);
        }
        this.Z = linkedHashMap;
        this.h0 = new Object();
        int i = 32;
        float f = 0.75f;
        boolean z = true;
        this.i0 = new vn(i, f, z, (byte) 3);
        this.j0 = new vn(i, f, z, (byte) 4);
        this.k0 = new HashMap();
        this.l0 = new vn(i, f, z, (byte) 5);
    }

    public lu1(byte b) {
        switch (b) {
            case 5:
                Boolean bool = Boolean.FALSE;
                this.X = n62.N(bool);
                this.Y = new a86(1.0f);
                this.Z = n62.N(bool);
                this.h0 = new a86(1.0f);
                this.i0 = n62.N(bool);
                this.j0 = n62.N(new qd9(ut8.a(0.5f, 0.5f)));
                this.k0 = n62.N(bool);
                this.l0 = n62.N(new p81(0L));
                break;
            default:
                this.Y = new Object();
                this.h0 = sl3.Z;
                this.k0 = new HashMap();
                this.l0 = new HashSet();
                break;
        }
    }

    public lu1(Context context, ii iiVar, zw8 zw8Var, LogSessionId logSessionId) {
        this.X = context.getApplicationContext();
        this.Y = iiVar;
        this.Z = zw8Var;
        this.h0 = null;
        this.j0 = logSessionId;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        ev5 ev5Var = new ev5(context, (byte) 1);
        ev5Var.h0 = m52.I(Executors.newSingleThreadExecutor());
        ev5Var.i0 = options;
        ev5Var.X = 4096;
        this.i0 = new ds1(ev5Var);
    }

    public lu1(Context context, ii iiVar, cx1 cx1Var, mc0 mc0Var) {
        this.X = context.getApplicationContext();
        this.Y = iiVar;
        this.Z = zw8.a;
        this.h0 = cx1Var;
        this.i0 = mc0Var;
        this.j0 = null;
    }
}
