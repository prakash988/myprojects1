/*
  Updates the TOC categories

  (c) 2022 Baader Computer, Roman Kunovsky
*/

update DPA_TOC_CATEGORY
set CATEGORY_CODE = 'Pruefdokumente'
where CATEGORY_NAME = 'Prüfdokumente';


update DPA_TOC_CATEGORY
set CATEGORY_CODE = 'Vorzeitige_Vertragsaufhebung'
where CATEGORY_NAME = 'Vorzeitige Vertragsaufhebung';

commit;

