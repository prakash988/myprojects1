/*
  Alter objects

  (c) 2015 Baader Computer, Roman Kunovsky
*/


CREATE VIEW V_ESR_DWH_CAR_MODEL
  (CAR_MODEL_ID,
CAR_MODEL_CODE,
CAR_MODEL_NAME)
 AS
  select 
  cm.CARLINE_ID as CAR_MODEL_ID, 
  cm.MODELGROUP as CAR_MODEL_CODE, 
  cm.BESCHREIBUNG as CAR_MODEL_NAME
from syn_e2022v245@BP.SEAT.DE cm 
where cm.MODELLJAHR = (select max(cm2.MODELLJAHR) from syn_e2022v245@BP.SEAT.DE cm2 where cm2.CARLINE_ID = cm.CARLINE_ID)
/
