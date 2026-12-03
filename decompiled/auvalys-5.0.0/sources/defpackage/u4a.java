package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u4a implements o45 {
    public final aj0 a;
    public final ya4 b;

    public u4a(aj0 aj0Var, ya4 ya4Var) {
        aj0Var.getClass();
        this.a = aj0Var;
        this.b = ya4Var;
        ww6 ww6Var = fe8.i0;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c5  */
    @Override // defpackage.o45
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(yc8 yc8Var, ek1 ek1Var) {
        t4a t4aVar;
        t4a t4aVar2;
        Object next;
        String lowerCase;
        String strA;
        Long l;
        Object next2;
        String lowerCase2;
        rg3 rg3Var;
        long j;
        if (ek1Var instanceof t4a) {
            t4aVar = (t4a) ek1Var;
            int i = t4aVar.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                t4aVar.k0 = i - Integer.MIN_VALUE;
            } else {
                t4aVar = new t4a(this, (fk1) ek1Var);
            }
        }
        t4a t4aVar3 = t4aVar;
        Object objB = t4aVar3.i0;
        int i2 = t4aVar3.k0;
        byte b = 2;
        b15 b15Var = null;
        jm1 jm1Var = jm1.X;
        try {
            if (i2 == 0) {
                x32.R(objB);
                String str = yc8Var.e;
                if (str != null) {
                    if (!yc8Var.b()) {
                        str = null;
                    }
                    if (str != null) {
                        wq3 wq3Var = (wq3) this.a.X;
                        v21 v21Var = w21.c;
                        w2a w2aVar = new w2a(str, b);
                        t4aVar3.k0 = 1;
                        t4aVar2 = t4aVar3;
                        objB = wq3.b(wq3Var, v21Var, "player", null, false, null, w2aVar, t4aVar2, 20);
                        if (objB == jm1Var) {
                        }
                        return jm1Var;
                    }
                }
                return be8.a;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Long l2 = t4aVar3.h0;
                x32.R(objB);
                l = l2;
                rg3Var = (rg3) objB;
                if (rg3Var instanceof qg3) {
                    return k02.m(rg3Var);
                }
                List<h34> listA = zr8.a(zr8.f(zr8.g(((qg3) rg3Var).b), "events"));
                ArrayList arrayList = new ArrayList();
                long j2 = -1;
                for (h34 h34Var : listA) {
                    Double dC = zr8.c(zr8.f(h34Var, "tStartMs"));
                    if (dC != null) {
                        long jDoubleValue = (long) dC.doubleValue();
                        Double dC2 = zr8.c(zr8.f(h34Var, "dDurationMs"));
                        long jDoubleValue2 = dC2 != null ? (long) dC2.doubleValue() : 0L;
                        String strReplace = i81.Q0(zr8.a(zr8.f(h34Var, "segs")), "", null, null, new xu9((byte) 28), 30).replace('\n', ' ');
                        strReplace.getClass();
                        String string = rp8.D0(strReplace).toString();
                        int length = string.length() - 1;
                        int i3 = 0;
                        boolean z = false;
                        while (true) {
                            if (i3 > length) {
                                j = 0;
                                break;
                            }
                            j = 0;
                            char cCharAt = string.charAt(!z ? i3 : length);
                            boolean z2 = cCharAt == 9834 || cCharAt == 9835 || y76.L(cCharAt);
                            if (z) {
                                if (!z2) {
                                    break;
                                }
                                length--;
                            } else if (z2) {
                                i3++;
                            } else {
                                z = true;
                            }
                        }
                        String string2 = string.subSequence(i3, length + 1).toString();
                        String string3 = "";
                        if (string2.length() != 0 && (((!zp8.N(string2, "[", false) || !zp8.F(string2, "]", false)) && (!zp8.N(string2, "(", false) || !zp8.F(string2, ")", false))) || string2.length() >= 40)) {
                            StringBuilder sb = new StringBuilder();
                            int length2 = string2.length();
                            for (int i4 = 0; i4 < length2; i4++) {
                                char cCharAt2 = string2.charAt(i4);
                                if (cCharAt2 != ' ' || (sb.length() != 0 && rp8.f0(sb) != ' ')) {
                                    sb.append(cCharAt2);
                                }
                            }
                            string3 = sb.toString();
                        }
                        if (string3.length() != 0) {
                            if (j2 >= j && jDoubleValue - j2 > 1000) {
                                arrayList.add(new k05("", j2, 0L, (ArrayList) null, (ya) null, 60));
                            }
                            arrayList.add(new k05(string3, jDoubleValue, 0L, (ArrayList) null, (ya) null, 60));
                            j2 = jDoubleValue + jDoubleValue2;
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    if (j2 > 0) {
                        arrayList.add(new k05("", j2, 0L, (ArrayList) null, (ya) null, 60));
                    }
                    b15Var = new b15(zz4.f(arrayList));
                }
                b15 b15Var2 = b15Var;
                if (b15Var2 != null) {
                    List listY = r55.Y(new ht0(fe8.u0, b15Var2, null, null, l, true, false, null, 192));
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : listY) {
                        if (!((ht0) obj).b.c()) {
                            arrayList2.add(obj);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        return new ae8(arrayList2);
                    }
                }
                return be8.a;
            }
            x32.R(objB);
            t4aVar2 = t4aVar3;
            h34 h34Var2 = (h34) objB;
            h34Var2.getClass();
            h34 h34VarF = zr8.f(zr8.f(h34Var2, "captions"), "playerCaptionsTracklistRenderer");
            List listA2 = zr8.a(zr8.f(h34VarF, "captionTracks"));
            Iterator it = listA2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (tt3.o0(zr8.i(zr8.f((h34) next, "kind")), "asr")) {
                    break;
                }
            }
            h34 h34Var3 = (h34) next;
            String strI = zr8.i(h34Var3 != null ? zr8.f(h34Var3, "languageCode") : null);
            char c = '-';
            if (strI != null) {
                lowerCase = rp8.w0(strI, '-').toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                Iterator it2 = listA2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                    h34 h34Var4 = (h34) next2;
                    String strI2 = zr8.i(zr8.f(h34Var4, "languageCode"));
                    if (strI2 != null) {
                        lowerCase2 = rp8.w0(strI2, c).toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                    } else {
                        lowerCase2 = null;
                    }
                    if (tt3.o0(lowerCase2, lowerCase) && hk8.a(h34Var4) != null) {
                        break;
                    }
                    c = '-';
                }
                h34 h34Var5 = (h34) next2;
                if (h34Var5 != null) {
                    strA = hk8.a(h34Var5);
                } else {
                    h34 h34Var6 = (h34) i81.L0(zr8.a(zr8.f(h34VarF, "audioTracks")));
                    Double dC3 = zr8.c(h34Var6 != null ? zr8.f(h34Var6, "defaultCaptionTrackIndex") : null);
                    Integer numValueOf = dC3 != null ? Integer.valueOf((int) dC3.doubleValue()) : null;
                    if (numValueOf == null || (strA = hk8.a((h34) i81.M0(numValueOf.intValue(), listA2))) == null) {
                        Iterator it3 = listA2.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                strA = null;
                                break;
                            }
                            String strA2 = hk8.a((h34) it3.next());
                            if (strA2 != null) {
                                strA = strA2;
                                break;
                            }
                        }
                    }
                }
                if (strA != null) {
                    Double dC4 = zr8.c(zr8.f(zr8.f(h34Var2, "videoDetails"), "lengthSeconds"));
                    Long l3 = dC4 != null ? new Long((long) (dC4.doubleValue() * 1000.0d)) : null;
                    String strConcat = strA.concat("&fmt=json3");
                    t4aVar2.h0 = l3;
                    t4aVar2.k0 = 2;
                    Object objJ = ya4.J(this.b, strConcat, null, 0L, t4aVar2, 126);
                    if (objJ != jm1Var) {
                        l = l3;
                        objB = objJ;
                        rg3Var = (rg3) objB;
                        if (rg3Var instanceof qg3) {
                        }
                    }
                    return jm1Var;
                }
            }
            return be8.a;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return ut8.s(e2);
        }
    }

    @Override // defpackage.o45
    public final fe8 getId() {
        return fe8.u0;
    }
}
