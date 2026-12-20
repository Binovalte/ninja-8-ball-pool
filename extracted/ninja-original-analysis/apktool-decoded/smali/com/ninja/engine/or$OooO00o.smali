.class public final Lcom/ninja/engine/or$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/or;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/or$OooO00o$OooO00o;
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static OooO0O0:Lcom/ninja/engine/or$OooO00o;


# instance fields
.field public final OooO00o:Lcom/ninja/engine/or$OooO00o$OooO00o;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/or$OooO00o$OooO00o;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/ninja/engine/or$OooO00o$OooO00o;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/or$OooO00o;->OooO00o:Lcom/ninja/engine/or$OooO00o$OooO00o;

    .line 10
    .line 11
    return-void
.end method

.method public static OooO0O0()Lcom/ninja/engine/or$OooO00o;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/or$OooO00o;->OooO0O0:Lcom/ninja/engine/or$OooO00o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/or$OooO00o;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/ninja/engine/or$OooO00o;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/ninja/engine/or$OooO00o;->OooO0O0:Lcom/ninja/engine/or$OooO00o;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/ninja/engine/or$OooO00o;->OooO0O0:Lcom/ninja/engine/or$OooO00o;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public OooO00o(Landroid/content/SharedPreferences$Editor;)V
    .locals 1
    .param p1    # Landroid/content/SharedPreferences$Editor;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/or$OooO00o;->OooO00o:Lcom/ninja/engine/or$OooO00o$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/or$OooO00o$OooO00o;->OooO00o(Landroid/content/SharedPreferences$Editor;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
