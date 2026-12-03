package com.atilika.kuromoji.util;

import defpackage.ju1;
import defpackage.u06;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class SimpleResourceResolver implements ResourceResolver {
    private Class<?> clazz;

    public SimpleResourceResolver(Class<?> cls) {
        this.clazz = cls;
    }

    @Override // com.atilika.kuromoji.util.ResourceResolver
    public InputStream resolve(String str) throws IOException {
        InputStream resourceAsStream = this.clazz.getResourceAsStream(str);
        if (resourceAsStream != null) {
            return resourceAsStream;
        }
        ju1.q(u06.m("Classpath resource not found: ", str));
        return null;
    }
}
