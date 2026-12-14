grammar DianaRenata;

file      : function* EOF ;
function  : header DI statement* DO end=ID ;
header    : name=ID                   # plainHeader
          | GFX_MAIN AS title=ID      # gfxHeader
          ;
statement : printLine | valDecl | closeAfter ;
printLine : PRINT_LINE expr ;
valDecl   : VAL ID TO expr ;
// Runs the body once `millis` have passed, then closes the window (gfx_main only)
closeAfter : CLOSE_AFTER millis=MS WITH DI statement* DO CLOSE_AFTER ;

expr : STR  # strExpr
     | INT  # intExpr
     | ID   # idExpr
     ;

DI          : 'di' ;
DO          : 'do' ;
PRINT_LINE  : 'print_line' ;
VAL         : 'val' ;
TO          : 'to' ;
GFX_MAIN    : 'gfx_main' ;
AS          : 'as' ;
CLOSE_AFTER : 'close_after' ;
WITH        : 'with' ;

STR : '"' ( ~["\\\r\n] | '\\' . )* '"_str' ;
INT : [0-9]+ ( '_' [0-9]+ )* '_' [iu] ( '8' | '16' | '32' | '64' | '128' | 'size' ) ;
MS  : [0-9]+ ( '_' [0-9]+ )* '_ms' ;  // duration in milliseconds, e.g. 1_250_ms
ID  : [a-zA-Z_] [a-zA-Z0-9_]* ;
WS  : [ \t\r\n]+ -> skip ;
