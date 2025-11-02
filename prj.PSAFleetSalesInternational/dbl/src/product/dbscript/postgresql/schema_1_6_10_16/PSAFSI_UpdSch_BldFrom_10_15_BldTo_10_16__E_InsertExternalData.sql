/*
  Inserts the external data

  (c) 2023 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lsy_external_system (
  external_system_id,
  external_system_code,
  external_system_name	
)
values (
  19,
  'MP',
  'MyPeople'	
);

insert into esy_external_market (
  external_market_id,
  external_system_id,
  market_id,
  external_data_ident	
)
select 
  1900 + x.market_id,
  19,
  x.market_id,
  x.external_market_code
from (
select mm.market_id, esc.external_market_code
from lsy_external_system_configuration esc
     join lsy_market_mandant mm on (mm.market_mandant_id = esc.market_mandant_id)
where external_system_id = 17
group by mm.market_id, esc.external_market_code) x;

commit;

