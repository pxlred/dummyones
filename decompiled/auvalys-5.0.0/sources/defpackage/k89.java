package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class k89 extends h23 implements h13 {
    public final /* synthetic */ byte l0;
    public final /* synthetic */ Object m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k89(aj0 aj0Var, byte b) {
        super(1, st3.class, "pickMode", "Controls$pickMode(Lcom/auvalys/music/core/settings/Prefs;Lcom/auvalys/music/feature/appearance/ThemeMode;)V", 0);
        this.l0 = b;
        switch (b) {
            case 1:
                this.m0 = aj0Var;
                super(1, st3.class, "pickMode", "Controls$pickMode(Lcom/auvalys/music/core/settings/Prefs;Lcom/auvalys/music/feature/appearance/ThemeMode;)V", 0);
                break;
            case 2:
                this.m0 = aj0Var;
                super(1, st3.class, "pickMode", "Controls$pickMode(Lcom/auvalys/music/core/settings/Prefs;Lcom/auvalys/music/feature/appearance/ThemeMode;)V", 0);
                break;
            case 3:
                this.m0 = aj0Var;
                super(1, st3.class, "pickMode", "Controls$pickMode(Lcom/auvalys/music/core/settings/Prefs;Lcom/auvalys/music/feature/appearance/ThemeMode;)V", 0);
                break;
            default:
                this.m0 = aj0Var;
                break;
        }
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.l0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.m0;
        switch (b) {
            case 0:
                j89 j89Var = (j89) obj;
                j89Var.getClass();
                l89.d((aj0) obj2, j89Var);
                break;
            case 1:
                j89 j89Var2 = (j89) obj;
                j89Var2.getClass();
                l89.d((aj0) obj2, j89Var2);
                break;
            case 2:
                j89 j89Var3 = (j89) obj;
                j89Var3.getClass();
                l89.d((aj0) obj2, j89Var3);
                break;
            case 3:
                j89 j89Var4 = (j89) obj;
                j89Var4.getClass();
                l89.d((aj0) obj2, j89Var4);
                break;
            default:
                float[] fArr = ((l75) obj).a;
                x64 x64Var = (x64) ((jc4) obj2).v0.getValue();
                if (x64Var != null) {
                    if (!x64Var.N()) {
                        x64Var = null;
                    }
                    if (x64Var != null) {
                        x64Var.z(fArr);
                        break;
                    }
                }
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k89(jc4 jc4Var) {
        super(1, st3.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
        this.l0 = (byte) 4;
        this.m0 = jc4Var;
    }
}
