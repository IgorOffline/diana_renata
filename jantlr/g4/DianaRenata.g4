grammar DianaRenata;

file      : function* EOF ;
function  : name=ID DI statement* DO end=ID ;
statement : printLine | valDecl ;
printLine : PRINT_LINE expr ;
valDecl   : VAL ID TO expr ;

expr : STR  # strExpr
     | INT  # intExpr
     | ID   # idExpr
     ;

DI         : 'di' ;
DO         : 'do' ;
PRINT_LINE : 'print_line' ;
VAL        : 'val' ;
TO         : 'to' ;

STR : '"' ( ~["\\\r\n] | '\\' . )* '"_str' ;
INT : [0-9]+ '_' [iu] ( '8' | '16' | '32' | '64' | '128' | 'size' ) ;
ID  : [a-zA-Z_] [a-zA-Z0-9_]* ;
WS  : [ \t\r\n]+ -> skip ;
