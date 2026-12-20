.class public final Lcom/ninja/engine/OooOo00$OooO0OO;
.super Lcom/ninja/engine/OooOo00$OooO0O0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/OooOo00;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0OO"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/OooOo00$OooO0O0<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public final OooOo:Lcom/ninja/engine/oo0OO00;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00<",
            "TE;",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0o00o00;ILcom/ninja/engine/oo0OO00;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o0o00o00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0o00o00<",
            "Ljava/lang/Object;",
            ">;I",
            "Lcom/ninja/engine/oo0OO00<",
            "-TE;",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/OooOo00$OooO0O0;-><init>(Lcom/ninja/engine/o0o00o00;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/ninja/engine/OooOo00$OooO0OO;->OooOo:Lcom/ninja/engine/oo0OO00;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public o0000OO0(Ljava/lang/Object;)Lcom/ninja/engine/oo0OO00;
    .locals 2
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Lcom/ninja/engine/oo0OO00<",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OooOo00$OooO0OO;->OooOo:Lcom/ninja/engine/oo0OO00;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/OooOo00$OooO0O0;->OooOo0O:Lcom/ninja/engine/o0o00o00;

    .line 4
    .line 5
    invoke-interface {v1}, Lcom/ninja/engine/oOo00OOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, p1, v1}, Lcom/ninja/engine/ec;->OooO00o(Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oo0OO00;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
