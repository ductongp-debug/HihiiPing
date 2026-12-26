package com.google.android.material.internal;

// Decompiled from: Lcom/google/android/material/internal/NavigationMenuView;
public class NavigationMenuView extends androidx.recyclerview.widget.RecyclerView implements androidx.appcompat.view.menu.MenuView {


    public void NavigationMenuView(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new com.google.android.material.internal.NavigationMenuView(v2, v0); */ com.google.android.material.internal.NavigationMenuView.<init>(v1, v2, v0);
        return;
    }

    public void NavigationMenuView(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        v1 = /* new com.google.android.material.internal.NavigationMenuView(v2, v3, v0); */ com.google.android.material.internal.NavigationMenuView.<init>(v1, v2, v3, v0);
        return;
    }

    public void NavigationMenuView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v3 = /* new androidx.recyclerview.widget.RecyclerView(v4, v5, v6); */ androidx.recyclerview.widget.RecyclerView.<init>(v3, v4, v5, v6);
        v0 = new androidx.recyclerview.widget.LinearLayoutManager();
        v1 = 1;
        v2 = 0;
        v0 = /* new androidx.recyclerview.widget.LinearLayoutManager(v4, v1, v2); */ androidx.recyclerview.widget.LinearLayoutManager.<init>(v0, v4, v1, v2);
        com.google.android.material.internal.NavigationMenuView.setLayoutManager(v3, v0);
        return;
    }

    public void method_41118() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void method_41119() {
        v0 = this;
        v1 = v6;
        return;
    }

}
