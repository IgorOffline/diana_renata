grammar DianaRenata;

// The whole language, strings included, is only lowercase a-z, digits 0-9, `_` and whitespace
// (no uppercase, punctuation or comments yet)

file      : function* EOF ;
// Every `di` block is closed by `do <what>`: `do <function name>` (`do main` for gfx_main),
// `do if`, `do close_after`
function  : header DI statement* DO end=ID ;
header    : name=ID                   # plainHeader
          | GFX_MAIN AS title=ID      # gfxHeader
          ;
statement : printLine | valDecl | closeAfter | ifStmt ;
printLine : PRINT_LINE expr ;
valDecl   : VAL ID TO expr ;
ifStmt    : IF cond DI statement* DO IF ;
// Closes the window once `millis` have passed, running the optional body first (gfx_main only)
closeAfter : CLOSE_AFTER millis=MS ( WITH DI statement* DO CLOSE_AFTER )? ;

cond : GFX_KEY EQ key=ID   # keyDownCond   // gfx_key eq key_w
     ;

expr : STR  # strExpr
     | INT  # intExpr
     | ID   # idExpr
     ;

DI          : 'di' ;
DO          : 'do' ;
IF          : 'if' ;
EQ          : 'eq' ;
PRINT_LINE  : 'print_line' ;
VAL         : 'val' ;
TO          : 'to' ;
GFX_MAIN    : 'gfx_main' ;
GFX_KEY     : 'gfx_key' ;
AS          : 'as' ;
CLOSE_AFTER : 'close_after' ;
WITH        : 'with' ;

STR : '"' [a-z0-9_]* '"_str' ;  // e.g. "lorem_ipsum"_str
INT : [0-9]+ ( '_' [0-9]+ )* '_' [iu] ( '8' | '16' | '32' | '64' | '128' | 'size' ) ;
MS  : [0-9]+ ( '_' [0-9]+ )* '_ms' ;  // duration in milliseconds, e.g. 1_250_ms
ID  : [a-z_] [a-z0-9_]* ;
WS  : [ \t\r\n]+ -> skip ;
