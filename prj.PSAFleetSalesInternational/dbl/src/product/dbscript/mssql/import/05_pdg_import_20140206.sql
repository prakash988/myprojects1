--scripts used for the first data import

insert into [lcu_customer_origin]([customer_origin_id],[customer_origin_group_id],[customer_origin_code],
[customer_origin_name],[change_date],[active])
select distinct id_herkunft2+1000000 as customer_origin_id, id_herkunft as customer_origin_group_id, 
id_herkunft2+1000000 as customer_origin_code,
he_name as customer_origin_name,
getdate() as [change_date],
0 as [active]
from fleetsales_20140418..herkunft2 where he_name not in (select customer_origin_name from [lcu_customer_origin])
GO

--lsy_financing_provider
/*import financing provider
solve in next version:
solve run without where condition, cycle, solve the mapping between same providers with different names
*//*
declare @id int
set @id = 1
while @id <2000
begin

insert into [lsy_financing_provider]([financing_provider_id],financing_provider_name,change_date)
select top 1 
@id as [financing_provider_id], 
leasinggeber as financing_provider_name, 
getdate() as change_date 
from fleetsales_20140418..fuhrpark
------------------------------------------------------------------
where not exists (select [financing_provider_name] from [lsy_financing_provider] where leasinggeber=financing_provider_name)
and leasinggeber is not null and leasinggeber not like '' and leasinggeber not like ' '
and not exists (select [financing_provider_name] from [lsy_financing_provider] where @id=financing_provider_id)
-----------------------------------------------------------------
set @id = @id +1
end
GO*/
--lsy_sales_area
/*import sales areas
solve in next version:
solve mapping distrikcts to users - maybe mot here
*/
insert into [lsy_sales_area](sales_area_id,sales_area_code,sales_area_name,change_date,mandant_id,region_id)
select distinct 
(select top 1 id_distrikt from fleetsales_20140418..distrikt where dist_nr = d.dist_nr) as sales_area_id,
d.dist_nr as sales_area_code, 
(select top 1 dist_name from fleetsales_20140418..distrikt where dist_nr = d.dist_nr) as sales_area_name,
getdate() as change_date,
(select mandant_id from lsy_mandant where mandant_code = 'P') as mandant_id,
coalesce((select region_id from lsy_region where (len(dist_nr) = 2 and left(d.dist_nr,1) = region_code) and mandant_id = 1 ),10)
from fleetsales_20140418..distrikt d
where not exists (select * from [lsy_sales_area] where d.dist_nr = sales_area_code
and mandant_id in (select mandant_id from lsy_mandant where mandant_code = 'P'))
GO


insert into [lsy_sales_area](sales_area_id,sales_area_code,sales_area_name,change_date,mandant_id,region_id)
select distinct 
1000001 as sales_area_id,
-1 as sales_area_code, 
'' as sales_area_name,
getdate() as change_date,
(select mandant_id from lsy_mandant where mandant_code = 'P') as mandant_id,
10
GO
--dsy_user
/*import of users,
solve in next version:
duplicity and null values in benutzername and null values at surname and nachname - solve run without where condition*/
declare @idmax int
declare @id int
declare @iduser int
declare @idbenutzer int
set @id = 1
select @idmax = max(id_benutzer)+1 from  fleetsales_20140418..benutzer
while @id<@idmax
begin
select @idbenutzer = id_benutzer+1000000 from fleetsales_20140418..benutzer where id_benutzer = @id
select @iduser = [USER_ID] from dsy_user where [USER_ID] = @idbenutzer

if @iduser is null
	begin
	insert into dsy_user([user_id],login_name,password,first_name,last_name,email,visible,change_date,active)
	select 
	id_benutzer+1000000 as [user_id],
	case when benutzername IS null OR BENUTZERNAME like ''
	or (select COUNT(*) from fleetsales_20140418..benutzer where BENUTZERNAME = b.BENUTZERNAME) >1 
	then coalesce(BENUTZERNAME,'')+' '+cast(id_benutzer AS nvarchar) else benutzername end as login_name,--x
	passwort as password,
	coalesce(vorname,'') as first_name,--x
	coalesce(nachname,'Unbekannt') as last_name,--x
	null as email,
	1 as visible,
	change_date as change_date,
	AKTIV as active
	from fleetsales_20140418..benutzer b
	-----------------------------------------------------------
	where 
	b.id_benutzer = @id 
	END
	set @id = @id + 1
	set @iduser = null
	set @idbenutzer = null
END
GO

--[lsy_dealer_status]
/*INSERT INTO [lsy_dealer_status]
           ([dealer_status_id]
           ,[status_code]
           ,[status_name]
           ,[create_date]
           ,[create_user_id]
           ,[change_date]
           ,[change_user_id])
     VALUES
           (0
           ,0
           ,'inactive'
           ,null
           ,null
           ,getdate()
           ,null)
GO*/

--dsy_dealer
/*import of dealers
solve in next version:
update haupthaendler
*/
declare @idmax int
declare @id int
declare @iddealer int
declare @idhaendler int
set @id = 1
select @idmax = max(id_haendler)+1 from  fleetsales_20140418..haendler
while @id<@idmax
begin

select @idhaendler = id_haendler+1000000 from fleetsales_20140418..haendler where id_haendler = @id
select @iddealer = dealer_id from dsy_dealer where dealer_id = @idhaendler

if @iddealer is null
begin
insert into [dsy_dealer](dealer_id,dealer_number,mandant_id,dealer_name,street,street_number,city,zip,phone,fax,mobile,email,
www,dealer_status_id,sales_area_id,used_car_dealer_type_id,main_dealer_id,is_mandant_dealer,is_owned_by_mandant,change_date,rrdi_number,
sales_contract,service_contract,spare_parts_sales_contract)
select distinct h.id_haendler+1000000 as dealer_id, h.hdl_nr as dealer_number, 
(select mandant_id from lsy_mandant where mandant_code = 'P' ) as mandant_id, 
h.hdl_name as dealer_name,
h.strasse as street, null as street_number, h.ort as city, h.PLZ as zip, h.telefon as phone, h.fax as fax, h.mobil as mobile,
h.email as email, h.www as www, 
case h.aktiv when 1 then 1 when 0 then 2 end as dealer_status_id, 
coalesce((select sales_area_id from lsy_sales_area where sales_area_code = h.dist_nr ),1000001) as sales_area_id, 
case h.status when 1 then 1 when 2 then 2 when 0 then null end as used_car_dealer_type_id,
null as main_dealer_id, 
case h.hdl_nr when '499999' then 1 when '199800' then 1 else 0 end as is_mandant_dealer, 
case when h.hdl_nr like '48%' then 1 else 0 end  as is_owned_by_mandant,
coalesce(h.change_date,getdate()),
coalesce((select top 1 rddi_nummer from [fleetsales_20140418]..[SSO_REFERENCETABLE] where h.HDL_NR = left(rddi_nummer,6)),h.hdl_nr) as rrdi_number,
1 as sales_contract,
0 as service_contract,
0 as spare_parts_sales_contract
from fleetsales_20140418..haendler h
where h.id_haendler = @id and h.AKTIV >0
END
	set @id = @id + 1
	set @idhaendler = null
	set @iddealer = null
END
GO

-------------------
update [dsy_dealer] set main_dealer_id = h4.id_haendler+1000000
from fleetsales_20140418..haendler h1 
join fleetsales_20140418..haendler_pid h2 on h1.hdl_nr = h2.hdl_nr
join fleetsales_20140418..haendler_pid h3 on h2.id_haupthaendler = h3.id_haendler 
join fleetsales_20140418..haendler h4 on h3.hdl_nr = h4.hdl_nr
where [dsy_dealer].dealer_number = h1.hdl_nr
GO



--[esy_sso_user]
insert into [esy_sso_user]([sso_user_id],[user_ident],mandant_id,user_id,first_name,last_name,[rrdi_number],active,change_date)
select sr.id_sso_referencetable+1000000 as  [sso_user_id],
sr.id_sso_benutzer as [user_ident],
(select mandant_id from lsy_mandant where mandant_code = 'P' ) as mandant_id, 
b.id_benutzer+1000000 as user_id,
coalesce(b.vorname,'') as first_name,
coalesce(b.nachname,'') as last_name,
(select top 1 RDDI_NUMMER from fleetsales_20140418..sso_referencetable where id_benutzer = sr.id_benutzer) as [rrdi_number],
sr.aktiv as active,
GETDATE() as change_date
from fleetsales_20140418..sso_referencetable sr join fleetsales_20140418..benutzer b on sr.id_benutzer = b.id_benutzer
GO
 

--dsy_dealer_person
/*import of dealer person
solve in next version:
solve job positions if there are some more, null values and length at vorname and name and length at telefon, solve run without where condition,
solve the multiplicity of id_verkaufer x ID_BENUTZER--x
*/
declare @idmax int
declare @id int
declare @iddealerperson int
declare @idhaendlerperson int
set @id = 1
select @idmax = max(id_verkaufer)+1 from  fleetsales_20140418..verkaufer
while @id<@idmax
begin

select @idhaendlerperson = id_verkaufer+1000000 from fleetsales_20140418..verkaufer where id_verkaufer = @id
select @iddealerperson = dealer_person_id from dsy_dealer_person where dealer_person_id = @idhaendlerperson

if @iddealerperson is null
begin
insert into dsy_dealer_person(dealer_person_id,dealer_id,salutation_id,first_name,
last_name,email,phone,mobile,job_id,active,change_date,sso_user_id,create_date)
select distinct 
v.id_verkaufer+1000000 as dealer_person_id,
v.id_haendler+1000000 as dealer_id, 
v.id_anrede as salutation_id,
left(coalesce(v.vorname,''),30) as first_name, --x
coalesce(v.name,'') as last_name, --x
v.email as email, 
left(v.telefon,20) as phone, --x
v.mobil as mobile, 
case when p.po_name like '%Vertriebsleiter%' then (select job_id from [lsy_job] where job_name like 'Vertriebsleiter' )
	when p.po_name like '%Verkaufsleiter%' then (select job_id from [lsy_job] where job_name like 'Verkaufsleiter' )
	when p.po_name like '%Disponent%' then (select job_id from [lsy_job] where job_name like 'Disponent' )
	when p.po_name like '%Geschäftsführer%' then (select job_id from [lsy_job] where job_name like 'Geschäftsführer' )
	when p.po_name like '%Verkäufer%' then (select job_id from [lsy_job] where job_name like 'Verkäufer' )
	else (select job_id from [lsy_job] where job_name like 'Sonstiges' ) end as job_id,--x
v.aktiv as active, 
coalesce(v.change_date,getdate()) as change_date,
(select top 1 id_sso_referencetable+1000000 from fleetsales_20140418..verkaufer v1 
join fleetsales_20140418..benutzer b1 on v1.id_verkaufer = b1.id_verkaufer join
fleetsales_20140418..sso_referencetable rt on b1.id_benutzer = rt.id_benutzer
  where v1.id_verkaufer=v.id_verkaufer order by [ID_SSO_BENUTZER] desc) as sso_user_id,
  v.create_date
from fleetsales_20140418..verkaufer v left join fleetsales_20140418..benutzer b on v.id_verkaufer = b.id_verkaufer
left join fleetsales_20140418..position p on p.id_position = v.id_position 
----------------------------------------------------------------------------------------
where 
v.id_verkaufer = @id and v.ID_HAENDLER+1000000 in (select dealer_id from dsy_dealer)
END
	set @id = @id + 1
	set @idhaendlerperson = null
	set @iddealerperson = null
END
GO



--dcu_customer
/*import customer person
solve in next version:
more fields for telefon in source database, length of telefon, telefax, implement customer_branch_id, solve main_customer_id issue - update after insert,
solve non numeric value of WERT -> privat_vehicle_lifetime, solve annual_private_vehicle_mileage, solve financing_provider_id,
solve run without where condition
*/
/*declare @idmax int
declare @id int
declare @idcustomer int
declare @idkunde int

set @id = 1
select @idmax = max(id_kunde)+1 from  fleetsales_20140418..kunde
while @id<@idmax
begin


select @idkunde = id_kunde+1000000 from fleetsales_20140418..kunde where id_kunde = @id
select @idcustomer = customer_id from dcu_customer where customer_id = @idkunde

if @idcustomer is null
begin*/
insert into [dcu_customer](customer_id,dealer_id,
responsible_dealer_person_id,
preferred_sales_area_id,business_customer_number,
customer_name,street,city,zip,phone,fax,email,www,customer_type,customer_buy_phase_state,customer_care_type,customer_classification_id,
customer_origin_id,customer_branch_id,employee_count,master_customer_id,
--external_customer_ident,
private_vehicle_lifetime,
annual_private_vehicle_mileage,vehicle_annual_demand,vehicle_annual_demand_for_mandant,financing_type_id,financing_provider_id,change_date,
[create_date],[create_user_id],[change_user_id],
[customer_dealer_access_type],no_email_reason,email_support_type)
select distinct 
k.id_kunde+1000000 as customer_id, 
coalesce(k.id_haendler+1000000,1000365) as dealer_id,
k.id_verkaufer+1000000 as responsible_dealer_person_id,
(select sales_area_id from lsy_sales_area where sales_area_code = k.dist_nr ) as preferred_sales_area_id,
k.bk_nummer as business_customer_number,
coalesce(k.firmname,'') as customer_name, 
k.strasse as street, 
k.ort as city,
k.plz as zip, 
left(k.telefon,20) as phone,/*více telefonù*/ --x
left(k.telefax,20) as fax,--x
k.email as email, 
k.www as www, 
case when kt.kt_name in ('Kunde','KFP-Kunde') then 'C' when kt.kt_name like 'Interessent' then 'P' when kt.kt_name like 'Ex-Kunde' then 'F' 
when kt.kt_name like 'Ex-Interessent' then 'E' else 'P' end as customer_type,
case when i.in_name like 'frei' then 'F' when i.in_name like 'kalt' then 'C' when i.in_name like 'warm' then 'W' 
when i.in_name like 'heiß' then 'H' else 'U' end as customer_buy_phase_state,
case when k.[ID_BETREUUNG2] = 2 then 'K' else 'D' end as customer_care_type,--D,K--bezeichnung
case when k.[ID_BETREUUNG2] = 2 then 1 else null end as customer_classification_id,
coalesce((select customer_origin_id from [lcu_customer_origin] o where h2.he_name like o.customer_origin_name
and o.customer_origin_id < 10000),310) as customer_origin_id,
(select top 1 customer_branch_id from [lcu_customer_branch] where customer_branch_name = br.br_name_new
and br.br_combo = 1) as customer_branch_id, --x
k.mitarb_anzahl as employee_count, 
null as master_customer_id,--foreign_key
--k.urn as external_customer_ident, 
(select WERT from [fleetsales_20140418]..[KUNDE_WECHSELINTERVALL] kw where id_wechselintervall = 2 and kw.id_kunde = k.id_kunde
and isnumeric(wert)=1 and wert not like '%,%' and wert not like '%.%') as privat_vehicle_lifetime,
--(select replace(WERT,'','.') from [fleetsales_20140418]..[KUNDE_WECHSELINTERVALL] kw where id_wechselintervall = 2 and kw.id_kunde = k.id_kunde) as privat_vehicle_lifetime, --x
replace(fu.[LAUFLEISTUNG],'','.') as annual_private_vehicle_mileage, --x
fu.[JAHRESBEDARF] as vehicle_annual_demand,
fu.potenzial as vehicle_annual_demand_for_mandant, 
fi.id_finanzart as financing_type_id, 
(select top 1 [financing_provider_id] from [lsy_financing_provider] where fu.leasinggeber like [financing_provider_name] and mandant_id = 1 ) as financing_provider_id,--leasing_gebber
coalesce(k.change_date,getdate()) as change_date,
k.create_date as [create_date],
k.create_user as [create_user_id],
k.change_user as [change_user_id],
case when k.freigabe_fur_handler = 1 then 'A' else 'N' end as [customer_dealer_access_type],
case when k.email is null then 'N' else null end as no_email_reason,
case when k.email is null then null else 'N' end as email_support_tzpe
from fleetsales_20140418..kunde k 
left join fleetsales_20140418..kundentyp kt on kt.id_kundentyp = k.id_kundentyp left join fleetsales_20140418..interesse i on i.id_interesse = k.id_interesse
left join fleetsales_20140418..fuhrpark fu on fu.id_kunde = k.id_kunde 
left join fleetsales_20140418..finanzart fi on fi.id_finanzart = fu.id_finanzart left join fleetsales_20140418..herkunft2 h2 on k.id_herkunft2 = h2.id_herkunft2
left join fleetsales_20140418..branche br on k.id_branche = br.id_branche
where (k.ID_HAENDLER +1000000 in (select dealer_id from dsy_dealer) or k.ID_HAENDLER is null)
and k.FIRMNAME is not null and k.FIRMNAME not like 'SMS' and LEN(FIRMNAME) >1
----------------------------------------------------------------------------------------------------
/*where   k.id_kunde = @id 
END
	set @id = @id + 1
	set @idkunde = null
	set @idcustomer = null 'R', 'C'))
END
GO*/
 GO
 
 insert into [dcu_customer](customer_id,dealer_id,
responsible_dealer_person_id,
preferred_sales_area_id,business_customer_number,
customer_name,street,city,zip,phone,fax,email,www,customer_type,customer_buy_phase_state,customer_care_type,customer_classification_id,
customer_origin_id,customer_branch_id,employee_count,master_customer_id,
--external_customer_ident,
private_vehicle_lifetime,
annual_private_vehicle_mileage,vehicle_annual_demand,vehicle_annual_demand_for_mandant,financing_type_id,financing_provider_id,change_date,
[create_date],[create_user_id],[change_user_id],
[customer_dealer_access_type],no_email_reason,email_support_type)
select distinct 
k.id_kunde+1000000 as customer_id, 
case when k.ID_HAENDLER IN (193,248) then 1000001 else 1000365 end as dealer_id,
null as responsible_dealer_person_id,
(select sales_area_id from lsy_sales_area where sales_area_code = k.dist_nr ) as preferred_sales_area_id,
k.bk_nummer as business_customer_number,
coalesce(k.firmname,'') as customer_name, 
k.strasse as street, 
k.ort as city,
k.plz as zip, 
left(k.telefon,20) as phone,/*více telefonù*/ --x
left(k.telefax,20) as fax,--x
k.email as email, 
k.www as www, 
case when kt.kt_name in ('Kunde','KFP-Kunde') then 'C' when kt.kt_name like 'Interessent' then 'P' when kt.kt_name like 'Ex-Kunde' then 'F' 
when kt.kt_name like 'Ex-Interessent' then 'E' else 'P' end as customer_type,
case when i.in_name like 'frei' then 'F' when i.in_name like 'kalt' then 'C' when i.in_name like 'warm' then 'W' 
when i.in_name like 'heiß' then 'H' else 'U' end as customer_buy_phase_state,
case when k.[ID_BETREUUNG2] = 2 then 'K' else 'D' end as customer_care_type,--D,K--bezeichnung
case when k.[ID_BETREUUNG2] = 2 then 1 else null end as customer_classification_id,
coalesce((select customer_origin_id from [lcu_customer_origin] o where h2.he_name like o.customer_origin_name
and o.customer_origin_id < 10000),310) as customer_origin_id,
(select top 1 customer_branch_id from [lcu_customer_branch] where customer_branch_name = br.br_name_new
and br.br_combo = 1) as customer_branch_id, --x
k.mitarb_anzahl as employee_count, 
null as master_customer_id,--foreign_key
--k.urn as external_customer_ident, 
(select WERT from [fleetsales_20140418]..[KUNDE_WECHSELINTERVALL] kw where id_wechselintervall = 2 and kw.id_kunde = k.id_kunde
and isnumeric(wert)=1 and wert not like '%,%' and wert not like '%.%') as privat_vehicle_lifetime,
--(select replace(WERT,'','.') from [fleetsales_20140418]..[KUNDE_WECHSELINTERVALL] kw where id_wechselintervall = 2 and kw.id_kunde = k.id_kunde) as privat_vehicle_lifetime, --x
replace(fu.[LAUFLEISTUNG],'','.') as annual_private_vehicle_mileage, --x
fu.[JAHRESBEDARF] as vehicle_annual_demand,
fu.potenzial as vehicle_annual_demand_for_mandant, 
fi.id_finanzart as financing_type_id, 
(select top 1 [financing_provider_id] from [lsy_financing_provider] where fu.leasinggeber like [financing_provider_name] ) as financing_provider_id,--leasing_gebber
coalesce(k.change_date,getdate()) as change_date,
k.create_date as [create_date],
k.create_user as [create_user_id],
k.change_user as [change_user_id],
case when k.freigabe_fur_handler = 1 then 'A' else 'N' end as [customer_dealer_access_type],
case when k.email is null then 'N' else null end as no_email_reason,
case when k.email is null then null else 'N' end as email_support_tzpe
from fleetsales_20140418..kunde k 
left join fleetsales_20140418..kundentyp kt on kt.id_kundentyp = k.id_kundentyp left join fleetsales_20140418..interesse i on i.id_interesse = k.id_interesse
left join fleetsales_20140418..fuhrpark fu on fu.id_kunde = k.id_kunde 
left join fleetsales_20140418..finanzart fi on fi.id_finanzart = fu.id_finanzart left join fleetsales_20140418..herkunft2 h2 on k.id_herkunft2 = h2.id_herkunft2
left join fleetsales_20140418..branche br on k.id_branche = br.id_branche
where k.ID_HAENDLER in (190,193,248,948) and k.id_kundentyp in (1,5)
and k.FIRMNAME is not null and k.FIRMNAME not like 'SMS' and LEN(FIRMNAME) >1
GO 

 
update [dcu_customer] set master_customer_id = k.id_hauptkunde+1000000
from fleetsales_20140418..kunde k 
where k.id_kunde+1000000 = [dcu_customer].customer_id
and k.id_hauptkunde+1000000 in (select id_kunde+1000000 from fleetsales_20140418..kunde)
and k.id_hauptkunde+1000000 in (select customer_id from [dcu_customer])
GO

update [dcu_customer]
  set   [create_date]= k.create_date,
  [create_user_id]=k.create_user+1000000,
 [change_user_id]=k.change_user +1000000
from fleetsales_20140418..KUNDE k
where [dcu_customer].customer_id = k.ID_KUNDE + 1000000
GO

--dcu_customer_person
/*import customer person
solve in next version:
solve salutation_id, null values and length of first_name and last_name, length of business_phone, private_phone, mobile, telefax
solve run without where condition, assure of is_driver
*/

/*declare @idmax int
declare @id int
declare @idcustomerperson int
declare @idkundeperson int
set @id = 1
select @idmax = max(id_mitarbeiter)+1 from  fleetsales_20140418..mitarbeiter
while @id<@idmax
begin

select @idkundeperson = id_mitarbeiter+1000000 from fleetsales_20140418..mitarbeiter where id_mitarbeiter = @id
select @idcustomerperson = customer_person_id from dcu_customer_person where customer_person_id = @idkundeperson

if @idcustomerperson is null
begin*/
insert into dcu_customer_person(customer_person_id,customer_id,salutation_id,job_name,
title,first_name,last_name,street,city,zip,birthday,business_phone,private_phone,mobile,fax,email,last_consent_to_personal_data_processing_id,
is_main,is_driver,active,comment,change_date,no_email_reason,email_support_type,create_date,create_user_id,[email_changed_by],[email_changed_at])
select distinct 
m.id_mitarbeiter+1000000 as customer_person_id, 
k.id_kunde+1000000 as customer_id, 
case when m.id_anrede = 3 then null else m.id_anrede end as salutation_id,--x
coalesce(p.po_name,m.position) as job_name, 
m.titel as title, 
coalesce(left(m.vorname,30),'') as first_name, --x
coalesce(m.name,'') as last_name, --x
m.strasse as street, 
m.ort as city,
m.plz as zip, 
m.geburt_datum as birthday, 
left(m.telefon,20) as business_phone, --x
left(m.telefon3,20) as private_phone, --x
left(m.telefon2,20) as mobile,--x
left(m.telefax,20) as fax, --x
m.email as email, 
null as last_consent_to_personal_data_processing_id,
case when m.id_mitarbeiter  IN(select top 1 id_mitarbeiter from fleetsales_20140418..mitarbeiter
where m.id_kunde = id_kunde and haupt = 1) then 1 else 0 end as is_main, 
case when m.dw_fahrer= 1 then 1 when m.dw_fahrer=0 then 0 when m.dw_fahrer is null then 0 end as is_driver,--x
 m.aktiv as active, 
 m.bemerkung as comment, 
 m.change_date as change_date,
 case when m.email is null and m.EMAIL_GRUND = 1 then 'N' 
	when m.email is null and m.EMAIL_GRUND = 2 then 'G' 
	when m.email is null and m.EMAIL_GRUND is null then 'N' 
 else null end as no_email_reason,
case when m.email is null then null when m.EMAIL_KONTAKT = 2 then 'C'
when m.EMAIL_KONTAKT = 1 then 'R' else 'N' end as email_support_type,
m.create_date as create_date,
m.create_user+1000000 as create_user,
null as [email_changed_by],
null as [email_changed_at]
from fleetsales_20140418..kunde k join fleetsales_20140418..mitarbeiter m on k.id_kunde = m.id_kunde
left join fleetsales_20140418..position p on p.id_position = m.id_position
where m.ID_KUNDE + 1000000 in (select customer_id from dcu_customer)
----------------------------------------------------------------------------------------------------
/*where  m.id_mitarbeiter = @id 
END
	set @id = @id + 1
	set @idkundeperson = null
	set @idcustomerperson = null
	
END*/
GO

update cp set [email_changed_by] = coalesce(m.change_user+1000000,m.create_user+1000000),[email_changed_at] = coalesce(m.change_date,m.create_date,getdate())
from dcu_customer_person cp left join fleetsales_20140418..mitarbeiter m on m.ID_MITARBEITER +1000000 = cp.customer_person_id
and coalesce(m.change_user,m.create_user) in (select id_benutzer from fleetsales_20140418..benutzer)
where m.EMAIL_KONTAKT in (0,1,2) and m.EMAIL is not null
GO

update cp set [email_changed_by] = 1000001,[email_changed_at] = coalesce(m.change_date,m.create_date,getdate())
from dcu_customer_person cp left join fleetsales_20140418..mitarbeiter m on m.ID_MITARBEITER +1000000 = cp.customer_person_id
and coalesce(m.change_user,m.create_user) not in (select id_benutzer from fleetsales_20140418..benutzer)
where m.EMAIL_KONTAKT in (0,1,2) and m.EMAIL is not null
GO
/*
update cp set email_support_type = case when m.email is null then null when m.EMAIL_KONTAKT = 2 then 'C'
when m.EMAIL_KONTAKT = 1 then 'R' else 'N' end
from dcu_customer_person cp join fleetsales_20140418..mitarbeiter m on m.ID_MITARBEITER +1000000 = cp.customer_person_id
where cp.email_support_type is not null

GO*/
--[dcu_consent_to_personal_data_processing]
insert into [dcu_consent_to_personal_data_processing]([consent_to_personal_data_processing_id],
    [customer_person_id],[consent_given],[email_not_allowed],[change_date],consent_changed_at,consent_changed_by,phone_not_allowed,
    mobile_not_allowed,post_not_allowed,undeliverable_address,market_research_not_allowed,incorrect_address,customer_person_deceased)
    select ID_MITARBEITER +1000000 as [consent_to_personal_data_processing_id],
    ID_MITARBEITER + 1000000 as [customer_person_id],
    case when EINWILLIGUNG is not null then EINWILLIGUNG else 0 end as [consent_given],
    case email_kontakt when 1 then 0 when 2 then 0 when 0 then 1 else 0 end as [email_not_allowed],
    coalesce(CHANGE_DATE,getdate()) as [change_date],
    GETDATE() as consent_changed_at,
    coalesce((select coalesce(CHANGE_USER+1000000,create_user+1000000) from fleetsales_20140418..MITARBEITER where coalesce(CHANGE_USER+1000000,create_user+1000000)
    in (select USER_ID from dsy_user) and ID_MITARBEITER = m.id_mitarbeiter),1000001) as consent_changed_by,
    0 as phone_not_allowed,
    0 as mobile_not_allowed,
    0 as post_not_allowed,
    0 as undeliverable_address,
    0 as market_research_not_allowed,
    0 as incorrect_address,
    0 as customer_person_deceased
    from fleetsales_20140418..MITARBEITER m
    where (EINWILLIGUNG is not null or EMAIL_KONTAKT = 0)
    and ID_MITARBEITER+1000000 in (select customer_person_id from [dcu_customer_person] )
GO

 update [dcu_customer_person]
    set [last_consent_to_personal_data_processing_id] = c.customer_person_id
    from [dcu_consent_to_personal_data_processing] c
    where [dcu_customer_person].customer_person_id = c.[consent_to_personal_data_processing_id]
    GO

--dco_contact
/*import customer contacts
solve in next version:
assure of contact_type, solve contact_category_id, assure of contact_start date and contact_end_date
solve run without where condition
*//*declare @idmax int
declare @id int
declare @idcontact int
declare @idkontakt int
declare @xparamid int
set @id = 1
select @idmax = 10000+1 from  fleetsales_20140418..kontakt

declare qm_cursor cursor LOCAL for
	select distinct id_kontakt
		from fleetsales_20140418..kontakt
		order by id_kontakt
  open qm_cursor
  fetch next from qm_cursor into @xparamid

while (@@fetch_status = 0)--@id<@idmax
begin

select @idkontakt = id_kontakt+1000000 from fleetsales_20140418..kontakt where id_kontakt = @xparamid
select @idcontact = contact_id from dco_contact where contact_id = @idkontakt

if @idcontact is null
begin*/
insert into dco_contact(contact_id,dealer_id,customer_id,contact_state,contact_type,contact_category_id,
contact_start_date,contact_end_date,contact_created_by,contact_created_at,responsible_user_id,is_confidential,[create_user_id])
select distinct 
ko.id_kontakt+1000000 as contact_id,
null as dealer_id, 
ko.id_kunde+1000000  as customer_id,
case ko.kontaktstatus when 0 then 'P' else 'C' end as contact_state,
case kr.ka_name when 'Telefon' then 'P' when 'e-mail' then 'E' when 'Persönlich vor Ort' then 'R' when 'Persönlich im Autohaus' then 'D' else 'O' end as contact_type, --x
coalesce((select contact_category_id from [dco_contact_category] where ka.ku_name = contact_category_name and 
mandant_id = (select mandant_id from lsy_mandant where mandant_code = 'P' )),91) as contact_category_id, --x
convert(datetime,ko.kontaktdatum,111)+coalesce(convert(datetime, ko.kontakt_von,114),convert(datetime,'00:00:00',114)) as contact_start_date, --x,
convert(datetime,ko.kontaktdatum,111)+coalesce(convert(datetime, ko.kontakt_bis,114),convert(datetime,'00:00:00',114)) as contact_end_date,--x
case when ko.create_user in (select id_benutzer from fleetsales_20140418..benutzer) then ko.create_user+1000000 else ko.id_benutzer+1000000 end as contact_created_by, 
ko.create_date as contact_created_at, 
ko.id_benutzer+1000000 as responsible_user_id,
ko.LOCKED as is_confidential,
case when ko.create_user in (select id_benutzer from fleetsales_20140418..benutzer) then ko.create_user+1000000 else ko.id_benutzer+1000000 end as create_user_id
from fleetsales_20140418..kontakt ko left join fleetsales_20140418..benutzer b on ko.id_benutzer = b.id_benutzer left join fleetsales_20140418..verkaufer v on v.id_verkaufer = b.id_verkaufer
join fleetsales_20140418..kunde k on ko.id_kunde = k.id_kunde left join fleetsales_20140418..kontaktaufgabe ka on ko.id_kontaktaufgabe = ka.id_kontaktaufgabe
left join fleetsales_20140418..kontaktart kr on kr.id_kontaktart = ko.id_kontaktart
join fleetsales_20140418..benutzer b2 on ko.CREATE_USER = b2.id_benutzer
where ko.ID_KUNDE + 1000000 in (select customer_id from dcu_customer) and 
 (((b2.ZUGRIFF in (40,32,104,8) and ko.CREATE_USER = ko.ID_BENUTZER and year(ko.KONTAKTDATUM) > 2011
 and ko.KONTAKTSTATUS = 0)
 or
 ((b2.ZUGRIFF in (4,16) or b2.ID_BENUTZER <> 2572) and ko.CREATE_DATE > GETDATE()-90 and ko.KONTAKTSTATUS = 0
 and not exists (select * from fleetsales_20140418..KONTAKT where ID_KUNDE = ko.ID_KUNDE and KONTAKTSTATUS = 1 and ko.KONTAKTDATUM<KONTAKTDATUM)))
 or (year(ko.KONTAKTDATUM) > 2008 and KONTAKTSTATUS = 1))
-------------------------------------------------------------------------------
/*where ko.id_kontakt = @xparamid 
END
	set @id = @id + 1
	set @idcontact = null
	set @idkontakt = null
fetch next from qm_cursor into @xparamid
  end--end of while

  close qm_cursor
  deallocate qm_cursor*/
GO


--dco_contact
/*import dealer contacts
solve in next version:
assure of contact_type, solve contact_category_id, assure of contact_start date and contact_end_date
solve run without where condition
*/

/*declare @idmax int
declare @id int
declare @idcontact int
declare @idkontakt int
set @id = 1
select @idmax = max(id_haendler_kontakt)+1 from  fleetsales_20140418..haendler_kontakt
while @id<@idmax
begin

select @idkontakt = id_haendler_kontakt+1400000 from fleetsales_20140418..haendler_kontakt where id_haendler_kontakt = @id
select @idcontact = contact_id from dco_contact where contact_id = @idkontakt

if @idcontact is null
begin*/
insert into dco_contact(contact_id,dealer_id,customer_id,contact_state,contact_type,contact_category_id,
contact_start_date,contact_end_date,contact_created_by,contact_created_at,responsible_user_id,is_confidential,change_date,[create_user_id])
select distinct 
ko.id_haendler_kontakt+1400000 as contact_id,
ko.id_haendler+1000000 as dealer_id, 
null  as customer_id,
case ko.kontaktstatus when 0 then 'P' else 'C' end as contact_state,
case kr.ka_name when 'Telefon' then 'P' when 'e-mail' then 'E' when 'Persönlich vor Ort' then 'R' when 'Persönlich im Autohaus' then 'D' else 'O' end as contact_type, --x
coalesce((select contact_category_id from [dco_contact_category] where ka.ku_name = contact_category_name and 
mandant_id = (select mandant_id from lsy_mandant where mandant_code = 'P' )),91) as contact_category_id, --x
convert(datetime,ko.kontaktdatum,111)+coalesce(convert(datetime, ko.kontakt_von,114),convert(datetime,'00:00:00',114)) as contact_start_date, --x,
convert(datetime,ko.kontaktdatum,111)+coalesce(convert(datetime, ko.kontakt_bis,114),convert(datetime,'00:00:00',114)) as contact_end_date,--x
ko.create_user+1000000 as contact_created_by, 
ko.create_date as contact_created_at, 
ko.id_benutzer+1000000 as responsible_user_id,
0 as is_confidential,
GETDATE() as change_date,
ko.create_user+1000000 as [create_user_id]
from fleetsales_20140418..haendler_kontakt ko left join fleetsales_20140418..benutzer b on ko.id_benutzer = b.id_benutzer 
left join fleetsales_20140418..verkaufer v on v.id_verkaufer = b.id_verkaufer
left join fleetsales_20140418..kontaktaufgabe ka on ko.id_kontaktaufgabe = ka.id_kontaktaufgabe
left join fleetsales_20140418..kontaktart kr on kr.id_kontaktart = ko.id_kontaktart
join fleetsales_20140418..benutzer b2 on ko.CREATE_USER = b2.id_benutzer
where ko.ID_HAENDLER + 1000000 in (select dealer_id from dsy_dealer) and 
(((b2.ZUGRIFF in (40,32,104,8) and ko.CREATE_USER = ko.ID_BENUTZER and year(ko.KONTAKTDATUM) > 2011
 and ko.KONTAKTSTATUS = 0)
 or
 ((b2.ZUGRIFF in (4,16) or b2.ID_BENUTZER <> 2572) and ko.CREATE_DATE > GETDATE()-90 and ko.KONTAKTSTATUS = 0
 and not exists (select * from fleetsales_20140418..haendler_KONTAKT where ID_HAENDLER = ko.ID_HAENDLER and KONTAKTSTATUS = 1 and ko.KONTAKTDATUM<KONTAKTDATUM)))
 or (year(ko.KONTAKTDATUM) > 2008 and KONTAKTSTATUS = 1))
-------------------------------------------------------------------------------------
/*where  ko.id_haendler_kontakt = @id 
END
	set @id = @id + 1
	set @idkontakt = null
	set @idcontact = null
END*/
GO
--dcu_customer_vehicle_segment
/*import customer vehicle segment
solve in next version:
solve unique customer_id + vehicle_segment_id 
solve run without where condition
*/

/*declare @idmax int
declare @id int
declare @idvehiclesegment int
declare @idkundesegment int
set @id = 1
select @idmax = max(id_kunde_segment)+1 from  fleetsales_20140418..kunde_segment
while @id<@idmax
begin

select @idkundesegment = id_kunde_segment+1000000 from fleetsales_20140418..kunde_segment where id_kunde_segment = @id
select @idvehiclesegment = customer_vehicle_segment_id from [dcu_customer_vehicle_segment] where customer_vehicle_segment_id = @idkundesegment

if @idvehiclesegment is null
begin*/
insert into [dcu_customer_vehicle_segment](customer_vehicle_segment_id,vehicle_segment_id,
customer_id,total_vehicle_count,mandant_vehicle_count,change_date,create_date,change_user_id,create_user_id)
select distinct 
ks.id_kunde_segment+1000000 as customer_vehicle_segment_id,
(select top 1 vehicle_segment_id from lca_vehicle_segment where s.seg_name = vehicle_segment_name 
and s.seg_description = vehicle_segment_description
and mandant_id = (select mandant_id from lsy_mandant where mandant_code = 'P' )) as vehicle_segment_id, --x

ks.id_kunde+1000000 as customer_id,
ks.bestand_alle_marken as total_vehicle_count, 
ks.bestand_peugeot as mandant_vehicle_count,
ks.change_date as change_date,
ks.create_date as create_date,
ks.change_user+1000000 as change_user_id,
ks.create_user+1000000 as create_user_id
from [fleetsales_20140418]..[KUNDE_SEGMENT] ks join [fleetsales_20140418]..segment s on ks.id_segment = s.id_segment
----------------------------------------------------------------------------------------------------------------------
where (select top 1 vehicle_segment_id from lca_vehicle_segment where s.seg_name = vehicle_segment_name
and s.seg_description = vehicle_segment_description 
and mandant_id in (select mandant_id from lsy_mandant where mandant_code = 'P' )) is not null--x
and s.seg_aktiv = 1 and ks.ID_KUNDE_SEGMENT in (select top 1 ID_KUNDE_SEGMENT from [fleetsales_20140418]..[KUNDE_SEGMENT] where (ks.ID_SEGMENT = ID_SEGMENT or (ks.ID_SEGMENT in (6,12) and ID_SEGMENT in(6,12)))
and ks.ID_KUNDE = ID_KUNDE and id_segment in(select ID_SEGMENT from [fleetsales_20140418]..segment where SEG_AKTIV = 1) order by CREATE_DATE desc)
and ks.ID_KUNDE+1000000 in (select customer_id from dcu_customer)

/*and ks.id_kunde_segment = @id 
END
	set @id = @id + 1
	set @idvehiclesegment = null
	set @idkundesegment = null
END*/
GO



--dcu_customer_vehicle_segment
/*import customer vehicle segment for TOTAL segment
solve in next version:
solve unique customer_id
solve run without where condition
*/
declare @idmax int
declare @id int
declare @idtotalsegment int
declare @idgesamtsegment int
set @id = 1
select @idmax = max(id_SEGMENT_GESAMTZAHL)+1 from  [fleetsales_20140418]..SEGMENT_GESAMTZAHL
while @id<@idmax
begin

select @idgesamtsegment = id_SEGMENT_GESAMTZAHL+1200000 from [fleetsales_20140418]..SEGMENT_GESAMTZAHL where id_SEGMENT_GESAMTZAHL = @id
select @idtotalsegment = customer_vehicle_segment_id from [dcu_customer_vehicle_segment] where customer_vehicle_segment_id = @idgesamtsegment

if @idtotalsegment is null
begin
insert into [dcu_customer_vehicle_segment](customer_vehicle_segment_id,customer_id,vehicle_segment_id,
total_vehicle_count,mandant_vehicle_count,change_date,create_date,change_user_id,create_user_id)
select distinct 
id_segment_gesamtzahl+1200000 as customer_vehicle_segment_id,--x
sg.id_kunde+1000000 as customer_id,
(select top 1 vehicle_segment_id from lca_vehicle_segment where vehicle_segment_code like 'TOTAL' 
and mandant_id = (select mandant_id from lsy_mandant where mandant_code = 'P' )) as vehicle_segment_id, 
 GESAMTZAHL_ALLE as total_vehicle_count,--x
sg.GESAMTZAHL_PEUGEOT as mandant_vehicle_count,
sg.change_date as change_date,
sg.create_date as create_date,
sg.change_user+1000000 as change_user_id,
sg.create_user+1000000 as create_user_id
from [fleetsales_20140418]..[SEGMENT_GESAMTZAHL] sg
where sg.ID_SEGMENT_GESAMTZAHL in (select top 1 ID_SEGMENT_GESAMTZAHL from [fleetsales_20140418]..[SEGMENT_GESAMTZAHL] where sg.ID_KUNDE = ID_KUNDE
order by CREATE_DATE desc) and
sg.id_SEGMENT_GESAMTZAHL = @id 
and sg.ID_KUNDE+1000000 in (select customer_id from dcu_customer)
END
	set @id = @id + 1
	set @idtotalsegment = null
	set @idgesamtsegment = null
END
GO


--dsy_user_role
/*import user roles
solve in next version:
solve where condition, user_role_definition_id - mapping from old DB, solve one role for mandant
*/
declare @idmax int
declare @id int
declare @idrole int
declare @iduser int
declare @idbenutzer int
set @id = 1
set @idrole =1000001
select @idmax = max(id_benutzer)+1 from  fleetsales_20140418..benutzer
while @id<@idmax
begin

select @idbenutzer = id_benutzer+1000000 from fleetsales_20140418..benutzer where id_benutzer = @id
select @iduser = user_id from dsy_user_role where user_id = @idbenutzer

if @iduser is null
begin
insert into dsy_user_role ([user_role_id],[user_id],[user_role_def_id],mandant_id,change_date)
select top 1 @idrole as user_role_def_id, 
b.id_benutzer+1000000 as [user_id],
case 
 when b.zugriff&65535 >0 and b.zugriff = 65535 then 1
 when zugriff&16 >0 and zugriff = 16 --and rbm = 1 and aktiv = 1  
 then 4
 when b.zugriff&63 >0 and b.zugriff = 63 then 2
 when b.zugriff&104 >0 and b.zugriff = 104 then 8
 when b.zugriff&85 >0 and b.zugriff = 85 then 6
  when b.zugriff&72 >0 and b.zugriff = 72 then 8
 --when b.zugriff&32 >0 and b.zugriff >= 32 then 10
 when b.zugriff&40 >0 and b.zugriff = 40 then 9
 when b.zugriff&8 >0 and b.zugriff = 8 then 9
 when b.zugriff&4 >0 and b.zugriff = 4 then 7
 when b.zugriff&2 >0 and b.zugriff = 2 then 3
 when b.zugriff&32 >0 and b.zugriff = 32 then 10
 when b.zugriff&1 >0 and b.zugriff = 1 and benutzername like 'Astron' then 7 
 when b.zugriff&1 >0 and b.zugriff = 1 then 6 
 end as [user_role_def_id],--x
(select mandant_id from lsy_mandant where mandant_code = 'P' ) as mandant_id,
getdate() as change_date
from fleetsales_20140418..benutzer b
--------------------------------------
where id_benutzer+1000000 not in (select [user_id] from dsy_user_role)
and b.id_benutzer = @id 
if @idbenutzer = @id+1000000 begin
set @idrole = @idrole +1 end
END
	set @id = @id + 1
	set @iduser = null
	set @idbenutzer = null
END
GO



--dsy_user_sales_area
/*import user to sales areas
solve in next version:
solve where condition, 
*/
declare @idmax int
declare @id int
declare @iduserarea int

set @iduserarea =1000001
set @id = 1
select @idmax = count(*)+1 from  fleetsales_20140418..distrikt
while @id<@idmax
begin
insert into dsy_user_sales_area([user_sales_area_id],[user_id],sales_area_id,mandant_id,responsible,
change_date)
select top 1
@iduserarea as [user_sales_area_id],
d.id_benutzer+1000000 as [user_id],
(select sales_area_id from lsy_sales_area where sales_area_code = d.dist_nr 
and mandant_id =(select mandant_id from lsy_mandant where mandant_code = 'P' )) as sales_area_id,
(select mandant_id from lsy_mandant where mandant_code = 'P' ) as mandant_id,
case when d.id_benutzer in (select id_benutzer from fleetsales_20140418..benutzer where (rbm = 1 and aktiv = 1 and zugriff = 16)) then 1 else 0 end as responsible,
GETDATE() as change_date
 from fleetsales_20140418..distrikt d
 -------------------------------------------------
 where  not exists (select [user_sales_area_id] from dsy_user_sales_area sa where d.dist_nr = (select sales_area_code 
 from lsy_sales_area where sa.sales_area_id = sales_area_id) 
 and d.ID_BENUTZER+1000000=[user_id] and mandant_id=(select mandant_id from lsy_mandant where mandant_code = 'P'))
 and not exists (select [user_sales_area_id] from dsy_user_sales_area where user_sales_area_id =@iduserarea)
--and d.id_benutzer = @id 

set @iduserarea = @iduserarea +1 
--END
	set @id = @id + 1
	
END
GO


--dre_resource_data
/*import resource data - not real data from database
solve in next version:
*/
declare @idmax int
declare @id int
declare @iddokument int
declare @iddocument int
set @id = 1
select @idmax = max(id_dokumente)+1 from  fleetsales_20140418..dokumente
while @id<@idmax
begin

select @iddokument = id_dokumente+1000000 from fleetsales_20140418..dokumente where id_dokumente = @id
select @iddocument = [resource_data_id] from [dre_resource_data] where [resource_data_id] = @iddokument

if @iddocument is null
begin
insert into [dre_resource_data]([resource_data_id],[bin_resource_data],[text_resource_data],[resource_data_format_type],
[data_size],[stored_data_size],change_date)
select distinct d.ID_DOKUMENTE+1000000 as [resource_data_id],
null as [bin_resource_data],
null as [text_resource_data],
'B' as [resource_data_format_type],
800 as [data_size],
800 as [stored_data_size],
GETDATE() as change_date
 from  fleetsales_20140418..dokumente d
 where d.id_dokumente = @id and d.aktive = 1
END
	set @id = @id + 1
	set @iddocument = null
	set @iddokument = null
END
GO


--dre_document
/*import documents
solve in next version:
resource_data_id, length of name
*/
declare @idmax int
declare @id int
declare @iddokument int
declare @iddocument int
set @id = 1
select @idmax = max(id_dokumente)+1 from  fleetsales_20140418..dokumente
while @id<@idmax
begin

select @iddokument = id_dokumente+1000000 from fleetsales_20140418..dokumente where id_dokumente = @id
select @iddocument = [document_id] from [dre_document] where [document_id] = @iddokument

if @iddocument is null
begin
insert into [dre_document] (document_id,name,[filename],comment,[resource_data_id],temporal,change_date)
select d.ID_DOKUMENTE+1000000 as document_id,
left(d.DOKUMENT_NAME,100) as name,
d.DOKUMENT_FILE_NAME as [filename],
d.BEZEICHNUNG as comment,
d.ID_DOKUMENTE+1000000 as [resource_data_id],--x
0 as temporal,
GETDATE() as change_date
 from  fleetsales_20140418..dokumente d 
  where d.AKTIVE =1 and
  d.id_dokumente = @id and 
  d.ID_DOKUMENTE+1000000 not in (select document_id from [dre_document])
END
	set @id = @id + 1
	set @iddocument = null
	set @iddokument = null
END
GO


--dcu_customer_document
/*import customer documents
solve in next version:
run without some where condition, keyword, assure of sort_order
*/
declare @idmax int
declare @id int
declare @iddokument int
declare @iddocument int
set @id = 1
select @idmax = max(id_dokumente)+1 from  fleetsales_20140418..dokumente
while @id<@idmax
begin

select @iddokument = id_dokumente+1000000 from fleetsales_20140418..dokumente where id_dokumente = @id
select @iddocument = [document_id] from [dcu_customer_document] where [document_id] = @iddokument

if @iddocument is null
begin
insert into [dcu_customer_document] ([customer_document_id],[customer_id],document_id
,keyword,sort_order,change_date)
select d.ID_DOKUMENTE+1000000 as [customer_document_id],
d.ID_KUNDE +1000000 as [customer_id],
d.ID_DOKUMENTE+1000000 as document_id,
left(d.dokument_name,100) as keyword,
(select COUNT(*) from [dcu_customer_document] where customer_id = d.id_kunde+1000000)+1 as sort_order,
GETDATE() as change_date
 from  fleetsales_20140418..dokumente d 
  where d.id_dokumente = @id 
  and 
  d.ID_KUNDE+1000000 in (select customer_id from dcu_customer)
  and d.ID_KUNDE is not null and d.AKTIVE =1
  and id_dokumente+1000000 in (select document_id from dre_document)
END
	set @id = @id + 1
	set @iddocument = null
	set @iddokument = null
END
GO

--dsy_dealer_document
/*import dealer documents
solve in next version:
run without some where condition, keyword, assure of sort_order
*/
declare @idmax int
declare @id int
declare @iddokument int
declare @iddocument int
set @id = 1
select @idmax = max(id_dokumente)+1 from  fleetsales_20140418..dokumente
while @id<@idmax
begin

select @iddokument = id_dokumente+1000000 from fleetsales_20140418..dokumente where id_dokumente = @id
select @iddocument = [document_id] from [dsy_dealer_document] where [document_id] = @iddokument

if @iddocument is null
begin
insert into [dsy_dealer_document] ([dealer_document_id],[dealer_id],document_id
,keyword,sort_order,change_date)
select d.ID_DOKUMENTE+1000000 as [dealer_document_id],
d.ID_HAENDLER +1000000 as [dealer_id],
d.ID_DOKUMENTE+1000000 as document_id,
d.dokument_name as keyword,
(select COUNT(*) from [dsy_dealer_document] where dealer_id = d.id_HAENDLER+1000000)+1 as sort_order,
GETDATE() as change_date
 from  fleetsales_20140418..dokumente d 
  where d.id_dokumente = @id  and d.ID_HAENDLER +1000000 in (select dealer_id from dsy_dealer)
  and d.id_haendler is not null and d.AKTIVE =1
  and id_dokumente+1000000 in (select document_id from dre_document)
END
	set @id = @id + 1
	set @iddocument = null
	set @iddokument = null
END
GO

--dsy_news
/*import news
solve in next version:
no real data - only few testing
*/
declare @idmax int
declare @id int
declare @idnews int
declare @idnewsen int
set @id = 1
select @idmax = max(id_news)+1 from  fleetsales_20140418..news
while @id<@idmax
begin

select @idnews = id_news+1000000 from fleetsales_20140418..news where id_news = @id
select @idnewsen = news_id from [dsy_news] where news_id = @idnews

if @idnewsen is null
begin
insert into [dsy_news](news_id,mandant_id,title,[description],active,valid_since,valid_until,change_Date)
select distinct
n.ID_NEWS+1000000 as news_id,
(select mandant_id from lsy_mandant where mandant_code = 'P' ) as mandant_id,
n.HEADER as title,
n.CONTENT as [description],
n.ACTIVE as active,
n.VALID_FROM as valid_since,
n.VALID_till as valid_until,
coalesce(n.change_date,GETDATE()) as change_Date
 from fleetsales_20140418..NEWS n
where n.id_news = @id 
END
	set @id = @id + 1
	set @idnewsen = null
	set @idnews = null
END
GO

--dsy_news_document
/*import news documents
solve in next version:
no real data - only few testing
*//*
declare @idmax int
declare @id int
declare @idnewsdokument int
declare @idnewsdocument int
set @id = 1
select @idmax = max(id_news)+1 from  fleetsales_20140418..NEWS_DOCUMENT
while @id<@idmax
begin

select @idnewsdokument = ID_NEWS_DOCUMENT+1000000 from fleetsales_20140418..NEWS_DOCUMENT where ID_NEWS_DOCUMENT = @id
select @idnewsdocument = [news_document_id] from [dsy_news_document] where [news_document_id] = @idnewsdokument

if @idnewsdocument is null
begin
insert into [dsy_news_document] ([news_document_id],[news_id],document_id,change_date)
select distinct
n.ID_NEWS_DOCUMENT+1000000 as [news_document_id],
n.ID_NEWS +1000000 as [news_id],
@id+1000000 as document_id,
coalesce(n.change_date,getdate()) as change_date
from fleetsales_20140418..NEWS_DOCUMENT n
where n.ID_NEWS_DOCUMENT = @id 
END
	set @id = @id + 1
	set @idnewsdocument = null
	set @idnewsdokument = null
END
GO*/
--B-binarni, Z-zabaleny



delete FROM [lca_car_model]
GO
--[lca_car_model]
insert into lca_car_model([car_model_id],[mandant_id],[car_model_code],[car_model_name],[change_date])
select distinct vm.ID_VEREINBARUNG_MODELL +1000000 as car_model_id,
(select mandant_id from lsy_mandant where mandant_code = 'P' ) as mandant_id,
vm.VM_CODE as car_model_code,
vm.VM_NAME as car_model_name,
GETDATE() as change_date
from fleetsales_20140418..vereinbarung_modell vm
where vm.ID_VEREINBARUNG_MODELL in (select top 1 ID_VEREINBARUNG_MODELL from fleetsales_20140418..vereinbarung_modell where vm.VM_NAME =VM_NAME)
and vm.VM_NAME not in (select car_model_name from [lca_car_model])
GO
--lcu_contract_type_group
/*insert into lcu_contract_type_group([contract_type_group_id],[mandant_id],[contract_type_group_code],[contract_type_group_name],[visible],
[change_date])
select 1,1,'T','TEST',1,getdate()

select * from fleetsales_20140418..vereinbarung_modell*/

--lcu_contract_type
update [lcu_contract_type] set contract_type_name = 'Fahrschulen' where contract_type_name = 'Farschulen'
GO
update [lcu_contract_type] set contract_type_name = 'Autovermieter - regional' where contract_type_name = 'Autovermeiter - regional'
GO
--lcu_contract_type
insert into [lcu_contract_type]([contract_type_id],[contract_type_group_id],[contract_type_code],[contract_type_name],
change_date,contract_usage_type,for_mandant_customer,for_non_mandant_customer,active)
select distinct vt.ID_VEREINBARUNG_TYP +1000000 as [contract_type_id],
 1 as [contract_type_group_id],
 vt.VT_CODE as [contract_type_code],
 vt.VT_NAME as [contract_type_name],
 getdate() as change_date,
 coalesce((select top 1 verwendungstyp from fleetsales_20140418..VEREINBARUNG where vt.ID_VEREINBARUNG_TYP = ID_VEREINBARUNG_TYP 
 order by VERWENDUNGSTYP desc),'') as contract_usage_type,
 1 as for_mandant_customer,
 1 as for_non_mandant_customer,
 0 as active
from fleetsales_20140418..VEREINBARUNG_TYP vt left join fleetsales_20140418..VEREINBARUNG v on vt.id_vereinbarung_typ = v.id_vereinbarung_typ
where vt.vt_name not in (select contract_type_name from [lcu_contract_type] )
GO

--lcu_contract_condition
insert into [lcu_contract_condition]([contract_condition_id],[contract_type_id],[valid_since],[valid_until],change_date)
select distinct vp.ID_VEREINBARUNG_PRAEMIE+1000000 as [contract_condition_id],
(select [contract_type_id] from [lcu_contract_type] where [contract_type_name] = vt.vt_name) [contract_type_id],
--vp.ID_VEREINBARUNG_TYP+1000000 as [contract_type_id],
 convert(datetime, '1.1.'+cast(vp.AKTIV_JAHR as nvarchar)+' 00:00:00.000',121) as [valid_since],
 convert(datetime, '12.31.'+cast(vp.AKTIV_JAHR as nvarchar)+' 23:59:59.998',121) as [valid_until],
GETDATE() as change_date
from fleetsales_20140418..[VEREINBARUNG_PRAEMIE] vp left join fleetsales_20140418..[VEREINBARUNG_typ] vt on vp.ID_VEREINBARUNG_TYP = vt.ID_VEREINBARUNG_TYP
where --vp.AKTIV_JAHR >= 2012 and
vp.ID_VEREINBARUNG_PRAEMIE in (select top 1 ID_VEREINBARUNG_PRAEMIE from fleetsales_20140418..[VEREINBARUNG_PRAEMIE]
where vp.ID_VEREINBARUNG_TYP = ID_VEREINBARUNG_TYP and vp.AKTIV_JAHR = AKTIV_JAHR --and AKTIV_JAHR >=2012
)
GO


--lcu_contract_condition generate
declare @condition int
set @condition = 1100000
declare @year int
set @year = 2005
declare @typ int
declare @since datetime
declare @till datetime
declare @condition_count int
set @condition_count = 1100500

while @year <2015
begin
select @since = valid_since from [lcu_contract_condition] where year(valid_since) = @year
select @till = valid_until from [lcu_contract_condition] where year(valid_until) = @year

while @condition < @condition_count
begin
insert into [lcu_contract_condition]([contract_condition_id],[contract_type_id],[valid_since],[valid_until],[change_date])
select top 1 @condition,ct.contract_type_id,@since,@till,getdate() from [lcu_contract_type] ct
where not exists (select * from [lcu_contract_condition] where ct.contract_type_id = contract_type_id
and year(valid_since) = @year )

set @condition = @condition + 1
print @condition
print @year
end
set @condition_count = @condition_count +500
set @year = @year +1
end
go




--lcu_contract_condition_car_model
insert into lcu_contract_condition_car_model([contract_condition_car_model_id],[contract_condition_id],
[car_model_id], active, sort_order, change_date)
select distinct (select top 1 vp1.id_vereinbarung_praemie+1000000 from fleetsales_20140418..vereinbarung_praemie vp1 
join fleetsales_20140418..vereinbarung_typ vt1 on vp1.id_vereinbarung_typ = vt1.id_vereinbarung_typ
join fleetsales_20140418..vereinbarung_modell vm1 on vp1.id_vereinbarung_modell = vm1.id_vereinbarung_modell 
join [lca_car_model] cm on vm1.vm_name = cm.car_model_name 
join lcu_contract_condition cc on year(cc.valid_since) = vp1.aktiv_jahr 
and vt1.vt_name= (select contract_type_name from lcu_contract_type where contract_type_id = cc.contract_type_id) where vp.id_vereinbarung_typ = vp1.id_vereinbarung_typ
and vm.vm_name = vm1.vm_name and vp.aktiv_jahr = vp1.aktiv_jahr order by vp1.aktiv desc,vm1.ordering asc) as [contract_condition_car_model_id],
(select cc2.contract_condition_id from lcu_contract_condition cc2 where year(cc2.valid_since) = vp.aktiv_jahr
and vt.vt_name = (select contract_type_name from lcu_contract_type where contract_type_id = cc2.contract_type_id)) as [contract_condition_id],
(select car_model_id from [lca_car_model] where vm.vm_name = car_model_name) as [car_model_id],
(select top 1 vp1.aktiv from fleetsales_20140418..vereinbarung_praemie vp1 
join fleetsales_20140418..vereinbarung_typ vt1 on vp1.id_vereinbarung_typ = vt1.id_vereinbarung_typ
join fleetsales_20140418..vereinbarung_modell vm1 on vp1.id_vereinbarung_modell = vm1.id_vereinbarung_modell 
join [lca_car_model] cm on vm1.vm_name = cm.car_model_name 
join lcu_contract_condition cc on year(cc.valid_since) = vp1.aktiv_jahr 
and vt1.vt_name= (select contract_type_name from lcu_contract_type where contract_type_id = cc.contract_type_id) where vp.id_vereinbarung_typ = vp1.id_vereinbarung_typ
and vm.vm_name = vm1.vm_name and vp.aktiv_jahr = vp1.aktiv_jahr order by vp1.aktiv desc,vm1.ordering asc) as active,
(select top 1 vm1.ordering from fleetsales_20140418..vereinbarung_praemie vp1 
join fleetsales_20140418..vereinbarung_typ vt1 on vp1.id_vereinbarung_typ = vt1.id_vereinbarung_typ
join fleetsales_20140418..vereinbarung_modell vm1 on vp1.id_vereinbarung_modell = vm1.id_vereinbarung_modell 
join [lca_car_model] cm on vm1.vm_name = cm.car_model_name 
join lcu_contract_condition cc on year(cc.valid_since) = vp1.aktiv_jahr 
and vt1.vt_name= (select contract_type_name from lcu_contract_type where contract_type_id = cc.contract_type_id) where vp.id_vereinbarung_typ = vp1.id_vereinbarung_typ
and vm.vm_name = vm1.vm_name and vp.aktiv_jahr = vp1.aktiv_jahr order by vp1.aktiv desc,vm1.ordering asc) as sort_order,

GETDATE() as change_date
from fleetsales_20140418..vereinbarung_praemie vp
left join fleetsales_20140418..vereinbarung_typ vt on vp.id_vereinbarung_typ = vt.id_vereinbarung_typ
left join fleetsales_20140418..vereinbarung_modell vm on vp.id_vereinbarung_modell = vm.ID_vereinbarung_modell
where vp.ID_VEREINBARUNG_PRAEMIE in(select top 1 ID_VEREINBARUNG_PRAEMIE from fleetsales_20140418..[VEREINBARUNG_PRAEMIE]
where vp.ID_VEREINBARUNG_TYP = ID_VEREINBARUNG_TYP and vp.ID_VEREINBARUNG_modell = ID_VEREINBARUNG_modell 
and vp.AKTIV_JAHR = AKTIV_JAHR --and AKTIV_JAHR >=2012
)--order by (select contract_condition_id from lcu_contract_condition where year(valid_since) = vp.aktiv_jahr
--and vp.id_vereinbarung_typ+1000000 = contract_type_id)
GO

--lcu_contract_condition_car_model, generate
declare @condition_id int
declare @id int
declare @id2 int
set @id = 1100001
set @id2 = 1100100
declare @year int
set @year = 2005
while @year < 2015
begin
declare condition cursor for

select distinct contract_condition_id from [lcu_contract_condition]
where contract_type_id in (select contract_type_id from lcu_contract_type where contract_type_group_id <100
and year(valid_since) = @year)


OPEN condition 
FETCH NEXT FROM condition INTO @condition_id
WHILE @@fetch_status = 0 
begin
while @id<@id2
begin
insert into [lcu_contract_condition_car_model]([contract_condition_car_model_id]
,[contract_condition_id],[car_model_id],[active],[sort_order],change_date)
select top 1 @id,@condition_id,car_model_id,1,(select top 1 ordering from fleetsales_20140418..[VEREINBARUNG_modell]
where vm_name = vm.vm_name order by jahr desc)+1000,getdate()
 from lca_car_model cm join fleetsales_20140418..[VEREINBARUNG_modell] vm on cm.car_model_name = vm.vm_name
 where not exists(select * from lcu_contract_condition_car_model where cm.car_model_id = car_model_id and [contract_condition_id] = @condition_id)
and vm.vm_name in (select vm_name from fleetsales_20140418..[VEREINBARUNG_modell] where jahr = @year)
set @id=@id+1
print @year+10000
print @id
 end
 print @year+1000
 set @id2=@id2+100
 
 print @year
 
 FETCH NEXT FROM condition INTO @condition_id 

END 
CLOSE condition 
DEALLOCATE condition 
set @year = @year +1
end
GO

/*
update fleetsales_20140418..vereinbarung_modell set ordering = ordering +1 where ordering >=126
update fleetsales_20140418..vereinbarung_modell set ordering = ordering+1 where id_vereinbarung_modell=138

update fleetsales_20140418..vereinbarung_modell set ordering = ordering +1 where ordering >=77
update fleetsales_20140418..vereinbarung_modell set ordering = ordering+1 where id_vereinbarung_modell=90

update fleetsales_20140418..vereinbarung_modell set ordering = ordering +1 where ordering >=131
update fleetsales_20140418..vereinbarung_modell set ordering = ordering+1 where id_vereinbarung_modell=127

update fleetsales_20140418..vereinbarung_modell set ordering = ordering +1 where ordering >=134
update fleetsales_20140418..vereinbarung_modell set ordering = ordering+1 where id_vereinbarung_modell=129

update fleetsales_20140418..vereinbarung_modell set ordering = ordering +1 where ordering >=151
update fleetsales_20140418..vereinbarung_modell set ordering = ordering+1 where id_vereinbarung_modell=145

update fleetsales_20140418..vereinbarung_modell set ordering = ordering +1 where ordering >=154
update fleetsales_20140418..vereinbarung_modell set ordering = ordering+1 where id_vereinbarung_modell=147

update fleetsales_20140418..vereinbarung_modell set ordering = ordering +1 where ordering >=158
update fleetsales_20140418..vereinbarung_modell set ordering = ordering+1 where id_vereinbarung_modell=150

update fleetsales_20140418..vereinbarung_modell set ordering = ordering +1 where ordering >=160
update fleetsales_20140418..vereinbarung_modell set ordering = ordering+1 where id_vereinbarung_modell=151

update fleetsales_20140418..vereinbarung_modell set ordering = ordering +1 where ordering >=162
update fleetsales_20140418..vereinbarung_modell set ordering = ordering+1 where id_vereinbarung_modell=152

update fleetsales_20140418..vereinbarung_modell set ordering = ordering +1 where ordering >=151
update fleetsales_20140418..vereinbarung_modell set ordering = ordering+1 where id_vereinbarung_modell=169

update fleetsales_20140418..vereinbarung_modell set ordering = ordering +1 where ordering >=159
update fleetsales_20140418..vereinbarung_modell set ordering = ordering+1 where id_vereinbarung_modell=164

update fleetsales_20140418..vereinbarung_modell set ordering = ordering +1 where ordering >=134
update fleetsales_20140418..vereinbarung_modell set ordering = ordering+1 where id_vereinbarung_modell=140

update fleetsales_20140418..vereinbarung_modell set ordering = ordering +1 where ordering >=158
update fleetsales_20140418..vereinbarung_modell set ordering = ordering+1 where id_vereinbarung_modell=148

update fleetsales_20140418..vereinbarung_modell set ordering = ordering +1 where ordering >=171
update fleetsales_20140418..vereinbarung_modell set ordering = ordering+1 where id_vereinbarung_modell=156
*/

select * from fleetsales_20140418..vereinbarung_praemie where praemie is null

delete from fleetsales_20140418..vereinbarung_praemie where praemie is null

select * from fleetsales_20140418..vereinbarung_praemie where  id_vereinbarung_typ = 10 and id_vereinbarung_modell = 272

--[lcu_contract_condition_car_model_bonus]
insert into [lcu_contract_condition_car_model_bonus]([contract_condition_car_model_bonus_id],[contract_condition_car_model_id],
is_default,[discount_from],[discount_to],bonus,change_date)
select distinct--vp.id_vereinbarung_praemie, --(select top 1 ID_VEREINBARUNG_PRAEMIE+1000000 from fleetsales_20140418..vereinbarung_praemie
--where vp.ID_VEREINBARUNG_TYP = ID_VEREINBARUNG_TYP and vp.ID_VEREINBARUNG_MODELL = ID_VEREINBARUNG_MODELL
--and vp.NACHLASS = NACHLASS and vp.PRAEMIE = PRAEMIE and vp.AKTIV_JAHR = AKTIV_JAHR) 
(select top 1 vp1.id_vereinbarung_praemie+1000000 from fleetsales_20140418..vereinbarung_praemie vp1 
join fleetsales_20140418..vereinbarung_typ vt1 on vp1.id_vereinbarung_typ = vt1.id_vereinbarung_typ
join fleetsales_20140418..vereinbarung_modell vm1 on vp1.id_vereinbarung_modell = vm1.id_vereinbarung_modell 
join [lca_car_model] cm on vm1.vm_name = cm.car_model_name 
join lcu_contract_condition cc on year(cc.valid_since) = vp1.aktiv_jahr 
and vt1.vt_name= (select contract_type_name from lcu_contract_type where contract_type_id = cc.contract_type_id) where vp.id_vereinbarung_typ = vp1.id_vereinbarung_typ
and vm.vm_name = vm1.vm_name and vp.aktiv_jahr = vp1.aktiv_jahr and vp1.nachlass = vp.nachlass
 order by vp1.aktiv desc,vm1.ordering asc) as  [contract_condition_car_model_bonus_id],
(select top 1 cccm.[contract_condition_car_model_id] from lcu_contract_condition_car_model cccm
join lca_car_model cm on cccm.car_model_id = cm.car_model_id
join lcu_contract_condition cc on cccm.contract_condition_id = cc.contract_condition_id
join lcu_contract_type ct on cc.contract_type_id = ct.contract_type_id
where ct.contract_type_name = vt.vt_name
and 
cm.car_model_name = vm.VM_NAME
and YEAR(cc.valid_since)=vp.AKTIV_JAHR
) AS [contract_condition_car_model_id],
coalesce(vp.PREFILL,0) as is_default,
vp.nachlass as [discount_from],
vp.nachlass+0.99 as [discount_to],
(select top 1 vp1.praemie from fleetsales_20140418..vereinbarung_praemie vp1 
join fleetsales_20140418..vereinbarung_typ vt1 on vp1.id_vereinbarung_typ = vt1.id_vereinbarung_typ
join fleetsales_20140418..vereinbarung_modell vm1 on vp1.id_vereinbarung_modell = vm1.id_vereinbarung_modell 
join [lca_car_model] cm on vm1.vm_name = cm.car_model_name 
join lcu_contract_condition cc on year(cc.valid_since) = vp1.aktiv_jahr 
and vt1.vt_name= (select contract_type_name from lcu_contract_type where contract_type_id = cc.contract_type_id) where vp.id_vereinbarung_typ = vp1.id_vereinbarung_typ
and vm.vm_name = vm1.vm_name and vp.aktiv_jahr = vp1.aktiv_jahr and vp1.nachlass = vp.nachlass
 order by vp1.aktiv desc,vm1.ordering asc) as bonus,
getdate() as change_date
from fleetsales_20140418..vereinbarung_praemie vp 
left join fleetsales_20140418..vereinbarung_typ vt on vp.id_vereinbarung_typ = vt.id_vereinbarung_typ
join fleetsales_20140418..vereinbarung_modell vm on vp.ID_VEREINBARUNG_MODELL=vm.ID_VEREINBARUNG_MODELL
--where AKTIV_JAHR>=2012
where vp.id_vereinbarung_typ is not null
GO
/*
update fleetsales_20140418..vereinbarung_praemie set praemie = 0 where praemie = 7.50 and aktiv_jahr = 2014
and id_vereinbarung_modell = 272
GO
update fleetsales_20140418..vereinbarung_praemie set praemie = 7.50 where praemie is null and aktiv_jahr = 2014
*/

--dcu_contract
insert into dcu_contract([contract_id],[last_contract_history_id],[customer_id],[dealer_id],[valid_since],[valid_until],
[follow_up_contract_id],[certificate_subsidiaries],[certificate_employee],[appendix_a],comment,[internal_comment],[advertising_subsidy],change_date)
select distinct v.ID_VEREINBARUNG+1000000 as [contract_id],
--(select top 1 v1.id_vereinbarung+1000000 from fleetsales_20140418..vereinbarung v1 where v1.id_kunde = v.id_kunde
--and v1.id_vereinbarung <>(select top 1 id_vereinbarung from fleetsales_20140418..vereinbarung where id_kunde = v1.id_kunde order by von desc) 
--order by v1.von desc) 
null as [last_contract_history_id],
v.ID_KUNDE+1000000 as [customer_id],
v.ID_HAENDLER+1000000 as [dealer_id],
coalesce(v.VON,v.create_date) as [valid_since],
coalesce(v.BIS,convert(datetime, '31.12.'+cast(year(v.create_date) as nvarchar),104)) as [valid_until],
null as [follow_up_contract_id],
v.TOCHTERGESEL as [certificate_subsidiaries],
v.MITARBEITER as [certificate_employee],
k.ANLAGE_LIEGT_FOR as [appendix_a],
v.KOMMENTAR as comment,
v.INTERNE_KOMMENTAR as [internal_comment],
0 as  [advertising_subsidy],
GETDATE() as change_date
from fleetsales_20140418..vereinbarung v
join fleetsales_20140418..KUNDE k on v.ID_KUNDE = k.ID_KUNDE
where v.ID_VEREINBARUNG_TYP <>1
--where v.VON is  null
and v.ID_KUNDE+1000000 in (select customer_id from dcu_customer)
and v.ID_HAENDLER +1000000 in (select dealer_id from dsy_dealer)
GO

--dcu_contract_period
insert into [dcu_contract_period]([contract_period_id],[contract_id],[contract_condition_id],[valid_since],[valid_until],
change_date)
select distinct v.ID_VEREINBARUNG+1000000 as [contract_period_id],
v.ID_VEREINBARUNG+1000000 as [contract_id],
(select contract_condition_id from [lcu_contract_condition] cc where year(valid_since) = v.JAHR
and vt.vt_name = (select contract_type_name from lcu_contract_type where contract_type_id = cc.contract_type_id)) as [contract_condition_id],
coalesce(v.VON,v.create_date) as [valid_since],
coalesce(v.BIS,convert(datetime, '31.12.'+cast(year(v.create_date) as nvarchar),104)) as [valid_until],
getdate() as change_date
from fleetsales_20140418..vereinbarung v
left join fleetsales_20140418..vereinbarung_typ vt on v.id_vereinbarung_typ = vt.id_vereinbarung_typ
where v.ID_VEREINBARUNG_TYP <>1
--where v.VON is not null
and v.id_vereinbarung+1000000 in (select contract_id from dcu_contract)
GO

--dcu_contract_car_model_bonus
insert into [dcu_contract_car_model_bonus]([contract_car_model_bonus_id],[contract_period_id],[contract_condition_car_model_id],
[car_count],[discount],[bonus],[change_date])
select distinct (select top 1 ID_VEREINBARUNG_DETAIL+1000000 from fleetsales_20140418..vereinbarung_detail where
ID_VEREINBARUNG = vd.ID_VEREINBARUNG and ID_VEREINBARUNG_MODELL = vd.ID_VEREINBARUNG_MODELL ),
vd.ID_VEREINBARUNG+1000000,
(select top 1 cccm.[contract_condition_car_model_id] from lcu_contract_condition_car_model cccm
join lca_car_model cm on cccm.car_model_id = cm.car_model_id
join lcu_contract_condition cc on cccm.contract_condition_id = cc.contract_condition_id
join lcu_contract_type ct on cc.contract_type_id = ct.contract_type_id
where vt.vt_name =  (select contract_type_name from lcu_contract_type where contract_type_id = ct.contract_type_id)
and 
cm.car_model_name = vm.VM_NAME
and YEAR(cc.valid_since)=vm.JAHR
) as [contract_condition_car_model_id],
vd.MENGE as [car_count],
left(vd.NACHLASS,2) as discount,
vd.PRAEMIE as bonus,
GETDATE() as change_date
 from fleetsales_20140418..vereinbarung_detail vd
 join fleetsales_20140418..vereinbarung v on v.ID_VEREINBARUNG = vd.ID_VEREINBARUNG
 left join fleetsales_20140418..vereinbarung_typ vt on v.id_vereinbarung_typ = vt.id_vereinbarung_typ
 join fleetsales_20140418..vereinbarung_modell vm on vm.ID_VEREINBARUNG_MODELL = vd.ID_VEREINBARUNG_MODELL 
 --join fleetsales_20140418..VEREINBARUNG_PRAEMIE vp on vp.ID_VEREINBARUNG_MODELL = vm.ID_VEREINBARUNG_MODELL
 --and vp.ID_VEREINBARUNG_TYP = v.ID_VEREINBARUNG_TYP and vp.AKTIV_JAHR = v.JAHR
where v.ID_VEREINBARUNG_TYP <>1
and v.ID_VEREINBARUNG +1000000 in (select contract_id from dcu_contract)
 GO

 --dcu_contract_history
 insert into [dcu_contract_history]([contract_history_id],[contract_id],[contract_type_id],
 [contract_state],[new_contract_not_required],change_date,[contract_usage_type],[contract_state_changed_at],
 [contract_state_changed_by],[responsible_user_role_def_id])
 select distinct vvs.ID_V_V_STATUS+1000000 as [contract_history_id],
  v.ID_VEREINBARUNG+1000000 as [contract_id],
  (select contract_type_id from lcu_contract_type where contract_type_name = vt.vt_name) as [contract_type_id],
  case VS_NAME when 'Beantragt' then 'P'
  when 'Abgelehnt' then 'F'
  when 'Freigegeben' then 'L'
  when 'Ausgelaufen' then 'E'
  when 'Pre-Beantragt' then 'P'
  when 'Aktiviert' then 'A' end as [contract_state],
  0 as [new_contract_not_required],
  GETDATE() as change_date,
  coalesce(v.VERWENDUNGSTYP,'') as [contract_usage_type],
  vvs.CREATE_DATE as [contract_state_changed_at],
  coalesce(case when vvs.create_USER+1000000 in (select user_id from dsy_user)
  then vvs.create_USER+1000000 else 1000001 end,1000001) as [contract_state_changed_by],
  case vvs.ZUSTANDIG when 16 then 4 end as [responsible_user_role_def_id]
 from fleetsales_20140418..vereinbarung v 
  left join fleetsales_20140418..vereinbarung_typ vt on v.id_vereinbarung_typ = vt.id_vereinbarung_typ
 join fleetsales_20140418..VEREINBARUNG_VEREINBARUNG_STATUS vvs on v.ID_VEREINBARUNG = vvs.ID_VEREINBARUNG
 join fleetsales_20140418..VEREINBARUNG_STATUS vs on vvs.ID_VEREINBARUNG_STATUS =vs.ID_VEREINBARUNG_STATUS
where v.ID_VEREINBARUNG_TYP <>1
and vvs.ID_VEREINBARUNG_STATUS <>5
and v.ID_VEREINBARUNG +1000000 in (select contract_id from dcu_contract)
GO

--dcu_customer, last_contract_id
update dcu_customer
set last_contract_id = v.id_vereinbarung+1000000
from fleetsales_20140418..vereinbarung v
where dcu_customer.customer_id = v.ID_KUNDE+1000000
and v.ID_VEREINBARUNG in (select top 1 ID_VEREINBARUNG from fleetsales_20140418..vereinbarung
where ID_KUNDE = v.ID_KUNDE order by CREATE_DATE desc)
and v.ID_VEREINBARUNG+1000000 in (select contract_id from dcu_contract )
GO

--dcu_contract

/*
update dsy_dealer_person set dealer_id = d.dealer_id
from dsy_dealer d 
where d.dealer_number = (select left(rrdi_number,6) from [esy_sso_user] 
where dsy_dealer_person.sso_user_id = sso_user_id and dsy_dealer_person.dealer_id <>d.dealer_id)
GO*/

update dsy_dealer_person set dealer_id = v.id_haendler+1000000
from [fleetsales_20140418].[dbo].[VERKAUFER] v
where v.id_verkaufer + 1000000 = dsy_dealer_person.dealer_person_id
and dsy_dealer_person.dealer_id <> v.id_haendler+1000000
GO



--dcu_customer_business_number_sequence
insert into [dcu_customer_business_number_sequence]([customer_business_number_sequence_id],[mandant_id],
[next_customer_business_number],[change_date])
select 
1 as [customer_business_number_sequence_id],
1 as [mandant_id],
sequence+1 as next_customer_business_number ,
GETDATE() as [change_date]
from fleetsales_20140418..bk_nummer_seq
GO



insert into [dco_contact_participant]([contact_participant_id],[contact_id],[customer_person_id]
,[change_date] )
select distinct k.id_kontakt + 1000000 as [contact_participant_id],
k.id_kontakt + 1000000 as [contact_id],
m.id_mitarbeiter+1000000 as [customer_person_id],
GETDATE() as [change_date]
from [fleetsales_20140418]..kontakt k join [fleetsales_20140418]..mitarbeiter m on k.id_mitarbeiter = m.id_mitarbeiter
where k.ID_KONTAKT+1000000 in (select contact_id from dco_contact)
GO

insert into [dco_contact_participant]([contact_participant_id],[contact_id],[dealer_person_id]
,[change_date])
select distinct k.id_haendler_kontakt + 1400000 as [contact_participant_id],
k.id_haendler_kontakt + 1400000 as [contact_id],
m.id_verkaufer+1000000 as [dealer_person_id],
GETDATE() as [change_date]
from [fleetsales_20140418]..haendler_kontakt k join [fleetsales_20140418]..verkaufer m on k.id_verkaufer = m.id_verkaufer
where k.id_haendler_kontakt + 1400000 in (select contact_id from dco_contact)
GO



insert into [dco_contact_protocol]([contact_protocol_id],[contact_id],[description],keyword,sort_order,change_date)
select ko.ID_KONTAKT + 1000000 as [contact_protocol_id],
ko.ID_KONTAKT + 1000000 as [contact_id],
ko.KONTAKTBEZ as [description],
'Aus dem Alt-System übernommener Kontakt' as keyword,
1 as sort_order,
coalesce(ko.CHANGE_DATE,getdate()) as change_date
from [fleetsales_20140418]..kontakt ko
where ID_KUNDE+1000000 in (select customer_id from dcu_customer)
and ko.ID_KONTAKT + 1000000 in (select contact_id from dco_contact)
and (ko.KONTAKTBEZ is not null and ko.KONTAKTBEZ <> '' )
GO

insert into [dco_contact_protocol]([contact_protocol_id],[contact_id],[description],keyword,sort_order,change_date)
select ko.id_haendler_kontakt + 1400000 as [contact_protocol_id],
ko.id_haendler_kontakt + 1400000 as [contact_id],
ko.KONTAKTBEZ as [description],
'Aus dem Alt-System übernommener Kontakt' as keyword,
1 as sort_order,
coalesce(ko.CHANGE_DATE,getdate()) as change_date
from [fleetsales_20140418]..haendler_kontakt ko
where ID_haendler+1000000 in (select dealer_id from dsy_dealer)
and ko.id_haendler_kontakt + 1400000 in (select contact_id from dco_contact)
and (ko.KONTAKTBEZ is not null and ko.KONTAKTBEZ <> '' )
GO