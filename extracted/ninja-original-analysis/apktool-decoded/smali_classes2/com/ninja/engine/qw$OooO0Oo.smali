.class public final Lcom/ninja/engine/qw$OooO0Oo;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO00;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/qw;->o00o0o0O(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Lcom/ninja/engine/bq;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/O000OO0O;",
        "Lcom/ninja/engine/oo0OO00<",
        "Lcom/ninja/engine/ooOoOoo;",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooOo00:Ljava/lang/CharSequence;


# direct methods
.method public constructor <init>(Ljava/lang/CharSequence;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/qw$OooO0Oo;->OooOo00:Ljava/lang/CharSequence;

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
.method public final OooO0OO(Lcom/ninja/engine/ooOoOoo;)Ljava/lang/String;
    .locals 1
    .param p1    # Lcom/ninja/engine/ooOoOoo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/qw$OooO0Oo;->OooOo00:Ljava/lang/CharSequence;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lcom/ninja/engine/qw;->o00oO00O(Ljava/lang/CharSequence;Lcom/ninja/engine/ooOoOoo;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public bridge synthetic OooOoO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/ooOoOoo;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/qw$OooO0Oo;->OooO0OO(Lcom/ninja/engine/ooOoOoo;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
