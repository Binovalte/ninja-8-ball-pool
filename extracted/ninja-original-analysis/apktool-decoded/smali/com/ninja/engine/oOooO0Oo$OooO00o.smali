.class public Lcom/ninja/engine/oOooO0Oo$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/H6;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOooO0Oo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Data:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/H6<",
        "Ljava/io/File;",
        "TData;>;"
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oOooO0Oo$OooO0Oo;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oOooO0Oo$OooO0Oo<",
            "TData;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOooO0Oo$OooO0Oo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOooO0Oo$OooO0Oo<",
            "TData;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/oOooO0Oo$OooO00o;->OooO00o:Lcom/ninja/engine/oOooO0Oo$OooO0Oo;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final OooO0Oo()V
    .locals 0

    .line 1
    return-void
.end method

.method public final OooO0o0(Lcom/ninja/engine/B7;)Lcom/ninja/engine/G6;
    .locals 1
    .param p1    # Lcom/ninja/engine/B7;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/B7;",
            ")",
            "Lcom/ninja/engine/G6<",
            "Ljava/io/File;",
            "TData;>;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/ninja/engine/oOooO0Oo;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/oOooO0Oo$OooO00o;->OooO00o:Lcom/ninja/engine/oOooO0Oo$OooO0Oo;

    .line 4
    .line 5
    invoke-direct {p1, v0}, Lcom/ninja/engine/oOooO0Oo;-><init>(Lcom/ninja/engine/oOooO0Oo$OooO0Oo;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method
