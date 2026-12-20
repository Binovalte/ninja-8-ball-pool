.class public final Landroidx/lifecycle/OooOOoo$OooO0Oo;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO00;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/lifecycle/OooOOoo;->OooO0o0(Lcom/ninja/engine/GG;)Lcom/ninja/engine/go;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/O000OO0O;",
        "Lcom/ninja/engine/oo0OO00<",
        "Lcom/ninja/engine/oO0o0o0;",
        "Lcom/ninja/engine/go;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooOo00:Landroidx/lifecycle/OooOOoo$OooO0Oo;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/lifecycle/OooOOoo$OooO0Oo;

    invoke-direct {v0}, Landroidx/lifecycle/OooOOoo$OooO0Oo;-><init>()V

    sput-object v0, Landroidx/lifecycle/OooOOoo$OooO0Oo;->OooOo00:Landroidx/lifecycle/OooOOoo$OooO0Oo;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, v0}, Lcom/ninja/engine/O000OO0O;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final OooO0OO(Lcom/ninja/engine/oO0o0o0;)Lcom/ninja/engine/go;
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0o0o0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, "$this$initializer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lcom/ninja/engine/go;

    .line 7
    .line 8
    invoke-direct {p1}, Lcom/ninja/engine/go;-><init>()V

    .line 9
    .line 10
    .line 11
    return-object p1
.end method

.method public bridge synthetic OooOoO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/oO0o0o0;

    invoke-virtual {p0, p1}, Landroidx/lifecycle/OooOOoo$OooO0Oo;->OooO0OO(Lcom/ninja/engine/oO0o0o0;)Lcom/ninja/engine/go;

    move-result-object p1

    return-object p1
.end method
