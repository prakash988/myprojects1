/*
  Updates the GEOS data

  (c) 2022 Baader Computer, Roman Kunovsky

*/

/*
select count(*)
from eca_external_car_model_version_option ecmvo
     join eca_external_car_model_version ecmv on (ecmv.external_car_model_version_id = ecmvo.external_car_model_version_id) 
     join eca_external_car_model_option ecmo on (ecmo.external_car_model_option_id = ecmvo.external_car_model_option_id)
where ecmo.market_mandant_id <> ecmv.market_mandant_id   

select count(*)
from lca_car_model cm
     join lca_car_model_option cmo on (cmo.car_model_id = cm.car_model_id)
     join eca_external_car_model_option ecmo on (ecmo.external_car_model_option_id = cmo.external_car_model_option_id)
where cm.market_mandant_id <> ecmo.market_mandant_id   
*/     

begin transaction;

update lca_car_model_option cmo2
set external_car_model_option_id = (
   select ecmo2X.external_car_model_option_id  
   from lca_car_model cmX
     join lca_car_model_option cmoX on (cmoX.car_model_id = cmX.car_model_id)
     join eca_external_car_model_option ecmoX on (ecmoX.external_car_model_option_id = cmoX.external_car_model_option_id)
     join eca_external_car_model_option ecmo2X on (ecmo2X.car_model_option_code = ecmoX.car_model_option_code and ecmo2X.market_mandant_id = (case when ecmoX.market_mandant_id % 10 = 2 then ecmoX.market_mandant_id + 1 when ecmoX.market_mandant_id % 10 = 3 then ecmoX.market_mandant_id -1 end)) 
   where cmoX.car_model_option_id = cmo2.car_model_option_id 
)
where exists (select 1 
from lca_car_model cm
     join lca_car_model_option cmo on (cmo.car_model_id = cm.car_model_id)
     join eca_external_car_model_option ecmo on (ecmo.external_car_model_option_id = cmo.external_car_model_option_id)
     join eca_external_car_model_option ecmo2 on (ecmo2.car_model_option_code = ecmo.car_model_option_code and ecmo2.market_mandant_id = (case when ecmo.market_mandant_id % 10 = 2 then ecmo.market_mandant_id + 1 when ecmo.market_mandant_id % 10 = 3 then ecmo.market_mandant_id -1 end)) 
where cmo.car_model_option_id = cmo2.car_model_option_id and cm.market_mandant_id <> ecmo.market_mandant_id 
      and not exists (select 1 from lca_car_model_option cmo3 where cmo3.car_model_id = cm.car_model_id and cmo3.external_car_model_option_id = ecmo2.external_car_model_option_id));


update dpr_protocol_car_model_option pcmo2
set car_model_option_id = (
  select cmo2.car_model_id 
  from dpr_protocol_car_model_option pcmo
       join lca_car_model_option cmo on (cmo.car_model_option_id = pcmo.car_model_option_id)
       join eca_external_car_model_option ecmo on (ecmo.external_car_model_option_id = cmo.external_car_model_option_id)
       join lca_car_model cm on (cm.car_model_id = cmo.car_model_id)
       join eca_external_car_model_option ecmo2 on (ecmo2.car_model_option_code = ecmo.car_model_option_code and ecmo2.market_mandant_id = (case when ecmo.market_mandant_id % 10 = 2 then ecmo.market_mandant_id + 1 when ecmo.market_mandant_id % 10 = 3 then ecmo.market_mandant_id -1 end)) 
       join lca_car_model_option cmo2 on (cmo2.car_model_id = cm.car_model_id and cmo2.external_car_model_option_id = ecmo2.external_car_model_option_id)
  where pcmo2.protocol_car_model_option_id = pcmo.protocol_car_model_option_id and cm.market_mandant_id <> ecmo.market_mandant_id     
)
where exists (
  select 1 
  from dpr_protocol_car_model_option pcmo
       join lca_car_model_option cmo on (cmo.car_model_option_id = pcmo.car_model_option_id)
       join eca_external_car_model_option ecmo on (ecmo.external_car_model_option_id = cmo.external_car_model_option_id)
       join lca_car_model cm on (cm.car_model_id = cmo.car_model_id)
  where pcmo2.protocol_car_model_option_id = pcmo.protocol_car_model_option_id and cm.market_mandant_id <> ecmo.market_mandant_id);     


update dpr_protocol_request_car_model_option pcmo2
set car_model_option_id = (
  select cmo2.car_model_id 
  from dpr_protocol_request_car_model_option pcmo
       join lca_car_model_option cmo on (cmo.car_model_option_id = pcmo.car_model_option_id)
       join eca_external_car_model_option ecmo on (ecmo.external_car_model_option_id = cmo.external_car_model_option_id)
       join lca_car_model cm on (cm.car_model_id = cmo.car_model_id)
       join eca_external_car_model_option ecmo2 on (ecmo2.car_model_option_code = ecmo.car_model_option_code and ecmo2.market_mandant_id = (case when ecmo.market_mandant_id % 10 = 2 then ecmo.market_mandant_id + 1 when ecmo.market_mandant_id % 10 = 3 then ecmo.market_mandant_id -1 end)) 
       join lca_car_model_option cmo2 on (cmo2.car_model_id = cm.car_model_id and cmo2.external_car_model_option_id = ecmo2.external_car_model_option_id)
  where pcmo2.protocol_request_car_model_option_id = pcmo.protocol_request_car_model_option_id and cm.market_mandant_id <> ecmo.market_mandant_id     
)
where exists (
  select 1 
  from dpr_protocol_request_car_model_option pcmo
       join lca_car_model_option cmo on (cmo.car_model_option_id = pcmo.car_model_option_id)
       join eca_external_car_model_option ecmo on (ecmo.external_car_model_option_id = cmo.external_car_model_option_id)
       join lca_car_model cm on (cm.car_model_id = cmo.car_model_id)
  where pcmo2.protocol_request_car_model_option_id = pcmo.protocol_request_car_model_option_id and cm.market_mandant_id <> ecmo.market_mandant_id);     

     
delete from lca_car_model_option
where car_model_option_id in (
select cmo.car_model_option_id 
from lca_car_model cm
     join lca_car_model_option cmo on (cmo.car_model_id = cm.car_model_id)
     join eca_external_car_model_option ecmo on (ecmo.external_car_model_option_id = cmo.external_car_model_option_id)
where cm.market_mandant_id <> ecmo.market_mandant_id);


delete from eca_external_car_model_version_option ecmvo2
where exists (
select 1
from eca_external_car_model_version_option ecmvo
     join eca_external_car_model_version ecmv on (ecmv.external_car_model_version_id = ecmvo.external_car_model_version_id) 
     join eca_external_car_model_option ecmo on (ecmo.external_car_model_option_id = ecmvo.external_car_model_option_id)
where ecmvo2.external_car_model_version_option_id = ecmvo.external_car_model_version_option_id and ecmo.market_mandant_id <> ecmv.market_mandant_id);

commit;








