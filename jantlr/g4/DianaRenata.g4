grammar DianaRenata;

file      : function* EOF ;
function  : name=ID DI statement* DO end=ID ;
statement : printLine ;
printLine : PRINT_LINE STR ;

DI         : 'di' ;
DO         : 'do' ;
PRINT_LINE : 'print_line' ;

STR : '"' ( ~["\\\r\n] | '\\' . )* '"_str' ;
ID  : [a-zA-Z_] [a-zA-Z0-9_]* ;
WS  : [ \t\r\n]+ -> skip ;
