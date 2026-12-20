.class final Lcom/bumptech/glide/GeneratedAppGlideModuleImpl;
.super Lcom/bumptech/glide/GeneratedAppGlideModule;
.source "SourceFile"


# instance fields
.field public final OooO00o:Lcom/ninja/engine/glide/NinjaGlideModule;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    invoke-direct {p0}, Lcom/bumptech/glide/GeneratedAppGlideModule;-><init>()V

    new-instance p1, Lcom/ninja/engine/glide/NinjaGlideModule;

    invoke-direct {p1}, Lcom/ninja/engine/glide/NinjaGlideModule;-><init>()V

    iput-object p1, p0, Lcom/bumptech/glide/GeneratedAppGlideModuleImpl;->OooO00o:Lcom/ninja/engine/glide/NinjaGlideModule;

    const-string p1, "Glide"

    const/4 v0, 0x3

    invoke-static {p1, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    return-void
.end method


# virtual methods
.method public OooO00o(Landroid/content/Context;Lcom/bumptech/glide/OooO0O0;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/bumptech/glide/OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/GeneratedAppGlideModuleImpl;->OooO00o:Lcom/ninja/engine/glide/NinjaGlideModule;

    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o00oOOo0;->OooO00o(Landroid/content/Context;Lcom/bumptech/glide/OooO0O0;)V

    return-void
.end method

.method public OooO0O0(Landroid/content/Context;Lcom/bumptech/glide/OooO00o;Lcom/ninja/engine/ul;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/bumptech/glide/OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/ul;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    new-instance v0, Lcom/ninja/engine/wI;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/wI;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/wI;->OooO0O0(Landroid/content/Context;Lcom/bumptech/glide/OooO00o;Lcom/ninja/engine/ul;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/bumptech/glide/GeneratedAppGlideModuleImpl;->OooO00o:Lcom/ninja/engine/glide/NinjaGlideModule;

    .line 10
    .line 11
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/O00oOoO0;->OooO0O0(Landroid/content/Context;Lcom/bumptech/glide/OooO00o;Lcom/ninja/engine/ul;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public OooO0OO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/GeneratedAppGlideModuleImpl;->OooO00o:Lcom/ninja/engine/glide/NinjaGlideModule;

    invoke-virtual {v0}, Lcom/ninja/engine/glide/NinjaGlideModule;->OooO0OO()Z

    move-result v0

    return v0
.end method

.method public OooO0Oo()Ljava/util/Set;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/Class<",
            "*>;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Ljava/util/Collections;->emptySet()Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method

.method public OooO0o()Lcom/ninja/engine/oo0OoOo;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0OoOo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0OoOo;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public bridge synthetic OooO0o0()Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/bumptech/glide/GeneratedAppGlideModuleImpl;->OooO0o()Lcom/ninja/engine/oo0OoOo;

    move-result-object v0

    return-object v0
.end method
