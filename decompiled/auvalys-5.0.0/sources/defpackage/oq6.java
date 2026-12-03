package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class oq6 implements x13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ oq6(byte b) {
        this.X = b;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        String str;
        int i;
        int i2;
        byte b = this.X;
        int i3 = R.string.poster_sound_song;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                num.getClass();
                ((Integer) obj3).getClass();
                b33 b33Var = (b33) ((lf1) obj2);
                b33Var.b0(1277258461);
                String strJ = un9.j(R.string.poster_seconds, new Object[]{num}, b33Var);
                b33Var.q(false);
                return strJ;
            case 1:
                vr6 vr6Var = (vr6) obj;
                ((Integer) obj3).getClass();
                vr6Var.getClass();
                b33 b33Var2 = (b33) ((lf1) obj2);
                b33Var2.b0(1922952414);
                int iOrdinal = vr6Var.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        i3 = R.string.poster_sound_video;
                    } else {
                        if (iOrdinal != 2) {
                            k91.d();
                            return null;
                        }
                        i3 = R.string.poster_sound_none;
                    }
                }
                String strI = un9.i(i3, b33Var2);
                b33Var2.q(false);
                return strI;
            case 2:
                im2 im2Var = (im2) obj;
                ((Integer) obj3).intValue();
                im2Var.getClass();
                b33 b33Var3 = (b33) ((lf1) obj2);
                b33Var3.b0(528316599);
                str = im2Var == im2.Y ? "PNG" : "JPEG";
                b33Var3.q(false);
                return str;
            case 3:
                or6 or6Var = (or6) obj;
                ((Integer) obj3).intValue();
                or6Var.getClass();
                b33 b33Var4 = (b33) ((lf1) obj2);
                b33Var4.b0(-1301947470);
                String str2 = or6Var.Z + " " + tt3.L0(or6Var, b33Var4);
                b33Var4.q(false);
                return str2;
            case 4:
                int iIntValue = ((Integer) obj).intValue();
                ((Integer) obj3).intValue();
                b33 b33Var5 = (b33) ((lf1) obj2);
                b33Var5.b0(347866583);
                String strValueOf = String.valueOf(iIntValue);
                b33Var5.q(false);
                return strValueOf;
            case 5:
                Integer num2 = (Integer) obj;
                num2.getClass();
                ((Integer) obj3).getClass();
                b33 b33Var6 = (b33) ((lf1) obj2);
                b33Var6.b0(-1055218128);
                String strJ2 = un9.j(R.string.poster_seconds, new Object[]{num2}, b33Var6);
                b33Var6.q(false);
                return strJ2;
            case 6:
                vr6 vr6Var2 = (vr6) obj;
                ((Integer) obj3).getClass();
                vr6Var2.getClass();
                b33 b33Var7 = (b33) ((lf1) obj2);
                b33Var7.b0(563061414);
                int iOrdinal2 = vr6Var2.ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        i3 = R.string.poster_sound_video;
                    } else {
                        if (iOrdinal2 != 2) {
                            k91.d();
                            return null;
                        }
                        i3 = R.string.poster_sound_none;
                    }
                }
                String strI2 = un9.i(i3, b33Var7);
                b33Var7.q(false);
                return strI2;
            case 7:
                int iIntValue2 = ((Integer) obj).intValue();
                ((Integer) obj3).intValue();
                b33 b33Var8 = (b33) ((lf1) obj2);
                b33Var8.b0(-733941704);
                String strO = iIntValue2 >= 1440 ? "2K" : fo0.o(iIntValue2, "p");
                b33Var8.q(false);
                return strO;
            case 8:
                tm5 tm5Var = (tm5) obj;
                ((Integer) obj3).getClass();
                tm5Var.getClass();
                b33 b33Var9 = (b33) ((lf1) obj2);
                b33Var9.b0(908060472);
                int iOrdinal3 = tm5Var.ordinal();
                if (iOrdinal3 == 0) {
                    i = R.string.poster_out_video;
                } else if (iOrdinal3 == 1) {
                    i = R.string.poster_out_motion_photo;
                } else {
                    if (iOrdinal3 != 2) {
                        k91.d();
                        return null;
                    }
                    i = R.string.poster_out_picture;
                }
                String strI3 = un9.i(i, b33Var9);
                b33Var9.q(false);
                return strI3;
            case 9:
                im2 im2Var2 = (im2) obj;
                ((Integer) obj3).intValue();
                im2Var2.getClass();
                b33 b33Var10 = (b33) ((lf1) obj2);
                b33Var10.b0(148546057);
                str = im2Var2 == im2.Y ? "PNG" : "JPEG";
                b33Var10.q(false);
                return str;
            case DictionaryEntry.BASE_FORM /* 10 */:
                String str3 = (String) obj;
                String str4 = (String) obj2;
                f13 f13Var = (f13) obj3;
                str3.getClass();
                if (str4 == null || f13Var == null) {
                    e86 e86Var = jb9.a;
                    jb9.b(str3, null);
                } else {
                    e86 e86Var2 = jb9.a;
                    jb9.a(str3, str4, f13Var);
                }
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                String str5 = (String) obj;
                int iIntValue3 = ((Integer) obj3).intValue();
                b33 b33Var11 = (b33) ((lf1) obj2);
                b33Var11.b0(-646895930);
                HashMap map = a18.a;
                int i4 = (iIntValue3 & 14) | 48;
                Context context = (Context) b33Var11.k(ch.b);
                if ((((i4 & 14) ^ 6) <= 4 || !b33Var11.g(str5)) && (i4 & 6) != 4) {
                    z = false;
                }
                Object objP = b33Var11.P();
                if (z || objP == kf1.a) {
                    aq aqVarB = a18.b(context, str5);
                    if (aqVarB == null || (objP = dx2.a(aqVarB)) == null) {
                        aw2 aw2VarA = str5 != null ? m15.a(context, str5) : null;
                        objP = aw2VarA == null ? aw2.X : aw2VarA;
                    }
                    b33Var11.k0(objP);
                }
                aw2 aw2Var = (aw2) objP;
                b33Var11.q(false);
                return aw2Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((Integer) obj3).getClass();
                ((th6) obj).getClass();
                b33 b33Var12 = (b33) ((lf1) obj2);
                b33Var12.b0(-630497955);
                Boolean bool = (Boolean) m52.n(kh2.j, b33Var12).getValue();
                bool.getClass();
                b33Var12.q(false);
                return bool;
            case 13:
                ((Integer) obj3).getClass();
                ((th6) obj).getClass();
                b33 b33Var13 = (b33) ((lf1) obj2);
                b33Var13.b0(-845327108);
                z = ((yd8) y76.D((Context) b33Var13.k(ch.b)).e.v1(xd8.a, b33Var13, 0).getValue()) != yd8.k0;
                b33Var13.q(false);
                return Boolean.valueOf(z);
            case 14:
                ar1 ar1Var = (ar1) obj;
                ((Integer) obj3).getClass();
                ar1Var.getClass();
                b33 b33Var14 = (b33) ((lf1) obj2);
                b33Var14.b0(423765025);
                String strI4 = un9.i(ar1Var == ar1.X ? R.string.poster_se_person : R.string.poster_se_colour, b33Var14);
                b33Var14.q(false);
                return strI4;
            case 15:
                cc9 cc9Var = (cc9) obj;
                ((Integer) obj3).getClass();
                cc9Var.getClass();
                b33 b33Var15 = (b33) ((lf1) obj2);
                b33Var15.b0(-230745904);
                int iOrdinal4 = cc9Var.ordinal();
                String strI5 = un9.i(iOrdinal4 != 0 ? iOrdinal4 != 1 ? R.string.poster_se_restore : R.string.poster_se_erase : R.string.poster_se_move, b33Var15);
                b33Var15.q(false);
                return strI5;
            case 16:
                ye9 ye9Var = (ye9) obj;
                ((Integer) obj3).intValue();
                ye9Var.getClass();
                b33 b33Var16 = (b33) ((lf1) obj2);
                b33Var16.b0(1295211477);
                String strI6 = yd5.I(ye9Var, b33Var16);
                b33Var16.q(false);
                return strI6;
            case 17:
                String str6 = (String) obj;
                ((Integer) obj3).intValue();
                str6.getClass();
                b33 b33Var17 = (b33) ((lf1) obj2);
                b33Var17.b0(546202131);
                b33Var17.q(false);
                return str6;
            case 18:
                bu1 bu1Var = (bu1) obj;
                ((Integer) obj3).intValue();
                bu1Var.getClass();
                b33 b33Var18 = (b33) ((lf1) obj2);
                b33Var18.b0(-925630525);
                int iOrdinal5 = bu1Var.ordinal();
                if (iOrdinal5 == 0) {
                    i2 = R.string.lyrics_tr_formality_default;
                } else if (iOrdinal5 == 1) {
                    i2 = R.string.lyrics_tr_formality_more;
                } else {
                    if (iOrdinal5 != 2) {
                        k91.d();
                        return null;
                    }
                    i2 = R.string.lyrics_tr_formality_less;
                }
                String strI7 = un9.i(i2, b33Var18);
                b33Var18.q(false);
                return strI7;
            case 19:
                se9 se9Var = (se9) obj;
                ((Integer) obj3).getClass();
                se9Var.getClass();
                b33 b33Var19 = (b33) ((lf1) obj2);
                b33Var19.b0(-2028638906);
                String strI8 = un9.i(se9Var == se9.Y ? R.string.lyrics_tr_mode_transcription : R.string.lyrics_tr_mode_translation, b33Var19);
                b33Var19.q(false);
                return strI8;
            case 20:
                String str7 = (String) obj;
                ((Integer) obj3).getClass();
                str7.getClass();
                b33 b33Var20 = (b33) ((lf1) obj2);
                b33Var20.b0(-111406066);
                String strB = re9.b(str7);
                b33Var20.q(false);
                return strB;
            default:
                g76 g76Var = (g76) obj;
                ((Integer) obj3).intValue();
                g76Var.getClass();
                b33 b33Var21 = (b33) ((lf1) obj2);
                b33Var21.b0(1216928924);
                String str8 = (String) g76Var.X;
                b33Var21.q(false);
                return str8;
        }
    }
}
