.class public final Lcom/ninja/engine/oOoo00;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oOoo00$OooO0Oo;,
        Lcom/ninja/engine/oOoo00$OooO0oO;,
        Lcom/ninja/engine/oOoo00$OooO0o0;,
        Lcom/ninja/engine/oOoo00$OooO0o;
    }
.end annotation


# static fields
.field public static final OooO00o:Ljava/lang/String; = "FactoryPools"

.field public static final OooO0O0:I = 0x14

.field public static final OooO0OO:Lcom/ninja/engine/oOoo00$OooO0oO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oOoo00$OooO0oO<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/oOoo00$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oOoo00$OooO00o;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/oOoo00;->OooO0OO:Lcom/ninja/engine/oOoo00$OooO0oO;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO00o(Lcom/ninja/engine/Ag$OooO00o;Lcom/ninja/engine/oOoo00$OooO0Oo;)Lcom/ninja/engine/Ag$OooO00o;
    .locals 1
    .param p0    # Lcom/ninja/engine/Ag$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oOoo00$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/ninja/engine/oOoo00$OooO0o;",
            ">(",
            "Lcom/ninja/engine/Ag$OooO00o<",
            "TT;>;",
            "Lcom/ninja/engine/oOoo00$OooO0Oo<",
            "TT;>;)",
            "Lcom/ninja/engine/Ag$OooO00o<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/oOoo00;->OooO0OO()Lcom/ninja/engine/oOoo00$OooO0oO;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, p1, v0}, Lcom/ninja/engine/oOoo00;->OooO0O0(Lcom/ninja/engine/Ag$OooO00o;Lcom/ninja/engine/oOoo00$OooO0Oo;Lcom/ninja/engine/oOoo00$OooO0oO;)Lcom/ninja/engine/Ag$OooO00o;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static OooO0O0(Lcom/ninja/engine/Ag$OooO00o;Lcom/ninja/engine/oOoo00$OooO0Oo;Lcom/ninja/engine/oOoo00$OooO0oO;)Lcom/ninja/engine/Ag$OooO00o;
    .locals 1
    .param p0    # Lcom/ninja/engine/Ag$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oOoo00$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOoo00$OooO0oO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/Ag$OooO00o<",
            "TT;>;",
            "Lcom/ninja/engine/oOoo00$OooO0Oo<",
            "TT;>;",
            "Lcom/ninja/engine/oOoo00$OooO0oO<",
            "TT;>;)",
            "Lcom/ninja/engine/Ag$OooO00o<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oOoo00$OooO0o0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/ninja/engine/oOoo00$OooO0o0;-><init>(Lcom/ninja/engine/Ag$OooO00o;Lcom/ninja/engine/oOoo00$OooO0Oo;Lcom/ninja/engine/oOoo00$OooO0oO;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static OooO0OO()Lcom/ninja/engine/oOoo00$OooO0oO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Lcom/ninja/engine/oOoo00$OooO0oO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oOoo00;->OooO0OO:Lcom/ninja/engine/oOoo00$OooO0oO;

    .line 2
    .line 3
    return-object v0
.end method

.method public static OooO0Oo(ILcom/ninja/engine/oOoo00$OooO0Oo;)Lcom/ninja/engine/Ag$OooO00o;
    .locals 1
    .param p1    # Lcom/ninja/engine/oOoo00$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/ninja/engine/oOoo00$OooO0o;",
            ">(I",
            "Lcom/ninja/engine/oOoo00$OooO0Oo<",
            "TT;>;)",
            "Lcom/ninja/engine/Ag$OooO00o<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Ag$OooO0O0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/Ag$OooO0O0;-><init>(I)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0, p1}, Lcom/ninja/engine/oOoo00;->OooO00o(Lcom/ninja/engine/Ag$OooO00o;Lcom/ninja/engine/oOoo00$OooO0Oo;)Lcom/ninja/engine/Ag$OooO00o;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static OooO0o(ILcom/ninja/engine/oOoo00$OooO0Oo;Lcom/ninja/engine/oOoo00$OooO0oO;)Lcom/ninja/engine/Ag$OooO00o;
    .locals 1
    .param p1    # Lcom/ninja/engine/oOoo00$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOoo00$OooO0oO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/ninja/engine/oOoo00$OooO0o;",
            ">(I",
            "Lcom/ninja/engine/oOoo00$OooO0Oo<",
            "TT;>;",
            "Lcom/ninja/engine/oOoo00$OooO0oO<",
            "TT;>;)",
            "Lcom/ninja/engine/Ag$OooO00o<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Ag$OooO0OO;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/Ag$OooO0OO;-><init>(I)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0, p1, p2}, Lcom/ninja/engine/oOoo00;->OooO0O0(Lcom/ninja/engine/Ag$OooO00o;Lcom/ninja/engine/oOoo00$OooO0Oo;Lcom/ninja/engine/oOoo00$OooO0oO;)Lcom/ninja/engine/Ag$OooO00o;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static OooO0o0(ILcom/ninja/engine/oOoo00$OooO0Oo;)Lcom/ninja/engine/Ag$OooO00o;
    .locals 1
    .param p1    # Lcom/ninja/engine/oOoo00$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/ninja/engine/oOoo00$OooO0o;",
            ">(I",
            "Lcom/ninja/engine/oOoo00$OooO0Oo<",
            "TT;>;)",
            "Lcom/ninja/engine/Ag$OooO00o<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Ag$OooO0OO;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/Ag$OooO0OO;-><init>(I)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0, p1}, Lcom/ninja/engine/oOoo00;->OooO00o(Lcom/ninja/engine/Ag$OooO00o;Lcom/ninja/engine/oOoo00$OooO0Oo;)Lcom/ninja/engine/Ag$OooO00o;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static OooO0oO()Lcom/ninja/engine/Ag$OooO00o;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Lcom/ninja/engine/Ag$OooO00o<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .line 1
    const/16 v0, 0x14

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oOoo00;->OooO0oo(I)Lcom/ninja/engine/Ag$OooO00o;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static OooO0oo(I)Lcom/ninja/engine/Ag$OooO00o;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(I)",
            "Lcom/ninja/engine/Ag$OooO00o<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Ag$OooO0OO;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/Ag$OooO0OO;-><init>(I)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/ninja/engine/oOoo00$OooO0O0;

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/ninja/engine/oOoo00$OooO0O0;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lcom/ninja/engine/oOoo00$OooO0OO;

    .line 12
    .line 13
    invoke-direct {v1}, Lcom/ninja/engine/oOoo00$OooO0OO;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-static {v0, p0, v1}, Lcom/ninja/engine/oOoo00;->OooO0O0(Lcom/ninja/engine/Ag$OooO00o;Lcom/ninja/engine/oOoo00$OooO0Oo;Lcom/ninja/engine/oOoo00$OooO0oO;)Lcom/ninja/engine/Ag$OooO00o;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method
