package defpackage;

import android.app.Application;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Trace;
import android.util.Size;
import android.view.Surface;
import java.io.IOException;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class jm8 implements py5, hr8, a95, y36, yl1 {
    public static jm8 Y;
    public final /* synthetic */ byte X;

    public jm8(x6 x6Var) {
        this.X = (byte) 11;
    }

    public static rs8 b(qs8 qs8Var, os8 os8Var, bp8 bp8Var) {
        qs8Var.getClass();
        os8Var.getClass();
        bp8Var.getClass();
        return new rs8(qs8Var, os8Var, bp8Var);
    }

    public static MediaCodec g(w30 w30Var) throws IOException {
        String str = ((f95) w30Var.a).a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return mediaCodecCreateByCodecName;
    }

    public static sm9 h(jl9 jl9Var) {
        jl9Var.getClass();
        return jl9Var instanceof lv6 ? sm9.Z : jl9Var instanceof tj3 ? sm9.h0 : jl9Var instanceof aj3 ? sm9.i0 : jp8.m(jl9Var) ? sm9.j0 : jl9Var instanceof eo8 ? sm9.k0 : sm9.l0;
    }

    public static ye9 j(String str) {
        Object next;
        dg2 dg2Var = ye9.p0;
        dg2Var.getClass();
        u1 u1Var = new u1(dg2Var, (byte) 0);
        while (true) {
            if (!u1Var.hasNext()) {
                next = null;
                break;
            }
            next = u1Var.next();
            if (((ye9) next).X.equals(str)) {
                break;
            }
        }
        ye9 ye9Var = (ye9) next;
        return ye9Var == null ? ye9.k0 : ye9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static rs8 l(int i, Size size, e40 e40Var, int i2, ps8 ps8Var, bp8 bp8Var) {
        LinkedHashMap linkedHashMap = e40Var.f;
        size.getClass();
        ps8Var.getClass();
        bp8Var.getClass();
        qs8 qs8Var = (qs8) rs8.h.get(Integer.valueOf(i));
        if (qs8Var == null) {
            qs8Var = qs8.X;
        }
        os8 os8Var = os8.u0;
        Size size2 = p68.a;
        int height = size.getHeight() * size.getWidth();
        if (i2 == 1) {
            if (height <= p68.a((Size) e40Var.b.get(Integer.valueOf(i)))) {
                os8Var = os8.i0;
            } else if (height <= p68.a((Size) e40Var.d.get(Integer.valueOf(i)))) {
                os8Var = os8.m0;
            }
        } else if (ps8Var == ps8.X) {
            Size size3 = (Size) linkedHashMap.get(Integer.valueOf(i));
            os8[] os8VarArr = rs8.f;
            int length = os8VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                os8 os8Var2 = os8VarArr[i3];
                if (size.equals(os8Var2.Y)) {
                    os8Var = os8Var2;
                    break;
                }
                i3++;
            }
            if (os8Var == os8.u0 && size.equals(size3)) {
                os8Var = os8.q0;
            }
        } else {
            Size size4 = e40Var.a;
            if (height <= size4.getHeight() * size4.getWidth()) {
                os8Var = os8.Z;
            } else {
                Size size5 = e40Var.c;
                if (height <= size5.getHeight() * size5.getWidth()) {
                    os8Var = os8.j0;
                } else {
                    Size size6 = e40Var.e;
                    if (height <= size6.getHeight() * size6.getWidth()) {
                        os8Var = os8.p0;
                    } else {
                        Size size7 = (Size) linkedHashMap.get(Integer.valueOf(i));
                        Size size8 = (Size) e40Var.i.get(Integer.valueOf(i));
                        if (size7 != null) {
                            if (height <= size7.getHeight() * size7.getWidth()) {
                                if (i2 != 2) {
                                    os8Var = os8.q0;
                                } else if (size8 != null) {
                                    if (height <= size8.getHeight() * size8.getWidth()) {
                                        os8Var = os8.t0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return b(qs8Var, os8Var, bp8Var);
    }

    @Override // defpackage.hr8
    public int J(jx2 jx2Var) {
        return 1;
    }

    @Override // defpackage.py5
    public long a(en2 en2Var) {
        return -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    @Override // defpackage.a95
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b95 d(w30 w30Var) throws Throwable {
        MediaCodec mediaCodecG = null;
        try {
            mediaCodecG = g(w30Var);
            Trace.beginSection("configureCodec");
            Surface surface = (Surface) w30Var.d;
            mediaCodecG.configure((MediaFormat) w30Var.b, surface, (MediaCrypto) w30Var.e, (surface == null && ((f95) w30Var.a).i && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodecG.start();
            Trace.endSection();
            return new ya4(mediaCodecG, (ka4) w30Var.f);
        } catch (IOException e) {
            e = e;
            if (mediaCodecG != null) {
                mediaCodecG.release();
            }
            throw e;
        } catch (RuntimeException e2) {
            e = e2;
            if (mediaCodecG != null) {
            }
            throw e;
        }
    }

    @Override // defpackage.py5
    public ht7 e() {
        return new h70(-9223372036854775807L);
    }

    public boolean i(CharSequence charSequence) {
        return false;
    }

    @Override // defpackage.hr8
    public boolean k(jx2 jx2Var) {
        return false;
    }

    public String toString() {
        switch (this.X) {
            case 2:
                return "ReusedSlotId";
            case 22:
                int iHashCode = hashCode();
                y76.q(16);
                String string = Integer.toString(iHashCode, 16);
                string.getClass();
                return u06.o("CreationExtras.Key@", string, "<", dd7.a(Application.class).c(), ">");
            case 23:
                int iHashCode2 = hashCode();
                y76.q(16);
                String string2 = Integer.toString(iHashCode2, 16);
                string2.getClass();
                return u06.o("CreationExtras.Key@", string2, "<", dd7.a(String.class).c(), ">");
            default:
                return super.toString();
        }
    }

    @Override // defpackage.hr8
    public jr8 w(jx2 jx2Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    public /* synthetic */ jm8(byte b) {
        this.X = b;
    }

    @Override // defpackage.py5
    public void f(long j) {
    }
}
