.class public Lcom/ninja/engine/o00O0oOO$OooO0Oo$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o00O0oOO$OooO0Oo;-><init>(Lcom/ninja/engine/o00O0oOO$OooO00o;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/o00O0oOO$OooO0Oo;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o00O0oOO$OooO0Oo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o00O0oOO$OooO0Oo$OooO00o;->OooOOoo:Lcom/ninja/engine/o00O0oOO$OooO0Oo;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00O0oOO$OooO0Oo$OooO00o;->OooOOoo:Lcom/ninja/engine/o00O0oOO$OooO0Oo;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    iput-wide v1, v0, Lcom/ninja/engine/o00O0oOO$OooO0Oo;->OooO0Oo:J

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/o00O0oOO$OooO0Oo$OooO00o;->OooOOoo:Lcom/ninja/engine/o00O0oOO$OooO0Oo;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/ninja/engine/o00O0oOO$OooO0OO;->OooO00o:Lcom/ninja/engine/o00O0oOO$OooO00o;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/ninja/engine/o00O0oOO$OooO00o;->OooO00o()V

    .line 14
    .line 15
    .line 16
    return-void
.end method
