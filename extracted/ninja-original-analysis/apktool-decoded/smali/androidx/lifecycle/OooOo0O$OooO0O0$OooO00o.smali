.class public final Landroidx/lifecycle/OooOo0O$OooO0O0$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/lifecycle/OooOo0O$OooO0O0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation


# static fields
.field public static final synthetic OooO00o:Landroidx/lifecycle/OooOo0O$OooO0O0$OooO00o;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/lifecycle/OooOo0O$OooO0O0$OooO00o;

    invoke-direct {v0}, Landroidx/lifecycle/OooOo0O$OooO0O0$OooO00o;-><init>()V

    sput-object v0, Landroidx/lifecycle/OooOo0O$OooO0O0$OooO00o;->OooO00o:Landroidx/lifecycle/OooOo0O$OooO0O0$OooO00o;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final varargs OooO00o([Lcom/ninja/engine/BG;)Landroidx/lifecycle/OooOo0O$OooO0O0;
    .locals 2
    .param p1    # [Lcom/ninja/engine/BG;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/ninja/engine/BG<",
            "*>;)",
            "Landroidx/lifecycle/OooOo0O$OooO0O0;"
        }
    .end annotation

    .line 1
    const-string v0, "initializers"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/ooOo0oo0;

    .line 7
    .line 8
    array-length v1, p1

    .line 9
    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, [Lcom/ninja/engine/BG;

    .line 14
    .line 15
    invoke-direct {v0, p1}, Lcom/ninja/engine/ooOo0oo0;-><init>([Lcom/ninja/engine/BG;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method
