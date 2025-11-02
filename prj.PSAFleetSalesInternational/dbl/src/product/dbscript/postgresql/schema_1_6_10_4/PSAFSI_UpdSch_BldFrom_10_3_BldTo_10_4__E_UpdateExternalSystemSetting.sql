/*
  Update the user roles

  (c) 2023 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lsy_external_system_configuration
set external_language_code = case 
  when external_market_code = '1000' then '5'
  when external_market_code = '3103' then '3'
  when external_market_code = '3104' then '2'
  when external_market_code = '3109' then '2'
  when external_market_code = '3110' then '3'
  when external_market_code = '3112' then '1'
  when external_market_code = '3122' then '4'
  when external_market_code = '3123' then 'D'
  when external_market_code = '3124' then 'A'
  when external_market_code = '3136' then '6'
  end
where  external_system_id = 17 and external_mandant_code is not null;

commit;
