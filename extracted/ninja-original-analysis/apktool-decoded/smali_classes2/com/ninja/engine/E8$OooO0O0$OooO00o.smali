.class public final Lcom/ninja/engine/E8$OooO0O0$OooO00o;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO00;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/E8$OooO0O0;->o0000O()V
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
.field public final synthetic OooOo0:Lcom/ninja/engine/E8$OooO0O0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/E8$OooO0O0<",
            "TR;>;"
        }
    .end annotation
.end field

.field public final synthetic OooOo00:Lcom/ninja/engine/E8;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/E8;Lcom/ninja/engine/E8$OooO0O0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/E8;",
            "Lcom/ninja/engine/E8$OooO0O0<",
            "TR;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/E8$OooO0O0$OooO00o;->OooOo00:Lcom/ninja/engine/E8;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/E8$OooO0O0$OooO00o;->OooOo0:Lcom/ninja/engine/E8$OooO0O0;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lcom/ninja/engine/O000OO0O;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final OooO0OO(Ljava/lang/Throwable;)V
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/E8$OooO0O0$OooO00o;->OooOo00:Lcom/ninja/engine/E8;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/E8$OooO0O0$OooO00o;->OooOo0:Lcom/ninja/engine/E8$OooO0O0;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/ninja/engine/E8$OooO0OO;->OooOo0O:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lcom/ninja/engine/E8;->OooO0Oo(Ljava/lang/Object;)V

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/E8$OooO0O0$OooO00o;->OooO0OO(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 7
    .line 8
    return-object p1
.end method
