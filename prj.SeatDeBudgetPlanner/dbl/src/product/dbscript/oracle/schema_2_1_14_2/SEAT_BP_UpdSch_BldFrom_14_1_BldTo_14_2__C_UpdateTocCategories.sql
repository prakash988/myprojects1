/*
  Alter objects / update of the TOC categories

  (c) 2022 Baader Computer, Roman Kunovsky
*/

ALTER TABLE DPA_TOC_CATEGORY ADD SORT_ORDER Number(20,0);


insert into DPA_TOC_CATEGORY (
  TOC_CATEGORY_ID,
  CATEGORY_NAME,
  SORT_ORDER
)
select 
  2,
  'Aktionszeitraum',
  10
from dual
where not exists (select 1 from DPA_TOC_CATEGORY where TOC_CATEGORY_ID = 2) ;
  
update DPA_TOC_CATEGORY set SORT_ORDER = 10 where TOC_CATEGORY_ID = 2;


insert into DPA_TOC_CATEGORY (
  TOC_CATEGORY_ID,
  CATEGORY_NAME,
  SORT_ORDER
)
select 
  1,
  'Aktionsmodelle',
  20
from dual
where not exists (select 1 from DPA_TOC_CATEGORY where TOC_CATEGORY_ID = 1) ;
  
update DPA_TOC_CATEGORY set SORT_ORDER = 20 where TOC_CATEGORY_ID = 1;


insert into DPA_TOC_CATEGORY (
  TOC_CATEGORY_ID,
  CATEGORY_NAME,
  SORT_ORDER
)
select 
  4,
  'Fahrzeugherkunft',
  30
from dual
where not exists (select 1 from DPA_TOC_CATEGORY where TOC_CATEGORY_ID = 4) ;
  
update DPA_TOC_CATEGORY set CATEGORY_NAME = 'Fahrzeugherkunft', SORT_ORDER = 30 where TOC_CATEGORY_ID = 4;


insert into DPA_TOC_CATEGORY (
  TOC_CATEGORY_ID,
  CATEGORY_NAME,
  SORT_ORDER
)
select 
  3,
  'Verkaufskategorie',
  40
from dual
where not exists (select 1 from DPA_TOC_CATEGORY where TOC_CATEGORY_ID = 3) ;
  
update DPA_TOC_CATEGORY set CATEGORY_NAME = 'Verkaufskategorie', SORT_ORDER = 40 where TOC_CATEGORY_ID = 3;


insert into DPA_TOC_CATEGORY (
  TOC_CATEGORY_ID,
  CATEGORY_NAME,
  SORT_ORDER
)
select 
  6,
  'ISA',
  50
from dual
where not exists (select 1 from DPA_TOC_CATEGORY where TOC_CATEGORY_ID = 6) ;
  
update DPA_TOC_CATEGORY set SORT_ORDER = 50 where TOC_CATEGORY_ID = 6;


insert into DPA_TOC_CATEGORY (
  TOC_CATEGORY_ID,
  CATEGORY_NAME,
  SORT_ORDER
)
select 
  7,
  'NADIN',
  60
from dual
where not exists (select 1 from DPA_TOC_CATEGORY where TOC_CATEGORY_ID = 7) ;
  
update DPA_TOC_CATEGORY set SORT_ORDER = 60 where TOC_CATEGORY_ID = 7;


insert into DPA_TOC_CATEGORY (
  TOC_CATEGORY_ID,
  CATEGORY_NAME,
  SORT_ORDER
)
select 
  5,
  'Antragsstellungen',
  70
from dual
where not exists (select 1 from DPA_TOC_CATEGORY where TOC_CATEGORY_ID = 5) ;
  
update DPA_TOC_CATEGORY set CATEGORY_NAME = 'Antragsstellungen', SORT_ORDER = 70 where TOC_CATEGORY_ID = 5;


insert into DPA_TOC_CATEGORY (
  TOC_CATEGORY_ID,
  CATEGORY_NAME,
  SORT_ORDER
)
select 
  9,
  'Aktionshinweise',
  80
from dual
where not exists (select 1 from DPA_TOC_CATEGORY where TOC_CATEGORY_ID = 9) ;
  
update DPA_TOC_CATEGORY set CATEGORY_NAME = 'Aktionshinweise', SORT_ORDER = 80 where TOC_CATEGORY_ID = 9;


insert into DPA_TOC_CATEGORY (
  TOC_CATEGORY_ID,
  CATEGORY_NAME,
  SORT_ORDER
)
select 
  8,
  'Kombinationen',
  90
from dual
where not exists (select 1 from DPA_TOC_CATEGORY where TOC_CATEGORY_ID = 8) ;
  
update DPA_TOC_CATEGORY set CATEGORY_NAME = 'Kombinationen', SORT_ORDER = 90 where TOC_CATEGORY_ID = 8;


insert into DPA_TOC_CATEGORY (
  TOC_CATEGORY_ID,
  CATEGORY_NAME,
  SORT_ORDER
)
values (
  10,
  'Konditionen',
  100
);

insert into DPA_TOC_CATEGORY (
  TOC_CATEGORY_ID,
  CATEGORY_NAME,
  SORT_ORDER
)
values (
  11,
  'Prüfdokumente',
  110
);

insert into DPA_TOC_CATEGORY (
  TOC_CATEGORY_ID,
  CATEGORY_NAME,
  SORT_ORDER
)
values (
  12,
  'Ansprechpartner',
  120
);

insert into DPA_TOC_CATEGORY (
  TOC_CATEGORY_ID,
  CATEGORY_NAME,
  SORT_ORDER
)
values (
  13,
  'Teilnahmebedingungen',
  130
);

insert into DPA_TOC_CATEGORY (
  TOC_CATEGORY_ID,
  CATEGORY_NAME,
  SORT_ORDER
)
values (
  14,
  'Vorzeitige Vertragsaufhebung',
  140
);


commit;

ALTER TABLE DPA_TOC_CATEGORY MODIFY SORT_ORDER Number(20,0) NOT NULL;

ALTER TABLE DPA_TOC_CATEGORY ADD CONSTRAINT AK_DPA_TOC_CATEGORY_1 UNIQUE (SORT_ORDER);


