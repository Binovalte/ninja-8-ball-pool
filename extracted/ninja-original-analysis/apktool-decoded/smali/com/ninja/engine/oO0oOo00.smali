.class public Lcom/ninja/engine/oO0oOo00;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oOO0oo0$OooO0O0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<DataType:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oOO0oo0$OooO0O0;"
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oOo0000;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oOo0000<",
            "TDataType;>;"
        }
    .end annotation
.end field

.field public final OooO0O0:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TDataType;"
        }
    .end annotation
.end field

.field public final OooO0OO:Lcom/ninja/engine/Bc;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOo0000;Ljava/lang/Object;Lcom/ninja/engine/Bc;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo0000<",
            "TDataType;>;TDataType;",
            "Lcom/ninja/engine/Bc;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/oO0oOo00;->OooO00o:Lcom/ninja/engine/oOo0000;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/oO0oOo00;->OooO0O0:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/ninja/engine/oO0oOo00;->OooO0OO:Lcom/ninja/engine/Bc;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public OooO00o(Ljava/io/File;)Z
    .locals 3
    .param p1    # Ljava/io/File;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0oOo00;->OooO00o:Lcom/ninja/engine/oOo0000;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/oO0oOo00;->OooO0O0:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/oO0oOo00;->OooO0OO:Lcom/ninja/engine/Bc;

    .line 6
    .line 7
    invoke-interface {v0, v1, p1, v2}, Lcom/ninja/engine/oOo0000;->OooO0O0(Ljava/lang/Object;Ljava/io/File;Lcom/ninja/engine/Bc;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method
