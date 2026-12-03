package defpackage;

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class t62 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ t62(int i, Object obj, byte b) {
        this.X = b;
        this.Y = i;
        this.Z = obj;
    }

    @Override // defpackage.f13
    public final Object a() {
        int iB0;
        byte b = this.X;
        int length = 0;
        float f = 0.0f;
        dj9 dj9Var = dj9.a;
        int i = this.Y;
        Object obj = this.Z;
        switch (b) {
            case 0:
                m44 m44Var = ap2.X;
                String str = v86.Y;
                File cacheDir = ((Context) obj).getCacheDir();
                cacheDir.getClass();
                File file = new File("image_cache");
                String path = file.getPath();
                path.getClass();
                char c = File.separatorChar;
                int iB02 = rp8.b0(path, c, 0, 4);
                if (iB02 == 0) {
                    if (path.length() <= 1 || path.charAt(1) != c || (iB0 = rp8.b0(path, c, 2, 4)) < 0) {
                        length = 1;
                    } else {
                        int iB03 = rp8.b0(path, c, iB0 + 1, 4);
                        length = iB03 >= 0 ? iB03 + 1 : path.length();
                    }
                } else if (iB02 > 0 && path.charAt(iB02 - 1) == ':') {
                    length = iB02 + 1;
                } else if (iB02 == -1 && rp8.W(path, ':')) {
                    length = path.length();
                }
                if (length <= 0) {
                    String string = cacheDir.toString();
                    string.getClass();
                    file = (string.length() == 0 || rp8.W(string, c)) ? new File(string + file) : new File(string + c + file);
                }
                v86 v86VarY = r24.y(file);
                long j = i * 1048576;
                if (j > 0) {
                    break;
                } else {
                    qi0.n("size must be > 0.");
                    break;
                }
                break;
            case 1:
                v05 v05Var = (v05) obj;
                if (v05Var.h) {
                    wk7 wk7Var = (wk7) v05Var.j.get(i);
                    boolean z = wk7Var.h;
                    int i2 = wk7Var.c;
                    boolean z2 = wk7Var.b;
                    if (z) {
                        break;
                    } else {
                        long jH = v05Var.c.a.h();
                        if (!z2) {
                            int[] iArr = ((l9) v05Var.V.getValue()).a;
                            int length2 = iArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= length2) {
                                    for (int i4 : wk7Var.d) {
                                        if (!v05Var.f.b(i4, jH)) {
                                        }
                                    }
                                } else if (iArr[i3] != i2) {
                                    i3++;
                                }
                            }
                            break;
                        }
                        if (v05Var.f() || !v05Var.i().isEmpty()) {
                            if (!z2 && v05Var.i().contains(Integer.valueOf(i2))) {
                                length = 1;
                            }
                            break;
                        } else {
                            int iAbs = Math.abs(i - v05Var.T.h());
                            if (iAbs > 5) {
                                iAbs = 5;
                            }
                            float fMax = Math.max(0.56f - (Math.max(iAbs, 1) * 0.09f), 0.18f);
                            if (1 <= iAbs && iAbs < 5) {
                                f = iAbs * 0.8f;
                            }
                            break;
                        }
                    }
                } else {
                    break;
                }
                break;
            case 2:
                ((zt5) obj).e(i);
                break;
            case 3:
                break;
            case 4:
                it6 it6Var = (it6) obj;
                it6Var.getClass();
                it6Var.i(new hg(i, (byte) 12));
                break;
            case 5:
                break;
            case 6:
                ((zq5) obj).setValue(Integer.valueOf(i));
                break;
            default:
                ((aj0) obj).c1(r62.c, Integer.valueOf(i));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ t62(Object obj, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = i;
    }
}
