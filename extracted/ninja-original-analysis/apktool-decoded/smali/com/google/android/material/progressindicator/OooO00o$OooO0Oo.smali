.class public Lcom/google/android/material/progressindicator/OooO00o$OooO0Oo;
.super Lcom/ninja/engine/o0O0ooO$OooO00o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/progressindicator/OooO00o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO0O0:Lcom/google/android/material/progressindicator/OooO00o;


# direct methods
.method public constructor <init>(Lcom/google/android/material/progressindicator/OooO00o;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/progressindicator/OooO00o$OooO0Oo;->OooO0O0:Lcom/google/android/material/progressindicator/OooO00o;

    invoke-direct {p0}, Lcom/ninja/engine/o0O0ooO$OooO00o;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO0O0(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0O0ooO$OooO00o;->OooO0O0(Landroid/graphics/drawable/Drawable;)V

    iget-object p1, p0, Lcom/google/android/material/progressindicator/OooO00o$OooO0Oo;->OooO0O0:Lcom/google/android/material/progressindicator/OooO00o;

    invoke-static {p1}, Lcom/google/android/material/progressindicator/OooO00o;->OooO0o(Lcom/google/android/material/progressindicator/OooO00o;)Z

    move-result p1

    if-nez p1, :cond_0

    iget-object p1, p0, Lcom/google/android/material/progressindicator/OooO00o$OooO0Oo;->OooO0O0:Lcom/google/android/material/progressindicator/OooO00o;

    invoke-static {p1}, Lcom/google/android/material/progressindicator/OooO00o;->OooO0oO(Lcom/google/android/material/progressindicator/OooO00o;)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    :cond_0
    return-void
.end method
