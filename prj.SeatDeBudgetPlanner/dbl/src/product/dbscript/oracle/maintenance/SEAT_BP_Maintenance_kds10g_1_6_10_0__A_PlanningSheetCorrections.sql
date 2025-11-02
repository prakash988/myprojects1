update DPL_PS_VOLUME_VALUE
set value = 0, special_model_portion = 0, serial_model_portion = 0
where value is null and (PS_VOLUME_VALUE_ID in (select PSVV.PS_VOLUME_VALUE_ID
  from DPL_PS_VOLUME_VALUE psvv
     join LPL_VALUE_CONTEXT vc on (VC.VALUE_CONTEXT_ID = psvv.VALUE_CONTEXT_ID)
     join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID)
  where psvv.PLANNING_SHEET_ID = 50087033 and vl.customer_category_id = 66 and PSVV.MONTH <> '01')); 

commit;

update DPL_PS_VOLUME_VALUE
set value = 0, special_model_portion = 0, serial_model_portion = 0
where value is null and (PS_VOLUME_VALUE_ID in (select PSVV.PS_VOLUME_VALUE_ID
  from DPL_PS_VOLUME_VALUE psvv
     join LPL_VALUE_CONTEXT vc on (VC.VALUE_CONTEXT_ID = psvv.VALUE_CONTEXT_ID)
     join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID)
  where psvv.PLANNING_SHEET_ID = 50087033 and vl.customer_category_id = /*66*/ 23 and PSVV.MONTH <> '01')); 

commit;





update DPL_PS_VOLUME_VALUE
set value = 0, special_model_portion = 0, serial_model_portion = 0
where value is null and (PS_VOLUME_VALUE_ID in (select PSVV.PS_VOLUME_VALUE_ID
  from DPL_PS_VOLUME_VALUE psvv
     join LPL_VALUE_CONTEXT vc on (VC.VALUE_CONTEXT_ID = psvv.VALUE_CONTEXT_ID)
     join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID)
  where psvv.PLANNING_SHEET_ID = 50087036 and vl.customer_category_id = 66 and PSVV.MONTH <> '01')); 

commit;

update DPL_PS_VOLUME_VALUE
set value = 0, special_model_portion = 0, serial_model_portion = 0
where value is null and (PS_VOLUME_VALUE_ID in (select PSVV.PS_VOLUME_VALUE_ID
  from DPL_PS_VOLUME_VALUE psvv
     join LPL_VALUE_CONTEXT vc on (VC.VALUE_CONTEXT_ID = psvv.VALUE_CONTEXT_ID)
     join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID)
  where psvv.PLANNING_SHEET_ID = 50087036 and vl.customer_category_id = 23 and PSVV.MONTH <> '01')); 

commit;



update DPL_PS_VOLUME_VALUE
set value = 0, special_model_portion = 0, serial_model_portion = 0
where value is null and (PS_VOLUME_VALUE_ID in (select PSVV.PS_VOLUME_VALUE_ID
  from DPL_PS_VOLUME_VALUE psvv
     join LPL_VALUE_CONTEXT vc on (VC.VALUE_CONTEXT_ID = psvv.VALUE_CONTEXT_ID)
     join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID)
  where psvv.PLANNING_SHEET_ID = 50079030 and vl.customer_category_id = 36 and PSVV.MONTH = '12')); 

commit;



update DPL_PS_VOLUME_VALUE
set value = 0, special_model_portion = 0, serial_model_portion = 0
where value is null and (PS_VOLUME_VALUE_ID in (select PSVV.PS_VOLUME_VALUE_ID
  from DPL_PS_VOLUME_VALUE psvv
     join LPL_VALUE_CONTEXT vc on (VC.VALUE_CONTEXT_ID = psvv.VALUE_CONTEXT_ID)
     join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID)
  where psvv.PLANNING_SHEET_ID = 50079031 and vl.customer_category_id in (35, 36, 37) and PSVV.MONTH = '12')); 

commit;

update DPL_PS_VOLUME_VALUE
set value = 0, special_model_portion = 0, serial_model_portion = 0
where value is null and (PS_VOLUME_VALUE_ID in (select PSVV.PS_VOLUME_VALUE_ID
  from DPL_PS_VOLUME_VALUE psvv
     join LPL_VALUE_CONTEXT vc on (VC.VALUE_CONTEXT_ID = psvv.VALUE_CONTEXT_ID)
     join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID)
  where psvv.PLANNING_SHEET_ID = 50079031 and vl.customer_category_id in (34) and PSVV.MONTH = '12')); 

commit;


update DPL_PS_VOLUME_VALUE
set value = 0, special_model_portion = 0, serial_model_portion = 0
where value is null and (PS_VOLUME_VALUE_ID in (select PSVV.PS_VOLUME_VALUE_ID
  from DPL_PS_VOLUME_VALUE psvv
     join LPL_VALUE_CONTEXT vc on (VC.VALUE_CONTEXT_ID = psvv.VALUE_CONTEXT_ID)
     join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID)
  where psvv.PLANNING_SHEET_ID = 50063008 and vl.customer_category_id in (1,5) and PSVV.MONTH >= '07')); 


