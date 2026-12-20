.class public final Lcom/ninja/engine/Oooo0oO$OooO0Oo;
.super Lcom/ninja/engine/OoO00$OooO0o0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Oooo0oO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0Oo"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/OoO00$OooO0o0<",
        "Lcom/ninja/engine/Wk<",
        "-TE;>;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAbstractChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractChannel.kt\nkotlinx/coroutines/channels/AbstractSendChannel$TryOfferDesc\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1132:1\n1#2:1133\n*E\n"
.end annotation


# instance fields
.field public final OooO0o0:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TE;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Object;Lcom/ninja/engine/OOo;)V
    .locals 0
    .param p2    # Lcom/ninja/engine/OOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;",
            "Lcom/ninja/engine/OOo;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p2}, Lcom/ninja/engine/OoO00$OooO0o0;-><init>(Lcom/ninja/engine/OoO00;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/Oooo0oO$OooO0Oo;->OooO0o0:Ljava/lang/Object;

    .line 5
    .line 6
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
    if-nez p1, :cond_1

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

.method public OooOO0(Lcom/ninja/engine/OoO00$OooO0Oo;)Ljava/lang/Object;
    .locals 2
    .param p1    # Lcom/ninja/engine/OoO00$OooO0Oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p1, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO00o:Lcom/ninja/engine/OoO00;

    .line 2
    .line 3
    check-cast v0, Lcom/ninja/engine/Wk;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/ninja/engine/Oooo0oO$OooO0Oo;->OooO0o0:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-interface {v0, v1, p1}, Lcom/ninja/engine/Wk;->OoooOoO(Ljava/lang/Object;Lcom/ninja/engine/OoO00$OooO0Oo;)Lcom/ninja/engine/dx;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    sget-object p1, Lcom/ninja/engine/OOO000;->OooO00o:Ljava/lang/Object;

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    sget-object v0, Lcom/ninja/engine/o0oO0Ooo;->OooO0O0:Ljava/lang/Object;

    .line 17
    .line 18
    if-ne p1, v0, :cond_1

    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_1
    const/4 p1, 0x0

    .line 22
    return-object p1
.end method
