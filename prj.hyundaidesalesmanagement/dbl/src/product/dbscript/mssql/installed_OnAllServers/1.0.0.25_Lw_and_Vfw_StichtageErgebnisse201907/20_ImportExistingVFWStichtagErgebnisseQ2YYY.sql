-- select * from PLANER_STICHTAG_PERIODE
-- select * from PLANER_STICHTAG_PERIODE_ERGEBNIS

set nocount off
go

create table BACKUP_PLANER_STICHTAG_PERIODE_ERGEBNIS_VFW_201907 (
  ID_HAENDLER int NOT NULL,
  SIND_BASIS_BEDINGUNGEN_ERFUELLT bit not null,
  BASIS_BEDINGUNGEN_TEST_DATUM date)
go

insert into BACKUP_PLANER_STICHTAG_PERIODE_ERGEBNIS_VFW_201907 (ID_HAENDLER, SIND_BASIS_BEDINGUNGEN_ERFUELLT, BASIS_BEDINGUNGEN_TEST_DATUM)
select e.ID_HAENDLER, e.SIND_BASIS_BEDINGUNGEN_ERFUELLT, e.BASIS_BEDINGUNGEN_TEST_DATUM
from PLANER_STICHTAG_PERIODE_ERGEBNIS e 
     join PLANER_STICHTAG_PERIODE psp on (psp.ID_PLANER_STICHTAG_PERIODE = e.ID_PLANER_STICHTAG_PERIODE)
     join MODELL_SET_GRUPPE msg on (msg.ID_MODELL_SET_GRUPPE = psp.ID_MODELL_SET_GRUPPE)
  where msg.NUTZUNG_TYP = 'VFW' and msg.JAHR = 2019
		and psp.DATUM_VON = '2019-07-01' and psp.DATUM_BIS = '2019-09-30'
-- 320 prod

-- select * from BACKUP_PLANER_STICHTAG_PERIODE_ERGEBNIS_VFW_201907		 
-- select * from PLANER_STICHTAG_PERIODE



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
										and msg.NUTZUNG_TYP = 'VFW' 
										and msg.JAHR = 2019
										and psp.DATUM_VON = '2019-07-01' 
										and psp.DATUM_BIS = '2019-09-30')
				  )
	   	   )
go
-- 5 prod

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
										and msg.NUTZUNG_TYP = 'VFW' 
										and msg.JAHR = 2019
										and psp.DATUM_VON = '2019-07-01' 
										and psp.DATUM_BIS = '2019-09-30')
				  )
	   	   )
go
-- 9654 prod

delete -- select * 
from PLANER_STICHTAG_PERIODE_ERGEBNIS_MODELL_SET
where ID_PLANER_STICHTAG_PERIODE_ERGEBNIS 
      in (select ID_PLANER_STICHTAG_PERIODE_ERGEBNIS  
			from PLANER_STICHTAG_PERIODE_ERGEBNIS  
			where exists (select * 
						  from PLANER_STICHTAG_PERIODE psp 
							   join MODELL_SET_GRUPPE msg on (msg.ID_MODELL_SET_GRUPPE = psp.ID_MODELL_SET_GRUPPE)
						  where psp.ID_PLANER_STICHTAG_PERIODE = PLANER_STICHTAG_PERIODE_ERGEBNIS.ID_PLANER_STICHTAG_PERIODE
								and msg.NUTZUNG_TYP = 'VFW' 
										and msg.JAHR = 2019
										and psp.DATUM_VON = '2019-07-01' 
										and psp.DATUM_BIS = '2019-09-30')
          )
go
-- 3520 prod

delete -- select * 
from PLANER_STICHTAG_PERIODE_ERGEBNIS  
where exists (select * 
              from PLANER_STICHTAG_PERIODE psp 
			       join MODELL_SET_GRUPPE msg on (msg.ID_MODELL_SET_GRUPPE = psp.ID_MODELL_SET_GRUPPE)
			  where psp.ID_PLANER_STICHTAG_PERIODE = PLANER_STICHTAG_PERIODE_ERGEBNIS.ID_PLANER_STICHTAG_PERIODE
                    and msg.NUTZUNG_TYP = 'VFW' 
										and msg.JAHR = 2019
										and psp.DATUM_VON = '2019-07-01' 
										and psp.DATUM_BIS = '2019-09-30')
go

-- 320 prod





CREATE PROCEDURE up_VfwStichtagErgebnisse
	@HNummer varchar(4),
	@MissingIn1 int
AS
BEGIN
  insert into PLANER_STICHTAG_PERIODE_ERGEBNIS (ID_HAENDLER, ID_PLANER_STICHTAG_PERIODE, SIND_BASIS_BEDINGUNGEN_ERFUELLT, BASIS_BEDINGUNGEN_TEST_DATUM)
  select h.ID_HAENDLER, 
         psp.ID_PLANER_STICHTAG_PERIODE, 
         -- case when @MissingIn1 >= 0 then convert(bit, 1) else convert(bit, 0) end,
		 -- a wish from 
		 case when @MissingIn1 < 0 then convert(bit, 0) when @MissingIn1 >= 0 then convert(bit, 1) else null /*NN field - should never happen*/ end,
		 '2019-07-13 08:30'
  from HAENDLER h,
       MODELL_SET_GRUPPE msg
	   join PLANER_STICHTAG_PERIODE psp on (msg.ID_MODELL_SET_GRUPPE = psp.ID_MODELL_SET_GRUPPE)
  where h.NUMMER = @HNummer
        and msg.NUTZUNG_TYP = 'VFW'
		and psp.DATUM_VON = '2019-07-01' and psp.DATUM_BIS = '2019-09-30'

END
go

-- select * from PLANER_STICHTAG_PERIODE
-- delete from PLANER_STICHTAG_PERIODE_ERGEBNIS
-- select * from PLANER_STICHTAG_PERIODE_ERGEBNIS


begin tran





EXEC up_VfwStichtagErgebnisse '1035', 0
EXEC up_VfwStichtagErgebnisse '1380', 0
EXEC up_VfwStichtagErgebnisse '1401', 0
EXEC up_VfwStichtagErgebnisse '1735', 0
EXEC up_VfwStichtagErgebnisse '1814', 0
EXEC up_VfwStichtagErgebnisse '1816', 0
EXEC up_VfwStichtagErgebnisse '1936', 0
EXEC up_VfwStichtagErgebnisse '1968', 0
EXEC up_VfwStichtagErgebnisse '1988', 0
EXEC up_VfwStichtagErgebnisse '2169', 0
EXEC up_VfwStichtagErgebnisse '2273', 0
EXEC up_VfwStichtagErgebnisse '2387', 0
EXEC up_VfwStichtagErgebnisse '1240', -5
EXEC up_VfwStichtagErgebnisse '1303', 0
EXEC up_VfwStichtagErgebnisse '1414', 0
EXEC up_VfwStichtagErgebnisse '1566', 0
EXEC up_VfwStichtagErgebnisse '1583', 0
EXEC up_VfwStichtagErgebnisse '2050', 0
EXEC up_VfwStichtagErgebnisse '2104', 0
EXEC up_VfwStichtagErgebnisse '2203', 0
EXEC up_VfwStichtagErgebnisse '2246', 0
EXEC up_VfwStichtagErgebnisse '2256', 0
EXEC up_VfwStichtagErgebnisse '2265', 0
EXEC up_VfwStichtagErgebnisse '2306', 0
EXEC up_VfwStichtagErgebnisse '1063', 0
EXEC up_VfwStichtagErgebnisse '1659', 0
EXEC up_VfwStichtagErgebnisse '1695', 0
EXEC up_VfwStichtagErgebnisse '1758', 0
EXEC up_VfwStichtagErgebnisse '2100', 0
EXEC up_VfwStichtagErgebnisse '2107', 0
EXEC up_VfwStichtagErgebnisse '2138', 0
EXEC up_VfwStichtagErgebnisse '2159', 0
EXEC up_VfwStichtagErgebnisse '2258', 0
EXEC up_VfwStichtagErgebnisse '2427', -12
EXEC up_VfwStichtagErgebnisse '2431', 0
EXEC up_VfwStichtagErgebnisse '2454', 0
EXEC up_VfwStichtagErgebnisse '1201', 0
EXEC up_VfwStichtagErgebnisse '1266', 0
EXEC up_VfwStichtagErgebnisse '1764', 0
EXEC up_VfwStichtagErgebnisse '1912', 0
EXEC up_VfwStichtagErgebnisse '1943', 0
EXEC up_VfwStichtagErgebnisse '1944', 0
EXEC up_VfwStichtagErgebnisse '1974', 0
EXEC up_VfwStichtagErgebnisse '2134', 0
EXEC up_VfwStichtagErgebnisse '2158', 0
EXEC up_VfwStichtagErgebnisse '2191', 0
EXEC up_VfwStichtagErgebnisse '2241', 0
EXEC up_VfwStichtagErgebnisse '2257', 0
EXEC up_VfwStichtagErgebnisse '2259', 0
EXEC up_VfwStichtagErgebnisse '2323', 0
EXEC up_VfwStichtagErgebnisse '2325', -5
EXEC up_VfwStichtagErgebnisse '2405', 0
EXEC up_VfwStichtagErgebnisse '2433', 0
EXEC up_VfwStichtagErgebnisse '1269', 0
EXEC up_VfwStichtagErgebnisse '1294', 0
EXEC up_VfwStichtagErgebnisse '1385', 0
EXEC up_VfwStichtagErgebnisse '1400', 0
EXEC up_VfwStichtagErgebnisse '1559', 0
EXEC up_VfwStichtagErgebnisse '1945', 0
EXEC up_VfwStichtagErgebnisse '1973', 0
EXEC up_VfwStichtagErgebnisse '2044', 0
EXEC up_VfwStichtagErgebnisse '2065', 0
EXEC up_VfwStichtagErgebnisse '2069', 0
EXEC up_VfwStichtagErgebnisse '2190', 0
EXEC up_VfwStichtagErgebnisse '2224', 0
EXEC up_VfwStichtagErgebnisse '2292', 0
EXEC up_VfwStichtagErgebnisse '2341', 0
EXEC up_VfwStichtagErgebnisse '1158', 0
EXEC up_VfwStichtagErgebnisse '1165', 0
EXEC up_VfwStichtagErgebnisse '1662', 0
EXEC up_VfwStichtagErgebnisse '1888', 0
EXEC up_VfwStichtagErgebnisse '1976', 0
EXEC up_VfwStichtagErgebnisse '2005', 0
EXEC up_VfwStichtagErgebnisse '2105', 0
EXEC up_VfwStichtagErgebnisse '2119', 0
EXEC up_VfwStichtagErgebnisse '2162', 0
EXEC up_VfwStichtagErgebnisse '2255', 0
EXEC up_VfwStichtagErgebnisse '2393', 0
EXEC up_VfwStichtagErgebnisse '1064', 0
EXEC up_VfwStichtagErgebnisse '1077', 0
EXEC up_VfwStichtagErgebnisse '1321', 0
EXEC up_VfwStichtagErgebnisse '1500', 0
EXEC up_VfwStichtagErgebnisse '1622', 0
EXEC up_VfwStichtagErgebnisse '1723', 0
EXEC up_VfwStichtagErgebnisse '1754', 0
EXEC up_VfwStichtagErgebnisse '2116', 0
EXEC up_VfwStichtagErgebnisse '2127', 0
EXEC up_VfwStichtagErgebnisse '2150', 0
EXEC up_VfwStichtagErgebnisse '2168', 0
EXEC up_VfwStichtagErgebnisse '2210', 0
EXEC up_VfwStichtagErgebnisse '2226', 0
EXEC up_VfwStichtagErgebnisse '2239', 0
EXEC up_VfwStichtagErgebnisse '2263', 0
EXEC up_VfwStichtagErgebnisse '2311', 0
EXEC up_VfwStichtagErgebnisse '2348', 0
EXEC up_VfwStichtagErgebnisse '2445', 0
EXEC up_VfwStichtagErgebnisse '1086', 0
EXEC up_VfwStichtagErgebnisse '1257', 0
EXEC up_VfwStichtagErgebnisse '1308', 0
EXEC up_VfwStichtagErgebnisse '1495', 0
EXEC up_VfwStichtagErgebnisse '1584', 0
EXEC up_VfwStichtagErgebnisse '1750', 0
EXEC up_VfwStichtagErgebnisse '1767', 0
EXEC up_VfwStichtagErgebnisse '1799', 0
EXEC up_VfwStichtagErgebnisse '1917', 0
EXEC up_VfwStichtagErgebnisse '1939', 0
EXEC up_VfwStichtagErgebnisse '1949', 0
EXEC up_VfwStichtagErgebnisse '2049', 0
EXEC up_VfwStichtagErgebnisse '2120', 0
EXEC up_VfwStichtagErgebnisse '2129', 0
EXEC up_VfwStichtagErgebnisse '2174', 0
EXEC up_VfwStichtagErgebnisse '2322', 0
EXEC up_VfwStichtagErgebnisse '2332', 0
EXEC up_VfwStichtagErgebnisse '2339', 0
EXEC up_VfwStichtagErgebnisse '2394', 0
EXEC up_VfwStichtagErgebnisse '1195', 0
EXEC up_VfwStichtagErgebnisse '1279', 0
EXEC up_VfwStichtagErgebnisse '1553', 0
EXEC up_VfwStichtagErgebnisse '1689', 0
EXEC up_VfwStichtagErgebnisse '1691', 0
EXEC up_VfwStichtagErgebnisse '1721', 0
EXEC up_VfwStichtagErgebnisse '1738', 0
EXEC up_VfwStichtagErgebnisse '1948', 0
EXEC up_VfwStichtagErgebnisse '2009', 0
EXEC up_VfwStichtagErgebnisse '2026', 0
EXEC up_VfwStichtagErgebnisse '2033', 0
EXEC up_VfwStichtagErgebnisse '2080', 0
EXEC up_VfwStichtagErgebnisse '2101', 0
EXEC up_VfwStichtagErgebnisse '2154', 0
EXEC up_VfwStichtagErgebnisse '2260', 0
EXEC up_VfwStichtagErgebnisse '2269', 0
EXEC up_VfwStichtagErgebnisse '2328', 0
EXEC up_VfwStichtagErgebnisse '2360', 0
EXEC up_VfwStichtagErgebnisse '2363', 0
EXEC up_VfwStichtagErgebnisse '2372', 0
EXEC up_VfwStichtagErgebnisse '2440', 0
EXEC up_VfwStichtagErgebnisse '1232', 0
EXEC up_VfwStichtagErgebnisse '1242', 0
EXEC up_VfwStichtagErgebnisse '1273', 0
EXEC up_VfwStichtagErgebnisse '1693', 0
EXEC up_VfwStichtagErgebnisse '1728', 0
EXEC up_VfwStichtagErgebnisse '1808', 0
EXEC up_VfwStichtagErgebnisse '1947', 0
EXEC up_VfwStichtagErgebnisse '1956', 0
EXEC up_VfwStichtagErgebnisse '1967', 0
EXEC up_VfwStichtagErgebnisse '2054', 0
EXEC up_VfwStichtagErgebnisse '2211', 0
EXEC up_VfwStichtagErgebnisse '2267', 0
EXEC up_VfwStichtagErgebnisse '2282', 0
EXEC up_VfwStichtagErgebnisse '2288', 0
EXEC up_VfwStichtagErgebnisse '2315', 0
EXEC up_VfwStichtagErgebnisse '2317', 0
EXEC up_VfwStichtagErgebnisse '2331', 0
EXEC up_VfwStichtagErgebnisse '2392', 0
EXEC up_VfwStichtagErgebnisse '1420', 0
EXEC up_VfwStichtagErgebnisse '1639', 0
EXEC up_VfwStichtagErgebnisse '1727', 0
EXEC up_VfwStichtagErgebnisse '1869', 0
EXEC up_VfwStichtagErgebnisse '1890', 0
EXEC up_VfwStichtagErgebnisse '1905', 0
EXEC up_VfwStichtagErgebnisse '2059', 0
EXEC up_VfwStichtagErgebnisse '2082', 0
EXEC up_VfwStichtagErgebnisse '2285', 0
EXEC up_VfwStichtagErgebnisse '2344', 0
EXEC up_VfwStichtagErgebnisse '2353', 0
EXEC up_VfwStichtagErgebnisse '2371', 0
EXEC up_VfwStichtagErgebnisse '2400', 0
EXEC up_VfwStichtagErgebnisse '2430', 0
EXEC up_VfwStichtagErgebnisse '2442', 0
EXEC up_VfwStichtagErgebnisse '1660', 0
EXEC up_VfwStichtagErgebnisse '1726', 0
EXEC up_VfwStichtagErgebnisse '1821', 0
EXEC up_VfwStichtagErgebnisse '1823', 0
EXEC up_VfwStichtagErgebnisse '1887', 0
EXEC up_VfwStichtagErgebnisse '1895', -16
EXEC up_VfwStichtagErgebnisse '1915', 0
EXEC up_VfwStichtagErgebnisse '2072', 0
EXEC up_VfwStichtagErgebnisse '2091', 0
EXEC up_VfwStichtagErgebnisse '2152', 0
EXEC up_VfwStichtagErgebnisse '2232', 0
EXEC up_VfwStichtagErgebnisse '2368', 0
EXEC up_VfwStichtagErgebnisse '2370', 0
EXEC up_VfwStichtagErgebnisse '2395', 0
EXEC up_VfwStichtagErgebnisse '2416', 0
EXEC up_VfwStichtagErgebnisse '2438', 0
EXEC up_VfwStichtagErgebnisse '2455', 0
EXEC up_VfwStichtagErgebnisse '1157', 0
EXEC up_VfwStichtagErgebnisse '1651', 0
EXEC up_VfwStichtagErgebnisse '1692', 0
EXEC up_VfwStichtagErgebnisse '1800', 0
EXEC up_VfwStichtagErgebnisse '1937', 0
EXEC up_VfwStichtagErgebnisse '1941', 0
EXEC up_VfwStichtagErgebnisse '2040', 0
EXEC up_VfwStichtagErgebnisse '2165', 0
EXEC up_VfwStichtagErgebnisse '2185', 0
EXEC up_VfwStichtagErgebnisse '2189', 0
EXEC up_VfwStichtagErgebnisse '2195', 0
EXEC up_VfwStichtagErgebnisse '2201', 0
EXEC up_VfwStichtagErgebnisse '2346', 0
EXEC up_VfwStichtagErgebnisse '2398', 0
EXEC up_VfwStichtagErgebnisse '2426', 0
EXEC up_VfwStichtagErgebnisse '1208', 0
EXEC up_VfwStichtagErgebnisse '1237', 0
EXEC up_VfwStichtagErgebnisse '1640', 0
EXEC up_VfwStichtagErgebnisse '1680', 0
EXEC up_VfwStichtagErgebnisse '1683', 0
EXEC up_VfwStichtagErgebnisse '1687', -14
EXEC up_VfwStichtagErgebnisse '1732', 0
EXEC up_VfwStichtagErgebnisse '1753', 0
EXEC up_VfwStichtagErgebnisse '1874', 0
EXEC up_VfwStichtagErgebnisse '1971', 0
EXEC up_VfwStichtagErgebnisse '2037', 0
EXEC up_VfwStichtagErgebnisse '2176', 0
EXEC up_VfwStichtagErgebnisse '2179', 0
EXEC up_VfwStichtagErgebnisse '2236', 0
EXEC up_VfwStichtagErgebnisse '2254', 0
EXEC up_VfwStichtagErgebnisse '2266', 0
EXEC up_VfwStichtagErgebnisse '2289', 0
EXEC up_VfwStichtagErgebnisse '2357', 0
EXEC up_VfwStichtagErgebnisse '1126', 0
EXEC up_VfwStichtagErgebnisse '1127', 0
EXEC up_VfwStichtagErgebnisse '1330', 0
EXEC up_VfwStichtagErgebnisse '1430', 0
EXEC up_VfwStichtagErgebnisse '1498', 0
EXEC up_VfwStichtagErgebnisse '1543', 0
EXEC up_VfwStichtagErgebnisse '1736', 0
EXEC up_VfwStichtagErgebnisse '1760', 0
EXEC up_VfwStichtagErgebnisse '1859', 0
EXEC up_VfwStichtagErgebnisse '1919', 0
EXEC up_VfwStichtagErgebnisse '1952', 0
EXEC up_VfwStichtagErgebnisse '1954', 0
EXEC up_VfwStichtagErgebnisse '2045', 0
EXEC up_VfwStichtagErgebnisse '2077', 0
EXEC up_VfwStichtagErgebnisse '2172', 0
EXEC up_VfwStichtagErgebnisse '2205', 0
EXEC up_VfwStichtagErgebnisse '2283', -4
EXEC up_VfwStichtagErgebnisse '1037', 0
EXEC up_VfwStichtagErgebnisse '1056', 0
EXEC up_VfwStichtagErgebnisse '1275', 0
EXEC up_VfwStichtagErgebnisse '1304', 0
EXEC up_VfwStichtagErgebnisse '1363', 0
EXEC up_VfwStichtagErgebnisse '1462', 0
EXEC up_VfwStichtagErgebnisse '1666', 0
EXEC up_VfwStichtagErgebnisse '1747', 0
EXEC up_VfwStichtagErgebnisse '1765', 0
EXEC up_VfwStichtagErgebnisse '1807', 0
EXEC up_VfwStichtagErgebnisse '2056', 0
EXEC up_VfwStichtagErgebnisse '2057', 0
EXEC up_VfwStichtagErgebnisse '2166', 0
EXEC up_VfwStichtagErgebnisse '2192', 0
EXEC up_VfwStichtagErgebnisse '2218', 0
EXEC up_VfwStichtagErgebnisse '2249', 0
EXEC up_VfwStichtagErgebnisse '2295', 0
EXEC up_VfwStichtagErgebnisse '2170', 0
EXEC up_VfwStichtagErgebnisse '1250', 0
EXEC up_VfwStichtagErgebnisse '1515', 0
EXEC up_VfwStichtagErgebnisse '1591', 0
EXEC up_VfwStichtagErgebnisse '1725', -4
EXEC up_VfwStichtagErgebnisse '1672', 0
EXEC up_VfwStichtagErgebnisse '1729', 0
EXEC up_VfwStichtagErgebnisse '1897', 0
EXEC up_VfwStichtagErgebnisse '1916', 0
EXEC up_VfwStichtagErgebnisse '2078', 0
EXEC up_VfwStichtagErgebnisse '2085', 0
EXEC up_VfwStichtagErgebnisse '2212', 0
EXEC up_VfwStichtagErgebnisse '2238', 0
EXEC up_VfwStichtagErgebnisse '2242', 0
EXEC up_VfwStichtagErgebnisse '2243', 0
EXEC up_VfwStichtagErgebnisse '2271', 0
EXEC up_VfwStichtagErgebnisse '2299', -15
EXEC up_VfwStichtagErgebnisse '2327', 0
EXEC up_VfwStichtagErgebnisse '1801', 0
EXEC up_VfwStichtagErgebnisse '1180', 0
EXEC up_VfwStichtagErgebnisse '1186', 0
EXEC up_VfwStichtagErgebnisse '1227', 0
EXEC up_VfwStichtagErgebnisse '1370', 0
EXEC up_VfwStichtagErgebnisse '1554', 0
EXEC up_VfwStichtagErgebnisse '1670', 0
EXEC up_VfwStichtagErgebnisse '1745', 0
EXEC up_VfwStichtagErgebnisse '1755', 0
EXEC up_VfwStichtagErgebnisse '1822', 0
EXEC up_VfwStichtagErgebnisse '2074', 0
EXEC up_VfwStichtagErgebnisse '2147', 0
EXEC up_VfwStichtagErgebnisse '2160', 0
EXEC up_VfwStichtagErgebnisse '2186', 0
EXEC up_VfwStichtagErgebnisse '2223', 0
EXEC up_VfwStichtagErgebnisse '2279', 0
EXEC up_VfwStichtagErgebnisse '2377', 0
EXEC up_VfwStichtagErgebnisse '2397', 0
EXEC up_VfwStichtagErgebnisse '2402', 0
EXEC up_VfwStichtagErgebnisse '1008', 0
EXEC up_VfwStichtagErgebnisse '1088', 0
EXEC up_VfwStichtagErgebnisse '1125', 0
EXEC up_VfwStichtagErgebnisse '1141', 0
EXEC up_VfwStichtagErgebnisse '1216', 0
EXEC up_VfwStichtagErgebnisse '1239', 0
EXEC up_VfwStichtagErgebnisse '1310', 0
EXEC up_VfwStichtagErgebnisse '1455', 0
EXEC up_VfwStichtagErgebnisse '1794', 0
EXEC up_VfwStichtagErgebnisse '1940', 0
EXEC up_VfwStichtagErgebnisse '1975', 0
EXEC up_VfwStichtagErgebnisse '1983', 0
EXEC up_VfwStichtagErgebnisse '2008', 0
EXEC up_VfwStichtagErgebnisse '2048', 0
EXEC up_VfwStichtagErgebnisse '2157', 0
EXEC up_VfwStichtagErgebnisse '2225', 0
EXEC up_VfwStichtagErgebnisse '2396', 0
EXEC up_VfwStichtagErgebnisse '2446', 0
EXEC up_VfwStichtagErgebnisse '1006', 0
EXEC up_VfwStichtagErgebnisse '1271', 0
EXEC up_VfwStichtagErgebnisse '1272', 0
EXEC up_VfwStichtagErgebnisse '1523', 0
EXEC up_VfwStichtagErgebnisse '1629', 0
EXEC up_VfwStichtagErgebnisse '1806', 0
EXEC up_VfwStichtagErgebnisse '2071', 0
EXEC up_VfwStichtagErgebnisse '2197', 0
EXEC up_VfwStichtagErgebnisse '2199', 0
EXEC up_VfwStichtagErgebnisse '2235', 0
EXEC up_VfwStichtagErgebnisse '2237', 0
EXEC up_VfwStichtagErgebnisse '2333', 0
EXEC up_VfwStichtagErgebnisse '2347', 0
EXEC up_VfwStichtagErgebnisse '2385', 0
EXEC up_VfwStichtagErgebnisse '2403', 0


/*

A wish from Hyundai not to create Ausnahmegenehmigungen:
Zur Vorführwagenhaltung würde ich Sie bitten alle Händler bis auf die drei genannten als komplett erfüllt zu setzen, 
da die fehlenden Modelle teilweise von uns nicht lieferbar waren 
oder nicht rechtzeitig zum Prüftermin fakturiert werden konnten, 
eine Ausnahmegenehmigung wäre hierbei nicht nötig. Ansonsten schlage ich vor, falls dies nicht möglich ist
als Ausnahmegenehmigung zu schreiben „Lieferbarkeit zum Prüftermin nicht möglich“.


-- The following statement uses the fact there is only one VFW-periode now
insert into PLANER_AUSNAHMEGENEHMIGUNG (ID_HAENDLER, ID_PLANER_STICHTAG_PERIODE, BEGRUENDUNG)
select e.ID_HAENDLER, e.ID_PLANER_STICHTAG_PERIODE, 'Sonderzusage'
from PLANER_STICHTAG_PERIODE_ERGEBNIS e
     join PLANER_STICHTAG_PERIODE p on (e.ID_PLANER_STICHTAG_PERIODE = p.ID_PLANER_STICHTAG_PERIODE)
	 join MODELL_SET_GRUPPE msg on (p.ID_MODELL_SET_GRUPPE = msg.ID_MODELL_SET_GRUPPE)
	 join HAENDLER h on (e.ID_HAENDLER = h.ID_HAENDLER)
where msg.NUTZUNG_TYP = 'VFW'
     and e.SIND_BASIS_BEDINGUNGEN_ERFUELLT = 0
	 and h.NUMMER not in (1895, 1766, 2212)
*/

/*

select * from PLANER_STICHTAG_PERIODE_ERGEBNIS
select * from PLANER_AUSNAHMEGENEHMIGUNG
delete from PLANER_AUSNAHMEGENEHMIGUNG    where ID_PLANER_STICHTAG_PERIODE > 10


select ID_HAENDLER
from PLANER_STICHTAG_PERIODE_ERGEBNIS e
     join PLANER_STICHTAG_PERIODE p on (e.ID_PLANER_STICHTAG_PERIODE = p.ID_PLANER_STICHTAG_PERIODE)
	 join MODELL_SET_GRUPPE msg on (p.ID_MODELL_SET_GRUPPE = msg.ID_MODELL_SET_GRUPPE)
where msg.NUTZUNG_TYP = 'VFW'
order by ID_HAENDLER

select e.ID_HAENDLER, count(*) 
from PLANER_STICHTAG_PERIODE_ERGEBNIS e
     join PLANER_STICHTAG_PERIODE p on (e.ID_PLANER_STICHTAG_PERIODE = p.ID_PLANER_STICHTAG_PERIODE)
	 join MODELL_SET_GRUPPE msg on (p.ID_MODELL_SET_GRUPPE = msg.ID_MODELL_SET_GRUPPE)
where msg.NUTZUNG_TYP = 'VFW'
group by e.ID_HAENDLER
having count(*) > 1
*/



-- select NUMMER, SUBSTRING(SAP_NUMMER, 7, 4) from HAENDLER where NUMMER <> SUBSTRING(SAP_NUMMER, 7, 4)

commit
go

DROP PROCEDURE up_VfwStichtagErgebnisse


/*
PROD result differencies ... 163 


select h2.NUMMER, x.SIND_BASIS_BEDINGUNGEN_ERFUELLT, x.BASIS_BEDINGUNGEN_TEST_DATUM, b.SIND_BASIS_BEDINGUNGEN_ERFUELLT as calculated_by_sms, hb.NUMMER as hnummer_from_sms_calculation
from BACKUP_PLANER_STICHTAG_PERIODE_ERGEBNIS_VFW_201907 b
     full outer join (select e.SIND_BASIS_BEDINGUNGEN_ERFUELLT, e.ID_HAENDLER, e.BASIS_BEDINGUNGEN_TEST_DATUM
	                  from PLANER_STICHTAG_PERIODE_ERGEBNIS e 
                           join PLANER_STICHTAG_PERIODE psp on (psp.ID_PLANER_STICHTAG_PERIODE = e.ID_PLANER_STICHTAG_PERIODE)
                           join MODELL_SET_GRUPPE msg on (msg.ID_MODELL_SET_GRUPPE = psp.ID_MODELL_SET_GRUPPE)
                      where msg.NUTZUNG_TYP = 'VFW' and msg.JAHR = 2019
		                    and psp.DATUM_VON = '2019-07-01' and psp.DATUM_BIS = '2019-09-30'
                      ) x on (b.ID_HAENDLER = x.ID_HAENDLER)
     left outer join HAENDLER hb on (hb.ID_HAENDLER = b.ID_HAENDLER) 
     left outer join HAENDLER h2 on (h2.ID_HAENDLER = x.ID_HAENDLER) 
where (x.SIND_BASIS_BEDINGUNGEN_ERFUELLT is null or x.SIND_BASIS_BEDINGUNGEN_ERFUELLT <> b.SIND_BASIS_BEDINGUNGEN_ERFUELLT or b.ID_HAENDLER is null)

*/

/*
ALTER TABLE PLANER_STICHTAG_PERIODE_ERGEBNIS DISABLE TRIGGER tgau_PLANER_STICHTAG_PERIODE_ERGEBNIS

update PLANER_STICHTAG_PERIODE_ERGEBNIS 
set BASIS_BEDINGUNGEN_TEST_DATUM = '2019-07-13 08:30'
where ID_PLANER_STICHTAG_PERIODE = (select psp.ID_PLANER_STICHTAG_PERIODE
                                    from MODELL_SET_GRUPPE msg
 	                                     join PLANER_STICHTAG_PERIODE psp on (msg.ID_MODELL_SET_GRUPPE = psp.ID_MODELL_SET_GRUPPE)
                                    where msg.NUTZUNG_TYP = 'VFW'
		                                  and psp.DATUM_VON = '2019-07-01' and psp.DATUM_BIS = '2019-09-30')
ALTER TABLE PLANER_STICHTAG_PERIODE_ERGEBNIS ENABLE TRIGGER tgau_PLANER_STICHTAG_PERIODE_ERGEBNIS
*/										  										  