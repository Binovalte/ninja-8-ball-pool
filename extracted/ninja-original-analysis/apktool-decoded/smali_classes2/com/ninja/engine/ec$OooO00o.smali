.class public final Lcom/ninja/engine/ec$OooO00o;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO00;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/ec;->OooO00o(Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oo0OO00;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/O000OO0O;",
        "Lcom/ninja/engine/oo0OO00<",
        "Ljava/lang/Throwable;",
        "Lcom/ninja/engine/hE;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooOo0:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TE;"
        }
    .end annotation
.end field

.field public final synthetic OooOo00:Lcom/ninja/engine/oo0OO00;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00<",
            "TE;",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic OooOo0O:Lcom/ninja/engine/oO0OoO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;Lcom/ninja/engine/oO0OoO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO00<",
            "-TE;",
            "Lcom/ninja/engine/hE;",
            ">;TE;",
            "Lcom/ninja/engine/oO0OoO;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ec$OooO00o;->OooOo00:Lcom/ninja/engine/oo0OO00;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/ec$OooO00o;->OooOo0:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/ec$OooO00o;->OooOo0O:Lcom/ninja/engine/oO0OoO;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lcom/ninja/engine/O000OO0O;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final OooO0OO(Ljava/lang/Throwable;)V
    .locals 2
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/ec$OooO00o;->OooOo00:Lcom/ninja/engine/oo0OO00;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/ec$OooO00o;->OooOo0:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/ninja/engine/ec$OooO00o;->OooOo0O:Lcom/ninja/engine/oO0OoO;

    .line 6
    .line 7
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/ec;->OooO0O0(Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;Lcom/ninja/engine/oO0OoO;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public bridge synthetic OooOoO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/ec$OooO00o;->OooO0OO(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 7
    .line 8
    return-object p1
.end method
