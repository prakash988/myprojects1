/*
  Updates customer interest

  (c) 2014 Baader Computer, Roman Kunovsky

*/


begin transaction
go

insert into lcu_customer_interest_group (
  customer_interest_group_id,
  mandant_id,
  customer_interest_group_code,
  customer_interest_group_name,
  customer_interest_type
)
values (
  51,
  1, 
  'F1',
  'Fuhrparkangaben',
  'C'
);

insert into lcu_customer_interest_group (
  customer_interest_group_id,
  mandant_id,
  customer_interest_group_code,
  customer_interest_group_name,
  customer_interest_type
)
values (
  151,
  2, 
  'F1',
  'Fuhrparkangaben',
  'C'
);



insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_group_id,
  customer_interest_code,
  customer_interest_name,
  active
)
values (
  511,
  51,
  'SMALL_CAR',
  'Kleinwagen',
  1
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_group_id,
  customer_interest_code,
  customer_interest_name,
  active
)
values (
  512,
  51,
  'COMPACT_CLASS',
  'Kompaktklasse',
  1
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_group_id,
  customer_interest_code,
  customer_interest_name,
  active
)
values (
  513,
  51,
  'MIDDLE_CLASS',
  'Obere Mittelklasse',
  1
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_group_id,
  customer_interest_code,
  customer_interest_name,
  active
)
values (
  514,
  51,
  'HIGH_CLASS',
  'Oberklasse',
  1
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_group_id,
  customer_interest_code,
  customer_interest_name,
  active
)
values (
  515,
  51,
  'SUV',
  'SUV/VAN',
  1
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_group_id,
  customer_interest_code,
  customer_interest_name,
  active
)
values (
  516,
  51,
  'E-MOBIL',
  'E-Mobilität',
  1
);



insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_group_id,
  customer_interest_code,
  customer_interest_name,
  active
)
values (
  1511,
  151,
  'SMALL_CAR',
  'Kleinwagen',
  1
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_group_id,
  customer_interest_code,
  customer_interest_name,
  active
)
values (
  1512,
  151,
  'COMPACT_CLASS',
  'Kompaktklasse',
  1
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_group_id,
  customer_interest_code,
  customer_interest_name,
  active
)
values (
  1513,
  151,
  'MIDDLE_CLASS',
  'Obere Mittelklasse',
  1
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_group_id,
  customer_interest_code,
  customer_interest_name,
  active
)
values (
  1514,
  151,
  'HIGH_CLASS',
  'Oberklasse',
  1
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_group_id,
  customer_interest_code,
  customer_interest_name,
  active
)
values (
  1515,
  151,
  'SUV',
  'SUV/VAN',
  1
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_group_id,
  customer_interest_code,
  customer_interest_name,
  active
)
values (
  1516,
  151,
  'E-MOBIL',
  'E-Mobilität',
  1
);


delete from cpi
from dcu_customer_person_interest cpi
     join lcu_customer_interest ci on (ci.customer_interest_id = cpi.customer_interest_id)
     join lcu_customer_interest_group cig on (cig.customer_interest_group_id = ci.customer_interest_group_id)
where cig.mandant_id = 1 and cig.customer_interest_group_id = 1;
     

update ci
set ci.active = 0
from lcu_customer_interest ci 
     join lcu_customer_interest_group cig on (cig.customer_interest_group_id = ci.customer_interest_group_id)
where cig.mandant_id = 1 and cig.customer_interest_group_id = 1;


commit
go

