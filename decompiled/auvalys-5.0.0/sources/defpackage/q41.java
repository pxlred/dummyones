package defpackage;

import android.content.Context;
import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Iterator;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q41 {
    public static final q41 a = new q41();
    public static final sj8 b;
    public static final sj8 c;
    public static final or5 d;
    public static final sw8 e;
    public static volatile m51 f;
    public static volatile long g;
    public static volatile long h;
    public static volatile boolean i;
    public static yi8 j;
    public static boolean k;

    static {
        sj8 sj8VarK = k75.k(Boolean.FALSE);
        b = sj8VarK;
        c = sj8VarK;
        d = new or5();
        e = new sw8(new gs0((byte) 20));
    }

    public static js2 d(bq bqVar) {
        g51 g51VarO = bqVar.a().o();
        js2 js2VarF = l80.F(new m6(new p41((y67) bqVar.e.Z, (byte) 2), (byte) 1));
        lt2 lt2VarR = t32.r(g51VarO.a, new String[]{"song"}, new h11((byte) 7));
        lj7 lj7Var = g51VarO.a;
        byte b2 = 3;
        return l80.F(new kt2(new js2[]{lt2VarR, t32.r(lj7Var, new String[]{"playlist", "playlist_song"}, new h11((byte) 5)), t32.r(lj7Var, new String[]{"album", "artist", "podcast", "lyrics_pick", "speed_dial_pin"}, new h11(b2)), js2VarF, t32.r(lj7Var, new String[]{"play_event"}, new h11((byte) 6))}, new l41(null), b2));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|2|(2:4|(1:6)(1:7))(0)|8|73|(1:(1:(1:(7:13|14|62|63|64|65|66)(2:18|19))(9:20|80|21|22|76|42|43|65|66))(1:29))(2:30|(2:32|33)(3:34|(0)|60))|74|37|78|38|(6:41|76|42|43|65|66)|60|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c4, code lost:
    
        r12 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00c7, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c8, code lost:
    
        r2 = r13;
        r13 = r15;
        r15 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00cd, code lost:
    
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:?, code lost:
    
        throw r12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v3, types: [mr5] */
    /* JADX WARN: Type inference failed for: r15v7, types: [mr5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(bq bqVar, boolean z, fk1 fk1Var) throws Throwable {
        h41 h41Var;
        ?? r15;
        bq bqVar2;
        mr5 mr5Var;
        Exception e2;
        b8 b8Var;
        Context context;
        h11 h11Var;
        bq bqVar3;
        Object c41Var;
        if (fk1Var instanceof h41) {
            h41Var = (h41) fk1Var;
            int i2 = h41Var.m0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                h41Var.m0 = i2 - Integer.MIN_VALUE;
            } else {
                h41Var = new h41(this, fk1Var);
            }
        }
        Object obj = h41Var.k0;
        int i3 = h41Var.m0;
        byte b2 = 1;
        sj8 sj8Var = b;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        try {
            try {
                try {
                    if (i3 == 0) {
                        x32.R(obj);
                        b8 b8Var2 = b8.a;
                        if (!b8.f()) {
                            return d41.a;
                        }
                        h41Var.h0 = bqVar;
                        or5 or5Var = d;
                        h41Var.i0 = or5Var;
                        h41Var.j0 = z;
                        h41Var.m0 = 1;
                        Object objD = or5Var.d(h41Var);
                        r15 = or5Var;
                        if (objD != jm1Var) {
                        }
                        return jm1Var;
                    }
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mr5Var = h41Var.i0;
                            bqVar3 = h41Var.h0;
                            x32.R(obj);
                            c41Var = new c41(m7.p0);
                            Boolean bool = Boolean.FALSE;
                            sj8Var.getClass();
                            sj8Var.n(null, bool);
                            bqVar2 = bqVar3;
                            mr5Var.j(null);
                            c(bqVar2);
                            return c41Var;
                        }
                        boolean z2 = h41Var.j0;
                        mr5 mr5Var2 = h41Var.i0;
                        bqVar2 = h41Var.h0;
                        try {
                            x32.R(obj);
                            z = z2;
                            mr5Var = mr5Var2;
                            try {
                                c41Var = (g41) obj;
                                Boolean bool2 = Boolean.FALSE;
                                sj8Var.getClass();
                                sj8Var.n(null, bool2);
                            } catch (CancellationException e3) {
                                throw e3;
                            } catch (Exception e4) {
                                e2 = e4;
                                Log.w("AuvalysBackup", "backup failed: ".concat(e2.getClass().getSimpleName()));
                                b8Var = b8.a;
                                context = bqVar2.a;
                                h11Var = new h11(b2);
                                h41Var.h0 = bqVar2;
                                h41Var.i0 = mr5Var;
                                h41Var.j0 = z;
                                h41Var.m0 = 3;
                                if (b8Var.g(context, h11Var, h41Var) != jm1Var) {
                                    bqVar3 = bqVar2;
                                    c41Var = new c41(m7.p0);
                                    Boolean bool3 = Boolean.FALSE;
                                    sj8Var.getClass();
                                    sj8Var.n(null, bool3);
                                    bqVar2 = bqVar3;
                                    mr5Var.j(null);
                                    c(bqVar2);
                                    return c41Var;
                                }
                                return jm1Var;
                            }
                        } catch (CancellationException e5) {
                            throw e5;
                        } catch (Exception e6) {
                            e2 = e6;
                            z = z2;
                            mr5Var = mr5Var2;
                            Log.w("AuvalysBackup", "backup failed: ".concat(e2.getClass().getSimpleName()));
                            b8Var = b8.a;
                            context = bqVar2.a;
                            h11Var = new h11(b2);
                            h41Var.h0 = bqVar2;
                            h41Var.i0 = mr5Var;
                            h41Var.j0 = z;
                            h41Var.m0 = 3;
                            if (b8Var.g(context, h11Var, h41Var) != jm1Var) {
                            }
                            return jm1Var;
                        } catch (Throwable th) {
                            th = th;
                            Boolean bool4 = Boolean.FALSE;
                            sj8Var.getClass();
                            sj8Var.n(null, bool4);
                            throw th;
                        }
                        mr5Var.j(null);
                        c(bqVar2);
                        return c41Var;
                    }
                    z = h41Var.j0;
                    mr5 mr5Var3 = h41Var.i0;
                    bq bqVar4 = h41Var.h0;
                    x32.R(obj);
                    r15 = mr5Var3;
                    bqVar = bqVar4;
                    Boolean bool5 = Boolean.TRUE;
                    sj8Var.getClass();
                    sj8Var.n(null, bool5);
                    mj2 mj2Var = (mj2) e.getValue();
                    i6 i6Var = new i6(bqVar, ek1Var, (byte) 6);
                    h41Var.h0 = bqVar;
                    h41Var.i0 = r15;
                    h41Var.j0 = z;
                    h41Var.m0 = 2;
                    Object objX0 = rr5.x0(mj2Var, i6Var, h41Var);
                    if (objX0 != jm1Var) {
                        bqVar2 = bqVar;
                        mr5Var = r15;
                        obj = objX0;
                        c41Var = (g41) obj;
                        Boolean bool22 = Boolean.FALSE;
                        sj8Var.getClass();
                        sj8Var.n(null, bool22);
                        mr5Var.j(null);
                        c(bqVar2);
                        return c41Var;
                    }
                    return jm1Var;
                } catch (Throwable th2) {
                    th = th2;
                    r15.j(null);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            r15 = bqVar;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:167:0x03f8, code lost:
    
        if (r1.g(r6, r9, r2) == r3) goto L168;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x023c A[Catch: all -> 0x003b, g6 -> 0x02db, TRY_ENTER, TryCatch #11 {g6 -> 0x02db, blocks: (B:108:0x023c, B:110:0x028e, B:112:0x0298, B:127:0x02e2, B:141:0x0354, B:142:0x035d, B:143:0x035e, B:144:0x0367), top: B:190:0x023a }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02cd A[Catch: all -> 0x003b, g6 -> 0x02d7, TryCatch #6 {g6 -> 0x02d7, blocks: (B:135:0x0342, B:137:0x034a, B:138:0x034e, B:116:0x02c5, B:118:0x02cd, B:119:0x02d1), top: B:185:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x034a A[Catch: all -> 0x003b, g6 -> 0x02d7, TryCatch #6 {g6 -> 0x02d7, blocks: (B:135:0x0342, B:137:0x034a, B:138:0x034e, B:116:0x02c5, B:118:0x02cd, B:119:0x02d1), top: B:185:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x035e A[Catch: all -> 0x003b, g6 -> 0x02db, TryCatch #11 {g6 -> 0x02db, blocks: (B:108:0x023c, B:110:0x028e, B:112:0x0298, B:127:0x02e2, B:141:0x0354, B:142:0x035d, B:143:0x035e, B:144:0x0367), top: B:190:0x023a }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03d7 A[Catch: all -> 0x0055, TRY_LEAVE, TryCatch #13 {all -> 0x0055, blocks: (B:18:0x004c, B:151:0x0372, B:160:0x038e, B:163:0x03b4, B:166:0x03d7, B:26:0x006c, B:131:0x030e, B:32:0x008b, B:41:0x00d0, B:71:0x017e), top: B:185:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0166 A[Catch: all -> 0x036e, g6 -> 0x0370, TRY_LEAVE, TryCatch #17 {g6 -> 0x0370, all -> 0x036e, blocks: (B:64:0x0153, B:67:0x0166), top: B:195:0x0153 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0197 A[Catch: all -> 0x003b, g6 -> 0x0230, TRY_LEAVE, TryCatch #3 {g6 -> 0x0230, blocks: (B:73:0x0191, B:75:0x0197), top: B:179:0x0191 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0208  */
    /* JADX WARN: Type inference failed for: r0v39, types: [b8] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v10, types: [b8] */
    /* JADX WARN: Type inference failed for: r1v29, types: [fk1, i41] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v6, types: [b8] */
    /* JADX WARN: Type inference failed for: r1v8, types: [b8] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v2, types: [ek1, fk1, i41] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [fk1, i41] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v18, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r4v4, types: [b8] */
    /* JADX WARN: Type inference failed for: r4v40, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r5v21, types: [s5] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v3, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x01e8 -> B:37:0x00b8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(bq bqVar, fk1 fk1Var) throws Throwable {
        ?? i41Var;
        i41 i41Var2;
        int iOrdinal;
        File file;
        long j2;
        long j3;
        Context context;
        Object obj;
        q7 q7Var;
        bq bqVar2;
        m51 m51Var;
        q7 q7Var2;
        bq bqVar3;
        q7 q7Var3;
        Object obj2;
        File file2;
        Object obj3;
        Object objX0;
        Object obj4;
        Context context2;
        m51 m51Var2;
        Iterator it;
        File file3;
        BufferedOutputStream bufferedOutputStream;
        Throwable th;
        Context context3;
        long j4;
        c51 c51Var;
        long j5;
        String str;
        Object obj5;
        long j6;
        Context context4;
        m51 m51Var3;
        File file4;
        i41 i41Var3;
        Object obj6;
        m51 m51Var4;
        long j7;
        c51 c51Var2;
        File file5;
        b8 b8Var;
        h60 h60Var;
        m51 m51Var5;
        File file6;
        i41 i41Var4;
        bq bqVar4 = bqVar;
        if (fk1Var instanceof i41) {
            i41 i41Var5 = (i41) fk1Var;
            int i2 = i41Var5.s0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                i41Var5.s0 = i2 - Integer.MIN_VALUE;
                i41Var = i41Var5;
            } else {
                i41Var = new i41(this, fk1Var);
            }
        }
        ?? r1 = i41Var.q0;
        Object obj7 = jm1.X;
        ?? r4 = i41Var.s0;
        ?? r6 = 1;
        byte b2 = 1;
        ?? r62 = 1;
        ek1 ek1Var = null;
        try {
            try {
                try {
                    try {
                    } catch (g6 e2) {
                        e = e2;
                    }
                } catch (g6 e3) {
                    e = e3;
                }
                switch (r4) {
                    case 0:
                        j2 = 4194304;
                        j3 = 0;
                        x32.R(r1);
                        Context context5 = bqVar4.a;
                        ?? r42 = b8.a;
                        i41Var.h0 = bqVar4;
                        i41Var.i0 = context5;
                        i41Var.s0 = 1;
                        Object objC = r42.c(context5, i41Var);
                        if (objC != obj7) {
                            context = context5;
                            obj = objC;
                            q7Var = (q7) obj;
                            if (q7Var != null) {
                                return d41.a;
                            }
                            m51 m51Var6 = f;
                            if (m51Var6 == null) {
                                js2 js2VarD = d(bqVar4);
                                i41Var.h0 = bqVar4;
                                i41Var.i0 = context;
                                i41Var.j0 = q7Var;
                                i41Var.s0 = 2;
                                Object objU = y12.U(js2VarD, i41Var);
                                if (objU != obj7) {
                                    bqVar3 = bqVar4;
                                    q7Var3 = q7Var;
                                    obj2 = objU;
                                    bqVar2 = bqVar3;
                                    q7Var2 = q7Var3;
                                    m51Var = (m51) obj2;
                                    file2 = new File(context.getCacheDir(), "account-backup.json.gz");
                                    try {
                                        b8 b8Var2 = b8.a;
                                        i41Var.h0 = bqVar2;
                                        i41Var.i0 = context;
                                        i41Var.j0 = q7Var2;
                                        i41Var.k0 = m51Var;
                                        i41Var.l0 = file2;
                                        i41Var.s0 = 3;
                                        obj3 = b8.g;
                                        if (obj3 != null) {
                                            objX0 = obj3;
                                        } else {
                                            px1 px1Var = w32.a;
                                            objX0 = rr5.x0(mw1.Z, new w7(context, ek1Var, (byte) 0), i41Var);
                                        }
                                        if (objX0 != obj7) {
                                            Context context6 = context;
                                            r4 = file2;
                                            obj4 = objX0;
                                            context2 = context6;
                                            String str2 = (String) obj4;
                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                            File file7 = r4;
                                            String str3 = str2;
                                            i41 i41Var6 = i41Var;
                                            File file8 = file7;
                                            m51Var2 = m51Var;
                                            it = h51.b.iterator();
                                            c51 c51Var3 = null;
                                            try {
                                                if (it.hasNext()) {
                                                    int iIntValue = ((Number) it.next()).intValue();
                                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                                    str3.getClass();
                                                    s41 s41Var = new s41();
                                                    s41Var.b = jCurrentTimeMillis2;
                                                    s41Var.c = str3;
                                                    s41Var.a = iIntValue;
                                                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file8), 65536);
                                                    try {
                                                        xd5 xd5Var = new xd5((Object) new qc6(bqVar2, b2), (Object) s41Var, (byte) 11);
                                                        i41Var6.h0 = bqVar2;
                                                        i41Var6.i0 = context2;
                                                        i41Var6.j0 = q7Var2;
                                                        i41Var6.k0 = m51Var2;
                                                        i41Var6.l0 = file8;
                                                        i41Var6.m0 = str3;
                                                        i41Var6.n0 = it;
                                                        i41Var6.o0 = bufferedOutputStream2;
                                                        i41Var6.p0 = jCurrentTimeMillis;
                                                        i41Var6.s0 = 4;
                                                        Object objB = xd5Var.b(bufferedOutputStream2, i41Var6);
                                                        if (objB != obj7) {
                                                            try {
                                                                try {
                                                                    try {
                                                                        j5 = jCurrentTimeMillis;
                                                                        str = str3;
                                                                        bufferedOutputStream = bufferedOutputStream2;
                                                                        file3 = file8;
                                                                        i41Var = i41Var6;
                                                                        obj5 = objB;
                                                                        c51Var2 = (c51) obj5;
                                                                        s38.w0(bufferedOutputStream, null);
                                                                        q7 q7Var4 = q7Var2;
                                                                        if (c51Var2.c > j2) {
                                                                            q7Var2 = q7Var4;
                                                                            c51Var = c51Var2;
                                                                            r1 = i41Var;
                                                                            context3 = context2;
                                                                            i41Var = file3;
                                                                            j4 = j7;
                                                                            m51 m51Var7 = m51Var2;
                                                                            try {
                                                                                if (c51Var != null) {
                                                                                    throw new g6(m7.p0, 0, 6);
                                                                                }
                                                                                int i3 = c51Var.e;
                                                                                long j8 = c51Var.d / 1024;
                                                                                long j9 = c51Var.c / 1024;
                                                                                long j10 = j4;
                                                                                long jCurrentTimeMillis3 = System.currentTimeMillis() - j10;
                                                                                StringBuilder sb = new StringBuilder();
                                                                                bq bqVar5 = bqVar2;
                                                                                sb.append("backup built: ");
                                                                                sb.append(i3);
                                                                                sb.append(" records, ");
                                                                                sb.append(j8);
                                                                                sb.append(" KB JSON, ");
                                                                                sb.append(j9);
                                                                                sb.append(" KB gzip, ");
                                                                                sb.append(jCurrentTimeMillis3);
                                                                                sb.append(" ms");
                                                                                Log.i("AuvalysBackup", sb.toString());
                                                                                if (c51Var.c > j2) {
                                                                                    throw new g6(m7.l0, 0, 6);
                                                                                }
                                                                                if (c51Var.a.equals(q7Var2.j)) {
                                                                                    ?? r0 = b8.a;
                                                                                    t0 t0Var = new t0(m51Var7, (byte) 25);
                                                                                    r1.h0 = null;
                                                                                    r1.i0 = context3;
                                                                                    r1.j0 = null;
                                                                                    r1.k0 = m51Var7;
                                                                                    r1.l0 = i41Var;
                                                                                    r1.m0 = null;
                                                                                    r1.n0 = null;
                                                                                    r1.o0 = null;
                                                                                    r1.p0 = j10;
                                                                                    r1.s0 = 5;
                                                                                    if (r0.g(context3, t0Var, r1) != obj7) {
                                                                                        m51Var4 = m51Var7;
                                                                                        file5 = i41Var;
                                                                                        if (tt3.o0(f, m51Var4)) {
                                                                                            g = j3;
                                                                                            h = j3;
                                                                                        }
                                                                                        e41 e41Var = e41.a;
                                                                                        file5.delete();
                                                                                        return e41Var;
                                                                                    }
                                                                                } else {
                                                                                    j6 = j10;
                                                                                    ?? r5 = s5.a;
                                                                                    String str4 = c51Var.b;
                                                                                    r1.h0 = null;
                                                                                    r1.i0 = context3;
                                                                                    r1.j0 = null;
                                                                                    r1.k0 = m51Var7;
                                                                                    r1.l0 = i41Var;
                                                                                    r1.m0 = null;
                                                                                    r1.n0 = c51Var;
                                                                                    r1.o0 = null;
                                                                                    r1.p0 = j6;
                                                                                    r1.s0 = 6;
                                                                                    Object objM = r5.m(bqVar5, i41Var, str4, r1);
                                                                                    if (objM != obj7) {
                                                                                        context4 = context3;
                                                                                        m51Var3 = m51Var7;
                                                                                        file4 = i41Var;
                                                                                        i41Var3 = r1;
                                                                                        obj6 = objM;
                                                                                        c51 c51Var4 = c51Var;
                                                                                        long jCurrentTimeMillis4 = System.currentTimeMillis();
                                                                                        b8Var = b8.a;
                                                                                        h60Var = new h60(jCurrentTimeMillis4, obj6, (Object) c51Var4, (Object) m51Var3, (byte) 3);
                                                                                        m51 m51Var8 = m51Var3;
                                                                                        i41Var3.h0 = null;
                                                                                        i41Var3.i0 = context4;
                                                                                        i41Var3.j0 = null;
                                                                                        i41Var3.k0 = m51Var8;
                                                                                        i41Var3.l0 = file4;
                                                                                        i41Var3.m0 = null;
                                                                                        i41Var3.n0 = null;
                                                                                        i41Var3.p0 = j6;
                                                                                        i41Var3.s0 = 7;
                                                                                        if (b8Var.g(context4, h60Var, i41Var3) != obj7) {
                                                                                            m51Var5 = m51Var8;
                                                                                            i41Var4 = i41Var3;
                                                                                            file6 = file4;
                                                                                            File file9 = file6;
                                                                                            if (tt3.o0(f, m51Var5)) {
                                                                                                g = j3;
                                                                                                h = j3;
                                                                                            }
                                                                                            f41 f41Var = f41.a;
                                                                                            file9.delete();
                                                                                            return f41Var;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } catch (g6 e4) {
                                                                                e = e4;
                                                                                r62 = context3;
                                                                                r4 = i41Var;
                                                                                i41Var2 = r1;
                                                                                r6 = r62;
                                                                                i41Var = i41Var2;
                                                                                long jCurrentTimeMillis5 = System.currentTimeMillis();
                                                                                iOrdinal = e.X.ordinal();
                                                                                if (iOrdinal != 3) {
                                                                                }
                                                                                file = r4;
                                                                                c41 c41Var = new c41(e.X);
                                                                                file.delete();
                                                                                return c41Var;
                                                                            }
                                                                        } else {
                                                                            File file10 = file3;
                                                                            c51Var3 = c51Var2;
                                                                            i41Var6 = i41Var;
                                                                            file8 = file10;
                                                                            q7Var2 = q7Var4;
                                                                            str3 = str;
                                                                            jCurrentTimeMillis = j7;
                                                                            b2 = 1;
                                                                            if (it.hasNext()) {
                                                                                context3 = context2;
                                                                                j4 = jCurrentTimeMillis;
                                                                                c51Var = c51Var3;
                                                                                r1 = i41Var6;
                                                                                i41Var = file8;
                                                                                m51 m51Var72 = m51Var2;
                                                                                if (c51Var != null) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } catch (g6 e5) {
                                                                        e = e5;
                                                                        r6 = context2;
                                                                        r4 = file3;
                                                                        long jCurrentTimeMillis52 = System.currentTimeMillis();
                                                                        iOrdinal = e.X.ordinal();
                                                                        if (iOrdinal != 3) {
                                                                        }
                                                                        file = r4;
                                                                        c41 c41Var2 = new c41(e.X);
                                                                        file.delete();
                                                                        return c41Var2;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    i41Var = file3;
                                                                    i41Var.delete();
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                r6 = context2;
                                                                i41Var = i41Var;
                                                                try {
                                                                    throw th;
                                                                } catch (Throwable th4) {
                                                                    try {
                                                                        s38.w0(bufferedOutputStream, th);
                                                                        throw th4;
                                                                    } catch (g6 e6) {
                                                                        e = e6;
                                                                        r4 = file3;
                                                                        long jCurrentTimeMillis522 = System.currentTimeMillis();
                                                                        iOrdinal = e.X.ordinal();
                                                                        if (iOrdinal != 3) {
                                                                            if (iOrdinal == 4) {
                                                                                ?? r12 = b8.a;
                                                                                y5 y5Var = new y5(jCurrentTimeMillis522, (byte) 4);
                                                                                i41Var.h0 = null;
                                                                                i41Var.i0 = null;
                                                                                i41Var.j0 = null;
                                                                                i41Var.k0 = null;
                                                                                i41Var.l0 = r4;
                                                                                i41Var.m0 = e;
                                                                                i41Var.n0 = null;
                                                                                i41Var.o0 = null;
                                                                                i41Var.p0 = jCurrentTimeMillis522;
                                                                                i41Var.s0 = 9;
                                                                                break;
                                                                            } else if (iOrdinal == 8) {
                                                                                ?? r13 = b8.a;
                                                                                s60 s60Var = new s60(jCurrentTimeMillis522, e);
                                                                                i41Var.h0 = null;
                                                                                i41Var.i0 = null;
                                                                                i41Var.j0 = null;
                                                                                i41Var.k0 = null;
                                                                                i41Var.l0 = r4;
                                                                                i41Var.m0 = e;
                                                                                i41Var.n0 = null;
                                                                                i41Var.o0 = null;
                                                                                i41Var.p0 = jCurrentTimeMillis522;
                                                                                i41Var.s0 = 8;
                                                                                if (r13.g(r6, s60Var, i41Var) == obj7) {
                                                                                    return obj7;
                                                                                }
                                                                            } else if (iOrdinal != 9 && iOrdinal != 13) {
                                                                                ?? r14 = b8.a;
                                                                                y5 y5Var2 = new y5(jCurrentTimeMillis522, (byte) 5);
                                                                                i41Var.h0 = null;
                                                                                i41Var.i0 = null;
                                                                                i41Var.j0 = null;
                                                                                i41Var.k0 = null;
                                                                                i41Var.l0 = r4;
                                                                                i41Var.m0 = e;
                                                                                i41Var.n0 = null;
                                                                                i41Var.o0 = null;
                                                                                i41Var.p0 = jCurrentTimeMillis522;
                                                                                i41Var.s0 = 10;
                                                                                if (r14.g(r6, y5Var2, i41Var) == obj7) {
                                                                                    return obj7;
                                                                                }
                                                                            }
                                                                            c41 c41Var22 = new c41(e.X);
                                                                            file.delete();
                                                                            return c41Var22;
                                                                        }
                                                                        file = r4;
                                                                        c41 c41Var222 = new c41(e.X);
                                                                        file.delete();
                                                                        return c41Var222;
                                                                    }
                                                                }
                                                            }
                                                            j7 = j5;
                                                        }
                                                    } catch (Throwable th5) {
                                                        file3 = file8;
                                                        r6 = context2;
                                                        bufferedOutputStream = bufferedOutputStream2;
                                                        i41Var = i41Var6;
                                                        th = th5;
                                                        throw th;
                                                    }
                                                }
                                            } catch (g6 e7) {
                                                e = e7;
                                                r4 = file8;
                                                r6 = context2;
                                                i41Var2 = i41Var6;
                                                i41Var = i41Var2;
                                                long jCurrentTimeMillis5222 = System.currentTimeMillis();
                                                iOrdinal = e.X.ordinal();
                                                if (iOrdinal != 3) {
                                                }
                                                file = r4;
                                                c41 c41Var2222 = new c41(e.X);
                                                file.delete();
                                                return c41Var2222;
                                            }
                                        }
                                    } catch (g6 e8) {
                                        e = e8;
                                        r6 = context;
                                        r4 = file2;
                                        long jCurrentTimeMillis52222 = System.currentTimeMillis();
                                        iOrdinal = e.X.ordinal();
                                        if (iOrdinal != 3) {
                                        }
                                        file = r4;
                                        c41 c41Var22222 = new c41(e.X);
                                        file.delete();
                                        return c41Var22222;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        i41Var = file2;
                                        i41Var.delete();
                                        throw th;
                                    }
                                }
                            } else {
                                bqVar2 = bqVar4;
                                m51Var = m51Var6;
                                q7Var2 = q7Var;
                                file2 = new File(context.getCacheDir(), "account-backup.json.gz");
                                b8 b8Var22 = b8.a;
                                i41Var.h0 = bqVar2;
                                i41Var.i0 = context;
                                i41Var.j0 = q7Var2;
                                i41Var.k0 = m51Var;
                                i41Var.l0 = file2;
                                i41Var.s0 = 3;
                                obj3 = b8.g;
                                if (obj3 != null) {
                                }
                                if (objX0 != obj7) {
                                }
                            }
                        }
                        return obj7;
                    case 1:
                        j2 = 4194304;
                        j3 = 0;
                        Context context7 = i41Var.i0;
                        bq bqVar6 = i41Var.h0;
                        x32.R(r1);
                        context = context7;
                        bqVar4 = bqVar6;
                        obj = r1;
                        q7Var = (q7) obj;
                        if (q7Var != null) {
                        }
                        break;
                    case 2:
                        j2 = 4194304;
                        j3 = 0;
                        q7Var3 = i41Var.j0;
                        context = i41Var.i0;
                        bqVar3 = i41Var.h0;
                        x32.R(r1);
                        obj2 = r1;
                        bqVar2 = bqVar3;
                        q7Var2 = q7Var3;
                        m51Var = (m51) obj2;
                        file2 = new File(context.getCacheDir(), "account-backup.json.gz");
                        b8 b8Var222 = b8.a;
                        i41Var.h0 = bqVar2;
                        i41Var.i0 = context;
                        i41Var.j0 = q7Var2;
                        i41Var.k0 = m51Var;
                        i41Var.l0 = file2;
                        i41Var.s0 = 3;
                        obj3 = b8.g;
                        if (obj3 != null) {
                        }
                        if (objX0 != obj7) {
                        }
                        return obj7;
                    case 3:
                        j2 = 4194304;
                        j3 = 0;
                        r4 = i41Var.l0;
                        m51Var = i41Var.k0;
                        q7Var2 = i41Var.j0;
                        context2 = i41Var.i0;
                        bqVar2 = i41Var.h0;
                        try {
                            x32.R(r1);
                            obj4 = r1;
                            r4 = r4;
                            String str22 = (String) obj4;
                            long jCurrentTimeMillis6 = System.currentTimeMillis();
                            File file72 = r4;
                            String str32 = str22;
                            i41 i41Var62 = i41Var;
                            File file82 = file72;
                            m51Var2 = m51Var;
                            it = h51.b.iterator();
                            c51 c51Var32 = null;
                            if (it.hasNext()) {
                            }
                        } catch (g6 e9) {
                            e = e9;
                            r6 = context2;
                            long jCurrentTimeMillis522222 = System.currentTimeMillis();
                            iOrdinal = e.X.ordinal();
                            if (iOrdinal != 3) {
                            }
                            file = r4;
                            c41 c41Var222222 = new c41(e.X);
                            file.delete();
                            return c41Var222222;
                        }
                        break;
                    case 4:
                        long j11 = i41Var.p0;
                        bufferedOutputStream = i41Var.o0;
                        it = (Iterator) i41Var.n0;
                        j2 = 4194304;
                        str = (String) i41Var.m0;
                        file3 = i41Var.l0;
                        j3 = 0;
                        m51Var2 = i41Var.k0;
                        q7Var2 = i41Var.j0;
                        Context context8 = i41Var.i0;
                        bq bqVar7 = i41Var.h0;
                        try {
                            x32.R(r1);
                            j5 = j11;
                            bqVar2 = bqVar7;
                            context2 = context8;
                            obj5 = r1;
                            i41Var = i41Var;
                            j7 = j5;
                            c51Var2 = (c51) obj5;
                            s38.w0(bufferedOutputStream, null);
                            q7 q7Var42 = q7Var2;
                            if (c51Var2.c > j2) {
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            r6 = context8;
                            i41Var = i41Var;
                            throw th;
                        }
                        break;
                    case 5:
                        File file11 = i41Var.l0;
                        m51Var4 = i41Var.k0;
                        Context context9 = i41Var.i0;
                        x32.R(r1);
                        file5 = file11;
                        j3 = 0;
                        if (tt3.o0(f, m51Var4)) {
                        }
                        e41 e41Var2 = e41.a;
                        file5.delete();
                        return e41Var2;
                    case 6:
                        long j12 = i41Var.p0;
                        c51Var = (c51) i41Var.n0;
                        r4 = i41Var.l0;
                        m51 m51Var9 = i41Var.k0;
                        Context context10 = i41Var.i0;
                        try {
                            x32.R(r1);
                            m51Var3 = m51Var9;
                            j3 = 0;
                            j6 = j12;
                            context4 = context10;
                            obj6 = r1;
                            i41Var3 = i41Var;
                            file4 = r4;
                            c51 c51Var42 = c51Var;
                            long jCurrentTimeMillis42 = System.currentTimeMillis();
                            b8Var = b8.a;
                            h60Var = new h60(jCurrentTimeMillis42, obj6, (Object) c51Var42, (Object) m51Var3, (byte) 3);
                            m51 m51Var82 = m51Var3;
                            i41Var3.h0 = null;
                            i41Var3.i0 = context4;
                            i41Var3.j0 = null;
                            i41Var3.k0 = m51Var82;
                            i41Var3.l0 = file4;
                            i41Var3.m0 = null;
                            i41Var3.n0 = null;
                            i41Var3.p0 = j6;
                            i41Var3.s0 = 7;
                            if (b8Var.g(context4, h60Var, i41Var3) != obj7) {
                            }
                        } catch (g6 e10) {
                            e = e10;
                            r6 = context10;
                            long jCurrentTimeMillis5222222 = System.currentTimeMillis();
                            iOrdinal = e.X.ordinal();
                            if (iOrdinal != 3) {
                            }
                            file = r4;
                            c41 c41Var2222222 = new c41(e.X);
                            file.delete();
                            return c41Var2222222;
                        }
                        return obj7;
                    case 7:
                        File file12 = i41Var.l0;
                        m51Var5 = i41Var.k0;
                        Context context11 = i41Var.i0;
                        x32.R(r1);
                        j3 = 0;
                        i41Var4 = i41Var;
                        file6 = file12;
                        File file92 = file6;
                        if (tt3.o0(f, m51Var5)) {
                        }
                        f41 f41Var2 = f41.a;
                        file92.delete();
                        return f41Var2;
                    case 8:
                    case 9:
                    case DictionaryEntry.BASE_FORM /* 10 */:
                        e = (g6) i41Var.m0;
                        file = i41Var.l0;
                        x32.R(r1);
                        c41 c41Var22222222 = new c41(e.X);
                        file.delete();
                        return c41Var22222222;
                    default:
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (Throwable th8) {
                th = th8;
                i41Var = r4;
            }
        } catch (Throwable th9) {
            th = th9;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(bq bqVar) {
        boolean z;
        boolean z2;
        int i2;
        long j2;
        long j3;
        boolean z3;
        long j4;
        long j5;
        ?? r16;
        long j6;
        int i3;
        long j7;
        long jMin;
        yi8 yi8VarY;
        synchronized (this) {
            try {
                b8 b8Var = b8.a;
                q7 q7Var = (q7) b8.d.getValue();
                m51 m51Var = f;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (q7Var == null || m51Var == null) {
                    z = false;
                } else {
                    m51 m51Var2 = q7Var.k;
                    if (m51Var2 != null && tt3.o0(m51Var2.a, m51Var.a) && tt3.o0(m51Var2.b, m51Var.b) && tt3.o0(m51Var2.c, m51Var.c) && tt3.o0(m51Var2.d, m51Var.d)) {
                        long j8 = m51Var.e;
                        long j9 = m51Var2.e;
                        if (j8 < j9 || j8 - j9 >= 20) {
                        }
                    }
                    z = true;
                }
                boolean zF = b8.f();
                boolean z4 = q7Var != null && q7Var.f;
                boolean zBooleanValue = ((Boolean) xh1.b.getValue()).booleanValue();
                long j10 = g;
                Long lValueOf = Long.valueOf(j10);
                if (j10 <= 0) {
                    lValueOf = null;
                }
                long jLongValue = lValueOf != null ? lValueOf.longValue() : jCurrentTimeMillis;
                long j11 = h;
                Long lValueOf2 = Long.valueOf(j11);
                if (j11 <= 0) {
                    lValueOf2 = null;
                }
                long jLongValue2 = lValueOf2 != null ? lValueOf2.longValue() : jCurrentTimeMillis;
                if (q7Var != null) {
                    z2 = true;
                    i2 = 0;
                    j2 = q7Var.g;
                } else {
                    z2 = true;
                    i2 = 0;
                    j2 = 0;
                }
                if (q7Var != null) {
                    j3 = 0;
                    z3 = z2;
                    j4 = q7Var.l;
                } else {
                    j3 = 0;
                    z3 = z2;
                    j4 = 0;
                }
                if (q7Var != null) {
                    j5 = jLongValue;
                    r16 = z3;
                    j6 = q7Var.m;
                } else {
                    j5 = jLongValue;
                    r16 = z3;
                    j6 = j3;
                }
                s5 s5Var = s5.a;
                int i4 = i2;
                long jMax = Math.max(j6, s5.e);
                boolean z5 = i;
                if (z && g == j3) {
                    g = jCurrentTimeMillis;
                    h = jCurrentTimeMillis;
                }
                yi8 yi8Var = j;
                if (yi8Var != null) {
                    i3 = i4;
                    yi8Var.j(null);
                } else {
                    i3 = i4;
                }
                Object v61Var = u61.a;
                t61 t61Var = t61.a;
                boolean z6 = z;
                if (zF && z4 && z6 && zBooleanValue) {
                    if (z5) {
                        jMin = jCurrentTimeMillis;
                        j7 = 1800000;
                    } else {
                        long j12 = jLongValue2 + 600000;
                        j7 = 1800000;
                        jMin = Math.min(j12, j5 + 1800000);
                    }
                    long[] jArr = new long[3];
                    jArr[i3] = j2 + 7200000;
                    jArr[r16] = j4 + j7;
                    jArr[2] = jMax;
                    for (int i5 = i3; i5 < 3; i5++) {
                        jMin = Math.max(jMin, jArr[i5]);
                    }
                    if (jMin > jCurrentTimeMillis) {
                        v61Var = new v61(jMin);
                    }
                } else {
                    v61Var = t61Var;
                }
                if (v61Var.equals(t61.a)) {
                    yi8VarY = null;
                } else if (v61Var.equals(u61.a)) {
                    yi8VarY = rr5.Y(bqVar.b, null, null, new i6(bqVar, null, (byte) 7), 3);
                } else {
                    if (!(v61Var instanceof v61)) {
                        throw new id1();
                    }
                    yi8VarY = rr5.Y(bqVar.b, null, null, new lu0((byte) 1, jCurrentTimeMillis, null, (v61) v61Var, bqVar), 3);
                }
                j = yi8VarY;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
