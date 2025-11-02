create table BACKUP_PLANER_STICHTAG_PERIODE_ERGEBNIS_LW_201906 (
  ID_HAENDLER int NOT NULL,
  SIND_BASIS_BEDINGUNGEN_ERFUELLT bit not null,
  BASIS_BEDINGUNGEN_TEST_DATUM date)
go

begin tran
go

insert into BACKUP_PLANER_STICHTAG_PERIODE_ERGEBNIS_LW_201906 (ID_HAENDLER, SIND_BASIS_BEDINGUNGEN_ERFUELLT, BASIS_BEDINGUNGEN_TEST_DATUM)
select e.ID_HAENDLER, e.SIND_BASIS_BEDINGUNGEN_ERFUELLT, e.BASIS_BEDINGUNGEN_TEST_DATUM
from PLANER_STICHTAG_PERIODE_ERGEBNIS e 
     join PLANER_STICHTAG_PERIODE psp on (psp.ID_PLANER_STICHTAG_PERIODE = e.ID_PLANER_STICHTAG_PERIODE)
     join MODELL_SET_GRUPPE msg on (msg.ID_MODELL_SET_GRUPPE = psp.ID_MODELL_SET_GRUPPE)
  where msg.NUTZUNG_TYP = 'LW' and msg.JAHR = 2019
		and psp.DATUM_VON = '2019-06-01' and psp.DATUM_BIS = '2019-06-30'

-- select COUNT(*) from BACKUP_PLANER_STICHTAG_PERIODE_ERGEBNIS_LW_201906
-- 322

commit
go
-- This script creates tables for saving of details about Stichtag calculations.
-- It creates tables + FK constraints + ARC tables + Triggers.
-- 28.5.2019, Ladislav Nagy
---------------------------------------





-- select * from PLANER_STICHTAG_PERIODE psp 

begin tran

/*rollback
PROD
  select COUNT(*) from  PLANER_STICHTAG_PERIODE_ERGEBNIS
  2243 - 1920
*/

delete from PLANER_STICHTAG_PERIODE_ERGEBNIS  
where exists (select * 
              from PLANER_STICHTAG_PERIODE psp 
			       join MODELL_SET_GRUPPE msg on (msg.ID_MODELL_SET_GRUPPE = psp.ID_MODELL_SET_GRUPPE)
			  where psp.ID_PLANER_STICHTAG_PERIODE = PLANER_STICHTAG_PERIODE_ERGEBNIS.ID_PLANER_STICHTAG_PERIODE
                    and msg.NUTZUNG_TYP = 'LW' 
					and msg.JAHR = 2019
		            and psp.DATUM_VON = '2019-06-01' 
					and psp.DATUM_BIS = '2019-06-30')
go

set nocount on
go

-- select * from PLANER_STICHTAG_PERIODE_ERGEBNIS

CREATE PROCEDURE up_LwStichtagErgebnisse
	@HNummer varchar(4),
	@MissingIn1 int,
	@MissingIn2 int,
	@MissingIn3 int,
	@MissingIn4 int,
	@MissingIn5 int,
	@MissingIn6 int
AS
BEGIN
  insert into PLANER_STICHTAG_PERIODE_ERGEBNIS (ID_HAENDLER, ID_PLANER_STICHTAG_PERIODE, SIND_BASIS_BEDINGUNGEN_ERFUELLT, BASIS_BEDINGUNGEN_TEST_DATUM)
  select h.ID_HAENDLER, 
         psp.ID_PLANER_STICHTAG_PERIODE, 
         case when @MissingIn6 >= 0 then convert(bit, 1) else convert(bit, 0) end,
		 '2019-06-18 06:00'
  from HAENDLER h,
       MODELL_SET_GRUPPE msg
	   join PLANER_STICHTAG_PERIODE psp on (msg.ID_MODELL_SET_GRUPPE = psp.ID_MODELL_SET_GRUPPE)
  where h.NUMMER = @HNummer
        and msg.NUTZUNG_TYP = 'LW' and msg.JAHR = 2019
		and psp.DATUM_VON = '2019-06-01' and psp.DATUM_BIS = '2019-06-30'
END
go

-- delete from PLANER_STICHTAG_PERIODE_ERGEBNIS
-- select * from PLANER_STICHTAG_PERIODE_ERGEBNIS

EXEC up_LwStichtagErgebnisse '1035',0,-1,0,0,0,0
EXEC up_LwStichtagErgebnisse '1380',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1401',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1735',0,-8,0,0,0,0
EXEC up_LwStichtagErgebnisse '1814',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1816',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1936',0,-1,0,0,0,0
EXEC up_LwStichtagErgebnisse '1968',0,-4,0,0,-11,0
EXEC up_LwStichtagErgebnisse '1988',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2169',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2273',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2387',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1240',0,0,-1,-1,-1,-1
EXEC up_LwStichtagErgebnisse '1303',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1414',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1566',-8,-6,0,0,0,0
EXEC up_LwStichtagErgebnisse '1583',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2050',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2104',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2203',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2246',-12,-2,0,0,0,0
EXEC up_LwStichtagErgebnisse '2256',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2265',-9,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2306',0,-1,-1,-2,0,0
EXEC up_LwStichtagErgebnisse '1063',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1659',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1695',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1758',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2100',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2107',0,0,-2,0,0,0
EXEC up_LwStichtagErgebnisse '2138',0,0,0,0,-10,-11
EXEC up_LwStichtagErgebnisse '2159',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2258',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2427',0,-3,-7,-10,-10,-19
EXEC up_LwStichtagErgebnisse '2431',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1201',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1266',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1764',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1912',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1943',0,0,0,0,0,-2
EXEC up_LwStichtagErgebnisse '1944',0,-2,0,0,0,0
EXEC up_LwStichtagErgebnisse '1974',-3,-5,-2,-1,-2,-2
EXEC up_LwStichtagErgebnisse '2134',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2158',-12,-10,-15,-20,-13,-9
EXEC up_LwStichtagErgebnisse '2191',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2241',0,0,0,0,0,-1
EXEC up_LwStichtagErgebnisse '2257',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2259',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2323',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2325',-16,-10,-12,-6,-11,-7
EXEC up_LwStichtagErgebnisse '2405',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2433',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1269',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1294',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1385',0,-1,0,0,0,-1
EXEC up_LwStichtagErgebnisse '1400',0,0,0,0,0,-1
EXEC up_LwStichtagErgebnisse '1559',-4,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1945',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1973',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2044',0,-1,0,0,0,0
EXEC up_LwStichtagErgebnisse '2065',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2069',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2190',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2224',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2292',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2341',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1158',0,-1,0,0,0,0
EXEC up_LwStichtagErgebnisse '1165',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1662',0,-1,0,0,0,0
EXEC up_LwStichtagErgebnisse '1888',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1976',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2005',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2105',0,-3,0,0,0,0
EXEC up_LwStichtagErgebnisse '2119',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2162',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2255',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2393',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1064',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1077',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1321',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1500',0,0,-2,0,0,0
EXEC up_LwStichtagErgebnisse '1622',0,0,-1,0,0,0
EXEC up_LwStichtagErgebnisse '1723',0,0,0,0,0,-6
EXEC up_LwStichtagErgebnisse '1754',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2116',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2127',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2150',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2168',-6,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2210',-8,-2,0,0,0,0
EXEC up_LwStichtagErgebnisse '2226',0,0,0,-1,0,0
EXEC up_LwStichtagErgebnisse '2239',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2263',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2311',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2348',-3,-2,0,0,0,0
EXEC up_LwStichtagErgebnisse '2445',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1086',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1257',-6,0,-2,0,0,0
EXEC up_LwStichtagErgebnisse '1308',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1495',-1,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1584',-2,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1750',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1767',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1799',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1917',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1939',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1949',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2049',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2120',-3,0,-1,0,0,-2
EXEC up_LwStichtagErgebnisse '2129',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2174',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2322',0,0,0,0,0,-1
EXEC up_LwStichtagErgebnisse '2332',0,0,0,0,0,-5
EXEC up_LwStichtagErgebnisse '2339',-2,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2394',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1195',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1279',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1553',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1689',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1691',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1721',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1738',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1948',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2009',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2026',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2033',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2080',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2101',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2154',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2260',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2269',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2328',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2360',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2363',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2372',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2440',0,-21,0,0,0,0
EXEC up_LwStichtagErgebnisse '1232',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1242',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1273',0,-12,-1,-1,0,0
EXEC up_LwStichtagErgebnisse '1693',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1728',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1808',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1947',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1956',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1967',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2054',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2211',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2267',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2282',-3,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2288',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2315',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2317',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2331',0,0,0,-1,0,0
EXEC up_LwStichtagErgebnisse '2392',0,0,0,0,0,-3
EXEC up_LwStichtagErgebnisse '1420',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1639',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1727',0,0,0,0,-1,0
EXEC up_LwStichtagErgebnisse '1869',0,0,0,0,0,-1
EXEC up_LwStichtagErgebnisse '1890',0,-1,0,0,0,0
EXEC up_LwStichtagErgebnisse '1905',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2059',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2082',0,0,0,0,-1,0
EXEC up_LwStichtagErgebnisse '2285',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2344',-2,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2353',-4,-1,0,0,0,0
EXEC up_LwStichtagErgebnisse '2371',-1,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2400',0,0,0,0,0,-1
EXEC up_LwStichtagErgebnisse '2430',-7,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2442',-1,-2,0,0,0,0
EXEC up_LwStichtagErgebnisse '1660',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1726',0,0,-1,-1,0,0
EXEC up_LwStichtagErgebnisse '1821',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1823',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1887',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1895',-73,-73,-75,-75,-75,-75
EXEC up_LwStichtagErgebnisse '1915',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2072',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2091',0,0,-1,-1,-3,0
EXEC up_LwStichtagErgebnisse '2152',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2232',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2368',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2370',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2395',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2416',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2438',0,0,0,0,-1,0
EXEC up_LwStichtagErgebnisse '1157',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1651',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1692',-6,-2,0,-2,-1,-2
EXEC up_LwStichtagErgebnisse '1800',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1937',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1941',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2040',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2165',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2185',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2189',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2195',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2201',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2346',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2398',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2426',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1208',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1237',-9,-6,-7,-8,-2,0
EXEC up_LwStichtagErgebnisse '1640',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1680',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1683',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1687',-40,-42,-43,-43,-43,-45
EXEC up_LwStichtagErgebnisse '1732',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1753',0,0,0,-1,0,0
EXEC up_LwStichtagErgebnisse '1874',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1971',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2037',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2176',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2179',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2236',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2254',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2266',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2289',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2357',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1126',-4,-7,-6,-5,-2,-3
EXEC up_LwStichtagErgebnisse '1127',0,-1,0,0,0,-2
EXEC up_LwStichtagErgebnisse '1330',0,-1,0,-6,-6,-3
EXEC up_LwStichtagErgebnisse '1430',0,-1,0,0,0,0
EXEC up_LwStichtagErgebnisse '1498',-20,-9,-4,-1,0,-1
EXEC up_LwStichtagErgebnisse '1543',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1736',-27,-28,-16,-7,-4,-11
EXEC up_LwStichtagErgebnisse '1760',-7,-11,-13,-8,-9,-11
EXEC up_LwStichtagErgebnisse '1859',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1919',0,-1,0,0,0,0
EXEC up_LwStichtagErgebnisse '1952',-1,-1,0,0,0,0
EXEC up_LwStichtagErgebnisse '1954',0,-2,0,0,0,0
EXEC up_LwStichtagErgebnisse '2045',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2077',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2172',0,-9,-1,-1,-20,0
EXEC up_LwStichtagErgebnisse '2205',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2283',0,0,0,-1,-2,0
EXEC up_LwStichtagErgebnisse '1037',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1056',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1275',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1304',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1363',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1462',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1666',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1747',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1765',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1807',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2056',-44,-8,-8,-2,-2,-1
EXEC up_LwStichtagErgebnisse '2057',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2166',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2170',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2192',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2218',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2249',0,0,0,0,-1,0
EXEC up_LwStichtagErgebnisse '2295',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1250',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1515',-3,0,0,0,-1,-2
EXEC up_LwStichtagErgebnisse '1591',0,-1,0,0,0,0
EXEC up_LwStichtagErgebnisse '1672',0,0,0,0,-1,0
EXEC up_LwStichtagErgebnisse '1725',-6,-4,-3,-5,-7,-5
EXEC up_LwStichtagErgebnisse '1729',0,-1,0,0,0,0
EXEC up_LwStichtagErgebnisse '1801',0,-1,0,0,0,-1
EXEC up_LwStichtagErgebnisse '1897',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1916',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2078',-4,-7,0,0,0,0
EXEC up_LwStichtagErgebnisse '2085',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2212',-25,-25,-29,-20,-13,-3
EXEC up_LwStichtagErgebnisse '2238',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2242',0,0,0,-1,0,0
EXEC up_LwStichtagErgebnisse '2243',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2271',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2327',0,-2,0,-1,0,0
EXEC up_LwStichtagErgebnisse '1180',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1186',0,0,0,0,0,-2
EXEC up_LwStichtagErgebnisse '1227',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1370',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1554',-28,-26,-27,-36,-17,-25
EXEC up_LwStichtagErgebnisse '1670',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1745',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1755',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1822',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2074',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2147',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2160',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2186',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2223',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2279',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2377',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2397',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2402',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1008',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1088',-4,-2,-3,-2,-3,0
EXEC up_LwStichtagErgebnisse '1125',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1141',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1216',-3,0,0,0,0,-2
EXEC up_LwStichtagErgebnisse '1239',-2,0,0,0,0,-5
EXEC up_LwStichtagErgebnisse '1310',0,0,0,0,0,-3
EXEC up_LwStichtagErgebnisse '1455',-1,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1794',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1940',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1975',0,0,-1,0,0,0
EXEC up_LwStichtagErgebnisse '1983',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2008',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2048',-4,0,0,0,0,-1
EXEC up_LwStichtagErgebnisse '2157',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2225',-1,0,0,0,-2,-4
EXEC up_LwStichtagErgebnisse '2396',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2446',0,0,0,0,-4,0
EXEC up_LwStichtagErgebnisse '1006',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1271',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1272',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1523',-1,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '1629',-5,-4,-3,-2,-2,0
EXEC up_LwStichtagErgebnisse '1806',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2071',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2197',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2199',0,0,0,-1,0,0
EXEC up_LwStichtagErgebnisse '2235',0,0,0,-1,-1,0
EXEC up_LwStichtagErgebnisse '2237',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2333',0,0,0,0,0,-1
EXEC up_LwStichtagErgebnisse '2347',0,0,0,-1,0,0
EXEC up_LwStichtagErgebnisse '2385',0,0,0,0,0,0
EXEC up_LwStichtagErgebnisse '2403',-1,-1,0,0,0,0


/*rollback
select COUNT(*) from  PLANER_STICHTAG_PERIODE_ERGEBNIS
PROD
  before ... 2243 - 1923
  after ... 2242
*/

commit
go

DROP PROCEDURE up_LwStichtagErgebnisse


/*
PROD result differencies ... 146 

select e.ID_HAENDLER, e.SIND_BASIS_BEDINGUNGEN_ERFUELLT, e.BASIS_BEDINGUNGEN_TEST_DATUM, b.SIND_BASIS_BEDINGUNGEN_ERFUELLT
from BACKUP_LW_STICHTAG_201905 b
     left outer join PLANER_STICHTAG_PERIODE_ERGEBNIS e on (b.ID_HAENDLER = e.ID_HAENDLER)
     join PLANER_STICHTAG_PERIODE psp on (psp.ID_PLANER_STICHTAG_PERIODE = e.ID_PLANER_STICHTAG_PERIODE)
     join MODELL_SET_GRUPPE msg on (msg.ID_MODELL_SET_GRUPPE = psp.ID_MODELL_SET_GRUPPE)
  where msg.NUTZUNG_TYP = 'LW' and msg.JAHR = 2019
		and psp.DATUM_VON = '2019-06-01' and psp.DATUM_BIS = '2019-06-30'
        and (e.SIND_BASIS_BEDINGUNGEN_ERFUELLT <> b.SIND_BASIS_BEDINGUNGEN_ERFUELLT or b.ID_HAENDLER is null)

*/