.class public Lcom/ninja/engine/bG;
.super Lcom/ninja/engine/dG;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/dG<",
        "Landroid/os/ParcelFileDescriptor;",
        ">;"
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/bumptech/glide/OooO00o;->OooO0o0(Landroid/content/Context;)Lcom/bumptech/glide/OooO00o;

    move-result-object p1

    invoke-virtual {p1}, Lcom/bumptech/glide/OooO00o;->OooO0oo()Lcom/ninja/engine/o0OOOo0;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/ninja/engine/bG;-><init>(Lcom/ninja/engine/o0OOOo0;)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/o0OOOo0;)V
    .locals 1

    .line 2
    new-instance v0, Lcom/ninja/engine/dG$OooO0oO;

    invoke-direct {v0}, Lcom/ninja/engine/dG$OooO0oO;-><init>()V

    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/dG;-><init>(Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/dG$OooO0o0;)V

    return-void
.end method
