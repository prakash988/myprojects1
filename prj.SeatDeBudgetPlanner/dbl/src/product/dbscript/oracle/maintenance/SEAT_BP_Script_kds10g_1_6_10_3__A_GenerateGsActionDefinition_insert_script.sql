select 'insert into TPL_GS_ACTION_DEF (GS_ACTION_DEF_ID, GS_KIND, ACTION_NAME, ACTION_STATE, CAR_MODEL_CODE_LIST, CUSTOMER_CATEGORY_LIST, ACTION_START_DATE, ACTION_END_DATE, REPORT_GROUP, VALUE_CONTEXT_TYPE) values (' ||
  GS_ACTION_DEF_ID || ', ''' || 
  trim(GS_KIND) || ''', ''' ||
  trim(ACTION_NAME) || ''', ''' ||
  ACTION_STATE || ''', ''' ||
  CAR_MODEL_CODE_LIST || ''', ''' ||
  CUSTOMER_CATEGORY_LIST || ''', ''' ||
  ACTION_START_DATE || ''', ''' ||
  ACTION_END_DATE || ''', ''' ||
  REPORT_GROUP || ''', ''' ||
  VALUE_CONTEXT_TYPE || ''');' as X
from V_ESR_GS_ACTION_DEF
where ACTION_START_DATE >= to_date('2012-01-01', 'yyyy-mm-dd');