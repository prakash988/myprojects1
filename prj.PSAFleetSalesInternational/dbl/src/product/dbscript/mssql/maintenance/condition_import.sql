
---------------    lcu_contract_condition
-- definition of variables for new conditions
declare @contract_type_name nvarchar(50)
declare @valid_until_old datetime2(3)
declare @valid_until_new datetime2(3)
declare @create_user int
set @contract_type_name = 'Kundengruppe "M"'
set @valid_until_old = '2014-04-24 23:59:59.999'
set @valid_until_new = '2014-12-31 23:59:59.999'
set @create_user = 1500001

--cutting the valid_until date at current conditions for each contract type - time validation only
update cc set cc.valid_until = @valid_until_old
from lcu_contract_condition cc join lcu_contract_type ct on cc.contract_type_id = ct.contract_type_id
where valid_until = @valid_until_new and ct.contract_type_name = @contract_type_name

--importing new conditions for each contract type - time validation only
insert into lcu_contract_condition(contract_condition_id,contract_type_id,valid_since,valid_until,create_date,create_user_id,change_date)
select top 1 (select MAX(contract_condition_id) from lcu_contract_condition)+1 as contract_condition_id,
cc.contract_type_id,
cast(convert(nvarchar,(convert(datetime,cc.valid_until,102)),102 )+' 00:00:00.00' as datetime2(3)) as valid_since,
@valid_until_new as valid_until,
GETDATE() as create_date,
@create_user as create_user_id,
GETDATE() as change_date
 from lcu_contract_condition cc join lcu_contract_type ct on cc.contract_type_id = ct.contract_type_id
where year(valid_until) = 2014 and ct.contract_type_name = @contract_type_name
order by valid_until desc

------------------------------- lca_car_model
--importing new car lines from import table
declare @mandant_id int
declare @create_user_id int
set @mandant_id = 2
set @create_user_id = 1500001

insert into lca_car_model (car_model_id,mandant_id,car_model_name,create_date,create_user_id,change_date)
select 
(select MAX(car_model_id) from lca_car_model)+row_number() over(order by car_model_id) as car_model_id,
@mandant_id as mandant_id,
car_model_name,
GETDATE() as create_date,
@create_user_id as create_user_id,
GETDATE() as change_date
 from tcu_import_condition
 where car_model_name not in (select car_model_name from lca_car_model)
 
--getting id of the new car lines into importing table
 update ic set ic.car_model_id = cm.car_model_id  select *
 from tcu_import_condition ic join lca_car_model cm on ic.car_model_name = cm.car_model_name
 where ic.car_model_id <> cm.car_model_id

------------------ lcu_contract_condition_car_model 
declare @calid_until datetime2(3)
declare @car_model_name nvarchar(100)
set @calid_until = '2014-12-31 23:59:59.999'
set @car_model_name = 'Kundengruppe "M"'

--importing new conditions depending on car model, time period and contract type
insert into lcu_contract_condition_car_model (contract_condition_car_model_id,contract_condition_id,car_model_id,active,sort_order,create_date,
create_user_id,change_date)
select distinct
(select MAX(contract_condition_car_model_id) from lcu_contract_condition_car_model)+row_number() over(order by cccm.car_model_id) as contract_condition_car_model_id,
(select distinct contract_condition_id from lcu_contract_condition
where contract_type_id in (select contract_type_id from lcu_contract_type where contract_type_name = @car_model_name
and valid_until = @calid_until)) as contract_condition_id,
ic.car_model_id,
1 as active,
case when cccm.sort_order is null and not exists (select sort_order from lcu_contract_condition_car_model where car_model_id = ic.car_model_id) 
then (select MAX(sort_order) from lcu_contract_condition_car_model) +row_number() over(order by cccm.car_model_id)
when cccm.sort_order is null and exists (select sort_order from lcu_contract_condition_car_model where car_model_id = ic.car_model_id)
then (select top 1 sort_order from lcu_contract_condition_car_model where car_model_id = ic.car_model_id order by sort_order desc)
else cccm.sort_order end as sort_order,
GETDATE() as create_date,
1500001 as create_user_id,
GETDATE() as change_date
from tcu_import_condition ic left join (select distinct car_model_id, sort_order from
lcu_contract_condition_car_model ccm2 where sort_order in (select top 1 sort_order from lcu_contract_condition_car_model
 where car_model_id = ccm2.car_model_id)) 
cccm on ic.car_model_id = cccm.car_model_id

--filling the actionscode for each contract type
update cccm set cccm.action_code = ic.Aktionscode_TL
from lcu_contract_condition_car_model cccm join tcu_import_condition ic on ic.car_model_id = cccm.car_model_id
join lcu_contract_condition cc on cc.contract_condition_id = cccm.contract_condition_id
join lcu_contract_type ct on ct.contract_type_id = cc.contract_type_id
where cccm.create_user_id = 1500001 and cccm.create_date > GETDATE()-0.1
and contract_type_name = 'Kundengruppe "TL"'

update cccm set cccm.action_code = ic.Aktionscode_XL
from lcu_contract_condition_car_model cccm join tcu_import_condition ic on ic.car_model_id = cccm.car_model_id
join lcu_contract_condition cc on cc.contract_condition_id = cccm.contract_condition_id
join lcu_contract_type ct on ct.contract_type_id = cc.contract_type_id
where cccm.create_user_id = 1500001 and cccm.create_date > GETDATE()-0.1
and contract_type_name = 'Kundengruppe "XL"'

update cccm set cccm.action_code = ic.Aktionscode_M
from lcu_contract_condition_car_model cccm join tcu_import_condition ic on ic.car_model_id = cccm.car_model_id
join lcu_contract_condition cc on cc.contract_condition_id = cccm.contract_condition_id
join lcu_contract_type ct on ct.contract_type_id = cc.contract_type_id
where cccm.create_user_id = 1500001 and cccm.create_date > GETDATE()-0.1
and contract_type_name = 'Kundengruppe "M"'

update cccm set cccm.action_code = ic.Aktionscode_L
from lcu_contract_condition_car_model cccm join tcu_import_condition ic on ic.car_model_id = cccm.car_model_id
join lcu_contract_condition cc on cc.contract_condition_id = cccm.contract_condition_id
join lcu_contract_type ct on ct.contract_type_id = cc.contract_type_id
where cccm.create_user_id = 1500001 and cccm.create_date > GETDATE()-0.1
and contract_type_name = 'Kundengruppe "L"'


----------------- lcu_contract_condition_car_model_bonus
--importing the actual new conditions - nachlass, bonus for each car line and contract type
insert into lcu_contract_condition_car_model_bonus (contract_condition_car_model_bonus_id,contract_condition_car_model_id,discount_from,discount_to,
bonus,is_default,create_date,create_user_id,change_date)
select (select MAX(contract_condition_car_model_bonus_id) from lcu_contract_condition_car_model_bonus)+ row_number() over(order by cccm.car_model_id) as contract_condition_car_model_bonus_id,
cccm.contract_condition_car_model_id,
ic.nachlass_L as discount_from,
ic.nachlass_L+0.99 as discount_to,
ic.praemie_L as bonus,
1 as is_default,
GETDATE() as create_date,
1500001 as create_user_id,
GETDATE() as change_date
from lcu_contract_condition_car_model cccm join tcu_import_condition ic on ic.car_model_id = cccm.car_model_id
join lcu_contract_condition cc on cc.contract_condition_id = cccm.contract_condition_id
join lcu_contract_type ct on ct.contract_type_id = cc.contract_type_id
where cccm.create_user_id = 1500001 and cccm.create_date > GETDATE()-0.2
and contract_type_name = 'Kundengruppe "L"'

insert into lcu_contract_condition_car_model_bonus (contract_condition_car_model_bonus_id,contract_condition_car_model_id,discount_from,discount_to,
bonus,is_default,create_date,create_user_id,change_date)
select (select MAX(contract_condition_car_model_bonus_id) from lcu_contract_condition_car_model_bonus)+ row_number() over(order by cccm.car_model_id) as contract_condition_car_model_bonus_id,
cccm.contract_condition_car_model_id,
ic.nachlass_TL as discount_from,
ic.nachlass_TL+0.99 as discount_to,
ic.praemie_TL as bonus,
1 as is_default,
GETDATE() as create_date,
1500001 as create_user_id,
GETDATE() as change_date
from lcu_contract_condition_car_model cccm join tcu_import_condition ic on ic.car_model_id = cccm.car_model_id
join lcu_contract_condition cc on cc.contract_condition_id = cccm.contract_condition_id
join lcu_contract_type ct on ct.contract_type_id = cc.contract_type_id
where cccm.create_user_id = 1500001 and cccm.create_date > GETDATE()-0.2
and contract_type_name = 'Kundengruppe "TL"'

insert into lcu_contract_condition_car_model_bonus (contract_condition_car_model_bonus_id,contract_condition_car_model_id,discount_from,discount_to,
bonus,is_default,create_date,create_user_id,change_date)
select (select MAX(contract_condition_car_model_bonus_id) from lcu_contract_condition_car_model_bonus)+ row_number() over(order by cccm.car_model_id) as contract_condition_car_model_bonus_id,
cccm.contract_condition_car_model_id,
ic.nachlass_XL as discount_from,
ic.nachlass_XL+0.99 as discount_to,
ic.praemie_XL as bonus,
1 as is_default,
GETDATE() as create_date,
1500001 as create_user_id,
GETDATE() as change_date
from lcu_contract_condition_car_model cccm join tcu_import_condition ic on ic.car_model_id = cccm.car_model_id
join lcu_contract_condition cc on cc.contract_condition_id = cccm.contract_condition_id
join lcu_contract_type ct on ct.contract_type_id = cc.contract_type_id
where cccm.create_user_id = 1500001 and cccm.create_date > GETDATE()-0.2
and contract_type_name = 'Kundengruppe "XL"'

insert into lcu_contract_condition_car_model_bonus (contract_condition_car_model_bonus_id,contract_condition_car_model_id,discount_from,discount_to,
bonus,is_default,create_date,create_user_id,change_date)
select (select MAX(contract_condition_car_model_bonus_id) from lcu_contract_condition_car_model_bonus)+ row_number() over(order by cccm.car_model_id) as contract_condition_car_model_bonus_id,
cccm.contract_condition_car_model_id,
ic.nachlass_M as discount_from,
ic.nachlass_M+0.99 as discount_to,
ic.praemie_M as bonus,
1 as is_default,
GETDATE() as create_date,
1500001 as create_user_id,
GETDATE() as change_date
from lcu_contract_condition_car_model cccm join tcu_import_condition ic on ic.car_model_id = cccm.car_model_id
join lcu_contract_condition cc on cc.contract_condition_id = cccm.contract_condition_id
join lcu_contract_type ct on ct.contract_type_id = cc.contract_type_id
where cccm.create_user_id = 1500001 and cccm.create_date > GETDATE()-0.2
and contract_type_name = 'Kundengruppe "M"'

insert into lcu_contract_condition_car_model_bonus (contract_condition_car_model_bonus_id,contract_condition_car_model_id,discount_from,discount_to,
bonus,is_default,create_date,create_user_id,change_date)
select (select MAX(contract_condition_car_model_bonus_id) from lcu_contract_condition_car_model_bonus)+ row_number() over(order by cccm.car_model_id) as contract_condition_car_model_bonus_id,
cccm.contract_condition_car_model_id,
ic.nachlass_S as discount_from,
ic.nachlass_S+0.99 as discount_to,
ic.praemie_S as bonus,
1 as is_default,
GETDATE() as create_date,
1500001 as create_user_id,
GETDATE() as change_date
from lcu_contract_condition_car_model cccm join tcu_import_condition ic on ic.car_model_id = cccm.car_model_id
join lcu_contract_condition cc on cc.contract_condition_id = cccm.contract_condition_id
join lcu_contract_type ct on ct.contract_type_id = cc.contract_type_id
where cccm.create_user_id = 1500001 and cccm.create_date > GETDATE()-0.2
and contract_type_name = 'Small Fleet'


insert into lcu_contract_condition_car_model_bonus (contract_condition_car_model_bonus_id,contract_condition_car_model_id,discount_from,
discount_to,bonus,is_default,create_date,create_user_id,change_date)
select (select MAX(contract_condition_car_model_bonus_id) from lcu_contract_condition_car_model_bonus) + row_number() over(order by cccmb.contract_condition_car_model_bonus_id) as contract_condition_car_model_bonus_id,
cccmb.contract_condition_car_model_id,
0 as discount_from,
cccmb.discount_to - 0.01 as discount_to,
0 as bonus,
0 as is_default,
GETDATE() as create_date,
1500001 as create_user_id,
GETDATE() as change_date
from lcu_contract_condition_car_model_bonus cccmb
where create_user_id = 1500001 and create_date > GETDATE()-0.1 and discount_from <> 0

insert into lcu_contract_condition_car_model_bonus (contract_condition_car_model_bonus_id,contract_condition_car_model_id,discount_from,
discount_to,bonus,is_default,create_date,create_user_id,change_date)
select (select MAX(contract_condition_car_model_bonus_id) from lcu_contract_condition_car_model_bonus) + row_number() over(order by cccmb.contract_condition_car_model_bonus_id) as contract_condition_car_model_bonus_id,
cccmb.contract_condition_car_model_id,
discount_to + 0.01 as discount_from,
99.99 as discount_to,
bonus as bonus,
0 as is_default,
GETDATE() as create_date,
1500001 as create_user_id,
GETDATE() as change_date
from lcu_contract_condition_car_model_bonus cccmb
where create_user_id = 1500001 and create_date > GETDATE()-0.1 and discount_from <> 0

--changing the conditions at current contracts - cutting the validity of previous conditions and setting the new conditions
insert into dcu_contract_period (contract_period_id,contract_id,contract_condition_id,valid_since,valid_until,create_date,create_user_id,change_date)
select (select MAX(contract_period_id) from dcu_contract_period)+ row_number() over(order by cp.contract_condition_id) as contract_period_id,
cp.contract_id,
cc2.contract_condition_id,
cast(convert(nvarchar,(convert(datetime,'2014-04-25',102)),102 )+' 00:00:00.00' as datetime2(3)) as valid_since,
cp.valid_until,
GETDATE() as create_date,
1500001 as create_user_id,
GETDATE() as change_date
from lcu_contract_condition cc join lcu_contract_type ct on cc.contract_type_id = ct.contract_type_id
join dcu_contract_period cp on cp.contract_condition_id = cc.contract_condition_id
join lcu_contract_condition cc2 on cc2.contract_type_id = cc.contract_type_id and cc2.valid_since = '2014-04-25 00:00:00.000'
where cc.valid_since = '2014-01-01 00:00:00.000' and ct.contract_type_group_id > 99
and cc.valid_until = '2014-04-24 23:59:59.999' and cp.valid_until >= '2014-04-25'

update cp set cp.valid_until = cast(convert(nvarchar,(convert(datetime,'2014-04-24',102)),102 )+' 23:59:59.999' as datetime2(3))
from lcu_contract_condition cc join lcu_contract_type ct on cc.contract_type_id = ct.contract_type_id
join dcu_contract_period cp on cp.contract_condition_id = cc.contract_condition_id
where cc.valid_since = '2014-01-01 00:00:00.000' and ct.contract_type_group_id > 99
and cc.valid_until = '2014-04-24 23:59:59.999' and cp.valid_until >= '2014-04-25'

--importing records of the contract for each car line in contract
insert into dcu_contract_car_model_bonus(contract_car_model_bonus_id,contract_period_id,contract_condition_car_model_id,car_count,discount,bonus,
advertising_subsidy,car_model_comment,create_date,create_user_id,change_date,bonus_comment)
select (select MAX(contract_car_model_bonus_id) from dcu_contract_car_model_bonus)+row_number() over(order by ccmb.contract_car_model_bonus_id) as contract_car_model_bonus_id,
cp2.contract_period_id,
cccm2.contract_condition_car_model_id,
ccmb.car_count,
cccmb.discount_from,
cccmb.bonus,
ccmb.advertising_subsidy,
ccmb.car_model_comment,
GETDATE() as create_date,
1500001 as create_user_id,
GETDATE() AS change_date,
ccmb.bonus_comment
from lcu_contract_condition cc join lcu_contract_type ct on cc.contract_type_id = ct.contract_type_id
join dcu_contract_period cp on cp.contract_condition_id = cc.contract_condition_id
join dcu_contract_car_model_bonus ccmb on ccmb.contract_period_id = cp.contract_period_id
join lcu_contract_condition_car_model cccm on cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id
join dcu_contract_period cp2 on cp2.contract_id = cp.contract_id and cp2.valid_since = '2014-04-25 00:00:00.000'
join lcu_contract_condition cc2 on cc2.contract_condition_id = cp2.contract_condition_id
join lcu_contract_condition_car_model cccm2 on cccm2.contract_condition_id = cc2.contract_condition_id  and cccm2.car_model_id = cccm.car_model_id
join lcu_contract_condition_car_model_bonus cccmb on cccmb.contract_condition_car_model_id = cccm2.contract_condition_car_model_id and cccmb.is_default = 1
where cc.valid_since = '2014-01-01 00:00:00.000' and ct.contract_type_group_id > 99
and cc.valid_until = '2014-04-24 23:59:59.999'


insert into dcu_contract_car_model_bonus (contract_car_model_bonus_id,contract_period_id,contract_condition_car_model_id,
car_count,discount,bonus,create_date,change_date)
select distinct row_number() over(order by cp.contract_period_id)
+(select MAX(contract_car_model_bonus_id) from dcu_contract_car_model_bonus),
cp.contract_period_id,
cccm.contract_condition_car_model_id,null, cccmb.discount_from,cccmb.bonus,GETDATE(),getdate()
 from dcu_contract_period cp join lcu_contract_condition cc on cp.contract_condition_id = cc.contract_condition_id
join lcu_contract_condition_car_model cccm on cccm.contract_condition_id =cc.contract_condition_id
join lcu_contract_type ct on ct.contract_type_id = cc.contract_type_id
join lca_car_model cm on cm.car_model_id = cccm.car_model_id
join lcu_contract_condition_car_model_bonus cccmb on cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id
join dcu_contract c on c.contract_id =cp.contract_id
join (select distinct contract_id,contract_type_id from dcu_contract_history )ch on ch.contract_id =c.contract_id
join lcu_contract_type ct2 on ct2.contract_type_id = ch.contract_type_id
where cm.mandant_id=2 and YEAR(c.valid_since) = 2014 and cccmb.is_default = 1 and cccm.active =1
and ct.contract_type_id = ct2.contract_type_id
and not exists(select * from dcu_contract_car_model_bonus where contract_period_id = cp.contract_period_id
and contract_condition_car_model_id = cccmb.contract_condition_car_model_id)
order by cp.contract_period_id

--setting the correct sort order of new conditions - the insert has to modified - case when then...., dependent not only on the car line but also on the time from-to
update cccm2 set cccm2.sort_order = cccm.sort_order
from lcu_contract_condition_car_model cccm join 
lca_car_model cm on cccm.car_model_id = cm.car_model_id
join lcu_contract_condition cc on cc.contract_condition_id = cccm.contract_condition_id and cc.valid_since = '2014-01-01 00:00:00.000'
join lcu_contract_type ct on ct.contract_type_id = cc.contract_type_id  and ct.contract_type_group_id =101 and ct.contract_type_name <> 'SZ'
join lcu_contract_type ct2 on ct.contract_type_group_id = ct2.contract_type_group_id
join lcu_contract_condition cc2 on cc2.contract_type_id = ct2.contract_type_id and cc2.valid_since = '2014-04-25 00:00:00.000'
join lcu_contract_condition_car_model cccm2 on cccm2.contract_condition_id = cc2.contract_condition_id and cccm2.car_model_id = cccm.car_model_id




