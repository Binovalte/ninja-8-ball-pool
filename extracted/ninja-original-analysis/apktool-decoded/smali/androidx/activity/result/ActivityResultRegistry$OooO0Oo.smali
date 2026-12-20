.class public Landroidx/activity/result/ActivityResultRegistry$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/activity/result/ActivityResultRegistry;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0Oo"
.end annotation


# instance fields
.field public final OooO00o:Landroidx/lifecycle/OooO0oo;

.field public final OooO0O0:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/lifecycle/OooOO0O;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/lifecycle/OooO0oo;)V
    .locals 0
    .param p1    # Landroidx/lifecycle/OooO0oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/activity/result/ActivityResultRegistry$OooO0Oo;->OooO00o:Landroidx/lifecycle/OooO0oo;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/activity/result/ActivityResultRegistry$OooO0Oo;->OooO0O0:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public OooO00o(Landroidx/lifecycle/OooOO0O;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/OooOO0O;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/activity/result/ActivityResultRegistry$OooO0Oo;->OooO00o:Landroidx/lifecycle/OooO0oo;

    invoke-virtual {v0, p1}, Landroidx/lifecycle/OooO0oo;->OooO00o(Lcom/ninja/engine/o0o0000O;)V

    iget-object v0, p0, Landroidx/activity/result/ActivityResultRegistry$OooO0Oo;->OooO0O0:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public OooO0O0()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/activity/result/ActivityResultRegistry$OooO0Oo;->OooO0O0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/lifecycle/OooOO0O;

    iget-object v2, p0, Landroidx/activity/result/ActivityResultRegistry$OooO0Oo;->OooO00o:Landroidx/lifecycle/OooO0oo;

    invoke-virtual {v2, v1}, Landroidx/lifecycle/OooO0oo;->OooO0Oo(Lcom/ninja/engine/o0o0000O;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/activity/result/ActivityResultRegistry$OooO0Oo;->OooO0O0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    return-void
.end method
