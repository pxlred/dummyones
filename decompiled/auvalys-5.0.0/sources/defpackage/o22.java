package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class o22 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ o22(byte b) {
        this.X = b;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        rm7 rm7VarZ0;
        byte b = this.X;
        byte b2 = 7;
        byte b3 = 2;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                ((String) obj).getClass();
                return Boolean.FALSE;
            case 1:
                return Boolean.valueOf(o42.J(obj));
            case 2:
                w86 w86Var = (w86) obj;
                w86Var.getClass();
                w86Var.j(234.0f, 210.0f);
                ArrayList arrayList = w86Var.a;
                arrayList.add(new e96(232.0f, 254.0f, 196.0f, 276.0f));
                w86Var.j(338.0f, 210.0f);
                arrayList.add(new e96(336.0f, 254.0f, 300.0f, 276.0f));
                return dj9Var;
            case 3:
                w86 w86Var2 = (w86) obj;
                um2.w(w86Var2, 176.0f, 192.0f, 144.0f);
                w86Var2.b(48.0f, 48.0f, false, false, -48.0f, 48.0f);
                w86Var2.m(400.0f);
                w86Var2.b(48.0f, 48.0f, false, false, 48.0f, 48.0f);
                w86Var2.f(368.0f);
                w86Var2.b(48.0f, 48.0f, false, false, 48.0f, -48.0f);
                w86Var2.m(240.0f);
                w86Var2.b(48.0f, 48.0f, false, false, -48.0f, -48.0f);
                w86Var2.f(336.0f);
                w86Var2.j(256.0f, 64.0f);
                w86Var2.m(320.0f);
                w86Var2.j(176.0f, 144.0f);
                w86Var2.h(256.0f, 64.0f);
                w86Var2.h(336.0f, 144.0f);
                return dj9Var;
            case 4:
                gl3 gl3Var = (gl3) obj;
                gl3Var.getClass();
                sw8 sw8Var = z42.a;
                nb8 nb8Var = new nb8(-72057594037927936L);
                w86 w86Var3 = new w86();
                z42.a(w86Var3);
                gl3.c(gl3Var, w86Var3.a, 0, null, nb8Var, 40.0f, 1, 1, 4.0f, 14336);
                z42.b(gl3Var, new o22(b2));
                z42.d(gl3Var, new o22(b3));
                return dj9Var;
            case 5:
                w86 w86Var4 = (w86) obj;
                w86Var4.getClass();
                float[] fArr = {128.0f, 256.0f, 384.0f};
                for (int i = 0; i < 3; i++) {
                    float f = fArr[i];
                    w86Var4.j(176.0f, f);
                    w86Var4.h(448.0f, f);
                }
                return dj9Var;
            case 6:
                w86 w86Var5 = (w86) obj;
                w86Var5.getClass();
                float[] fArr2 = {128.0f, 256.0f, 384.0f};
                int i2 = 0;
                for (int i3 = 3; i2 < i3; i3 = 3) {
                    w86Var5.j(126.0f, fArr2[i2]);
                    w86Var5.b(30.0f, 30.0f, true, true, -60.0f, 0.0f);
                    w86Var5.b(30.0f, 30.0f, true, true, 60.0f, 0.0f);
                    w86Var5.c();
                    i2++;
                }
                return dj9Var;
            case 7:
                w86 w86Var6 = (w86) obj;
                w86Var6.getClass();
                float[] fArr3 = {208.0f, 312.0f};
                for (int i4 = 0; i4 < 2; i4++) {
                    w86Var6.j(fArr3[i4] + 26.0f, 204.0f);
                    w86Var6.b(26.0f, 26.0f, true, true, -52.0f, 0.0f);
                    w86Var6.b(26.0f, 26.0f, true, true, 52.0f, 0.0f);
                    w86Var6.c();
                }
                return dj9Var;
            case 8:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("SELECT * FROM download ORDER BY createdAt DESC");
                try {
                    int iD = d6.D(rm7VarZ0, "songId");
                    int iD2 = d6.D(rm7VarZ0, "state");
                    int iD3 = d6.D(rm7VarZ0, "bytes");
                    int iD4 = d6.D(rm7VarZ0, "totalBytes");
                    int iD5 = d6.D(rm7VarZ0, "itag");
                    int iD6 = d6.D(rm7VarZ0, "createdAt");
                    int iD7 = d6.D(rm7VarZ0, "error");
                    int iD8 = d6.D(rm7VarZ0, "doneAt");
                    int iD9 = d6.D(rm7VarZ0, "filePath");
                    int iD10 = d6.D(rm7VarZ0, "mimeType");
                    ArrayList arrayList2 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList2.add(new m62(rm7VarZ0.X(iD), rm7VarZ0.X(iD2), rm7VarZ0.getLong(iD3), rm7VarZ0.getLong(iD4), rm7VarZ0.isNull(iD5) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD5)), rm7VarZ0.getLong(iD6), rm7VarZ0.isNull(iD7) ? null : rm7VarZ0.X(iD7), rm7VarZ0.isNull(iD8) ? null : Long.valueOf(rm7VarZ0.getLong(iD8)), rm7VarZ0.isNull(iD9) ? null : rm7VarZ0.X(iD9), rm7VarZ0.isNull(iD10) ? null : rm7VarZ0.X(iD10)));
                    }
                    return arrayList2;
                } finally {
                }
            case 9:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                rm7VarZ0 = pm7Var2.z0("SELECT * FROM cached_song");
                try {
                    int iD11 = d6.D(rm7VarZ0, "songId");
                    int iD12 = d6.D(rm7VarZ0, "cachedAt");
                    int iD13 = d6.D(rm7VarZ0, "bytes");
                    ArrayList arrayList3 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList3.add(new ej0(rm7VarZ0.getLong(iD12), rm7VarZ0.getLong(iD13), rm7VarZ0.X(iD11)));
                    }
                    return arrayList3;
                } finally {
                }
            case DictionaryEntry.BASE_FORM /* 10 */:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                rm7VarZ0 = pm7Var3.z0("SELECT * FROM cached_song");
                try {
                    int iD14 = d6.D(rm7VarZ0, "songId");
                    int iD15 = d6.D(rm7VarZ0, "cachedAt");
                    int iD16 = d6.D(rm7VarZ0, "bytes");
                    ArrayList arrayList4 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList4.add(new ej0(rm7VarZ0.getLong(iD15), rm7VarZ0.getLong(iD16), rm7VarZ0.X(iD14)));
                    }
                    return arrayList4;
                } finally {
                }
            case DictionaryEntry.READING /* 11 */:
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                try {
                    pm7Var4.z0("DELETE FROM cached_song").u0();
                    return dj9Var;
                } finally {
                }
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                pm7 pm7Var5 = (pm7) obj;
                pm7Var5.getClass();
                rm7VarZ0 = pm7Var5.z0("SELECT * FROM download WHERE state IN ('QUEUED', 'RUNNING') ORDER BY createdAt");
                try {
                    int iD17 = d6.D(rm7VarZ0, "songId");
                    int iD18 = d6.D(rm7VarZ0, "state");
                    int iD19 = d6.D(rm7VarZ0, "bytes");
                    int iD20 = d6.D(rm7VarZ0, "totalBytes");
                    int iD21 = d6.D(rm7VarZ0, "itag");
                    int iD22 = d6.D(rm7VarZ0, "createdAt");
                    int iD23 = d6.D(rm7VarZ0, "error");
                    int iD24 = d6.D(rm7VarZ0, "doneAt");
                    int iD25 = d6.D(rm7VarZ0, "filePath");
                    int iD26 = d6.D(rm7VarZ0, "mimeType");
                    ArrayList arrayList5 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList5.add(new m62(rm7VarZ0.X(iD17), rm7VarZ0.X(iD18), rm7VarZ0.getLong(iD19), rm7VarZ0.getLong(iD20), rm7VarZ0.isNull(iD21) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD21)), rm7VarZ0.getLong(iD22), rm7VarZ0.isNull(iD23) ? null : rm7VarZ0.X(iD23), rm7VarZ0.isNull(iD24) ? null : Long.valueOf(rm7VarZ0.getLong(iD24)), rm7VarZ0.isNull(iD25) ? null : rm7VarZ0.X(iD25), rm7VarZ0.isNull(iD26) ? null : rm7VarZ0.X(iD26)));
                    }
                    return arrayList5;
                } finally {
                }
            case 13:
                pm7 pm7Var6 = (pm7) obj;
                pm7Var6.getClass();
                rm7VarZ0 = pm7Var6.z0("SELECT * FROM download");
                try {
                    int iD27 = d6.D(rm7VarZ0, "songId");
                    int iD28 = d6.D(rm7VarZ0, "state");
                    int iD29 = d6.D(rm7VarZ0, "bytes");
                    int iD30 = d6.D(rm7VarZ0, "totalBytes");
                    int iD31 = d6.D(rm7VarZ0, "itag");
                    int iD32 = d6.D(rm7VarZ0, "createdAt");
                    int iD33 = d6.D(rm7VarZ0, "error");
                    int iD34 = d6.D(rm7VarZ0, "doneAt");
                    int iD35 = d6.D(rm7VarZ0, "filePath");
                    int iD36 = d6.D(rm7VarZ0, "mimeType");
                    ArrayList arrayList6 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList6.add(new m62(rm7VarZ0.X(iD27), rm7VarZ0.X(iD28), rm7VarZ0.getLong(iD29), rm7VarZ0.getLong(iD30), rm7VarZ0.isNull(iD31) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD31)), rm7VarZ0.getLong(iD32), rm7VarZ0.isNull(iD33) ? null : rm7VarZ0.X(iD33), rm7VarZ0.isNull(iD34) ? null : Long.valueOf(rm7VarZ0.getLong(iD34)), rm7VarZ0.isNull(iD35) ? null : rm7VarZ0.X(iD35), rm7VarZ0.isNull(iD36) ? null : rm7VarZ0.X(iD36)));
                    }
                    return arrayList6;
                } finally {
                }
            case 14:
                return dj9Var;
            case 15:
                return dj9Var;
            case 16:
                return dj9Var;
            case 17:
                return Boolean.TRUE;
            case 18:
                ((zb2) obj).getClass();
                return Double.valueOf(50.0d);
            case 19:
                fc2 fc2Var = (fc2) obj;
                fc2Var.getClass();
                return Integer.valueOf(fc2Var.b.ordinal());
            case 20:
                fc2 fc2Var2 = (fc2) obj;
                fc2Var2.getClass();
                return Integer.valueOf(fc2Var2.a);
            case 21:
                return dj9Var;
            case 22:
                return rw.f0(0.0f, 0.0f, null, 7);
            case 23:
                ((Integer) obj).getClass();
                return 0;
            case 24:
                return new ms3(0L);
            case 25:
                return (us3) obj;
            case 26:
                qd9 qd9Var = (qd9) obj;
                return new to(Float.intBitsToFloat((int) (qd9Var.a >> 32)), Float.intBitsToFloat((int) (qd9Var.a & 4294967295L)));
            case 27:
                to toVar = (to) obj;
                return new qd9(ut8.a(toVar.a, toVar.b));
            case 28:
                ((Integer) obj).getClass();
                return 0;
            default:
                return qf2.g;
        }
    }
}
