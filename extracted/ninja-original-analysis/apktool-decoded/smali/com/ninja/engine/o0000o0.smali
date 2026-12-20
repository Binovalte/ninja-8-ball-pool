.class public Lcom/ninja/engine/o0000o0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0000o0$OooO0O0;,
        Lcom/ninja/engine/o0000o0$OooO00o;
    }
.end annotation


# static fields
.field public static final OooO0O0:I = -0x1


# instance fields
.field public final OooO00o:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_0

    new-instance v0, Lcom/ninja/engine/o0000o0$OooO0O0;

    invoke-direct {v0, p0}, Lcom/ninja/engine/o0000o0$OooO0O0;-><init>(Lcom/ninja/engine/o0000o0;)V

    :goto_0
    iput-object v0, p0, Lcom/ninja/engine/o0000o0;->OooO00o:Ljava/lang/Object;

    goto :goto_1

    :cond_0
    new-instance v0, Lcom/ninja/engine/o0000o0$OooO00o;

    invoke-direct {v0, p0}, Lcom/ninja/engine/o0000o0$OooO00o;-><init>(Lcom/ninja/engine/o0000o0;)V

    goto :goto_0

    :goto_1
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/o0000o0;->OooO00o:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public OooO00o(ILcom/ninja/engine/o0000OOO;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0
    .param p2    # Lcom/ninja/engine/o0000OOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public OooO0O0(I)Lcom/ninja/engine/o0000OOO;
    .locals 0
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public OooO0OO(Ljava/lang/String;I)Ljava/util/List;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I)",
            "Ljava/util/List<",
            "Lcom/ninja/engine/o0000OOO;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public OooO0Oo(I)Lcom/ninja/engine/o0000OOO;
    .locals 0
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public OooO0o(IILandroid/os/Bundle;)Z
    .locals 0
    .param p3    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public OooO0o0()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0000o0;->OooO00o:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method
