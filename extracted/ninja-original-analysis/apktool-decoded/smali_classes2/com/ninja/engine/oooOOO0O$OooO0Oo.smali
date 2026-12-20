.class public final Lcom/ninja/engine/oooOOO0O$OooO0Oo;
.super Lcom/ninja/engine/OoO00$OooO0OO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oooOOO0O;->OooooO0(Ljava/lang/Object;Lcom/ninja/engine/Z9;Lcom/ninja/engine/oooOOO0;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLockFreeLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListNode$makeCondAddOp$1\n+ 2 JobSupport.kt\nkotlinx/coroutines/JobSupport\n*L\n1#1,671:1\n524#2:672\n*E\n"
.end annotation


# instance fields
.field public final synthetic OooO0Oo:Lcom/ninja/engine/oooOOO0O;

.field public final synthetic OooO0o0:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/oooOOO0O;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/ninja/engine/oooOOO0O$OooO0Oo;->OooO0Oo:Lcom/ninja/engine/oooOOO0O;

    .line 2
    .line 3
    iput-object p3, p0, Lcom/ninja/engine/oooOOO0O$OooO0Oo;->OooO0o0:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lcom/ninja/engine/OoO00$OooO0OO;-><init>(Lcom/ninja/engine/OoO00;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic OooO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/OoO00;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oooOOO0O$OooO0Oo;->OooOO0O(Lcom/ninja/engine/OoO00;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooOO0O(Lcom/ninja/engine/OoO00;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oooOOO0O$OooO0Oo;->OooO0Oo:Lcom/ninja/engine/oooOOO0O;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/oooOOO0O;->o0000O0O()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/ninja/engine/oooOOO0O$OooO0Oo;->OooO0o0:Ljava/lang/Object;

    .line 8
    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-static {}, Lcom/ninja/engine/OOO0;->OooO00o()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    :goto_0
    return-object p1
.end method
