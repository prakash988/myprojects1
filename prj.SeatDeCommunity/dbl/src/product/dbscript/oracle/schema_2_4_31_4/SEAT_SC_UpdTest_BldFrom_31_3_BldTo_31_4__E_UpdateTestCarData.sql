-- Created by Artur Linhart on 30.3.2016 according to task
-- https://issues.bcpraha.com/browse/SEASC-565
-- 1) Generate 50 car records into the test table TSY_CAR. Copy the car records from the productive database vwb_p2062 view V_ESR_GS_CAR. Use the records where COMMISSION_YEAR = 2016 and SELLING_DATE is not null and SALE_REPORTING_DATE is not null. Set 42153 as the dealer number.
--
--

update TSY_CAR
set SELLING_DATE = to_date('2016-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), SALE_REPORTING_DATE = to_date('2016-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
where CAR_ID between 1000 and 1049;

commit;
