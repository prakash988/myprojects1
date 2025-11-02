/*
  Alter objects

  (c) 2019 Baader Computer, Roman Kunovsky
*/


CREATE OR REPLACE VIEW V_USER_ACCOUNT_GROUP_FOR_GRID
  (USER_ACCOUNT_GROUP_ID,
PARENT_USER_ACCOUNT_GROUP_ID,
USER_ACCOUNT_GROUP_NUMBER,
MASTER_USER_ID,  
MASTER_USER_NAME,
SLAVE_USER_ID,  
SLAVE_USER_NAME,
CREATED_BY_USER_NAME,
CREATED_AT)
 AS
  select
  uag.USER_ACCOUNT_GROUP_ID as USER_ACCOUNT_GROUP_ID,
  uag.USER_ACCOUNT_GROUP_NUMBER as USER_ACCOUNT_GROUP_NUMBER,   
  case when uag.PARENT_USER_ACCOUNT_GROUP_ID is null then uag.USER_ACCOUNT_GROUP_ID else uag.PARENT_USER_ACCOUNT_GROUP_ID end as PARENT_USER_ACCOUNT_GROUP_ID,
  mu.USER_ID as MASTER_USER_ID,  
  case
    when md.DEALER_ID is not null
      then resolveDisplayName(mu.FIRST_NAME, mu.LAST_NAME) || ' (' || cast(md.DEALER_NAME as varchar2(100)) || ' ' || cast(md.DEALER_NUMBER as varchar2(10)) || ')'
      else resolveDisplayName(mu.FIRST_NAME, mu.LAST_NAME) 
  end as MASTER_USER_NAME,

  su.USER_ID as SLAVE_USER_ID,  
  case
    when sd.DEALER_ID is not null
      then resolveDisplayName(su.FIRST_NAME, su.LAST_NAME) || ' (' || cast(sd.DEALER_NAME as varchar2(100)) || ' ' || cast(sd.DEALER_NUMBER as varchar2(10)) || ')'
      else resolveDisplayName(su.FIRST_NAME, su.LAST_NAME) 
  end as SLAVE_USER_NAME,
  
  resolveDisplayName(cu.FIRST_NAME, cu.LAST_NAME) as CREATED_BY_USER_NAME,
  uag.CREATED_AT as CREATED_AT

from DSY_USER_ACCOUNT_GROUP uag
     join DSY_USER_ACCOUNT_GROUP_ITEM muagi on (muagi.USER_ACCOUNT_GROUP_ITEM_ID = uag.MASTER_UA_GROUP_ITEM_ID) 
     join DSY_USER_ACCOUNT_GROUP_ITEM suagi on (suagi.USER_ACCOUNT_GROUP_ITEM_ID = uag.SLAVE_UA_GROUP_ITEM_ID)
     join DSY_USER mu on (mu.USER_ID = muagi.USER_ID) 
     join DSY_USER su on (su.USER_ID = suagi.USER_ID)
     join DSY_USER cu on (cu.USER_ID = uag.CREATED_BY)
     left outer join DSY_SALESMAN ms on (ms.SALESMAN_ID = mu.USER_ID)
     left outer join DSY_DEALER md on (md.DEALER_ID = ms.DEALER_ID)
     left outer join DSY_SALESMAN ss on (ss.SALESMAN_ID = su.USER_ID)
     left outer join DSY_DEALER sd on (sd.DEALER_ID = ss.DEALER_ID)
     
/