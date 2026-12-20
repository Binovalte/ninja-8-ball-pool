.class public abstract Landroidx/fragment/app/OooOO0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/fragment/app/OooOO0$OooO00o;
    }
.end annotation


# static fields
.field public static final OooOo:I = 0x4

.field public static final OooOo0:I = 0x1

.field public static final OooOo00:I = 0x0

.field public static final OooOo0O:I = 0x2

.field public static final OooOo0o:I = 0x3

.field public static final OooOoO:I = 0x6

.field public static final OooOoO0:I = 0x5

.field public static final OooOoOO:I = 0x7

.field public static final OooOoo:I = 0x9

.field public static final OooOoo0:I = 0x8

.field public static final OooOooO:I = 0xa

.field public static final OooOooo:I = 0x1000

.field public static final Oooo0:I = 0x1001

.field public static final Oooo000:I = 0x2000

.field public static final Oooo00O:I = -0x1

.field public static final Oooo00o:I = 0x0

.field public static final Oooo0O0:I = 0x2002

.field public static final Oooo0OO:I = 0x1003

.field public static final Oooo0o:I = 0x2005

.field public static final Oooo0o0:I = 0x1004


# instance fields
.field public OooO:Z

.field public final OooO00o:Landroidx/fragment/app/OooO0o0;

.field public final OooO0O0:Ljava/lang/ClassLoader;

.field public OooO0OO:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/fragment/app/OooOO0$OooO00o;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0Oo:I

.field public OooO0o:I

.field public OooO0o0:I

.field public OooO0oO:I

.field public OooO0oo:I

.field public OooOO0:Z

.field public OooOO0O:Ljava/lang/String;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOO0o:I

.field public OooOOO:I

.field public OooOOO0:Ljava/lang/CharSequence;

.field public OooOOOO:Ljava/lang/CharSequence;

.field public OooOOOo:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public OooOOo:Z

.field public OooOOo0:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public OooOOoo:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/fragment/app/OooOO0;->OooO0OO:Ljava/util/ArrayList;

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/fragment/app/OooOO0;->OooOO0:Z

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/fragment/app/OooOO0;->OooOOo:Z

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/fragment/app/OooOO0;->OooO00o:Landroidx/fragment/app/OooO0o0;

    iput-object v0, p0, Landroidx/fragment/app/OooOO0;->OooO0O0:Ljava/lang/ClassLoader;

    return-void
.end method

.method public constructor <init>(Landroidx/fragment/app/OooO0o0;Ljava/lang/ClassLoader;)V
    .locals 1
    .param p1    # Landroidx/fragment/app/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/ClassLoader;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/fragment/app/OooOO0;->OooO0OO:Ljava/util/ArrayList;

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/fragment/app/OooOO0;->OooOO0:Z

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/fragment/app/OooOO0;->OooOOo:Z

    iput-object p1, p0, Landroidx/fragment/app/OooOO0;->OooO00o:Landroidx/fragment/app/OooO0o0;

    iput-object p2, p0, Landroidx/fragment/app/OooOO0;->OooO0O0:Ljava/lang/ClassLoader;

    return-void
.end method

.method public constructor <init>(Landroidx/fragment/app/OooO0o0;Ljava/lang/ClassLoader;Landroidx/fragment/app/OooOO0;)V
    .locals 2
    .param p1    # Landroidx/fragment/app/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/ClassLoader;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroidx/fragment/app/OooOO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0, p1, p2}, Landroidx/fragment/app/OooOO0;-><init>(Landroidx/fragment/app/OooO0o0;Ljava/lang/ClassLoader;)V

    iget-object p1, p3, Landroidx/fragment/app/OooOO0;->OooO0OO:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/fragment/app/OooOO0$OooO00o;

    iget-object v0, p0, Landroidx/fragment/app/OooOO0;->OooO0OO:Ljava/util/ArrayList;

    new-instance v1, Landroidx/fragment/app/OooOO0$OooO00o;

    invoke-direct {v1, p2}, Landroidx/fragment/app/OooOO0$OooO00o;-><init>(Landroidx/fragment/app/OooOO0$OooO00o;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    iget p1, p3, Landroidx/fragment/app/OooOO0;->OooO0Oo:I

    iput p1, p0, Landroidx/fragment/app/OooOO0;->OooO0Oo:I

    iget p1, p3, Landroidx/fragment/app/OooOO0;->OooO0o0:I

    iput p1, p0, Landroidx/fragment/app/OooOO0;->OooO0o0:I

    iget p1, p3, Landroidx/fragment/app/OooOO0;->OooO0o:I

    iput p1, p0, Landroidx/fragment/app/OooOO0;->OooO0o:I

    iget p1, p3, Landroidx/fragment/app/OooOO0;->OooO0oO:I

    iput p1, p0, Landroidx/fragment/app/OooOO0;->OooO0oO:I

    iget p1, p3, Landroidx/fragment/app/OooOO0;->OooO0oo:I

    iput p1, p0, Landroidx/fragment/app/OooOO0;->OooO0oo:I

    iget-boolean p1, p3, Landroidx/fragment/app/OooOO0;->OooO:Z

    iput-boolean p1, p0, Landroidx/fragment/app/OooOO0;->OooO:Z

    iget-boolean p1, p3, Landroidx/fragment/app/OooOO0;->OooOO0:Z

    iput-boolean p1, p0, Landroidx/fragment/app/OooOO0;->OooOO0:Z

    iget-object p1, p3, Landroidx/fragment/app/OooOO0;->OooOO0O:Ljava/lang/String;

    iput-object p1, p0, Landroidx/fragment/app/OooOO0;->OooOO0O:Ljava/lang/String;

    iget p1, p3, Landroidx/fragment/app/OooOO0;->OooOOO:I

    iput p1, p0, Landroidx/fragment/app/OooOO0;->OooOOO:I

    iget-object p1, p3, Landroidx/fragment/app/OooOO0;->OooOOOO:Ljava/lang/CharSequence;

    iput-object p1, p0, Landroidx/fragment/app/OooOO0;->OooOOOO:Ljava/lang/CharSequence;

    iget p1, p3, Landroidx/fragment/app/OooOO0;->OooOO0o:I

    iput p1, p0, Landroidx/fragment/app/OooOO0;->OooOO0o:I

    iget-object p1, p3, Landroidx/fragment/app/OooOO0;->OooOOO0:Ljava/lang/CharSequence;

    iput-object p1, p0, Landroidx/fragment/app/OooOO0;->OooOOO0:Ljava/lang/CharSequence;

    iget-object p1, p3, Landroidx/fragment/app/OooOO0;->OooOOOo:Ljava/util/ArrayList;

    if-eqz p1, :cond_1

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/fragment/app/OooOO0;->OooOOOo:Ljava/util/ArrayList;

    iget-object p2, p3, Landroidx/fragment/app/OooOO0;->OooOOOo:Ljava/util/ArrayList;

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    :cond_1
    iget-object p1, p3, Landroidx/fragment/app/OooOO0;->OooOOo0:Ljava/util/ArrayList;

    if-eqz p1, :cond_2

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/fragment/app/OooOO0;->OooOOo0:Ljava/util/ArrayList;

    iget-object p2, p3, Landroidx/fragment/app/OooOO0;->OooOOo0:Ljava/util/ArrayList;

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    :cond_2
    iget-boolean p1, p3, Landroidx/fragment/app/OooOO0;->OooOOo:Z

    iput-boolean p1, p0, Landroidx/fragment/app/OooOO0;->OooOOo:Z

    return-void
.end method


# virtual methods
.method public final OooO(ILjava/lang/Class;Landroid/os/Bundle;Ljava/lang/String;)Landroidx/fragment/app/OooOO0;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/fragment/app/Fragment;",
            ">;",
            "Landroid/os/Bundle;",
            "Ljava/lang/String;",
            ")",
            "Landroidx/fragment/app/OooOO0;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2, p3}, Landroidx/fragment/app/OooOO0;->OooOo0(Ljava/lang/Class;Landroid/os/Bundle;)Landroidx/fragment/app/Fragment;

    move-result-object p2

    invoke-virtual {p0, p1, p2, p4}, Landroidx/fragment/app/OooOO0;->OooO0oO(ILandroidx/fragment/app/Fragment;Ljava/lang/String;)Landroidx/fragment/app/OooOO0;

    move-result-object p1

    return-object p1
.end method

.method public OooO0o(ILandroidx/fragment/app/Fragment;)Landroidx/fragment/app/OooOO0;
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param
    .param p2    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-virtual {p0, p1, p2, v0, v1}, Landroidx/fragment/app/OooOO0;->OooOo(ILandroidx/fragment/app/Fragment;Ljava/lang/String;I)V

    return-object p0
.end method

.method public OooO0oO(ILandroidx/fragment/app/Fragment;Ljava/lang/String;)Landroidx/fragment/app/OooOO0;
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param
    .param p2    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x1

    invoke-virtual {p0, p1, p2, p3, v0}, Landroidx/fragment/app/OooOO0;->OooOo(ILandroidx/fragment/app/Fragment;Ljava/lang/String;I)V

    return-object p0
.end method

.method public final OooO0oo(ILjava/lang/Class;Landroid/os/Bundle;)Landroidx/fragment/app/OooOO0;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/fragment/app/Fragment;",
            ">;",
            "Landroid/os/Bundle;",
            ")",
            "Landroidx/fragment/app/OooOO0;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2, p3}, Landroidx/fragment/app/OooOO0;->OooOo0(Ljava/lang/Class;Landroid/os/Bundle;)Landroidx/fragment/app/Fragment;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Landroidx/fragment/app/OooOO0;->OooO0o(ILandroidx/fragment/app/Fragment;)Landroidx/fragment/app/OooOO0;

    move-result-object p1

    return-object p1
.end method

.method public OooOO0(Landroid/view/ViewGroup;Landroidx/fragment/app/Fragment;Ljava/lang/String;)Landroidx/fragment/app/OooOO0;
    .locals 0
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p2, Landroidx/fragment/app/Fragment;->OoooOoO:Landroid/view/ViewGroup;

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    invoke-virtual {p0, p1, p2, p3}, Landroidx/fragment/app/OooOO0;->OooO0oO(ILandroidx/fragment/app/Fragment;Ljava/lang/String;)Landroidx/fragment/app/OooOO0;

    move-result-object p1

    return-object p1
.end method

.method public OooOO0O(Landroidx/fragment/app/Fragment;Ljava/lang/String;)Landroidx/fragment/app/OooOO0;
    .locals 2
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-virtual {p0, v0, p1, p2, v1}, Landroidx/fragment/app/OooOO0;->OooOo(ILandroidx/fragment/app/Fragment;Ljava/lang/String;I)V

    return-object p0
.end method

.method public final OooOO0o(Ljava/lang/Class;Landroid/os/Bundle;Ljava/lang/String;)Landroidx/fragment/app/OooOO0;
    .locals 0
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/fragment/app/Fragment;",
            ">;",
            "Landroid/os/Bundle;",
            "Ljava/lang/String;",
            ")",
            "Landroidx/fragment/app/OooOO0;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/fragment/app/OooOO0;->OooOo0(Ljava/lang/Class;Landroid/os/Bundle;)Landroidx/fragment/app/Fragment;

    move-result-object p1

    invoke-virtual {p0, p1, p3}, Landroidx/fragment/app/OooOO0;->OooOO0O(Landroidx/fragment/app/Fragment;Ljava/lang/String;)Landroidx/fragment/app/OooOO0;

    move-result-object p1

    return-object p1
.end method

.method public OooOOO(Landroid/view/View;Ljava/lang/String;)Landroidx/fragment/app/OooOO0;
    .locals 3
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/oo0O0o00;->OooO0o()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-static {p1}, Lcom/ninja/engine/jG;->oo0o0Oo(Landroid/view/View;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_3

    iget-object v0, p0, Landroidx/fragment/app/OooOO0;->OooOOOo:Ljava/util/ArrayList;

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/fragment/app/OooOO0;->OooOOOo:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/fragment/app/OooOO0;->OooOOo0:Ljava/util/ArrayList;

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/OooOO0;->OooOOo0:Ljava/util/ArrayList;

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    const-string v1, "\' has already been added to the transaction."

    if-nez v0, :cond_2

    iget-object v0, p0, Landroidx/fragment/app/OooOO0;->OooOOOo:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :goto_0
    iget-object v0, p0, Landroidx/fragment/app/OooOO0;->OooOOOo:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, Landroidx/fragment/app/OooOO0;->OooOOo0:Ljava/util/ArrayList;

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    new-instance p2, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "A shared element with the source name \'"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "A shared element with the target name \'"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Unique transitionNames are required for all sharedElements"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    :goto_1
    return-object p0
.end method

.method public OooOOO0(Landroidx/fragment/app/OooOO0$OooO00o;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/OooOO0;->OooO0OO:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget v0, p0, Landroidx/fragment/app/OooOO0;->OooO0Oo:I

    iput v0, p1, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0Oo:I

    iget v0, p0, Landroidx/fragment/app/OooOO0;->OooO0o0:I

    iput v0, p1, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0o0:I

    iget v0, p0, Landroidx/fragment/app/OooOO0;->OooO0o:I

    iput v0, p1, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0o:I

    iget v0, p0, Landroidx/fragment/app/OooOO0;->OooO0oO:I

    iput v0, p1, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0oO:I

    return-void
.end method

.method public OooOOOO(Ljava/lang/String;)Landroidx/fragment/app/OooOO0;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/OooOO0;->OooOO0:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/fragment/app/OooOO0;->OooO:Z

    iput-object p1, p0, Landroidx/fragment/app/OooOO0;->OooOO0O:Ljava/lang/String;

    return-object p0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "This FragmentTransaction is not allowed to be added to the back stack."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public OooOOOo(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/OooOO0;
    .locals 2
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Landroidx/fragment/app/OooOO0$OooO00o;

    const/4 v1, 0x7

    invoke-direct {v0, v1, p1}, Landroidx/fragment/app/OooOO0$OooO00o;-><init>(ILandroidx/fragment/app/Fragment;)V

    invoke-virtual {p0, v0}, Landroidx/fragment/app/OooOO0;->OooOOO0(Landroidx/fragment/app/OooOO0$OooO00o;)V

    return-object p0
.end method

.method public abstract OooOOo()I
.end method

.method public abstract OooOOo0()I
.end method

.method public abstract OooOOoo()V
.end method

.method public OooOo(ILandroidx/fragment/app/Fragment;Ljava/lang/String;I)V
    .locals 3
    .param p3    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p2, Landroidx/fragment/app/Fragment;->OoooooO:Ljava/lang/String;

    if-eqz v0, :cond_0

    invoke-static {p2, v0}, Lcom/ninja/engine/oo0O0Oo0;->OooO(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    :cond_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getModifiers()I

    move-result v1

    invoke-virtual {v0}, Ljava/lang/Class;->isAnonymousClass()Z

    move-result v2

    if-nez v2, :cond_9

    invoke-static {v1}, Ljava/lang/reflect/Modifier;->isPublic(I)Z

    move-result v2

    if-eqz v2, :cond_9

    invoke-virtual {v0}, Ljava/lang/Class;->isMemberClass()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {v1}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    move-result v1

    if-eqz v1, :cond_9

    :cond_1
    const-string v0, " now "

    const-string v1, ": was "

    if-eqz p3, :cond_4

    iget-object v2, p2, Landroidx/fragment/app/Fragment;->OoooO0:Ljava/lang/String;

    if-eqz v2, :cond_3

    invoke-virtual {p3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    goto :goto_0

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Can\'t change tag of fragment "

    invoke-virtual {p4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p2, Landroidx/fragment/app/Fragment;->OoooO0:Ljava/lang/String;

    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    :goto_0
    iput-object p3, p2, Landroidx/fragment/app/Fragment;->OoooO0:Ljava/lang/String;

    :cond_4
    if-eqz p1, :cond_8

    const/4 v2, -0x1

    if-eq p1, v2, :cond_7

    iget p3, p2, Landroidx/fragment/app/Fragment;->Oooo:I

    if-eqz p3, :cond_6

    if-ne p3, p1, :cond_5

    goto :goto_1

    :cond_5
    new-instance p3, Ljava/lang/IllegalStateException;

    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Can\'t change container ID of fragment "

    invoke-virtual {p4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p2, p2, Landroidx/fragment/app/Fragment;->Oooo:I

    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p3, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p3

    :cond_6
    :goto_1
    iput p1, p2, Landroidx/fragment/app/Fragment;->Oooo:I

    iput p1, p2, Landroidx/fragment/app/Fragment;->OoooO00:I

    goto :goto_2

    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Can\'t add fragment "

    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, " with tag "

    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " to container view with no id"

    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_8
    :goto_2
    new-instance p1, Landroidx/fragment/app/OooOO0$OooO00o;

    invoke-direct {p1, p4, p2}, Landroidx/fragment/app/OooOO0$OooO00o;-><init>(ILandroidx/fragment/app/Fragment;)V

    invoke-virtual {p0, p1}, Landroidx/fragment/app/OooOO0;->OooOOO0(Landroidx/fragment/app/OooOO0$OooO00o;)V

    return-void

    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "Fragment "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, " must be a public static class to be  properly recreated from instance state."

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final OooOo0(Ljava/lang/Class;Landroid/os/Bundle;)Landroidx/fragment/app/Fragment;
    .locals 2
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/fragment/app/Fragment;",
            ">;",
            "Landroid/os/Bundle;",
            ")",
            "Landroidx/fragment/app/Fragment;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/OooOO0;->OooO00o:Landroidx/fragment/app/OooO0o0;

    if-eqz v0, :cond_2

    iget-object v1, p0, Landroidx/fragment/app/OooOO0;->OooO0O0:Ljava/lang/ClassLoader;

    if-eqz v1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Landroidx/fragment/app/OooO0o0;->OooO00o(Ljava/lang/ClassLoader;Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    move-result-object p1

    if-eqz p2, :cond_0

    invoke-virtual {p1, p2}, Landroidx/fragment/app/Fragment;->o000o0O(Landroid/os/Bundle;)V

    :cond_0
    return-object p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "The FragmentManager must be attached to itshost to create a Fragment"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Creating a Fragment requires that this FragmentTransaction was built with FragmentManager.beginTransaction()"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public abstract OooOo00()V
.end method

.method public OooOo0O(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/OooOO0;
    .locals 2
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Landroidx/fragment/app/OooOO0$OooO00o;

    const/4 v1, 0x6

    invoke-direct {v0, v1, p1}, Landroidx/fragment/app/OooOO0$OooO00o;-><init>(ILandroidx/fragment/app/Fragment;)V

    invoke-virtual {p0, v0}, Landroidx/fragment/app/OooOO0;->OooOOO0(Landroidx/fragment/app/OooOO0$OooO00o;)V

    return-object p0
.end method

.method public OooOo0o()Landroidx/fragment/app/OooOO0;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/OooOO0;->OooO:Z

    if-nez v0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/fragment/app/OooOO0;->OooOO0:Z

    return-object p0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "This transaction is already being added to the back stack"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public OooOoO()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/OooOO0;->OooOO0:Z

    return v0
.end method

.method public OooOoO0(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/OooOO0;
    .locals 2
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Landroidx/fragment/app/OooOO0$OooO00o;

    const/4 v1, 0x4

    invoke-direct {v0, v1, p1}, Landroidx/fragment/app/OooOO0$OooO00o;-><init>(ILandroidx/fragment/app/Fragment;)V

    invoke-virtual {p0, v0}, Landroidx/fragment/app/OooOO0;->OooOOO0(Landroidx/fragment/app/OooOO0$OooO00o;)V

    return-object p0
.end method

.method public OooOoOO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/OooOO0;->OooO0OO:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    return v0
.end method

.method public OooOoo(ILandroidx/fragment/app/Fragment;)Landroidx/fragment/app/OooOO0;
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param
    .param p2    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x0

    invoke-virtual {p0, p1, p2, v0}, Landroidx/fragment/app/OooOO0;->OooOooO(ILandroidx/fragment/app/Fragment;Ljava/lang/String;)Landroidx/fragment/app/OooOO0;

    move-result-object p1

    return-object p1
.end method

.method public OooOoo0(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/OooOO0;
    .locals 2
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Landroidx/fragment/app/OooOO0$OooO00o;

    const/4 v1, 0x3

    invoke-direct {v0, v1, p1}, Landroidx/fragment/app/OooOO0$OooO00o;-><init>(ILandroidx/fragment/app/Fragment;)V

    invoke-virtual {p0, v0}, Landroidx/fragment/app/OooOO0;->OooOOO0(Landroidx/fragment/app/OooOO0$OooO00o;)V

    return-object p0
.end method

.method public OooOooO(ILandroidx/fragment/app/Fragment;Ljava/lang/String;)Landroidx/fragment/app/OooOO0;
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param
    .param p2    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    const/4 v0, 0x2

    invoke-virtual {p0, p1, p2, p3, v0}, Landroidx/fragment/app/OooOO0;->OooOo(ILandroidx/fragment/app/Fragment;Ljava/lang/String;I)V

    return-object p0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Must use non-zero containerViewId"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final OooOooo(ILjava/lang/Class;Landroid/os/Bundle;)Landroidx/fragment/app/OooOO0;
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/fragment/app/Fragment;",
            ">;",
            "Landroid/os/Bundle;",
            ")",
            "Landroidx/fragment/app/OooOO0;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    invoke-virtual {p0, p1, p2, p3, v0}, Landroidx/fragment/app/OooOO0;->Oooo000(ILjava/lang/Class;Landroid/os/Bundle;Ljava/lang/String;)Landroidx/fragment/app/OooOO0;

    move-result-object p1

    return-object p1
.end method

.method public Oooo(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/OooOO0;
    .locals 2
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Landroidx/fragment/app/OooOO0$OooO00o;

    const/16 v1, 0x8

    invoke-direct {v0, v1, p1}, Landroidx/fragment/app/OooOO0$OooO00o;-><init>(ILandroidx/fragment/app/Fragment;)V

    invoke-virtual {p0, v0}, Landroidx/fragment/app/OooOO0;->OooOOO0(Landroidx/fragment/app/OooOO0$OooO00o;)V

    return-object p0
.end method

.method public Oooo0(I)Landroidx/fragment/app/OooOO0;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iput p1, p0, Landroidx/fragment/app/OooOO0;->OooOOO:I

    const/4 p1, 0x0

    iput-object p1, p0, Landroidx/fragment/app/OooOO0;->OooOOOO:Ljava/lang/CharSequence;

    return-object p0
.end method

.method public final Oooo000(ILjava/lang/Class;Landroid/os/Bundle;Ljava/lang/String;)Landroidx/fragment/app/OooOO0;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/fragment/app/Fragment;",
            ">;",
            "Landroid/os/Bundle;",
            "Ljava/lang/String;",
            ")",
            "Landroidx/fragment/app/OooOO0;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2, p3}, Landroidx/fragment/app/OooOO0;->OooOo0(Ljava/lang/Class;Landroid/os/Bundle;)Landroidx/fragment/app/Fragment;

    move-result-object p2

    invoke-virtual {p0, p1, p2, p4}, Landroidx/fragment/app/OooOO0;->OooOooO(ILandroidx/fragment/app/Fragment;Ljava/lang/String;)Landroidx/fragment/app/OooOO0;

    move-result-object p1

    return-object p1
.end method

.method public Oooo00O(Ljava/lang/Runnable;)Landroidx/fragment/app/OooOO0;
    .locals 1
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/OooOO0;->OooOo0o()Landroidx/fragment/app/OooOO0;

    iget-object v0, p0, Landroidx/fragment/app/OooOO0;->OooOOoo:Ljava/util/ArrayList;

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/fragment/app/OooOO0;->OooOOoo:Ljava/util/ArrayList;

    :cond_0
    iget-object v0, p0, Landroidx/fragment/app/OooOO0;->OooOOoo:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object p0
.end method

.method public Oooo00o(Z)Landroidx/fragment/app/OooOO0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Landroidx/fragment/app/OooOO0;->OoooO00(Z)Landroidx/fragment/app/OooOO0;

    move-result-object p1

    return-object p1
.end method

.method public Oooo0O0(Ljava/lang/CharSequence;)Landroidx/fragment/app/OooOO0;
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Landroidx/fragment/app/OooOO0;->OooOOO:I

    iput-object p1, p0, Landroidx/fragment/app/OooOO0;->OooOOOO:Ljava/lang/CharSequence;

    return-object p0
.end method

.method public Oooo0OO(I)Landroidx/fragment/app/OooOO0;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/dw;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iput p1, p0, Landroidx/fragment/app/OooOO0;->OooOO0o:I

    const/4 p1, 0x0

    iput-object p1, p0, Landroidx/fragment/app/OooOO0;->OooOOO0:Ljava/lang/CharSequence;

    return-object p0
.end method

.method public Oooo0o(II)Landroidx/fragment/app/OooOO0;
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/o00O0000;
        .end annotation

        .annotation build Lcom/ninja/engine/o00OO000;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/o00O0000;
        .end annotation

        .annotation build Lcom/ninja/engine/o00OO000;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x0

    invoke-virtual {p0, p1, p2, v0, v0}, Landroidx/fragment/app/OooOO0;->Oooo0oO(IIII)Landroidx/fragment/app/OooOO0;

    move-result-object p1

    return-object p1
.end method

.method public Oooo0o0(Ljava/lang/CharSequence;)Landroidx/fragment/app/OooOO0;
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Landroidx/fragment/app/OooOO0;->OooOO0o:I

    iput-object p1, p0, Landroidx/fragment/app/OooOO0;->OooOOO0:Ljava/lang/CharSequence;

    return-object p0
.end method

.method public Oooo0oO(IIII)Landroidx/fragment/app/OooOO0;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/o00O0000;
        .end annotation

        .annotation build Lcom/ninja/engine/o00OO000;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/o00O0000;
        .end annotation

        .annotation build Lcom/ninja/engine/o00OO000;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/o00O0000;
        .end annotation

        .annotation build Lcom/ninja/engine/o00OO000;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lcom/ninja/engine/o00O0000;
        .end annotation

        .annotation build Lcom/ninja/engine/o00OO000;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput p1, p0, Landroidx/fragment/app/OooOO0;->OooO0Oo:I

    iput p2, p0, Landroidx/fragment/app/OooOO0;->OooO0o0:I

    iput p3, p0, Landroidx/fragment/app/OooOO0;->OooO0o:I

    iput p4, p0, Landroidx/fragment/app/OooOO0;->OooO0oO:I

    return-object p0
.end method

.method public Oooo0oo(Landroidx/fragment/app/Fragment;Landroidx/lifecycle/OooO0oo$OooO0O0;)Landroidx/fragment/app/OooOO0;
    .locals 2
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/lifecycle/OooO0oo$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Landroidx/fragment/app/OooOO0$OooO00o;

    const/16 v1, 0xa

    invoke-direct {v0, v1, p1, p2}, Landroidx/fragment/app/OooOO0$OooO00o;-><init>(ILandroidx/fragment/app/Fragment;Landroidx/lifecycle/OooO0oo$OooO0O0;)V

    invoke-virtual {p0, v0}, Landroidx/fragment/app/OooOO0;->OooOOO0(Landroidx/fragment/app/OooOO0$OooO00o;)V

    return-object p0
.end method

.method public OoooO(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/OooOO0;
    .locals 2
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Landroidx/fragment/app/OooOO0$OooO00o;

    const/4 v1, 0x5

    invoke-direct {v0, v1, p1}, Landroidx/fragment/app/OooOO0$OooO00o;-><init>(ILandroidx/fragment/app/Fragment;)V

    invoke-virtual {p0, v0}, Landroidx/fragment/app/OooOO0;->OooOOO0(Landroidx/fragment/app/OooOO0$OooO00o;)V

    return-object p0
.end method

.method public OoooO0(I)Landroidx/fragment/app/OooOO0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput p1, p0, Landroidx/fragment/app/OooOO0;->OooO0oo:I

    return-object p0
.end method

.method public OoooO00(Z)Landroidx/fragment/app/OooOO0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-boolean p1, p0, Landroidx/fragment/app/OooOO0;->OooOOo:Z

    return-object p0
.end method

.method public OoooO0O(I)Landroidx/fragment/app/OooOO0;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-object p0
.end method
