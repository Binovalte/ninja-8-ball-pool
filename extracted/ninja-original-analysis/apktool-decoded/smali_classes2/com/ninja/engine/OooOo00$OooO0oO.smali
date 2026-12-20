.class public final Lcom/ninja/engine/OooOo00$OooO0oO;
.super Lcom/ninja/engine/OoO00$OooO0o0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/OooOo00;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0oO"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/OoO00$OooO0o0<",
        "Lcom/ninja/engine/Vp;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAbstractChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractChannel.kt\nkotlinx/coroutines/channels/AbstractChannel$TryPollDesc\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1132:1\n1#2:1133\n*E\n"
.end annotation


# direct methods
.method public constructor <init>(Lcom/ninja/engine/OOo;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/OOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/OoO00$OooO0o0;-><init>(Lcom/ninja/engine/OoO00;)V

    .line 2
    .line 3
    .line 4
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
    instance-of p1, p1, Lcom/ninja/engine/Vp;

    .line 7
    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    sget-object p1, Lcom/ninja/engine/OooOo0;->OooO0o:Lcom/ninja/engine/dx;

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
    .locals 1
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
    check-cast v0, Lcom/ninja/engine/Vp;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/Vp;->o0000OOO(Lcom/ninja/engine/OoO00$OooO0Oo;)Lcom/ninja/engine/dx;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    sget-object p1, Lcom/ninja/engine/OOO000;->OooO00o:Ljava/lang/Object;

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    sget-object v0, Lcom/ninja/engine/o0oO0Ooo;->OooO0O0:Ljava/lang/Object;

    .line 15
    .line 16
    if-ne p1, v0, :cond_1

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_1
    const/4 p1, 0x0

    .line 20
    return-object p1
.end method

.method public OooOO0O(Lcom/ninja/engine/OoO00;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lcom/ninja/engine/Vp;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/Vp;->o0000OOo()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
