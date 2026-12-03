package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.util.Log;
import android.util.LruCache;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k35 {
    public static final r24 i = new r24(6);
    public static volatile k35 j;
    public final bq a;
    public final lu1 b;
    public final sj8 c;
    public final sj8 d;
    public final ConcurrentHashMap.KeySetView e;
    public final LruCache f;
    public final vn g;
    public final vn h;

    public k35(bq bqVar) {
        this.a = bqVar;
        sy5 sy5Var = bqVar.c;
        sy5Var.getClass();
        ya4 ya4Var = new ya4();
        ya4Var.X = sy5Var;
        ya4Var.Y = new ConcurrentHashMap();
        aj0 aj0Var = bqVar.f;
        aj0Var.getClass();
        boolean z = true;
        boolean z2 = false;
        byte b = 6;
        byte b2 = 7;
        this.b = new lu1(r55.Z(new ib0(ya4Var, (byte) 0), new xb0(ya4Var, 8000L, fe8.l0), new f05(ya4Var, (byte) 1), new f05(ya4Var, (byte) 0), new ib0(ya4Var, (byte) 1), new ib0(ya4Var, (byte) 2), new w54(ya4Var), new ea6(ya4Var), new o25(ya4Var), new x5a(ya4Var), new u4a(aj0Var, ya4Var), new ib0(aj0Var)), bqVar.b);
        sj8 sj8VarK = k75.k(Boolean.TRUE);
        this.c = sj8VarK;
        this.d = sj8VarK;
        this.e = ConcurrentHashMap.newKeySet();
        int i2 = 16;
        this.f = new LruCache(16);
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) bqVar.a.getSystemService(ConnectivityManager.class);
            if (connectivityManager != null) {
                Network activeNetwork = connectivityManager.getActiveNetwork();
                NetworkCapabilities networkCapabilities = activeNetwork != null ? connectivityManager.getNetworkCapabilities(activeNetwork) : null;
                sj8VarK.n(null, Boolean.valueOf(networkCapabilities != null ? networkCapabilities.hasCapability(16) : z2));
                connectivityManager.registerDefaultNetworkCallback(new i35(this));
            }
        } catch (RuntimeException e) {
            Log.w("AuvalysLyrics", "network watch failed", e);
        }
        float f = 0.75f;
        this.g = new vn(i2, f, z, b2);
        this.h = new vn(i2, f, z, b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b8, code lost:
    
        if (l(r14, r13, r7) != r10) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, k67 k67Var, fk1 fk1Var) {
        t25 t25Var;
        String str2;
        String str3;
        int i2;
        k35 k35Var;
        String str4;
        String str5;
        k67 k67Var2;
        if (fk1Var instanceof t25) {
            t25Var = (t25) fk1Var;
            int i3 = t25Var.p0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                t25Var.p0 = i3 - Integer.MIN_VALUE;
            } else {
                t25Var = new t25(this, fk1Var);
            }
        }
        t25 t25Var2 = t25Var;
        Object obj = t25Var2.n0;
        int i4 = t25Var2.p0;
        jm1 jm1Var = jm1.X;
        if (i4 == 0) {
            x32.R(obj);
            List list = zz4.a;
            String strI = zz4.i(k67Var.a.b);
            String str6 = k67Var.a.a.X;
            a15 a15VarB = b();
            t25Var2.h0 = str;
            t25Var2.i0 = k67Var;
            t25Var2.j0 = this;
            t25Var2.k0 = str;
            t25Var2.l0 = strI;
            t25Var2.m0 = str6;
            t25Var2.p0 = 1;
            Object objB = a15VarB.b(str, t25Var2);
            if (objB != jm1Var) {
                str2 = strI;
                str3 = str6;
                i2 = 2;
                obj = objB;
                k35Var = this;
                str4 = str;
            }
            return jm1Var;
        }
        if (i4 == 1) {
            String str7 = t25Var2.m0;
            String str8 = t25Var2.l0;
            String str9 = t25Var2.k0;
            k35 k35Var2 = t25Var2.j0;
            k67 k67Var3 = t25Var2.i0;
            String str10 = t25Var2.h0;
            x32.R(obj);
            str3 = str7;
            str = str10;
            str2 = str8;
            k67Var = k67Var3;
            str4 = str9;
            i2 = 2;
            k35Var = k35Var2;
        } else {
            if (i4 != 2) {
                if (i4 == 3) {
                    x32.R(obj);
                    return dj9.a;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            k67Var2 = t25Var2.i0;
            str5 = t25Var2.h0;
            x32.R(obj);
            String str11 = k67Var2.a.a.X;
            t25Var2.h0 = null;
            t25Var2.i0 = null;
            t25Var2.p0 = 3;
        }
        t25Var2.h0 = str;
        t25Var2.i0 = k67Var;
        t25Var2.j0 = null;
        t25Var2.k0 = null;
        t25Var2.l0 = null;
        t25Var2.m0 = null;
        t25Var2.p0 = i2;
        if (k35Var.r(str4, str2, str3, false, (c15) obj, t25Var2) != jm1Var) {
            k67 k67Var4 = k67Var;
            str5 = str;
            k67Var2 = k67Var4;
            String str112 = k67Var2.a.a.X;
            t25Var2.h0 = null;
            t25Var2.i0 = null;
            t25Var2.p0 = 3;
        }
        return jm1Var;
    }

    public final a15 b() {
        return this.a.a().t();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0097 A[Catch: all -> 0x009d, TRY_LEAVE, TryCatch #2 {all -> 0x009d, blocks: (B:37:0x008f, B:39:0x0097, B:47:0x00aa, B:49:0x00b2, B:50:0x00b7), top: B:59:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b2 A[Catch: all -> 0x009d, TryCatch #2 {all -> 0x009d, blocks: (B:37:0x008f, B:39:0x0097, B:47:0x00aa, B:49:0x00b2, B:50:0x00b7), top: B:59:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fc5 fc5Var, fk1 fk1Var) {
        u25 u25Var;
        sj8 sj8VarO;
        mr5 mr5Var;
        fc5 fc5Var2;
        mr5 mr5Var2;
        Throwable th;
        sj8 sj8Var;
        mr5 mr5Var3;
        if (fk1Var instanceof u25) {
            u25Var = (u25) fk1Var;
            int i2 = u25Var.m0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                u25Var.m0 = i2 - Integer.MIN_VALUE;
            } else {
                u25Var = new u25(this, fk1Var);
            }
        }
        Object obj = u25Var.k0;
        jm1 jm1Var = jm1.X;
        int i3 = u25Var.m0;
        try {
            try {
                if (i3 == 0) {
                    x32.R(obj);
                    String str = fc5Var.a;
                    str.getClass();
                    sj8VarO = o(str);
                    String str2 = fc5Var.a;
                    str2.getClass();
                    synchronized (this.h) {
                        try {
                            vn vnVar = this.h;
                            Object or5Var = vnVar.get(str2);
                            if (or5Var == null) {
                                or5Var = new or5();
                                vnVar.put(str2, or5Var);
                            }
                            mr5Var = (mr5) or5Var;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    u25Var.h0 = fc5Var;
                    u25Var.i0 = sj8VarO;
                    u25Var.j0 = mr5Var;
                    u25Var.m0 = 1;
                    if (mr5Var.d(u25Var) != jm1Var) {
                        fc5Var2 = fc5Var;
                        mr5Var2 = mr5Var;
                    }
                    return jm1Var;
                }
                if (i3 != 1) {
                    if (i3 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mr5Var3 = u25Var.j0;
                    sj8Var = u25Var.i0;
                    try {
                        x32.R(obj);
                        if (sj8Var.getValue() != s25.h0) {
                            sj8Var.n(null, s25.X);
                        }
                        mr5Var3.j(null);
                        return dj9.a;
                    } catch (Throwable th3) {
                        th = th3;
                        if (sj8Var.getValue() != s25.h0) {
                        }
                        throw th;
                    }
                }
                mr5Var2 = u25Var.j0;
                sj8 sj8Var2 = u25Var.i0;
                fc5Var2 = u25Var.h0;
                x32.R(obj);
                sj8VarO = sj8Var2;
                u25Var.h0 = null;
                u25Var.i0 = sj8VarO;
                u25Var.j0 = mr5Var2;
                u25Var.m0 = 2;
                if (f(fc5Var2, sj8VarO, u25Var) != jm1Var) {
                    mr5Var3 = mr5Var2;
                    sj8Var = sj8VarO;
                    if (sj8Var.getValue() != s25.h0) {
                    }
                    mr5Var3.j(null);
                    return dj9.a;
                }
                return jm1Var;
            } catch (Throwable th4) {
                sj8 sj8Var3 = sj8VarO;
                th = th4;
                sj8Var = sj8Var3;
                if (sj8Var.getValue() != s25.h0) {
                    sj8Var.n(null, s25.X);
                }
                throw th;
            }
        } catch (Throwable th5) {
            j(null);
            throw th5;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0148, code lost:
    
        if (r1 == r7) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011e A[PHI: r2
      0x011e: PHI (r2v15 java.lang.Object) = (r2v14 java.lang.Object), (r2v1 java.lang.Object) binds: [B:53:0x011a, B:15:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x01a8 -> B:64:0x014c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, c15 c15Var, fk1 fk1Var) {
        v25 v25Var;
        k35 k35Var;
        String str2;
        String str3;
        q25 q25Var;
        Object objV;
        int iIntValue;
        int i2;
        int i3;
        int i4;
        c15 c15Var2 = c15Var;
        if (fk1Var instanceof v25) {
            v25Var = (v25) fk1Var;
            int i5 = v25Var.o0;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                v25Var.o0 = i5 - Integer.MIN_VALUE;
                k35Var = this;
            } else {
                k35Var = this;
                v25Var = new v25(k35Var, fk1Var);
            }
        }
        Object objV2 = v25Var.m0;
        int i6 = v25Var.o0;
        byte b = 8;
        jm1 jm1Var = jm1.X;
        byte b2 = 0;
        int i7 = 1;
        dj9 dj9Var = dj9.a;
        switch (i6) {
            case 0:
                x32.R(objV2);
                if (c15Var2 != null && !tt3.o0(c15Var2.b, "none")) {
                    String str4 = c15Var2.c;
                    if (str4 == null) {
                        str4 = c15Var2.d;
                    }
                    if (str4 != null && !rp8.e0(str4) && str4.length() <= 200000) {
                        a15 a15VarB = k35Var.b();
                        v25Var.h0 = str;
                        v25Var.i0 = c15Var2;
                        v25Var.j0 = str4;
                        v25Var.o0 = 1;
                        Object objV3 = sd0.V(v25Var, new y05(str, b2), a15VarB.a, true, false);
                        if (objV3 != jm1Var) {
                            str2 = str;
                            str3 = str4;
                            objV2 = objV3;
                            q25Var = (q25) objV2;
                            if ((q25Var != null || c15Var2.f) && (q25Var == null || !tt3.o0(q25Var.b, str3))) {
                                a15 a15VarB2 = k35Var.b();
                                q25 q25Var2 = new q25(System.currentTimeMillis(), str2, str3, c15Var2.b, c15Var2.f);
                                v25Var.h0 = null;
                                v25Var.i0 = null;
                                v25Var.j0 = null;
                                v25Var.o0 = 2;
                                objV = sd0.V(v25Var, new ac4(a15VarB2, q25Var2, (byte) 12), a15VarB2.a, false, true);
                                if (objV != jm1Var) {
                                    objV = dj9Var;
                                }
                                if (objV != jm1Var) {
                                    a15 a15VarB3 = k35Var.b();
                                    v25Var.h0 = null;
                                    v25Var.i0 = null;
                                    v25Var.j0 = null;
                                    v25Var.o0 = 3;
                                    objV2 = sd0.V(v25Var, new vz4((byte) 10), a15VarB3.a, true, false);
                                    if (objV2 != jm1Var) {
                                        iIntValue = ((Number) objV2).intValue();
                                        if (iIntValue > 400) {
                                            a15 a15VarB4 = k35Var.b();
                                            v25Var.h0 = null;
                                            v25Var.i0 = null;
                                            v25Var.j0 = null;
                                            v25Var.k0 = iIntValue;
                                            v25Var.o0 = 4;
                                            Object objV4 = sd0.V(v25Var, new hg(iIntValue - 400, b), a15VarB4.a, false, true);
                                            if (objV4 != jm1Var) {
                                                objV4 = dj9Var;
                                                break;
                                            }
                                        }
                                        i2 = 0;
                                        a15 a15VarB5 = k35Var.b();
                                        v25Var.h0 = null;
                                        v25Var.i0 = null;
                                        v25Var.j0 = null;
                                        v25Var.k0 = iIntValue;
                                        v25Var.l0 = i2;
                                        v25Var.o0 = 5;
                                        objV2 = sd0.V(v25Var, new vz4((byte) 11), a15VarB5.a, true, false);
                                        if (objV2 != jm1Var) {
                                            int i8 = i2;
                                            i4 = iIntValue;
                                            i3 = i8;
                                            if (((Number) objV2).longValue() > 4000000) {
                                                int i9 = i3 + 1;
                                                if (i3 < 50) {
                                                    a15 a15VarB6 = k35Var.b();
                                                    v25Var.h0 = null;
                                                    v25Var.i0 = null;
                                                    v25Var.j0 = null;
                                                    v25Var.k0 = i4;
                                                    v25Var.l0 = i9;
                                                    v25Var.o0 = 6;
                                                    Object objV5 = sd0.V(v25Var, new hg(i7, b), a15VarB6.a, false, true);
                                                    if (objV5 != jm1Var) {
                                                        objV5 = dj9Var;
                                                    }
                                                    if (objV5 != jm1Var) {
                                                        iIntValue = i4;
                                                        i2 = i9;
                                                        a15 a15VarB52 = k35Var.b();
                                                        v25Var.h0 = null;
                                                        v25Var.i0 = null;
                                                        v25Var.j0 = null;
                                                        v25Var.k0 = iIntValue;
                                                        v25Var.l0 = i2;
                                                        v25Var.o0 = 5;
                                                        objV2 = sd0.V(v25Var, new vz4((byte) 11), a15VarB52.a, true, false);
                                                        if (objV2 != jm1Var) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return jm1Var;
                    }
                }
                return dj9Var;
            case 1:
                str3 = v25Var.j0;
                c15Var2 = v25Var.i0;
                String str5 = v25Var.h0;
                x32.R(objV2);
                str2 = str5;
                q25Var = (q25) objV2;
                if (q25Var != null) {
                    a15 a15VarB22 = k35Var.b();
                    q25 q25Var22 = new q25(System.currentTimeMillis(), str2, str3, c15Var2.b, c15Var2.f);
                    v25Var.h0 = null;
                    v25Var.i0 = null;
                    v25Var.j0 = null;
                    v25Var.o0 = 2;
                    objV = sd0.V(v25Var, new ac4(a15VarB22, q25Var22, (byte) 12), a15VarB22.a, false, true);
                    if (objV != jm1Var) {
                    }
                    if (objV != jm1Var) {
                    }
                    return jm1Var;
                }
                a15 a15VarB222 = k35Var.b();
                q25 q25Var222 = new q25(System.currentTimeMillis(), str2, str3, c15Var2.b, c15Var2.f);
                v25Var.h0 = null;
                v25Var.i0 = null;
                v25Var.j0 = null;
                v25Var.o0 = 2;
                objV = sd0.V(v25Var, new ac4(a15VarB222, q25Var222, (byte) 12), a15VarB222.a, false, true);
                if (objV != jm1Var) {
                }
                if (objV != jm1Var) {
                }
                return jm1Var;
                a15 a15VarB522 = k35Var.b();
                v25Var.h0 = null;
                v25Var.i0 = null;
                v25Var.j0 = null;
                v25Var.k0 = iIntValue;
                v25Var.l0 = i2;
                v25Var.o0 = 5;
                objV2 = sd0.V(v25Var, new vz4((byte) 11), a15VarB522.a, true, false);
                if (objV2 != jm1Var) {
                }
                return jm1Var;
            case 2:
                x32.R(objV2);
                a15 a15VarB32 = k35Var.b();
                v25Var.h0 = null;
                v25Var.i0 = null;
                v25Var.j0 = null;
                v25Var.o0 = 3;
                objV2 = sd0.V(v25Var, new vz4((byte) 10), a15VarB32.a, true, false);
                if (objV2 != jm1Var) {
                }
                return jm1Var;
            case 3:
                x32.R(objV2);
                iIntValue = ((Number) objV2).intValue();
                if (iIntValue > 400) {
                }
                i2 = 0;
                a15 a15VarB5222 = k35Var.b();
                v25Var.h0 = null;
                v25Var.i0 = null;
                v25Var.j0 = null;
                v25Var.k0 = iIntValue;
                v25Var.l0 = i2;
                v25Var.o0 = 5;
                objV2 = sd0.V(v25Var, new vz4((byte) 11), a15VarB5222.a, true, false);
                if (objV2 != jm1Var) {
                }
                return jm1Var;
            case 4:
                iIntValue = v25Var.k0;
                x32.R(objV2);
                i2 = 0;
                a15 a15VarB52222 = k35Var.b();
                v25Var.h0 = null;
                v25Var.i0 = null;
                v25Var.j0 = null;
                v25Var.k0 = iIntValue;
                v25Var.l0 = i2;
                v25Var.o0 = 5;
                objV2 = sd0.V(v25Var, new vz4((byte) 11), a15VarB52222.a, true, false);
                if (objV2 != jm1Var) {
                }
                return jm1Var;
            case 5:
                i3 = v25Var.l0;
                i4 = v25Var.k0;
                x32.R(objV2);
                if (((Number) objV2).longValue() > 4000000) {
                }
                return dj9Var;
            case 6:
                int i10 = v25Var.l0;
                int i11 = v25Var.k0;
                x32.R(objV2);
                i2 = i10;
                iIntValue = i11;
                a15 a15VarB522222 = k35Var.b();
                v25Var.h0 = null;
                v25Var.i0 = null;
                v25Var.j0 = null;
                v25Var.k0 = iIntValue;
                v25Var.l0 = i2;
                v25Var.o0 = 5;
                objV2 = sd0.V(v25Var, new vz4((byte) 11), a15VarB522222.a, true, false);
                if (objV2 != jm1Var) {
                }
                return jm1Var;
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x026d, code lost:
    
        if (r1.a(r7, r6) == r10) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0110, code lost:
    
        if (r5.a(r4, r6) == r10) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0138, code lost:
    
        if (r2 == r10) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01fa, code lost:
    
        if (r2.a(r7, r6) == r10) goto L121;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0220 A[PHI: r0 r3 r4 r5 r6
      0x0220: PHI (r0v31 bq2) = (r0v29 bq2), (r0v29 bq2), (r0v32 bq2) binds: [B:94:0x0201, B:96:0x021c, B:16:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x0220: PHI (r3v27 c15) = (r3v25 c15), (r3v25 c15), (r3v31 c15) binds: [B:94:0x0201, B:96:0x021c, B:16:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x0220: PHI (r4v24 java.lang.String) = (r4v22 java.lang.String), (r4v22 java.lang.String), (r4v26 java.lang.String) binds: [B:94:0x0201, B:96:0x021c, B:16:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x0220: PHI (r5v25 r25) = (r5v23 r25), (r5v23 r25), (r5v29 r25) binds: [B:94:0x0201, B:96:0x021c, B:16:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x0220: PHI (r6v10 w25) = (r6v9 w25), (r6v9 w25), (r6v0 w25) binds: [B:94:0x0201, B:96:0x021c, B:16:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fc5 fc5Var, r25 r25Var, fk1 fk1Var) {
        w25 w25Var;
        r25 r25Var2;
        String str;
        r25 r25Var3;
        yc8 yc8Var;
        fq2 fq2Var;
        fq2 fq2Var2;
        yc8 yc8Var2;
        String str2;
        fe8 fe8VarQ;
        String str3;
        r25 r25Var4;
        yc8 yc8Var3;
        c15 c15Var;
        c15 c15Var2;
        fe8 fe8Var;
        String str4;
        r25 r25Var5;
        boolean z;
        Object objE;
        bq2 bq2Var;
        r25 r25Var6;
        String str5;
        String str6;
        String str7;
        c15 c15Var3;
        k67 k67Var;
        boolean z2;
        String str8;
        if (fk1Var instanceof w25) {
            w25Var = (w25) fk1Var;
            int i2 = w25Var.q0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                w25Var.q0 = i2 - Integer.MIN_VALUE;
            } else {
                w25Var = new w25(this, fk1Var);
            }
        }
        w25 w25Var2 = w25Var;
        Object objV = w25Var2.o0;
        jm1 jm1Var = jm1.X;
        try {
            switch (w25Var2.q0) {
                case 0:
                    x32.R(objV);
                    String str9 = fc5Var.a;
                    str9.getClass();
                    r25Var2 = r25Var;
                    w25Var2.h0 = r25Var2;
                    w25Var2.i0 = str9;
                    w25Var2.q0 = 1;
                    Object objH = h(fc5Var, w25Var2);
                    if (objH != jm1Var) {
                        str = str9;
                        objV = objH;
                        yc8 yc8Var4 = (yc8) objV;
                        du6 du6Var = p25.a;
                        fq2 fq2VarA = p25.a(this.a.e);
                        if (r25Var2 == r25.Y) {
                            lu1 lu1Var = this.b;
                            lu1Var.getClass();
                            yc8Var4.getClass();
                            synchronized (lu1Var.h0) {
                                ((vn) lu1Var.i0).remove(yc8Var4.c());
                                ((vn) lu1Var.j0).remove(yc8Var4.c());
                            }
                            a15 a15VarB = b();
                            w25Var2.h0 = r25Var2;
                            w25Var2.i0 = str;
                            w25Var2.j0 = yc8Var4;
                            w25Var2.k0 = fq2VarA;
                            w25Var2.q0 = 2;
                            break;
                        }
                        r25Var3 = r25Var2;
                        yc8Var = yc8Var4;
                        fq2Var = fq2VarA;
                        if (r25Var3 == r25.X) {
                            a15 a15VarB2 = b();
                            w25Var2.h0 = r25Var3;
                            w25Var2.i0 = str;
                            w25Var2.j0 = yc8Var;
                            w25Var2.k0 = fq2Var;
                            w25Var2.q0 = 3;
                            objV = sd0.V(w25Var2, new y05(str, (byte) 3), a15VarB2.a, true, false);
                            break;
                        }
                        yc8 yc8Var5 = yc8Var;
                        fq2Var2 = fq2Var;
                        yc8Var2 = yc8Var5;
                        str2 = null;
                        fe8.i0.getClass();
                        fe8VarQ = ww6.q(str2);
                        if (!tt3.o0(str2, "previous")) {
                            return new aq2(false);
                        }
                        a15 a15VarB3 = b();
                        w25Var2.h0 = r25Var3;
                        w25Var2.i0 = str;
                        w25Var2.j0 = yc8Var2;
                        w25Var2.k0 = fq2Var2;
                        w25Var2.l0 = fe8VarQ;
                        w25Var2.q0 = 4;
                        objV = a15VarB3.b(str, w25Var2);
                        if (objV != jm1Var) {
                            str3 = str;
                            r25Var4 = r25Var3;
                            yc8Var3 = yc8Var2;
                            c15Var = (c15) objV;
                            try {
                                lu1 lu1Var2 = this.b;
                                z = r25Var4 == r25.X;
                                w25Var2.h0 = r25Var4;
                                w25Var2.i0 = str3;
                                w25Var2.j0 = yc8Var3;
                                w25Var2.k0 = null;
                                w25Var2.l0 = fe8VarQ;
                                w25Var2.m0 = c15Var;
                                w25Var2.q0 = 5;
                                try {
                                    objE = lu1Var2.e(yc8Var3, fq2Var2, fe8VarQ, z, w25Var2);
                                    w25Var2 = w25Var2;
                                } catch (Exception e) {
                                    e = e;
                                    w25Var2 = w25Var2;
                                    c15Var2 = c15Var;
                                    fe8Var = fe8VarQ;
                                    str4 = str3;
                                    r25Var5 = r25Var4;
                                    Log.w("AuvalysLyrics", "lookup failed", e);
                                    bq2Var = zp2.a;
                                    yc8 yc8Var6 = yc8Var3;
                                    r25Var6 = r25Var5;
                                    if (!(bq2Var instanceof yp2)) {
                                    }
                                    return jm1Var;
                                }
                            } catch (Exception e2) {
                                e = e2;
                            }
                            if (objE != jm1Var) {
                                c15Var2 = c15Var;
                                fe8Var = fe8VarQ;
                                str4 = str3;
                                r25Var5 = r25Var4;
                                objV = objE;
                                bq2Var = (bq2) objV;
                                yc8 yc8Var62 = yc8Var3;
                                r25Var6 = r25Var5;
                                if (!(bq2Var instanceof yp2)) {
                                    if (fe8Var != null && !((yp2) bq2Var).b && tt3.o0(this.b.o(yc8Var62).get(fe8Var), be8.a)) {
                                        a15 a15VarB4 = b();
                                        w25Var2.h0 = r25Var6;
                                        w25Var2.i0 = str4;
                                        w25Var2.j0 = null;
                                        w25Var2.k0 = null;
                                        w25Var2.l0 = null;
                                        w25Var2.m0 = c15Var2;
                                        w25Var2.n0 = bq2Var;
                                        w25Var2.q0 = 6;
                                        break;
                                    }
                                    str6 = str4;
                                    if (r25Var6 != r25.Z) {
                                        a15 a15VarB5 = b();
                                        w25Var2.h0 = r25Var6;
                                        w25Var2.i0 = str6;
                                        w25Var2.j0 = null;
                                        w25Var2.k0 = null;
                                        w25Var2.l0 = null;
                                        w25Var2.m0 = c15Var2;
                                        w25Var2.n0 = bq2Var;
                                        w25Var2.q0 = 7;
                                        if (a15VarB5.a(str6, w25Var2) != jm1Var) {
                                            str7 = str6;
                                            c15Var3 = c15Var2;
                                            k67Var = ((yp2) bq2Var).a;
                                            z2 = r25Var6 != r25.X;
                                            w25Var2.h0 = null;
                                            w25Var2.i0 = null;
                                            w25Var2.j0 = null;
                                            w25Var2.k0 = null;
                                            w25Var2.l0 = null;
                                            w25Var2.m0 = null;
                                            w25Var2.n0 = bq2Var;
                                            w25Var2.q0 = 8;
                                            if (p(str7, k67Var, c15Var3, z2, w25Var2) != jm1Var) {
                                                return bq2Var;
                                            }
                                        }
                                    }
                                } else {
                                    if (!(bq2Var instanceof aq2)) {
                                        if (tt3.o0(bq2Var, zp2.a)) {
                                            return bq2Var;
                                        }
                                        k91.d();
                                        return null;
                                    }
                                    if (((aq2) bq2Var).a) {
                                        a15 a15VarB6 = b();
                                        w25Var2.h0 = null;
                                        w25Var2.i0 = str4;
                                        w25Var2.j0 = null;
                                        w25Var2.k0 = null;
                                        w25Var2.l0 = null;
                                        w25Var2.m0 = c15Var2;
                                        w25Var2.n0 = bq2Var;
                                        w25Var2.q0 = 9;
                                        break;
                                    }
                                    str5 = str4;
                                    if (c15Var2 == null) {
                                        return bq2Var;
                                    }
                                    a15 a15VarB7 = b();
                                    w25Var2.h0 = null;
                                    w25Var2.i0 = str5;
                                    w25Var2.j0 = null;
                                    w25Var2.k0 = null;
                                    w25Var2.l0 = null;
                                    w25Var2.m0 = null;
                                    w25Var2.n0 = bq2Var;
                                    w25Var2.q0 = 10;
                                    objV = a15VarB7.b(str5, w25Var2);
                                    if (objV != jm1Var) {
                                        str8 = str5;
                                        if (objV == null) {
                                            return bq2Var;
                                        }
                                        a15 a15VarB8 = b();
                                        c15 c15Var4 = new c15(str8, "none", null, null, 0, false, System.currentTimeMillis(), false, 1980);
                                        w25Var2.h0 = null;
                                        w25Var2.i0 = null;
                                        w25Var2.j0 = null;
                                        w25Var2.k0 = null;
                                        w25Var2.l0 = null;
                                        w25Var2.m0 = null;
                                        w25Var2.n0 = bq2Var;
                                        w25Var2.q0 = 11;
                                        if (a15VarB8.c(c15Var4, w25Var2) != jm1Var) {
                                            return bq2Var;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return jm1Var;
                case 1:
                    String str10 = w25Var2.i0;
                    r25Var2 = w25Var2.h0;
                    x32.R(objV);
                    str = str10;
                    yc8 yc8Var42 = (yc8) objV;
                    du6 du6Var2 = p25.a;
                    fq2 fq2VarA2 = p25.a(this.a.e);
                    if (r25Var2 == r25.Y) {
                    }
                    r25Var3 = r25Var2;
                    yc8Var = yc8Var42;
                    fq2Var = fq2VarA2;
                    if (r25Var3 == r25.X) {
                    }
                    yc8 yc8Var52 = yc8Var;
                    fq2Var2 = fq2Var;
                    yc8Var2 = yc8Var52;
                    str2 = null;
                    fe8.i0.getClass();
                    fe8VarQ = ww6.q(str2);
                    if (!tt3.o0(str2, "previous")) {
                    }
                    break;
                case 2:
                    fq2Var = w25Var2.k0;
                    yc8Var = w25Var2.j0;
                    str = w25Var2.i0;
                    r25Var3 = w25Var2.h0;
                    x32.R(objV);
                    if (r25Var3 == r25.X) {
                    }
                    yc8 yc8Var522 = yc8Var;
                    fq2Var2 = fq2Var;
                    yc8Var2 = yc8Var522;
                    str2 = null;
                    fe8.i0.getClass();
                    fe8VarQ = ww6.q(str2);
                    if (!tt3.o0(str2, "previous")) {
                    }
                    break;
                case 3:
                    fq2Var = w25Var2.k0;
                    yc8Var = w25Var2.j0;
                    str = w25Var2.i0;
                    r25Var3 = w25Var2.h0;
                    x32.R(objV);
                    l25 l25Var = (l25) objV;
                    if (l25Var != null) {
                        str2 = l25Var.b;
                        yc8 yc8Var7 = yc8Var;
                        fq2Var2 = fq2Var;
                        yc8Var2 = yc8Var7;
                    } else {
                        yc8 yc8Var5222 = yc8Var;
                        fq2Var2 = fq2Var;
                        yc8Var2 = yc8Var5222;
                        str2 = null;
                    }
                    fe8.i0.getClass();
                    fe8VarQ = ww6.q(str2);
                    if (!tt3.o0(str2, "previous")) {
                    }
                    break;
                case 4:
                    fe8 fe8Var2 = w25Var2.l0;
                    fq2Var2 = w25Var2.k0;
                    yc8 yc8Var8 = w25Var2.j0;
                    String str11 = w25Var2.i0;
                    r25 r25Var7 = w25Var2.h0;
                    x32.R(objV);
                    str3 = str11;
                    r25Var4 = r25Var7;
                    fe8VarQ = fe8Var2;
                    yc8Var3 = yc8Var8;
                    c15Var = (c15) objV;
                    lu1 lu1Var22 = this.b;
                    if (r25Var4 == r25.X) {
                    }
                    w25Var2.h0 = r25Var4;
                    w25Var2.i0 = str3;
                    w25Var2.j0 = yc8Var3;
                    w25Var2.k0 = null;
                    w25Var2.l0 = fe8VarQ;
                    w25Var2.m0 = c15Var;
                    w25Var2.q0 = 5;
                    objE = lu1Var22.e(yc8Var3, fq2Var2, fe8VarQ, z, w25Var2);
                    w25Var2 = w25Var2;
                    if (objE != jm1Var) {
                    }
                    return jm1Var;
                case 5:
                    c15Var2 = w25Var2.m0;
                    fe8Var = w25Var2.l0;
                    yc8Var3 = w25Var2.j0;
                    str4 = w25Var2.i0;
                    r25Var5 = w25Var2.h0;
                    try {
                        x32.R(objV);
                        bq2Var = (bq2) objV;
                    } catch (Exception e3) {
                        e = e3;
                        Log.w("AuvalysLyrics", "lookup failed", e);
                        bq2Var = zp2.a;
                        yc8 yc8Var622 = yc8Var3;
                        r25Var6 = r25Var5;
                        if (!(bq2Var instanceof yp2)) {
                        }
                        return jm1Var;
                    }
                    yc8 yc8Var6222 = yc8Var3;
                    r25Var6 = r25Var5;
                    if (!(bq2Var instanceof yp2)) {
                    }
                    return jm1Var;
                case 6:
                    bq2Var = w25Var2.n0;
                    c15Var2 = w25Var2.m0;
                    str6 = w25Var2.i0;
                    r25Var6 = w25Var2.h0;
                    x32.R(objV);
                    if (r25Var6 != r25.Z) {
                    }
                    return jm1Var;
                case 7:
                    bq2Var = w25Var2.n0;
                    c15Var2 = w25Var2.m0;
                    str6 = w25Var2.i0;
                    r25Var6 = w25Var2.h0;
                    x32.R(objV);
                    str7 = str6;
                    c15Var3 = c15Var2;
                    k67Var = ((yp2) bq2Var).a;
                    if (r25Var6 != r25.X) {
                    }
                    w25Var2.h0 = null;
                    w25Var2.i0 = null;
                    w25Var2.j0 = null;
                    w25Var2.k0 = null;
                    w25Var2.l0 = null;
                    w25Var2.m0 = null;
                    w25Var2.n0 = bq2Var;
                    w25Var2.q0 = 8;
                    if (p(str7, k67Var, c15Var3, z2, w25Var2) != jm1Var) {
                        return jm1Var;
                    }
                    break;
                case 8:
                case DictionaryEntry.READING /* 11 */:
                    bq2 bq2Var2 = w25Var2.n0;
                    x32.R(objV);
                    return bq2Var2;
                case 9:
                    bq2Var = w25Var2.n0;
                    c15Var2 = w25Var2.m0;
                    str5 = w25Var2.i0;
                    x32.R(objV);
                    if (c15Var2 == null) {
                    }
                    break;
                case DictionaryEntry.BASE_FORM /* 10 */:
                    bq2Var = w25Var2.n0;
                    String str12 = w25Var2.i0;
                    x32.R(objV);
                    str8 = str12;
                    if (objV == null) {
                    }
                    break;
                default:
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x012e, code lost:
    
        if (defpackage.c0a.x(r9, r15, r0) == r8) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x012e -> B:15:0x003a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fc5 fc5Var, sj8 sj8Var, fk1 fk1Var) {
        x25 x25Var;
        fc5 fc5Var2;
        String str;
        sj8 sj8Var2;
        fc5 fc5Var3;
        long[] jArr;
        int i2;
        long[] jArr2;
        int i3;
        fc5 fc5Var4;
        sj8 sj8Var3;
        Object objE;
        if (fk1Var instanceof x25) {
            x25Var = (x25) fk1Var;
            int i4 = x25Var.o0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                x25Var.o0 = i4 - Integer.MIN_VALUE;
            } else {
                x25Var = new x25(this, fk1Var);
            }
        }
        Object obj = x25Var.m0;
        int i5 = x25Var.o0;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        Object obj2 = jm1.X;
        if (i5 == 0) {
            x32.R(obj);
            String str2 = fc5Var.a;
            str2.getClass();
            a15 a15VarB = b();
            x25Var.h0 = fc5Var;
            x25Var.i0 = sj8Var;
            x25Var.j0 = str2;
            x25Var.o0 = 1;
            Object objB = a15VarB.b(str2, x25Var);
            if (objB != obj2) {
                fc5Var2 = fc5Var;
                str = str2;
                obj = objB;
            }
            return obj2;
        }
        if (i5 == 1) {
            str = x25Var.j0;
            sj8Var = x25Var.i0;
            fc5Var2 = x25Var.h0;
            x32.R(obj);
        } else {
            if (i5 == 2) {
                sj8Var2 = x25Var.i0;
                fc5Var3 = x25Var.h0;
                x32.R(obj);
                i2 = 0;
                jArr = new long[]{10000, 10000};
                sj8Var2.getClass();
                sj8Var2.n(null, s25.Y);
                x25Var.h0 = fc5Var3;
                x25Var.i0 = sj8Var2;
                x25Var.j0 = null;
                x25Var.k0 = jArr;
                x25Var.l0 = i2;
                x25Var.o0 = 3;
                objE = e(fc5Var3, r25.X, x25Var);
                if (objE != obj2) {
                }
                return obj2;
            }
            if (i5 != 3) {
                if (i5 != 4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i6 = x25Var.l0;
                jArr2 = x25Var.k0;
                sj8Var3 = x25Var.i0;
                fc5Var4 = x25Var.h0;
                x32.R(obj);
                sj8 sj8Var4 = sj8Var3;
                i2 = i6;
                sj8Var2 = sj8Var4;
                jArr = jArr2;
                fc5Var3 = fc5Var4;
                sj8Var2.getClass();
                sj8Var2.n(null, s25.Y);
                x25Var.h0 = fc5Var3;
                x25Var.i0 = sj8Var2;
                x25Var.j0 = null;
                x25Var.k0 = jArr;
                x25Var.l0 = i2;
                x25Var.o0 = 3;
                objE = e(fc5Var3, r25.X, x25Var);
                if (objE != obj2) {
                    int i7 = i2;
                    sj8Var3 = sj8Var2;
                    i3 = i7;
                    fc5Var4 = fc5Var3;
                    jArr2 = jArr;
                    obj = objE;
                    if (tt3.o0((bq2) obj, zp2.a)) {
                        sj8Var3.getClass();
                        sj8Var3.n(null, s25.h0);
                        return dj9Var;
                    }
                    sj8Var3.getClass();
                    sj8Var3.n(null, s25.Z);
                    long j2 = (i3 < 0 || i3 >= jArr2.length) ? 30000L : jArr2[i3];
                    i6 = i3 + 1;
                    j9 j9Var = new j9(this, ek1Var, (byte) 25);
                    x25Var.h0 = fc5Var4;
                    x25Var.i0 = sj8Var3;
                    x25Var.j0 = null;
                    x25Var.k0 = jArr2;
                    x25Var.l0 = i6;
                    x25Var.o0 = 4;
                }
                return obj2;
            }
            i3 = x25Var.l0;
            jArr2 = x25Var.k0;
            sj8Var3 = x25Var.i0;
            fc5Var4 = x25Var.h0;
            x32.R(obj);
            if (tt3.o0((bq2) obj, zp2.a)) {
            }
        }
        c15 c15Var = (c15) obj;
        if ((c15Var != null && !tt3.o0(c15Var.b, "none")) || (c15Var != null && (!((Boolean) this.d.getValue()).booleanValue() || !this.e.add(str)))) {
            return dj9Var;
        }
        x25Var.h0 = fc5Var2;
        x25Var.i0 = sj8Var;
        x25Var.j0 = null;
        x25Var.o0 = 2;
        if (s38.z0(500L, x25Var) != obj2) {
            sj8Var2 = sj8Var;
            fc5Var3 = fc5Var2;
            i2 = 0;
            jArr = new long[]{10000, 10000};
            sj8Var2.getClass();
            sj8Var2.n(null, s25.Y);
            x25Var.h0 = fc5Var3;
            x25Var.i0 = sj8Var2;
            x25Var.j0 = null;
            x25Var.k0 = jArr;
            x25Var.l0 = i2;
            x25Var.o0 = 3;
            objE = e(fc5Var3, r25.X, x25Var);
            if (objE != obj2) {
            }
        }
        return obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum g(fc5 fc5Var, r25 r25Var, fk1 fk1Var) {
        y25 y25Var;
        String str;
        r25 r25Var2;
        String str2;
        bq2 bq2Var;
        if (fk1Var instanceof y25) {
            y25Var = (y25) fk1Var;
            int i2 = y25Var.m0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                y25Var.m0 = i2 - Integer.MIN_VALUE;
            } else {
                y25Var = new y25(this, fk1Var);
            }
        }
        Object objB = y25Var.k0;
        int i3 = y25Var.m0;
        jm1 jm1Var = jm1.X;
        if (i3 == 0) {
            x32.R(objB);
            a15 a15VarB = b();
            String str3 = fc5Var.a;
            str3.getClass();
            y25Var.h0 = fc5Var;
            y25Var.i0 = r25Var;
            y25Var.m0 = 1;
            objB = a15VarB.b(str3, y25Var);
            if (objB != jm1Var) {
            }
            return jm1Var;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = y25Var.j0;
            r25Var2 = y25Var.i0;
            x32.R(objB);
            bq2Var = (bq2) objB;
            if (!(bq2Var instanceof yp2)) {
                List list = zz4.a;
                return zz4.i(((yp2) bq2Var).a.a.b).equals(str2) ? pz4.Y : pz4.X;
            }
            if (bq2Var instanceof aq2) {
                return r25Var2 == r25.Z ? pz4.i0 : pz4.Z;
            }
            if (tt3.o0(bq2Var, zp2.a)) {
                return pz4.h0;
            }
            k91.d();
            return null;
        }
        r25Var = y25Var.i0;
        fc5Var = y25Var.h0;
        x32.R(objB);
        c15 c15Var = (c15) objB;
        if (c15Var != null) {
            str = c15Var.c;
            if (str == null) {
                str = c15Var.d;
            }
        } else {
            str = null;
        }
        y25Var.h0 = null;
        y25Var.i0 = r25Var;
        y25Var.j0 = str;
        y25Var.m0 = 2;
        objB = e(fc5Var, r25Var, y25Var);
        if (objB != jm1Var) {
            r25Var2 = r25Var;
            str2 = str;
            bq2Var = (bq2) objB;
            if (!(bq2Var instanceof yp2)) {
            }
        }
        return jm1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006a A[PHI: r0
      0x006a: PHI (r0v25 java.lang.String) = (r0v6 java.lang.String), (r0v26 java.lang.String) binds: [B:27:0x0072, B:21:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0080 A[PHI: r0
      0x0080: PHI (r0v23 java.lang.String) = (r0v10 java.lang.String), (r0v24 java.lang.String) binds: [B:38:0x0088, B:32:0x007d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(fc5 fc5Var, fk1 fk1Var) {
        d35 d35Var;
        wc5 wc5Var;
        String str;
        String str2;
        String str3;
        Integer num;
        String str4;
        String string;
        if (fk1Var instanceof d35) {
            d35Var = (d35) fk1Var;
            int i2 = d35Var.l0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                d35Var.l0 = i2 - Integer.MIN_VALUE;
            } else {
                d35Var = new d35(this, fk1Var);
            }
        }
        Object obj = d35Var.j0;
        int i3 = d35Var.l0;
        Object[] objArr = 0;
        if (i3 == 0) {
            x32.R(obj);
            String str5 = fc5Var.a;
            str5.getClass();
            wc5 wc5Var2 = fc5Var.d;
            wc5Var2.getClass();
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            i53 i53Var = new i53(this, str5, objArr == true ? 1 : 0, (byte) 24);
            d35Var.h0 = str5;
            d35Var.i0 = wc5Var2;
            d35Var.l0 = 1;
            Object objX0 = rr5.x0(mw1Var, i53Var, d35Var);
            jm1 jm1Var = jm1.X;
            if (objX0 == jm1Var) {
                return jm1Var;
            }
            obj = objX0;
            wc5Var = wc5Var2;
            str = str5;
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wc5Var = d35Var.i0;
            str = d35Var.h0;
            x32.R(obj);
        }
        xb8 xb8Var = (xb8) obj;
        CharSequence charSequence = wc5Var.a;
        if (charSequence == null || (string = charSequence.toString()) == null) {
            String string2 = xb8Var != null ? xb8Var.b : null;
            str2 = string2 == null ? "" : string2;
        }
        CharSequence charSequence2 = wc5Var.b;
        if (charSequence2 == null || (string = charSequence2.toString()) == null) {
            String string3 = xb8Var != null ? xb8Var.c : null;
            str3 = string3 != null ? string3 : "";
        }
        List listS0 = rp8.s0(str3, new String[]{", "}, 6);
        ArrayList arrayList = new ArrayList(j81.r0(listS0, 10));
        Iterator it = listS0.iterator();
        while (it.hasNext()) {
            um2.u((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayList.get(i4);
            i4++;
            if (((String) obj2).length() > 0) {
                arrayList2.add(obj2);
            }
        }
        Bundle bundle = wc5Var.J;
        if (bundle != null) {
            Integer num2 = new Integer(bundle.getInt("duration_sec"));
            if (num2.intValue() <= 0) {
                num2 = null;
            }
            if (num2 != null) {
                num = num2;
            } else if (xb8Var != null) {
                num2 = xb8Var.g;
                num = num2;
            } else {
                num = null;
            }
        }
        String str6 = (zp8.N(str, "local:", false) || str.length() != 11) ? null : str;
        CharSequence charSequence3 = wc5Var.c;
        if (charSequence3 == null || (string = charSequence3.toString()) == null) {
            str4 = xb8Var != null ? xb8Var.f : null;
        } else {
            str4 = string;
        }
        return new yc8(str2, arrayList2, str4, num, str6, xb8Var != null && xb8Var.j);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00aa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(String str, fk1 fk1Var) {
        e35 e35Var;
        String str2;
        q25 q25Var;
        String str3;
        String str4;
        k35 k35Var;
        String str5;
        if (fk1Var instanceof e35) {
            e35Var = (e35) fk1Var;
            int i2 = e35Var.l0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e35Var.l0 = i2 - Integer.MIN_VALUE;
            } else {
                e35Var = new e35(this, fk1Var);
            }
        }
        e35 e35Var2 = e35Var;
        Object objV = e35Var2.j0;
        int i3 = e35Var2.l0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (i3 == 0) {
            x32.R(objV);
            a15 a15VarB = b();
            e35Var2.h0 = str;
            e35Var2.l0 = 1;
            objV = sd0.V(e35Var2, new y05(str, (byte) 0), a15VarB.a, true, false);
            if (objV != jm1Var) {
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 == 4) {
                        x32.R(objV);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str5 = e35Var2.h0;
                x32.R(objV);
                k35Var = this;
                e35Var2.h0 = null;
                e35Var2.i0 = null;
                e35Var2.l0 = 4;
                return k35Var.l(str5, "previous", e35Var2) != jm1Var ? jm1Var : dj9Var;
            }
            q25Var = e35Var2.i0;
            String str6 = e35Var2.h0;
            x32.R(objV);
            str2 = str6;
            str3 = q25Var.b;
            str4 = q25Var.c;
            e35Var2.h0 = str2;
            e35Var2.i0 = null;
            e35Var2.l0 = 3;
            k35Var = this;
            if (k35Var.r(str2, str3, str4, true, (c15) objV, e35Var2) != jm1Var) {
                str5 = str2;
                e35Var2.h0 = null;
                e35Var2.i0 = null;
                e35Var2.l0 = 4;
                if (k35Var.l(str5, "previous", e35Var2) != jm1Var) {
                }
            }
        }
        str = e35Var2.h0;
        x32.R(objV);
        q25 q25Var2 = (q25) objV;
        if (q25Var2 != null) {
            a15 a15VarB2 = b();
            e35Var2.h0 = str;
            e35Var2.i0 = q25Var2;
            e35Var2.l0 = 2;
            Object objB = a15VarB2.b(str, e35Var2);
            if (objB != jm1Var) {
                str2 = str;
                q25Var = q25Var2;
                objV = objB;
                str3 = q25Var.b;
                str4 = q25Var.c;
                e35Var2.h0 = str2;
                e35Var2.i0 = null;
                e35Var2.l0 = 3;
                k35Var = this;
                if (k35Var.r(str2, str3, str4, true, (c15) objV, e35Var2) != jm1Var) {
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007c, code lost:
    
        if (r9.r(r2, r11, r4, r5, (defpackage.c15) r13, r7) == r8) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(String str, String str2, String str3, fk1 fk1Var) {
        f35 f35Var;
        String str4;
        if (fk1Var instanceof f35) {
            f35Var = (f35) fk1Var;
            int i2 = f35Var.o0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                f35Var.o0 = i2 - Integer.MIN_VALUE;
            } else {
                f35Var = new f35(this, fk1Var);
            }
        }
        f35 f35Var2 = f35Var;
        Object objB = f35Var2.m0;
        int i3 = f35Var2.o0;
        boolean z = true;
        jm1 jm1Var = jm1.X;
        if (i3 == 0) {
            x32.R(objB);
            if (rp8.e0(str3)) {
                str3 = "manual";
            }
            a15 a15VarB = b();
            f35Var2.h0 = this;
            f35Var2.i0 = str;
            f35Var2.j0 = str2;
            f35Var2.k0 = str3;
            f35Var2.l0 = true;
            f35Var2.o0 = 1;
            objB = a15VarB.b(str, f35Var2);
            if (objB != jm1Var) {
                str4 = str3;
            }
            return jm1Var;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                x32.R(objB);
                return dj9.a;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = f35Var2.l0;
        String str5 = f35Var2.k0;
        str2 = f35Var2.j0;
        str = f35Var2.i0;
        k35 k35Var = f35Var2.h0;
        x32.R(objB);
        str4 = str5;
        this = k35Var;
        boolean z2 = z;
        String str6 = str;
        f35Var2.h0 = null;
        f35Var2.i0 = null;
        f35Var2.j0 = null;
        f35Var2.k0 = null;
        f35Var2.o0 = 2;
    }

    public final Object k(String str, long j2, vt8 vt8Var) {
        a15 a15VarB = b();
        Object objV = sd0.V(vt8Var, new jq4((byte) 1, (int) v62.C(j2, -15000L, 15000L), str), a15VarB.a, false, true);
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (objV != jm1Var) {
            objV = dj9Var;
        }
        return objV == jm1Var ? objV : dj9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(String str, String str2, fk1 fk1Var) {
        g35 g35Var;
        if (fk1Var instanceof g35) {
            g35Var = (g35) fk1Var;
            int i2 = g35Var.j0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                g35Var.j0 = i2 - Integer.MIN_VALUE;
            } else {
                g35Var = new g35(this, fk1Var);
            }
        }
        Object obj = g35Var.h0;
        int i3 = g35Var.j0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (i3 == 0) {
            x32.R(obj);
            a15 a15VarB = b();
            l25 l25Var = new l25(System.currentTimeMillis(), str, str2);
            g35Var.j0 = 1;
            Object objV = sd0.V(g35Var, new ac4(a15VarB, l25Var, (byte) 10), a15VarB.a, false, true);
            if (objV != jm1Var) {
                objV = dj9Var;
            }
            if (objV != jm1Var) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                x32.R(obj);
                return dj9Var;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        a15 a15VarB2 = b();
        g35Var.j0 = 2;
        Object objV2 = sd0.V(g35Var, new vz4((byte) 8), a15VarB2.a, false, true);
        if (objV2 != jm1Var) {
            objV2 = dj9Var;
        }
        return objV2 == jm1Var ? jm1Var : dj9Var;
    }

    public final Object m(String str, ArrayList arrayList, String str2, String str3, fk1 fk1Var) {
        a15 a15VarB = b();
        Object objV = sd0.V(fk1Var, new z05(arrayList != null ? i81.Q0(arrayList, "\n", null, null, new n15((byte) 9), 30) : null, str2, str3, str, (byte) 0), a15VarB.a, false, true);
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (objV != jm1Var) {
            objV = dj9Var;
        }
        return objV == jm1Var ? objV : dj9Var;
    }

    public final uv0 n(fc5 fc5Var, boolean z) {
        fc5Var.getClass();
        return new uv0(new r04(this, fc5Var, z, (ek1) null), de2.X, -2, xf0.X);
    }

    public final sj8 o(String str) {
        sj8 sj8Var;
        synchronized (this.g) {
            try {
                vn vnVar = this.g;
                Object objK = vnVar.get(str);
                if (objK == null) {
                    objK = k75.k(s25.X);
                    vnVar.put(str, objK);
                }
                sj8Var = (sj8) objK;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sj8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(String str, k67 k67Var, c15 c15Var, boolean z, fk1 fk1Var) {
        h35 h35Var;
        k35 k35Var;
        k67 k67Var2;
        c15 c15Var2;
        boolean z2;
        String str2 = str;
        if (fk1Var instanceof h35) {
            h35Var = (h35) fk1Var;
            int i2 = h35Var.n0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                h35Var.n0 = i2 - Integer.MIN_VALUE;
                k35Var = this;
            } else {
                k35Var = this;
                h35Var = new h35(k35Var, fk1Var);
            }
        }
        h35 h35Var2 = h35Var;
        Object objB = h35Var2.l0;
        int i3 = h35Var2.n0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (i3 == 0) {
            x32.R(objB);
            a15 a15VarB = k35Var.b();
            h35Var2.h0 = str2;
            k67Var2 = k67Var;
            h35Var2.i0 = k67Var2;
            c15Var2 = c15Var;
            h35Var2.j0 = c15Var2;
            z2 = z;
            h35Var2.k0 = z2;
            h35Var2.n0 = 1;
            objB = a15VarB.b(str2, h35Var2);
            if (objB != jm1Var) {
            }
            return jm1Var;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                x32.R(objB);
                return dj9Var;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        boolean z3 = h35Var2.k0;
        c15 c15Var3 = h35Var2.j0;
        k67 k67Var3 = h35Var2.i0;
        String str3 = h35Var2.h0;
        x32.R(objB);
        z2 = z3;
        str2 = str3;
        c15Var2 = c15Var3;
        k67Var2 = k67Var3;
        c15 c15Var4 = (c15) objB;
        if (!z2 || c15Var4 == null || tt3.o0(c15Var4.b, "none") || (c15Var2 != null && !tt3.o0(c15Var2.b, "none") && c15Var2.g == c15Var4.g && !c15Var4.f)) {
            List list = zz4.a;
            String strI = zz4.i(k67Var2.a.b);
            String str4 = k67Var2.a.a.X;
            h35Var2.h0 = null;
            h35Var2.i0 = null;
            h35Var2.j0 = null;
            h35Var2.k0 = z2;
            h35Var2.n0 = 2;
            if (k35Var.r(str2, strI, str4, false, c15Var4, h35Var2) == jm1Var) {
                return jm1Var;
            }
        }
        return dj9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rc8 q(c15 c15Var) {
        b15 b15VarD;
        List list;
        String str = c15Var.b;
        String str2 = c15Var.a;
        if (!tt3.o0(str, "none")) {
            String str3 = c15Var.c;
            if (str3 == null) {
                str3 = c15Var.d;
            }
            String str4 = str3;
            if (str4 != null) {
                String str5 = str2 + "#" + str4.length() + "#" + str4.hashCode();
                LruCache lruCache = this.f;
                g76 g76Var = (g76) lruCache.get(str5);
                if (g76Var == null) {
                    try {
                        b15VarD = zz4.d(str4);
                    } catch (RuntimeException e) {
                        Log.w("AuvalysLyrics", "lyrics of " + str2 + " could not be read", e);
                        b15VarD = b15.c;
                    }
                    g76 g76Var2 = new g76(b15VarD, new v45(b15VarD));
                    lruCache.put(str5, g76Var2);
                    g76Var = g76Var2;
                }
                b15 b15Var = (b15) g76Var.X;
                v45 v45Var = (v45) g76Var.Y;
                String str6 = c15Var.h;
                if (str6 != null) {
                    List listR0 = rp8.r0(str6, new char[]{'\n'});
                    list = listR0.size() == b15Var.a.size() ? listR0 : null;
                }
                return new rc8(c15Var.a, b15Var, v45Var, c15Var.b, c15Var.e, c15Var.f, c15Var.k, list, c15Var.i, c15Var.j, str4);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [c15, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(String str, String str2, String str3, boolean z, c15 c15Var, fk1 fk1Var) {
        j35 j35Var;
        String str4;
        boolean z2;
        boolean zB;
        boolean z3;
        ?? r5;
        String str5 = str2;
        String str6 = str3;
        c15 c15Var2 = c15Var;
        if (fk1Var instanceof j35) {
            j35Var = (j35) fk1Var;
            int i2 = j35Var.p0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                j35Var.p0 = i2 - Integer.MIN_VALUE;
            } else {
                j35Var = new j35(this, fk1Var);
            }
        }
        j35 j35Var2 = j35Var;
        Object obj = j35Var2.n0;
        int i3 = j35Var2.p0;
        Object obj2 = dj9.a;
        Object obj3 = jm1.X;
        if (i3 == 0) {
            x32.R(obj);
            if (c15Var2 != null) {
                String str7 = c15Var2.b;
                if (!tt3.o0(str7, "none")) {
                    String str8 = c15Var2.c;
                    if (str8 == null) {
                        str8 = c15Var2.d;
                    }
                    if (tt3.o0(str8, str5) && tt3.o0(str7, str6)) {
                        if (z && !c15Var2.f) {
                            a15 a15VarB = b();
                            c15 c15VarA = c15.a(c15Var2, 0, System.currentTimeMillis(), false, 1951);
                            j35Var2.h0 = null;
                            j35Var2.i0 = null;
                            j35Var2.j0 = null;
                            j35Var2.k0 = null;
                            j35Var2.l0 = z;
                            j35Var2.p0 = 1;
                            if (a15VarB.c(c15VarA, j35Var2) == obj3) {
                            }
                        }
                        return obj2;
                    }
                    return obj3;
                }
            }
            j35Var2.h0 = str;
            j35Var2.i0 = str5;
            j35Var2.j0 = str6;
            j35Var2.k0 = c15Var2;
            j35Var2.l0 = z;
            j35Var2.p0 = 2;
            if (d(str, c15Var2, j35Var2) != obj3) {
                str4 = str;
                z2 = z;
            }
            return obj3;
        }
        if (i3 == 1) {
            x32.R(obj);
            return obj2;
        }
        if (i3 != 2) {
            if (i3 != 3) {
                if (i3 == 4) {
                    x32.R(obj);
                    return obj2;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zB = j35Var2.m0;
            z3 = j35Var2.l0;
            x32.R(obj);
            r5 = 0;
            if (z3) {
                a15 a15VarB2 = b();
                j35Var2.h0 = r5;
                j35Var2.i0 = r5;
                j35Var2.j0 = r5;
                j35Var2.k0 = r5;
                j35Var2.l0 = z3;
                j35Var2.m0 = zB;
                j35Var2.p0 = 4;
                Object objV = sd0.V(j35Var2, new vz4((byte) 9), a15VarB2.a, false, true);
                if (objV != obj3) {
                    objV = obj2;
                }
                if (objV == obj3) {
                    return obj3;
                }
            }
            return obj2;
        }
        boolean z4 = j35Var2.l0;
        c15 c15Var3 = j35Var2.k0;
        str6 = j35Var2.j0;
        String str9 = j35Var2.i0;
        String str10 = j35Var2.h0;
        x32.R(obj);
        z2 = z4;
        str4 = str10;
        c15Var2 = c15Var3;
        str5 = str9;
        String str11 = str6;
        zB = zz4.d(str5).b();
        a15 a15VarB3 = b();
        c15 c15Var4 = new c15(str4, str11, zB ? str5 : null, zB ? null : str5, c15Var2 != null ? c15Var2.e : 0, z2, System.currentTimeMillis(), c15Var2 != null ? c15Var2.k : true, 896);
        z3 = z2;
        r5 = 0;
        j35Var2.h0 = null;
        j35Var2.i0 = null;
        j35Var2.j0 = null;
        j35Var2.k0 = null;
        j35Var2.l0 = z3;
        j35Var2.m0 = zB;
        j35Var2.p0 = 3;
        if (a15VarB3.c(c15Var4, j35Var2) != obj3) {
            if (z3) {
            }
            return obj2;
        }
        return obj3;
    }
}
