.class public final enum Landroidx/lifecycle/OooO0oo$OooO0O0;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/lifecycle/OooO0oo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "OooO0O0"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Landroidx/lifecycle/OooO0oo$OooO0O0;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum OooOOoo:Landroidx/lifecycle/OooO0oo$OooO0O0;

.field public static final synthetic OooOo:[Landroidx/lifecycle/OooO0oo$OooO0O0;

.field public static final enum OooOo0:Landroidx/lifecycle/OooO0oo$OooO0O0;

.field public static final enum OooOo00:Landroidx/lifecycle/OooO0oo$OooO0O0;

.field public static final enum OooOo0O:Landroidx/lifecycle/OooO0oo$OooO0O0;

.field public static final enum OooOo0o:Landroidx/lifecycle/OooO0oo$OooO0O0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Landroidx/lifecycle/OooO0oo$OooO0O0;

    const-string v1, "DESTROYED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Landroidx/lifecycle/OooO0oo$OooO0O0;-><init>(Ljava/lang/String;I)V

    sput-object v0, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOOoo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    new-instance v0, Landroidx/lifecycle/OooO0oo$OooO0O0;

    const-string v1, "INITIALIZED"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Landroidx/lifecycle/OooO0oo$OooO0O0;-><init>(Ljava/lang/String;I)V

    sput-object v0, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo00:Landroidx/lifecycle/OooO0oo$OooO0O0;

    new-instance v0, Landroidx/lifecycle/OooO0oo$OooO0O0;

    const-string v1, "CREATED"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Landroidx/lifecycle/OooO0oo$OooO0O0;-><init>(Ljava/lang/String;I)V

    sput-object v0, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo0:Landroidx/lifecycle/OooO0oo$OooO0O0;

    new-instance v0, Landroidx/lifecycle/OooO0oo$OooO0O0;

    const-string v1, "STARTED"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Landroidx/lifecycle/OooO0oo$OooO0O0;-><init>(Ljava/lang/String;I)V

    sput-object v0, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo0O:Landroidx/lifecycle/OooO0oo$OooO0O0;

    new-instance v0, Landroidx/lifecycle/OooO0oo$OooO0O0;

    const-string v1, "RESUMED"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Landroidx/lifecycle/OooO0oo$OooO0O0;-><init>(Ljava/lang/String;I)V

    sput-object v0, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo0o:Landroidx/lifecycle/OooO0oo$OooO0O0;

    invoke-static {}, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooO0OO()[Landroidx/lifecycle/OooO0oo$OooO0O0;

    move-result-object v0

    sput-object v0, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo:[Landroidx/lifecycle/OooO0oo$OooO0O0;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static final synthetic OooO0OO()[Landroidx/lifecycle/OooO0oo$OooO0O0;
    .locals 3

    .line 1
    const/4 v0, 0x5

    new-array v0, v0, [Landroidx/lifecycle/OooO0oo$OooO0O0;

    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOOoo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo00:Landroidx/lifecycle/OooO0oo$OooO0O0;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo0:Landroidx/lifecycle/OooO0oo$OooO0O0;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo0O:Landroidx/lifecycle/OooO0oo$OooO0O0;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo0o:Landroidx/lifecycle/OooO0oo$OooO0O0;

    const/4 v2, 0x4

    aput-object v1, v0, v2

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Landroidx/lifecycle/OooO0oo$OooO0O0;
    .locals 1

    const-class v0, Landroidx/lifecycle/OooO0oo$OooO0O0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Landroidx/lifecycle/OooO0oo$OooO0O0;

    return-object p0
.end method

.method public static values()[Landroidx/lifecycle/OooO0oo$OooO0O0;
    .locals 1

    sget-object v0, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo:[Landroidx/lifecycle/OooO0oo$OooO0O0;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Landroidx/lifecycle/OooO0oo$OooO0O0;

    return-object v0
.end method


# virtual methods
.method public final OooO0Oo(Landroidx/lifecycle/OooO0oo$OooO0O0;)Z
    .locals 1
    .param p1    # Landroidx/lifecycle/OooO0oo$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "state"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result p1

    if-ltz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method
