.class public Lcom/ninja/engine/Oooo0oO$OooO0O0;
.super Lcom/ninja/engine/OoO00$OooO0O0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Oooo0oO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0O0"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/OoO00$OooO0O0<",
        "Lcom/ninja/engine/Oooo0oO$OooO00o<",
        "+TE;>;>;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/ninja/engine/OOo;Ljava/lang/Object;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/OOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/OOo;",
            "TE;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Oooo0oO$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Lcom/ninja/engine/Oooo0oO$OooO00o;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/OoO00$OooO0O0;-><init>(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public OooO0o0(Lcom/ninja/engine/OoO00;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/o0ooOO0O;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    instance-of p1, p1, Lcom/ninja/engine/Wk;

    .line 7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    sget-object p1, Lcom/ninja/engine/OooOo0;->OooO0o0:Lcom/ninja/engine/dx;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    const/4 p1, 0x0

    .line 14
    :goto_0
    return-object p1
.end method
