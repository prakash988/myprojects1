/*
Lottery winner test data.

(c) 2009 Baader Computer, Roman Kunovsky
*/
delete from DSC_LOTTERY_WINNER;

insert into DSC_LOTTERY_WINNER(
  ID_LOTTERY_WINNER,
  FIRST_NAME,
  LAST_NAME,
  DEALER_NUMBER,
  DEALER_NAME,
  DRAWING_DATE,
  PRIZE,
  CREATE_DATE,
  CREATE_USER_LOGIN,
  CHANGE_DATE,
  CHANGE_USER_LOGIN)
 values (
    1,
    'Karel',
    'Attl',
    '123456',
    'Baader Computer',
    to_date('2009-05-01', 'yyyy-mm-dd'),
    'Zájezd na Kanáry',
    current_timestamp,
    'system',
    current_timestamp,
    'system');

insert into DSC_LOTTERY_WINNER(
  ID_LOTTERY_WINNER,
  FIRST_NAME,
  LAST_NAME,
  DEALER_NUMBER,
  DEALER_NAME,
  DRAWING_DATE,
  PRIZE,
  CREATE_DATE,
  CREATE_USER_LOGIN,
  CHANGE_DATE,
  CHANGE_USER_LOGIN)
 values (
    2,
    'Roman',
    'Kunovský',
    '123456',
    'Baader Computer',
    to_date('2009-04-30', 'yyyy-mm-dd'),
    'Zájezd na Kanáry',
    current_timestamp,
    'system',
    current_timestamp,
    'system');
    
commit;