.class public final Lcom/ninja/engine/jx$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/jx;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/oOO000oo;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/ninja/engine/jx$OooO00o;-><init>()V

    return-void
.end method

.method public static synthetic OooO0OO(Lcom/ninja/engine/jx$OooO00o;IILcom/ninja/engine/oo0OO00;ILjava/lang/Object;)Lcom/ninja/engine/jx;
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    sget-object p3, Lcom/ninja/engine/jx$OooO00o$OooO00o;->OooOo00:Lcom/ninja/engine/jx$OooO00o$OooO00o;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/jx$OooO00o;->OooO0O0(IILcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/jx;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public final OooO00o(II)Lcom/ninja/engine/jx;
    .locals 6
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooOo;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    const/4 v4, 0x4

    .line 2
    const/4 v5, 0x0

    .line 3
    const/4 v3, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move v1, p1

    .line 6
    move v2, p2

    .line 7
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/jx$OooO00o;->OooO0OO(Lcom/ninja/engine/jx$OooO00o;IILcom/ninja/engine/oo0OO00;ILjava/lang/Object;)Lcom/ninja/engine/jx;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final OooO0O0(IILcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/jx;
    .locals 7
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooOo;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Landroid/content/res/Resources;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Lcom/ninja/engine/jx;"
        }
    .end annotation

    .line 1
    const-string v0, "detectDarkMode"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/jx;

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v6, 0x0

    .line 10
    move-object v1, v0

    .line 11
    move v2, p1

    .line 12
    move v3, p2

    .line 13
    move-object v5, p3

    .line 14
    invoke-direct/range {v1 .. v6}, Lcom/ninja/engine/jx;-><init>(IIILcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oOO000oo;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final OooO0Oo(I)Lcom/ninja/engine/jx;
    .locals 7
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    new-instance v6, Lcom/ninja/engine/jx;

    .line 2
    .line 3
    sget-object v4, Lcom/ninja/engine/jx$OooO00o$OooO0O0;->OooOo00:Lcom/ninja/engine/jx$OooO00o$OooO0O0;

    .line 4
    .line 5
    const/4 v5, 0x0

    .line 6
    const/4 v3, 0x2

    .line 7
    move-object v0, v6

    .line 8
    move v1, p1

    .line 9
    move v2, p1

    .line 10
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/jx;-><init>(IIILcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oOO000oo;)V

    .line 11
    .line 12
    .line 13
    return-object v6
.end method

.method public final OooO0o0(II)Lcom/ninja/engine/jx;
    .locals 7
    .param p1    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    new-instance v6, Lcom/ninja/engine/jx;

    .line 2
    .line 3
    sget-object v4, Lcom/ninja/engine/jx$OooO00o$OooO0OO;->OooOo00:Lcom/ninja/engine/jx$OooO00o$OooO0OO;

    .line 4
    .line 5
    const/4 v5, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    move-object v0, v6

    .line 8
    move v1, p1

    .line 9
    move v2, p2

    .line 10
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/jx;-><init>(IIILcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oOO000oo;)V

    .line 11
    .line 12
    .line 13
    return-object v6
.end method
