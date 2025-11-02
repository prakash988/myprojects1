/*
  Alter objects in productive environment

  (c) 2019 Baader Computer, Roman Kunovsky
*/

CREATE OR REPLACE VIEW V_ESR_DWH_USER (
  PORTAL_USER_ID,
  USER_SESSION_ID,
  LOGIN_NAME, 
  FIRST_NAME, 
  LAST_NAME, 
  SALUTATION_TYPE, 
  DEALER_NUMBER, 
  SALESMAN_NUMBER, 
  REGION_CODES, 
  DISTRICT_CODES, 
  ACTIVE)
 AS
select
  u.USER_ID as PORTAL_USER_ID,
  null as USER_SESSION_ID, 
  u.LOGINNAME as LOGIN_NAME, 
  u.VORNAME as FIRST_NAME, 
  u.ZUNAME as LAST_NAME, 
  null as SALUTATION_TYPE, 
  u.ORGANISATION as DEALER_NUMBER, 
  u.VERKAEUFERNUMMER as SALESMAN_NUMBER, 
  null as REGION_CODES, 
  null as DISTRICT_CODES, 
  case when u.STATUS = 'A' then 1 else 0 end as ACTIVE 
from SYN_I2062V010 u
group by
  u.USER_ID,
  u.LOGINNAME, 
  u.VORNAME, 
  u.ZUNAME, 
  u.ORGANISATION, 
  u.VERKAEUFERNUMMER, 
  case when u.STATUS = 'A' then 1 else 0 end 
/
