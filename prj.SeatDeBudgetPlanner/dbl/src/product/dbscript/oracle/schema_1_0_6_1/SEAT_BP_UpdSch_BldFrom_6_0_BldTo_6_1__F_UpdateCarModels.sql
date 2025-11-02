/*
  Updates car models

  (c) 2011 Baader Computer, Roman Kunovsky
*/


update LCA_CAR_MODEL
set SORT_ORDER = 25
where CAR_MODEL_ID = 3;

update LCA_CAR_MODEL
set SORT_ORDER = 30
where CAR_MODEL_ID = 13;


/*
select cmc.CAR_MODEL_CONTEXT_ID,
  cmc2.CAR_MODEL_CONTEXT_ID,
  cm.CAR_MODEL_ID,
  cm.CAR_MODEL_NAME,
  coalesce(cmc2.YEAR, cmc.YEAR),
  coalesce(cmc2.ACTIVE, cmc.ACTIVE, cm.ACTIVE),
  coalesce(cmc2.SORT_ORDER, cmc.SORT_ORDER, cm.SORT_ORDER)
from LCA_CAR_MODEL cm
     left outer join LCA_CAR_MODEL_CONTEXT cmc on (cm.CAR_MODEL_ID = cmc.CAR_MODEL_ID and cmc.YEAR = 2012 and cmc.PLANNING_INSTRUMENT_TYPE is null)
     left outer join LCA_CAR_MODEL_CONTEXT cmc2 on (cm.CAR_MODEL_ID = cmc2.CAR_MODEL_ID and cmc2.YEAR = 2012 and cmc2.PLANNING_INSTRUMENT_TYPE = 'VPR')
where coalesce(cmc2.ACTIVE, cmc.ACTIVE, cm.ACTIVE) = 1     
order by 7;
*/

commit;