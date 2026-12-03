package defpackage;

import android.opengl.GLES20;
import android.util.Log;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class df2 extends aa0 {
    public final pp2 h;
    public final boolean i;
    public final v13 j;
    public final c43 k;
    public final c43 l;
    public final c43 m;
    public final c43 n;
    public final c43 o;
    public final c43 p;
    public int q;
    public int r;
    public int s;
    public int t;
    public ef2 u;
    public ef2 v;
    public ef2 w;
    public ef2 x;

    public df2(pp2 pp2Var, boolean z, v13 v13Var) throws vq9 {
        super(z, 1);
        this.h = pp2Var;
        this.i = z;
        this.j = v13Var;
        this.q = 1;
        this.r = 1;
        this.s = 1;
        this.t = 1;
        try {
            this.k = l("\nprecision highp float;\nuniform sampler2D uTex;\nuniform vec2 uTexel;\nuniform float uNoise2;\nvarying vec2 vTexSamplingCoord;\nconst vec3 W = vec3(0.299, 0.587, 0.114);\nvoid main() {\n  vec4 c = texture2D(uTex, vTexSamplingCoord);\n  float y = dot(c.rgb, W);\n  float s = 0.0;\n  float s2 = 0.0;\n  for (int j = -2; j <= 2; j++) {\n    for (int i = -2; i <= 2; i++) {\n      float l = dot(texture2D(uTex, vTexSamplingCoord + vec2(float(i), float(j)) * uTexel).rgb, W);\n      s += l;\n      s2 += l * l;\n    }\n  }\n  float m = s / 25.0;\n  float v = max(s2 / 25.0 - m * m, 0.0);\n  float q = m + v / (v + uNoise2) * (y - m);\n  gl_FragColor = vec4(clamp(c.rgb + (q - y), 0.0, 1.0), 1.0);\n}\n");
            this.l = l("\nprecision highp float;\nuniform sampler2D uTex;\nuniform vec2 uSrcSize;\nuniform vec2 uDstSize;\nvarying vec2 vTexSamplingCoord;\nconst vec3 W = vec3(0.299, 0.587, 0.114);\nvoid main() {\n  vec2 block = floor(vTexSamplingCoord * uDstSize);\n  float s = 0.0;\n  for (int j = 0; j < 4; j++) {\n    for (int i = 0; i < 4; i++) {\n      vec2 p = block * 8.0 + vec2(float(i) * 2.0 + 1.0, float(j) * 2.0 + 1.0);\n      s += dot(texture2D(uTex, p / uSrcSize).rgb, W);\n    }\n  }\n  gl_FragColor = vec4(s / 16.0, 0.0, 0.0, 1.0);\n}\n");
            this.m = l("\nprecision highp float;\nuniform sampler2D uTex;\nuniform vec2 uStep;\nvarying vec2 vTexSamplingCoord;\nvoid main() {\n  float s = 0.0;\n  for (int k = -4; k <= 4; k++) {\n    s += (5.0 - abs(float(k))) * texture2D(uTex, vTexSamplingCoord + float(k) * uStep).r;\n  }\n  gl_FragColor = vec4(s / 25.0, 0.0, 0.0, 1.0);\n}\n");
            this.n = l("\nprecision highp float;\nuniform sampler2D uTex;\nuniform vec2 uSrcSize;\nvarying vec2 vTexSamplingCoord;\nvec4 cr(float t) {\n  float t2 = t * t;\n  float t3 = t2 * t;\n  return vec4((-t3 + 2.0 * t2 - t) * 0.5, (3.0 * t3 - 5.0 * t2 + 2.0) * 0.5, (-3.0 * t3 + 4.0 * t2 + t) * 0.5, (t3 - t2) * 0.5);\n}\nvec3 row(float y, float x0, vec4 wx) {\n  return wx.x * texture2D(uTex, vec2(x0 - 0.5, y) / uSrcSize).rgb\n       + wx.y * texture2D(uTex, vec2(x0 + 0.5, y) / uSrcSize).rgb\n       + wx.z * texture2D(uTex, vec2(x0 + 1.5, y) / uSrcSize).rgb\n       + wx.w * texture2D(uTex, vec2(x0 + 2.5, y) / uSrcSize).rgb;\n}\nvoid main() {\n  vec2 p = vTexSamplingCoord * uSrcSize - 0.5;\n  vec2 i = floor(p);\n  vec2 t = p - i;\n  vec4 wx = cr(t.x);\n  vec4 wy = cr(t.y);\n  vec3 c = wy.x * row(i.y - 0.5, i.x, wx)\n         + wy.y * row(i.y + 0.5, i.x, wx)\n         + wy.z * row(i.y + 1.5, i.x, wx)\n         + wy.w * row(i.y + 2.5, i.x, wx);\n  gl_FragColor = vec4(clamp(c, 0.0, 1.0), 1.0);\n}\n");
            this.o = l("\nprecision highp float;\nuniform sampler2D uTex;\nuniform sampler2D uWide;\nuniform vec2 uTexel;\nuniform float uAmount;\nuniform float uOver;\nuniform float uClarity;\nuniform float uFlatLow;\nuniform float uFlatHigh;\nvarying vec2 vTexSamplingCoord;\nconst vec3 W = vec3(0.299, 0.587, 0.114);\nfloat bw(int k) {\n  float a = abs(float(k));\n  return a < 0.5 ? 6.0 : (a < 1.5 ? 4.0 : 1.0);\n}\nvoid main() {\n  vec4 c = texture2D(uTex, vTexSamplingCoord);\n  float y = dot(c.rgb, W);\n  float blur = 0.0;\n  float mn = 1.0;\n  float mx = 0.0;\n  for (int j = -2; j <= 2; j++) {\n    for (int i = -2; i <= 2; i++) {\n      float l = dot(texture2D(uTex, vTexSamplingCoord + vec2(float(i), float(j)) * uTexel).rgb, W);\n      blur += bw(i) * bw(j) * l;\n      if (i >= -1 && i <= 1 && j >= -1 && j <= 1) {\n        mn = min(mn, l);\n        mx = max(mx, l);\n      }\n    }\n  }\n  blur /= 256.0;\n  float range = mx - mn;\n  float g = smoothstep(uFlatLow, uFlatHigh, range) * uAmount;\n  float s = clamp(y + g * (y - blur), mn - uOver * range, mx + uOver * range);\n  float t = y * 2.0 - 1.0;\n  s += uClarity * (y - texture2D(uWide, vTexSamplingCoord).r) * (1.0 - t * t);\n  gl_FragColor = vec4(clamp(c.rgb + (s - y), 0.0, 1.0), 1.0);\n}\n");
        } catch (Exception e) {
            Log.w("AuvalysPoster", "enhance shaders refused, frames stay plain", e);
            for (c43 c43Var : r55.Z(this.k, this.l, this.m, this.n, this.o)) {
                if (c43Var != null) {
                    try {
                        c43Var.c();
                    } catch (Throwable unused) {
                    }
                }
            }
            this.k = null;
            try {
                this.p = l("\nprecision mediump float;\nuniform sampler2D uTex;\nvarying vec2 vTexSamplingCoord;\nvoid main() { gl_FragColor = texture2D(uTex, vTexSamplingCoord); }\n");
            } catch (k43 e2) {
                throw new vq9(e2);
            }
        }
    }

    public static void k(c43 c43Var) {
        c43Var.b();
        GLES20.glDrawArrays(5, 0, 4);
    }

    public static c43 l(String str) {
        c43 c43Var = new c43("\nattribute vec4 aFramePosition;\nvarying vec2 vTexSamplingCoord;\nvoid main() {\n  gl_Position = aFramePosition;\n  vTexSamplingCoord = vec2(aFramePosition.x * 0.5 + 0.5, aFramePosition.y * 0.5 + 0.5);\n}\n", str);
        c43Var.d(k75.U());
        return c43Var;
    }

    @Override // defpackage.aa0, defpackage.g43
    public final void a() {
        super.a();
        for (ef2 ef2Var : r55.Z(this.u, this.v, this.w, this.x)) {
            if (ef2Var != null) {
                try {
                    GLES20.glDeleteFramebuffers(1, new int[]{ef2Var.d}, 0);
                    k75.r();
                } catch (Throwable unused) {
                }
                try {
                    k75.F(ef2Var.c);
                } catch (Throwable unused2) {
                }
            }
        }
        for (c43 c43Var : r55.Z(this.k, this.l, this.m, this.n, this.o, this.p)) {
            if (c43Var != null) {
                try {
                    c43Var.c();
                } catch (Throwable unused3) {
                }
            }
        }
    }

    @Override // defpackage.aa0
    public final d68 f(int i, int i2) {
        d68 d68Var;
        this.q = i;
        this.r = i2;
        if (this.k == null) {
            d68Var = new d68(i, i2);
        } else {
            d68Var = (d68) this.j.l(Integer.valueOf(i), Integer.valueOf(i2));
        }
        this.s = d68Var.a;
        this.t = d68Var.b;
        return d68Var;
    }

    @Override // defpackage.aa0
    public final void i(int i, long j) throws vq9 {
        pp2 pp2Var;
        float f;
        char c;
        pp2 pp2Var2 = this.h;
        try {
            int[] iArr = new int[1];
            GLES20.glGetIntegerv(36006, iArr, 0);
            c43 c43Var = this.k;
            if (c43Var == null) {
                c43 c43Var2 = this.p;
                c43Var2.getClass();
                c43Var2.i();
                c43Var2.h(i, 0, "uTex");
                c43Var2.b();
                GLES20.glDrawArrays(5, 0, 4);
                return;
            }
            ef2 ef2VarM = m(this.u, this.q, this.r);
            int i2 = ef2VarM.c;
            this.u = ef2VarM;
            k75.L(ef2VarM.d, ef2VarM.a, ef2VarM.b);
            c43Var.i();
            c43Var.h(i, 0, "uTex");
            c43Var.f("uTexel", new float[]{1.0f / this.q, 1.0f / this.r});
            float f2 = pp2Var2.b;
            float f3 = pp2Var2.e;
            float f4 = f2 / 255.0f;
            c43Var.e("uNoise2", f4 * f4);
            k(c43Var);
            int iMax = Math.max(1, (this.q + 7) / 8);
            int iMax2 = Math.max(1, (this.r + 7) / 8);
            ef2 ef2VarM2 = m(this.w, iMax, iMax2);
            int i3 = ef2VarM2.b;
            int i4 = ef2VarM2.a;
            int i5 = ef2VarM2.d;
            int i6 = ef2VarM2.c;
            this.w = ef2VarM2;
            ef2 ef2VarM3 = m(this.x, iMax, iMax2);
            this.x = ef2VarM3;
            if (f3 > 0.0f) {
                k75.L(i5, i4, i3);
                f = f3;
                c43 c43Var3 = this.l;
                c43Var3.getClass();
                c43Var3.i();
                pp2Var = pp2Var2;
                c43Var3.h(i, 0, "uTex");
                c43Var3.f("uSrcSize", new float[]{this.q, this.r});
                float f5 = iMax;
                float f6 = iMax2;
                c43Var3.f("uDstSize", new float[]{f5, f6});
                k(c43Var3);
                c43 c43Var4 = this.m;
                c43Var4.getClass();
                k75.L(ef2VarM3.d, ef2VarM3.a, ef2VarM3.b);
                c43Var4.i();
                c43Var4.h(i6, 0, "uTex");
                c43Var4.f("uStep", new float[]{1.0f / f5, 0.0f});
                k(c43Var4);
                k75.L(i5, i4, i3);
                c43Var4.i();
                c43Var4.h(ef2VarM3.c, 0, "uTex");
                c43Var4.f("uStep", new float[]{0.0f, 1.0f / f6});
                k(c43Var4);
            } else {
                pp2Var = pp2Var2;
                f = f3;
            }
            int i7 = this.s;
            if (i7 == this.q && this.t == this.r) {
                c = 0;
            } else {
                ef2 ef2VarM4 = m(this.v, i7, this.t);
                this.v = ef2VarM4;
                k75.L(ef2VarM4.d, ef2VarM4.a, ef2VarM4.b);
                c43 c43Var5 = this.n;
                c43Var5.getClass();
                c43Var5.i();
                c = 0;
                c43Var5.h(i2, 0, "uTex");
                c43Var5.f("uSrcSize", new float[]{this.q, this.r});
                k(c43Var5);
                i2 = ef2VarM4.c;
            }
            k75.L(iArr[c], this.s, this.t);
            c43 c43Var6 = this.o;
            c43Var6.getClass();
            c43Var6.i();
            c43Var6.h(i2, 0, "uTex");
            c43Var6.h(i6, 1, "uWide");
            c43Var6.f("uTexel", new float[]{1.0f / this.s, 1.0f / this.t});
            pp2 pp2Var3 = pp2Var;
            c43Var6.e("uAmount", pp2Var3.c);
            c43Var6.e("uOver", pp2Var3.d);
            c43Var6.e("uClarity", f);
            c43Var6.e("uFlatLow", 0.007843138f);
            c43Var6.e("uFlatHigh", 0.047058824f);
            k(c43Var6);
        } catch (k43 e) {
            throw vq9.a(j, e);
        }
    }

    public final ef2 m(ef2 ef2Var, int i, int i2) {
        if (ef2Var != null) {
            ef2 ef2Var2 = (ef2Var.a == i && ef2Var.b == i2) ? ef2Var : null;
            if (ef2Var2 != null) {
                return ef2Var2;
            }
        }
        ef2 ef2Var3 = new ef2(i, i2, this.i);
        if (ef2Var != null) {
            try {
                GLES20.glDeleteFramebuffers(1, new int[]{ef2Var.d}, 0);
                k75.r();
            } catch (Throwable unused) {
            }
            try {
                k75.F(ef2Var.c);
            } catch (Throwable unused2) {
            }
        }
        return ef2Var3;
    }
}
