package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/CyberParticleView;
public class CyberParticleView extends android.view.View {


    // --- Instance Fields ---
    private android.graphics.Path diamondPath;
    private boolean isRunning;
    private android.graphics.Paint paintGlow;
    private android.graphics.Paint paintLine;
    private android.graphics.Paint paintParticle;
    private com.hihidev.dev.CyberParticleView$Particle[] particles;
    private android.graphics.Path plusPath;
    private java.util.Random random;
    private android.graphics.Path trianglePath;

    public void CyberParticleView(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new android.view.View(v2); */ android.view.View.<init>(v1, v2);
        v0 = 1;
        v1.isRunning = v0; // boolean
        com.hihidev.dev.CyberParticleView.init(v1);
        return;
    }

    public void CyberParticleView(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new android.view.View(v2, v3); */ android.view.View.<init>(v1, v2, v3);
        v0 = 1;
        v1.isRunning = v0; // boolean
        com.hihidev.dev.CyberParticleView.init(v1);
        return;
    }

    public void CyberParticleView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v1 = /* new android.view.View(v2, v3, v4); */ android.view.View.<init>(v1, v2, v3, v4);
        v0 = 1;
        v1.isRunning = v0; // boolean
        com.hihidev.dev.CyberParticleView.init(v1);
        return;
    }

    private float dp(float p0) {
        v1 = this;
        v2 = p0;
        // virtual: com.hihidev.dev.CyberParticleView.getResources -> android.content.res.Resources
        result = com.hihidev.dev.CyberParticleView.getResources(v1);
        v0 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v0);
        v0 = result;
        v0 = v0.density; // float
        v0 = v0 * v2;
        return v0;
    }

    private void init() {
        v2 = this;
        v0 = 0;
        com.hihidev.dev.CyberParticleView.setClickable(v2, v0);
        com.hihidev.dev.CyberParticleView.setFocusable(v2, v0);
        v0 = new android.graphics.Paint();
        v1 = 1;
        v0 = /* new android.graphics.Paint(v1); */ android.graphics.Paint.<init>(v0, v1);
        v2.paintParticle = v0; // android.graphics.Paint
        v0 = new android.graphics.Paint();
        v0 = /* new android.graphics.Paint(v1); */ android.graphics.Paint.<init>(v0, v1);
        v2.paintGlow = v0; // android.graphics.Paint
        v0 = new android.graphics.Paint();
        v0 = /* new android.graphics.Paint(v1); */ android.graphics.Paint.<init>(v0, v1);
        v2.paintLine = v0; // android.graphics.Paint
        v1 = android.graphics.Paint$Style.STROKE; // static android.graphics.Paint$Style
        android.graphics.Paint.setStyle(v0, v1);
        v0 = v2.paintLine; // android.graphics.Paint
        v1 = android.graphics.Paint$Cap.ROUND; // static android.graphics.Paint$Cap
        android.graphics.Paint.setStrokeCap(v0, v1);
        v0 = new android.graphics.Path();
        v0 = /* new android.graphics.Path(); */ android.graphics.Path.<init>(v0);
        v2.trianglePath = v0; // android.graphics.Path
        v0 = new android.graphics.Path();
        v0 = /* new android.graphics.Path(); */ android.graphics.Path.<init>(v0);
        v2.plusPath = v0; // android.graphics.Path
        v0 = new android.graphics.Path();
        v0 = /* new android.graphics.Path(); */ android.graphics.Path.<init>(v0);
        v2.diamondPath = v0; // android.graphics.Path
        v0 = new java.util.Random();
        v0 = /* new java.util.Random(); */ java.util.Random.<init>(v0);
        v2.random = v0; // java.util.Random
        v0 = 55;
        v0 = new com.hihidev.dev.CyberParticleView$Particle[v0];
        v2.particles = v0; // com.hihidev.dev.CyberParticleView$Particle[]
        return;
    }

    protected void method_43371() {
        v0 = 103;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    protected void method_43372() {
        v1 = this;
        android.view.View.onDetachedFromWindow(v1);
        v0 = 0;
        v1.isRunning = v0; // boolean
        return;
    }

    protected void method_43373() {
        v0 = 107;
        noxid.fox.sckit.VMPPBridge.i_L_V(v0, this, v2);
        return;
    }

    protected void method_43374() {
        v11 = this;
        v12 = v20;
        v13 = v21;
        v14 = v22;
        v15 = v23;
        android.view.View.onSizeChanged(v11, v12, v13, v14, v15);
        if (v12 <= 0) goto L_02b0;
        if (v13 > 0) goto L_0026;
        goto L_02b0;
        v0 = 5;
        v0 = new int[v0];
        v1 = 0;
        v2 = "#00E5FF";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v2);
        v2 = result;
        v0[v0] = v2;
        v1 = "#A855F7";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v1);
        v1 = result;
        v2 = 1;
        v0[v0] = v1;
        v1 = 2;
        v3 = "#00E096";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v3);
        v3 = result;
        v0[v0] = v3;
        v1 = 3;
        v3 = "#FF3D71";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v3);
        v3 = result;
        v0[v0] = v3;
        v1 = "#38BDF8";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v1);
        v1 = result;
        v3 = 4;
        v0[v0] = v1;
        v1 = 0;
        v4 = v11.particles; // com.hihidev.dev.CyberParticleView$Particle[]
        v4 = v4.length;
        if (v1 >= v4) goto L_02ae;
        v4 = new com.hihidev.dev.CyberParticleView$Particle();
        v5 = 0;
        v4 = /* new com.hihidev.dev.CyberParticleView$Particle(v5); */ com.hihidev.dev.CyberParticleView$Particle.<init>(v4, v5);
        v5 = v11.random; // java.util.Random
        // virtual: java.util.Random.nextFloat -> float
        result = java.util.Random.nextFloat(v5);
        v5 = result;
        v6 = (float) v12;
        v5 = v5 * v6;
        v4.x = v5; // float
        v5 = v11.random; // java.util.Random
        // virtual: java.util.Random.nextFloat -> float
        result = java.util.Random.nextFloat(v5);
        v5 = result;
        v6 = (float) v13;
        v5 = v5 * v6;
        v4.y = v5; // float
        v5 = v11.random; // java.util.Random
        // virtual: java.util.Random.nextFloat -> float
        result = java.util.Random.nextFloat(v5);
        v5 = result;
        v6 = 1077097267;
        // direct: com.hihidev.dev.CyberParticleView.dp -> float
        result = com.hihidev.dev.CyberParticleView.dp(v11, v6);
        v6 = result;
        v5 = v5 * v6;
        v6 = 1070386381;
        // direct: com.hihidev.dev.CyberParticleView.dp -> float
        result = com.hihidev.dev.CyberParticleView.dp(v11, v6);
        v6 = result;
        v5 += v6;
        v4.baseRadius = v5; // float
        v5 = v4.baseRadius; // float
        v4.radius = v5; // float
        v5 = v11.random; // java.util.Random
        // virtual: java.util.Random.nextFloat -> float
        result = java.util.Random.nextFloat(v5);
        v5 = result;
        v6 = 0.5f; // 0x3f000000
        v5 -= v6;
        v7 = 1063675494;
        // direct: com.hihidev.dev.CyberParticleView.dp -> float
        result = com.hihidev.dev.CyberParticleView.dp(v11, v7);
        v8 = result;
        v5 = v5 * v8;
        v4.speedX = v5; // float
        v5 = v11.random; // java.util.Random
        // virtual: java.util.Random.nextFloat -> float
        result = java.util.Random.nextFloat(v5);
        v5 = result;
        v5 -= v6;
        // direct: com.hihidev.dev.CyberParticleView.dp -> float
        result = com.hihidev.dev.CyberParticleView.dp(v11, v7);
        v7 = result;
        v5 = v5 * v7;
        v4.speedY = v5; // float
        v5 = v4.speedX; // float
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v5);
        v5 = result;
        v7 = 1041865114;
        // direct: com.hihidev.dev.CyberParticleView.dp -> float
        result = com.hihidev.dev.CyberParticleView.dp(v11, v7);
        v8 = result;
        v9 = 1050253722;
        v10 = -1;
        v5 = cmpg-float(v5, v8);
        if (v5 >= 0) goto L_01a8;
        v5 = v11.random; // java.util.Random
        // virtual: java.util.Random.nextBoolean -> boolean
        result = java.util.Random.nextBoolean(v5);
        v5 = result;
        if (v5 == null) goto L_0194;
        v5 = 1;
        goto L_0196;
        v5 = -1;
        v5 = (float) v5;
        // direct: com.hihidev.dev.CyberParticleView.dp -> float
        result = com.hihidev.dev.CyberParticleView.dp(v11, v9);
        v8 = result;
        v5 = v5 * v8;
        v4.speedX = v5; // float
        v5 = v4.speedY; // float
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v5);
        v5 = result;
        // direct: com.hihidev.dev.CyberParticleView.dp -> float
        result = com.hihidev.dev.CyberParticleView.dp(v11, v7);
        v7 = result;
        v5 = cmpg-float(v5, v7);
        if (v5 >= 0) goto L_01e8;
        v5 = v11.random; // java.util.Random
        // virtual: java.util.Random.nextBoolean -> boolean
        result = java.util.Random.nextBoolean(v5);
        v5 = result;
        if (v5 == null) goto L_01d6;
        v10 = 1;
        v5 = (float) v10;
        // direct: com.hihidev.dev.CyberParticleView.dp -> float
        result = com.hihidev.dev.CyberParticleView.dp(v11, v9);
        v7 = result;
        v5 = v5 * v7;
        v4.speedY = v5; // float
        v5 = v11.random; // java.util.Random
        // virtual: java.util.Random.nextFloat -> float
        result = java.util.Random.nextFloat(v5);
        v5 = result;
        v7 = 360.0f; // 0x43b40000
        v5 = v5 * v7;
        v4.rotation = v5; // float
        v5 = v11.random; // java.util.Random
        // virtual: java.util.Random.nextFloat -> float
        result = java.util.Random.nextFloat(v5);
        v5 = result;
        v5 -= v6;
        v7 = 1072064102;
        v5 = v5 * v7;
        v4.rotationSpeed = v5; // float
        v5 = v11.random; // java.util.Random
        // virtual: java.util.Random.nextFloat -> float
        result = java.util.Random.nextFloat(v5);
        v5 = result;
        v5 = v5 * v6;
        v7 = 1051931443;
        v5 += v7;
        v4.alpha = v5; // float
        v5 = v11.random; // java.util.Random
        // virtual: java.util.Random.nextFloat -> float
        result = java.util.Random.nextFloat(v5);
        v5 = result;
        v5 -= v6;
        v6 = 1011129254;
        v5 = v5 * v6;
        v4.alphaSpeed = v5; // float
        v5 = v4.alphaSpeed; // float
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v5);
        v5 = result;
        v6 = 994352038;
        v5 = cmpg-float(v5, v6);
        if (v5 >= 0) goto L_0278;
        v5 = 1002740646;
        v4.alphaSpeed = v5; // float
        v5 = v11.random; // java.util.Random
        v6 = v0.length;
        // virtual: java.util.Random.nextInt -> int
        result = java.util.Random.nextInt(v5, v6);
        v5 = result;
        v5 = v0[v0];
        v4.color = v5; // int
        v5 = v11.random; // java.util.Random
        // virtual: java.util.Random.nextInt -> int
        result = java.util.Random.nextInt(v5, v3);
        v5 = result;
        v4.shapeType = v5; // int
        v5 = v11.particles; // com.hihidev.dev.CyberParticleView$Particle[]
        v0[v5] = v4;
        v1 = v1 + 1;
        goto L_0092;
        return;
        return;
    }

    protected void method_43375() {
        v0 = 133;
        noxid.fox.sckit.VMPPBridge.i_I_V(v0, this, v2);
        return;
    }

    public void method_43376() {
        v1 = this;
        v0 = 0;
        v1.isRunning = v0; // boolean
        return;
    }

    public void method_43377() {
        v0 = 135;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

}
