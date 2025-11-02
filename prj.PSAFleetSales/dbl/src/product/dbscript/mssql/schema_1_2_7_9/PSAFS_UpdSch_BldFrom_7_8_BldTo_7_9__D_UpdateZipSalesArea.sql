/*
  Update the ZIP sales area rules

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction
go


update zsa
set sales_area_id = (select s2.sales_area_id from lsy_sales_area s2 where s2.mandant_id = sa.mandant_id and s2.sales_area_code = '100')
from lsy_zip_sales_area zsa
     join lsy_sales_area sa on (sa.sales_area_id = zsa.sales_area_id)
where zsa.zip_rule in ('55', '6') and zsa.included = 1;

update zsa
set zip_rule = '74', sales_area_id = (select s2.sales_area_id from lsy_sales_area s2 where s2.mandant_id = sa.mandant_id and s2.sales_area_code = '100')
from lsy_zip_sales_area zsa
     join lsy_sales_area sa on (sa.sales_area_id = zsa.sales_area_id)
where zsa.zip_rule = '63' and zsa.included = 1;

update zsa
set zip_rule = '75', sales_area_id = (select s2.sales_area_id from lsy_sales_area s2 where s2.mandant_id = sa.mandant_id and s2.sales_area_code = '100')
from lsy_zip_sales_area zsa
     join lsy_sales_area sa on (sa.sales_area_id = zsa.sales_area_id)
where zsa.zip_rule = '8' and zsa.included = 1;

update zsa
set zip_rule = '76', included = 1, sales_area_id = (select s2.sales_area_id from lsy_sales_area s2 where s2.mandant_id = sa.mandant_id and s2.sales_area_code = '100')
from lsy_zip_sales_area zsa
     join lsy_sales_area sa on (sa.sales_area_id = zsa.sales_area_id)
where zsa.zip_rule = '87' and zsa.included = 0;

update zsa
set zip_rule = '77', included = 1, sales_area_id = (select s2.sales_area_id from lsy_sales_area s2 where s2.mandant_id = sa.mandant_id and s2.sales_area_code = '100')
from lsy_zip_sales_area zsa
     join lsy_sales_area sa on (sa.sales_area_id = zsa.sales_area_id)
where zsa.zip_rule = '88' and zsa.included = 0;

update zsa
set zip_rule = '79', included = 1, sales_area_id = (select s2.sales_area_id from lsy_sales_area s2 where s2.mandant_id = sa.mandant_id and s2.sales_area_code = '100')
from lsy_zip_sales_area zsa
     join lsy_sales_area sa on (sa.sales_area_id = zsa.sales_area_id)
where zsa.zip_rule = '89' and zsa.included = 0;

update zsa
set zip_rule = '97', included = 1, sales_area_id = (select s2.sales_area_id from lsy_sales_area s2 where s2.mandant_id = sa.mandant_id and s2.sales_area_code = '100')
from lsy_zip_sales_area zsa
     join lsy_sales_area sa on (sa.sales_area_id = zsa.sales_area_id)
where zsa.zip_rule = '9' and zsa.included = 1;

update zsa
set zip_rule = '98', included = 1, sales_area_id = (select s2.sales_area_id from lsy_sales_area s2 where s2.mandant_id = sa.mandant_id and s2.sales_area_code = '100')
from lsy_zip_sales_area zsa
     join lsy_sales_area sa on (sa.sales_area_id = zsa.sales_area_id)
where zsa.zip_rule = '99' and zsa.included = 0;



update zsa
set zip_rule = '70', included = 1, sales_area_id = (select s2.sales_area_id from lsy_sales_area s2 where s2.mandant_id = sa.mandant_id and s2.sales_area_code = '101')
from lsy_zip_sales_area zsa
     join lsy_sales_area sa on (sa.sales_area_id = zsa.sales_area_id)
where zsa.zip_rule = '63' and zsa.included = 0;

update zsa
set zip_rule = '71', included = 1, sales_area_id = (select s2.sales_area_id from lsy_sales_area s2 where s2.mandant_id = sa.mandant_id and s2.sales_area_code = '101')
from lsy_zip_sales_area zsa
     join lsy_sales_area sa on (sa.sales_area_id = zsa.sales_area_id)
where zsa.zip_rule = '7' and zsa.included = 1;

update zsa
set zip_rule = '72', included = 1, sales_area_id = (select s2.sales_area_id from lsy_sales_area s2 where s2.mandant_id = sa.mandant_id and s2.sales_area_code = '101')
from lsy_zip_sales_area zsa
     join lsy_sales_area sa on (sa.sales_area_id = zsa.sales_area_id)
where zsa.zip_rule = '87' and zsa.included = 1;

update zsa
set zip_rule = '73', included = 1, sales_area_id = (select s2.sales_area_id from lsy_sales_area s2 where s2.mandant_id = sa.mandant_id and s2.sales_area_code = '101')
from lsy_zip_sales_area zsa
     join lsy_sales_area sa on (sa.sales_area_id = zsa.sales_area_id)
where zsa.zip_rule = '88' and zsa.included = 1;

update zsa
set zip_rule = '78', included = 1, sales_area_id = (select s2.sales_area_id from lsy_sales_area s2 where s2.mandant_id = sa.mandant_id and s2.sales_area_code = '101')
from lsy_zip_sales_area zsa
     join lsy_sales_area sa on (sa.sales_area_id = zsa.sales_area_id)
where zsa.zip_rule = '89' and zsa.included = 1;


insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  31,
  sales_area_id,
  '8',
  1
from lsy_sales_area
where mandant_id = 1 and sales_area_code = '101';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  32,
  sales_area_id,
  '9',
  1
from lsy_sales_area
where mandant_id = 1 and sales_area_code = '101';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  33,
  sales_area_id,
  '97',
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
  34,
  sales_area_id,
  '98',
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
  35,
  sales_area_id,
  '99',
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
  1031,
  sales_area_id,
  '8',
  1
from lsy_sales_area
where mandant_id = 2 and sales_area_code = '101';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  1032,
  sales_area_id,
  '9',
  1
from lsy_sales_area
where mandant_id = 2 and sales_area_code = '101';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  1033,
  sales_area_id,
  '97',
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
  1034,
  sales_area_id,
  '98',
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
  1035,
  sales_area_id,
  '99',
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
  2031,
  sales_area_id,
  '8',
  1
from lsy_sales_area
where mandant_id = 3 and sales_area_code = '101';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  2032,
  sales_area_id,
  '9',
  1
from lsy_sales_area
where mandant_id = 3 and sales_area_code = '101';

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included
)
select
  2033,
  sales_area_id,
  '97',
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
  2034,
  sales_area_id,
  '98',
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
  2035,
  sales_area_id,
  '99',
  0
from lsy_sales_area
where mandant_id = 3 and sales_area_code = '101';


commit
go
