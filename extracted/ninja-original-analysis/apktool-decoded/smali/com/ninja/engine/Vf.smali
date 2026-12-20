.class public final Lcom/ninja/engine/Vf;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x16
.end annotation


# static fields
.field public static final OooO00o:Lcom/ninja/engine/Vf;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/Vf;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Vf;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/Vf;->OooO00o:Lcom/ninja/engine/Vf;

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

.method public static final OooO00o(Landroid/os/PersistableBundle;Ljava/lang/String;Z)V
    .locals 0
    .param p0    # Landroid/os/PersistableBundle;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Landroid/os/PersistableBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final OooO0O0(Landroid/os/PersistableBundle;Ljava/lang/String;[Z)V
    .locals 0
    .param p0    # Landroid/os/PersistableBundle;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # [Z
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Landroid/os/PersistableBundle;->putBooleanArray(Ljava/lang/String;[Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
