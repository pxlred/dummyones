package defpackage;

import android.net.Uri;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class if2 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ it6 Y;

    public /* synthetic */ if2(it6 it6Var, byte b) {
        this.X = b;
        this.Y = it6Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        byte b2 = 12;
        byte b3 = 2;
        dj9 dj9Var = dj9.a;
        it6 it6Var = this.Y;
        switch (b) {
            case 0:
                hf2 hf2Var = (hf2) obj;
                hf2Var.getClass();
                it6Var.i(new x41(hf2Var, (byte) 12));
                break;
            case 1:
                float fFloatValue = ((Float) obj).floatValue();
                fp6 fp6VarS = it6Var.s();
                fp6VarS.getClass();
                fp6 fp6VarA = fp6.a(fp6VarS, null, null, null, null, null, null, 0.0f, null, null, null, null, null, k75.m0(fFloatValue * 100.0f), null, null, 28671);
                if (!tt3.o0(fp6VarA, fp6VarS)) {
                    if (it6Var.I == null) {
                        it6Var.I = fp6VarS;
                    }
                    it6Var.c0(fp6VarA);
                    it6Var.b0(true);
                    it6Var.R();
                    break;
                }
                break;
            case 2:
                j80 j80Var = (j80) obj;
                j80Var.getClass();
                it6Var.getClass();
                fp6 fp6VarS2 = it6Var.s();
                fp6VarS2.getClass();
                fp6 fp6VarA2 = fp6.a(fp6VarS2, null, null, null, null, null, j80Var, 0.0f, null, null, null, null, null, 0, null, null, 32735);
                if (!fp6VarA2.equals(fp6VarS2)) {
                    fp6 fp6Var = it6Var.I;
                    if (fp6Var != null) {
                        fp6VarS2 = fp6Var;
                    }
                    it6Var.M(fp6VarS2);
                    it6Var.I = null;
                    it6Var.c0(fp6VarA2);
                    it6Var.f();
                    break;
                }
                break;
            case 3:
                float fFloatValue2 = ((Float) obj).floatValue();
                it6Var.getClass();
                fp6 fp6VarS3 = it6Var.s();
                fp6VarS3.getClass();
                fp6 fp6VarA3 = fp6.a(fp6VarS3, null, null, null, null, null, null, fFloatValue2, null, null, null, null, null, 0, null, null, 32703);
                if (!fp6VarA3.equals(fp6VarS3)) {
                    if (it6Var.I == null) {
                        it6Var.I = fp6VarS3;
                    }
                    it6Var.c0(fp6VarA3);
                    it6Var.b0(true);
                    it6Var.R();
                    break;
                }
                break;
            case 4:
                it6Var.i(new x10((byte) 13, ((Boolean) obj).booleanValue()));
                break;
            case 5:
                Uri uri = (Uri) obj;
                uri.getClass();
                it6Var.getClass();
                mr6 mr6Var = it6Var.c;
                if (mr6Var != null) {
                    rr5.Y(eh9.l0(it6Var), null, null, new ps6(it6Var, uri, mr6Var, null), 3);
                    break;
                }
                break;
            case 6:
                br1 br1Var = (br1) obj;
                br1Var.getClass();
                it6Var.getClass();
                e86 e86Var = it6Var.p;
                if (br1Var != ((br1) e86Var.getValue())) {
                    e86Var.setValue(br1Var);
                    if (it6Var.s().n != null && (it6Var.f0 || it6Var.r() != null)) {
                        it6Var.m0();
                        it6Var.m();
                        it6Var.k();
                        it6Var.R();
                        it6Var.W();
                        break;
                    }
                }
                break;
            case 7:
                it6Var.n0(new gq6(((Float) obj).floatValue(), (byte) 15), true);
                break;
            case 8:
                it6Var.n0(new gq6(((Float) obj).floatValue(), (byte) 28), true);
                break;
            case 9:
                it6Var.f0(((Integer) obj).intValue());
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                vr6 vr6Var = (vr6) obj;
                vr6Var.getClass();
                it6Var.g0(new rq6(vr6Var, (byte) 0));
                break;
            case DictionaryEntry.READING /* 11 */:
                it6Var.n0(new gq6(((Float) obj).floatValue(), (byte) 11), true);
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                Uri uri2 = (Uri) obj;
                uri2.getClass();
                it6Var.getClass();
                mr6 mr6Var2 = it6Var.c;
                if (mr6Var2 != null) {
                    rr5.Y(eh9.l0(it6Var), null, null, new ms6(it6Var, uri2, mr6Var2, null), 3);
                    break;
                }
                break;
            case 13:
                dz4 dz4Var = (dz4) obj;
                dz4Var.getClass();
                it6Var.getClass();
                fp6 fp6VarS4 = it6Var.s();
                fp6VarS4.getClass();
                fp6 fp6VarA4 = fp6.a(fp6VarS4, null, null, null, null, null, null, 0.0f, null, dz4Var.X, null, null, null, 0, null, null, 32511);
                if (!fp6VarA4.equals(fp6VarS4)) {
                    fp6 fp6Var2 = it6Var.I;
                    if (fp6Var2 != null) {
                        fp6VarS4 = fp6Var2;
                    }
                    it6Var.M(fp6VarS4);
                    it6Var.I = null;
                    it6Var.c0(fp6VarA4);
                    it6Var.f();
                    break;
                }
                break;
            case 14:
                yq6.g(it6Var, new gq6(((Float) obj).floatValue(), (byte) 4));
                break;
            case 15:
                yq6.g(it6Var, new mq6(((Float) obj).floatValue(), (byte) 3));
                break;
            case 16:
                o53 o53Var = (o53) obj;
                o53Var.getClass();
                it6Var.i(new xn6(o53Var, (byte) 2));
                break;
            case 17:
                yq6.g(it6Var, new gq6(((Float) obj).floatValue(), (byte) 20));
                break;
            case 18:
                yq6.g(it6Var, new gq6(((Float) obj).floatValue(), (byte) 26));
                break;
            case 19:
                yq6.g(it6Var, new gq6(((Float) obj).floatValue(), (byte) 29));
                break;
            case 20:
                yq6.g(it6Var, new gq6(((Float) obj).floatValue(), (byte) 14));
                break;
            case 21:
                it6Var.C(new gq6(((Float) obj).floatValue(), b2));
                break;
            case 22:
                y43 y43Var = (y43) obj;
                y43Var.getClass();
                it6Var.getClass();
                it6Var.i(new xn6(y43Var, (byte) 7));
                break;
            case 23:
                yq6.q(it6Var, new gq6(((Float) obj).floatValue(), (byte) 22));
                break;
            case 24:
                yq6.q(it6Var, new gq6(((Float) obj).floatValue(), b3));
                break;
            case 25:
                yq6.q(it6Var, new gq6(((Float) obj).floatValue(), (byte) 8));
                break;
            case 26:
                yq6.q(it6Var, new mq6(((Float) obj).floatValue(), (byte) 1));
                break;
            case 27:
                yq6.q(it6Var, new gq6(((Float) obj).floatValue(), (byte) 19));
                break;
            case 28:
                yq6.q(it6Var, new gq6(((Float) obj).floatValue(), (byte) 25));
                break;
            default:
                it6Var.C(new gq6(((Float) obj).floatValue(), (byte) 10));
                break;
        }
        return dj9Var;
    }
}
