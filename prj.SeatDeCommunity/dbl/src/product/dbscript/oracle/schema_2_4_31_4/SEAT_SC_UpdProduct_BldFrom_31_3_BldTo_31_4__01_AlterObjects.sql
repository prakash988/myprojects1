/*
  Alter objects in productive environment

  (c) 2016 Baader Computer, Roman Kunovsky
*/

CREATE VIEW V_ESR_DWH_USER
  (PORTAL_USER_ID,
LOGIN_NAME, 
FIRST_NAME, 
LAST_NAME, 
DEALER_NUMBER, 
SALESMAN_NUMBER, 
ACTIVE)
 AS
select
  u.USER_ID as PORTAL_USER_ID,
  u.LOGINNAME as LOGIN_NAME, 
  u.VORNAME as FIRST_NAME, 
  u.ZUNAME as LAST_NAME, 
  u.ORGANISATION as DEALER_NUMBER, 
  u.VERKAEUFERNUMMER as SALESMAN_NUMBER, 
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
