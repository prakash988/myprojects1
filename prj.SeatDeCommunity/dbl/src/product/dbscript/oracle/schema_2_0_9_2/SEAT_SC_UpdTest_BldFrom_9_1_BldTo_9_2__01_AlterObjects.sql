/*
  Alter objects for test and development environment

  (c) 2010 Baader Computer, Roman Kunovsky
*/

ALTER TABLE "TSY_DEALER" add (
  "CITY" NVarchar2(50),
  "ZIP" Varchar2(10 )
)
/

CREATE OR REPLACE VIEW "V_ESR_GS_DEALER"
  (DEALER_ID,   
DEALER_NUMBER,   
DEALER_NAME,   
DEALER_SHORT_NAME,   
DEALER_GROUP_ID,   
PARENT_DEALER_ID,   
CITY,
ZIP,
REGION_ID,   
REGION_NAME,   
DISTRICT_ID,   
DISTRICT_NAME)  
 AS
  select
  DEALER_ID,   
  DEALER_NUMBER,   
  DEALER_NAME,   
  DEALER_SHORT_NAME,   
  DEALER_GROUP_ID,   
  PARENT_DEALER_ID,
  CITY,
  ZIP,   
  REGION_ID,   
  REGION_NAME,   
  DISTRICT_ID,   
  DISTRICT_NAME   
from TSY_DEALER
/

