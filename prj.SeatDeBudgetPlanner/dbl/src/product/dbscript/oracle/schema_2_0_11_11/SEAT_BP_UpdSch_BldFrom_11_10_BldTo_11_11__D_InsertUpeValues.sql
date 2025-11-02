/*
  Inserts UPE values

  (c) 2020 Baader Computer, Roman Kunovsky
*/


update LPL_UPE_ITEM
set LAST_UPE_ITEM_HISTORY_ID = null
where exists (select 1 from LPL_UPE u where u.YEAR = 2020 and u.PLANNING_INSTRUMENT_TYPE = 'TRIFC' and u.UPE_ID = LPL_UPE_ITEM.UPE_ID);

delete from LPL_UPE_ITEM_HISTORY
where exists (select 1 from LPL_UPE u join LPL_UPE_ITEM ui on (ui.UPE_ID = u.UPE_ID) where u.YEAR = 2020 and u.PLANNING_INSTRUMENT_TYPE = 'TRIFC' and ui.UPE_ITEM_ID = LPL_UPE_ITEM_HISTORY.UPE_ITEM_ID);

delete from LPL_UPE_ITEM
where exists (select 1 from LPL_UPE u where u.YEAR = 2020 and u.PLANNING_INSTRUMENT_TYPE = 'TRIFC' and u.UPE_ID = LPL_UPE_ITEM.UPE_ID);

delete from LPL_UPE_COMMENT
where exists (select 1 from LPL_UPE u where u.YEAR = 2020 and u.PLANNING_INSTRUMENT_TYPE = 'TRIFC' and u.UPE_ID = LPL_UPE_COMMENT.UPE_ID);

delete from LPL_UPE
where YEAR = 2020 and PLANNING_INSTRUMENT_TYPE = 'TRIFC';



insert into LPL_UPE (
  UPE_ID,
  YEAR,
  PLANNING_INSTRUMENT_TYPE,
  UPE_CC_CONTEXT_ID
)
values (
  110010,
  2020,
  'TRIFC',
  11001
);

insert into LPL_UPE (
  UPE_ID,
  YEAR,
  PLANNING_INSTRUMENT_TYPE,
  UPE_CC_CONTEXT_ID
)
values (
  110020,
  2020,
  'TRIFC',
  11002
);

insert into LPL_UPE (
  UPE_ID,
  YEAR,
  PLANNING_INSTRUMENT_TYPE,
  UPE_CC_CONTEXT_ID
)
values (
  110030,
  2020,
  'TRIFC',
  11003
);

insert into LPL_UPE (
  UPE_ID,
  YEAR,
  PLANNING_INSTRUMENT_TYPE,
  UPE_CC_CONTEXT_ID
)
values (
  110040,
  2020,
  'TRIFC',
  11004
);

insert into LPL_UPE (
  UPE_ID,
  YEAR,
  PLANNING_INSTRUMENT_TYPE,
  UPE_CC_CONTEXT_ID
)
values (
  110050,
  2020,
  'TRIFC',
  11005
);

insert into LPL_UPE (
  UPE_ID,
  YEAR,
  PLANNING_INSTRUMENT_TYPE,
  UPE_CC_CONTEXT_ID
)
values (
  110060,
  2020,
  'TRIFC',
  11006
);

insert into LPL_UPE (
  UPE_ID,
  YEAR,
  PLANNING_INSTRUMENT_TYPE,
  UPE_CC_CONTEXT_ID
)
values (
  110070,
  2020,
  'TRIFC',
  11007
);

insert into LPL_UPE (
  UPE_ID,
  YEAR,
  PLANNING_INSTRUMENT_TYPE,
  UPE_CC_CONTEXT_ID
)
values (
  110080,
  2020,
  'TRIFC',
  11008
);

insert into LPL_UPE (
  UPE_ID,
  YEAR,
  PLANNING_INSTRUMENT_TYPE,
  UPE_CC_CONTEXT_ID
)
values (
  110090,
  2020,
  'TRIFC',
  11009
);

insert into LPL_UPE (
  UPE_ID,
  YEAR,
  PLANNING_INSTRUMENT_TYPE,
  UPE_CC_CONTEXT_ID
)
values (
  110100,
  2020,
  'TRIFC',
  11010
);


/* ALLGEMEIN */

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '01', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '01', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '01', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '01', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '01', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '01', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '01', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '01', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '01', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '01', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '01', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '01', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '01', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '01', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '01', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '01', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '01', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '01', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '01', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '01', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '02', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '02', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '02', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '02', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '02', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '02', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '02', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '02', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '02', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '02', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '02', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '02', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '02', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '02', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '02', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '02', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '02', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '02', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '02', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '02', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '03', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '03', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '03', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '03', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '03', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '03', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '03', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '03', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '03', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '03', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '03', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '03', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '03', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '03', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '03', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '03', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '03', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '03', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '03', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '03', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '04', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '04', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '04', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '04', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '04', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '04', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '04', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '04', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '04', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '04', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '04', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '04', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '04', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '04', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '04', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '04', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '04', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '04', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '04', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '04', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '05', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '05', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '05', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '05', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '05', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '05', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '05', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '05', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '05', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '05', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '05', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '05', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '05', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '05', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '05', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '05', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '05', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '05', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '05', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '05', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '06', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '06', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '06', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '06', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '06', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '06', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '06', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '06', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '06', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '06', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '06', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '06', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '06', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '06', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '06', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '06', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '06', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '06', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '06', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '06', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '07', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '07', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '07', 20121.51);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '07', 23263.05);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '07', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '07', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '07', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '07', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '07', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '07', 33878.75);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '07', 33878.75);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '07', 40347.69);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '07', 41553.93);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '07', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '07', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '07', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '07', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '07', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '07', 43928.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '07', 43928.60);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '08', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '08', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '08', 20523.94);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '08', 23728.32);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '08', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '08', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '08', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '08', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '08', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '08', 34556.33);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '08', 34556.33);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '08', 41154.65);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '08', 42385.01);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '08', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '08', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '08', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '08', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '08', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '08', 44807.17);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '08', 44807.17);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '09', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '09', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '09', 20934.42);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '09', 24202.88);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '09', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '09', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '09', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '09', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '09', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '09', 35247.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '09', 35247.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '09', 41977.74);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '09', 43232.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '09', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '09', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '09', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '09', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '09', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '09', 45703.32);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '09', 45703.32);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '10', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '10', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '10', 21353.10);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '10', 24686.94);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '10', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '10', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '10', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '10', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '10', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '10', 35952.40);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '10', 35952.40);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '10', 42817.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '10', 44097.37);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '10', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '10', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '10', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '10', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '10', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '10', 46617.38);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '10', 46617.38);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '11', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '11', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '11', 21780.17);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '11', 25180.68);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '11', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '11', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '11', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '11', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '11', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '11', 36671.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '11', 36671.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '11', 43673.64);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '11', 44979.31);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '11', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '11', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '11', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '11', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '11', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '11', 47549.73);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '11', 47549.73);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '12', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '12', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '12', 22215.77);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '12', 25684.29);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '12', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '12', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '12', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '12', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '12', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '12', 37404.88);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '12', 37404.88);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '12', 44547.11);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '12', 45878.90);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '12', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '12', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '12', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '12', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '12', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '12', 48500.72);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110100, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '12', 48500.72);


/* EINZELKUNDEN */ 

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '01', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '01', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '01', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '01', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '01', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '01', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '01', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '01', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '01', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '01', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '01', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '01', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '01', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '01', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '01', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '01', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '01', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '01', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '01', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '01', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '02', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '02', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '02', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '02', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '02', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '02', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '02', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '02', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '02', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '02', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '02', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '02', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '02', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '02', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '02', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '02', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '02', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '02', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '02', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '02', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '03', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '03', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '03', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '03', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '03', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '03', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '03', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '03', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '03', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '03', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '03', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '03', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '03', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '03', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '03', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '03', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '03', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '03', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '03', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '03', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '04', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '04', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '04', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '04', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '04', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '04', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '04', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '04', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '04', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '04', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '04', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '04', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '04', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '04', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '04', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '04', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '04', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '04', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '04', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '04', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '05', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '05', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '05', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '05', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '05', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '05', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '05', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '05', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '05', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '05', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '05', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '05', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '05', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '05', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '05', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '05', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '05', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '05', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '05', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '05', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '06', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '06', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '06', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '06', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '06', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '06', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '06', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '06', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '06', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '06', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '06', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '06', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '06', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '06', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '06', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '06', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '06', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '06', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '06', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '06', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '07', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '07', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '07', 20121.51);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '07', 23263.05);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '07', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '07', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '07', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '07', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '07', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '07', 33878.75);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '07', 33878.75);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '07', 40347.69);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '07', 41553.93);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '07', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '07', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '07', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '07', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '07', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '07', 43928.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '07', 43928.60);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '08', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '08', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '08', 20523.94);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '08', 23728.32);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '08', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '08', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '08', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '08', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '08', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '08', 34556.33);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '08', 34556.33);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '08', 41154.65);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '08', 42385.01);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '08', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '08', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '08', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '08', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '08', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '08', 44807.17);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '08', 44807.17);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '09', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '09', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '09', 20934.42);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '09', 24202.88);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '09', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '09', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '09', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '09', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '09', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '09', 35247.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '09', 35247.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '09', 41977.74);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '09', 43232.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '09', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '09', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '09', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '09', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '09', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '09', 45703.32);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '09', 45703.32);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '10', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '10', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '10', 21353.10);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '10', 24686.94);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '10', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '10', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '10', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '10', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '10', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '10', 35952.40);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '10', 35952.40);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '10', 42817.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '10', 44097.37);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '10', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '10', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '10', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '10', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '10', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '10', 46617.38);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '10', 46617.38);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '11', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '11', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '11', 21780.17);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '11', 25180.68);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '11', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '11', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '11', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '11', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '11', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '11', 36671.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '11', 36671.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '11', 43673.64);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '11', 44979.31);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '11', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '11', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '11', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '11', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '11', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '11', 47549.73);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '11', 47549.73);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '12', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '12', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '12', 22215.77);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '12', 25684.29);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '12', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '12', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '12', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '12', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '12', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '12', 37404.88);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '12', 37404.88);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '12', 44547.11);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '12', 45878.90);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '12', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '12', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '12', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '12', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '12', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '12', 48500.72);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110010, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '12', 48500.72);


/* VFW */

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '01', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '01', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '01', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '01', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '01', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '01', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '01', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '01', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '01', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '01', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '01', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '01', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '01', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '01', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '01', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '01', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '01', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '01', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '01', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '01', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '02', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '02', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '02', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '02', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '02', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '02', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '02', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '02', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '02', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '02', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '02', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '02', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '02', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '02', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '02', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '02', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '02', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '02', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '02', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '02', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '03', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '03', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '03', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '03', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '03', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '03', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '03', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '03', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '03', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '03', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '03', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '03', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '03', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '03', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '03', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '03', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '03', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '03', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '03', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '03', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '04', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '04', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '04', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '04', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '04', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '04', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '04', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '04', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '04', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '04', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '04', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '04', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '04', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '04', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '04', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '04', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '04', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '04', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '04', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '04', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '05', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '05', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '05', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '05', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '05', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '05', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '05', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '05', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '05', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '05', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '05', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '05', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '05', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '05', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '05', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '05', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '05', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '05', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '05', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '05', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '06', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '06', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '06', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '06', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '06', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '06', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '06', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '06', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '06', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '06', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '06', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '06', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '06', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '06', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '06', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '06', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '06', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '06', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '06', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '06', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '07', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '07', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '07', 20121.51);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '07', 23263.05);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '07', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '07', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '07', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '07', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '07', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '07', 33878.75);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '07', 33878.75);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '07', 40347.69);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '07', 41553.93);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '07', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '07', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '07', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '07', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '07', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '07', 43928.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '07', 43928.60);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '08', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '08', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '08', 20523.94);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '08', 23728.32);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '08', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '08', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '08', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '08', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '08', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '08', 34556.33);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '08', 34556.33);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '08', 41154.65);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '08', 42385.01);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '08', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '08', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '08', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '08', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '08', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '08', 44807.17);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '08', 44807.17);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '09', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '09', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '09', 20934.42);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '09', 24202.88);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '09', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '09', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '09', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '09', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '09', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '09', 35247.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '09', 35247.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '09', 41977.74);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '09', 43232.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '09', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '09', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '09', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '09', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '09', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '09', 45703.32);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '09', 45703.32);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '10', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '10', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '10', 21353.10);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '10', 24686.94);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '10', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '10', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '10', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '10', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '10', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '10', 35952.40);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '10', 35952.40);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '10', 42817.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '10', 44097.37);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '10', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '10', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '10', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '10', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '10', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '10', 46617.38);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '10', 46617.38);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '11', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '11', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '11', 21780.17);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '11', 25180.68);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '11', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '11', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '11', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '11', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '11', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '11', 36671.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '11', 36671.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '11', 43673.64);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '11', 44979.31);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '11', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '11', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '11', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '11', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '11', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '11', 47549.73);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '11', 47549.73);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '12', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '12', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '12', 22215.77);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '12', 25684.29);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '12', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '12', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '12', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '12', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '12', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '12', 37404.88);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '12', 37404.88);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '12', 44547.11);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '12', 45878.90);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '12', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '12', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '12', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '12', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '12', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '12', 48500.72);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110020, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '12', 48500.72);


/* TAKTISCHE ZULASSUNGEN */

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '01', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '01', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '01', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '01', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '01', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '01', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '01', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '01', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '01', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '01', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '01', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '01', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '01', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '01', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '01', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '01', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '01', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '01', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '01', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '01', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '02', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '02', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '02', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '02', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '02', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '02', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '02', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '02', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '02', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '02', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '02', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '02', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '02', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '02', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '02', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '02', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '02', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '02', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '02', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '02', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '03', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '03', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '03', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '03', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '03', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '03', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '03', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '03', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '03', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '03', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '03', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '03', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '03', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '03', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '03', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '03', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '03', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '03', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '03', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '03', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '04', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '04', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '04', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '04', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '04', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '04', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '04', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '04', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '04', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '04', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '04', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '04', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '04', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '04', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '04', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '04', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '04', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '04', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '04', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '04', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '05', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '05', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '05', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '05', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '05', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '05', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '05', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '05', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '05', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '05', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '05', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '05', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '05', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '05', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '05', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '05', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '05', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '05', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '05', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '05', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '06', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '06', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '06', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '06', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '06', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '06', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '06', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '06', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '06', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '06', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '06', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '06', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '06', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '06', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '06', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '06', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '06', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '06', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '06', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '06', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '07', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '07', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '07', 20121.51);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '07', 23263.05);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '07', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '07', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '07', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '07', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '07', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '07', 33878.75);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '07', 33878.75);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '07', 40347.69);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '07', 41553.93);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '07', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '07', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '07', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '07', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '07', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '07', 43928.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '07', 43928.60);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '08', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '08', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '08', 20523.94);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '08', 23728.32);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '08', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '08', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '08', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '08', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '08', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '08', 34556.33);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '08', 34556.33);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '08', 41154.65);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '08', 42385.01);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '08', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '08', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '08', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '08', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '08', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '08', 44807.17);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '08', 44807.17);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '09', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '09', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '09', 20934.42);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '09', 24202.88);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '09', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '09', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '09', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '09', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '09', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '09', 35247.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '09', 35247.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '09', 41977.74);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '09', 43232.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '09', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '09', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '09', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '09', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '09', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '09', 45703.32);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '09', 45703.32);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '10', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '10', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '10', 21353.10);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '10', 24686.94);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '10', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '10', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '10', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '10', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '10', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '10', 35952.40);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '10', 35952.40);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '10', 42817.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '10', 44097.37);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '10', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '10', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '10', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '10', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '10', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '10', 46617.38);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '10', 46617.38);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '11', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '11', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '11', 21780.17);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '11', 25180.68);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '11', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '11', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '11', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '11', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '11', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '11', 36671.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '11', 36671.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '11', 43673.64);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '11', 44979.31);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '11', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '11', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '11', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '11', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '11', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '11', 47549.73);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '11', 47549.73);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '12', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '12', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '12', 22215.77);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '12', 25684.29);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '12', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '12', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '12', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '12', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '12', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '12', 37404.88);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '12', 37404.88);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '12', 44547.11);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '12', 45878.90);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '12', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '12', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '12', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '12', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '12', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '12', 48500.72);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110030, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '12', 48500.72);


/* CORPORATE SALES */

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '01', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '01', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '01', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '01', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '01', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '01', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '01', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '01', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '01', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '01', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '01', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '01', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '01', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '01', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '01', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '01', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '01', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '01', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '01', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '01', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '02', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '02', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '02', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '02', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '02', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '02', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '02', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '02', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '02', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '02', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '02', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '02', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '02', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '02', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '02', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '02', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '02', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '02', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '02', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '02', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '03', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '03', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '03', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '03', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '03', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '03', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '03', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '03', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '03', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '03', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '03', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '03', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '03', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '03', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '03', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '03', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '03', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '03', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '03', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '03', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '04', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '04', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '04', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '04', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '04', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '04', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '04', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '04', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '04', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '04', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '04', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '04', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '04', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '04', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '04', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '04', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '04', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '04', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '04', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '04', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '05', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '05', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '05', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '05', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '05', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '05', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '05', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '05', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '05', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '05', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '05', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '05', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '05', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '05', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '05', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '05', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '05', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '05', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '05', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '05', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '06', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '06', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '06', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '06', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '06', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '06', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '06', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '06', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '06', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '06', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '06', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '06', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '06', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '06', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '06', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '06', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '06', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '06', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '06', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '06', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '07', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '07', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '07', 20121.51);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '07', 23263.05);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '07', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '07', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '07', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '07', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '07', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '07', 33878.75);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '07', 33878.75);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '07', 40347.69);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '07', 41553.93);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '07', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '07', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '07', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '07', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '07', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '07', 43928.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '07', 43928.60);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '08', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '08', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '08', 20523.94);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '08', 23728.32);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '08', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '08', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '08', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '08', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '08', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '08', 34556.33);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '08', 34556.33);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '08', 41154.65);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '08', 42385.01);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '08', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '08', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '08', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '08', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '08', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '08', 44807.17);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '08', 44807.17);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '09', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '09', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '09', 20934.42);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '09', 24202.88);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '09', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '09', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '09', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '09', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '09', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '09', 35247.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '09', 35247.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '09', 41977.74);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '09', 43232.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '09', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '09', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '09', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '09', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '09', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '09', 45703.32);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '09', 45703.32);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '10', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '10', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '10', 21353.10);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '10', 24686.94);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '10', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '10', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '10', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '10', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '10', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '10', 35952.40);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '10', 35952.40);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '10', 42817.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '10', 44097.37);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '10', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '10', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '10', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '10', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '10', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '10', 46617.38);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '10', 46617.38);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '11', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '11', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '11', 21780.17);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '11', 25180.68);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '11', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '11', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '11', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '11', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '11', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '11', 36671.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '11', 36671.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '11', 43673.64);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '11', 44979.31);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '11', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '11', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '11', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '11', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '11', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '11', 47549.73);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '11', 47549.73);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '12', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '12', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '12', 22215.77);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '12', 25684.29);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '12', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '12', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '12', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '12', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '12', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '12', 37404.88);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '12', 37404.88);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '12', 44547.11);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '12', 45878.90);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '12', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '12', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '12', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '12', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '12', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '12', 48500.72);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110040, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '12', 48500.72);


/* LIZENZNEHMER */

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '01', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '01', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '01', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '01', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '01', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '01', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '01', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '01', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '01', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '01', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '01', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '01', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '01', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '01', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '01', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '01', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '01', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '01', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '01', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '01', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '02', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '02', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '02', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '02', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '02', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '02', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '02', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '02', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '02', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '02', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '02', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '02', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '02', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '02', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '02', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '02', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '02', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '02', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '02', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '02', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '03', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '03', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '03', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '03', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '03', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '03', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '03', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '03', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '03', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '03', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '03', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '03', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '03', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '03', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '03', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '03', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '03', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '03', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '03', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '03', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '04', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '04', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '04', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '04', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '04', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '04', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '04', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '04', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '04', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '04', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '04', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '04', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '04', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '04', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '04', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '04', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '04', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '04', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '04', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '04', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '05', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '05', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '05', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '05', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '05', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '05', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '05', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '05', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '05', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '05', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '05', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '05', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '05', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '05', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '05', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '05', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '05', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '05', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '05', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '05', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '06', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '06', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '06', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '06', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '06', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '06', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '06', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '06', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '06', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '06', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '06', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '06', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '06', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '06', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '06', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '06', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '06', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '06', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '06', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '06', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '07', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '07', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '07', 20121.51);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '07', 23263.05);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '07', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '07', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '07', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '07', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '07', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '07', 33878.75);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '07', 33878.75);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '07', 40347.69);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '07', 41553.93);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '07', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '07', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '07', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '07', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '07', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '07', 43928.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '07', 43928.60);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '08', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '08', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '08', 20523.94);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '08', 23728.32);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '08', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '08', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '08', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '08', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '08', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '08', 34556.33);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '08', 34556.33);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '08', 41154.65);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '08', 42385.01);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '08', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '08', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '08', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '08', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '08', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '08', 44807.17);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '08', 44807.17);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '09', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '09', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '09', 20934.42);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '09', 24202.88);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '09', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '09', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '09', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '09', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '09', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '09', 35247.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '09', 35247.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '09', 41977.74);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '09', 43232.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '09', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '09', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '09', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '09', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '09', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '09', 45703.32);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '09', 45703.32);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '10', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '10', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '10', 21353.10);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '10', 24686.94);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '10', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '10', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '10', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '10', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '10', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '10', 35952.40);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '10', 35952.40);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '10', 42817.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '10', 44097.37);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '10', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '10', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '10', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '10', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '10', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '10', 46617.38);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '10', 46617.38);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '11', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '11', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '11', 21780.17);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '11', 25180.68);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '11', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '11', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '11', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '11', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '11', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '11', 36671.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '11', 36671.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '11', 43673.64);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '11', 44979.31);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '11', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '11', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '11', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '11', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '11', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '11', 47549.73);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '11', 47549.73);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '12', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '12', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '12', 22215.77);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '12', 25684.29);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '12', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '12', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '12', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '12', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '12', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '12', 37404.88);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '12', 37404.88);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '12', 44547.11);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '12', 45878.90);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '12', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '12', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '12', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '12', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '12', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '12', 48500.72);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110050, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '12', 48500.72);


/* GROSSKUNDEN AGENTUR GESAMT */

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '01', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '01', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '01', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '01', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '01', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '01', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '01', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '01', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '01', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '01', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '01', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '01', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '01', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '01', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '01', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '01', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '01', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '01', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '01', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '01', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '02', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '02', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '02', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '02', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '02', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '02', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '02', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '02', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '02', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '02', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '02', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '02', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '02', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '02', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '02', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '02', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '02', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '02', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '02', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '02', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '03', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '03', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '03', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '03', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '03', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '03', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '03', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '03', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '03', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '03', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '03', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '03', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '03', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '03', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '03', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '03', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '03', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '03', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '03', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '03', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '04', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '04', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '04', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '04', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '04', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '04', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '04', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '04', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '04', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '04', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '04', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '04', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '04', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '04', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '04', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '04', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '04', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '04', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '04', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '04', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '05', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '05', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '05', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '05', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '05', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '05', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '05', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '05', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '05', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '05', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '05', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '05', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '05', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '05', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '05', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '05', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '05', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '05', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '05', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '05', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '06', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '06', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '06', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '06', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '06', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '06', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '06', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '06', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '06', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '06', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '06', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '06', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '06', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '06', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '06', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '06', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '06', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '06', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '06', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '06', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '07', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '07', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '07', 20121.51);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '07', 23263.05);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '07', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '07', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '07', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '07', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '07', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '07', 33878.75);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '07', 33878.75);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '07', 40347.69);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '07', 41553.93);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '07', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '07', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '07', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '07', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '07', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '07', 43928.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '07', 43928.60);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '08', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '08', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '08', 20523.94);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '08', 23728.32);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '08', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '08', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '08', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '08', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '08', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '08', 34556.33);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '08', 34556.33);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '08', 41154.65);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '08', 42385.01);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '08', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '08', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '08', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '08', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '08', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '08', 44807.17);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '08', 44807.17);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '09', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '09', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '09', 20934.42);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '09', 24202.88);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '09', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '09', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '09', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '09', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '09', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '09', 35247.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '09', 35247.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '09', 41977.74);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '09', 43232.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '09', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '09', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '09', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '09', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '09', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '09', 45703.32);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '09', 45703.32);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '10', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '10', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '10', 21353.10);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '10', 24686.94);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '10', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '10', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '10', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '10', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '10', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '10', 35952.40);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '10', 35952.40);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '10', 42817.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '10', 44097.37);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '10', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '10', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '10', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '10', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '10', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '10', 46617.38);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '10', 46617.38);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '11', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '11', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '11', 21780.17);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '11', 25180.68);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '11', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '11', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '11', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '11', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '11', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '11', 36671.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '11', 36671.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '11', 43673.64);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '11', 44979.31);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '11', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '11', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '11', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '11', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '11', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '11', 47549.73);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '11', 47549.73);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '12', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '12', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '12', 22215.77);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '12', 25684.29);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '12', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '12', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '12', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '12', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '12', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '12', 37404.88);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '12', 37404.88);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '12', 44547.11);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '12', 45878.90);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '12', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '12', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '12', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '12', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '12', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '12', 48500.72);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110060, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '12', 48500.72);


/* LAGERFAHRZEUGE */

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '01', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '01', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '01', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '01', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '01', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '01', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '01', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '01', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '01', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '01', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '01', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '01', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '01', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '01', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '01', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '01', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '01', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '01', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '01', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '01', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '02', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '02', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '02', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '02', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '02', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '02', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '02', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '02', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '02', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '02', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '02', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '02', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '02', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '02', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '02', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '02', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '02', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '02', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '02', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '02', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '03', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '03', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '03', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '03', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '03', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '03', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '03', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '03', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '03', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '03', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '03', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '03', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '03', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '03', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '03', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '03', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '03', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '03', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '03', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '03', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '04', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '04', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '04', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '04', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '04', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '04', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '04', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '04', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '04', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '04', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '04', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '04', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '04', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '04', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '04', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '04', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '04', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '04', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '04', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '04', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '05', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '05', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '05', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '05', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '05', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '05', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '05', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '05', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '05', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '05', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '05', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '05', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '05', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '05', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '05', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '05', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '05', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '05', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '05', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '05', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '06', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '06', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '06', 19726.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '06', 22806.92);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '06', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '06', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '06', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '06', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '06', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '06', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '06', 33214.46);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '06', 39556.56);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '06', 40739.15);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '06', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '06', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '06', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '06', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '06', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '06', 43067.26);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '06', 43067.26);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '07', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '07', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '07', 20121.51);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '07', 23263.05);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '07', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '07', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '07', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '07', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '07', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '07', 33878.75);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '07', 33878.75);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '07', 40347.69);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '07', 41553.93);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '07', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '07', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '07', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '07', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '07', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '07', 43928.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '07', 43928.60);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '08', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '08', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '08', 20523.94);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '08', 23728.32);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '08', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '08', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '08', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '08', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '08', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '08', 34556.33);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '08', 34556.33);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '08', 41154.65);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '08', 42385.01);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '08', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '08', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '08', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '08', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '08', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '08', 44807.17);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '08', 44807.17);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '09', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '09', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '09', 20934.42);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '09', 24202.88);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '09', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '09', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '09', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '09', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '09', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '09', 35247.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '09', 35247.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '09', 41977.74);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '09', 43232.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '09', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '09', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '09', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '09', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '09', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '09', 45703.32);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '09', 45703.32);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '10', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '10', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '10', 21353.10);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '10', 24686.94);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '10', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '10', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '10', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '10', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '10', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '10', 35952.40);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '10', 35952.40);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '10', 42817.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '10', 44097.37);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '10', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '10', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '10', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '10', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '10', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '10', 46617.38);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '10', 46617.38);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '11', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '11', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '11', 21780.17);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '11', 25180.68);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '11', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '11', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '11', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '11', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '11', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '11', 36671.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '11', 36671.45);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '11', 43673.64);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '11', 44979.31);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '11', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '11', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '11', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '11', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '11', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '11', 47549.73);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '11', 47549.73);

insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KF1' and car_brand ='S' ), '12', 11230.71);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KE1' and car_brand ='S' ), '12', 19583.30);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ1' and car_brand ='S' ), '12', 22215.77);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KJ7' and car_brand ='S' ), '12', 25684.29);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='S' ), '12', 26367.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='S' ), '12', 28767.54);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='S' ), '12', 28294.59);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='S' ), '12', 30752.84);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'K11' and car_brand ='S' ), '12', 42743.18);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='S' ), '12', 37404.88);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='S' ), '12', 37404.88);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KN2' and car_brand ='S' ), '12', 44547.11);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '711' and car_brand ='S' ), '12', 45878.90);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F1' and car_brand ='C' ), '12', 36021.03);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL1' and car_brand ='C' ), '12', 38761.66);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = '5F8' and car_brand ='C' ), '12', 39326.97);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KL8' and car_brand ='C' ), '12', 41795.60);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KM7' and car_brand ='C' ), '12', 42173.16);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KH7' and car_brand ='C' ), '12', 48500.72);
insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE) values (S_LPL_UPE_ITEM.nextval, 110070, (select car_model_id from LCA_CAR_MODEL where car_model_code = 'KHP' and car_brand ='C' ), '12', 48500.72);

commit;
