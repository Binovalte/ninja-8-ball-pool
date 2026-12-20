.class public abstract Lcom/ninja/engine/o0Oo0OoO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    api = 0x23
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0Oo0OoO$OooO00o;,
        Lcom/ninja/engine/o0Oo0OoO$OooO0O0;,
        Lcom/ninja/engine/o0Oo0OoO$OooO0OO;
    }
.end annotation


# static fields
.field public static final OooO0O0:Lcom/ninja/engine/o0Oo0OoO$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0OO:Lcom/ninja/engine/o0Oo0OoO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field

.field public static final OooO0Oo:Lcom/ninja/engine/o0Oo0OoO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field


# instance fields
.field public final OooO00o:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/o0Oo0OoO$OooO00o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/ninja/engine/o0Oo0OoO$OooO00o;-><init>(Lcom/ninja/engine/oOO000oo;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/ninja/engine/o0Oo0OoO;->OooO0O0:Lcom/ninja/engine/o0Oo0OoO$OooO00o;

    .line 8
    .line 9
    new-instance v0, Lcom/ninja/engine/o0Oo0OoO$OooO0O0;

    .line 10
    .line 11
    invoke-direct {v0}, Lcom/ninja/engine/o0Oo0OoO$OooO0O0;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/ninja/engine/o0Oo0OoO;->OooO0OO:Lcom/ninja/engine/o0Oo0OoO;

    .line 15
    .line 16
    new-instance v0, Lcom/ninja/engine/o0Oo0OoO$OooO0OO;

    .line 17
    .line 18
    invoke-direct {v0}, Lcom/ninja/engine/o0Oo0OoO$OooO0OO;-><init>()V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lcom/ninja/engine/o0Oo0OoO;->OooO0Oo:Lcom/ninja/engine/o0Oo0OoO;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/ninja/engine/o0Oo0OoO;->OooO00o:I

    return-void
.end method

.method public synthetic constructor <init>(ILcom/ninja/engine/oOO000oo;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/ninja/engine/o0Oo0OoO;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final OooO00o()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0Oo0OoO;->OooO00o:I

    .line 2
    .line 3
    return v0
.end method
