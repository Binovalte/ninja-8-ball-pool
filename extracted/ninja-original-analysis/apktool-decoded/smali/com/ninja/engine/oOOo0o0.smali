.class public Lcom/ninja/engine/oOOo0o0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oOOo0o0$OooO0OO;
    }
.end annotation


# static fields
.field public static final OooO0o:Lcom/ninja/engine/oOOo0Ooo$OooO0o0;

.field public static final OooO0o0:Lcom/ninja/engine/oOOo0Ooo$OooO0o;


# instance fields
.field public final OooO00o:I
    .annotation build Lcom/ninja/engine/ww;
    .end annotation
.end field

.field public final OooO0O0:Lcom/ninja/engine/oOOo0Ooo$OooO0o;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0OO:Lcom/ninja/engine/oOOo0Ooo$OooO0o0;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooO0Oo:Ljava/lang/Integer;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/oOOo0o0$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oOOo0o0$OooO00o;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/oOOo0o0;->OooO0o0:Lcom/ninja/engine/oOOo0Ooo$OooO0o;

    .line 7
    .line 8
    new-instance v0, Lcom/ninja/engine/oOOo0o0$OooO0O0;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/ninja/engine/oOOo0o0$OooO0O0;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/ninja/engine/oOOo0o0;->OooO0o:Lcom/ninja/engine/oOOo0Ooo$OooO0o0;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/oOOo0o0$OooO0OO;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lcom/ninja/engine/oOOo0o0$OooO0OO;->OooO00o(Lcom/ninja/engine/oOOo0o0$OooO0OO;)I

    move-result v0

    iput v0, p0, Lcom/ninja/engine/oOOo0o0;->OooO00o:I

    invoke-static {p1}, Lcom/ninja/engine/oOOo0o0$OooO0OO;->OooO0O0(Lcom/ninja/engine/oOOo0o0$OooO0OO;)Lcom/ninja/engine/oOOo0Ooo$OooO0o;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/oOOo0o0;->OooO0O0:Lcom/ninja/engine/oOOo0Ooo$OooO0o;

    invoke-static {p1}, Lcom/ninja/engine/oOOo0o0$OooO0OO;->OooO0OO(Lcom/ninja/engine/oOOo0o0$OooO0OO;)Lcom/ninja/engine/oOOo0Ooo$OooO0o0;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/oOOo0o0;->OooO0OO:Lcom/ninja/engine/oOOo0Ooo$OooO0o0;

    invoke-static {p1}, Lcom/ninja/engine/oOOo0o0$OooO0OO;->OooO0Oo(Lcom/ninja/engine/oOOo0o0$OooO0OO;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {p1}, Lcom/ninja/engine/oOOo0o0$OooO0OO;->OooO0Oo(Lcom/ninja/engine/oOOo0o0$OooO0OO;)Ljava/lang/Integer;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Lcom/ninja/engine/oOOo0o0;->OooO0Oo:Ljava/lang/Integer;

    goto :goto_1

    :cond_0
    invoke-static {p1}, Lcom/ninja/engine/oOOo0o0$OooO0OO;->OooO0o0(Lcom/ninja/engine/oOOo0o0$OooO0OO;)Landroid/graphics/Bitmap;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-static {p1}, Lcom/ninja/engine/oOOo0o0$OooO0OO;->OooO0o0(Lcom/ninja/engine/oOOo0o0$OooO0OO;)Landroid/graphics/Bitmap;

    move-result-object p1

    invoke-static {p1}, Lcom/ninja/engine/oOOo0o0;->OooO0OO(Landroid/graphics/Bitmap;)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_0

    :cond_1
    :goto_1
    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/oOOo0o0$OooO0OO;Lcom/ninja/engine/oOOo0o0$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/ninja/engine/oOOo0o0;-><init>(Lcom/ninja/engine/oOOo0o0$OooO0OO;)V

    return-void
.end method

.method public static synthetic OooO00o()Lcom/ninja/engine/oOOo0Ooo$OooO0o;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/oOOo0o0;->OooO0o0:Lcom/ninja/engine/oOOo0Ooo$OooO0o;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic OooO0O0()Lcom/ninja/engine/oOOo0Ooo$OooO0o0;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/oOOo0o0;->OooO0o:Lcom/ninja/engine/oOOo0Ooo$OooO0o0;

    .line 2
    .line 3
    return-object v0
.end method

.method public static OooO0OO(Landroid/graphics/Bitmap;)I
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v6

    .line 5
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v7

    .line 9
    mul-int v0, v6, v7

    .line 10
    .line 11
    new-array v8, v0, [I

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    const/4 v5, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    move-object v0, p0

    .line 17
    move-object v1, v8

    .line 18
    move v3, v6

    .line 19
    invoke-virtual/range {v0 .. v7}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    .line 20
    .line 21
    .line 22
    const/16 p0, 0x80

    .line 23
    .line 24
    invoke-static {v8, p0}, Lcom/ninja/engine/Ti;->OooO00o([II)Ljava/util/Map;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-static {p0}, Lcom/ninja/engine/Po;->OooO00o(Ljava/util/Map;)Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const/4 v0, 0x0

    .line 33
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Ljava/lang/Integer;

    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    return p0
.end method


# virtual methods
.method public OooO0Oo()Ljava/lang/Integer;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOo0o0;->OooO0Oo:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o()Lcom/ninja/engine/oOOo0Ooo$OooO0o;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOo0o0;->OooO0O0:Lcom/ninja/engine/oOOo0Ooo$OooO0o;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o0()Lcom/ninja/engine/oOOo0Ooo$OooO0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOo0o0;->OooO0OO:Lcom/ninja/engine/oOOo0Ooo$OooO0o0;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oO()I
    .locals 1
    .annotation build Lcom/ninja/engine/ww;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOOo0o0;->OooO00o:I

    .line 2
    .line 3
    return v0
.end method
