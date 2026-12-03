package defpackage;

import ai.onnxruntime.R;
import android.graphics.drawable.Drawable;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gs7 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ gs7(gs7 gs7Var, w14 w14Var) {
        this.X = (byte) 19;
        this.Y = gs7Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        qo0 qo0VarC;
        hq2 hq2Var;
        hq2 hq2Var2;
        long j = 4294967295L;
        switch (this.X) {
            case 0:
                yg7 yg7Var = (yg7) this.Y;
                sp5 sp5Var = (sp5) obj;
                sp5Var.getClass();
                String strName = yg7Var.name();
                pr7 pr7Var = tr7.p;
                return um2.j(strName, ":", pr7.c(sp5Var));
            case 1:
                rn6 rn6Var = (rn6) obj;
                if (((fn5) this.Y).a(rn6Var.c)) {
                    rn6Var.a();
                }
                return dj9.a;
            case 2:
                uw7.l((ww7) obj, ((zi7) this.Y).a);
                return dj9.a;
            case 3:
                ((List) obj).add((Float) ((gb4) this.Y).a());
                return true;
            case 4:
                w6 w6Var = (w6) this.Y;
                obj.getClass();
                return w6Var.a();
            case 5:
                i08 i08Var = (i08) this.Y;
                z63 z63Var = (z63) obj;
                z63Var.c(z63Var.a() * i08Var.b);
                z63Var.B0(i08Var.c);
                z63Var.r(i08Var.d);
                z63Var.o(i08Var.e);
                z63Var.t(i08Var.f);
                return dj9.a;
            case 6:
                return new ms3(((p28) this.Y).i);
            case 7:
                g38 g38Var = (g38) this.Y;
                y34 y34Var = (y34) obj;
                y34Var.getClass();
                s22.a0(y34Var, "altitude", Double.valueOf((g38Var.a.b() * 350.0d) + 50.0d));
                y57 y57Var = g38Var.a;
                s22.a0(y34Var, "latitude", Double.valueOf((y57Var.b() * 120.0d) - 55.0d));
                s22.a0(y34Var, "longitude", Double.valueOf((y57Var.b() * 360.0d) - 180.0d));
                return dj9.a;
            case 8:
                f58 f58Var = (f58) this.Y;
                z63 z63Var2 = (z63) obj;
                z63Var2.q(f58Var.s0);
                z63Var2.i(f58Var.t0);
                z63Var2.m(f58Var.u0);
                z63Var2.s(0.0f);
                z63Var2.f(0.0f);
                z63Var2.c(f58Var.v0);
                z63Var2.k();
                z63Var2.n();
                z63Var2.e(f58Var.w0);
                z63Var2.v(f58Var.x0);
                z63Var2.N0(f58Var.y0);
                z63Var2.B0(f58Var.z0);
                z63Var2.r(f58Var.A0);
                z63Var2.g(null);
                z63Var2.o(f58Var.B0);
                z63Var2.t(f58Var.C0);
                z63Var2.W(f58Var.D0);
                z63Var2.h(f58Var.E0);
                z63Var2.p();
                z63Var2.c1(f58Var.F0);
                return dj9.a;
            case 9:
                v58 v58Var = (v58) this.Y;
                ex7 ex7Var = v58Var.f;
                ex7Var.getClass();
                if (!tt3.o0(v58Var.f, ex7Var)) {
                    qt6.b("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
                }
                uq5 uq5Var = v58Var.e;
                Object obj2 = v58Var.c;
                if (uq5Var != null) {
                    if (obj2 != null) {
                        qt6.b("workingSoleWatchedObject must be null when workingWatchSet is non-null");
                    }
                    uq5Var.a(obj);
                } else if (obj2 == null) {
                    v58Var.c = obj;
                } else {
                    uq5 uq5Var2 = lp7.a;
                    uq5 uq5Var3 = new uq5();
                    uq5Var3.a(obj2);
                    uq5Var3.a(obj);
                    v58Var.e = uq5Var3;
                    v58Var.c = null;
                }
                return dj9.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                return Boolean.valueOf(tt3.o0(((ln2) obj).a, (f88) this.Y));
            case DictionaryEntry.READING /* 11 */:
                v98 v98Var = (v98) this.Y;
                synchronized (v98Var.g) {
                    u98 u98Var = v98Var.i;
                    u98Var.getClass();
                    Object obj3 = u98Var.b;
                    obj3.getClass();
                    int i = u98Var.d;
                    hq5 hq5Var = u98Var.c;
                    if (hq5Var == null) {
                        hq5Var = new hq5();
                        u98Var.c = hq5Var;
                        u98Var.a().m(obj3, hq5Var);
                    }
                    u98Var.e(obj, i, obj3, hq5Var);
                }
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((no8) this.Y).b = System.currentTimeMillis();
                return dj9.a;
            case 13:
                wh5 wh5Var = (wh5) this.Y;
                y34 y34Var2 = (y34) obj;
                y34Var2.getClass();
                s22.a0(y34Var2, "songsAdded", Integer.valueOf(wh5Var.a));
                s22.a0(y34Var2, "likedAdded", Integer.valueOf(wh5Var.b));
                s22.a0(y34Var2, "playlistsCreated", Integer.valueOf(wh5Var.c));
                s22.a0(y34Var2, "playlistsExtended", Integer.valueOf(wh5Var.d));
                s22.a0(y34Var2, "playlistSongsAdded", Integer.valueOf(wh5Var.e));
                s22.a0(y34Var2, "savedAdded", Integer.valueOf(wh5Var.f));
                s22.a0(y34Var2, "savedSkipped", Integer.valueOf(wh5Var.g));
                s22.a0(y34Var2, "eventsAdded", Integer.valueOf(wh5Var.h));
                s22.a0(y34Var2, "searchesAdded", Integer.valueOf(wh5Var.i));
                return dj9.a;
            case 14:
                iv8 iv8Var = (iv8) this.Y;
                ((k42) obj).getClass();
                return new ca(iv8Var, (byte) 18);
            case 15:
                w19 w19Var = w19.X;
                f09 f09Var = (f09) this.Y;
                gb8 gb8Var = (gb8) obj;
                gb8Var.getClass();
                w19 w19Var2 = f09Var instanceof e09 ? w19Var : w19.Z;
                gb8 gb8Var2 = gb8.j0;
                int iB = R.string.temu_err_code;
                if (gb8Var != gb8Var2 || w19Var2 != w19Var) {
                    if ((gb8Var == gb8Var2 || gb8Var == gb8.i0) && w19Var2 == w19.Y) {
                        iB = R.string.temu_err_gone;
                    } else if (gb8Var == gb8.k0) {
                        iB = R.string.temu_err_full;
                    } else if (gb8Var == gb8.l0) {
                        iB = R.string.temu_err_too_many;
                    } else if (gb8Var != gb8.Z || w19Var2 != w19Var) {
                        iB = ua8.b(gb8Var);
                    }
                }
                return Integer.valueOf(iB);
            case 16:
                ac0 ac0Var = (ac0) this.Y;
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                float fB = f68.b(n92Var.b());
                int i2 = ac0Var.X;
                float f = fB / i2;
                int i3 = ac0Var.Y;
                int i4 = 0;
                while (i4 < i3) {
                    int i5 = 0;
                    while (i5 < i2) {
                        if (ac0Var.b(i5, i4)) {
                            int i6 = i5;
                            while (i6 < i2 && ac0Var.b(i6, i4)) {
                                i6++;
                            }
                            long j2 = j;
                            n92.I0(n92Var, -72057594037927936L, (Float.floatToRawIntBits(i4 * f) & j) | (Float.floatToRawIntBits(i5 * f) << 32), (Float.floatToRawIntBits(((i6 - i5) * f) + 0.5f) << 32) | (Float.floatToRawIntBits(0.5f + f) & j2), 0.0f, null, 0, 120);
                            i4 = i4;
                            i5 = i6;
                            j = j2;
                        } else {
                            i5++;
                        }
                    }
                    i4++;
                    j = j;
                }
                return dj9.a;
            case 17:
                Drawable drawable = (Drawable) this.Y;
                n92 n92Var2 = (n92) obj;
                it0 it0VarZ = n92Var2.H0().z();
                drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (n92Var2.b() >> 32)), (int) Float.intBitsToFloat((int) (4294967295L & n92Var2.b())));
                drawable.draw(xf.b(it0VarZ));
                return dj9.a;
            case 18:
                ((h13) obj).b((t39) this.Y);
                return dj9.a;
            case 19:
                gs7 gs7Var = (gs7) this.Y;
                of9 of9Var = (of9) obj;
                if (of9Var instanceof oa) {
                    gs7Var.b(((oa) of9Var).s0);
                    return Boolean.TRUE;
                }
                qi0.p("TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode.");
                return null;
            case 20:
                CharSequence charSequence = (CharSequence) this.Y;
                ww7 ww7Var = (ww7) obj;
                cpVar = charSequence instanceof cp ? (cp) charSequence : null;
                if (cpVar == null) {
                    cpVar = new cp(charSequence.toString());
                }
                v44[] v44VarArr = uw7.a;
                ww7Var.a(tw7.D, r55.Y(cpVar));
                return dj9.a;
            case 21:
                t59 t59Var = (t59) this.Y;
                float fFloatValue = ((Float) obj).floatValue();
                a86 a86Var = t59Var.a;
                float fH = a86Var.h() + fFloatValue;
                a86 a86Var2 = t59Var.b;
                if (fH > a86Var2.h()) {
                    fFloatValue = a86Var2.h() - a86Var.h();
                } else if (fH < 0.0f) {
                    fFloatValue = -a86Var.h();
                }
                a86Var.i(a86Var.h() + fFloatValue);
                return Float.valueOf(fFloatValue);
            case 22:
                h79 h79Var = (h79) this.Y;
                bp bpVar = (bp) obj;
                yo yoVar = (yo) bpVar.a;
                if (yoVar instanceof mj4) {
                    mj4 mj4Var = (mj4) yoVar;
                    if (mj4Var.b == null) {
                        return bp.a(bpVar, new mj4(mj4Var.a, h79Var, mj4Var.c), 0, 14);
                    }
                }
                if (!(yoVar instanceof lj4)) {
                    return bpVar;
                }
                lj4 lj4Var = (lj4) yoVar;
                return lj4Var.b == null ? bp.a(bpVar, new lj4(lj4Var.a, h79Var, lj4Var.c), 0, 14) : bpVar;
            case 23:
                ((jc9) this.Y).n0 = null;
                return dj9.a;
            case 24:
                return new ca((oe9) this.Y, (byte) 19);
            case 25:
                nm9 nm9Var = (nm9) this.Y;
                jo0 jo0Var = (jo0) obj;
                jo0Var.getClass();
                tp0 tp0Var = nm9Var.a;
                synchronized (tp0Var.c) {
                    if (tp0Var.d) {
                        throw new IllegalStateException("Check failed.");
                    }
                    my myVar = oo0.b;
                    my myVar2 = oo0.b;
                    myVar2.getClass();
                    qo0VarC = tp0Var.c(jo0Var, new oo0("CameraGraph-" + my.b.incrementAndGet(myVar2)));
                }
                return qo0VarC;
            case 26:
                ln9 ln9Var = (ln9) this.Y;
                String str = (String) obj;
                str.getClass();
                String strB = tn9.b(str);
                StringBuilder sb = new StringBuilder();
                int length = strB.length();
                for (int i7 = 0; i7 < length; i7++) {
                    char cCharAt = strB.charAt(i7);
                    if (('a' <= cCharAt && cCharAt < '{') || (('0' <= cCharAt && cCharAt < ':') || cCharAt == '_' || cCharAt == '.')) {
                        sb.append(cCharAt);
                    }
                }
                ln9Var.b.setValue(rp8.A0(20, sb.toString()));
                return dj9.a;
            case 27:
                return q7.a((q7) obj, ((hb8) this.Y).b, null, null, 0L, false, 0L, 0L, null, null, null, 0L, 0L, 0L, 0L, null, null, 131069);
            case 28:
                fp9 fp9Var = (fp9) this.Y;
                je9 je9Var = (je9) obj;
                kf2 kf2Var = kf2.X;
                kf2 kf2Var2 = kf2.Y;
                if (je9Var.c(kf2Var, kf2Var2)) {
                    dp9 dp9Var = fp9Var.t0.a.e;
                    return (dp9Var == null || (hq2Var2 = dp9Var.c) == null) ? qf2.f : hq2Var2;
                }
                if (!je9Var.c(kf2Var2, kf2.Z)) {
                    return qf2.f;
                }
                dp9 dp9Var2 = fp9Var.u0.a.e;
                return (dp9Var2 == null || (hq2Var = dp9Var2.c) == null) ? qf2.f : hq2Var;
            default:
                om1 om1Var = (om1) this.Y;
                long jLongValue = ((Long) obj).longValue();
                List list = om1Var.b;
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            ea9 ea9Var = (ea9) next;
                            long j3 = ea9Var.a;
                            if (jLongValue >= j3 && jLongValue < j3 + ea9Var.c) {
                                cpVar = next;
                            }
                        }
                    }
                    ea9 ea9Var2 = (ea9) cpVar;
                    if (ea9Var2 == null) {
                        ea9Var2 = (ea9) (jLongValue < ((ea9) i81.J0(list)).a ? i81.J0(list) : i81.R0(list));
                    }
                    jLongValue = (jLongValue - ea9Var2.a) + ea9Var2.b;
                    if (jLongValue < 0) {
                        jLongValue = 0;
                    }
                }
                return Long.valueOf(jLongValue);
        }
    }

    public /* synthetic */ gs7(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }
}
