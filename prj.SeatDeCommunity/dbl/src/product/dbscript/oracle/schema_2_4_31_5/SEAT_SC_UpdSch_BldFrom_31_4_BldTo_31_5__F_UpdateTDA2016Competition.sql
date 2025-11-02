/*
  This script update the dealer competitions "TOP Dealer Award 2016"

  (c) 2016 Baader Computer, Roman Kunovský
*/

/* Dealer evaluation groups */

update DSC_DEALER_EVALUATION_GROUP
set GROUP_NAME = 'CSS-Aftersales: Allgemeine Zufriedenheit'
where DEALER_EVALUATION_GROUP_ID in (4101, 4201);

update DSC_DEALER_EVALUATION_GROUP
set GROUP_NAME = 'CSS-Aftersales: Rechnungserklärung'
where DEALER_EVALUATION_GROUP_ID in (4102, 4202);

update DSC_DEALER_EVALUATION_GROUP
set GROUP_NAME = 'CSS-Sales: Probefahrtangebot'
where DEALER_EVALUATION_GROUP_ID in (4103, 4203);

update DSC_DEALER_EVALUATION_GROUP
set GROUP_NAME = 'CSS-Sales: Loyalität'
where DEALER_EVALUATION_GROUP_ID in (4104, 4204);


commit;

