grammar DianaRenata;

file   : number* EOF ;
number : NUMBER ;

NUMBER : [0-9]+ ;
WS     : [ \t\r\n]+ -> skip ;
