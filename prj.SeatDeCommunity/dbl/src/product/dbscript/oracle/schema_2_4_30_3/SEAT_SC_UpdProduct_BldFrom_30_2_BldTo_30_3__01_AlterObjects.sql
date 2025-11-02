/*
  Alter objects in productive environment

  (c) 2015 Baader Computer, Roman Kunovsky
*/


CREATE VIEW V_ESR_DWH_USER_ROLE AS
select 
  ur.USER_ID as PORTAL_USER_ID,
  ur.ROLLENNAME as USER_ROLE_CODE
from SYN_I2062V010 ur
/
