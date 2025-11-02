/*
  Update the ZIP sales area rules

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction
go



update zsa
set sales_area_id = (select s2.sales_area_id from lsy_sales_area s2 where s2.mandant_id = sa.mandant_id and s2.sales_area_code = '104')
from lsy_zip_sales_area zsa
     join lsy_sales_area sa on (sa.sales_area_id = zsa.sales_area_id)
where zsa.zip_rule in ('33', '35', '36', '98') and zsa.included = 1;




insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  36,
  sales_area_id,
  '95',
  1
from lsy_sales_area
where mandant_id = 1 and sales_area_code = '104';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  37,
  sales_area_id,
  '96',
  1
from lsy_sales_area
where mandant_id = 1 and sales_area_code = '104';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  38,
  sales_area_id,
  '95',
  0
from lsy_sales_area
where mandant_id = 1 and sales_area_code = '101';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  39,
  sales_area_id,
  '96',
  0
from lsy_sales_area
where mandant_id = 1 and sales_area_code = '101';


insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  40,
  sales_area_id,
  '17',
  1
from lsy_sales_area
where mandant_id = 1 and sales_area_code = '103';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  41,
  sales_area_id,
  '18',
  1
from lsy_sales_area
where mandant_id = 1 and sales_area_code = '103';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  42,
  sales_area_id,
  '19',
  1
from lsy_sales_area
where mandant_id = 1 and sales_area_code = '103';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  43,
  sales_area_id,
  '17',
  0
from lsy_sales_area
where mandant_id = 1 and sales_area_code = '112';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  44,
  sales_area_id,
  '18',
  0
from lsy_sales_area
where mandant_id = 1 and sales_area_code = '112';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  45,
  sales_area_id,
  '19',
  0
from lsy_sales_area
where mandant_id = 1 and sales_area_code = '112';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  46,
  sales_area_id,
  '32',
  0
from lsy_sales_area
where mandant_id = 1 and sales_area_code = '103';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  47,
  sales_area_id,
  '34',
  0
from lsy_sales_area
where mandant_id = 1 and sales_area_code = '103';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  48,
  sales_area_id,
  '37',
  0
from lsy_sales_area
where mandant_id = 1 and sales_area_code = '103';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  49,
  sales_area_id,
  '38',
  0
from lsy_sales_area
where mandant_id = 1 and sales_area_code = '103';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  50,
  sales_area_id,
  '32',
  1
from lsy_sales_area
where mandant_id = 1 and sales_area_code = '104';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  51,
  sales_area_id,
  '34',
  1
from lsy_sales_area
where mandant_id = 1 and sales_area_code = '104';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  52,
  sales_area_id,
  '37',
  1
from lsy_sales_area
where mandant_id = 1 and sales_area_code = '104';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  53,
  sales_area_id,
  '38',
  1
from lsy_sales_area
where mandant_id = 1 and sales_area_code = '104';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  54,
  sales_area_id,
  '57',
  1
from lsy_sales_area
where mandant_id = 1 and sales_area_code = '104';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  55,
  sales_area_id,
  '57',
  0
from lsy_sales_area
where mandant_id = 1 and sales_area_code = '111';




insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  1036,
  sales_area_id,
  '95',
  1
from lsy_sales_area
where mandant_id = 2 and sales_area_code = '104';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  1037,
  sales_area_id,
  '96',
  1
from lsy_sales_area
where mandant_id = 2 and sales_area_code = '104';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  1038,
  sales_area_id,
  '95',
  0
from lsy_sales_area
where mandant_id = 2 and sales_area_code = '101';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  1039,
  sales_area_id,
  '96',
  0
from lsy_sales_area
where mandant_id = 2 and sales_area_code = '101';


insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  1040,
  sales_area_id,
  '17',
  1
from lsy_sales_area
where mandant_id = 2 and sales_area_code = '103';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  1041,
  sales_area_id,
  '18',
  1
from lsy_sales_area
where mandant_id = 2 and sales_area_code = '103';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  1042,
  sales_area_id,
  '19',
  1
from lsy_sales_area
where mandant_id = 2 and sales_area_code = '103';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  1043,
  sales_area_id,
  '17',
  0
from lsy_sales_area
where mandant_id = 2 and sales_area_code = '112';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  1044,
  sales_area_id,
  '18',
  0
from lsy_sales_area
where mandant_id = 2 and sales_area_code = '112';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  1045,
  sales_area_id,
  '19',
  0
from lsy_sales_area
where mandant_id = 2 and sales_area_code = '112';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  1046,
  sales_area_id,
  '32',
  0
from lsy_sales_area
where mandant_id = 2 and sales_area_code = '103';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  1047,
  sales_area_id,
  '34',
  0
from lsy_sales_area
where mandant_id = 2 and sales_area_code = '103';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  1048,
  sales_area_id,
  '37',
  0
from lsy_sales_area
where mandant_id = 2 and sales_area_code = '103';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  1049,
  sales_area_id,
  '38',
  0
from lsy_sales_area
where mandant_id = 2 and sales_area_code = '103';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  1050,
  sales_area_id,
  '32',
  1
from lsy_sales_area
where mandant_id = 2 and sales_area_code = '104';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  1051,
  sales_area_id,
  '34',
  1
from lsy_sales_area
where mandant_id = 2 and sales_area_code = '104';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  1052,
  sales_area_id,
  '37',
  1
from lsy_sales_area
where mandant_id = 2 and sales_area_code = '104';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  1053,
  sales_area_id,
  '38',
  1
from lsy_sales_area
where mandant_id = 2 and sales_area_code = '104';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  1054,
  sales_area_id,
  '57',
  1
from lsy_sales_area
where mandant_id = 2 and sales_area_code = '104';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  1055,
  sales_area_id,
  '57',
  0
from lsy_sales_area
where mandant_id = 2 and sales_area_code = '111';



insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  2036,
  sales_area_id,
  '95',
  1
from lsy_sales_area
where mandant_id = 3 and sales_area_code = '104';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  2037,
  sales_area_id,
  '96',
  1
from lsy_sales_area
where mandant_id = 3 and sales_area_code = '104';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  2038,
  sales_area_id,
  '95',
  0
from lsy_sales_area
where mandant_id = 3 and sales_area_code = '101';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  2039,
  sales_area_id,
  '96',
  0
from lsy_sales_area
where mandant_id = 3 and sales_area_code = '101';


insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  2040,
  sales_area_id,
  '17',
  1
from lsy_sales_area
where mandant_id = 3 and sales_area_code = '103';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  2041,
  sales_area_id,
  '18',
  1
from lsy_sales_area
where mandant_id = 3 and sales_area_code = '103';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  2042,
  sales_area_id,
  '19',
  1
from lsy_sales_area
where mandant_id = 3 and sales_area_code = '103';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  2043,
  sales_area_id,
  '17',
  0
from lsy_sales_area
where mandant_id = 3 and sales_area_code = '112';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  2044,
  sales_area_id,
  '18',
  0
from lsy_sales_area
where mandant_id = 3 and sales_area_code = '112';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  2045,
  sales_area_id,
  '19',
  0
from lsy_sales_area
where mandant_id = 3 and sales_area_code = '112';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  2046,
  sales_area_id,
  '32',
  0
from lsy_sales_area
where mandant_id = 3 and sales_area_code = '103';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  2047,
  sales_area_id,
  '34',
  0
from lsy_sales_area
where mandant_id = 3 and sales_area_code = '103';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  2048,
  sales_area_id,
  '37',
  0
from lsy_sales_area
where mandant_id = 3 and sales_area_code = '103';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  2049,
  sales_area_id,
  '38',
  0
from lsy_sales_area
where mandant_id = 3 and sales_area_code = '103';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  2050,
  sales_area_id,
  '32',
  1
from lsy_sales_area
where mandant_id = 3 and sales_area_code = '104';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  2051,
  sales_area_id,
  '34',
  1
from lsy_sales_area
where mandant_id = 3 and sales_area_code = '104';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  2052,
  sales_area_id,
  '37',
  1
from lsy_sales_area
where mandant_id = 3 and sales_area_code = '104';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  2053,
  sales_area_id,
  '38',
  1
from lsy_sales_area
where mandant_id = 3 and sales_area_code = '104';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  2054,
  sales_area_id,
  '57',
  1
from lsy_sales_area
where mandant_id = 3 and sales_area_code = '104';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  2055,
  sales_area_id,
  '57',
  0
from lsy_sales_area
where mandant_id = 3 and sales_area_code = '111';


commit
go
