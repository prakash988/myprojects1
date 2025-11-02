set nocount off

/*rollback
select COUNT(*) from  PLANER_STICHTAG_PERIODE_ERGEBNIS
PROD
  before ... 3203
  after  ... 3202
STAGE
  before ... 3204
  after  ... 3203
*/

--drop table BACKUP_PLANER_STICHTAG_PERIODE_ERGEBNIS_LW_201907
create table BACKUP_PLANER_STICHTAG_PERIODE_ERGEBNIS_LW_201907 (
  ID_HAENDLER int NOT NULL,
  SIND_BASIS_BEDINGUNGEN_ERFUELLT bit not null,
  BASIS_BEDINGUNGEN_TEST_DATUM date)
go

begin tran
go

insert into BACKUP_PLANER_STICHTAG_PERIODE_ERGEBNIS_LW_201907 (ID_HAENDLER, SIND_BASIS_BEDINGUNGEN_ERFUELLT, BASIS_BEDINGUNGEN_TEST_DATUM)
select e.ID_HAENDLER, e.SIND_BASIS_BEDINGUNGEN_ERFUELLT, e.BASIS_BEDINGUNGEN_TEST_DATUM
from PLANER_STICHTAG_PERIODE_ERGEBNIS e 
     join PLANER_STICHTAG_PERIODE psp on (psp.ID_PLANER_STICHTAG_PERIODE = e.ID_PLANER_STICHTAG_PERIODE)
     join MODELL_SET_GRUPPE msg on (msg.ID_MODELL_SET_GRUPPE = psp.ID_MODELL_SET_GRUPPE)
  where msg.NUTZUNG_TYP = 'LW' and msg.JAHR = 2019
		and psp.DATUM_VON = '2019-07-01' and psp.DATUM_BIS = '2019-07-31'
-- 321 PRDO

-- select COUNT(*) from BACKUP_PLANER_STICHTAG_PERIODE_ERGEBNIS_LW_201907
-- 0

commit
go
-- This script creates tables for saving of details about Stichtag calculations.
-- It creates tables + FK constraints + ARC tables + Triggers.
-- 28.5.2019, Ladislav Nagy
---------------------------------------





-- select * from PLANER_STICHTAG_PERIODE psp 

begin tran
go

/*rollback
PROD
  select COUNT(*) from  PLANER_STICHTAG_PERIODE_ERGEBNIS
  2243 - 1920
*/

delete -- select * 
from PLANER_STICHTAG_PERIODE_ERGEBNIS_AUSNAHMEGENEHMIGUNG
where ID_PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET 
		in (select ID_PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET
		from PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET
		where ID_PLANER_STICHTAG_PERIODE_ERGEBNIS 
			  in (select ID_PLANER_STICHTAG_PERIODE_ERGEBNIS  
					from PLANER_STICHTAG_PERIODE_ERGEBNIS  
					where exists (select * 
								  from PLANER_STICHTAG_PERIODE psp 
									   join MODELL_SET_GRUPPE msg on (msg.ID_MODELL_SET_GRUPPE = psp.ID_MODELL_SET_GRUPPE)
								  where psp.ID_PLANER_STICHTAG_PERIODE = PLANER_STICHTAG_PERIODE_ERGEBNIS.ID_PLANER_STICHTAG_PERIODE
										and msg.NUTZUNG_TYP = 'LW' 
										and msg.JAHR = 2019
										and psp.DATUM_VON = '2019-07-01' 
										and psp.DATUM_BIS = '2019-07-31')
				  )
	   	   )
go
-- 0 prod

delete -- select * 
from PLANER_STICHTAG_PERIODE_ERGEBNIS_BESTELLUNG
where ID_PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET 
		in (select ID_PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET
		from PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET
		where ID_PLANER_STICHTAG_PERIODE_ERGEBNIS 
			  in (select ID_PLANER_STICHTAG_PERIODE_ERGEBNIS  
					from PLANER_STICHTAG_PERIODE_ERGEBNIS  
					where exists (select * 
								  from PLANER_STICHTAG_PERIODE psp 
									   join MODELL_SET_GRUPPE msg on (msg.ID_MODELL_SET_GRUPPE = psp.ID_MODELL_SET_GRUPPE)
								  where psp.ID_PLANER_STICHTAG_PERIODE = PLANER_STICHTAG_PERIODE_ERGEBNIS.ID_PLANER_STICHTAG_PERIODE
										and msg.NUTZUNG_TYP = 'LW' 
										and msg.JAHR = 2019
										and psp.DATUM_VON = '2019-07-01' 
										and psp.DATUM_BIS = '2019-07-31')
				  )
	   	   )
go
-- 39621 prod

delete -- select * 
from PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET
where ID_PLANER_STICHTAG_PERIODE_ERGEBNIS 
      in (select ID_PLANER_STICHTAG_PERIODE_ERGEBNIS  
			from PLANER_STICHTAG_PERIODE_ERGEBNIS  
			where exists (select * 
						  from PLANER_STICHTAG_PERIODE psp 
							   join MODELL_SET_GRUPPE msg on (msg.ID_MODELL_SET_GRUPPE = psp.ID_MODELL_SET_GRUPPE)
						  where psp.ID_PLANER_STICHTAG_PERIODE = PLANER_STICHTAG_PERIODE_ERGEBNIS.ID_PLANER_STICHTAG_PERIODE
								and msg.NUTZUNG_TYP = 'LW' 
								and msg.JAHR = 2019
								and psp.DATUM_VON = '2019-07-01' 
								and psp.DATUM_BIS = '2019-07-31')
          )
go
-- 3852 prod

delete -- select * 
from PLANER_STICHTAG_PERIODE_ERGEBNIS  
where exists (select * 
              from PLANER_STICHTAG_PERIODE psp 
			       join MODELL_SET_GRUPPE msg on (msg.ID_MODELL_SET_GRUPPE = psp.ID_MODELL_SET_GRUPPE)
			  where psp.ID_PLANER_STICHTAG_PERIODE = PLANER_STICHTAG_PERIODE_ERGEBNIS.ID_PLANER_STICHTAG_PERIODE
                    and msg.NUTZUNG_TYP = 'LW' 
					and msg.JAHR = 2019
		            and psp.DATUM_VON = '2019-07-01' 
					and psp.DATUM_BIS = '2019-07-31')
go
-- 321 prod

-- select * from PLANER_STICHTAG_PERIODE_ERGEBNIS

CREATE PROCEDURE up_LwStichtagErgebnisse
	@HNummer varchar(4),
	@MissingIn int
AS
BEGIN
  insert into PLANER_STICHTAG_PERIODE_ERGEBNIS (ID_HAENDLER, ID_PLANER_STICHTAG_PERIODE, SIND_BASIS_BEDINGUNGEN_ERFUELLT, BASIS_BEDINGUNGEN_TEST_DATUM)
  select h.ID_HAENDLER, 
         psp.ID_PLANER_STICHTAG_PERIODE, 
         case when @MissingIn >= 0 then convert(bit, 1) else convert(bit, 0) end,
		 '2019-07-16 08:30'
  from HAENDLER h,
       MODELL_SET_GRUPPE msg
	   join PLANER_STICHTAG_PERIODE psp on (msg.ID_MODELL_SET_GRUPPE = psp.ID_MODELL_SET_GRUPPE)
  where h.NUMMER = @HNummer
        and msg.NUTZUNG_TYP = 'LW' and msg.JAHR = 2019
		and psp.DATUM_VON = '2019-07-01' and psp.DATUM_BIS = '2019-07-31'
END
go

-- delete from PLANER_STICHTAG_PERIODE_ERGEBNIS
-- select * from PLANER_STICHTAG_PERIODE_ERGEBNIS





EXEC up_LwStichtagErgebnisse '1035',0
EXEC up_LwStichtagErgebnisse '1380',0
EXEC up_LwStichtagErgebnisse '1401',0
EXEC up_LwStichtagErgebnisse '1735',0
EXEC up_LwStichtagErgebnisse '1814',0
EXEC up_LwStichtagErgebnisse '1816',0
EXEC up_LwStichtagErgebnisse '1936',0
EXEC up_LwStichtagErgebnisse '1968',0
EXEC up_LwStichtagErgebnisse '1988',0
EXEC up_LwStichtagErgebnisse '2169',0
EXEC up_LwStichtagErgebnisse '2273',0
EXEC up_LwStichtagErgebnisse '2387',0
EXEC up_LwStichtagErgebnisse '1240',-1
EXEC up_LwStichtagErgebnisse '1303',0
EXEC up_LwStichtagErgebnisse '1414',0
EXEC up_LwStichtagErgebnisse '1566',0
EXEC up_LwStichtagErgebnisse '1583',0
EXEC up_LwStichtagErgebnisse '2050',0
EXEC up_LwStichtagErgebnisse '2104',0
EXEC up_LwStichtagErgebnisse '2203',0
EXEC up_LwStichtagErgebnisse '2246',-1
EXEC up_LwStichtagErgebnisse '2256',0
EXEC up_LwStichtagErgebnisse '2265',0
EXEC up_LwStichtagErgebnisse '2306',0
EXEC up_LwStichtagErgebnisse '1063',0
EXEC up_LwStichtagErgebnisse '1659',0
EXEC up_LwStichtagErgebnisse '1695',-1
EXEC up_LwStichtagErgebnisse '1758',0
EXEC up_LwStichtagErgebnisse '2100',0
EXEC up_LwStichtagErgebnisse '2107',0
EXEC up_LwStichtagErgebnisse '2138',-18
EXEC up_LwStichtagErgebnisse '2159',0
EXEC up_LwStichtagErgebnisse '2258',0
EXEC up_LwStichtagErgebnisse '2427',-19
EXEC up_LwStichtagErgebnisse '2431',0
EXEC up_LwStichtagErgebnisse '1201',0
EXEC up_LwStichtagErgebnisse '1266',0
EXEC up_LwStichtagErgebnisse '1764',0
EXEC up_LwStichtagErgebnisse '1912',0
EXEC up_LwStichtagErgebnisse '1943',0
EXEC up_LwStichtagErgebnisse '1944',-1
EXEC up_LwStichtagErgebnisse '1974',0
EXEC up_LwStichtagErgebnisse '2134',0
EXEC up_LwStichtagErgebnisse '2158',-14
EXEC up_LwStichtagErgebnisse '2191',0
EXEC up_LwStichtagErgebnisse '2241',0
EXEC up_LwStichtagErgebnisse '2257',0
EXEC up_LwStichtagErgebnisse '2259',0
EXEC up_LwStichtagErgebnisse '2323',0
EXEC up_LwStichtagErgebnisse '2325',-7
EXEC up_LwStichtagErgebnisse '2405',0
EXEC up_LwStichtagErgebnisse '2433',0
EXEC up_LwStichtagErgebnisse '1269',0
EXEC up_LwStichtagErgebnisse '1294',0
EXEC up_LwStichtagErgebnisse '1385',0
EXEC up_LwStichtagErgebnisse '1400',0
EXEC up_LwStichtagErgebnisse '1559',0
EXEC up_LwStichtagErgebnisse '1945',0
EXEC up_LwStichtagErgebnisse '1973',0
EXEC up_LwStichtagErgebnisse '2044',0
EXEC up_LwStichtagErgebnisse '2065',0
EXEC up_LwStichtagErgebnisse '2069',0
EXEC up_LwStichtagErgebnisse '2190',0
EXEC up_LwStichtagErgebnisse '2224',0
EXEC up_LwStichtagErgebnisse '2292',0
EXEC up_LwStichtagErgebnisse '2341',0
EXEC up_LwStichtagErgebnisse '1158',0
EXEC up_LwStichtagErgebnisse '1165',0
EXEC up_LwStichtagErgebnisse '1662',0
EXEC up_LwStichtagErgebnisse '1888',0
EXEC up_LwStichtagErgebnisse '1976',0
EXEC up_LwStichtagErgebnisse '2005',0
EXEC up_LwStichtagErgebnisse '2105',0
EXEC up_LwStichtagErgebnisse '2119',0
EXEC up_LwStichtagErgebnisse '2162',0
EXEC up_LwStichtagErgebnisse '2255',0
EXEC up_LwStichtagErgebnisse '2393',0
EXEC up_LwStichtagErgebnisse '1064',0
EXEC up_LwStichtagErgebnisse '1077',0
EXEC up_LwStichtagErgebnisse '1321',0
EXEC up_LwStichtagErgebnisse '1500',0
EXEC up_LwStichtagErgebnisse '1622',0
EXEC up_LwStichtagErgebnisse '1723',-5
EXEC up_LwStichtagErgebnisse '1754',-1
EXEC up_LwStichtagErgebnisse '2116',0
EXEC up_LwStichtagErgebnisse '2127',0
EXEC up_LwStichtagErgebnisse '2150',0
EXEC up_LwStichtagErgebnisse '2168',0
EXEC up_LwStichtagErgebnisse '2210',0
EXEC up_LwStichtagErgebnisse '2226',0
EXEC up_LwStichtagErgebnisse '2239',0
EXEC up_LwStichtagErgebnisse '2263',0
EXEC up_LwStichtagErgebnisse '2311',0
EXEC up_LwStichtagErgebnisse '2348',0
EXEC up_LwStichtagErgebnisse '2445',0
EXEC up_LwStichtagErgebnisse '1086',-3
EXEC up_LwStichtagErgebnisse '1257',0
EXEC up_LwStichtagErgebnisse '1308',0
EXEC up_LwStichtagErgebnisse '1495',0
EXEC up_LwStichtagErgebnisse '1584',0
EXEC up_LwStichtagErgebnisse '1750',0
EXEC up_LwStichtagErgebnisse '1767',0
EXEC up_LwStichtagErgebnisse '1799',0
EXEC up_LwStichtagErgebnisse '1917',0
EXEC up_LwStichtagErgebnisse '1939',0
EXEC up_LwStichtagErgebnisse '1949',0
EXEC up_LwStichtagErgebnisse '2049',0
EXEC up_LwStichtagErgebnisse '2120',-6
EXEC up_LwStichtagErgebnisse '2129',0
EXEC up_LwStichtagErgebnisse '2174',0
EXEC up_LwStichtagErgebnisse '2322',-5
EXEC up_LwStichtagErgebnisse '2332',0
EXEC up_LwStichtagErgebnisse '2339',0
EXEC up_LwStichtagErgebnisse '2394',0
EXEC up_LwStichtagErgebnisse '1195',0
EXEC up_LwStichtagErgebnisse '1279',0
EXEC up_LwStichtagErgebnisse '1553',0
EXEC up_LwStichtagErgebnisse '1689',0
EXEC up_LwStichtagErgebnisse '1691',0
EXEC up_LwStichtagErgebnisse '1721',0
EXEC up_LwStichtagErgebnisse '1738',0
EXEC up_LwStichtagErgebnisse '1948',0
EXEC up_LwStichtagErgebnisse '2009',0
EXEC up_LwStichtagErgebnisse '2026',0
EXEC up_LwStichtagErgebnisse '2033',0
EXEC up_LwStichtagErgebnisse '2080',0
EXEC up_LwStichtagErgebnisse '2101',0
EXEC up_LwStichtagErgebnisse '2154',0
EXEC up_LwStichtagErgebnisse '2260',0
EXEC up_LwStichtagErgebnisse '2269',0
EXEC up_LwStichtagErgebnisse '2328',0
EXEC up_LwStichtagErgebnisse '2360',0
EXEC up_LwStichtagErgebnisse '2363',0
EXEC up_LwStichtagErgebnisse '2372',0
EXEC up_LwStichtagErgebnisse '2440',0
EXEC up_LwStichtagErgebnisse '1232',0
EXEC up_LwStichtagErgebnisse '1242',0
EXEC up_LwStichtagErgebnisse '1273',0
EXEC up_LwStichtagErgebnisse '1693',0
EXEC up_LwStichtagErgebnisse '1728',0
EXEC up_LwStichtagErgebnisse '1808',0
EXEC up_LwStichtagErgebnisse '1947',0
EXEC up_LwStichtagErgebnisse '1956',0
EXEC up_LwStichtagErgebnisse '1967',0
EXEC up_LwStichtagErgebnisse '2054',0
EXEC up_LwStichtagErgebnisse '2211',0
EXEC up_LwStichtagErgebnisse '2267',-1
EXEC up_LwStichtagErgebnisse '2282',0
EXEC up_LwStichtagErgebnisse '2288',0
EXEC up_LwStichtagErgebnisse '2315',0
EXEC up_LwStichtagErgebnisse '2317',0
EXEC up_LwStichtagErgebnisse '2331',0
EXEC up_LwStichtagErgebnisse '2392',-6
EXEC up_LwStichtagErgebnisse '1420',-1
EXEC up_LwStichtagErgebnisse '1639',0
EXEC up_LwStichtagErgebnisse '1727',0
EXEC up_LwStichtagErgebnisse '1869',0
EXEC up_LwStichtagErgebnisse '1890',0
EXEC up_LwStichtagErgebnisse '1905',0
EXEC up_LwStichtagErgebnisse '2059',0
EXEC up_LwStichtagErgebnisse '2082',0
EXEC up_LwStichtagErgebnisse '2285',0
EXEC up_LwStichtagErgebnisse '2344',0
EXEC up_LwStichtagErgebnisse '2353',0
EXEC up_LwStichtagErgebnisse '2371',0
EXEC up_LwStichtagErgebnisse '2400',-1
EXEC up_LwStichtagErgebnisse '2430',0
EXEC up_LwStichtagErgebnisse '2442',0
EXEC up_LwStichtagErgebnisse '1660',0
EXEC up_LwStichtagErgebnisse '1726',0
EXEC up_LwStichtagErgebnisse '1821',0
EXEC up_LwStichtagErgebnisse '1823',0
EXEC up_LwStichtagErgebnisse '1887',0
EXEC up_LwStichtagErgebnisse '1895',-75
EXEC up_LwStichtagErgebnisse '1915',0
EXEC up_LwStichtagErgebnisse '2072',0
EXEC up_LwStichtagErgebnisse '2091',0
EXEC up_LwStichtagErgebnisse '2152',0
EXEC up_LwStichtagErgebnisse '2232',0
EXEC up_LwStichtagErgebnisse '2368',0
EXEC up_LwStichtagErgebnisse '2370',0
EXEC up_LwStichtagErgebnisse '2395',0
EXEC up_LwStichtagErgebnisse '2416',0
EXEC up_LwStichtagErgebnisse '2438',-4
EXEC up_LwStichtagErgebnisse '1157',0
EXEC up_LwStichtagErgebnisse '1651',0
EXEC up_LwStichtagErgebnisse '1692',-2
EXEC up_LwStichtagErgebnisse '1800',0
EXEC up_LwStichtagErgebnisse '1937',0
EXEC up_LwStichtagErgebnisse '1941',0
EXEC up_LwStichtagErgebnisse '2040',0
EXEC up_LwStichtagErgebnisse '2165',0
EXEC up_LwStichtagErgebnisse '2185',0
EXEC up_LwStichtagErgebnisse '2189',0
EXEC up_LwStichtagErgebnisse '2195',0
EXEC up_LwStichtagErgebnisse '2201',0
EXEC up_LwStichtagErgebnisse '2346',0
EXEC up_LwStichtagErgebnisse '2398',0
EXEC up_LwStichtagErgebnisse '2426',0
EXEC up_LwStichtagErgebnisse '1208',0
EXEC up_LwStichtagErgebnisse '1237',-3
EXEC up_LwStichtagErgebnisse '1640',0
EXEC up_LwStichtagErgebnisse '1680',-2
EXEC up_LwStichtagErgebnisse '1683',0
EXEC up_LwStichtagErgebnisse '1687',-46
EXEC up_LwStichtagErgebnisse '1732',0
EXEC up_LwStichtagErgebnisse '1753',0
EXEC up_LwStichtagErgebnisse '1874',0
EXEC up_LwStichtagErgebnisse '1971',0
EXEC up_LwStichtagErgebnisse '2037',0
EXEC up_LwStichtagErgebnisse '2176',0
EXEC up_LwStichtagErgebnisse '2179',0
EXEC up_LwStichtagErgebnisse '2236',0
EXEC up_LwStichtagErgebnisse '2254',0
EXEC up_LwStichtagErgebnisse '2266',0
EXEC up_LwStichtagErgebnisse '2289',0
EXEC up_LwStichtagErgebnisse '2357',0
EXEC up_LwStichtagErgebnisse '1126',0
EXEC up_LwStichtagErgebnisse '1127',0
EXEC up_LwStichtagErgebnisse '1330',-3
EXEC up_LwStichtagErgebnisse '1430',0
EXEC up_LwStichtagErgebnisse '1498',-9
EXEC up_LwStichtagErgebnisse '1543',0
EXEC up_LwStichtagErgebnisse '1736',-6
EXEC up_LwStichtagErgebnisse '1760',-11
EXEC up_LwStichtagErgebnisse '1859',0
EXEC up_LwStichtagErgebnisse '1919',0
EXEC up_LwStichtagErgebnisse '1952',0
EXEC up_LwStichtagErgebnisse '1954',0
EXEC up_LwStichtagErgebnisse '2045',0
EXEC up_LwStichtagErgebnisse '2077',-1
EXEC up_LwStichtagErgebnisse '2172',-1
EXEC up_LwStichtagErgebnisse '2205',0
EXEC up_LwStichtagErgebnisse '2283',0
EXEC up_LwStichtagErgebnisse '1037',0
EXEC up_LwStichtagErgebnisse '1056',0
EXEC up_LwStichtagErgebnisse '1275',0
EXEC up_LwStichtagErgebnisse '1304',0
EXEC up_LwStichtagErgebnisse '1363',0
EXEC up_LwStichtagErgebnisse '1462',0
EXEC up_LwStichtagErgebnisse '1666',0
EXEC up_LwStichtagErgebnisse '1747',0
EXEC up_LwStichtagErgebnisse '1765',0
EXEC up_LwStichtagErgebnisse '1807',0
EXEC up_LwStichtagErgebnisse '2056',0
EXEC up_LwStichtagErgebnisse '2057',0
EXEC up_LwStichtagErgebnisse '2166',0
EXEC up_LwStichtagErgebnisse '2170',0
EXEC up_LwStichtagErgebnisse '2192',0
EXEC up_LwStichtagErgebnisse '2218',0
EXEC up_LwStichtagErgebnisse '2249',0
EXEC up_LwStichtagErgebnisse '2295',0
EXEC up_LwStichtagErgebnisse '1250',0
EXEC up_LwStichtagErgebnisse '1515',0
EXEC up_LwStichtagErgebnisse '1591',-1
EXEC up_LwStichtagErgebnisse '1672',0
EXEC up_LwStichtagErgebnisse '1725',-4
EXEC up_LwStichtagErgebnisse '1729',0
EXEC up_LwStichtagErgebnisse '1801',0
EXEC up_LwStichtagErgebnisse '1897',0
EXEC up_LwStichtagErgebnisse '1916',0
EXEC up_LwStichtagErgebnisse '2078',0
EXEC up_LwStichtagErgebnisse '2085',0
EXEC up_LwStichtagErgebnisse '2212',-3
EXEC up_LwStichtagErgebnisse '2238',0
EXEC up_LwStichtagErgebnisse '2242',0
EXEC up_LwStichtagErgebnisse '2243',0
EXEC up_LwStichtagErgebnisse '2271',0
EXEC up_LwStichtagErgebnisse '2327',0
EXEC up_LwStichtagErgebnisse '1180',-3
EXEC up_LwStichtagErgebnisse '1186',0
EXEC up_LwStichtagErgebnisse '1227',0
EXEC up_LwStichtagErgebnisse '1370',0
EXEC up_LwStichtagErgebnisse '1554',-27
EXEC up_LwStichtagErgebnisse '1670',-2
EXEC up_LwStichtagErgebnisse '1745',0
EXEC up_LwStichtagErgebnisse '1755',0
EXEC up_LwStichtagErgebnisse '1822',0
EXEC up_LwStichtagErgebnisse '2074',0
EXEC up_LwStichtagErgebnisse '2147',0
EXEC up_LwStichtagErgebnisse '2160',0
EXEC up_LwStichtagErgebnisse '2186',0
EXEC up_LwStichtagErgebnisse '2223',0
EXEC up_LwStichtagErgebnisse '2279',0
EXEC up_LwStichtagErgebnisse '2377',0
EXEC up_LwStichtagErgebnisse '2397',0
EXEC up_LwStichtagErgebnisse '2402',0
EXEC up_LwStichtagErgebnisse '1008',0
EXEC up_LwStichtagErgebnisse '1088',-4
EXEC up_LwStichtagErgebnisse '1125',0
EXEC up_LwStichtagErgebnisse '1141',0
EXEC up_LwStichtagErgebnisse '1216',0
EXEC up_LwStichtagErgebnisse '1239',0
EXEC up_LwStichtagErgebnisse '1310',-1
EXEC up_LwStichtagErgebnisse '1455',0
EXEC up_LwStichtagErgebnisse '1794',0
EXEC up_LwStichtagErgebnisse '1940',-1
EXEC up_LwStichtagErgebnisse '1975',0
EXEC up_LwStichtagErgebnisse '1983',0
EXEC up_LwStichtagErgebnisse '2008',0
EXEC up_LwStichtagErgebnisse '2048',0
EXEC up_LwStichtagErgebnisse '2157',0
EXEC up_LwStichtagErgebnisse '2225',0
EXEC up_LwStichtagErgebnisse '2396',0
EXEC up_LwStichtagErgebnisse '2446',0
EXEC up_LwStichtagErgebnisse '1006',0
EXEC up_LwStichtagErgebnisse '1271',0
EXEC up_LwStichtagErgebnisse '1272',0
EXEC up_LwStichtagErgebnisse '1523',0
EXEC up_LwStichtagErgebnisse '1629',0
EXEC up_LwStichtagErgebnisse '1806',0
EXEC up_LwStichtagErgebnisse '2071',0
EXEC up_LwStichtagErgebnisse '2197',0
EXEC up_LwStichtagErgebnisse '2199',0
EXEC up_LwStichtagErgebnisse '2235',0
EXEC up_LwStichtagErgebnisse '2237',0
EXEC up_LwStichtagErgebnisse '2333',0
EXEC up_LwStichtagErgebnisse '2347',0
EXEC up_LwStichtagErgebnisse '2385',0
EXEC up_LwStichtagErgebnisse '2403',0


commit
go

DROP PROCEDURE up_LwStichtagErgebnisse


/*
PROD result differencies ... 157


select h2.NUMMER, x.SIND_BASIS_BEDINGUNGEN_ERFUELLT, x.BASIS_BEDINGUNGEN_TEST_DATUM, b.SIND_BASIS_BEDINGUNGEN_ERFUELLT as calculated_by_sms, hb.NUMMER as hnummer_from_sms_calculation
from BACKUP_PLANER_STICHTAG_PERIODE_ERGEBNIS_LW_201907 b
     full outer join (select e.SIND_BASIS_BEDINGUNGEN_ERFUELLT, e.ID_HAENDLER, e.BASIS_BEDINGUNGEN_TEST_DATUM
	                  from PLANER_STICHTAG_PERIODE_ERGEBNIS e 
                           join PLANER_STICHTAG_PERIODE psp on (psp.ID_PLANER_STICHTAG_PERIODE = e.ID_PLANER_STICHTAG_PERIODE)
                           join MODELL_SET_GRUPPE msg on (msg.ID_MODELL_SET_GRUPPE = psp.ID_MODELL_SET_GRUPPE)
                      where msg.NUTZUNG_TYP = 'LW' and msg.JAHR = 2019
		                    and psp.DATUM_VON = '2019-07-01' and psp.DATUM_BIS = '2019-07-31'
                      ) x on (b.ID_HAENDLER = x.ID_HAENDLER)
     left outer join HAENDLER hb on (hb.ID_HAENDLER = b.ID_HAENDLER) 
     left outer join HAENDLER h2 on (h2.ID_HAENDLER = x.ID_HAENDLER) 
where (x.SIND_BASIS_BEDINGUNGEN_ERFUELLT is null or x.SIND_BASIS_BEDINGUNGEN_ERFUELLT <> b.SIND_BASIS_BEDINGUNGEN_ERFUELLT or b.ID_HAENDLER is null)

*/