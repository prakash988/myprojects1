/*
  Updates missing sale registrations

  (c) 2010 Baader Computer, Jiri Pergl
*/

SET SERVEROUTPUT ON size 1000000;

declare
  type DEALERS_DATA_ARRAY is table of varchar2(150);
  type DEALERS_LIST is table of DEALERS_DATA_ARRAY; 
  
  locDealersDataList DEALERS_LIST;
  locDealerId int;
  locDealerNameSuffix varchar(30);
  locDealerShortNameSuffix varchar(30);
  locDealerCity varchar(20);
  locRegionName_1 varchar(20);
  locRegionName_2 varchar(20);
  locRegionName_3 varchar(20);
  
 function regLeinemExists(aDealerId IN int, aLocTestName IN varchar2) return int is
    locCount int;
      begin
        select count(*) into locCount from TSY_DEALER
        where DEALER_ID = aDealerId and REGION_NAME = aLocTestName;
        return locCount;
      end;
  
 function regMullerExists(aDealerId IN int, aLocTestName IN varchar2) return int is
    locCount int;
      begin
        select count(*) into locCount from TSY_DEALER
        where DEALER_ID = aDealerId and REGION_NAME = aLocTestName;
        return locCount;
      end;
 
  function regSeatIntExists(aDealerId IN int, aLocTestName IN varchar2) return int is
    locCount int;
      begin
        select count(*) into locCount from TSY_DEALER
        where DEALER_ID = aDealerId and REGION_NAME = aLocTestName;
        return locCount;
      end; 
begin
    locDealersDataList := DEALERS_LIST (
        DEALERS_DATA_ARRAY('1085'),
        DEALERS_DATA_ARRAY('731'),
        DEALERS_DATA_ARRAY('453'),
        DEALERS_DATA_ARRAY('936'),
        DEALERS_DATA_ARRAY('793'),
        DEALERS_DATA_ARRAY('503'),
        DEALERS_DATA_ARRAY('2175'),
        DEALERS_DATA_ARRAY('400000045'),
        DEALERS_DATA_ARRAY('1011'),
        DEALERS_DATA_ARRAY('210'),
        DEALERS_DATA_ARRAY('307'),
        DEALERS_DATA_ARRAY('2214'),
        DEALERS_DATA_ARRAY('1785'),
        DEALERS_DATA_ARRAY('2178'),
        DEALERS_DATA_ARRAY('1824'),
        DEALERS_DATA_ARRAY('1780'),
        DEALERS_DATA_ARRAY('71'),
        DEALERS_DATA_ARRAY('794'),
        DEALERS_DATA_ARRAY('612'),
        DEALERS_DATA_ARRAY('510'),
        DEALERS_DATA_ARRAY('1883'),
        DEALERS_DATA_ARRAY('325'),
        DEALERS_DATA_ARRAY('2224'),
        DEALERS_DATA_ARRAY('1868'),
        DEALERS_DATA_ARRAY('1116'),
        DEALERS_DATA_ARRAY('915'),
        DEALERS_DATA_ARRAY('2092'),
        DEALERS_DATA_ARRAY('1771'),
        DEALERS_DATA_ARRAY('182'),
        DEALERS_DATA_ARRAY('2230'),
        DEALERS_DATA_ARRAY('2204'),
        DEALERS_DATA_ARRAY('2228'),
        DEALERS_DATA_ARRAY('2165'),
        DEALERS_DATA_ARRAY('2190'),
        DEALERS_DATA_ARRAY('1779'),
        DEALERS_DATA_ARRAY('2201'),
        DEALERS_DATA_ARRAY('400000020'),
        DEALERS_DATA_ARRAY('2056'),
        DEALERS_DATA_ARRAY('2202'),
        DEALERS_DATA_ARRAY('1836'),
        DEALERS_DATA_ARRAY('587'),
        DEALERS_DATA_ARRAY('2176'),
        DEALERS_DATA_ARRAY('2259'),
        DEALERS_DATA_ARRAY('2207'),
        DEALERS_DATA_ARRAY('2158'),
        DEALERS_DATA_ARRAY('828'),
        DEALERS_DATA_ARRAY('784'),
        DEALERS_DATA_ARRAY('896'),
        DEALERS_DATA_ARRAY('336'),
        DEALERS_DATA_ARRAY('354'),
        DEALERS_DATA_ARRAY('870'),
        DEALERS_DATA_ARRAY('1906'),
        DEALERS_DATA_ARRAY('1878'),
        DEALERS_DATA_ARRAY('1127'),
        DEALERS_DATA_ARRAY('1945'),
        DEALERS_DATA_ARRAY('1908'),
        DEALERS_DATA_ARRAY('2125'),
        DEALERS_DATA_ARRAY('1117'),
        DEALERS_DATA_ARRAY('2257'),
        DEALERS_DATA_ARRAY('1760'),
        DEALERS_DATA_ARRAY('2185'),
        DEALERS_DATA_ARRAY('209'),
        DEALERS_DATA_ARRAY('567'),
        DEALERS_DATA_ARRAY('676'),
        DEALERS_DATA_ARRAY('115'),
        DEALERS_DATA_ARRAY('77'),
        DEALERS_DATA_ARRAY('474'),
        DEALERS_DATA_ARRAY('62'),
        DEALERS_DATA_ARRAY('164'),
        DEALERS_DATA_ARRAY('751'),
        DEALERS_DATA_ARRAY('236'),
        DEALERS_DATA_ARRAY('1097'),
        DEALERS_DATA_ARRAY('426'),
        DEALERS_DATA_ARRAY('221'),
        DEALERS_DATA_ARRAY('155'),
        DEALERS_DATA_ARRAY('1071'),
        DEALERS_DATA_ARRAY('598'),
        DEALERS_DATA_ARRAY('343'),
        DEALERS_DATA_ARRAY('268'),
        DEALERS_DATA_ARRAY('2153'),
        DEALERS_DATA_ARRAY('1757'),
        DEALERS_DATA_ARRAY('2195'),
        DEALERS_DATA_ARRAY('2182'),
        DEALERS_DATA_ARRAY('1172'),
        DEALERS_DATA_ARRAY('2236'),
        DEALERS_DATA_ARRAY('2193'),
        DEALERS_DATA_ARRAY('1072'),
        DEALERS_DATA_ARRAY('2245'),
        DEALERS_DATA_ARRAY('2130'),
        DEALERS_DATA_ARRAY('791'),
        DEALERS_DATA_ARRAY('1020'),
        DEALERS_DATA_ARRAY('481'),
        DEALERS_DATA_ARRAY('346'),
        DEALERS_DATA_ARRAY('888'),
        DEALERS_DATA_ARRAY('226'),
        DEALERS_DATA_ARRAY('2168'),
        DEALERS_DATA_ARRAY('465'),
        DEALERS_DATA_ARRAY('32'),
        DEALERS_DATA_ARRAY('176'),
        DEALERS_DATA_ARRAY('708'),
        DEALERS_DATA_ARRAY('27'),
        DEALERS_DATA_ARRAY('464'),
        DEALERS_DATA_ARRAY('376'),
        DEALERS_DATA_ARRAY('765'),
        DEALERS_DATA_ARRAY('873'),
        DEALERS_DATA_ARRAY('1123'),
        DEALERS_DATA_ARRAY('207'),
        DEALERS_DATA_ARRAY('841'),
        DEALERS_DATA_ARRAY('851'),
        DEALERS_DATA_ARRAY('1010'),
        DEALERS_DATA_ARRAY('306'),
        DEALERS_DATA_ARRAY('680'),
        DEALERS_DATA_ARRAY('34'),
        DEALERS_DATA_ARRAY('1067'),
        DEALERS_DATA_ARRAY('178'),
        DEALERS_DATA_ARRAY('480'),
        DEALERS_DATA_ARRAY('277'),
        DEALERS_DATA_ARRAY('169'),
        DEALERS_DATA_ARRAY('701'),
        DEALERS_DATA_ARRAY('757'),
        DEALERS_DATA_ARRAY('898'),
        DEALERS_DATA_ARRAY('147'),
        DEALERS_DATA_ARRAY('630'),
        DEALERS_DATA_ARRAY('2029'),
        DEALERS_DATA_ARRAY('747'),
        DEALERS_DATA_ARRAY('1104'),
        DEALERS_DATA_ARRAY('538'),
        DEALERS_DATA_ARRAY('190'),
        DEALERS_DATA_ARRAY('194'),
        DEALERS_DATA_ARRAY('713'),
        DEALERS_DATA_ARRAY('522'),
        DEALERS_DATA_ARRAY('392'),
        DEALERS_DATA_ARRAY('104'),
        DEALERS_DATA_ARRAY('1115'),
        DEALERS_DATA_ARRAY('1990'),
        DEALERS_DATA_ARRAY('63'),
        DEALERS_DATA_ARRAY('704'),
        DEALERS_DATA_ARRAY('836'),
        DEALERS_DATA_ARRAY('543'),
        DEALERS_DATA_ARRAY('1470'),
        DEALERS_DATA_ARRAY('139'),
        DEALERS_DATA_ARRAY('29'),
        DEALERS_DATA_ARRAY('1075'),
        DEALERS_DATA_ARRAY('17'),
        DEALERS_DATA_ARRAY('769'),
        DEALERS_DATA_ARRAY('900'),
        DEALERS_DATA_ARRAY('154'),
        DEALERS_DATA_ARRAY('2091'),
        DEALERS_DATA_ARRAY('1059'),
        DEALERS_DATA_ARRAY('558'),
        DEALERS_DATA_ARRAY('1092'),
        DEALERS_DATA_ARRAY('514'),
        DEALERS_DATA_ARRAY('141'),
        DEALERS_DATA_ARRAY('143'),
        DEALERS_DATA_ARRAY('1038'),
        DEALERS_DATA_ARRAY('333'),
        DEALERS_DATA_ARRAY('114'),
        DEALERS_DATA_ARRAY('205'),
        DEALERS_DATA_ARRAY('211'),
        DEALERS_DATA_ARRAY('737'),
        DEALERS_DATA_ARRAY('463'),
        DEALERS_DATA_ARRAY('528'),
        DEALERS_DATA_ARRAY('685'),
        DEALERS_DATA_ARRAY('871'),
        DEALERS_DATA_ARRAY('86'),
        DEALERS_DATA_ARRAY('566'),
        DEALERS_DATA_ARRAY('762'),
        DEALERS_DATA_ARRAY('44'),
        DEALERS_DATA_ARRAY('735'),
        DEALERS_DATA_ARRAY('838'),
        DEALERS_DATA_ARRAY('657'),
        DEALERS_DATA_ARRAY('138'),
        DEALERS_DATA_ARRAY('777'),
        DEALERS_DATA_ARRAY('314'),
        DEALERS_DATA_ARRAY('488'),
        DEALERS_DATA_ARRAY('406'),
        DEALERS_DATA_ARRAY('123'),
        DEALERS_DATA_ARRAY('661'),
        DEALERS_DATA_ARRAY('5'),
        DEALERS_DATA_ARRAY('653'),
        DEALERS_DATA_ARRAY('792'),
        DEALERS_DATA_ARRAY('304'),
        DEALERS_DATA_ARRAY('1120'),
        DEALERS_DATA_ARRAY('358'),
        DEALERS_DATA_ARRAY('24'),
        DEALERS_DATA_ARRAY('647'),
        DEALERS_DATA_ARRAY('850'),
        DEALERS_DATA_ARRAY('837'),
        DEALERS_DATA_ARRAY('877'),
        DEALERS_DATA_ARRAY('654'),
        DEALERS_DATA_ARRAY('734'),
        DEALERS_DATA_ARRAY('2191'),
        DEALERS_DATA_ARRAY('2219'),
        DEALERS_DATA_ARRAY('1049'),
        DEALERS_DATA_ARRAY('302'),
        DEALERS_DATA_ARRAY('635'),
        DEALERS_DATA_ARRAY('1997'),
        DEALERS_DATA_ARRAY('1786'),
        DEALERS_DATA_ARRAY('1767'),
        DEALERS_DATA_ARRAY('2074'),
        DEALERS_DATA_ARRAY('1819'),
        DEALERS_DATA_ARRAY('618'),
        DEALERS_DATA_ARRAY('422'),
        DEALERS_DATA_ARRAY('752'),
        DEALERS_DATA_ARRAY('2129'),
        DEALERS_DATA_ARRAY('1007'),
        DEALERS_DATA_ARRAY('91'),
        DEALERS_DATA_ARRAY('185'),
        DEALERS_DATA_ARRAY('663'),
        DEALERS_DATA_ARRAY('822'),
        DEALERS_DATA_ARRAY('525'),
        DEALERS_DATA_ARRAY('402'),
        DEALERS_DATA_ARRAY('1089'),
        DEALERS_DATA_ARRAY('814'),
        DEALERS_DATA_ARRAY('1086'),
        DEALERS_DATA_ARRAY('919'),
        DEALERS_DATA_ARRAY('388'),
        DEALERS_DATA_ARRAY('1119'),
        DEALERS_DATA_ARRAY('634'),
        DEALERS_DATA_ARRAY('1081'),
        DEALERS_DATA_ARRAY('23'),
        DEALERS_DATA_ARRAY('631'),
        DEALERS_DATA_ARRAY('786'),
        DEALERS_DATA_ARRAY('347'),
        DEALERS_DATA_ARRAY('100'),
        DEALERS_DATA_ARRAY('484'),
        DEALERS_DATA_ARRAY('885'),
        DEALERS_DATA_ARRAY('132'),
        DEALERS_DATA_ARRAY('18'),
        DEALERS_DATA_ARRAY('868'),
        DEALERS_DATA_ARRAY('2087'),
        DEALERS_DATA_ARRAY('869'),
        DEALERS_DATA_ARRAY('700'),
        DEALERS_DATA_ARRAY('1173'),
        DEALERS_DATA_ARRAY('2223'),
        DEALERS_DATA_ARRAY('313'),
        DEALERS_DATA_ARRAY('916'),
        DEALERS_DATA_ARRAY('113'),
        DEALERS_DATA_ARRAY('669'),
        DEALERS_DATA_ARRAY('478'),
        DEALERS_DATA_ARRAY('565'),
        DEALERS_DATA_ARRAY('28'),
        DEALERS_DATA_ARRAY('725'),
        DEALERS_DATA_ARRAY('47'),
        DEALERS_DATA_ARRAY('511'),
        DEALERS_DATA_ARRAY('118'),
        DEALERS_DATA_ARRAY('664'),
        DEALERS_DATA_ARRAY('1950'),
        DEALERS_DATA_ARRAY('891'),
        DEALERS_DATA_ARRAY('430'),
        DEALERS_DATA_ARRAY('175'),
        DEALERS_DATA_ARRAY('256'),
        DEALERS_DATA_ARRAY('1987'),
        DEALERS_DATA_ARRAY('223'),
        DEALERS_DATA_ARRAY('908'),
        DEALERS_DATA_ARRAY('745'),
        DEALERS_DATA_ARRAY('400000001'),
        DEALERS_DATA_ARRAY('400000024'),
        DEALERS_DATA_ARRAY('400000000'),
        DEALERS_DATA_ARRAY('400000002'),
        DEALERS_DATA_ARRAY('400000041'),
        DEALERS_DATA_ARRAY('434'),
        DEALERS_DATA_ARRAY('1064'),
        DEALERS_DATA_ARRAY('486'),
        DEALERS_DATA_ARRAY('432'),
        DEALERS_DATA_ARRAY('208'),
        DEALERS_DATA_ARRAY('254'),
        DEALERS_DATA_ARRAY('400000004'),
        DEALERS_DATA_ARRAY('400000010'),
        DEALERS_DATA_ARRAY('400000026'),
        DEALERS_DATA_ARRAY('400000003'),
        DEALERS_DATA_ARRAY('400000036'),
        DEALERS_DATA_ARRAY('400000035'),
        DEALERS_DATA_ARRAY('400000037'),
        DEALERS_DATA_ARRAY('400000056'),
        DEALERS_DATA_ARRAY('400000057'),
        DEALERS_DATA_ARRAY('400000067'),
        DEALERS_DATA_ARRAY('400000088'),
        DEALERS_DATA_ARRAY('400000089'),
        DEALERS_DATA_ARRAY('400000090'),
        DEALERS_DATA_ARRAY('400000106'),
        DEALERS_DATA_ARRAY('400000107'),
        DEALERS_DATA_ARRAY('400000112'),
        DEALERS_DATA_ARRAY('400000113'),
        DEALERS_DATA_ARRAY('400000115'),
        DEALERS_DATA_ARRAY('400000116'),
        DEALERS_DATA_ARRAY('400000118'),
        DEALERS_DATA_ARRAY('400000119'),
        DEALERS_DATA_ARRAY('400000132'),
        DEALERS_DATA_ARRAY('400000087'),
        DEALERS_DATA_ARRAY('400000110'),
        DEALERS_DATA_ARRAY('400000120'),
        DEALERS_DATA_ARRAY('400000122'),
        DEALERS_DATA_ARRAY('400000129'),
        DEALERS_DATA_ARRAY('400000130'),
        DEALERS_DATA_ARRAY('400000148'),
        DEALERS_DATA_ARRAY('400000014'),
        DEALERS_DATA_ARRAY('400000025'),
        DEALERS_DATA_ARRAY('400000011'),
        DEALERS_DATA_ARRAY('400000077'),
        DEALERS_DATA_ARRAY('400000079'),
        DEALERS_DATA_ARRAY('400000083'),
        DEALERS_DATA_ARRAY('400000084'),
        DEALERS_DATA_ARRAY('400000085'),
        DEALERS_DATA_ARRAY('2247'),
        DEALERS_DATA_ARRAY('1916'));
   
   
  for i in locDealersDataList.first..locDealersDataList.last loop
         locDealerId := locDealersDataList(i)(1);
         locDealerNameSuffix := 'Auto Praha ' || i;
         locDealerShortNameSuffix := 'Aut. Prh ' || i;
         locDealerCity := 'Praha';
         locRegionName_1 := 'Praha';
         locRegionName_2 := 'Kladno';
         locRegionName_3 := 'Brno';
       
      update TSY_DEALER set DEALER_NAME = locDealerNameSuffix, DEALER_SHORT_NAME=locDealerShortNameSuffix where DEALER_ID=locDealerId;
    
        if (regLeinemExists(locDealerId,locRegionName_1) = 1) then
          update TSY_Dealer set REGION_NAME = locRegionName_1, CITY=locRegionName_1 where DEALER_ID=locDealerId;
         
        else 
          if (regMullerExists(locDealerId,locRegionName_2) = 1) then
            update TSY_DEALER set REGION_NAME = locRegionName_2, CITY=locRegionName_2 where DEALER_ID=locDealerId;
          else 
            if (regSeatIntExists(locDealerId,locRegionName_3) = 1) then
               update TSY_DEALER set REGION_NAME = locRegionName_3, CITY=locRegionName_3 where DEALER_ID=locDealerId;
            end if;
          end if;
        end if;
    end loop;
   
  commit;
end;







