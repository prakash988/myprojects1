/*
  This script updates new spring competition 2018

  (c) 2018 Baader Computer, Simon Kohout
*/


UPDATE DSC_COMPETITION set EVALUATION_END_DATE=to_date('2018-08-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where COMPETITION_ID=52;
UPDATE DSC_SALES_COMPETITION set SALE_REGISTRATION_END_DATE= to_date('2018-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where COMPETITION_ID=52;
UPDATE DSC_SALE_EVALUATION_PERIOD set SALE_REGISTRATION_END_DATE=to_date('2018-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where SALE_EVALUATION_PERIOD_ID=5200101;
UPDATE DSC_SALE_EVALUATION_PERIOD set SALE_REGISTRATION_END_DATE=to_date('2018-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where SALE_EVALUATION_PERIOD_ID=5200201;

/* TROPHY */

UPDATE DSC_TROPHY_SE_GROUP set SALE_REGISTRATION_END_DATE=to_date('2018-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where TROPHY_SE_GROUP_ID=5200101;
UPDATE DSC_TROPHY_SE_GROUP set SALE_REGISTRATION_END_DATE=to_date('2018-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where TROPHY_SE_GROUP_ID=5200201;
UPDATE DSC_TROPHY_SE_GROUP set SALE_REGISTRATION_END_DATE=to_date('2018-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where TROPHY_SE_GROUP_ID=5200102;
UPDATE DSC_TROPHY_SE_GROUP set SALE_REGISTRATION_END_DATE=to_date('2018-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where TROPHY_SE_GROUP_ID=5200202;
UPDATE DSC_TROPHY_SE_GROUP set SALE_REGISTRATION_END_DATE=to_date('2018-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where TROPHY_SE_GROUP_ID=5200103;
UPDATE DSC_TROPHY_SE_GROUP set SALE_REGISTRATION_END_DATE=to_date('2018-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where TROPHY_SE_GROUP_ID=5200203;


UPDATE DSC_TROPHY_STEP set TROPHY_AWARD_DESCRIPTION='Doppelte Punkte ' || '&' || ' Doppelte Coins</br>Jedes Fahrzeug CUPRA zählt für diese Trophäe' where TROPHY_STEP_ID=6021;
UPDATE DSC_TROPHY_STEP set TROPHY_AWARD_DESCRIPTION='Doppelte Punkte ' || '&' || ' Doppelte Coins</br>Jedes Fahrzeug DIESEL zählt für diese Trophäe' where TROPHY_STEP_ID=6031;
UPDATE DSC_TROPHY_STEP set TROPHY_AWARD_DESCRIPTION='Doppelte Punkte ' || '&' || ' Doppelte Coins</br>Jedes Fahrzeug CNG zählt für diese Trophäe' where TROPHY_STEP_ID=6041;


commit;