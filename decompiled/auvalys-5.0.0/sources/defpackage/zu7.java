package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.Surface;
import android.widget.Toast;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zu7 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ zu7(vc7 vc7Var, bp bpVar, ke8 ke8Var) {
        this.X = (byte) 11;
        this.h0 = vc7Var;
        this.Y = bpVar;
        this.Z = ke8Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:307:0x077c  */
    /* JADX WARN: Type inference failed for: r8v6, types: [h69] */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        bp bpVar;
        Integer numE;
        Integer numD;
        Integer numD2;
        Integer numE2;
        c79 c79Var;
        c79 c79Var2;
        d79 d79Var;
        d79 d79Var2;
        c79 c79Var3;
        c79 c79Var4;
        d79 d79Var3;
        d79 d79Var4;
        Integer numD3;
        Integer numE3;
        Integer numE4;
        Integer numD4;
        ya4 ya4Var;
        byte b = this.X;
        byte b2 = 25;
        byte b3 = 4;
        final byte b4 = 2;
        byte b5 = 3;
        byte b6 = 15;
        ek1 ek1Var = null;
        h69 h69Var = null;
        ek1Var = null;
        dj9 dj9Var = dj9.a;
        final byte b7 = 1;
        Object obj2 = this.Z;
        Object obj3 = this.h0;
        Object obj4 = this.Y;
        switch (b) {
            case 0:
                vc7 vc7Var = (vc7) obj3;
                rn6 rn6Var = (rn6) obj;
                if (((fn5) obj4).d(rn6Var.c, (ou7) obj2)) {
                    rn6Var.a();
                    vc7Var.X = true;
                }
                return dj9Var;
            case 1:
                ((Integer) obj).getClass();
                ((zq5) obj4).setValue(null);
                s57.n((f13) obj2, (f13) obj3);
                return dj9Var;
            case 2:
                ((h13) obj4).b(y08.a((y08) obj2, null, null, null, null, (w08) ((List) obj3).get(((Integer) obj).intValue()), 0, 0, 111));
                return dj9Var;
            case 3:
                List list = (List) obj4;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                byte b8 = 21;
                lb4Var.c0(list.size(), new ls7(new fs7(b8), list, b6), new vv4(list, b8), new ce1(802480018, true, new lr6(list, (k76) obj2, (zq5) obj3, (byte) 8)));
                return dj9Var;
            case 4:
                ne1 ne1Var = (ne1) obj3;
                Throwable th = (Throwable) obj;
                ((x41) obj4).b(th);
                hg0 hg0Var = (hg0) ((aj0) obj2).Z;
                hg0Var.e(th, false);
                while (true) {
                    Object objA = iw0.a(hg0Var.m());
                    if (objA == null) {
                        return dj9Var;
                    }
                    ne1Var.l(objA, th);
                }
            case 5:
                b86 b86Var = (b86) obj3;
                cc9 cc9Var = (cc9) obj;
                cc9Var.getClass();
                ((zq5) obj4).setValue(cc9Var);
                i1a i1aVar = (i1a) ((zq5) obj2).getValue();
                if (i1aVar != null) {
                    i1aVar.b(cc9Var == cc9.Z, 0, 0, i1aVar.a, i1aVar.b);
                }
                b86Var.i(b86Var.h() + 1);
                return dj9Var;
            case 6:
                nm8 nm8Var = (nm8) obj4;
                ul9 ul9Var = (ul9) obj3;
                Throwable th2 = (Throwable) obj;
                if (!(th2 instanceof vj3) || ((vj3) th2).X != 3) {
                    throw null;
                }
                rr5.Y(nm8Var.Y.e, null, null, new bn(nm8Var, ul9Var, (lm8) null, (ek1) null), 3);
                return dj9Var;
            case 7:
                lb4 lb4Var2 = (lb4) obj;
                lb4Var2.getClass();
                ArrayList arrayList = kn8.a;
                lb4Var2.c0(arrayList.size(), new ls7(new hg8(b6), arrayList, b2), new lk(arrayList, b3), new ce1(802480018, true, new bz4(arrayList, obj4, obj2, (zq5) obj3, (byte) 4)));
                return dj9Var;
            case 8:
                ap8 ap8Var = (ap8) obj4;
                ((String) obj).getClass();
                return rr5.v(ap8Var.i, null, new wo8(ap8Var, (String) obj2, (String) obj3, null, (byte) 0), 3);
            case 9:
                im1 im1Var = (im1) obj4;
                Context context = (Context) obj2;
                nv8 nv8Var = (nv8) obj3;
                Uri uri = (Uri) obj;
                if (uri != null) {
                    rr5.Y(im1Var, null, null, new qo8(context, nv8Var, uri, null, (byte) 2), 3);
                }
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                Context context2 = (Context) obj4;
                zq5 zq5Var = (zq5) obj2;
                zq5 zq5Var2 = (zq5) obj3;
                if (((Boolean) obj).booleanValue()) {
                    zq5Var.setValue(null);
                    zq5Var2.setValue(fl5.a);
                } else {
                    Toast.makeText(context2, R.string.sync_camera_denied, 1).show();
                }
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                vc7 vc7Var2 = (vc7) obj3;
                bp bpVar2 = (bp) obj4;
                ke8 ke8Var = (ke8) obj2;
                bp bpVar3 = (bp) obj;
                if (vc7Var2.X) {
                    Object obj5 = bpVar3.a;
                    int i = bpVar3.c;
                    int i2 = bpVar3.b;
                    if ((obj5 instanceof ke8) && i2 == bpVar2.b && i == bpVar2.c) {
                        if (ke8Var == null) {
                            ke8Var = new ke8(0L, 0L, (ax2) null, (ww2) null, (xw2) null, (aw2) null, (String) null, 0L, (la0) null, (m69) null, (vw4) null, 0L, (l49) null, (g08) null, 65535);
                        }
                        bpVar = new bp(i2, i, ke8Var);
                    } else {
                        bpVar = bpVar3;
                    }
                }
                vc7Var2.X = bpVar2.equals(bpVar3);
                return bpVar;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                h13 h13Var = (h13) obj2;
                t69 t69Var = (t69) ((ad7) obj3).X;
                h69 h69VarA = ((xd5) obj4).a((List) obj);
                if (t69Var != null) {
                    t69Var.a(null, h69VarA);
                }
                h13Var.b(h69VarA);
                return dj9Var;
            case 13:
                f59 f59Var = (f59) obj2;
                vc7 vc7Var3 = (vc7) obj3;
                p59 p59Var = (p59) obj;
                switch (((a54) obj4).ordinal()) {
                    case 0:
                        p59Var.e.a = null;
                        if (p59Var.g.Y.length() > 0) {
                            if (!q79.c(p59Var.f)) {
                                boolean zF = p59Var.f();
                                long j = p59Var.f;
                                if (!zF) {
                                    int iE = q79.e(j);
                                    p59Var.q(iE, iE);
                                    break;
                                } else {
                                    int iF = q79.f(j);
                                    p59Var.q(iF, iF);
                                    break;
                                }
                            } else {
                                p59Var.i();
                                break;
                            }
                        }
                        break;
                    case 1:
                        p59Var.e.a = null;
                        if (p59Var.g.Y.length() > 0) {
                            if (!q79.c(p59Var.f)) {
                                boolean zF2 = p59Var.f();
                                long j2 = p59Var.f;
                                if (!zF2) {
                                    int iF2 = q79.f(j2);
                                    p59Var.q(iF2, iF2);
                                    break;
                                } else {
                                    int iE2 = q79.e(j2);
                                    p59Var.q(iE2, iE2);
                                    break;
                                }
                            } else {
                                p59Var.m();
                                break;
                            }
                        }
                        break;
                    case 2:
                        p79 p79Var = p59Var.e;
                        p79Var.a = null;
                        cp cpVar = p59Var.g;
                        String str = cpVar.Y;
                        String str2 = cpVar.Y;
                        if (str.length() > 0) {
                            if (!p59Var.f()) {
                                p79Var.a = null;
                                if (str2.length() > 0 && (numE = p59Var.e()) != null) {
                                    int iIntValue = numE.intValue();
                                    p59Var.q(iIntValue, iIntValue);
                                    break;
                                }
                            } else {
                                p79Var.a = null;
                                if (str2.length() > 0 && (numD = p59Var.d()) != null) {
                                    int iIntValue2 = numD.intValue();
                                    p59Var.q(iIntValue2, iIntValue2);
                                    break;
                                }
                            }
                        }
                        break;
                    case 3:
                        p79 p79Var2 = p59Var.e;
                        p79Var2.a = null;
                        cp cpVar2 = p59Var.g;
                        String str3 = cpVar2.Y;
                        String str4 = cpVar2.Y;
                        if (str3.length() > 0) {
                            if (!p59Var.f()) {
                                p79Var2.a = null;
                                if (str4.length() > 0 && (numD2 = p59Var.d()) != null) {
                                    int iIntValue3 = numD2.intValue();
                                    p59Var.q(iIntValue3, iIntValue3);
                                    break;
                                }
                            } else {
                                p79Var2.a = null;
                                if (str4.length() > 0 && (numE2 = p59Var.e()) != null) {
                                    int iIntValue4 = numE2.intValue();
                                    p59Var.q(iIntValue4, iIntValue4);
                                    break;
                                }
                            }
                        }
                        break;
                    case 4:
                        p59Var.j();
                        break;
                    case 5:
                        p59Var.l();
                        break;
                    case 6:
                        p59Var.o();
                        break;
                    case 7:
                        p59Var.n();
                        break;
                    case 8:
                        p59Var.e.a = null;
                        if (p59Var.g.Y.length() > 0) {
                            if (!p59Var.f()) {
                                p59Var.n();
                                break;
                            } else {
                                p59Var.o();
                                break;
                            }
                        }
                        break;
                    case 9:
                        p59Var.e.a = null;
                        if (p59Var.g.Y.length() > 0) {
                            if (!p59Var.f()) {
                                p59Var.o();
                                break;
                            } else {
                                p59Var.n();
                                break;
                            }
                        }
                        break;
                    case DictionaryEntry.BASE_FORM /* 10 */:
                        if (p59Var.g.Y.length() > 0 && (c79Var = p59Var.c) != null) {
                            int iG = p59Var.g(-1, c79Var);
                            p59Var.q(iG, iG);
                            break;
                        }
                        break;
                    case DictionaryEntry.READING /* 11 */:
                        if (p59Var.g.Y.length() > 0 && (c79Var2 = p59Var.c) != null) {
                            int iG2 = p59Var.g(1, c79Var2);
                            p59Var.q(iG2, iG2);
                            break;
                        }
                        break;
                    case DictionaryEntry.PRONUNCIATION /* 12 */:
                    case 48:
                        break;
                    case 13:
                        if (p59Var.g.Y.length() > 0 && (d79Var = p59Var.i) != null) {
                            int iH = p59Var.h(d79Var, -1);
                            p59Var.q(iH, iH);
                            break;
                        }
                        break;
                    case 14:
                        if (p59Var.g.Y.length() > 0 && (d79Var2 = p59Var.i) != null) {
                            int iH2 = p59Var.h(d79Var2, 1);
                            p59Var.q(iH2, iH2);
                            break;
                        }
                        break;
                    case 15:
                        p59Var.e.a = null;
                        if (p59Var.g.Y.length() > 0) {
                            p59Var.q(0, 0);
                            break;
                        }
                        break;
                    case 16:
                        p59Var.e.a = null;
                        cp cpVar3 = p59Var.g;
                        if (cpVar3.Y.length() > 0) {
                            int length = cpVar3.Y.length();
                            p59Var.q(length, length);
                            break;
                        }
                        break;
                    case 17:
                        f59Var.b.a(false);
                        break;
                    case 18:
                        f59Var.b.o();
                        break;
                    case 19:
                        f59Var.b.c();
                        break;
                    case 20:
                        List listA = p59Var.a(new mu8(b2));
                        if (listA != null) {
                            f59Var.a(listA);
                            break;
                        }
                        break;
                    case 21:
                        List listA2 = p59Var.a(new mu8((byte) 26));
                        if (listA2 != null) {
                            f59Var.a(listA2);
                            break;
                        }
                        break;
                    case 22:
                        List listA3 = p59Var.a(new mu8((byte) 27));
                        if (listA3 != null) {
                            f59Var.a(listA3);
                            break;
                        }
                        break;
                    case 23:
                        List listA4 = p59Var.a(new mu8((byte) 28));
                        if (listA4 != null) {
                            f59Var.a(listA4);
                            break;
                        }
                        break;
                    case 24:
                        List listA5 = p59Var.a(new mu8((byte) 29));
                        if (listA5 != null) {
                            f59Var.a(listA5);
                            break;
                        }
                        break;
                    case 25:
                        List listA6 = p59Var.a(new e59((byte) 0));
                        if (listA6 != null) {
                            f59Var.a(listA6);
                            break;
                        }
                        break;
                    case 26:
                        p59Var.e.a = null;
                        cp cpVar4 = p59Var.g;
                        if (cpVar4.Y.length() > 0) {
                            p59Var.q(0, cpVar4.Y.length());
                            break;
                        }
                        break;
                    case 27:
                        p59Var.i();
                        p59Var.p();
                        break;
                    case 28:
                        p59Var.m();
                        p59Var.p();
                        break;
                    case 29:
                        if (p59Var.g.Y.length() > 0 && (c79Var3 = p59Var.c) != null) {
                            int iG3 = p59Var.g(-1, c79Var3);
                            p59Var.q(iG3, iG3);
                        }
                        p59Var.p();
                        break;
                    case 30:
                        if (p59Var.g.Y.length() > 0 && (c79Var4 = p59Var.c) != null) {
                            int iG4 = p59Var.g(1, c79Var4);
                            p59Var.q(iG4, iG4);
                        }
                        p59Var.p();
                        break;
                    case 31:
                        if (p59Var.g.Y.length() > 0 && (d79Var3 = p59Var.i) != null) {
                            int iH3 = p59Var.h(d79Var3, -1);
                            p59Var.q(iH3, iH3);
                        }
                        p59Var.p();
                        break;
                    case 32:
                        if (p59Var.g.Y.length() > 0 && (d79Var4 = p59Var.i) != null) {
                            int iH4 = p59Var.h(d79Var4, 1);
                            p59Var.q(iH4, iH4);
                        }
                        p59Var.p();
                        break;
                    case 33:
                        p59Var.e.a = null;
                        if (p59Var.g.Y.length() > 0) {
                            p59Var.q(0, 0);
                        }
                        p59Var.p();
                        break;
                    case 34:
                        p59Var.e.a = null;
                        cp cpVar5 = p59Var.g;
                        if (cpVar5.Y.length() > 0) {
                            int length2 = cpVar5.Y.length();
                            p59Var.q(length2, length2);
                        }
                        p59Var.p();
                        break;
                    case 35:
                        p79 p79Var3 = p59Var.e;
                        p79Var3.a = null;
                        cp cpVar6 = p59Var.g;
                        String str5 = cpVar6.Y;
                        String str6 = cpVar6.Y;
                        if (str5.length() > 0) {
                            if (p59Var.f()) {
                                p79Var3.a = null;
                                if (str6.length() > 0 && (numE3 = p59Var.e()) != null) {
                                    int iIntValue5 = numE3.intValue();
                                    p59Var.q(iIntValue5, iIntValue5);
                                }
                            } else {
                                p79Var3.a = null;
                                if (str6.length() > 0 && (numD3 = p59Var.d()) != null) {
                                    int iIntValue6 = numD3.intValue();
                                    p59Var.q(iIntValue6, iIntValue6);
                                }
                            }
                        }
                        p59Var.p();
                        break;
                    case 36:
                        p79 p79Var4 = p59Var.e;
                        p79Var4.a = null;
                        cp cpVar7 = p59Var.g;
                        String str7 = cpVar7.Y;
                        String str8 = cpVar7.Y;
                        if (str7.length() > 0) {
                            if (p59Var.f()) {
                                p79Var4.a = null;
                                if (str8.length() > 0 && (numD4 = p59Var.d()) != null) {
                                    int iIntValue7 = numD4.intValue();
                                    p59Var.q(iIntValue7, iIntValue7);
                                }
                            } else {
                                p79Var4.a = null;
                                if (str8.length() > 0 && (numE4 = p59Var.e()) != null) {
                                    int iIntValue8 = numE4.intValue();
                                    p59Var.q(iIntValue8, iIntValue8);
                                }
                            }
                        }
                        p59Var.p();
                        break;
                    case 37:
                        p59Var.j();
                        p59Var.p();
                        break;
                    case 38:
                        p59Var.l();
                        p59Var.p();
                        break;
                    case 39:
                        p59Var.o();
                        p59Var.p();
                        break;
                    case 40:
                        p59Var.n();
                        p59Var.p();
                        break;
                    case 41:
                        p59Var.e.a = null;
                        if (p59Var.g.Y.length() > 0) {
                            if (p59Var.f()) {
                                p59Var.o();
                            } else {
                                p59Var.n();
                            }
                        }
                        p59Var.p();
                        break;
                    case 42:
                        p59Var.e.a = null;
                        if (p59Var.g.Y.length() > 0) {
                            if (p59Var.f()) {
                                p59Var.n();
                            } else {
                                p59Var.o();
                            }
                        }
                        p59Var.p();
                        break;
                    case 43:
                        p59Var.e.a = null;
                        if (p59Var.g.Y.length() > 0) {
                            long j3 = p59Var.f;
                            int i3 = q79.c;
                            int i4 = (int) (j3 & 4294967295L);
                            p59Var.q(i4, i4);
                            break;
                        }
                        break;
                    case 44:
                        if (!f59Var.e) {
                            f59Var.a(r55.Y(new kb1("\n", 1)));
                            break;
                        } else {
                            vc7Var3.X = f59Var.a.x.Y.r.b(f59Var.k);
                            break;
                        }
                    case 45:
                        if (!f59Var.e) {
                            f59Var.a(r55.Y(new kb1("\t", 1)));
                            break;
                        } else {
                            vc7Var3.X = false;
                            break;
                        }
                    case 46:
                        f59Var.h.a(h69.a(p59Var.h, p59Var.g, p59Var.f, 4));
                        zi9 zi9Var = f59Var.h;
                        ya4 ya4Var2 = zi9Var.a;
                        if (ya4Var2 != null && (ya4Var = (ya4) ya4Var2.X) != null) {
                            zi9Var.a = ya4Var;
                            zi9Var.c -= ((h69) ya4Var2.Y).a.Y.length();
                            zi9Var.b = new ya4(zi9Var.b, (h69) ya4Var2.Y);
                            ek1Var = (h69) ya4Var.Y;
                        }
                        if (ek1Var != null) {
                            f59Var.j.b(ek1Var);
                            break;
                        }
                        break;
                    case 47:
                        zi9 zi9Var2 = f59Var.h;
                        ya4 ya4Var3 = zi9Var2.b;
                        if (ya4Var3 != null) {
                            zi9Var2.b = (ya4) ya4Var3.X;
                            h69 h69Var2 = (h69) ya4Var3.Y;
                            zi9Var2.a = new ya4(zi9Var2.a, h69Var2);
                            zi9Var2.c = h69Var2.a.Y.length() + zi9Var2.c;
                            h69Var = (h69) ya4Var3.Y;
                        }
                        if (h69Var != null) {
                            f59Var.j.b(h69Var);
                            break;
                        }
                        break;
                    default:
                        k91.d();
                        return null;
                }
                return dj9Var;
            case 14:
                final b69 b69Var = (b69) obj4;
                im1 im1Var2 = (im1) obj2;
                Context context3 = (Context) obj3;
                t39 t39Var = (t39) obj;
                t39Var.a();
                lq5 lq5Var = t39Var.a;
                d49 d49Var = d49.Autofill;
                boolean z = (q79.c(b69Var.l().b) || !b69Var.h() || b69Var.g == null) ? false : true;
                w78 w78Var = new w78(im1Var2, new v59(b69Var, ek1Var, b7), b6);
                Resources resources = context3.getResources();
                rv7 rv7Var = new rv7(w78Var, null, (byte) 1);
                if (z) {
                    lq5Var.a(new c49(sg0.s, resources.getString(android.R.string.cut), android.R.attr.actionModeCutDrawable, rv7Var));
                }
                d49 d49Var2 = d49.Autofill;
                boolean z2 = (q79.c(b69Var.l().b) || b69Var.g == null) ? false : true;
                w78 w78Var2 = new w78(im1Var2, new v59(b69Var, ek1Var, b4), b6);
                Resources resources2 = context3.getResources();
                rv7 rv7Var2 = new rv7(w78Var2, null, (byte) 1);
                if (z2) {
                    lq5Var.a(new c49(sg0.t, resources2.getString(android.R.string.copy), android.R.attr.actionModeCopyDrawable, rv7Var2));
                }
                d49 d49Var3 = d49.Autofill;
                boolean z3 = b69Var.h() && ((Boolean) b69Var.w.getValue()).booleanValue() && b69Var.g != null;
                w78 w78Var3 = new w78(im1Var2, new v59(b69Var, ek1Var, b5), b6);
                Resources resources3 = context3.getResources();
                rv7 rv7Var3 = new rv7(w78Var3, null, (byte) 1);
                if (z3) {
                    lq5Var.a(new c49(sg0.u, resources3.getString(android.R.string.paste), android.R.attr.actionModePasteDrawable, rv7Var3));
                }
                d49 d49Var4 = d49.Autofill;
                boolean z4 = q79.d(b69Var.l().b) != b69Var.l().a.Y.length();
                final byte b9 = 0;
                f13 f13Var = new f13() { // from class: e69
                    @Override // defpackage.f13
                    public final Object a() {
                        byte b10 = b9;
                        dj9 dj9Var2 = dj9.a;
                        b69 b69Var2 = b69Var;
                        switch (b10) {
                            case 0:
                                break;
                            case 1:
                                h69 h69VarB = b69.b(b69Var2.l().a, or8.a(0, b69Var2.l().a.Y.length()));
                                b69Var2.c.b(h69VarB);
                                long j4 = h69VarB.b;
                                b69Var2.v = new q79(j4);
                                b69Var2.t = h69.a(b69Var2.t, null, j4, 5);
                                b69Var2.e(true);
                                break;
                            default:
                                f13 f13Var2 = b69Var2.f;
                                if (f13Var2 != null) {
                                    f13Var2.a();
                                    break;
                                }
                                break;
                        }
                        return dj9Var2;
                    }
                };
                f13 f13Var2 = new f13() { // from class: e69
                    @Override // defpackage.f13
                    public final Object a() {
                        byte b10 = b7;
                        dj9 dj9Var2 = dj9.a;
                        b69 b69Var2 = b69Var;
                        switch (b10) {
                            case 0:
                                break;
                            case 1:
                                h69 h69VarB = b69.b(b69Var2.l().a, or8.a(0, b69Var2.l().a.Y.length()));
                                b69Var2.c.b(h69VarB);
                                long j4 = h69VarB.b;
                                b69Var2.v = new q79(j4);
                                b69Var2.t = h69.a(b69Var2.t, null, j4, 5);
                                b69Var2.e(true);
                                break;
                            default:
                                f13 f13Var22 = b69Var2.f;
                                if (f13Var22 != null) {
                                    f13Var22.a();
                                    break;
                                }
                                break;
                        }
                        return dj9Var2;
                    }
                };
                Resources resources4 = context3.getResources();
                rv7 rv7Var4 = new rv7(f13Var2, f13Var, (byte) 1);
                if (z4) {
                    lq5Var.a(new c49(sg0.v, resources4.getString(android.R.string.selectAll), android.R.attr.actionModeSelectAllDrawable, rv7Var4));
                }
                d49 d49Var5 = d49.Autofill;
                boolean z5 = b69Var.h() && q79.c(b69Var.l().b);
                f13 f13Var3 = new f13() { // from class: e69
                    @Override // defpackage.f13
                    public final Object a() {
                        byte b10 = b4;
                        dj9 dj9Var2 = dj9.a;
                        b69 b69Var2 = b69Var;
                        switch (b10) {
                            case 0:
                                break;
                            case 1:
                                h69 h69VarB = b69.b(b69Var2.l().a, or8.a(0, b69Var2.l().a.Y.length()));
                                b69Var2.c.b(h69VarB);
                                long j4 = h69VarB.b;
                                b69Var2.v = new q79(j4);
                                b69Var2.t = h69.a(b69Var2.t, null, j4, 5);
                                b69Var2.e(true);
                                break;
                            default:
                                f13 f13Var22 = b69Var2.f;
                                if (f13Var22 != null) {
                                    f13Var22.a();
                                    break;
                                }
                                break;
                        }
                        return dj9Var2;
                    }
                };
                Resources resources5 = context3.getResources();
                rv7 rv7Var5 = new rv7(f13Var3, null, (byte) 1);
                if (z5) {
                    lq5Var.a(new c49(d49Var5.X, resources5.getString(d49Var5.Y), d49Var5.Z, rv7Var5));
                }
                t39Var.a();
                return dj9Var;
            case 15:
                ye9 ye9Var = (ye9) obj2;
                b86 b86Var2 = (b86) obj3;
                String str9 = (String) obj;
                str9.getClass();
                String string = rp8.D0(str9).toString();
                ye9Var.getClass();
                string.getClass();
                ((Context) obj4).getApplicationContext().getSharedPreferences("lyrics_secrets", 0).edit().putString("key_".concat(ye9Var.X), rp8.D0(string).toString()).apply();
                b86Var2.i(b86Var2.h() + 1);
                return dj9Var;
            case 16:
                aj0 aj0Var = (aj0) obj4;
                ye9 ye9Var2 = (ye9) obj2;
                pj8 pj8Var = (pj8) obj3;
                String str10 = (String) obj;
                str10.getClass();
                if (!rp8.e0(str10)) {
                    yd5.q(aj0Var, ye9Var2, pj8Var, str10);
                }
                return dj9Var;
            case 17:
                ei4 ei4Var = (ei4) obj4;
                ((k42) obj).getClass();
                xm xmVar = new xm((zq5) obj2, (zq5) obj3);
                ei4Var.a(xmVar);
                return new e0((Object) ei4Var, (Object) xmVar, (byte) 23);
            case 18:
                Surface surface = (Surface) obj2;
                us8 us8Var = ((av9) obj4).a;
                us8Var.b();
                if (!tt3.o0(surface, (Surface) obj3)) {
                    surface.release();
                }
                us8Var.a();
                return dj9Var;
            default:
                fv9 fv9Var = new fv9((lv9) obj4);
                ((h13) obj2).b(fv9Var);
                ((ka0) obj).b = new m41(fv9Var, (zq5) obj3, ek1Var, b4);
                return dj9Var;
        }
    }

    public /* synthetic */ zu7(nm8 nm8Var, pz1 pz1Var, lm8 lm8Var, ul9 ul9Var) {
        this.X = (byte) 6;
        this.Y = nm8Var;
        this.Z = pz1Var;
        this.h0 = ul9Var;
    }

    public /* synthetic */ zu7(Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
    }
}
