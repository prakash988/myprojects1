select 
  'insert into TSY_CAR (CAR_ID, COMMISSION_NUMBER, COMMISSION_YEAR, VIN, CAR_MODEL_CODE, CAR_MODEL_NAME, CAR_LINE_NAME, CAR_MODEL_EQUIPMENT, ' ||
  '  CUSTOMER_NAME1, CUSTOMER_NAME2, CUSTOMER_CATEGORY, WHOLESALE_CONTRACT_NUMBER, DEALER_NUMBER, SELLING_DATE, SALE_REPORTING_DATE, ' ||
  '  FIRST_REGISTRATION_DATE, INVOICE_UPE,CATALOG_UPE, IS_USED_CAR, IS_CAR_DELIVERED_DIRECTLY) ' ||
  'values ('  ||
  CAR_ID || ', ''' || 
  COMMISSION_NUMBER || ''', ''' || 
  COMMISSION_YEAR || ''', ''' || 
  VIN || ''', ''' || 
  CAR_MODEL_CODE || ''', ''' || 
  CAR_MODEL_NAME || ''', ''' || 
  CAR_LINE_NAME || ''', ''' || 
  CAR_MODEL_EQUIPMENT || ''', ' || 
  case when CUSTOMER_NAME1 is null then 'null' else '''' || CUSTOMER_NAME1 || '''' end || ', ' || 
  case when CUSTOMER_NAME2 is null then 'null' else '''' || CUSTOMER_NAME2 || '''' end || ', ' || 
  case when CUSTOMER_CATEGORY is null then 'null' else '''' || CUSTOMER_CATEGORY || '''' end || ', ' || 
  case when WHOLESALE_CONTRACT_NUMBER is null then 'null' else WHOLESALE_CONTRACT_NUMBER end || ', ''' || 
  DEALER_NUMBER || ''', ' || 
  'to_date(''' || to_char(SELLING_DATE, 'yyyy-mm-dd') || ''',''yyyy-mm-dd''), ' ||
  'to_date(''' || to_char(SALE_REPORTING_DATE, 'yyyy-mm-dd') || ''',''yyyy-mm-dd''), ' ||
  'to_date(''' || to_char(FIRST_REGISTRATION_DATE, 'yyyy-mm-dd') || ''',''yyyy-mm-dd''), ' ||
  case when INVOICE_UPE is null then 'null' else to_char(INVOICE_UPE, '9999990.00') end || ', ' || 
  case when CATALOG_UPE is null then 'null' else to_char(CATALOG_UPE, '9999990.00') end || ', ' || 
  IS_USED_CAR || ', ' || 
  IS_CAR_DELIVERED_DIRECTLY || 
  ');' as X
from V_ESR_GS_CAR
where SELLING_DATE >= to_date('2012-09-01', 'yyyy-mm-dd') and DEALER_NUMBER = '42153'