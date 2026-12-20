.class public final Lcom/ninja/engine/Oooo0oO$OooO0o0;
.super Lcom/ninja/engine/OoO00$OooO0OO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/Oooo0oO;->OooOOO0(Lcom/ninja/engine/Vp;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLockFreeLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListNode$makeCondAddOp$1\n+ 2 AbstractChannel.kt\nkotlinx/coroutines/channels/AbstractSendChannel\n*L\n1#1,671:1\n255#2:672\n*E\n"
.end annotation


# instance fields
.field public final synthetic OooO0Oo:Lcom/ninja/engine/Oooo0oO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/Oooo0oO;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/ninja/engine/Oooo0oO$OooO0o0;->OooO0Oo:Lcom/ninja/engine/Oooo0oO;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/ninja/engine/OoO00$OooO0OO;-><init>(Lcom/ninja/engine/OoO00;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic OooO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/OoO00;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Oooo0oO$OooO0o0;->OooOO0O(Lcom/ninja/engine/OoO00;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooOO0O(Lcom/ninja/engine/OoO00;)Ljava/lang/Object;
    .locals 0
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/Oooo0oO$OooO0o0;->OooO0Oo:Lcom/ninja/engine/Oooo0oO;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/Oooo0oO;->Oooo000()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-static {}, Lcom/ninja/engine/OOO0;->OooO00o()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :goto_0
    return-object p1
.end method
