/*
  This script update the dealer competitions "TOP Dealer Award 2016"

  (c) 2016 Baader Computer, Roman Kunovský
*/

/* Dealer evaluation groups */

update DSC_DEALER_EVALUATION_GROUP
set GROUP_NAME = 'CSS-Aftersales: allgemeine Zufriedenheit'
where DEALER_EVALUATION_GROUP_ID in (4101, 4201);

update DSC_DEALER_EVALUATION_GROUP
set GROUP_NAME = 'CSS-Aftersales: Indexwert zur Rechnungserklärung'
where DEALER_EVALUATION_GROUP_ID in (4102, 4202);

update DSC_DEALER_EVALUATION_GROUP
set GROUP_NAME = 'CSS-Sales: Aktives Probefahrtangebot'
where DEALER_EVALUATION_GROUP_ID in (4103, 4203);

update DSC_DEALER_EVALUATION_GROUP
set GROUP_NAME = 'CSS-Sales: Loyalität und Wiederkauf'
where DEALER_EVALUATION_GROUP_ID in (4104, 4204);



update LSC_AGREEMENT
set ACTIVE = 0
where COMPETITION_GROUP_TYPE = 'D';

insert into LSC_AGREEMENT (
  AGREEMENT_ID,
  AGREEMENT_CODE,
  ACTIVE,
  COMPETITION_GROUP_TYPE
)
values (
  16,
  'D_2016_04_26',
  1,
  'D'
);

commit;

