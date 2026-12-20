.class public Lcom/google/android/material/bottomappbar/BottomAppBar$OooO0o0;
.super Lcom/google/android/material/floatingactionbutton/FloatingActionButton$OooO0O0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/bottomappbar/BottomAppBar;->o0000O00(ILjava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:I

.field public final synthetic OooO0O0:Lcom/google/android/material/bottomappbar/BottomAppBar;


# direct methods
.method public constructor <init>(Lcom/google/android/material/bottomappbar/BottomAppBar;I)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/bottomappbar/BottomAppBar$OooO0o0;->OooO0O0:Lcom/google/android/material/bottomappbar/BottomAppBar;

    iput p2, p0, Lcom/google/android/material/bottomappbar/BottomAppBar$OooO0o0;->OooO00o:I

    invoke-direct {p0}, Lcom/google/android/material/floatingactionbutton/FloatingActionButton$OooO0O0;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/google/android/material/floatingactionbutton/FloatingActionButton;)V
    .locals 2
    .param p1    # Lcom/google/android/material/floatingactionbutton/FloatingActionButton;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/google/android/material/bottomappbar/BottomAppBar$OooO0o0;->OooO0O0:Lcom/google/android/material/bottomappbar/BottomAppBar;

    iget v1, p0, Lcom/google/android/material/bottomappbar/BottomAppBar$OooO0o0;->OooO00o:I

    invoke-static {v0, v1}, Lcom/google/android/material/bottomappbar/BottomAppBar;->o00o0O(Lcom/google/android/material/bottomappbar/BottomAppBar;I)F

    move-result v0

    invoke-virtual {p1, v0}, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;->setTranslationX(F)V

    new-instance v0, Lcom/google/android/material/bottomappbar/BottomAppBar$OooO0o0$OooO00o;

    invoke-direct {v0, p0}, Lcom/google/android/material/bottomappbar/BottomAppBar$OooO0o0$OooO00o;-><init>(Lcom/google/android/material/bottomappbar/BottomAppBar$OooO0o0;)V

    invoke-virtual {p1, v0}, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;->OooOoOO(Lcom/google/android/material/floatingactionbutton/FloatingActionButton$OooO0O0;)V

    return-void
.end method
