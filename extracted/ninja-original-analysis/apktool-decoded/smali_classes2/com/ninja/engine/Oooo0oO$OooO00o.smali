.class public final Lcom/ninja/engine/Oooo0oO$OooO00o;
.super Lcom/ninja/engine/Vp;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Oooo0oO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/Vp;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAbstractChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractChannel.kt\nkotlinx/coroutines/channels/AbstractSendChannel$SendBuffered\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1132:1\n1#2:1133\n*E\n"
.end annotation


# instance fields
.field public final OooOo0O:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TE;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/Vp;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/Oooo0oO$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public o0000O()V
    .locals 0

    .line 1
    return-void
.end method

.method public o0000OO(Lcom/ninja/engine/o0ooOO0O;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o0ooOO0O;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0ooOO0O<",
            "*>;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public o0000OO0()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Oooo0oO$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public o0000OOO(Lcom/ninja/engine/OoO00$OooO0Oo;)Lcom/ninja/engine/dx;
    .locals 1
    .param p1    # Lcom/ninja/engine/OoO00$OooO0Oo;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/o0o00o0O;->OooO0Oo:Lcom/ninja/engine/dx;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO0Oo()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "SendBuffered@"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/ninja/engine/oO0oooo0;->OooO0O0(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const/16 v1, 0x28

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lcom/ninja/engine/Oooo0oO$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const/16 v1, 0x29

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    return-object v0
.end method
