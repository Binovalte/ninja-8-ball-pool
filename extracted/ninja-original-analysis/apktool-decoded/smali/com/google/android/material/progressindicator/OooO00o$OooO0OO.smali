.class public Lcom/google/android/material/progressindicator/OooO00o$OooO0OO;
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

    iput-object p1, p0, Lcom/google/android/material/progressindicator/OooO00o$OooO0OO;->OooO0O0:Lcom/google/android/material/progressindicator/OooO00o;

    invoke-direct {p0}, Lcom/ninja/engine/o0O0ooO$OooO00o;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO0O0(Landroid/graphics/drawable/Drawable;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/google/android/material/progressindicator/OooO00o$OooO0OO;->OooO0O0:Lcom/google/android/material/progressindicator/OooO00o;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lcom/google/android/material/progressindicator/OooO00o;->setIndeterminate(Z)V

    iget-object p1, p0, Lcom/google/android/material/progressindicator/OooO00o$OooO0OO;->OooO0O0:Lcom/google/android/material/progressindicator/OooO00o;

    invoke-static {p1}, Lcom/google/android/material/progressindicator/OooO00o;->OooO0Oo(Lcom/google/android/material/progressindicator/OooO00o;)I

    move-result v0

    iget-object v1, p0, Lcom/google/android/material/progressindicator/OooO00o$OooO0OO;->OooO0O0:Lcom/google/android/material/progressindicator/OooO00o;

    invoke-static {v1}, Lcom/google/android/material/progressindicator/OooO00o;->OooO0o0(Lcom/google/android/material/progressindicator/OooO00o;)Z

    move-result v1

    invoke-virtual {p1, v0, v1}, Lcom/google/android/material/progressindicator/OooO00o;->OooOOOo(IZ)V

    return-void
.end method
