/*
  Updates the system data

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lca_car_segment (
  car_segment_id,
  car_segment_code,
  car_segment_name,
  is_estimated_total
)
values (
  1,
  'B1',
  'B1',
  false
);

insert into lca_car_segment (
  car_segment_id,
  car_segment_code,
  car_segment_name,
  is_estimated_total
)
values (
  2,
  'B2',
  'B2',
  false	
);

insert into lca_car_segment (
  car_segment_id,
  car_segment_code,
  car_segment_name,
  is_estimated_total
)
values (
  3,
  'M1',
  'M1',
  false	
);

insert into lca_car_segment (
  car_segment_id,
  car_segment_code,
  car_segment_name,
  is_estimated_total
)
values (
  4,
  'M2',
  'M2',
  false	
);

insert into lca_car_segment (
  car_segment_id,
  car_segment_code,
  car_segment_name,
  is_estimated_total
)
values (
  5,
  'H',
  'H',
  false	
);

insert into lca_car_segment (
  car_segment_id,
  car_segment_code,
  car_segment_name,
  is_estimated_total
)
values (
  6,
  'F',
  'F',
  false	
);

insert into lca_car_segment (
  car_segment_id,
  car_segment_code,
  car_segment_name,
  is_estimated_total
)
values (
  7,
  'K',
  'K',
  false	
);

insert into lca_car_segment (
  car_segment_id,
  car_segment_code,
  car_segment_name,
  is_estimated_total
)
values (
  8,
  'TT',
  'TT',
  false	
);

insert into lca_car_segment (
  car_segment_id,
  car_segment_code,
  car_segment_name,
  is_estimated_total
)
values (
  9,
  'VU',
  'VU',
  false	
);

insert into lca_car_segment (
  car_segment_id,
  car_segment_code,
  car_segment_name,
  is_estimated_total
)
values (
  100,
  'TOTAL',
  'Total (estimated)',
  true	
);

insert into dca_car_segment_configuration (
  car_segment_configuration_id,
  year,
  car_segment_id,
  sort_order	
)
values (
  20001,	
  2020,
  1,
  1	
);

insert into dca_car_segment_configuration (
  car_segment_configuration_id,
  year,
  car_segment_id,
  sort_order	
)
values (
  20002,	
  2020,
  2,
  2	
);

insert into dca_car_segment_configuration (
  car_segment_configuration_id,
  year,
  car_segment_id,
  sort_order	
)
values (
  20003,	
  2020,
  3,
  3	
);

insert into dca_car_segment_configuration (
  car_segment_configuration_id,
  year,
  car_segment_id,
  sort_order	
)
values (
  20004,	
  2020,
  4,
  4	
);

insert into dca_car_segment_configuration (
  car_segment_configuration_id,
  year,
  car_segment_id,
  sort_order	
)
values (
  20005,	
  2020,
  5,
  5	
);

insert into dca_car_segment_configuration (
  car_segment_configuration_id,
  year,
  car_segment_id,
  sort_order	
)
values (
  20006,	
  2020,
  6,
  6	
);

insert into dca_car_segment_configuration (
  car_segment_configuration_id,
  year,
  car_segment_id,
  sort_order	
)
values (
  20007,	
  2020,
  7,
  7	
);

insert into dca_car_segment_configuration (
  car_segment_configuration_id,
  year,
  car_segment_id,
  sort_order	
)
values (
  20008,	
  2020,
  8,
  8	
);

insert into dca_car_segment_configuration (
  car_segment_configuration_id,
  year,
  car_segment_id,
  sort_order	
)
values (
  20009,	
  2020,
  9,
  9	
);

insert into dca_car_segment_configuration (
  car_segment_configuration_id,
  year,
  car_segment_id,
  sort_order	
)
values (
  20100,	
  2020,
  100,
  100
);

insert into dca_car_segment_configuration (
  car_segment_configuration_id,
  year,
  car_segment_id,
  sort_order	
)
select 
  car_segment_configuration_id + 1000,
  2021,
  car_segment_id,
  sort_order	
from dca_car_segment_configuration
where year = 2020;


insert into lca_car_brand (
  car_brand_id,
  car_brand_code,
  car_brand_name
)
values (
  1,
  'AP',
  'Peugeot'
);

insert into lca_car_brand (
  car_brand_id,
  car_brand_code,
  car_brand_name
)
values (
  2,
  'AC',
  'Citroen'
);

insert into lca_car_brand (
  car_brand_id,
  car_brand_code,
  car_brand_name
)
values (
  3,
  'AD',
  'DS'
);

insert into lca_car_brand (
  car_brand_id,
  car_brand_code,
  car_brand_name
)
values (
  4,
  'OP',
  'Opel'
);
	
insert into lca_car_brand (
  car_brand_id,
  car_brand_code,
  car_brand_name
)
values (
  5,
  'VA',
  'Vauxhall'
);


insert into dca_car_brand_configuration (
  car_brand_configuration_id,
  market_id,
  year,
  car_brand_id,
  sort_order	
)
select 
  20000 + market_id*100 + 1,
  market_id,
  2020,
  1,
  1	
from lsy_market;

insert into dca_car_brand_configuration (
  car_brand_configuration_id,
  market_id,
  year,
  car_brand_id,
  sort_order	
)
select 
  20000 + market_id*100 + 2,
  market_id,
  2020,
  2,
  2	
from lsy_market;

insert into dca_car_brand_configuration (
  car_brand_configuration_id,
  market_id,
  year,
  car_brand_id,
  sort_order	
)
select 
  20000 + market_id*100 + 3,
  market_id,
  2020,
  3,
  3	
from lsy_market;

insert into dca_car_brand_configuration (
  car_brand_configuration_id,
  market_id,
  year,
  car_brand_id,
  sort_order	
)
select 
  20000 + market_id*100 + 4,
  market_id,
  2020,
  4,
  4	
from lsy_market;

insert into dca_car_brand_configuration (
  car_brand_configuration_id,
  market_id,
  year,
  car_brand_id,
  sort_order	
)
select 
  car_brand_configuration_id + 1000,
  market_id,
  2021,
  car_brand_id,
  sort_order	
from dca_car_brand_configuration
where year = 2020;

commit;

