.class public final Lcom/ninja/engine/oOO0O0O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/bq;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/bq<",
        "Lcom/ninja/engine/ooOoOoo;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooO00o:Ljava/lang/CharSequence;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooO0O0:I

.field public final OooO0OO:I

.field public final OooO0Oo:Lcom/ninja/engine/oo0OO0oo;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO0oo<",
            "Ljava/lang/CharSequence;",
            "Ljava/lang/Integer;",
            "Lcom/ninja/engine/kd<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/CharSequence;IILcom/ninja/engine/oo0OO0oo;)V
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            "II",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Ljava/lang/CharSequence;",
            "-",
            "Ljava/lang/Integer;",
            "Lcom/ninja/engine/kd<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "input"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "getNextMatch"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/ninja/engine/oOO0O0O;->OooO00o:Ljava/lang/CharSequence;

    .line 15
    .line 16
    iput p2, p0, Lcom/ninja/engine/oOO0O0O;->OooO0O0:I

    .line 17
    .line 18
    iput p3, p0, Lcom/ninja/engine/oOO0O0O;->OooO0OO:I

    .line 19
    .line 20
    iput-object p4, p0, Lcom/ninja/engine/oOO0O0O;->OooO0Oo:Lcom/ninja/engine/oo0OO0oo;

    .line 21
    .line 22
    return-void
.end method

.method public static final synthetic OooO0OO(Lcom/ninja/engine/oOO0O0O;)Lcom/ninja/engine/oo0OO0oo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/oOO0O0O;->OooO0Oo:Lcom/ninja/engine/oo0OO0oo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic OooO0Oo(Lcom/ninja/engine/oOO0O0O;)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/oOO0O0O;->OooO00o:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic OooO0o(Lcom/ninja/engine/oOO0O0O;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/oOO0O0O;->OooO0O0:I

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic OooO0o0(Lcom/ninja/engine/oOO0O0O;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/oOO0O0O;->OooO0OO:I

    .line 2
    .line 3
    return p0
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
            "Lcom/ninja/engine/ooOoOoo;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oOO0O0O$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/oOO0O0O$OooO00o;-><init>(Lcom/ninja/engine/oOO0O0O;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
