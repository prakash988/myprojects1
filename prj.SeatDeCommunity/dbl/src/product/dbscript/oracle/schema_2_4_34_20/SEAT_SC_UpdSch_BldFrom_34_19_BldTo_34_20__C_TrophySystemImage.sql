
insert into dre_image(
  image_id,
  file_name,
  temporal
)
values(
3,
'jpg',
0
);

 
  insert into dre_system_image(
    system_image_id,
    system_image_type,
    image_id
  )
  values(3,'T',3);


/* male_default_image_SMALL */
insert into dre_resource_data(
  resource_data_id,
  resource_data_format_type,
  data_size,
  stored_data_size
)
values(
31,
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
32,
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
33,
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
34,
'B',
0,
0);

insert into dre_responsive_image(
  responsive_image_id,
  image_id,
  resource_data_id,
  image_type,
  width,
  height
)
values(
31,
3,
31,
'S',
93,
128);

insert into dre_responsive_image(
  responsive_image_id,
  image_id,
  resource_data_id,
  image_type,
  width,
  height
)
values(
32,
3,
32,
'M',
300,
412);

insert into dre_responsive_image(
  responsive_image_id,
  image_id,
  resource_data_id,
  image_type,
  width,
  height
)
values(
33,
3,
33,
'L',
300,
412);

insert into dre_responsive_image(
  responsive_image_id,
  image_id,
  resource_data_id,
  image_type,
  width,
  height
)
values(
34,
3,
34,
'O',
300,
412);
  
commit;

