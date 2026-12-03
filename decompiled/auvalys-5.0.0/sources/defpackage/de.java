package defpackage;

import ai.onnxruntime.OrtSession;
import android.app.KeyguardManager;
import android.os.Build;
import android.view.View;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.feature.ambient.AmbientActivity;
import com.auvalys.music.feature.lockscreen.LockScreenActivity;
import com.auvalys.music.feature.poster.PosterActivity;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class de extends h23 implements f13 {
    public final /* synthetic */ byte l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de() {
        super(0, il6.a, il6.class, "newLocalId", "newLocalId()Ljava/lang/String;", 0);
        this.l0 = (byte) 8;
    }

    /* JADX WARN: Removed duplicated region for block: B:192:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01c0  */
    @Override // defpackage.f13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() throws IOException {
        go0 go0Var;
        long j;
        long j2;
        boolean z = false;
        byte b = 7;
        byte b2 = 12;
        byte b3 = 1;
        ek1 ek1Var = null;
        switch (this.l0) {
            case 0:
                ((AmbientActivity) this.Y).finish();
                break;
            case 1:
                View view = (View) this.Y;
                int i = Build.VERSION.SDK_INT;
                if (i >= 30) {
                    k4.i(view);
                }
                if (i >= 29 && (r1 = fq.c(view)) != null) {
                    break;
                }
                break;
            case 2:
                ((Runnable) this.Y).run();
                break;
            case 3:
                e14 e14Var = (e14) this.Y;
                e14Var.e.setValue(null);
                rr5.Y(e14Var.a, null, null, new j9(e14Var, ek1Var, (byte) 16), 3);
                break;
            case 4:
                ((il6) this.Y).getClass();
                break;
            case 5:
                ((zy0) this.Y).close();
                break;
            case 6:
                ((RandomAccessFile) this.Y).close();
                break;
            case 7:
                ((zy0) this.Y).close();
                break;
            case 8:
                ((il6) this.Y).getClass();
                break;
            case 9:
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ov2 ov2Var = ov2.Z;
                tu2 tu2Var = (tu2) this.Y;
                uq5 uq5Var = tu2Var.c;
                uq5 uq5Var2 = tu2Var.d;
                zu2 zu2Var = tu2Var.a;
                sv2 sv2VarG = zu2Var.g();
                long j3 = -9187201950435737472L;
                if (sv2VarG == null) {
                    Object[] objArr = uq5Var2.b;
                    long[] jArr = uq5Var2.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i2 = 0;
                        while (true) {
                            long j4 = jArr[i2];
                            if ((((~j4) << 7) & j4 & j3) != j3) {
                                int i3 = 8 - ((~(i2 - length)) >>> 31);
                                int i4 = 0;
                                while (i4 < i3) {
                                    if ((j4 & 255) < 128) {
                                        j2 = j3;
                                        ((eu2) objArr[(i2 << 3) + i4]).U(ov2Var);
                                    } else {
                                        j2 = j3;
                                    }
                                    j4 >>= 8;
                                    i4++;
                                    j3 = j2;
                                }
                                j = j3;
                                if (i3 == 8) {
                                }
                            } else {
                                j = j3;
                            }
                            if (i2 != length) {
                                i2++;
                                j3 = j;
                            }
                        }
                    }
                } else if (sv2VarG.r0) {
                    if (uq5Var.c(sv2VarG)) {
                        sv2VarG.x1();
                    }
                    ov2 ov2VarW1 = sv2VarG.w1();
                    if (!sv2VarG.X.r0) {
                        gq3.b("visitAncestors called on an unattached node");
                    }
                    kl5 kl5Var = sv2VarG.X;
                    p74 p74VarA0 = eh9.A0(sv2VarG);
                    int i5 = 0;
                    while (p74VarA0 != null) {
                        if ((((kl5) p74VarA0.J0.g).h0 & 5120) != 0) {
                            while (kl5Var != null) {
                                int i6 = kl5Var.Z;
                                if ((i6 & 5120) != 0) {
                                    if ((i6 & 1024) != 0) {
                                        i5++;
                                    }
                                    if ((kl5Var instanceof eu2) && uq5Var2.c(kl5Var)) {
                                        if (i5 <= 1) {
                                            ((eu2) kl5Var).U(ov2VarW1);
                                        } else {
                                            ((eu2) kl5Var).U(ov2.Y);
                                        }
                                        uq5Var2.l(kl5Var);
                                    }
                                }
                                kl5Var = kl5Var.i0;
                            }
                        }
                        p74VarA0 = p74VarA0.u();
                        kl5Var = (p74VarA0 == null || (go0Var = p74VarA0.J0) == null) ? null : (wx8) go0Var.f;
                    }
                    Object[] objArr2 = uq5Var2.b;
                    long[] jArr2 = uq5Var2.a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i7 = 0;
                        while (true) {
                            long j5 = jArr2[i7];
                            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i8 = 8 - ((~(i7 - length2)) >>> 31);
                                for (int i9 = 0; i9 < i8; i9++) {
                                    if ((j5 & 255) < 128) {
                                        ((eu2) objArr2[(i7 << 3) + i9]).U(ov2Var);
                                    }
                                    j5 >>= 8;
                                }
                                if (i8 == 8) {
                                    if (i7 != length2) {
                                        i7++;
                                    }
                                }
                            }
                        }
                    }
                }
                if (zu2Var.g() == null || zu2Var.c.w1() == ov2Var) {
                    zu2Var.d();
                }
                uq5Var.b();
                uq5Var2.b();
                tu2Var.e = false;
                break;
            case DictionaryEntry.READING /* 11 */:
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((ln4) this.Y).getClass();
                break;
            case 13:
                LockScreenActivity lockScreenActivity = (LockScreenActivity) this.Y;
                int i10 = LockScreenActivity.A0;
                lockScreenActivity.getClass();
                try {
                    KeyguardManager keyguardManager = (KeyguardManager) lockScreenActivity.getSystemService(KeyguardManager.class);
                    if (keyguardManager == null || !keyguardManager.isKeyguardLocked()) {
                        lockScreenActivity.finish();
                    } else {
                        keyguardManager.requestDismissKeyguard(lockScreenActivity, new dx4(lockScreenActivity));
                    }
                } catch (RuntimeException unused) {
                    lockScreenActivity.finish();
                }
                break;
            case 14:
                ((LockScreenActivity) this.Y).finish();
                break;
            case 15:
                m06 m06Var = (m06) this.Y;
                m06Var.f.setValue(null);
                rr5.Y(m06Var.a, null, null, new gb((Object) m06Var, ek1Var, (byte) 17), 3);
                break;
            case 16:
                mu7 mu7Var = (mu7) this.Y;
                mu7Var.a.setValue(le2.X);
                mu7Var.b = -1;
                break;
            case 17:
                fn6 fn6Var = (fn6) this.Y;
                fn6Var.f.setValue(null);
                rr5.Y(fn6Var.a, null, null, new lv(fn6Var, ek1Var, b), 3);
                break;
            case 18:
                PosterActivity posterActivity = (PosterActivity) this.Y;
                int i11 = PosterActivity.A0;
                it6 it6VarI = posterActivity.i();
                it6VarI.m0();
                ls9 ls9Var = it6VarI.d0;
                if (ls9Var != null) {
                    ls9Var.close();
                }
                it6VarI.d0 = null;
                mr6 mr6Var = it6VarI.c;
                if (mr6Var != null) {
                    try {
                        kp2.w0(mr6Var.a);
                    } catch (Throwable unused2) {
                    }
                }
                it6VarI.c = null;
                posterActivity.finish();
                break;
            case 19:
                it6 it6Var = (it6) this.Y;
                it6Var.getClass();
                it6Var.i(new uq6(it6Var, b2));
                break;
            case 20:
                ((it6) this.Y).Q();
                break;
            case 21:
                ((it6) this.Y).Q();
                break;
            case 22:
                ((it6) this.Y).V();
                break;
            case 23:
                it6 it6Var2 = (it6) this.Y;
                it6Var2.h();
                it6Var2.m();
                it6Var2.k();
                mr6 mr6Var2 = it6Var2.c;
                if (mr6Var2 != null) {
                    w31 w31VarL0 = eh9.l0(it6Var2);
                    px1 px1Var = w32.a;
                    rr5.Y(w31VarL0, mw1.Z, null, new ns6(mr6Var2, ek1Var, b3), 2);
                }
                it6Var2.b0(true);
                it6Var2.R();
                break;
            case 24:
                ((it6) this.Y).i(new vq6((byte) 15));
                break;
            case 25:
                it6 it6Var3 = (it6) this.Y;
                hu7 hu7Var = hu7.a;
                et etVar = it6Var3.H;
                fp6 fp6Var = (fp6) (etVar.isEmpty() ? null : etVar.removeLast());
                if (fp6Var != null) {
                    it6Var3.q.setValue(Boolean.valueOf(!etVar.isEmpty()));
                    it6Var3.c0(fp6.a(fp6Var, null, null, null, null, null, null, 0.0f, null, null, null, null, it6Var3.s().l, it6Var3.s().m, it6Var3.s().n, it6Var3.s().o, 2047));
                    if (it6Var3.A() instanceof gu7) {
                        lu7 lu7VarA = it6Var3.A();
                        lu7VarA.getClass();
                        if (((gu7) lu7VarA).a >= it6Var3.s().c.size()) {
                            it6Var3.i0(hu7Var);
                        }
                    }
                    if (it6Var3.A() instanceof iu7) {
                        List list = it6Var3.s().j;
                        if (list == null || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                String str = ((dm8) it.next()).a;
                                lu7 lu7VarA2 = it6Var3.A();
                                lu7VarA2.getClass();
                                if (tt3.o0(str, ((iu7) lu7VarA2).a)) {
                                }
                            }
                            it6Var3.i0(hu7Var);
                        } else {
                            it6Var3.i0(hu7Var);
                        }
                    }
                    if (it6Var3.A() instanceof ju7) {
                        List list2 = it6Var3.s().k;
                        if (list2 == null || !list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                String str2 = ((w69) it2.next()).a;
                                lu7 lu7VarA3 = it6Var3.A();
                                lu7VarA3.getClass();
                                if (tt3.o0(str2, ((ju7) lu7VarA3).a)) {
                                }
                            }
                            it6Var3.i0(hu7Var);
                        } else {
                            it6Var3.i0(hu7Var);
                        }
                    }
                    if (it6Var3.s().b.size() == it6Var3.J.size()) {
                        List list3 = it6Var3.s().b;
                        ArrayList arrayList = new ArrayList(j81.r0(list3, 10));
                        Iterator it3 = list3.iterator();
                        while (it3.hasNext()) {
                            arrayList.add(((tr6) it3.next()).a);
                        }
                        List list4 = it6Var3.s().b;
                        ArrayList arrayList2 = new ArrayList(j81.r0(list4, 10));
                        Iterator it4 = list4.iterator();
                        while (it4.hasNext()) {
                            arrayList2.add(((tr6) it4.next()).a);
                        }
                        if (!arrayList.equals(i81.m1(arrayList2, it6Var3.J.size()))) {
                            rr5.Y(eh9.l0(it6Var3), null, null, new qs6(it6Var3, ek1Var, (byte) 5), 3);
                        }
                        it6Var3.E(it6Var3.s());
                        it6Var3.b0(true);
                        it6Var3.H();
                        it6Var3.R();
                    }
                }
                break;
            case 26:
                ((it6) this.Y).G();
                break;
            case 27:
                ((it6) this.Y).G();
                break;
            case 28:
                ((it6) this.Y).h();
                break;
            default:
                sm8 sm8Var = (sm8) this.Y;
                om8 om8Var = sm8Var.j;
                pr8 pr8Var = sm8Var.l;
                if (pr8Var != null) {
                    pr8Var.a = true;
                    try {
                        OrtSession.RunOptions runOptions = pr8Var.b;
                        if (runOptions != null) {
                            runOptions.setTerminate(true);
                        }
                    } catch (Throwable unused3) {
                    }
                }
                if ((om8Var != null ? om8Var.e : null) != null) {
                    sm8Var.m = om8Var;
                }
                sm8Var.d(null);
                sm8Var.i = om8Var;
                break;
        }
        return dj9.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ de(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.l0 = b;
    }
}
