/*
  Alter objects for productive environment

  (c) 2011 Baader Computer, Roman Kunovsky
*/

CREATE OR REPLACE VIEW "V_ESR_GS_DEALER" AS
select
  DEALER_ID,   
  DEALER_NUMBER,   
  DEALER_NAME,   
  DEALER_SHORT_NAME,   
  DEALER_GROUP_ID,   
  PARENT_DEALER_ID, 
  STREET,
  CITY,
  ZIP,   
  REGION_ID,   
  REGION_CODE,   
  REGION_NAME,   
  DISTRICT_ID,   
  DISTRICT_CODE,   
  DISTRICT_NAME,
  IS_A_DEALER
from SYN_V_GS_DEALER
/
