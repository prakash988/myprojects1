select 'insert into TPL_GS_APPLICATION (GS_APPLICATION_ID, GS_ACTION_DEF_ID, APPLICATION_STATE, AMOUNT, VIN, CAR_MODEL_CODE, CUSTOMER_CATEGORY_CODE, ' ||
  'DEALER_NUMBER, IS_SPECIAL_CAR_MODEL, REPORT_MONTH, REPORT_YEAR, CAR_MODEL_EQUIPMENT, DEALER_CONTRACT_TYPE, IS_INVOICED, COMMISSION_NUMBER, COMMISSION_YEAR, INVOICE_DATE, WHOLESALE_CONTRACT_NUMBER) values (' ||
  GS_APPLICATION_ID || ', ' ||
  GS_ACTION_DEF_ID || ', ''' ||
  APPLICATION_STATE || ''', ' ||
  to_char(AMOUNT, '99999990.99') || ', ''' ||
  VIN || ''', ''' ||
  CAR_MODEL_CODE || ''', ''' ||
  CUSTOMER_CATEGORY_CODE || ''', ''' ||
  DEALER_NUMBER || ''', ' ||
  IS_SPECIAL_CAR_MODEL || ', ' ||
  REPORT_MONTH || ', ' ||
  REPORT_YEAR || ', ''' ||
  CAR_MODEL_EQUIPMENT || ''', ' ||
  case when DEALER_CONTRACT_TYPE is null then 'null' else to_char(DEALER_CONTRACT_TYPE) end || ', ' ||
  IS_INVOICED || ', ''' ||
  COMMISSION_NUMBER || ''', ' ||
  COMMISSION_YEAR || ', ''' ||
  INVOICE_DATE || ''', ''' ||
  WHOLESALE_CONTRACT_NUMBER || ''');' as X
from V_ESR_GS_APPLICATION
where exists (select 1 
              from V_ESR_GS_ACTION_DEF
              where V_ESR_GS_ACTION_DEF. GS_ACTION_DEF_ID = V_ESR_GS_APPLICATION.GS_ACTION_DEF_ID and 
                ACTION_START_DATE >= to_date('2012-01-01', 'yyyy-mm-dd') and ACTION_END_DATE <= to_date('2012-07-31', 'yyyy-mm-dd') );