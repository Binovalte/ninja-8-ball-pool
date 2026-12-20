.class public final Lcom/ninja/engine/o0OO0o0$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o0OO0o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0O0"
.end annotation


# instance fields
.field public final OooO00o:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/Dd;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0O0:Lcom/ninja/engine/KB;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/KB;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/KB;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/o0OO0o0$OooO0O0;->OooO00o:Ljava/util/List;

    iput-object p1, p0, Lcom/ninja/engine/o0OO0o0$OooO0O0;->OooO0O0:Lcom/ninja/engine/KB;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/KB;Lcom/ninja/engine/o0OO0o0$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/ninja/engine/o0OO0o0$OooO0O0;-><init>(Lcom/ninja/engine/KB;)V

    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/o0OO0o0$OooO0O0;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/o0OO0o0$OooO0O0;->OooO00o:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/o0OO0o0$OooO0O0;)Lcom/ninja/engine/KB;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/o0OO0o0$OooO0O0;->OooO0O0:Lcom/ninja/engine/KB;

    .line 2
    .line 3
    return-object p0
.end method
