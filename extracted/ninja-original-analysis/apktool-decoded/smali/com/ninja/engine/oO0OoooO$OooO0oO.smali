.class public Lcom/ninja/engine/oO0OoooO$OooO0oO;
.super Lcom/ninja/engine/oO0OoooO$OooO00o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oO0OoooO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0oO"
.end annotation


# instance fields
.field public final synthetic OooO0o:Lcom/ninja/engine/oO0OoooO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0OoooO;Lcom/ninja/engine/oO0OoooO$OooO0oo;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO0OoooO$OooO0oO;->OooO0o:Lcom/ninja/engine/oO0OoooO;

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-static {p2}, Lcom/ninja/engine/oO0OoooO$OooO0o;->valueOf(Ljava/lang/String;)Lcom/ninja/engine/oO0OoooO$OooO0o;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/oO0OoooO$OooO00o;-><init>(Lcom/ninja/engine/oO0OoooO;Lcom/ninja/engine/oO0OoooO$OooO0o;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
