.class public final Lcom/ninja/engine/i1$OooO0O0$OooO00o;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO00;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/i1$OooO0O0;->iterator()Ljava/util/Iterator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/O000OO0O;",
        "Lcom/ninja/engine/oo0OO00<",
        "Ljava/lang/Integer;",
        "Lcom/ninja/engine/e1;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooOo00:Lcom/ninja/engine/i1$OooO0O0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/i1$OooO0O0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/i1$OooO0O0$OooO00o;->OooOo00:Lcom/ninja/engine/i1$OooO0O0;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lcom/ninja/engine/O000OO0O;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final OooO0OO(I)Lcom/ninja/engine/e1;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/i1$OooO0O0$OooO00o;->OooOo00:Lcom/ninja/engine/i1$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/i1$OooO0O0;->get(I)Lcom/ninja/engine/e1;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic OooOoO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/ninja/engine/i1$OooO0O0$OooO00o;->OooO0OO(I)Lcom/ninja/engine/e1;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
