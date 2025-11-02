insert into LCA_CAR_MODEL_SET (CAR_MODEL_SET_ID,
                               YEAR,
                               PLANNING_INSTRUMENT_TYPE,
                               DATA_SOURCE_TYPE,
                               ACTIVE)
select 2201,
       2022,
       null,
       null,
       1
from dual
where not exists(select 1 from LCA_CAR_MODEL_SET where YEAR = 2022);

insert into LCA_CAR_MODEL_CONTEXT (CAR_MODEl_CONTEXT_ID,
                                   CAR_MODEL_SET_ID,
                                   CAR_MODEL_ID,
                                   SORT_ORDER)
select 220100 + cmc.CAR_MODEL_ID,
       2201,
       cmc.CAR_MODEL_ID,
       cmc.SORT_ORDER

from LCA_CAR_MODEL_CONTEXT cmc
where cmc.CAR_MODEL_SET_ID = (select max(CAR_MODEL_SET_ID) from LCA_CAR_MODEL_SET where YEAR = 2021) 
      and exists (select 1 from  LCA_CAR_MODEL_SET where CAR_MODEL_SET_ID = 2201);

commit;    
