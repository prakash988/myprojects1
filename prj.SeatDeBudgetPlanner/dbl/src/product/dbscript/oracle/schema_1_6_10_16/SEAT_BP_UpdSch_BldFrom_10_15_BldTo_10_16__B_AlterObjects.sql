/*
  Alter objects

  (c) 2019 Baader Computer, Roman Kunovsky
*/

ALTER TABLE LCA_CAR_MODEL ADD (
  CAR_BRAND Char(1 ) NULL CONSTRAINT CAR_BRAND_CHECK CHECK (CAR_BRAND in ('S', 'C'))
)
/

update LCA_CAR_MODEL
set CAR_BRAND = 'S';

commit;

ALTER TABLE LCA_CAR_MODEL MODIFY CAR_BRAND Char(1 ) NOT NULL
/

ALTER TABLE LCA_CAR_MODEL DROP CONSTRAINT AK_LCA_CAR_MODEL_1
/

DROP INDEX AK_LCA_CAR_MODEL_1
/

ALTER TABLE LCA_CAR_MODEL ADD CONSTRAINT AK_LCA_CAR_MODEL_1 UNIQUE (CAR_MODEL_CODE,CAR_BRAND)
/



CREATE OR REPLACE VIEW V_VOLUME_PLAN (PLANNING_YEAR, 
PLANNING_INSTRUMENT_TYPE,
INPUT,
VERSION,
MONTH,
YEAR,
CAR_BRAND,
CAR_LINE_CODE,
CAR_LINE_NAME, 
CC_STRUCTURE_ID,
CUSTOMER_CATEGORY_ID,
CUSTOMER_CATEGORY_CODE,
CUSTOMER_CATEGORY_NAME,
DATA_SOURCE_TYPE,
CREATE_DATE,
SPECIAL_MODEL_PORTION,
SERIAL_MODEL_PORTION,
TOTAL_VALUE)
 AS
    select 
    py.YEAR as PLANNING_YEAR, 
    case pi.PLANNING_INSTRUMENT_TYPE 
     when 'VPR' then 'PR' || (py.YEAR - 1952)
     when 'VB' then 'Budget'
     when 'VFC' then 'Forecast ' || 
       (case fpi.FORECAST_PERIOD_TYPE 
         when 'FC00' then '00+12'
         when 'FC01' then '01+11'
         when 'FC02' then '02+10'
         when 'FC03' then '03+09'
         when 'FC04' then '04+08'
         when 'FC05' then '05+07'
         when 'FC06' then '06+06'
         when 'FC07' then '07+05'
         when 'FC08' then '08+04'
         when 'FC09' then '09+03'
         when 'FC10' then '10+02'
         when 'FC11' then '11+01'
         when 'FC12' then '12+00'
         else null
        end)
     else null
    end as PLANNING_INSTRUMENT_TYPE,
    substr(pii.INPUT_NAME, 7) as INPUT,
    substr(piv.VERSION_NAME, 10) as VERSION,
    psvv.MONTH,
    psvv.YEAR,
    cm.CAR_BRAND as CAR_BRAND,
    cm.CAR_MODEL_CODE as CAR_LINE_CODE,
    cm.CAR_MODEL_NAME as CAR_LINE_NAME, 
    ccs.CC_STRUCTURE_ID,
    ccs.CUSTOMER_CATEGORY_ID,
    ccs.CUSTOMER_CATEGORY_CODE,
    ccs.CUSTOMER_CATEGORY_NAME,
    ps.DATA_SOURCE_TYPE,
    piv.CHANGE_DATE as CREATE_DATE,
    psvv.SPECIAL_MODEL_PORTION,
    psvv.SERIAL_MODEL_PORTION,
    psvv.VALUE as TOTAL_VALUE

from DPL_PS_VOLUME_VALUE psvv
   join DPL_PLANNING_SHEET ps on (ps.PLANNING_SHEET_ID = psvv.PLANNING_SHEET_ID)
   join DPL_VOLUME_PLANNING_SHEET vps on (ps.PLANNING_SHEET_ID = vps.PLANNING_SHEET_ID)
   join DPL_VPS_DWH_TRANSMISSION dwht on (vps.LAST_DWH_TRANSMISSION_ID = dwht.VPS_DWH_TRANSMISSION_ID)
   join LPL_VALUE_CONTEXT vc on (vc.VALUE_CONTEXT_ID = psvv.VALUE_CONTEXT_ID)
   join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID)
   join LCA_CAR_MODEL cm on (cm.CAR_MODEL_ID = vl.CAR_MODEL_ID)
   join V_CUSTOMER_CATEGORY_STRUCTURE ccs on (ccs.CC_STRUCTURE_ID = ps.CC_STRUCTURE_ID and ccs.CUSTOMER_CATEGORY_ID = vl.CUSTOMER_CATEGORY_ID)
   join DPL_PI_VERSION piv on (piv.PI_VERSION_ID = ps.PI_VERSION_ID)
   join DPL_PI_INPUT pii on (pii.PI_INPUT_ID = piv.PI_INPUT_ID)
   left outer join DPL_FORECAST_PI_INPUT fpii on (pii.PI_INPUT_ID = fpii.PI_INPUT_ID)
   join DPL_PLANNING_INSTRUMENT pi on (pi.PLANNING_INSTRUMENT_ID = pii.PLANNING_INSTRUMENT_ID)
   left outer join DPL_FORECAST_PI fpi on (pi.PLANNING_INSTRUMENT_ID = fpi.PLANNING_INSTRUMENT_ID and fpi.FORECAST_PI_ID = fpii.FORECAST_PI_ID)
   join DPL_PLANNING_YEAR py on (py.PLANNING_YEAR_ID = pi.PLANNING_YEAR_ID)
where (pi.PLANNING_INSTRUMENT_TYPE in ('VPR', 'VB', 'VFC')) and 
    (vc.VALUE_CONTEXT_TYPE = 'P') and 
    (dwht.IS_TRANSMITTED = 1) and 
    (exists 
       (select 1 
        from DPL_PS_CC_CONTEXT psccc 
        where (psccc.PLANNING_SHEET_ID = ps.PLANNING_SHEET_ID) and (psccc.CUSTOMER_CATEGORY_ID = ccs.CUSTOMER_CATEGORY_ID) and (psccc.ACTIVE = 1) and (psccc.PLANNING_CUSTOMER_CATEGORY = 1))
    ) and 
    (
     (fpi.FORECAST_PERIOD_TYPE is null) or
     (substr(fpi.FORECAST_PERIOD_TYPE, 3, 2) < psvv.MONTH)
    )
/

