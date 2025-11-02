/*
  Alter objects for productive environment

  (c) 2013 Baader Computer, Roman Kunovsky
*/

CREATE OR REPLACE VIEW V_GS_CC_STRUCTURE AS
select vccs.*
from V_CUSTOMER_CATEGORY_STRUCTURE vccs
     join LCU_CC_STRUCTURE ccs on (ccs.CC_STRUCTURE_ID = vccs.CC_STRUCTURE_ID)
where ccs.ACTIVE = 1;