
begin transaction;

insert into dpr_promo_code_sub_sub_channel (
  promo_code_sub_sub_channel_id,
  promo_code_id,
  sub_sub_channel_id	
)
values (
  110101,	
  1101,
  11	
);

insert into dpr_promo_code_sub_sub_channel (
  promo_code_sub_sub_channel_id,
  promo_code_id,
  sub_sub_channel_id	
)
values (
  110102,	
  1101,
  12	
);


insert into dpr_promo_code_sub_sub_channel (
  promo_code_sub_sub_channel_id,
  promo_code_id,
  sub_sub_channel_id	
)
values (
  111101,	
  1111,
  11	
);

insert into dpr_promo_code_sub_sub_channel (
  promo_code_sub_sub_channel_id,
  promo_code_id,
  sub_sub_channel_id	
)
values (
  111102,	
  1111,
  12	
);

commit;