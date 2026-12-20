.class public final Lcom/ninja/engine/oOooOoOO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/bq;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/bq<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/bq;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/bq<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final OooO0O0:Z

.field public final OooO0OO:Lcom/ninja/engine/oo0OO00;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00<",
            "TT;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/bq;ZLcom/ninja/engine/oo0OO00;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/bq;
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
            "Lcom/ninja/engine/bq<",
            "+TT;>;Z",
            "Lcom/ninja/engine/oo0OO00<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "sequence"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "predicate"

    invoke-static {p3, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oOooOoOO;->OooO00o:Lcom/ninja/engine/bq;

    iput-boolean p2, p0, Lcom/ninja/engine/oOooOoOO;->OooO0O0:Z

    iput-object p3, p0, Lcom/ninja/engine/oOooOoOO;->OooO0OO:Lcom/ninja/engine/oo0OO00;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/bq;ZLcom/ninja/engine/oo0OO00;ILcom/ninja/engine/oOO000oo;)V
    .locals 0

    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_0

    const/4 p2, 0x1

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/oOooOoOO;-><init>(Lcom/ninja/engine/bq;ZLcom/ninja/engine/oo0OO00;)V

    return-void
.end method

.method public static final synthetic OooO0OO(Lcom/ninja/engine/oOooOoOO;)Lcom/ninja/engine/oo0OO00;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/oOooOoOO;->OooO0OO:Lcom/ninja/engine/oo0OO00;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic OooO0Oo(Lcom/ninja/engine/oOooOoOO;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/ninja/engine/oOooOoOO;->OooO0O0:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic OooO0o0(Lcom/ninja/engine/oOooOoOO;)Lcom/ninja/engine/bq;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/oOooOoOO;->OooO00o:Lcom/ninja/engine/bq;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oOooOoOO$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/oOooOoOO$OooO00o;-><init>(Lcom/ninja/engine/oOooOoOO;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
