/*
  This script updates community portal ident
  (c) 2011 Baader Computer, Jiri Pergl

*/

update DSY_USER set COMMUNITY_PORTAL_USER_IDENT='mravtest.mravtest' where USER_ID=1000103;
update DSY_USER set COMMUNITY_PORTAL_USER_IDENT='knihtest.knihtest' where USER_ID=1000121;
update DSY_USER set COMMUNITY_PORTAL_USER_IDENT='smuttest.smuttest' where USER_ID=205;

commit;