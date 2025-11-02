/*
  Update test protocols 

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lsy_kam_district (
  kam_district_id,
  market_id,
  kam_district_code,
  kam_district_name	
)
values (
  301,
  3,
  '110',
  '110'	
);

insert into lsy_kam_district (
  kam_district_id,
  market_id,
  kam_district_code,
  kam_district_name	
)
values (
  302,
  3,
  '111',
  '111'	
);

insert into lsy_kam_district (
  kam_district_id,
  market_id,
  kam_district_code,
  kam_district_name	
)
values (
  303,
  3,
  '112',
  '112'	
);

insert into lsy_kam_district (
  kam_district_id,
  market_id,
  kam_district_code,
  kam_district_name	
)
values (
  304,
  3,
  '113',
  '113'	
);

insert into lsy_kam_district (
  kam_district_id,
  market_id,
  kam_district_code,
  kam_district_name	
)
values (
  305,
  3,
  '114',
  '114'	
);

commit;


