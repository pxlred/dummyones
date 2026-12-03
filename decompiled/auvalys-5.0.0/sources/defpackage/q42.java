package defpackage;

import ai.onnxruntime.R;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.icu.text.Transliterator;
import android.net.Uri;
import android.opengl.Matrix;
import android.os.Bundle;
import android.util.Log;
import com.atilika.kuromoji.ipadic.Token;
import com.atilika.kuromoji.ipadic.Tokenizer;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class q42 implements e23 {
    public static hl3 X;
    public static hl3 Y;
    public static hl3 Z;
    public static hl3 h0;
    public static volatile int i0;
    public static hl3 j0;

    public static final hl3 A() {
        hl3 hl3Var = h0;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Palette", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(12.0f, 2.0f);
        w86VarD.d(6.49f, 2.0f, 2.0f, 6.49f, 2.0f, 12.0f);
        w86VarD.l(4.49f, 10.0f, 10.0f, 10.0f);
        w86VarD.e(1.38f, 0.0f, 2.5f, -1.12f, 2.5f, -2.5f);
        w86VarD.e(0.0f, -0.61f, -0.23f, -1.2f, -0.64f, -1.67f);
        w86VarD.e(-0.08f, -0.1f, -0.13f, -0.21f, -0.13f, -0.33f);
        w86VarD.e(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        w86VarD.f(16.0f);
        w86VarD.e(3.31f, 0.0f, 6.0f, -2.69f, 6.0f, -6.0f);
        w86VarD.d(22.0f, 6.04f, 17.51f, 2.0f, 12.0f, 2.0f);
        w86VarD.c();
        w86VarD.j(17.5f, 13.0f);
        w86VarD.e(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        w86VarD.e(0.0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
        w86VarD.l(1.5f, 0.67f, 1.5f, 1.5f);
        w86VarD.d(19.0f, 12.33f, 18.33f, 13.0f, 17.5f, 13.0f);
        w86VarD.c();
        w86VarD.j(14.5f, 9.0f);
        w86VarD.d(13.67f, 9.0f, 13.0f, 8.33f, 13.0f, 7.5f);
        w86VarD.d(13.0f, 6.67f, 13.67f, 6.0f, 14.5f, 6.0f);
        w86VarD.k(16.0f, 6.67f, 16.0f, 7.5f);
        w86VarD.d(16.0f, 8.33f, 15.33f, 9.0f, 14.5f, 9.0f);
        w86VarD.c();
        w86VarD.j(5.0f, 11.5f);
        w86VarD.d(5.0f, 10.67f, 5.67f, 10.0f, 6.5f, 10.0f);
        w86VarD.k(8.0f, 10.67f, 8.0f, 11.5f);
        w86VarD.d(8.0f, 12.33f, 7.33f, 13.0f, 6.5f, 13.0f);
        w86VarD.k(5.0f, 12.33f, 5.0f, 11.5f);
        w86VarD.c();
        w86VarD.j(11.0f, 7.5f);
        w86VarD.d(11.0f, 8.33f, 10.33f, 9.0f, 9.5f, 9.0f);
        w86VarD.k(8.0f, 8.33f, 8.0f, 7.5f);
        w86VarD.d(8.0f, 6.67f, 8.67f, 6.0f, 9.5f, 6.0f);
        w86VarD.k(11.0f, 6.67f, 11.0f, 7.5f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        h0 = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 B() {
        hl3 hl3Var = j0;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.RecordVoiceOver", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new d96(9.0f, 9.0f));
        arrayList.add(new l96(-4.0f, 0.0f));
        arrayList.add(new h96(4.0f, 4.0f, 0.0f, true, true, 8.0f, 0.0f));
        arrayList.add(new h96(4.0f, 4.0f, 0.0f, true, true, -8.0f, 0.0f));
        gl3.c(gl3Var, arrayList, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var2 = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(9.0f, 15.0f);
        w86VarD.e(-2.67f, 0.0f, -8.0f, 1.34f, -8.0f, 4.0f);
        w86VarD.n(1.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.g(14.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.n(-1.0f);
        w86VarD.e(0.0f, -2.66f, -5.33f, -4.0f, -8.0f, -4.0f);
        w86VarD.c();
        w86VarD.j(15.47f, 7.77f);
        w86VarD.e(0.32f, 0.79f, 0.32f, 1.67f, 0.0f, 2.46f);
        w86VarD.e(-0.19f, 0.47f, -0.11f, 1.0f, 0.25f, 1.36f);
        w86VarD.i(0.03f, 0.03f);
        w86VarD.e(0.58f, 0.58f, 1.57f, 0.46f, 1.95f, -0.27f);
        w86VarD.e(0.76f, -1.45f, 0.76f, -3.15f, -0.02f, -4.66f);
        w86VarD.e(-0.38f, -0.74f, -1.38f, -0.88f, -1.97f, -0.29f);
        w86VarD.i(-0.01f, 0.01f);
        w86VarD.e(-0.34f, 0.35f, -0.42f, 0.89f, -0.23f, 1.36f);
        w86VarD.c();
        w86VarD.j(19.18f, 2.89f);
        w86VarD.e(-0.4f, 0.4f, -0.46f, 1.02f, -0.13f, 1.48f);
        w86VarD.e(1.97f, 2.74f, 1.96f, 6.41f, -0.03f, 9.25f);
        w86VarD.e(-0.32f, 0.45f, -0.25f, 1.07f, 0.14f, 1.46f);
        w86VarD.i(0.03f, 0.03f);
        w86VarD.e(0.49f, 0.49f, 1.32f, 0.45f, 1.74f, -0.1f);
        w86VarD.e(2.75f, -3.54f, 2.76f, -8.37f, 0.0f, -12.02f);
        w86VarD.e(-0.42f, -0.55f, -1.26f, -0.59f, -1.75f, -0.1f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var2, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        j0 = hl3VarD;
        return hl3VarD;
    }

    public static final long C(long j) {
        if (j < 0) {
            ww1 ww1Var = ta2.Y;
            return ta2.h0;
        }
        ww1 ww1Var2 = ta2.Y;
        return ta2.Z;
    }

    public static final boolean D(qw7 qw7Var) {
        lw7 lw7VarK = qw7Var.k();
        return lw7VarK.X.c(tw7.C);
    }

    public static final boolean E(long j) {
        return (j & 2) != 0;
    }

    public static final boolean F(long j) {
        return (j & 1) != 0;
    }

    public static boolean G(zg3 zg3Var) {
        zg3Var.getClass();
        if (!zg3Var.i) {
            return false;
        }
        String lowerCase = zg3Var.d.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return c0(lowerCase, "spotify.com") || c0(lowerCase, "spotifycdn.com") || c0(lowerCase, "scdn.co");
    }

    public static final String H(sp5 sp5Var) {
        sp5Var.getClass();
        if (sp5Var instanceof oc9) {
            return u06.m("t:", ((oc9) sp5Var).a);
        }
        if (sp5Var instanceof bc) {
            return u06.m("a:", ((bc) sp5Var).a);
        }
        if (sp5Var instanceof yt) {
            return u06.m("r:", ((yt) sp5Var).a);
        }
        if (sp5Var instanceof nj6) {
            return "p:".concat(rp8.m0(((nj6) sp5Var).a, "VL"));
        }
        k91.d();
        return null;
    }

    public static g84 I(fc4 fc4Var, f13 f13Var) {
        n69 n69Var = n69.j0;
        int iOrdinal = fc4Var.ordinal();
        if (iOrdinal == 0) {
            return new sw8(f13Var);
        }
        if (iOrdinal == 1) {
            cn7 cn7Var = new cn7();
            cn7Var.X = f13Var;
            cn7Var.Y = n69Var;
            return cn7Var;
        }
        if (iOrdinal != 2) {
            k91.d();
            return null;
        }
        qj9 qj9Var = new qj9();
        qj9Var.X = f13Var;
        qj9Var.Y = n69Var;
        return qj9Var;
    }

    public static String[] J(Context context, Bundle bundle, String str) {
        if (!bundle.containsKey(str)) {
            return new String[0];
        }
        int i = bundle.getInt(str, -1);
        if (i == -1) {
            o32.e0("QuirkSettingsLoader", "Resource ID not found for key: ".concat(str));
            return new String[0];
        }
        try {
            return context.getResources().getStringArray(i);
        } catch (Resources.NotFoundException e) {
            o32.f0("QuirkSettingsLoader", "Quirk class names resource not found: " + i, e);
            return new String[0];
        }
    }

    public static final kl5 K(b02 b02Var, int i) {
        kl5 kl5Var = ((kl5) b02Var).X.j0;
        if (kl5Var == null || (kl5Var.h0 & i) == 0) {
            return null;
        }
        while (kl5Var != null) {
            int i2 = kl5Var.Z;
            if ((i2 & 2) != 0) {
                return null;
            }
            if ((i2 & i) != 0) {
                return kl5Var;
            }
            kl5Var = kl5Var.j0;
        }
        return null;
    }

    public static final sq1 L(sv2 sv2Var, int i) {
        int iOrdinal = sv2Var.w1().ordinal();
        sq1 sq1Var = sq1.X;
        if (iOrdinal != 0) {
            sq1 sq1Var2 = sq1.Y;
            if (iOrdinal == 1) {
                sv2 sv2VarE = a52.E(sv2Var);
                if (sv2VarE == null) {
                    qi0.n("ActiveParent with no focused child");
                    return null;
                }
                sq1 sq1VarL = L(sv2VarE, i);
                sq1 sq1Var3 = sq1VarL != sq1Var ? sq1VarL : null;
                if (sq1Var3 != null) {
                    return sq1Var3;
                }
                if (sv2Var.u0) {
                    return sq1Var;
                }
                sv2Var.u0 = true;
                try {
                    gv2 gv2VarT1 = sv2Var.t1();
                    at0 at0Var = new at0(i);
                    zu2 zu2Var = (zu2) ((rg) eh9.B0(sv2Var)).getFocusOwner();
                    sv2 sv2VarG = zu2Var.g();
                    gv2VarT1.k.b(at0Var);
                    sv2 sv2VarG2 = zu2Var.g();
                    if (!at0Var.b) {
                        return (sv2VarG == sv2VarG2 || sv2VarG2 == null) ? sq1Var : kv2.d == kv2.c ? sq1Var2 : sq1.Z;
                    }
                    kv2 kv2Var = kv2.b;
                    return sq1Var2;
                } finally {
                    sv2Var.u0 = false;
                }
            }
            if (iOrdinal == 2) {
                return sq1Var2;
            }
            if (iOrdinal != 3) {
                k91.d();
                return null;
            }
        }
        return sq1Var;
    }

    public static final sq1 M(sv2 sv2Var, int i) {
        if (!sv2Var.v0) {
            sv2Var.v0 = true;
            try {
                gv2 gv2VarT1 = sv2Var.t1();
                at0 at0Var = new at0(i);
                zu2 zu2Var = (zu2) ((rg) eh9.B0(sv2Var)).getFocusOwner();
                sv2 sv2VarG = zu2Var.g();
                gv2VarT1.j.b(at0Var);
                sv2 sv2VarG2 = zu2Var.g();
                boolean z = at0Var.b;
                sq1 sq1Var = sq1.Y;
                if (z) {
                    kv2 kv2Var = kv2.b;
                    return sq1Var;
                }
                if (sv2VarG != sv2VarG2 && sv2VarG2 != null) {
                    return kv2.d == kv2.c ? sq1Var : sq1.Z;
                }
            } finally {
                sv2Var.v0 = false;
            }
        }
        return sq1.X;
    }

    public static final sq1 N(sv2 sv2Var, int i) {
        kl5 kl5VarT0;
        go0 go0Var;
        int iOrdinal = sv2Var.w1().ordinal();
        sq1 sq1Var = sq1.X;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                sv2 sv2VarE = a52.E(sv2Var);
                if (sv2VarE != null) {
                    return L(sv2VarE, i);
                }
                qi0.n("ActiveParent with no focused child");
                return null;
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    k91.d();
                    return null;
                }
                if (!sv2Var.X.r0) {
                    gq3.b("visitAncestors called on an unattached node");
                }
                kl5 kl5Var = sv2Var.X.i0;
                p74 p74VarA0 = eh9.A0(sv2Var);
                loop0: while (true) {
                    if (p74VarA0 == null) {
                        kl5VarT0 = null;
                        break;
                    }
                    if ((((kl5) p74VarA0.J0.g).h0 & 1024) != 0) {
                        while (kl5Var != null) {
                            if ((kl5Var.Z & 1024) != 0) {
                                kl5VarT0 = kl5Var;
                                dr5 dr5Var = null;
                                while (kl5VarT0 != null) {
                                    if (kl5VarT0 instanceof sv2) {
                                        break loop0;
                                    }
                                    if ((kl5VarT0.Z & 1024) != 0 && (kl5VarT0 instanceof c02)) {
                                        int i2 = 0;
                                        for (kl5 kl5Var2 = ((c02) kl5VarT0).t0; kl5Var2 != null; kl5Var2 = kl5Var2.j0) {
                                            if ((kl5Var2.Z & 1024) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    kl5VarT0 = kl5Var2;
                                                } else {
                                                    if (dr5Var == null) {
                                                        dr5Var = new dr5(new kl5[16]);
                                                    }
                                                    if (kl5VarT0 != null) {
                                                        dr5Var.b(kl5VarT0);
                                                        kl5VarT0 = null;
                                                    }
                                                    dr5Var.b(kl5Var2);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    kl5VarT0 = eh9.t0(dr5Var);
                                }
                            }
                            kl5Var = kl5Var.i0;
                        }
                    }
                    p74VarA0 = p74VarA0.u();
                    kl5Var = (p74VarA0 == null || (go0Var = p74VarA0.J0) == null) ? null : (wx8) go0Var.f;
                }
                sv2 sv2Var2 = (sv2) kl5VarT0;
                if (sv2Var2 == null) {
                    return sq1Var;
                }
                int iOrdinal2 = sv2Var2.w1().ordinal();
                if (iOrdinal2 == 0) {
                    return M(sv2Var2, i);
                }
                if (iOrdinal2 == 1) {
                    return N(sv2Var2, i);
                }
                if (iOrdinal2 == 2) {
                    return sq1.Y;
                }
                if (iOrdinal2 != 3) {
                    k91.d();
                    return null;
                }
                sq1 sq1VarN = N(sv2Var2, i);
                sq1 sq1Var2 = sq1VarN != sq1Var ? sq1VarN : null;
                return sq1Var2 == null ? M(sv2Var2, i) : sq1Var2;
            }
        }
        return sq1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10, types: [kl5] */
    /* JADX WARN: Type inference failed for: r15v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [kl5] */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r1v43, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [dr5] */
    public static final boolean O(sv2 sv2Var) {
        dr5 dr5Var;
        go0 go0Var;
        zu2 zu2Var;
        boolean z;
        int i;
        ?? dr5Var2;
        int i2;
        int i3;
        go0 go0Var2;
        zu2 zu2Var2 = (zu2) ((rg) eh9.B0(sv2Var)).getFocusOwner();
        sv2 sv2VarG = zu2Var2.g();
        ov2 ov2VarW1 = sv2Var.w1();
        if (sv2VarG == sv2Var) {
            sv2Var.s1(ov2VarW1, ov2VarW1);
            return true;
        }
        if ((sv2VarG == null || sv2VarG.s0) && !sv2Var.s0 && !((zu2) ((rg) eh9.B0(sv2Var)).getFocusOwner()).a.C()) {
            return false;
        }
        if (sv2VarG != null) {
            dr5Var = new dr5(new sv2[16]);
            if (!sv2VarG.X.r0) {
                gq3.b("visitAncestors called on an unattached node");
            }
            kl5 kl5Var = sv2VarG.X.i0;
            p74 p74VarA0 = eh9.A0(sv2VarG);
            while (p74VarA0 != null) {
                if ((((kl5) p74VarA0.J0.g).h0 & 1024) != 0) {
                    while (kl5Var != null) {
                        if ((kl5Var.Z & 1024) != 0) {
                            kl5 kl5VarT0 = kl5Var;
                            dr5 dr5Var3 = null;
                            while (kl5VarT0 != null) {
                                if (kl5VarT0 instanceof sv2) {
                                    dr5Var.b((sv2) kl5VarT0);
                                } else if ((kl5VarT0.Z & 1024) != 0 && (kl5VarT0 instanceof c02)) {
                                    int i4 = 0;
                                    for (kl5 kl5Var2 = ((c02) kl5VarT0).t0; kl5Var2 != null; kl5Var2 = kl5Var2.j0) {
                                        if ((kl5Var2.Z & 1024) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                kl5VarT0 = kl5Var2;
                                            } else {
                                                if (dr5Var3 == null) {
                                                    dr5Var3 = new dr5(new kl5[16]);
                                                }
                                                if (kl5VarT0 != null) {
                                                    dr5Var3.b(kl5VarT0);
                                                    kl5VarT0 = null;
                                                }
                                                dr5Var3.b(kl5Var2);
                                            }
                                        }
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                kl5VarT0 = eh9.t0(dr5Var3);
                            }
                        }
                        kl5Var = kl5Var.i0;
                    }
                }
                p74VarA0 = p74VarA0.u();
                kl5Var = (p74VarA0 == null || (go0Var2 = p74VarA0.J0) == null) ? null : (wx8) go0Var2.f;
            }
        } else {
            dr5Var = null;
        }
        sv2[] sv2VarArr = new sv2[16];
        sv2[] sv2VarArr2 = new sv2[16];
        if (!sv2Var.X.r0) {
            gq3.b("visitAncestors called on an unattached node");
        }
        kl5 kl5Var3 = sv2Var.X.i0;
        p74 p74VarA02 = eh9.A0(sv2Var);
        boolean z2 = true;
        int i5 = 0;
        int i6 = 0;
        while (p74VarA02 != null) {
            if ((((kl5) p74VarA02.J0.g).h0 & 1024) != 0) {
                while (kl5Var3 != null) {
                    if ((kl5Var3.Z & 1024) != 0) {
                        sv2 sv2VarT0 = kl5Var3;
                        dr5 dr5Var4 = null;
                        while (sv2VarT0 != 0) {
                            if (sv2VarT0 instanceof sv2) {
                                sv2 sv2Var2 = sv2VarT0;
                                if (tt3.o0(dr5Var != null ? Boolean.valueOf(dr5Var.j(sv2Var2)) : null, Boolean.TRUE)) {
                                    int i7 = i5 + 1;
                                    if (sv2VarArr.length < i7) {
                                        int length = sv2VarArr.length;
                                        zu2Var = zu2Var2;
                                        ?? r1 = new Object[Math.max(i7, length * 2)];
                                        i3 = i7;
                                        System.arraycopy(sv2VarArr, 0, r1, 0, length);
                                        sv2VarArr = r1;
                                    } else {
                                        zu2Var = zu2Var2;
                                        i3 = i7;
                                    }
                                    sv2VarArr[i5] = sv2Var2;
                                    i5 = i3;
                                } else {
                                    zu2Var = zu2Var2;
                                    int i8 = i6 + 1;
                                    if (sv2VarArr2.length < i8) {
                                        int length2 = sv2VarArr2.length;
                                        ?? r5 = new Object[Math.max(i8, length2 * 2)];
                                        i2 = i8;
                                        System.arraycopy(sv2VarArr2, 0, r5, 0, length2);
                                        sv2VarArr2 = r5;
                                    } else {
                                        i2 = i8;
                                    }
                                    sv2VarArr2[i6] = sv2Var2;
                                    i6 = i2;
                                }
                                if (sv2Var2 == sv2VarG) {
                                    z2 = false;
                                }
                                z = false;
                            } else {
                                zu2Var = zu2Var2;
                                z = true;
                            }
                            if (z && (sv2VarT0.Z & 1024) != 0 && (sv2VarT0 instanceof c02)) {
                                kl5 kl5Var4 = sv2VarT0.t0;
                                int i9 = 0;
                                sv2VarT0 = sv2VarT0;
                                while (kl5Var4 != null) {
                                    if ((kl5Var4.Z & 1024) != 0) {
                                        int i10 = i9 + 1;
                                        if (i10 == 1) {
                                            sv2VarT0 = kl5Var4;
                                            i = i10;
                                        } else {
                                            if (dr5Var4 == null) {
                                                i = i10;
                                                dr5Var2 = new dr5(new kl5[16]);
                                            } else {
                                                i = i10;
                                                dr5Var2 = dr5Var4;
                                            }
                                            if (sv2VarT0 != 0) {
                                                dr5Var2.b(sv2VarT0);
                                                sv2VarT0 = 0;
                                            }
                                            dr5Var2.b(kl5Var4);
                                            dr5Var4 = dr5Var2;
                                            sv2VarT0 = sv2VarT0;
                                        }
                                        i9 = i;
                                    }
                                    kl5Var4 = kl5Var4.j0;
                                    sv2VarT0 = sv2VarT0;
                                }
                                if (i9 == 1) {
                                    zu2Var2 = zu2Var;
                                } else {
                                    sv2VarT0 = eh9.t0(dr5Var4);
                                    zu2Var2 = zu2Var;
                                }
                            } else {
                                sv2VarT0 = eh9.t0(dr5Var4);
                                zu2Var2 = zu2Var;
                            }
                        }
                    }
                    kl5Var3 = kl5Var3.i0;
                    zu2Var2 = zu2Var2;
                }
            }
            zu2 zu2Var3 = zu2Var2;
            p74VarA02 = p74VarA02.u();
            kl5Var3 = (p74VarA02 == null || (go0Var = p74VarA02.J0) == null) ? null : (wx8) go0Var.f;
            zu2Var2 = zu2Var3;
        }
        zu2 zu2Var4 = zu2Var2;
        if (z2 && sv2VarG != null && !S(sv2VarG, false)) {
            return false;
        }
        f72.P(sv2Var, new il1(sv2Var, (byte) 7));
        int iOrdinal = sv2Var.w1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                ((zu2) ((rg) eh9.B0(sv2Var)).getFocusOwner()).j(sv2Var);
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    k91.d();
                    return false;
                }
                ((zu2) ((rg) eh9.B0(sv2Var)).getFocusOwner()).j(sv2Var);
            }
        }
        ov2 ov2Var = ov2.Z;
        ov2 ov2Var2 = ov2.X;
        if (z2 && sv2VarG != null) {
            sv2VarG.s1(ov2Var2, ov2Var);
        }
        ov2 ov2Var3 = ov2.Y;
        if (dr5Var != null) {
            int i11 = dr5Var.Z - 1;
            Object[] objArr = dr5Var.X;
            if (i11 < objArr.length) {
                while (i11 >= 0) {
                    sv2 sv2Var3 = (sv2) objArr[i11];
                    if (zu2Var4.g() != sv2Var) {
                        return false;
                    }
                    sv2Var3.s1(ov2Var3, ov2Var);
                    i11--;
                }
            }
        }
        int i12 = i6 - 1;
        if (i12 < sv2VarArr2.length) {
            while (i12 >= 0) {
                sv2 sv2Var4 = sv2VarArr2[i12];
                if (zu2Var4.g() != sv2Var) {
                    return false;
                }
                sv2Var4.s1(sv2Var4 == sv2VarG ? ov2Var2 : ov2Var, ov2Var3);
                i12--;
            }
        }
        if (zu2Var4.g() != sv2Var) {
            return false;
        }
        sv2Var.s1(ov2VarW1, ov2Var2);
        return zu2Var4.g() == sv2Var;
    }

    public static jk4 P(Context context, boolean z) {
        context.getClass();
        o40 o40Var = new o40(context, (byte) 6);
        boolean zBooleanValue = ((Boolean) o40Var.b("com.whatsapp")).booleanValue();
        boolean zBooleanValue2 = ((Boolean) o40Var.b("com.whatsapp.w4b")).booleanValue();
        jk4 jk4VarI = r55.I();
        jk4VarI.add(new o18(p18.WHATSAPP_STATUS, zBooleanValue ? "com.whatsapp" : zBooleanValue2 ? "com.whatsapp.w4b" : null));
        if (zBooleanValue && zBooleanValue2) {
            jk4VarI.add(new o18(p18.WHATSAPP_BUSINESS_STATUS, "com.whatsapp.w4b"));
        }
        if (((Boolean) o40Var.b("com.instagram.android")).booleanValue()) {
            jk4VarI.add(new o18(p18.INSTAGRAM_STORY, "com.instagram.android"));
        }
        jk4VarI.add(new o18(p18.OTHER, null));
        if (z) {
            jk4VarI.add(new o18(p18.SAVE, null));
        }
        return r55.A(jk4VarI);
    }

    public static void Q(float[] fArr, float f) {
        Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
        Matrix.rotateM(fArr, 0, f, 0.0f, 0.0f, 1.0f);
        Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
    }

    public static void R(float[] fArr) {
        Matrix.translateM(fArr, 0, 0.0f, 0.5f, 0.0f);
        Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
        Matrix.translateM(fArr, 0, -0.0f, -0.5f, 0.0f);
    }

    public static final boolean S(sv2 sv2Var, boolean z) {
        int iOrdinal = sv2Var.w1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                sv2 sv2VarE = a52.E(sv2Var);
                if (!(sv2VarE != null ? S(sv2VarE, z) : true)) {
                    return false;
                }
                sv2Var.s1(ov2.Y, ov2.Z);
                return true;
            }
            if (iOrdinal == 2) {
                return z;
            }
            if (iOrdinal != 3) {
                k91.d();
                return false;
            }
        }
        return true;
    }

    public static final boolean T(tq5 tq5Var, Object obj, Object obj2) {
        Object objG = tq5Var.g(obj);
        if (objG == null) {
            return false;
        }
        if (!(objG instanceof uq5)) {
            if (!objG.equals(obj2)) {
                return false;
            }
            tq5Var.k(obj);
            return true;
        }
        uq5 uq5Var = (uq5) objG;
        boolean zL = uq5Var.l(obj2);
        if (zL && uq5Var.g()) {
            tq5Var.k(obj);
        }
        return zL;
    }

    public static final void U(tq5 tq5Var, Object obj) {
        boolean zG;
        long[] jArr = tq5Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj2 = tq5Var.b[i4];
                        Object obj3 = tq5Var.c[i4];
                        if (obj3 instanceof uq5) {
                            uq5 uq5Var = (uq5) obj3;
                            uq5Var.l(obj);
                            zG = uq5Var.g();
                        } else {
                            zG = obj3 == obj;
                        }
                        if (zG) {
                            tq5Var.l(i4);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0047 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HashSet V(String[] strArr) throws ClassNotFoundException {
        Class<?> cls;
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            try {
                cls = Class.forName(str);
            } catch (ClassNotFoundException e) {
                o32.f0("QuirkSettingsLoader", "Class not found: " + str, e);
            }
            if (d57.class.isAssignableFrom(cls)) {
                if (cls == null) {
                    hashSet.add(cls);
                }
            } else {
                o32.e0("QuirkSettingsLoader", str + " does not implement the Quirk interface.");
                cls = null;
                if (cls == null) {
                }
            }
        }
        return hashSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0186 A[PHI: r6
      0x0186: PHI (r6v28 char) = (r6v27 char), (r6v27 char), (r6v30 char), (r6v30 char) binds: [B:130:0x01b0, B:131:0x01b2, B:108:0x0182, B:109:0x0184] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01e1 A[PHI: r15
      0x01e1: PHI (r15v23 java.lang.String) = (r15v22 java.lang.String), (r15v22 java.lang.String), (r15v22 java.lang.String), (r15v26 java.lang.String) binds: [B:136:0x01bd, B:138:0x01c3, B:147:0x01e8, B:143:0x01d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03ac A[PHI: r15
      0x03ac: PHI (r15v10 char) = (r15v8 char), (r15v11 char) binds: [B:255:0x03bb, B:250:0x03a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:320:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String W(String str, aj7 aj7Var) {
        Tokenizer tokenizer;
        boolean z;
        boolean z2;
        String str2;
        int i;
        char c;
        String str3;
        LinkedHashMap linkedHashMap;
        Character ch;
        char c2;
        int i2;
        int i3;
        String string = str;
        string.getClass();
        int iOrdinal = aj7Var.ordinal();
        if (iOrdinal != 0) {
            int i4 = 5;
            if (iOrdinal == 1) {
                int i5 = 0;
                String[] strArr = s54.a;
                String str4 = "";
                StringBuilder sb = new StringBuilder();
                int length = string.length();
                String str5 = null;
                while (i5 < length) {
                    char cCharAt = string.charAt(i5);
                    if (44032 > cCharAt || cCharAt >= 55204) {
                        str2 = str4;
                        i = i5;
                        sb.append(cCharAt);
                        str5 = null;
                    } else {
                        int i6 = cCharAt - 44032;
                        int i7 = i6 / 588;
                        int i8 = (i6 % 588) / 28;
                        int i9 = i6 % 28;
                        if (str5 == null) {
                            str5 = s54.a[i7];
                        }
                        String str6 = s54.c[i9];
                        str2 = str4;
                        Character chY = rp8.Y(i5 + 1, string);
                        if (i9 == 0 || chY == null) {
                            i = i5;
                        } else {
                            char cCharValue = chY.charValue();
                            i = i5;
                            if (44032 <= cCharValue && cCharValue < 55204) {
                                chY.getClass();
                                int iCharValue = (chY.charValue() - 44032) / 588;
                                if (iCharValue != 11 || i9 == 21) {
                                    if (i9 == 27 && (iCharValue == 0 || iCharValue == 3 || iCharValue == 12)) {
                                        str3 = iCharValue != 0 ? iCharValue != 3 ? "ch" : "t" : "k";
                                    }
                                    if (iCharValue != 2) {
                                        c = 6;
                                        if (iCharValue != 6) {
                                            if (iCharValue == 2 && tt3.o0(str6, "l")) {
                                                str3 = "l";
                                                sb.append(str5);
                                                sb.append(s54.b[i8]);
                                                sb.append(str6);
                                                str5 = str3;
                                            } else {
                                                if (iCharValue == 5 && tt3.o0(str6, "n")) {
                                                    str3 = "l";
                                                    str6 = str3;
                                                } else if (iCharValue == 5 && tt3.o0(str6, "l")) {
                                                    str3 = "l";
                                                } else {
                                                    if (iCharValue != 5 || (!tt3.o0(str6, "ng") && !tt3.o0(str6, "m"))) {
                                                        if (iCharValue == 5 && tt3.o0(str6, "k")) {
                                                            str6 = "ng";
                                                        } else if (iCharValue == 5 && tt3.o0(str6, "p")) {
                                                            str6 = "m";
                                                        }
                                                    }
                                                    str3 = "n";
                                                }
                                                sb.append(str5);
                                                sb.append(s54.b[i8]);
                                                sb.append(str6);
                                                str5 = str3;
                                            }
                                        }
                                    } else {
                                        c = 6;
                                    }
                                    if (rt.i1(new String[]{"k", "t", "p"}).contains(str6)) {
                                        str6 = tt3.o0(str6, "k") ? "ng" : tt3.o0(str6, "t") ? "n" : "m";
                                        str3 = null;
                                    }
                                    sb.append(str5);
                                    sb.append(s54.b[i8]);
                                    sb.append(str6);
                                    str5 = str3;
                                } else {
                                    g76 g76Var = (g76) s54.e.get(Integer.valueOf(i9));
                                    if (g76Var != null) {
                                        str6 = (String) g76Var.X;
                                        str3 = (String) g76Var.Y;
                                        c = 6;
                                        sb.append(str5);
                                        sb.append(s54.b[i8]);
                                        sb.append(str6);
                                        str5 = str3;
                                    } else {
                                        str3 = s54.d[i9];
                                    }
                                }
                                str6 = str2;
                                c = 6;
                                sb.append(str5);
                                sb.append(s54.b[i8]);
                                sb.append(str6);
                                str5 = str3;
                            }
                            str3 = null;
                            sb.append(str5);
                            sb.append(s54.b[i8]);
                            sb.append(str6);
                            str5 = str3;
                        }
                        c = 6;
                        str3 = null;
                        sb.append(str5);
                        sb.append(s54.b[i8]);
                        sb.append(str6);
                        str5 = str3;
                    }
                    i5 = i + 1;
                    str4 = str2;
                }
                return sb.toString();
            }
            if (iOrdinal == 2) {
                Transliterator transliteratorI = jt0.i(ky0.a.getValue());
                if (transliteratorI == null) {
                    return null;
                }
                StringBuilder sb2 = new StringBuilder();
                int length2 = string.length();
                for (int i10 = 0; i10 < length2; i10++) {
                    char cCharAt2 = string.charAt(i10);
                    if ((19968 <= cCharAt2 && cCharAt2 < 40960) || (13312 <= cCharAt2 && cCharAt2 < 19904)) {
                        String strTransliterate = transliteratorI.transliterate(String.valueOf(cCharAt2));
                        strTransliterate.getClass();
                        String string2 = rp8.D0(strTransliterate).toString();
                        if (sb2.length() > 0 && rp8.f0(sb2) != ' ') {
                            sb2.append(' ');
                        }
                        sb2.append(string2);
                        sb2.append(' ');
                    } else if (y76.L(cCharAt2)) {
                        if (sb2.length() > 0 && rp8.f0(sb2) != ' ') {
                            sb2.append(' ');
                        }
                    } else if (Character.isLetterOrDigit(cCharAt2)) {
                        sb2.append(cCharAt2);
                    } else {
                        if (sb2.length() > 0 && rp8.f0(sb2) == ' ') {
                            sb2.setLength(sb2.length() - 1);
                        }
                        switch (cCharAt2) {
                            case 12289:
                            case 65292:
                                cCharAt2 = ',';
                                break;
                            case 12290:
                                cCharAt2 = '.';
                                break;
                            case 12300:
                            case 12301:
                            case 12302:
                            case 12303:
                                cCharAt2 = '\"';
                                break;
                            case 65281:
                                cCharAt2 = '!';
                                break;
                            case 65288:
                                cCharAt2 = '(';
                                break;
                            case 65289:
                                cCharAt2 = ')';
                                break;
                            case 65306:
                                cCharAt2 = ':';
                                break;
                            case 65307:
                                cCharAt2 = ';';
                                break;
                            case 65311:
                                cCharAt2 = '?';
                                break;
                        }
                        sb2.append(cCharAt2);
                        sb2.append(' ');
                    }
                }
                return rp8.D0(zp8.L(sb2.toString(), "  ", " ")).toString();
            }
            if (iOrdinal == 3) {
                return ap3.b(string, ap3.a);
            }
            if (iOrdinal == 4) {
                return ap3.b(string, ap3.b);
            }
            List list = er1.a;
            switch (aj7Var.ordinal()) {
                case 5:
                    linkedHashMap = er1.d;
                    break;
                case 6:
                default:
                    linkedHashMap = er1.c;
                    break;
                case 7:
                    linkedHashMap = er1.e;
                    break;
                case 8:
                    linkedHashMap = er1.f;
                    break;
                case 9:
                    linkedHashMap = er1.g;
                    break;
                case DictionaryEntry.BASE_FORM /* 10 */:
                    linkedHashMap = er1.h;
                    break;
                case DictionaryEntry.READING /* 11 */:
                    linkedHashMap = er1.i;
                    break;
            }
            char c3 = 1077;
            if (aj7Var == aj7.l0) {
                StringBuilder sb3 = new StringBuilder(string);
                int i11 = 0;
                while (true) {
                    int i12 = i11 + 2;
                    if (i12 < sb3.length()) {
                        char lowerCase = Character.toLowerCase(sb3.charAt(i11));
                        if (lowerCase == 1086 || lowerCase == 1077) {
                            int i13 = i11 + 1;
                            if (Character.toLowerCase(sb3.charAt(i13)) == 1075 && Character.toLowerCase(sb3.charAt(i12)) == 1086 && (((i3 = i11 + 3) >= sb3.length() || !Character.isLetter(sb3.charAt(i3))) && i11 > 0 && Character.isLetter(sb3.charAt(i11 - 1)))) {
                                sb3.setCharAt(i13, Character.isUpperCase(sb3.charAt(i13)) ? (char) 1042 : (char) 1074);
                            }
                        }
                        i11++;
                    } else {
                        ch = null;
                        string = sb3.toString();
                    }
                }
            } else {
                ch = null;
            }
            StringBuilder sb4 = new StringBuilder();
            int length3 = string.length();
            int i14 = 0;
            while (i14 < length3) {
                char cCharAt3 = string.charAt(i14);
                char lowerCase2 = Character.toLowerCase(cCharAt3);
                String upperCase = (String) linkedHashMap.get(Character.valueOf(lowerCase2));
                if (upperCase == null) {
                    sb4.append(cCharAt3);
                    c2 = c3;
                } else {
                    Character chY2 = rp8.Y(i14 - 1, string);
                    Character chValueOf = chY2 != null ? Character.valueOf(Character.toLowerCase(chY2.charValue())) : ch;
                    boolean z3 = chValueOf == null || !Character.isLetter(chValueOf.charValue());
                    boolean z4 = chValueOf != null && (rp8.S("аеёиіїоуыэюяєөү", chValueOf.charValue()) || chValueOf.charValue() == 1100 || chValueOf.charValue() == 1098 || chValueOf.charValue() == '\'' || chValueOf.charValue() == 700);
                    int iOrdinal2 = aj7Var.ordinal();
                    if (iOrdinal2 == i4) {
                        c2 = 1077;
                        if (lowerCase2 != 1081) {
                            if (lowerCase2 != 1108) {
                                if (lowerCase2 != 1111) {
                                    if (lowerCase2 != 1102) {
                                        if (lowerCase2 == 1103 && (z3 || z4)) {
                                            upperCase = "ya";
                                        }
                                    } else if (z3 || z4) {
                                        upperCase = "yu";
                                    }
                                } else if (z3 || z4) {
                                    upperCase = "yi";
                                }
                            } else if (z3 || z4) {
                            }
                        } else if (z3) {
                            upperCase = "y";
                        }
                        if (Character.isUpperCase(cCharAt3)) {
                        }
                    } else if (iOrdinal2 == 6) {
                        c2 = 1077;
                        if (lowerCase2 == 1077 && (z3 || z4)) {
                            upperCase = "ye";
                        }
                        if (Character.isUpperCase(cCharAt3) || upperCase.length() <= 0) {
                            sb4.append(upperCase);
                        } else {
                            Character chY3 = rp8.Y(i14 + 1, string);
                            if (chY3 != null) {
                                i2 = 1;
                                if (Character.isUpperCase(chY3.charValue())) {
                                    upperCase = upperCase.toUpperCase(Locale.ROOT);
                                    upperCase.getClass();
                                }
                                sb4.append(upperCase);
                            } else {
                                i2 = 1;
                            }
                            if (upperCase.length() > 0) {
                                upperCase = Character.toUpperCase(upperCase.charAt(0)) + upperCase.substring(i2);
                            }
                            sb4.append(upperCase);
                        }
                    } else {
                        if (iOrdinal2 != 9) {
                            if (iOrdinal2 != 10) {
                            }
                            if (Character.isUpperCase(cCharAt3)) {
                                sb4.append(upperCase);
                            }
                        } else if (lowerCase2 != 1077) {
                            if (lowerCase2 != 1105) {
                                if (lowerCase2 != 1102) {
                                    if (lowerCase2 == 1103 && (z3 || z4)) {
                                        upperCase = "ya";
                                    }
                                } else if (z3 || z4) {
                                    upperCase = "yu";
                                }
                            } else if (z3 || z4) {
                                upperCase = "yo";
                            }
                        } else if (z3 || z4) {
                            upperCase = "ye";
                        }
                        c2 = 1077;
                        if (Character.isUpperCase(cCharAt3)) {
                        }
                    }
                }
                i14++;
                c3 = c2;
                i4 = 5;
            }
            return sb4.toString();
        }
        o14 o14Var = o14.a;
        if (!o14.c) {
            tokenizer = o14.b;
            if (tokenizer == null) {
                synchronized (o14Var) {
                    tokenizer = o14.b;
                    if (tokenizer == null) {
                        try {
                            tokenizer = new Tokenizer();
                            o14.b = tokenizer;
                            z = true;
                        } catch (Throwable th) {
                            Log.w("AuvalysRoman", "Japanese dictionary not available", th);
                            z = true;
                            o14.c = true;
                            tokenizer = null;
                        }
                    } else {
                        z = true;
                    }
                }
            }
            if (tokenizer != null) {
                return rp8.D0(o14.a(string)).toString();
            }
            StringBuilder sb5 = new StringBuilder();
            for (Token token : tokenizer.tokenize(string)) {
                String surface = token.getSurface();
                surface.getClass();
                if (!rp8.e0(surface)) {
                    String reading = token.getReading();
                    if (reading == null || reading.equals("*")) {
                        reading = null;
                    }
                    boolean zO0 = tt3.o0(token.getPartOfSpeechLevel1(), "助詞");
                    String strA = (zO0 && surface.equals("は")) ? "wa" : (zO0 && surface.equals("へ")) ? "e" : (zO0 && surface.equals("を")) ? "o" : reading != null ? o14.a(reading) : o14.a(surface);
                    if (strA.length() != 0) {
                        int i15 = 0;
                        while (true) {
                            if (i15 >= strA.length()) {
                                z2 = z;
                                break;
                            }
                            if (Character.isLetterOrDigit(strA.charAt(i15))) {
                                z2 = false;
                                break;
                            }
                            i15++;
                        }
                        if (sb5.length() > 0 && !z2) {
                            sb5.append(' ');
                        }
                        sb5.append(strA);
                    }
                }
            }
            return rp8.D0(sb5.toString()).toString();
        }
        tokenizer = null;
        z = true;
        if (tokenizer != null) {
        }
    }

    public static final long X(long j, long j2) {
        long j3 = j - j2;
        long j4 = (j3 ^ j) & (~(j3 ^ j2));
        xa2 xa2Var = xa2.NANOSECONDS;
        if (j4 >= 0) {
            return o32.c0(j3, xa2Var);
        }
        xa2 xa2Var2 = xa2.MILLISECONDS;
        if (xa2Var.compareTo(xa2Var2) >= 0) {
            return ta2.l(C(j3));
        }
        long j5 = (j / 1000000) - (j2 / 1000000);
        long j6 = (j % 1000000) - (j2 % 1000000);
        ww1 ww1Var = ta2.Y;
        return ta2.g(o32.c0(j5, xa2Var2), o32.c0(j6, xa2Var));
    }

    public static boolean Y(Context context, o18 o18Var, Uri uri, String str) {
        Object tg7Var;
        Object obj;
        context.getClass();
        o18Var.getClass();
        p18 p18Var = o18Var.a;
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(str);
        intent.putExtra("android.intent.extra.STREAM", uri);
        intent.setClipData(ClipData.newRawUri(null, uri));
        intent.addFlags(1);
        String str2 = o18Var.b;
        p18 p18Var2 = p18.OTHER;
        if (str2 != null && p18Var != p18Var2 && p18Var != p18.SAVE) {
            Intent intent2 = new Intent(intent).setPackage(str2);
            intent2.getClass();
            if (p18Var == p18.INSTAGRAM_STORY) {
                try {
                    List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent2, 0);
                    listQueryIntentActivities.getClass();
                    ArrayList arrayList = new ArrayList(j81.r0(listQueryIntentActivities, 10));
                    Iterator<T> it = listQueryIntentActivities.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((ResolveInfo) it.next()).activityInfo.name);
                    }
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            obj = null;
                            break;
                        }
                        obj = arrayList.get(i);
                        i++;
                        String str3 = (String) obj;
                        str3.getClass();
                        if (rp8.R(str3, "story", true)) {
                            break;
                        }
                    }
                    tg7Var = (String) obj;
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (tg7Var instanceof tg7) {
                    tg7Var = null;
                }
                String str4 = (String) tg7Var;
                if (str4 != null) {
                    intent2.setClassName(str2, str4);
                }
            }
            try {
                context.startActivity(intent2.addFlags(268435456));
                return true;
            } catch (RuntimeException e) {
                Log.w("AuvalysShare", "sending to " + str2 + " failed", e);
            }
        }
        try {
            context.startActivity(Intent.createChooser(intent, null).addFlags(268435457));
        } catch (RuntimeException e2) {
            Log.w("AuvalysShare", "share sheet failed", e2);
        }
        return str2 != null || p18Var == p18Var2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x021b, code lost:
    
        if (r39 > 100.01d) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x021f, code lost:
    
        if (r43 > 100.01d) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0223, code lost:
    
        if (r0 <= 100.01d) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0226, code lost:
    
        r0 = (defpackage.rr5.G(r0) & 255) | ((((defpackage.rr5.G(r39) & 255) << 16) | (-16777216)) | ((defpackage.rr5.G(r43) & 255) << 8));
     */
    /* JADX WARN: Removed duplicated region for block: B:217:0x054e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0548 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long Z(long j, float f) {
        char c;
        int iS;
        float f2;
        double d;
        int i;
        double[] dArr;
        double d2;
        int i2;
        int iCeil;
        double dFloor;
        double[] dArr2;
        double[] dArr3;
        double d3 = f;
        if ((d3 < 1.0E-4d) || (d3 > 99.9999d)) {
            return rr5.t(d3) << 32;
        }
        zj0 zj0VarP = bi1.p(k75.v0(j));
        float f3 = zj0VarP.a;
        float f4 = zj0VarP.b;
        cy2 cy2Var = cy2.k;
        double d4 = 0.0d;
        if (tt3.o0(cy2Var, cy2Var)) {
            double d5 = f3;
            double d6 = f4;
            double[] dArr4 = y06.n;
            if (d6 < 1.0E-4d || d3 < 1.0E-4d || d3 > 99.9999d) {
                c = ' ';
                iS = rr5.t(d3);
            } else {
                double d7 = d5 % 360.0d;
                if (d7 < 0.0d) {
                    d7 += 360.0d;
                }
                double radians = Math.toRadians(d7);
                double dPow = (d3 > 8.0d ? Math.pow((d3 + 16.0d) / 116.0d, 3.0d) : d3 / 903.2962962962963d) * 100.0d;
                double dSqrt = Math.sqrt(dPow) * 11.0d;
                c = ' ';
                double dPow2 = 1.0d / Math.pow(1.64d - Math.pow(0.29d, cy2Var.a), 0.73d);
                double dCos = (Math.cos(radians + 2.0d) + 3.8d) * 0.25d * 3846.153846153846d * cy2Var.f * cy2Var.d;
                double dSin = Math.sin(radians);
                double dCos2 = Math.cos(radians);
                int i3 = 0;
                while (true) {
                    d = d4;
                    i = 8;
                    if (i3 >= 5) {
                        dArr = dArr4;
                        d2 = dPow;
                        i2 = 1;
                        break;
                    }
                    double d8 = dPow2;
                    double d9 = dSqrt / 100.0d;
                    double d10 = d6;
                    double dPow3 = Math.pow(((d6 == d || dSqrt == d) ? d : d6 / Math.sqrt(d9)) * d8, 1.1111111111111112d);
                    i2 = 1;
                    dArr = dArr4;
                    d2 = dPow;
                    double dPow4 = (Math.pow(d9, (1.0d / cy2Var.e) / cy2Var.j) * cy2Var.b) / cy2Var.c;
                    double d11 = (((0.305d + dPow4) * 23.0d) * dPow3) / (((dPow3 * 108.0d) * dSin) + (((11.0d * dPow3) * dCos2) + (23.0d * dCos)));
                    double d12 = d11 * dCos2;
                    double d13 = d11 * dSin;
                    double d14 = dPow4 * 460.0d;
                    double d15 = ((288.0d * d13) + ((451.0d * d12) + d14)) / 1403.0d;
                    double dC = fo0.c(d13, 261.0d, d14 - (891.0d * d12), 1403.0d);
                    double dC2 = fo0.c(d13, 6300.0d, d14 - (d12 * 220.0d), 1403.0d);
                    double dU = y06.U(d15);
                    double dU2 = y06.U(dC);
                    double dU3 = y06.U(dC2);
                    double[][] dArr5 = y06.m;
                    double[] dArr6 = dArr5[0];
                    double d16 = (dArr6[2] * dU3) + (dArr6[1] * dU2) + (dArr6[0] * dU);
                    double[] dArr7 = dArr5[1];
                    double d17 = (dArr7[2] * dU3) + (dArr7[1] * dU2) + (dArr7[0] * dU);
                    double[] dArr8 = dArr5[2];
                    double d18 = (dU3 * dArr8[2]) + (dU2 * dArr8[1]) + (dU * dArr8[0]);
                    if (d16 < d || d17 < d || d18 < d) {
                        break;
                    }
                    double d19 = (dArr[2] * d18) + (dArr[1] * d17) + (dArr[0] * d16);
                    if (d19 <= d) {
                        break;
                    }
                    if (i3 == 4) {
                        break;
                    }
                    double d20 = d19 - d2;
                    if (Math.abs(d20) < 0.002d) {
                        break;
                    }
                    dSqrt -= (d20 * dSqrt) / (2.0d * d19);
                    i3++;
                    dArr4 = dArr;
                    d4 = d;
                    dPow2 = d8;
                    d6 = d10;
                    dPow = d2;
                }
                iS = 0;
                if (iS == 0) {
                    double[] dArr9 = new double[3];
                    dArr9[0] = -1.0d;
                    dArr9[i2] = -1.0d;
                    dArr9[2] = -1.0d;
                    double[] dArr10 = dArr9;
                    int i4 = i2;
                    boolean z = false;
                    int i5 = 0;
                    double d21 = d;
                    double d22 = d21;
                    while (i5 < 12) {
                        double d23 = dArr[0];
                        double d24 = dArr[i2];
                        double d25 = dArr[2];
                        double d26 = i5 % 4 <= i2 ? d : 100.0d;
                        double d27 = i5 % 2 == 0 ? d : 100.0d;
                        if (i5 < 4) {
                            double dC3 = fo0.c(d27, d25, d2 - (d24 * d26), d23);
                            dArr2 = y06.V(dC3) ? new double[]{dC3, d26, d27} : new double[]{-1.0d, -1.0d, -1.0d};
                        } else if (i5 < i) {
                            double dC4 = fo0.c(d26, d25, d2 - (d27 * d23), d24);
                            double d28 = d26;
                            if (y06.V(dC4)) {
                                dArr3 = new double[]{d27, dC4, d28};
                                dArr2 = dArr3;
                            } else {
                                dArr2 = new double[]{-1.0d, -1.0d, -1.0d};
                            }
                        } else {
                            double d29 = d26;
                            double dC5 = fo0.c(d27, d24, d2 - (d29 * d23), d25);
                            if (y06.V(dC5)) {
                                dArr3 = new double[]{d29, d27, dC5};
                                dArr2 = dArr3;
                            } else {
                                dArr2 = new double[]{-1.0d, -1.0d, -1.0d};
                            }
                        }
                        if (dArr2[0] >= d) {
                            double dS = y06.S(dArr2);
                            if (!z) {
                                dArr9 = dArr2;
                                dArr10 = dArr9;
                                d21 = dS;
                                d22 = d21;
                                z = true;
                            } else if (i4 != 0 || y06.y(d21, dS, d22)) {
                                double d30 = d21;
                                d21 = d30;
                                if (y06.y(d30, radians, dS)) {
                                    dArr10 = dArr2;
                                    i4 = 0;
                                    d22 = dS;
                                } else {
                                    dArr9 = dArr2;
                                    i4 = 0;
                                    d21 = dS;
                                }
                            }
                        }
                        i5++;
                        i = 8;
                        i2 = 1;
                    }
                    double[][] dArr11 = {dArr9, dArr10};
                    double[] dArr12 = dArr11[0];
                    double dS2 = y06.S(dArr12);
                    double[] dArr13 = dArr11[1];
                    for (int i6 = 0; i6 < 3; i6++) {
                        double d31 = dArr12[i6];
                        double d32 = dArr13[i6];
                        if (d31 != d32) {
                            if (d31 < d32) {
                                iCeil = (int) Math.floor(y06.k0(d31) - 0.5d);
                                dFloor = Math.ceil(y06.k0(dArr13[i6]) - 0.5d);
                            } else {
                                iCeil = (int) Math.ceil(y06.k0(d31) - 0.5d);
                                dFloor = Math.floor(y06.k0(dArr13[i6]) - 0.5d);
                            }
                            int i7 = (int) dFloor;
                            double d33 = dS2;
                            for (int i8 = 0; i8 < 8 && Math.abs(i7 - iCeil) > 1.0d; i8++) {
                                int iFloor = (int) Math.floor((iCeil + i7) / 2.0d);
                                double d34 = y06.o[iFloor];
                                double d35 = dArr12[i6];
                                double d36 = dArr13[i6];
                                if (d36 != d35) {
                                    d36 = (d34 - d35) / (d36 - d35);
                                }
                                double d37 = dArr12[0];
                                double d38 = ((dArr13[0] - d37) * d36) + d37;
                                double d39 = dArr12[1];
                                double d40 = ((dArr13[1] - d39) * d36) + d39;
                                double d41 = dArr12[2];
                                double[] dArr14 = {d38, d40, ((dArr13[2] - d41) * d36) + d41};
                                double dS3 = y06.S(dArr14);
                                if (y06.y(d33, radians, dS3)) {
                                    i7 = iFloor;
                                    dArr13 = dArr14;
                                } else {
                                    iCeil = iFloor;
                                    dArr12 = dArr14;
                                    d33 = dS3;
                                }
                            }
                            dS2 = d33;
                        }
                    }
                    iS = ((rr5.G((dArr12[0] + dArr13[0]) / 2.0d) & 255) << 16) | (-16777216) | ((rr5.G((dArr12[1] + dArr13[1]) / 2.0d) & 255) << 8) | (rr5.G((dArr12[2] + dArr13[2]) / 2.0d) & 255);
                }
            }
        } else {
            c = ' ';
            if (f4 < 1.0d || Math.round(f) <= 0.0d || Math.round(f) >= 100.0d) {
                iS = rr5.S(f);
            } else {
                float f5 = 0.0f;
                float fMin = f3 < 0.0f ? 0.0f : Math.min(360.0f, f3);
                float f6 = 0.0f;
                float fB = f4;
                zj0 zj0Var = null;
                boolean z2 = true;
                while (true) {
                    if (Math.abs(f6 - f4) >= 0.4000000059604645d) {
                        float f7 = 1000.0f;
                        float f8 = f5;
                        float f9 = f8;
                        float f10 = 1000.0f;
                        float f11 = 100.0f;
                        zj0 zj0Var2 = null;
                        while (true) {
                            float f12 = f7;
                            if (Math.abs(f9 - f11) <= 0.009999999776482582d) {
                                break;
                            }
                            float fB2 = wl1.B(f11, f9, 2.0f, f9);
                            int iC = bi1.q(fB2, fB, fMin).c(cy2.k);
                            float fA0 = rr5.a0((iC >> 16) & 255);
                            float fA02 = rr5.a0((iC >> 8) & 255);
                            float fA03 = rr5.a0(iC & 255);
                            double d42 = fA0;
                            double[] dArr15 = rr5.l[1];
                            float f13 = ((float) ((fA03 * dArr15[2]) + ((fA02 * dArr15[1]) + (d42 * dArr15[0])))) / 100.0f;
                            float fCbrt = f13 <= 0.008856452f ? f13 * 903.2963f : (((float) Math.cbrt(f13)) * 116.0f) - 16.0f;
                            float fAbs = (float) Math.abs(f - fCbrt);
                            if (fAbs < 0.2f) {
                                zj0 zj0VarP2 = bi1.p(iC);
                                zj0 zj0VarQ = bi1.q(zj0VarP2.c, zj0VarP2.b, fMin);
                                float f14 = zj0VarP2.d - zj0VarQ.d;
                                f2 = fCbrt;
                                float f15 = zj0VarP2.e - zj0VarQ.e;
                                float f16 = zj0VarP2.f - zj0VarQ.f;
                                float fPow = (float) (Math.pow(Math.sqrt((f16 * f16) + (f15 * f15) + (f14 * f14)), 0.63d) * 1.41d);
                                if (fPow <= 1.0f) {
                                    f10 = fPow;
                                    zj0Var2 = zj0VarP2;
                                    f7 = fAbs;
                                }
                                if (f7 != f8 && f10 == f8) {
                                    break;
                                }
                                if (f2 >= f) {
                                    f9 = fB2;
                                } else {
                                    f11 = fB2;
                                }
                            } else {
                                f2 = fCbrt;
                            }
                            f7 = f12;
                            if (f7 != f8) {
                            }
                            if (f2 >= f) {
                            }
                        }
                        zj0 zj0Var3 = zj0Var2;
                        if (!z2) {
                            if (zj0Var3 == null) {
                                f4 = fB;
                            } else {
                                zj0Var = zj0Var3;
                                f6 = fB;
                            }
                            fB = wl1.B(f4, f6, 2.0f, f6);
                            f5 = f8;
                        } else {
                            if (zj0Var3 != null) {
                                iS = zj0Var3.c(cy2Var);
                                break;
                            }
                            fB = wl1.B(f4, f6, 2.0f, f6);
                            f5 = f8;
                            z2 = false;
                        }
                    } else {
                        iS = zj0Var == null ? rr5.S(f) : zj0Var.c(cy2Var);
                    }
                }
            }
        }
        return iS << c;
    }

    public static final void a(ll5 ll5Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-651984397);
        byte b = 4;
        int i2 = (b33Var.g(ll5Var) ? 4 : 2) | i;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            ll5 ll5VarM = l68.m(ll5Var, 18.0f);
            long j = k76Var.a;
            fk7 fk7Var = hk7.a;
            ll5 ll5VarH = bi1.h(rr5.f0(bi1.h(ll5VarM, j, fk7Var), 2.0f), k76Var.h, fk7Var);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            sw8 sw8Var = dp4.a;
            fi3.a(dp4.a(), null, l68.m(il5.b, 9.0f), k76Var.j, b33Var, 432, 0);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new z(ll5Var, i, b);
        }
    }

    public static String a0(float f, Locale locale) {
        int iRound = Math.round(f * 100.0f);
        return String.format(locale, iRound % 10 == 0 ? "%.1f×" : "%.2f×", Arrays.copyOf(new Object[]{Float.valueOf(iRound / 100.0f)}, 1));
    }

    public static final void b(String str, ll5 ll5Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-353033515);
        int i2 = (b33Var.g(str) ? 4 : 2) | i;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            b89 b89Var = ((dh9) b33Var.k(i89.b)).j;
            float fW0 = ((r02) b33Var.k(jg1.i)).w0();
            long j = b89Var.a.b;
            boolean zF = b33Var.f(j) | b33Var.d(fW0);
            Object objP = b33Var.P();
            if (zF || objP == kf1.a) {
                float f = 9.0f / fW0;
                float fC = e89.c(j);
                if (f > fC) {
                    f = fC;
                }
                c30 c30Var = new c30(hk8.m(4294967296L, f), j, hk8.g(0.5d));
                b33Var.k0(c30Var);
                objP = c30Var;
            }
            k75.b(str, l68.f(ll5Var, 1.0f), b89.a(b89Var, k76Var.f, 0L, null, null, null, null, 0L, null, 3, 0L, null, 0, 16744446), 2, false, 1, 0, (c30) objP, b33Var, (i2 & 14) | 1794048, 392);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wc0(str, ll5Var, i, (byte) 3);
        }
    }

    public static Bitmap b0(ti3 ti3Var) {
        int iB = ti3Var.b();
        int iA = ti3Var.a();
        boolean z = ti3Var instanceof jc0;
        Bitmap.Config config = z ? ((jc0) ti3Var).a.getConfig() : null;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        if (z) {
            Bitmap bitmap = ((jc0) ti3Var).a;
            if (bitmap.getWidth() == iB && bitmap.getHeight() == iA && bitmap.getConfig() == config) {
                return bitmap;
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iB, iA, config);
        ti3Var.e(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(bq bqVar, js4 js4Var, h13 h13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        byte b;
        Object next;
        np4 np4Var;
        Object next2;
        h13 h13Var2;
        zq5 zq5Var;
        int i2;
        zq5 zq5Var2;
        byte b2;
        boolean z;
        zq5 zq5Var3;
        zh0 zh0Var;
        b33 b33Var2;
        b33 b33Var3;
        bqVar.getClass();
        String str = js4Var.d;
        List list = js4Var.i;
        b33 b33Var4 = (b33) lf1Var;
        b33Var4.c0(-508978552);
        int i3 = i | (b33Var4.i(bqVar) ? 4 : 2) | (b33Var4.i(js4Var) ? 32 : 16) | (b33Var4.i(h13Var) ? 256 : 128);
        if (b33Var4.S(i3 & 1, (i3 & 147) != 146)) {
            gs4 gs4Var = gs4.a;
            zq5 zq5VarN = m52.n(gs4.h, b33Var4);
            String strH = gs4.h();
            boolean zG = b33Var4.g((String) zq5VarN.getValue()) | b33Var4.g(list) | b33Var4.g(str);
            Object objP = b33Var4.P();
            zh0 zh0Var2 = kf1.a;
            if (zG || objP == zh0Var2) {
                gd7 gd7Var = pp4.a;
                String str2 = (String) zq5VarN.getValue();
                list.getClass();
                str.getClass();
                b = 1;
                List<np4> listK1 = i81.k1(list, eh9.c0(new ff4((byte) 18), new ff4((byte) 19)));
                Iterator it = listK1.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (tt3.o0(((np4) next).a, str)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                np4 np4Var2 = (np4) next;
                if (str2 == null) {
                    np4Var = null;
                    if (np4Var2 == null || np4Var != null) {
                        ArrayList arrayList = new ArrayList(listK1.size());
                        if (np4Var2 != null) {
                            arrayList.add(np4Var2);
                        }
                        if (np4Var != null) {
                            arrayList.add(np4Var);
                        }
                        for (np4 np4Var3 : listK1) {
                            if (np4Var3 != np4Var2 && np4Var3 != np4Var) {
                                arrayList.add(np4Var3);
                            }
                        }
                        objP = arrayList;
                    } else {
                        objP = listK1;
                    }
                    b33Var4.k0(objP);
                } else {
                    if (str2.equals(str)) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        Iterator it2 = listK1.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next2 = it2.next();
                                if (tt3.o0(((np4) next2).a, str2)) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        np4Var = (np4) next2;
                    }
                    if (np4Var2 == null) {
                        ArrayList arrayList2 = new ArrayList(listK1.size());
                        if (np4Var2 != null) {
                        }
                        if (np4Var != null) {
                        }
                        while (r1.hasNext()) {
                        }
                        objP = arrayList2;
                        b33Var4.k0(objP);
                    }
                }
            } else {
                b = 1;
            }
            List list2 = (List) objP;
            Object objP2 = b33Var4.P();
            if (objP2 == zh0Var2) {
                objP2 = n62.N(null);
                b33Var4.k0(objP2);
            }
            zq5 zq5Var4 = (zq5) objP2;
            Object objP3 = b33Var4.P();
            if (objP3 == zh0Var2) {
                objP3 = n62.N(Boolean.FALSE);
                b33Var4.k0(objP3);
            }
            zq5 zq5Var5 = (zq5) objP3;
            Object objP4 = b33Var4.P();
            if (objP4 == zh0Var2) {
                objP4 = n62.N(null);
                b33Var4.k0(objP4);
            }
            zq5 zq5Var6 = (zq5) objP4;
            if (h13Var != null) {
                b33Var4.b0(-1744922093);
                boolean zG2 = b33Var4.g(strH);
                Object objP5 = b33Var4.P();
                if (zG2 || objP5 == zh0Var2) {
                    objP5 = new ac4(strH, zq5Var6, (byte) 6);
                    b33Var4.k0(objP5);
                }
                h13Var2 = (h13) objP5;
                b33Var4.q(false);
            } else {
                b33Var4.b0(-1744877547);
                b33Var4.q(false);
                h13Var2 = null;
            }
            h13 h13Var3 = h13Var2;
            st3.c(rr5.g0(l68.f(il5.b, 1.0f), 14.0f, 6.0f), null, rw.Y(401277022, new x40(list2, js4Var, strH, h13Var2, zq5VarN, zq5Var4, zq5Var5), b33Var4), b33Var4, 3078, 6);
            byte b3 = 29;
            if (((Boolean) zq5Var5.getValue()).booleanValue()) {
                b33Var4.b0(-1743958644);
                String str3 = js4Var.d;
                String str4 = (String) zq5VarN.getValue();
                Object objP6 = b33Var4.P();
                if (objP6 == zh0Var2) {
                    objP6 = new q8(zq5Var4, b3);
                    b33Var4.k0(objP6);
                }
                h13 h13Var4 = (h13) objP6;
                Object objP7 = b33Var4.P();
                if (objP7 == zh0Var2) {
                    zq5Var3 = zq5Var5;
                    objP7 = new ay3(zq5Var3, (byte) 27);
                    b33Var4.k0(objP7);
                } else {
                    zq5Var3 = zq5Var5;
                }
                f13 f13Var = (f13) objP7;
                z = false;
                zq5Var2 = zq5Var4;
                i2 = i3;
                b2 = b;
                zh0Var = zh0Var2;
                zq5Var = zq5Var6;
                g(list2, str3, str4, strH, h13Var4, h13Var3, f13Var, b33Var4, 1597440);
                b33 b33Var5 = b33Var4;
                b33Var5.q(false);
                b33Var2 = b33Var5;
            } else {
                zq5Var = zq5Var6;
                i2 = i3;
                zq5Var2 = zq5Var4;
                b2 = b;
                z = false;
                zq5Var3 = zq5Var5;
                b33 b33Var6 = b33Var4;
                zh0Var = zh0Var2;
                b33Var6.b0(-1743699174);
                b33Var6.q(false);
                b33Var2 = b33Var6;
            }
            np4 np4Var4 = (np4) zq5Var.getValue();
            if (np4Var4 == null) {
                b33Var2.b0(-1743669198);
                b33Var2.q(z);
            } else {
                b33Var2.b0(-1743669197);
                String strA = pp4.a(np4Var4);
                String strI = un9.i(R.string.live_chat_open_profile, b33Var2);
                boolean zI = b33Var2.i(np4Var4);
                Object objP8 = b33Var2.P();
                if (zI || objP8 == zh0Var) {
                    objP8 = new qp4(np4Var4, zq5Var2, b2);
                    b33Var2.k0(objP8);
                }
                h38 h38Var = new h38(strI, null, false, null, (f13) objP8, 62);
                String strI2 = un9.i(R.string.live_kick, b33Var2);
                boolean z2 = ((i2 & 896) == 256 ? b2 : z) | (b33Var2.i(np4Var4) ? 1 : 0);
                Object objP9 = b33Var2.P();
                if (z2 != 0 || objP9 == zh0Var) {
                    objP9 = new rp4(h13Var, np4Var4, b2);
                    b33Var2.k0(objP9);
                }
                List listZ = r55.Z(h38Var, new h38(strI2, null, false, null, (f13) objP9, 58));
                Object objP10 = b33Var2.P();
                if (objP10 == zh0Var) {
                    objP10 = new ay3(zq5Var, (byte) 28);
                    b33Var2.k0(objP10);
                }
                n62.c(strA, listZ, (f13) objP10, null, b33Var2, 3072, 18);
                b33Var2.q(z);
            }
            String str5 = (String) zq5Var2.getValue();
            if (str5 == null) {
                b33Var2.b0(-1743243413);
                b33Var3 = b33Var2;
            } else {
                b33Var2.b0(-1743243412);
                Object objP11 = b33Var2.P();
                if (objP11 == zh0Var) {
                    objP11 = new ay3(zq5Var2, (byte) 29);
                    b33Var2.k0(objP11);
                }
                b33 b33Var7 = b33Var2;
                k07.h(bqVar, str5, (f13) objP11, null, null, b33Var7, 392 | (i2 & 14), 24);
                b33Var3 = b33Var7;
            }
            b33Var3.q(z);
            zt5 zt5Var = (zt5) b33Var3.k(cu5.a);
            Object objP12 = b33Var3.P();
            if (objP12 == zh0Var) {
                objP12 = zt5Var != null ? zt5Var.c() : null;
                b33Var3.k0(objP12);
            }
            boolean z3 = (zt5Var == null || zt5Var.c() == ((zf2) objP12)) ? z : b2;
            Boolean boolValueOf = Boolean.valueOf(z3);
            boolean zH = b33Var3.h(z3);
            Object objP13 = b33Var3.P();
            if (zH || objP13 == zh0Var) {
                objP13 = new i53(z3, zq5Var3, zq5Var2, zq5Var, (ek1) null);
                b33Var3.k0(objP13);
            }
            mj7.W(b33Var3, (v13) objP13, boolValueOf);
            b33Var = b33Var3;
        } else {
            b33Var4.V();
            b33Var = b33Var4;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t4((Object) bqVar, (Object) js4Var, (w13) h13Var, i, (byte) 26);
        }
    }

    public static boolean c0(String str, String str2) {
        return str.equals(str2) || zp8.F(str, ".".concat(str2), false);
    }

    public static final void d(la1 la1Var, List list, String str, String str2, String str3, h13 h13Var, h13 h13Var2, lf1 lf1Var, int i) {
        int i2;
        String str4;
        String str5;
        String str6;
        h13 h13Var3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1592751959);
        if ((i & 6) == 0) {
            i2 = (b33Var.g(la1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? b33Var.g(list) : b33Var.i(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            str4 = str;
            i2 |= b33Var.g(str4) ? 256 : 128;
        } else {
            str4 = str;
        }
        if ((i & 3072) == 0) {
            str5 = str2;
            i2 |= b33Var.g(str5) ? 2048 : 1024;
        } else {
            str5 = str2;
        }
        if ((i & 24576) == 0) {
            str6 = str3;
            i2 |= b33Var.g(str6) ? 16384 : 8192;
        } else {
            str6 = str3;
        }
        if ((196608 & i) == 0) {
            i2 |= b33Var.i(h13Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            h13Var3 = h13Var2;
            i2 |= b33Var.i(h13Var3) ? 1048576 : 524288;
        } else {
            h13Var3 = h13Var2;
        }
        if (b33Var.S(i2 & 1, (i2 & 599187) != 599186)) {
            String strI = un9.i(R.string.live_host_label, b33Var);
            String strI2 = un9.i(R.string.live_b57_role_control, b33Var);
            ll5 ll5VarA = la1Var.a(l68.f(il5.b, 1.0f), 1.0f, false);
            z46 z46VarJ = rr5.j(0.0f, 0.0f, 0.0f, 16.0f, 7);
            boolean zG = ((i2 & 112) == 32 || ((i2 & 64) != 0 && b33Var.i(list))) | ((i2 & 896) == 256) | b33Var.g(strI) | ((i2 & 7168) == 2048) | b33Var.g(strI2) | ((57344 & i2) == 16384) | ((458752 & i2) == 131072) | ((i2 & 3670016) == 1048576);
            Object objP = b33Var.P();
            if (zG || objP == kf1.a) {
                sp4 sp4Var = new sp4(list, str4, strI, str5, strI2, str6, h13Var, h13Var3, (byte) 0);
                b33Var.k0(sp4Var);
                objP = sp4Var;
            }
            e32.b(ll5VarA, null, z46VarJ, false, null, null, null, false, null, (h13) objP, b33Var, 384, 506);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new vu(la1Var, list, str, str2, str3, h13Var, h13Var2, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [boolean, byte] */
    public static final void e(np4 np4Var, String str, boolean z, boolean z2, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i) {
        b33 b33Var;
        String str2;
        int i2;
        k76 k76Var;
        ?? r0;
        il5 il5Var;
        b33 b33Var2;
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(-1284055263);
        int i3 = i | (b33Var3.g(np4Var) ? 4 : 2) | (b33Var3.g(str) ? 32 : 16) | (b33Var3.h(z) ? 256 : 128) | (b33Var3.h(z2) ? 2048 : 1024) | (b33Var3.i(f13Var) ? 16384 : 8192) | (b33Var3.i(f13Var2) ? 131072 : 65536);
        if (b33Var3.S(i3 & 1, (i3 & 74899) != 74898)) {
            k76 k76Var2 = (k76) b33Var3.k(i89.a);
            Object objP = b33Var3.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = fo0.h(b33Var3);
            }
            aq5 aq5Var = (aq5) objP;
            String strA = pp4.a(np4Var);
            if (z) {
                b33Var3.b0(-1321485229);
                String strJ = un9.j(R.string.live_b57_member_you, new Object[]{strA}, b33Var3);
                b33Var3.q(false);
                str2 = strJ;
            } else {
                b33Var3.b0(-1321483483);
                b33Var3.q(false);
                str2 = strA;
            }
            il5 il5Var2 = il5.b;
            ll5 ll5VarI0 = rr5.i0(eh9.a0(cw3.e(l68.j(l68.f(il5Var2, 1.0f), 60.0f, 0.0f, 2), aq5Var, b33Var3, 54), aq5Var, null, false, un9.i(R.string.live_chat_open_profile, b33Var3), new zi7(0), f13Var2, f13Var, 420), 20.0f, 8.0f, f13Var2 != null ? 8.0f : 20.0f, 8.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var3, 48);
            int iHashCode = Long.hashCode(b33Var3.U);
            sb6 sb6VarM = b33Var3.m();
            ll5 ll5VarB = bi1.B(b33Var3, ll5VarI0);
            ff1.l.getClass();
            b33Var3.e0();
            boolean z3 = b33Var3.T;
            do3 do3Var = p74.W0;
            if (z3) {
                b33Var3.l(do3Var);
            } else {
                b33Var3.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var3, ne1Var, el7VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var3, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var3, ne1Var3, numValueOf);
            nl8.y(b33Var3);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var3, ne1Var4, ll5VarB);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode2 = Long.hashCode(b33Var3.U);
            sb6 sb6VarM2 = b33Var3.m();
            ll5 ll5VarB2 = bi1.B(b33Var3, il5Var2);
            b33Var3.e0();
            if (b33Var3.T) {
                b33Var3.l(do3Var);
            } else {
                b33Var3.n0();
            }
            nl8.B(b33Var3, ne1Var, b85VarC);
            nl8.B(b33Var3, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var3, ne1Var3, b33Var3);
            nl8.B(b33Var3, ne1Var4, ll5VarB2);
            vm9.a(strA, np4Var.e, 40.0f, null, np4Var.a, null, b33Var3, 384, 40);
            if (z2) {
                b33Var3.b0(-1384084303);
                sw8 sw8Var = dp4.a;
                hl3 hl3Var = (hl3) dp4.b.getValue();
                long j = k76Var2.e;
                ll5 ll5VarM = l68.m(sg0.b0(pe0.a.a(il5Var2, t.l0), 4.0f, -5.0f), 14.0f);
                Object objP2 = b33Var3.P();
                if (objP2 == zh0Var) {
                    objP2 = new ff4((byte) 23);
                    b33Var3.k0(objP2);
                }
                fi3.a(hl3Var, null, yd5.C(ll5VarM, (h13) objP2), j, b33Var3, 48, 0);
                i2 = 0;
                b33Var3.q(false);
            } else {
                i2 = 0;
                b33Var3.b0(-1383818633);
                b33Var3.q(false);
            }
            b33Var3.q(true);
            d6.j(b33Var3, l68.o(il5Var2, 14.0f));
            e84 e84Var = new e84(1.0f, true);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var3, i2);
            int iHashCode3 = Long.hashCode(b33Var3.U);
            sb6 sb6VarM3 = b33Var3.m();
            ll5 ll5VarB3 = bi1.B(b33Var3, e84Var);
            b33Var3.e0();
            if (b33Var3.T) {
                b33Var3.l(do3Var);
            } else {
                b33Var3.n0();
            }
            nl8.B(b33Var3, ne1Var, ka1VarA);
            nl8.B(b33Var3, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var3, ne1Var3, b33Var3);
            nl8.B(b33Var3, ne1Var4, ll5VarB3);
            rb2 rb2Var = i89.b;
            int i4 = i2;
            z69.b(str2, null, k76Var2.e, 0L, null, 0L, null, 0L, 2, false, 2, 0, ((dh9) b33Var3.k(rb2Var)).c, b33Var3, 0, 24960, 110586);
            b33 b33Var4 = b33Var3;
            if (str != null) {
                b33Var4.b0(-855734938);
                b89 b89Var = ((dh9) b33Var4.k(rb2Var)).e;
                k76Var = k76Var2;
                il5Var = il5Var2;
                r0 = i4;
                z69.b(str, null, k76Var2.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89Var, b33Var4, (i3 >> 3) & 14, 24960, 110586);
                b33Var2 = b33Var4;
            } else {
                k76Var = k76Var2;
                r0 = i4;
                il5Var = il5Var2;
                b33Var4.b0(-855641721);
                b33Var2 = b33Var4;
            }
            b33Var2.q(r0);
            b33Var2.q(true);
            if (f13Var2 != null) {
                b33Var2.b0(-1856306411);
                ah.f(f13Var2, l68.m(il5Var, 44.0f), false, null, null, null, rw.Y(1548715902, new up4(k76Var, r0), b33Var2), b33Var2, ((i3 >> 15) & 14) | 1572912, 60);
                b33Var2.q(r0);
            } else {
                b33Var2.b0(-1856083459);
                b33Var2.q(r0);
            }
            b33Var2.q(true);
            b33Var = b33Var2;
        } else {
            b33 b33Var5 = b33Var3;
            b33Var5.V();
            b33Var = b33Var5;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w11(np4Var, str, z, z2, f13Var, f13Var2, i);
        }
    }

    public static final void f(final np4 np4Var, final float f, final boolean z, final boolean z2, final boolean z3, final f13 f13Var, final f13 f13Var2, lf1 lf1Var, final int i) {
        String strM0;
        boolean z4;
        String strH;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1065122284);
        int i2 = i | (b33Var.g(np4Var) ? 4 : 2) | (b33Var.d(f) ? 32 : 16) | (b33Var.h(z) ? 256 : 128) | (b33Var.h(z2) ? 2048 : 1024) | (b33Var.h(z3) ? 16384 : 8192) | (b33Var.i(f13Var) ? 131072 : 65536) | (b33Var.i(f13Var2) ? 1048576 : 524288);
        if (b33Var.S(i2 & 1, (599187 & i2) != 599186)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            if (z3) {
                strM0 = um2.h(b33Var, 1380305969, R.string.live_b57_you, b33Var, false);
            } else {
                b33Var.b0(1380307832);
                b33Var.q(false);
                gd7 gd7Var = pp4.a;
                List listG = pp4.a.g(rp8.D0(np4Var.c).toString());
                ArrayList arrayList = new ArrayList();
                for (Object obj : listG) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    String str = np4Var.b;
                    if (str == null) {
                        str = "";
                    }
                    strM0 = rp8.m0(str, "@");
                } else {
                    strM0 = (String) arrayList.get(0);
                    if (rp8.G0(strM0, '.').length() <= 2 && arrayList.size() > 1) {
                        strM0 = strM0 + " " + arrayList.get(1);
                    }
                }
            }
            String str2 = strM0;
            String strA = pp4.a(np4Var);
            if (z) {
                z4 = false;
                strH = um2.h(b33Var, 1380311380, R.string.live_host_label, b33Var, false);
            } else {
                z4 = false;
                if (z2) {
                    strH = um2.h(b33Var, 1380313466, R.string.live_b57_role_control, b33Var, false);
                } else {
                    b33Var.b0(-159890351);
                    b33Var.q(false);
                    strH = null;
                }
            }
            if (z3) {
                b33Var.b0(1380317374);
                strA = un9.j(R.string.live_b57_member_you, new Object[]{strA}, b33Var);
            } else {
                b33Var.b0(1380319120);
            }
            b33Var.q(z4);
            String strQ0 = i81.Q0(rt.J0(new String[]{strA, strH}), ", ", null, null, null, 62);
            String strI = un9.i(R.string.live_chat_open_profile, b33Var);
            String strI2 = un9.i(R.string.library_more, b33Var);
            il5 il5Var = il5.b;
            ll5 ll5VarO = l68.o(il5Var, f);
            boolean zG = b33Var.g(strQ0) | b33Var.g(strI) | ((i2 & 458752) == 131072) | ((i2 & 3670016) == 1048576) | b33Var.g(strI2);
            Object objP2 = b33Var.P();
            if (zG || objP2 == zh0Var) {
                objP2 = new aa(strQ0, strI, f13Var2, strI2, f13Var);
                b33Var.k0(objP2);
            }
            ll5 ll5VarA0 = eh9.a0(nw7.a(ll5VarO, (h13) objP2), aq5Var, null, false, null, null, f13Var2, f13Var, 444);
            ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarA0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z5 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z5) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            ll5 ll5VarN = k02.N(il5Var, aq5Var, 0.0f, 0.9f, b33Var, 3126, 2);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarN);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            vm9.a(pp4.a(np4Var), np4Var.e, 44.0f, null, np4Var.a, null, b33Var, 384, 40);
            b33Var = b33Var;
            pe0 pe0Var = pe0.a;
            if (z) {
                b33Var.b0(467285196);
                sw8 sw8Var = dp4.a;
                hl3 hl3Var = (hl3) dp4.b.getValue();
                long j = k76Var.e;
                ll5 ll5VarM = l68.m(sg0.b0(pe0Var.a(il5Var, t.l0), 4.0f, -6.0f), 16.0f);
                Object objP3 = b33Var.P();
                if (objP3 == zh0Var) {
                    objP3 = new ff4((byte) 20);
                    b33Var.k0(objP3);
                }
                fi3.a(hl3Var, null, yd5.C(ll5VarM, (h13) objP3), j, b33Var, 48, 0);
                b33Var = b33Var;
                b33Var.q(false);
            } else if (z2) {
                b33Var.b0(467574023);
                a(sg0.b0(pe0Var.a(il5Var, t.r0), 3.0f, 3.0f), b33Var, 0);
                b33Var.q(false);
            } else {
                b33Var.b0(467676850);
                b33Var.q(false);
            }
            wl1.v(b33Var, true, il5Var, 4.0f, b33Var);
            b(str2, rr5.h0(il5Var, 2.0f, 0.0f, 2), b33Var, 48);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(f, z, z2, z3, f13Var, f13Var2, i) { // from class: tp4
                public final /* synthetic */ float Y;
                public final /* synthetic */ boolean Z;
                public final /* synthetic */ boolean h0;
                public final /* synthetic */ boolean i0;
                public final /* synthetic */ f13 j0;
                public final /* synthetic */ f13 k0;

                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iT0 = o42.t0(1);
                    q42.f(this.X, this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, (lf1) obj2, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static final void g(List list, String str, String str2, String str3, h13 h13Var, h13 h13Var2, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-357257823);
        int i2 = i | (b33Var.g(list) ? 4 : 2) | (b33Var.g(str) ? 32 : 16) | (b33Var.g(str2) ? 256 : 128) | (b33Var.g(str3) ? 2048 : 1024) | (b33Var.i(h13Var2) ? 131072 : 65536);
        if (b33Var.S(i2 & 1, (599187 & i2) != 599186)) {
            w02.d(f13Var, false, false, false, 0.0f, 0.0f, false, rw.Y(1351130711, new x40(list, str, str2, str3, h13Var, h13Var2, (k76) b33Var.k(i89.a)), b33Var), b33Var, 12582966, 124);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new z80(list, str, str2, str3, h13Var, h13Var2, f13Var, i, (byte) 1);
        }
    }

    public static final void h(int i, float f, f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-816186932);
        int i3 = i2 | (b33Var2.e(i) ? 4 : 2) | (b33Var2.d(f) ? 32 : 16);
        byte b = 1;
        if (b33Var2.S(i3 & 1, (i3 & 147) != 146)) {
            k76 k76Var = (k76) b33Var2.k(i89.a);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = fo0.h(b33Var2);
            }
            aq5 aq5Var = (aq5) objP;
            String strI = un9.i(R.string.live_b57_members_all, b33Var2);
            il5 il5Var = il5.b;
            ll5 ll5VarO = l68.o(il5Var, f);
            boolean zG = b33Var2.g(strI);
            Object objP2 = b33Var2.P();
            if (zG || objP2 == zh0Var) {
                objP2 = new qn4(strI, f13Var, b);
                b33Var2.k0(objP2);
            }
            ll5 ll5VarA0 = eh9.a0(nw7.a(ll5VarO, (h13) objP2), aq5Var, null, false, null, null, null, f13Var, 508);
            ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var2, 48);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarA0);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z = b33Var2.T;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var2, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var2, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var2, ne1Var3, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var2, ne1Var4, ll5VarB);
            ll5 ll5VarM = l68.m(il5Var, 44.0f);
            b33Var = b33Var2;
            ll5 ll5VarC = w43.c(k02.N(ll5VarM, aq5Var, 0.0f, 0.9f, b33Var, 3126, 2), hk7.a, m43.Z, null, b33Var, 384, 124);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarC);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            String str = "+" + i;
            b89 b89VarA = b89.a(((dh9) b33Var.k(i89.b)).i, k76Var.e, 0L, ax2.k0, null, null, null, 0L, null, 3, 0L, null, 0, 16744442);
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                objP3 = new c30(hk8.h(10), hk8.h(15), hk8.g(0.5d));
                b33Var.k0(objP3);
            }
            k75.b(str, rr5.h0(il5Var, 4.0f, 0.0f, 2), b89VarA, 0, false, 1, 0, (c30) objP3, b33Var, 1769520, 408);
            wl1.v(b33Var, true, il5Var, 4.0f, b33Var);
            b(un9.i(R.string.live_b57_members_more, b33Var), rr5.h0(il5Var, 2.0f, 0.0f, 2), b33Var, 48);
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t93(i, f, f13Var, i2);
        }
    }

    public static final void i(gy6 gy6Var, NumberFormat numberFormat, lf1 lf1Var, int i) throws Resources.NotFoundException {
        hy6 hy6Var;
        int[] iArr;
        boolean z;
        int i2;
        String strI;
        String strH;
        boolean z2;
        String strI2;
        int[] iArr2 = oz.s;
        gy6Var.getClass();
        int i3 = gy6Var.b;
        int i4 = gy6Var.a;
        numberFormat.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-147181725);
        int i5 = (b33Var.g(gy6Var) ? 4 : 2) | i | (b33Var.i(numberFormat) ? 32 : 16);
        if (b33Var.S(i5 & 1, (i5 & 19) != 18)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            boolean zE = b33Var.e(i4) | b33Var.e(i3);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zE || objP == zh0Var) {
                int[] iArr3 = oz.r;
                if (i4 < 0) {
                    i4 = 0;
                }
                int i6 = i3 > i4 ? i3 : 0;
                if (i4 == 0) {
                    hy6Var = new hy6(0, false, 0, null, 0.0f, 0, i6, i6 > 0 ? iy6.h0 : iy6.Z);
                } else {
                    int i7 = 0;
                    for (int i8 = 0; i8 < 10; i8++) {
                        if (i4 >= iArr3[i8]) {
                            i7 = i8;
                        }
                    }
                    int i9 = i7 + 1;
                    Integer numValueOf = i9 < 10 ? Integer.valueOf(i9) : null;
                    if (numValueOf != null) {
                        int iIntValue = numValueOf.intValue();
                        int i10 = iArr3[i7];
                        int i11 = iArr3[iIntValue];
                        hy6Var = new hy6(i4, true, i7, numValueOf, v62.A((i4 - i10) / (i11 - i10 >= 1 ? r11 : 1), 0.0f, 1.0f), i11 - i4, i6, iy6.X);
                    } else {
                        hy6Var = new hy6(i4, true, i7, null, 1.0f, 0, i6, iy6.Y);
                    }
                }
                objP = hy6Var;
                b33Var.k0(objP);
            }
            hy6 hy6Var2 = (hy6) objP;
            boolean z3 = hy6Var2.b;
            int i12 = hy6Var2.a;
            int i13 = hy6Var2.g;
            int i14 = hy6Var2.c;
            long j = k76Var.t;
            long j2 = k76Var.g;
            boolean z4 = k76Var.n;
            boolean zH = b33Var.h(z3) | b33Var.e(i14) | b33Var.f(j) | b33Var.h(z4) | b33Var.f(j2);
            Object objP2 = b33Var.P();
            if (zH || objP2 == zh0Var) {
                if (z3) {
                    int iV0 = k75.v0(((fr2) lr2.a.get(i14)).b);
                    int iV02 = k75.v0(k76Var.t);
                    double dC0 = o42.c0(iV0);
                    iArr = iArr2;
                    z = z3;
                    double dC02 = o42.c0(iV02);
                    double dMax = (Math.max(dC0, dC02) + 0.05d) / (Math.min(dC0, dC02) + 0.05d);
                    double d = 3.0d;
                    if (dMax < 3.0d) {
                        int i15 = z4 ? -1 : -16777216;
                        float f = 0.05f;
                        while (true) {
                            if (f >= 1.0f) {
                                i2 = i12;
                                iV0 = i15;
                                break;
                            }
                            double d2 = d;
                            int I = (o42.I(iV0, i15, f, 8) << 8) | (o42.I(iV0, i15, f, 16) << 16) | (-16777216) | o42.I(iV0, i15, f, 0);
                            float f2 = f;
                            double dC03 = o42.c0(I);
                            i2 = i12;
                            double dC04 = o42.c0(iV02);
                            if ((Math.max(dC03, dC04) + 0.05d) / (Math.min(dC03, dC04) + 0.05d) >= d2) {
                                iV0 = I;
                                break;
                            } else {
                                f = f2 + 0.05f;
                                d = d2;
                                i12 = i2;
                            }
                        }
                    } else {
                        i2 = i12;
                    }
                    j2 = iV0 << 32;
                } else {
                    iArr = iArr2;
                    z = z3;
                    i2 = i12;
                }
                objP2 = new p81(j2);
                b33Var.k0(objP2);
            } else {
                iArr = iArr2;
                z = z3;
                i2 = i12;
            }
            long j3 = ((p81) objP2).a;
            String strI3 = un9.i(R.string.profile_b57_streak, b33Var);
            if (z) {
                b33Var.b0(292298923);
                strI = un9.i(iArr[i14], b33Var);
                b33Var.q(false);
            } else {
                b33Var.b0(471376538);
                b33Var.q(false);
                strI = null;
            }
            if (i13 > 0) {
                b33Var.b0(292301991);
                long j4 = i13;
                int iC = (int) v62.C(j4, 0L, 2147483647L);
                String str = numberFormat.format(j4);
                str.getClass();
                strH = un9.h(R.plurals.profile_streak_best, iC, new Object[]{str}, b33Var);
                b33Var.q(false);
            } else {
                b33Var.b0(471560058);
                b33Var.q(false);
                strH = null;
            }
            String strQ0 = i81.Q0(rt.J0(new String[]{strI, strH}), " · ", null, null, null, 62);
            if (strQ0.length() == 0) {
                strQ0 = null;
            }
            int i16 = i2;
            String str2 = z ? numberFormat.format(i16) : null;
            if (z) {
                b33Var.b0(292312549);
                strI2 = ((Resources) b33Var.k(ch.c)).getQuantityString(R.plurals.profile_b57_unit_days, i16);
                z2 = false;
            } else {
                z2 = false;
                b33Var.b0(292314818);
                strI2 = un9.i(iArr[0], b33Var);
            }
            b33Var.q(z2);
            y32.f(strI3, strQ0, i81.Q0(rt.J0(new String[]{strI3, i81.Q0(rt.J0(new String[]{str2, strI2}), " ", null, null, null, 62), strI, strH}), ", ", null, null, null, 62), rw.Y(-994604688, new kh(j3, str2, strI2), b33Var), b33Var, 3072);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kl6(gy6Var, numberFormat, i, (byte) 11);
        }
    }

    public static final void j(tq5 tq5Var, Object obj, Object obj2) {
        int iF = tq5Var.f(obj);
        boolean z = iF < 0;
        Object obj3 = z ? null : tq5Var.c[iF];
        if (obj3 != null) {
            if (obj3 instanceof uq5) {
                ((uq5) obj3).a(obj2);
            } else if (obj3 != obj2) {
                uq5 uq5Var = new uq5();
                uq5Var.a(obj3);
                uq5Var.a(obj2);
                obj2 = uq5Var;
            }
            obj2 = obj3;
        }
        if (!z) {
            tq5Var.c[iF] = obj2;
            return;
        }
        int i = ~iF;
        tq5Var.b[i] = obj;
        tq5Var.c[i] = obj2;
    }

    public static final Drawable k(ti3 ti3Var, Resources resources) {
        return ti3Var instanceof t92 ? ((t92) ti3Var).a : ti3Var instanceof jc0 ? new BitmapDrawable(resources, ((jc0) ti3Var).a) : new xj3(ti3Var);
    }

    public static final ti3 l(Drawable drawable) {
        return drawable instanceof BitmapDrawable ? new jc0(((BitmapDrawable) drawable).getBitmap()) : new t92(drawable);
    }

    public static final int m(int i, dr5 dr5Var) {
        int i2 = dr5Var.Z - 1;
        int i3 = 0;
        while (i3 < i2) {
            int i4 = ((i2 - i3) / 2) + i3;
            Object[] objArr = dr5Var.X;
            int i5 = ((ht3) objArr[i4]).a;
            if (i5 != i) {
                if (i5 < i) {
                    i3 = i4 + 1;
                    if (i < ((ht3) objArr[i3]).a) {
                    }
                } else {
                    i2 = i4 - 1;
                }
            }
            return i4;
        }
        return i3;
    }

    public static final int n(long[] jArr, long j) {
        int length = jArr.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            long j2 = jArr[i2];
            if (j > j2) {
                i = i2 + 1;
            } else {
                if (j >= j2) {
                    return i2;
                }
                length = i2 - 1;
            }
        }
        return -(i + 1);
    }

    public static e57 o(Context context, Bundle bundle) {
        boolean z = bundle.getBoolean("androidx.camera.core.quirks.DEFAULT_QUIRK_ENABLED", true);
        String[] strArrJ = J(context, bundle, "androidx.camera.core.quirks.FORCE_ENABLED");
        String[] strArrJ2 = J(context, bundle, "androidx.camera.core.quirks.FORCE_DISABLED");
        o32.z("QuirkSettingsLoader", "Loaded quirk settings from metadata:");
        o32.z("QuirkSettingsLoader", "  KEY_DEFAULT_QUIRK_ENABLED = " + z);
        o32.z("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_ENABLED = " + Arrays.toString(strArrJ));
        o32.z("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_DISABLED = " + Arrays.toString(strArrJ2));
        return new e57(z, new HashSet(V(strArrJ)), new HashSet(V(strArrJ2)));
    }

    public static final int p(long j, long j2) {
        boolean zF = F(j);
        if (zF != F(j2)) {
            return zF ? -1 : 1;
        }
        return (Math.min(x(j), x(j2)) >= 0.0f && E(j) != E(j2)) ? E(j) ? -1 : 1 : (int) Math.signum(x(j) - x(j2));
    }

    public static tq5 q() {
        long[] jArr = jp7.a;
        return new tq5();
    }

    public static aj7 s(String str) {
        str.getClass();
        HashSet hashSet = new HashSet();
        int length = str.length();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = str.charAt(i7);
            if ((12352 <= cCharAt && cCharAt < 12544) || (12784 <= cCharAt && cCharAt < 12800)) {
                i++;
            } else if ((19968 <= cCharAt && cCharAt < 40960) || ((13312 <= cCharAt && cCharAt < 19904) || (63744 <= cCharAt && cCharAt < 64256))) {
                i2++;
            } else if ((44032 <= cCharAt && cCharAt < 55204) || ((4352 <= cCharAt && cCharAt < 4608) || (12592 <= cCharAt && cCharAt < 12688))) {
                i3++;
            } else if (2304 <= cCharAt && cCharAt < 2432) {
                i4++;
            } else if (2560 <= cCharAt && cCharAt < 2688) {
                i5++;
            } else if (1024 <= cCharAt && cCharAt < 1280 && Character.isLetter(cCharAt)) {
                hashSet.add(Character.valueOf(Character.toLowerCase(cCharAt)));
                i6++;
            }
        }
        int i8 = i + i2;
        if (i8 > 0 && (i2 <= 0 || i >= i8 * 0.1f)) {
            return aj7.Y;
        }
        if (i3 > 0) {
            return aj7.Z;
        }
        if (i8 > 0) {
            return aj7.h0;
        }
        if (i4 > 0) {
            return aj7.i0;
        }
        if (i5 > 0) {
            return aj7.j0;
        }
        if (i6 <= 0) {
            return null;
        }
        if (i6 == 1 && ((Character) i81.h1(hashSet)).charValue() == 1077) {
            return null;
        }
        for (aj7 aj7Var : er1.a) {
            if (!hashSet.isEmpty()) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Character ch = (Character) it.next();
                    ch.getClass();
                    if (!((Set) q65.h0(aj7Var, er1.b)).contains(ch)) {
                        break;
                    }
                }
            }
            return aj7Var;
        }
        return aj7.l0;
    }

    public static final xb9 t(Context context) {
        TypedArray typedArray;
        long jZ;
        Resources.Theme theme = context.getTheme();
        if (theme == null) {
            theme = context.getResources().newTheme();
        }
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(R.style.mc3_palette, j57.a);
        try {
            long color = typedArrayObtainStyledAttributes.getColor(28, 0) << 32;
            typedArrayObtainStyledAttributes.getColor(38, 0);
            typedArrayObtainStyledAttributes.getColor(37, 0);
            long color2 = typedArrayObtainStyledAttributes.getColor(36, 0) << 32;
            long color3 = typedArrayObtainStyledAttributes.getColor(35, 0) << 32;
            typedArrayObtainStyledAttributes.getColor(34, 0);
            typedArrayObtainStyledAttributes.getColor(33, 0);
            typedArrayObtainStyledAttributes.getColor(32, 0);
            long color4 = typedArrayObtainStyledAttributes.getColor(31, 0) << 32;
            long color5 = typedArrayObtainStyledAttributes.getColor(30, 0) << 32;
            long color6 = typedArrayObtainStyledAttributes.getColor(29, 0) << 32;
            long color7 = typedArrayObtainStyledAttributes.getColor(27, 0) << 32;
            typedArrayObtainStyledAttributes.getColor(26, 0);
            long color8 = typedArrayObtainStyledAttributes.getColor(41, 0) << 32;
            typedArrayObtainStyledAttributes.getColor(51, 0);
            typedArrayObtainStyledAttributes.getColor(50, 0);
            long color9 = typedArrayObtainStyledAttributes.getColor(49, 0) << 32;
            long color10 = typedArrayObtainStyledAttributes.getColor(48, 0) << 32;
            typedArrayObtainStyledAttributes.getColor(47, 0);
            typedArrayObtainStyledAttributes.getColor(46, 0);
            typedArrayObtainStyledAttributes.getColor(45, 0);
            long color11 = typedArrayObtainStyledAttributes.getColor(44, 0) << 32;
            long color12 = typedArrayObtainStyledAttributes.getColor(43, 0) << 32;
            long color13 = typedArrayObtainStyledAttributes.getColor(42, 0) << 32;
            long color14 = typedArrayObtainStyledAttributes.getColor(40, 0) << 32;
            typedArrayObtainStyledAttributes.getColor(39, 0);
            long color15 = typedArrayObtainStyledAttributes.getColor(54, 0) << 32;
            typedArrayObtainStyledAttributes.getColor(64, 0);
            typedArrayObtainStyledAttributes.getColor(63, 0);
            long color16 = typedArrayObtainStyledAttributes.getColor(62, 0) << 32;
            long color17 = typedArrayObtainStyledAttributes.getColor(61, 0) << 32;
            typedArrayObtainStyledAttributes.getColor(60, 0);
            typedArrayObtainStyledAttributes.getColor(59, 0);
            typedArrayObtainStyledAttributes.getColor(58, 0);
            long color18 = typedArrayObtainStyledAttributes.getColor(57, 0) << 32;
            long color19 = typedArrayObtainStyledAttributes.getColor(56, 0) << 32;
            long color20 = typedArrayObtainStyledAttributes.getColor(55, 0) << 32;
            long color21 = typedArrayObtainStyledAttributes.getColor(53, 0) << 32;
            typedArrayObtainStyledAttributes.getColor(52, 0);
            typedArrayObtainStyledAttributes.getColor(2, 0);
            typedArrayObtainStyledAttributes.getColor(12, 0);
            Z(typedArrayObtainStyledAttributes.getColor(5, 0) << 32, 98.0f);
            Z(typedArrayObtainStyledAttributes.getColor(5, 0) << 32, 96.0f);
            typedArrayObtainStyledAttributes.getColor(11, 0);
            Z(typedArrayObtainStyledAttributes.getColor(5, 0) << 32, 94.0f);
            Z(typedArrayObtainStyledAttributes.getColor(5, 0) << 32, 92.0f);
            typedArrayObtainStyledAttributes.getColor(10, 0);
            Z(typedArrayObtainStyledAttributes.getColor(5, 0) << 32, 87.0f);
            typedArrayObtainStyledAttributes.getColor(9, 0);
            typedArrayObtainStyledAttributes.getColor(8, 0);
            typedArrayObtainStyledAttributes.getColor(7, 0);
            typedArrayObtainStyledAttributes.getColor(6, 0);
            typedArrayObtainStyledAttributes.getColor(5, 0);
            typedArrayObtainStyledAttributes.getColor(4, 0);
            Z(typedArrayObtainStyledAttributes.getColor(5, 0) << 32, 24.0f);
            Z(typedArrayObtainStyledAttributes.getColor(5, 0) << 32, 22.0f);
            typedArrayObtainStyledAttributes.getColor(3, 0);
            Z(typedArrayObtainStyledAttributes.getColor(5, 0) << 32, 17.0f);
            Z(typedArrayObtainStyledAttributes.getColor(5, 0) << 32, 12.0f);
            typedArrayObtainStyledAttributes.getColor(1, 0);
            Z(typedArrayObtainStyledAttributes.getColor(5, 0) << 32, 6.0f);
            Z(typedArrayObtainStyledAttributes.getColor(5, 0) << 32, 4.0f);
            typedArrayObtainStyledAttributes.getColor(0, 0);
            long color22 = typedArrayObtainStyledAttributes.getColor(15, 0) << 32;
            typedArrayObtainStyledAttributes.getColor(25, 0);
            long jZ2 = Z(typedArrayObtainStyledAttributes.getColor(18, 0) << 32, 98.0f);
            long jZ3 = Z(typedArrayObtainStyledAttributes.getColor(18, 0) << 32, 96.0f);
            long color23 = typedArrayObtainStyledAttributes.getColor(24, 0) << 32;
            long jZ4 = Z(typedArrayObtainStyledAttributes.getColor(18, 0) << 32, 94.0f);
            long jZ5 = Z(typedArrayObtainStyledAttributes.getColor(18, 0) << 32, 92.0f);
            long color24 = typedArrayObtainStyledAttributes.getColor(23, 0) << 32;
            long jZ6 = Z(typedArrayObtainStyledAttributes.getColor(18, 0) << 32, 87.0f);
            long color25 = typedArrayObtainStyledAttributes.getColor(22, 0) << 32;
            typedArrayObtainStyledAttributes.getColor(21, 0);
            long color26 = typedArrayObtainStyledAttributes.getColor(20, 0) << 32;
            long color27 = typedArrayObtainStyledAttributes.getColor(19, 0) << 32;
            typedArrayObtainStyledAttributes.getColor(18, 0);
            long color28 = typedArrayObtainStyledAttributes.getColor(17, 0) << 32;
            typedArray = typedArrayObtainStyledAttributes;
            try {
                jZ = Z(typedArrayObtainStyledAttributes.getColor(18, 0) << 32, 24.0f);
            } catch (Throwable th) {
                th = th;
            }
            try {
                long jZ7 = Z(typedArray.getColor(18, 0) << 32, 22.0f);
                long color29 = typedArray.getColor(16, 0) << 32;
                long jZ8 = Z(typedArray.getColor(18, 0) << 32, 17.0f);
                long jZ9 = Z(typedArray.getColor(18, 0) << 32, 12.0f);
                long color30 = typedArray.getColor(14, 0) << 32;
                long jZ10 = Z(typedArray.getColor(18, 0) << 32, 6.0f);
                long jZ11 = Z(typedArray.getColor(18, 0) << 32, 4.0f);
                long color31 = typedArray.getColor(13, 0) << 32;
                typedArray = typedArray;
                xb9 xb9Var = new xb9(color22, jZ2, jZ3, color23, jZ4, jZ5, color24, jZ6, color25, color26, color27, color28, jZ, jZ7, color29, jZ8, jZ9, color30, jZ10, jZ11, color31, color, color2, color3, color4, color5, color6, color7, color8, color9, color10, color11, color12, color13, color14, color15, color16, color17, color18, color19, color20, color21);
                typedArray.recycle();
                return xb9Var;
            } catch (Throwable th2) {
                th = th2;
                typedArray = typedArray;
                typedArray.recycle();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            typedArray = typedArrayObtainStyledAttributes;
        }
    }

    public static final boolean u(long j, long j2) {
        return j == j2;
    }

    public static final bm1 v(Executor executor) {
        return new nj2(executor);
    }

    public static final float x(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final hl3 y() {
        hl3 hl3Var = Y;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.GraphicEq", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(8.0f, 18.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.h(9.0f, 7.0f);
        w86VarD.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.l(-1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.n(10.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.c();
        w86VarD.j(12.0f, 22.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.h(13.0f, 3.0f);
        w86VarD.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.l(-1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.n(18.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.c();
        w86VarD.j(4.0f, 14.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.n(-2.0f);
        w86VarD.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.l(-1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.n(2.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.c();
        w86VarD.j(16.0f, 18.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.h(17.0f, 7.0f);
        w86VarD.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.l(-1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.n(10.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.c();
        w86VarD.j(19.0f, 11.0f);
        w86VarD.n(2.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.l(1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.n(-2.0f);
        w86VarD.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.l(-1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        Y = hl3VarD;
        return hl3VarD;
    }

    public static int z(int i, byte[] bArr) {
        byte b = bArr[0];
        if ((b & 128) != 0) {
            return (i << ((b >> 3) & 3)) / 400;
        }
        if ((b & 96) == 96) {
            return (b & 8) != 0 ? i / 50 : i / 100;
        }
        int i2 = (b >> 3) & 3;
        return i2 == 3 ? (i * 60) / 1000 : (i << i2) / 100;
    }

    public boolean r(ww6 ww6Var) {
        return false;
    }

    public Object w() {
        throw new IllegalStateException("");
    }
}
