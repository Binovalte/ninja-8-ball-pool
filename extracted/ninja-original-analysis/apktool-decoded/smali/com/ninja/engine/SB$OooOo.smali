.class public final Lcom/ninja/engine/SB$OooOo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/QB;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/SB;->OooO00o(Lcom/ninja/engine/cC;Lcom/ninja/engine/PB;)Lcom/ninja/engine/QB;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/cC;

.field public final synthetic OooOo00:Lcom/ninja/engine/PB;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/cC;Lcom/ninja/engine/PB;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/SB$OooOo;->OooOOoo:Lcom/ninja/engine/cC;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/SB$OooOo;->OooOo00:Lcom/ninja/engine/PB;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO0OO(Lcom/ninja/engine/oo0ooo0;Lcom/ninja/engine/cC;)Lcom/ninja/engine/PB;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo0ooo0;",
            "Lcom/ninja/engine/cC<",
            "TT;>;)",
            "Lcom/ninja/engine/PB<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/SB$OooOo;->OooOOoo:Lcom/ninja/engine/cC;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Lcom/ninja/engine/cC;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/SB$OooOo;->OooOo00:Lcom/ninja/engine/PB;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    return-object p1
.end method
