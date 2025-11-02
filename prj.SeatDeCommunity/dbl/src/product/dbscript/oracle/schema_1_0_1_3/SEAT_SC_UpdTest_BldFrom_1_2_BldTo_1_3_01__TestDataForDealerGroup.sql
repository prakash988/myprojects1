/*
Dealer group test data.

(c) 2009 Baader Computer, Roman Kunovsky
*/
delete from LSC_DEALER_GROUP_DEF;

insert into LSC_DEALER_GROUP_DEF(
  ID_DEALER_GROUP_DEF,
  DEALER_GROUP_NAME,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET)
 values (
    1,
    'Gruppe #1',
    0,
    50);

insert into LSC_DEALER_GROUP_DEF(
  ID_DEALER_GROUP_DEF,
  DEALER_GROUP_NAME,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET)
 values (
    2,
    'Gruppe #2',
    51,
    100);

insert into LSC_DEALER_GROUP_DEF(
  ID_DEALER_GROUP_DEF,
  DEALER_GROUP_NAME,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET)
 values (
    3,
    'Gruppe #3',
    101,
    250);

insert into LSC_DEALER_GROUP_DEF(
  ID_DEALER_GROUP_DEF,
  DEALER_GROUP_NAME,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET)
 values (
    4,
    'Gruppe #4',
    251,
    999999);
    
commit;