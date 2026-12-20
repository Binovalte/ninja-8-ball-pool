.class public Lcom/bumptech/glide/manager/OooO00o$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0o00000;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/bumptech/glide/manager/OooO00o;->OooO0O0(Landroid/content/Context;Lcom/bumptech/glide/OooO00o;Landroidx/lifecycle/OooO0oo;Landroidx/fragment/app/FragmentManager;Z)Lcom/ninja/engine/Sl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Landroidx/lifecycle/OooO0oo;

.field public final synthetic OooOo00:Lcom/bumptech/glide/manager/OooO00o;


# direct methods
.method public constructor <init>(Lcom/bumptech/glide/manager/OooO00o;Landroidx/lifecycle/OooO0oo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/bumptech/glide/manager/OooO00o$OooO00o;->OooOo00:Lcom/bumptech/glide/manager/OooO00o;

    iput-object p2, p0, Lcom/bumptech/glide/manager/OooO00o$OooO00o;->OooOOoo:Landroidx/lifecycle/OooO0oo;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO0O0()V
    .locals 0

    .line 1
    return-void
.end method

.method public OooOO0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/manager/OooO00o$OooO00o;->OooOo00:Lcom/bumptech/glide/manager/OooO00o;

    iget-object v0, v0, Lcom/bumptech/glide/manager/OooO00o;->OooO00o:Ljava/util/Map;

    iget-object v1, p0, Lcom/bumptech/glide/manager/OooO00o$OooO00o;->OooOOoo:Landroidx/lifecycle/OooO0oo;

    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public OooOOO0()V
    .locals 0

    .line 1
    return-void
.end method
