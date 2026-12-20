.class public final Lcom/ninja/engine/Pu;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oO0o0O;


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/oO0o0O;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public final OooOo00:Ljava/lang/StackTraceElement;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0o0O;Ljava/lang/StackTraceElement;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0o0O;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Ljava/lang/StackTraceElement;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/Pu;->OooOOoo:Lcom/ninja/engine/oO0o0O;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/Pu;->OooOo00:Ljava/lang/StackTraceElement;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooOo00()Lcom/ninja/engine/oO0o0O;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Pu;->OooOOoo:Lcom/ninja/engine/oO0o0O;

    .line 2
    .line 3
    return-object v0
.end method

.method public Oooo0OO()Ljava/lang/StackTraceElement;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Pu;->OooOo00:Ljava/lang/StackTraceElement;

    .line 2
    .line 3
    return-object v0
.end method
