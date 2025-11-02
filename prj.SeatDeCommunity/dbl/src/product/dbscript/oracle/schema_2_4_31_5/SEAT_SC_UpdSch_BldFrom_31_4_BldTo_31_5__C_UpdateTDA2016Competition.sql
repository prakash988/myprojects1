/*
  This script update the dealer competitions "TOP Dealer Award 2016"

  (c) 2016 Baader Computer, Roman Kunovský
*/

update DSC_DEALER_GROUP_DEF 
set TOP_DEALER_COUNT = 3
where COMPETITION_ID in (41, 42);

commit;