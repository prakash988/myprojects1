/*
Test view V_SC_PORTAL_USER

(c) 2009 Baader Computer, Roman Kunovsky
*/
create or replace force view V_SC_PORTAL_USER (
  LOGIN_NAME,
  ID_PORTAL_USER
) as

select 'Ferda', 201
from dual
union
select 'Pytlik', 202
from dual
union
select 'Pooh', 203
from dual
union
select 'Ciprian', 204
from dual
union
/* 10.48.26.24 */
select 'TEST_SEIDLER', 1
from dual
union
select 'TEST_MUSTERMANN', 2
from dual
union
select 'TEST_SUPERGUT', 3
from dual
union
select 'TEST_KRAFT', 4
from dual 
union
select 'BERNERT' ,4472 from dual union
select 'VOLZ' ,3965 from dual union
select 'A.GRANBERG' ,12198 from dual union
select 'RENTERGENT' ,11904 from dual union
select 'STOCK' ,3029 from dual union
select 'PCZIBORRA' ,11806 from dual union
select 'RETTIG' ,16507 from dual union
select 'EHRHARDTM' ,246 from dual union
select 'MORWEISER' ,13316 from dual union
select 'GLATZEL' ,12637 from dual union
select 'WORSCHECH' ,26553 from dual union
select 'HETZE' ,8377 from dual union
select 'SCHICK' ,3955 from dual union
select 'SITTIG' ,2975 from dual union
select 'FROEHNERT' ,12628 from dual union
select 'SEIDLER' ,17123 from dual union
select 'MORCHE' ,2116 from dual union
select 'KRAFT' ,12598 from dual union
select 'SERAFINI' ,12388 from dual union
select 'VOIGT' ,4636 from dual union
select 'MESTER' ,9364 from dual union
select 'WIESEMANN' ,3019 from dual union
select 'INGENHORST' ,12367 from dual union
select 'THEIMER' ,12268 from dual union
select 'LINDERT' ,9257 from dual union
select 'SCHILMANN' ,8843 from dual union
select 'MOHR' ,10951 from dual union
select 'KOEPPE' ,7047 from dual union
select 'PISKUR' ,1294 from dual union
select 'KLOTZSCH' ,1625 from dual union
select 'MULDER' ,2113 from dual union
select 'GOELLNER' ,4363 from dual union
select 'KIRSTEN' ,13068 from dual union
select 'GEHNEN' ,12202 from dual union
select 'PECK' ,16008 from dual union
select 'HEDWIG' ,11250 from dual union
select 'KLEMME' ,8339 from dual union
select 'HILDEBRANDT' ,26634 from dual union
select 'DIETEL' ,12925 from dual union
select 'ZIEGLER' ,11229 from dual union
select 'ALBERS' ,9726 from dual union
select 'TBEER' ,3407 from dual union
select 'BEY' ,11208 from dual union
select 'REINHARDT' ,6932 from dual union
select 'RENIS' ,10486 from dual union
select 'BUELLER' ,9119 from dual union
select 'HOESCHLE' ,15056 from dual union
select 'HESS' ,10645 from dual union
select 'TRUEPSCHUCH' ,13200 from dual union
select 'RLEHMANN' ,13855 from dual union
select 'STUEWED' ,606 from dual union
select 'BOROWSKI' ,12941 from dual union
select 'JAKOVLJEVIC' ,2834 from dual union
select 'STAHLKOPF' ,2963 from dual union
select 'EIGL' ,5029 from dual union
select 'STEPHAN' ,7605 from dual union
select 'ILLGEN' ,14487 from dual union
select 'RGENSSLER' ,2853 from dual union
select 'VAUTH' ,26601 from dual union
select 'BACH' ,13433 from dual union
select 'BBROEMME' ,4816 from dual union
select 'MGUEMPELEIN' ,11638 from dual union
select 'RICHTER' ,7852 from dual union
select 'NAGELSCHMIDT' ,12873 from dual union
select 'NIEMANN' ,5426 from dual union
select 'FRECH' ,9282 from dual union
select 'BALZEREIT' ,6282 from dual union
select 'MAMBAR' ,26596 from dual union
select 'TIMMERBERG' ,2650 from dual union
select 'DE N?VE' ,3051 from dual union
select 'MUELLER' ,26606 from dual union
select 'TRAPP' ,10390 from dual union
select 'TEMBRINK' ,2821 from dual union
select 'RAMLOW' ,992 from dual union
select 'LUTZ' ,1614 from dual union
select 'SSTRATMANN' ,1530 from dual union
select 'KIRCHNER' ,25828 from dual union
select 'STEINFURTH' ,12325 from dual union
select 'RIEF' ,1304 from dual union
select 'KOPP' ,13407 from dual union
select 'KRATZER' ,12102 from dual union
select 'HENSEN' ,2848 from dual union
select 'DOBENECK' ,26575 from dual union
select 'GUT' ,26610 from dual union
select 'SCHOEPFER' ,13458 from dual union
select 'CNEUMAIER' ,16753 from dual union
select 'ROSENBERG' ,26640 from dual union
select 'DWILSTACKE' ,5056 from dual union
select 'FREUND' ,14148 from dual union
select 'JACKERMEIER' ,25023 from dual union
select 'KLINNERT' ,7684 from dual union
select 'WARGA' ,9780 from dual union
select 'GRELLMANN' ,12295 from dual union
select 'LECKIF' ,501 from dual union
select 'TILL' ,7837 from dual union
select 'MEYER' ,2609 from dual union
select 'THOMSCHKE' ,193 from dual union
select 'KOCH' ,1342 from dual union
select 'SZYMANSKI' ,11675 from dual union
select 'RGERWINS' ,7100 from dual union
select 'DASDELEN' ,26637 from dual union
select 'HABECK' ,12626 from dual union
select 'PROELL' ,10400 from dual union
select 'FUCHS' ,3094 from dual union
select 'HEISTER' ,26008 from dual union
select 'LELL' ,8378 from dual union
select 'LINK' ,10939 from dual union
select 'RESTLER' ,485 from dual union
select 'FISCHER' ,11521 from dual union
select 'SAVASTA' ,7633 from dual union
select 'AKRUEGER' ,2944 from dual union
select 'GRUNERT' ,7081 from dual union
select 'SCHWALB' ,9579 from dual union
select 'ASCHULZ' ,16376 from dual union
select 'SCHREIER' ,7644 from dual union
select 'BRANDT' ,13903 from dual union
select 'MARTENS' ,12679 from dual union
select 'HARLES' ,24249 from dual union
select 'ERBACH' ,16611 from dual union
select 'RAU' ,941 from dual union
select 'DEGER' ,11907 from dual union
select 'SCHOLZ' ,26244 from dual union
select 'SZCZEPANSKI' ,11488 from dual union
select 'KPREUSS' ,3327 from dual union
select 'GASZYNSKI' ,26578 from dual union
select 'HIMPEL' ,2008 from dual union
select 'LHIMPEL' ,7976 from dual union
select 'EBERHARD' ,17062 from dual union
select 'RATTENSPERGER' ,15908 from dual union
select 'BUSKOHL' ,26534 from dual union
select 'KUHNERT' ,26603 from dual union
select 'KLASSEN' ,10362 from dual union
select 'HOJA' ,1300 from dual union
select 'KRENZ' ,12618 from dual union
select 'PFLUG' ,4277 from dual union
select 'MEILICH' ,12713 from dual union
select 'BEHLMER' ,8190 from dual union
select 'KIENLEIN' ,13211 from dual union
select 'BUCHBINDER' ,1532 from dual union
select 'BUSCHE' ,5359 from dual;
/
