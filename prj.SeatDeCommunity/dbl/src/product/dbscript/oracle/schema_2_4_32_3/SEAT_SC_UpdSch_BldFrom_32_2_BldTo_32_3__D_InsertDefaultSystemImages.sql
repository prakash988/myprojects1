/*
  Insert objects

  (c) 2016 Baader Computer, Simon Kohout
*/

/* MALE */
insert into dre_image(
  image_id,
  file_name,
  temporal
)
values(
1,
'jpg',
0
);

insert into dre_system_image(
  system_image_id,
  system_image_type,
  image_id
)
values(
1,
'M',
1
);

/* male_default_image_SMALL */
insert into dre_resource_data(
  resource_data_id,
  resource_data_format_type,
  data_size,
  stored_data_size
)
values(
11,
'B',
0,
0);

/* male_default_image_MEDIUM */
insert into dre_resource_data(
  resource_data_id,
  resource_data_format_type,
  data_size,
  stored_data_size
)
values(
12,
'B',
0,
0);

/* male_default_image_LARGE */
insert into dre_resource_data(
  resource_data_id,
  resource_data_format_type,
  data_size,
  stored_data_size
)
values(
13,
'B',
0,
0);

insert into dre_responsive_image(
  responsive_image_id,
  image_id,
  resource_data_id,
  image_type
)
values(
11,
1,
11,
'S');

insert into dre_responsive_image(
  responsive_image_id,
  image_id,
  resource_data_id,
  image_type
)
values(
12,
1,
12,
'M');

insert into dre_responsive_image(
  responsive_image_id,
  image_id,
  resource_data_id,
  image_type
)
values(
13,
1,
13,
'L');

/* FEMALE */
insert into dre_image(
  image_id,
  file_name,
  temporal
)
values(
2,
'jpg',
0
);

insert into dre_system_image(
  system_image_id,
  system_image_type,
  image_id
)
values(
2,
'F',
2
);

/* female_default_image_SMALL */
insert into dre_resource_data(
  resource_data_id,
  resource_data_format_type,
  data_size,
  stored_data_size
)
values(
21,
'B',
0,
0);

/* female_default_image_MEDIUM */
insert into dre_resource_data(
  resource_data_id,
  resource_data_format_type,
  data_size,
  stored_data_size
)
values(
22,
'B',
0,
0);

/* female_default_image_LARGE */
insert into dre_resource_data(
  resource_data_id,
  resource_data_format_type,
  data_size,
  stored_data_size
)
values(
23,
'B',
0,
0);

insert into dre_responsive_image(
  responsive_image_id,
  image_id,
  resource_data_id,
  image_type
)
values(
21,
2,
21,
'S');

insert into dre_responsive_image(
  responsive_image_id,
  image_id,
  resource_data_id,
  image_type
)
values(
22,
2,
22,
'M');

insert into dre_responsive_image(
  responsive_image_id,
  image_id,
  resource_data_id,
  image_type
)
values(
23,
2,
23,
'L');


commit;