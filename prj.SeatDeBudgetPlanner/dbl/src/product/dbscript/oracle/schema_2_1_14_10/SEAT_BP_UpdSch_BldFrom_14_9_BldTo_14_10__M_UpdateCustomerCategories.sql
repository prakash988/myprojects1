/*
  Updates the customer category codes

  (c) 2023 Baader Computer, Roman Kunovsky
*/


update LCU_CC_STRUCTURE_ITEM 
set CUSTOMER_CATEGORY_CODE = (select cc.CUSTOMER_CATEGORY_CODE from LCU_CUSTOMER_CATEGORY cc where cc.CUSTOMER_CATEGORY_ID = LCU_CC_STRUCTURE_ITEM.CUSTOMER_CATEGORY_ID)
where CUSTOMER_CATEGORY_CODE is null and 
      CUSTOMER_CATEGORY_ID in (
        select cc.CUSTOMER_CATEGORY_ID
        from LCU_CUSTOMER_CATEGORY cc
          join LCU_CC_STRUCTURE_ITEM ccsi on (ccsi.CUSTOMER_CATEGORY_ID = cc.CUSTOMER_CATEGORY_ID)
          join LCU_CC_STRUCTURE ccs on (ccs.CC_STRUCTURE_ID = ccsi.CC_STRUCTURE_ID)
        where ccs.ACTIVE = 1 and (ccsi.CUSTOMER_CATEGORY_CODE is not null or ccsi.CUSTOMER_CATEGORY_NAME is not null)    
      ) and
      CC_STRUCTURE_ID in (select ccs.CC_STRUCTURE_ID from LCU_CC_STRUCTURE ccs where ccs.ACTIVE = 0 and ccs.STATE <> 'P');

update LCU_CC_STRUCTURE_ITEM 
set CUSTOMER_CATEGORY_NAME = (select cc.CUSTOMER_CATEGORY_NAME from LCU_CUSTOMER_CATEGORY cc where cc.CUSTOMER_CATEGORY_ID = LCU_CC_STRUCTURE_ITEM.CUSTOMER_CATEGORY_ID)
where CUSTOMER_CATEGORY_NAME is null and 
      CUSTOMER_CATEGORY_ID in (
        select cc.CUSTOMER_CATEGORY_ID
        from LCU_CUSTOMER_CATEGORY cc
          join LCU_CC_STRUCTURE_ITEM ccsi on (ccsi.CUSTOMER_CATEGORY_ID = cc.CUSTOMER_CATEGORY_ID)
          join LCU_CC_STRUCTURE ccs on (ccs.CC_STRUCTURE_ID = ccsi.CC_STRUCTURE_ID)
        where ccs.ACTIVE = 1 and (ccsi.CUSTOMER_CATEGORY_CODE is not null or ccsi.CUSTOMER_CATEGORY_NAME is not null)    
      ) and
      CC_STRUCTURE_ID in (select ccs.CC_STRUCTURE_ID from LCU_CC_STRUCTURE ccs where ccs.ACTIVE = 0 and ccs.STATE <> 'P');

update LCU_CUSTOMER_CATEGORY
set CUSTOMER_CATEGORY_CODE = 'YYY_' || CUSTOMER_CATEGORY_CODE
where CUSTOMER_CATEGORY_ID = 59;

update LCU_CUSTOMER_CATEGORY
set CUSTOMER_CATEGORY_CODE = (select ccsi.CUSTOMER_CATEGORY_CODE 
                              from LCU_CC_STRUCTURE_ITEM ccsi 
                                   join LCU_CC_STRUCTURE ccs on (ccs.CC_STRUCTURE_ID = ccsi.CC_STRUCTURE_ID)
                               where ccs.ACTIVE = 1 and ccsi.CUSTOMER_CATEGORY_ID = LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID)
where CUSTOMER_CATEGORY_ID in (
        select cc.CUSTOMER_CATEGORY_ID
        from LCU_CUSTOMER_CATEGORY cc
          join LCU_CC_STRUCTURE_ITEM ccsi on (ccsi.CUSTOMER_CATEGORY_ID = cc.CUSTOMER_CATEGORY_ID)
          join LCU_CC_STRUCTURE ccs on (ccs.CC_STRUCTURE_ID = ccsi.CC_STRUCTURE_ID)
        where ccs.ACTIVE = 1 and ccsi.CUSTOMER_CATEGORY_CODE is not null);  

update LCU_CUSTOMER_CATEGORY
set CUSTOMER_CATEGORY_NAME = (select ccsi.CUSTOMER_CATEGORY_NAME 
                              from LCU_CC_STRUCTURE_ITEM ccsi 
                                   join LCU_CC_STRUCTURE ccs on (ccs.CC_STRUCTURE_ID = ccsi.CC_STRUCTURE_ID)
                               where ccs.ACTIVE = 1 and ccsi.CUSTOMER_CATEGORY_ID = LCU_CUSTOMER_CATEGORY.CUSTOMER_CATEGORY_ID)
where CUSTOMER_CATEGORY_ID in (
        select cc.CUSTOMER_CATEGORY_ID
        from LCU_CUSTOMER_CATEGORY cc
          join LCU_CC_STRUCTURE_ITEM ccsi on (ccsi.CUSTOMER_CATEGORY_ID = cc.CUSTOMER_CATEGORY_ID)
          join LCU_CC_STRUCTURE ccs on (ccs.CC_STRUCTURE_ID = ccsi.CC_STRUCTURE_ID)
        where ccs.ACTIVE = 1 and ccsi.CUSTOMER_CATEGORY_NAME is not null);  


update LCU_CC_STRUCTURE
set YEAR = extract(year from valid_since), 
    MAJOR_VERSION = case when CC_STRUCTURE_ID >= 1000 then CC_STRUCTURE_ID / 1000 else CC_STRUCTURE_ID end,
    MINOR_VERSION = 0
where CC_STRUCTURE_ID <= 100000 and STATE in ('A', 'E');

commit;