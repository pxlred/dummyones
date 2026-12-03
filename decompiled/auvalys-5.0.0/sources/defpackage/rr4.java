package defpackage;

import android.os.SystemClock;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rr4 {
    public static final rr4 a = new rr4();
    public static final sj8 b;
    public static final sj8 c;
    public static volatile boolean d;

    static {
        sj8 sj8VarK = k75.k(0L);
        b = sj8VarK;
        c = sj8VarK;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0176 A[Catch: all -> 0x0039, PHI: r5
      0x0176: PHI (r5v6 long) = (r5v4 long), (r5v4 long), (r5v4 long), (r5v5 long), (r5v4 long) binds: [B:84:0x0174, B:95:0x0197, B:102:0x01ac, B:103:0x01ae, B:90:0x0187] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0039, blocks: (B:14:0x0034, B:72:0x0137, B:74:0x013d, B:83:0x0167, B:85:0x0176, B:105:0x01b5, B:86:0x0178, B:88:0x017c, B:92:0x018a, B:94:0x0195, B:96:0x0199, B:103:0x01ae, B:75:0x0140, B:77:0x0144, B:78:0x0154, B:82:0x0164, B:21:0x0044, B:68:0x0119), top: B:112:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x018a A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:14:0x0034, B:72:0x0137, B:74:0x013d, B:83:0x0167, B:85:0x0176, B:105:0x01b5, B:86:0x0178, B:88:0x017c, B:92:0x018a, B:94:0x0195, B:96:0x0199, B:103:0x01ae, B:75:0x0140, B:77:0x0144, B:78:0x0154, B:82:0x0164, B:21:0x0044, B:68:0x0119), top: B:112:0x002c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(mt4 mt4Var, fk1 fk1Var) {
        qr4 qr4Var;
        int i;
        boolean z;
        Object pf7Var;
        Object of7Var;
        kp4 kp4Var;
        Object ur4Var;
        boolean z2;
        long j;
        if (fk1Var instanceof qr4) {
            qr4Var = (qr4) fk1Var;
            int i2 = qr4Var.k0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qr4Var.k0 = i2 - Integer.MIN_VALUE;
            } else {
                qr4Var = new qr4(this, fk1Var);
            }
        }
        qr4 qr4Var2 = qr4Var;
        Object obj = qr4Var2.i0;
        jm1 jm1Var = jm1.X;
        int i3 = qr4Var2.k0;
        try {
            if (i3 == 0) {
                x32.R(obj);
                kp4 kp4Var2 = (kp4) ln4.m.getValue();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                gs4 gs4Var = gs4.a;
                List list = (List) gs4.n.getValue();
                String strH = gs4.h();
                list.getClass();
                if (strH == null || rp8.e0(strH) || list.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it = list.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        if (tt3.o0(((au4) it.next()).c.a, strH) && (i = i + 1) < 0) {
                            r55.k0();
                            throw null;
                        }
                    }
                }
                Integer num = kp4Var2.d;
                int iIntValue = num != null ? num.intValue() : 5;
                sj8 sj8Var = b;
                long jLongValue = ((Number) sj8Var.getValue()).longValue();
                if (i >= iIntValue) {
                    of7Var = new of7(iIntValue);
                    z = true;
                } else {
                    if (jLongValue > jElapsedRealtime) {
                        z = true;
                        pf7Var = new qf7(iIntValue - i, jLongValue - jElapsedRealtime);
                    } else {
                        z = true;
                        pf7Var = new pf7(iIntValue - i);
                    }
                    of7Var = pf7Var;
                }
                if (of7Var instanceof of7) {
                    return new ur4("user_full");
                }
                if (of7Var instanceof qf7) {
                    return new ur4("rate_limited", new Long(((qf7) of7Var).b));
                }
                if (!(of7Var instanceof pf7)) {
                    k91.d();
                    return null;
                }
                if (d) {
                    return new ur4("rate_limited", new Long(kp4Var2.c));
                }
                d = z;
                sj8Var.n(null, new Long(jElapsedRealtime + kp4Var2.c));
                gs4 gs4Var2 = gs4.a;
                ln4 ln4Var = ln4.a;
                g94 g94Var = new g94(mt4Var, (byte) 13);
                qr4Var2.h0 = kp4Var2;
                qr4Var2.k0 = 2;
                Object objE = ln4.e(g94Var, 8000L, null, qr4Var2, 4);
                if (objE == jm1Var) {
                    return jm1Var;
                }
                kp4Var = kp4Var2;
                obj = objE;
            } else {
                if (i3 == 1) {
                    kp4Var = qr4Var2.h0;
                    x32.R(obj);
                    ur4Var = (vr4) obj;
                    sj8 sj8Var2 = b;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    long jLongValue2 = kp4Var.c;
                    ur4Var.getClass();
                    if (!(ur4Var instanceof tr4) && !(((z2 = ur4Var instanceof ur4)) && tt3.o0(((ur4) ur4Var).a, "no_answer"))) {
                        if (z2) {
                            ur4 ur4Var2 = (ur4) ur4Var;
                            if (tt3.o0(ur4Var2.a, "rate_limited")) {
                                Long l = ur4Var2.b;
                                if (l != null) {
                                    long jLongValue3 = l.longValue();
                                    if (1 > jLongValue3 || jLongValue3 >= 120001) {
                                        l = null;
                                    }
                                    if (l != null) {
                                        jLongValue2 = l.longValue();
                                    }
                                }
                                j = jElapsedRealtime2 + jLongValue2;
                            }
                        }
                        j = 0;
                    } else {
                        j = jElapsedRealtime2 + jLongValue2;
                    }
                    Long l2 = new Long(j);
                    sj8Var2.getClass();
                    sj8Var2.n(null, l2);
                    return ur4Var;
                }
                if (i3 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kp4Var = qr4Var2.h0;
                x32.R(obj);
            }
            xo4 xo4Var = (xo4) obj;
            if (xo4Var instanceof no4) {
                ur4Var = tr4.a;
            } else if (xo4Var instanceof lo4) {
                ur4Var = new ur4(((lo4) xo4Var).a, ((lo4) xo4Var).c);
            } else {
                ur4Var = new ur4(ln4.d.getValue() == en4.Z ? "no_answer" : "offline");
            }
            sj8 sj8Var22 = b;
            long jElapsedRealtime22 = SystemClock.elapsedRealtime();
            long jLongValue22 = kp4Var.c;
            ur4Var.getClass();
            if (!(ur4Var instanceof tr4)) {
                if (z2) {
                }
                j = 0;
            }
            Long l22 = new Long(j);
            sj8Var22.getClass();
            sj8Var22.n(null, l22);
            return ur4Var;
        } finally {
            d = false;
        }
    }
}
