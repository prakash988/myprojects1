
begin transaction;

update lsy_external_system_configuration esc
set external_market_code = c.iso3_code
from lsy_market_mandant mm
     join lsy_market_country mc on (mc.market_id = mm.market_id)
	 join lsy_country c on (c.country_id = mc.country_id) 
where esc.market_mandant_id = mm.market_mandant_id and esc.external_system_id = 7;

commit;

