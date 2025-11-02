/*
  Inserts the sales area rules

  (c) 2017 Baader Computer, Simon Kohout

*/

begin transaction
go

delete from lsy_zip_sales_area;

/* PEU */

/* 112 */
insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1,
  (select sales_area_id from lsy_sales_area where sales_area_code = '112' and mandant_id = 1),
  '0',
  1
);
insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  2,
  (select sales_area_id from lsy_sales_area where sales_area_code = '112' and mandant_id = 1),
  '1',
  1
);
insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  3,
  (select sales_area_id from lsy_sales_area where sales_area_code = '112' and mandant_id = 1),
  '39',
  1
);
insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  4,
  (select sales_area_id from lsy_sales_area where sales_area_code = '112' and mandant_id = 1),
  '99',
  1
);

/* 103 */

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  5,
  (select sales_area_id from lsy_sales_area where sales_area_code = '103' and mandant_id = 1),
  '2',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  6,
  (select sales_area_id from lsy_sales_area where sales_area_code = '103' and mandant_id = 1),
  '3',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  7,
  (select sales_area_id from lsy_sales_area where sales_area_code = '103' and mandant_id = 1),
  '33',
  0
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  8,
  (select sales_area_id from lsy_sales_area where sales_area_code = '103' and mandant_id = 1),
  '35',
  0
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  9,
  (select sales_area_id from lsy_sales_area where sales_area_code = '103' and mandant_id = 1),
  '36',
  0
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  10,
  (select sales_area_id from lsy_sales_area where sales_area_code = '103' and mandant_id = 1),
  '39',
  0
);

/* 111 */

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  11,
  (select sales_area_id from lsy_sales_area where sales_area_code = '111' and mandant_id = 1),
  '33',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  12,
  (select sales_area_id from lsy_sales_area where sales_area_code = '111' and mandant_id = 1),
  '35',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  13,
  (select sales_area_id from lsy_sales_area where sales_area_code = '111' and mandant_id = 1),
  '4',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  14,
  (select sales_area_id from lsy_sales_area where sales_area_code = '111' and mandant_id = 1),
  '5',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  15,
  (select sales_area_id from lsy_sales_area where sales_area_code = '111' and mandant_id = 1),
  '55',
  0
);

/* 101 */
insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  16,
  (select sales_area_id from lsy_sales_area where sales_area_code = '101' and mandant_id = 1),
  '55',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  17,
  (select sales_area_id from lsy_sales_area where sales_area_code = '101' and mandant_id = 1),
  '6',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  18,
  (select sales_area_id from lsy_sales_area where sales_area_code = '101' and mandant_id = 1),
  '63',
  0
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  19,
  (select sales_area_id from lsy_sales_area where sales_area_code = '101' and mandant_id = 1),
  '7',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  20,
  (select sales_area_id from lsy_sales_area where sales_area_code = '101' and mandant_id = 1),
  '87',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  21,
  (select sales_area_id from lsy_sales_area where sales_area_code = '101' and mandant_id = 1),
  '88',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  22,
  (select sales_area_id from lsy_sales_area where sales_area_code = '101' and mandant_id = 1),
  '89',
  1
);

/* 100 */

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  23,
  (select sales_area_id from lsy_sales_area where sales_area_code = '100' and mandant_id = 1),
  '36',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  24,
  (select sales_area_id from lsy_sales_area where sales_area_code = '100' and mandant_id = 1),
  '63',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  25,
  (select sales_area_id from lsy_sales_area where sales_area_code = '100' and mandant_id = 1),
  '8',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  26,
  (select sales_area_id from lsy_sales_area where sales_area_code = '100' and mandant_id = 1),
  '87',
  0
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  27,
  (select sales_area_id from lsy_sales_area where sales_area_code = '100' and mandant_id = 1),
  '88',
  0
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  28,
  (select sales_area_id from lsy_sales_area where sales_area_code = '100' and mandant_id = 1),
  '89',
  0
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  29,
  (select sales_area_id from lsy_sales_area where sales_area_code = '100' and mandant_id = 1),
  '9',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  30,
  (select sales_area_id from lsy_sales_area where sales_area_code = '100' and mandant_id = 1),
  '99',
  0
);

/* CIT */

/* 112 */
insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1001,
  (select sales_area_id from lsy_sales_area where sales_area_code = '112' and mandant_id = 2),
  '0',
  1
);
insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1002,
  (select sales_area_id from lsy_sales_area where sales_area_code = '112' and mandant_id = 2),
  '1',
  1
);
insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1003,
  (select sales_area_id from lsy_sales_area where sales_area_code = '112' and mandant_id = 2),
  '39',
  1
);
insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1004,
  (select sales_area_id from lsy_sales_area where sales_area_code = '112' and mandant_id = 2),
  '99',
  1
);

/* 103 */

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1005,
  (select sales_area_id from lsy_sales_area where sales_area_code = '103' and mandant_id = 2),
  '2',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1006,
  (select sales_area_id from lsy_sales_area where sales_area_code = '103' and mandant_id = 2),
  '3',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1007,
  (select sales_area_id from lsy_sales_area where sales_area_code = '103' and mandant_id = 2),
  '33',
  0
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1008,
  (select sales_area_id from lsy_sales_area where sales_area_code = '103' and mandant_id = 2),
  '35',
  0
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1009,
  (select sales_area_id from lsy_sales_area where sales_area_code = '103' and mandant_id = 2),
  '36',
  0
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1010,
  (select sales_area_id from lsy_sales_area where sales_area_code = '103' and mandant_id = 2),
  '39',
  0
);

/* 111 */

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1011,
  (select sales_area_id from lsy_sales_area where sales_area_code = '111' and mandant_id = 2),
  '33',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1012,
  (select sales_area_id from lsy_sales_area where sales_area_code = '111' and mandant_id = 2),
  '35',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1013,
  (select sales_area_id from lsy_sales_area where sales_area_code = '111' and mandant_id = 2),
  '4',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1014,
  (select sales_area_id from lsy_sales_area where sales_area_code = '111' and mandant_id = 2),
  '5',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1015,
  (select sales_area_id from lsy_sales_area where sales_area_code = '111' and mandant_id = 2),
  '55',
  0
);

/* 101 */
insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1016,
  (select sales_area_id from lsy_sales_area where sales_area_code = '101' and mandant_id = 2),
  '55',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1017,
  (select sales_area_id from lsy_sales_area where sales_area_code = '101' and mandant_id = 2),
  '6',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1018,
  (select sales_area_id from lsy_sales_area where sales_area_code = '101' and mandant_id = 2),
  '63',
  0
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1019,
  (select sales_area_id from lsy_sales_area where sales_area_code = '101' and mandant_id = 2),
  '7',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1020,
  (select sales_area_id from lsy_sales_area where sales_area_code = '101' and mandant_id = 2),
  '87',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1021,
  (select sales_area_id from lsy_sales_area where sales_area_code = '101' and mandant_id = 2),
  '88',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1022,
  (select sales_area_id from lsy_sales_area where sales_area_code = '101' and mandant_id = 2),
  '89',
  1
);

/* 100 */

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1023,
  (select sales_area_id from lsy_sales_area where sales_area_code = '100' and mandant_id = 2),
  '36',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1024,
  (select sales_area_id from lsy_sales_area where sales_area_code = '100' and mandant_id = 2),
  '63',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1025,
  (select sales_area_id from lsy_sales_area where sales_area_code = '100' and mandant_id = 2),
  '8',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1026,
  (select sales_area_id from lsy_sales_area where sales_area_code = '100' and mandant_id = 2),
  '87',
  0
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1027,
  (select sales_area_id from lsy_sales_area where sales_area_code = '100' and mandant_id = 2),
  '88',
  0
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1028,
  (select sales_area_id from lsy_sales_area where sales_area_code = '100' and mandant_id = 2),
  '89',
  0
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1029,
  (select sales_area_id from lsy_sales_area where sales_area_code = '100' and mandant_id = 2),
  '9',
  1
);

insert into lsy_zip_sales_area (
  zip_sales_area_id,
  sales_area_id,
  zip_rule,
  included)
values (
  1030,
  (select sales_area_id from lsy_sales_area where sales_area_code = '100' and mandant_id = 2),
  '99',
  0
);

commit
go