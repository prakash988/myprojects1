--scripts used for the first data import

--lsy_financing_provider
/*import financing provider
solve in next version:
solve run without where condition, cycle, solve the mapping between same providers with different names
*/
declare @id int
set @id = 1
while @id <2000
begin

insert into [FleetSalesIMPORT]..[lsy_financing_provider]([financing_provider_id],financing_provider_name,change_date)
select top 1 
@id as [financing_provider_id], 
leasinggeber as financing_provider_name, 
getdate() as change_date 
from fleetsales_20131128..fuhrpark
------------------------------------------------------------------
where not exists (select [financing_provider_name] from [FleetSalesIMPORT]..[lsy_financing_provider] where leasinggeber=financing_provider_name)
and leasinggeber is not null and leasinggeber not like '' and leasinggeber not like ' '
and not exists (select [financing_provider_name] from [FleetSalesIMPORT]..[lsy_financing_provider] where @id=financing_provider_id)
-----------------------------------------------------------------
set @id = @id +1
end
GO
--lsy_sales_area
/*import sales areas
solve in next version:
solve mapping distrikcts to users - maybe mot here
*/
insert into [FleetSalesIMPORT]..[lsy_sales_area](sales_area_id,sales_area_code,sales_area_name,change_date,mandant_id)
select distinct 
(select top 1 id_distrikt from fleetsales_20131128..distrikt where dist_nr = d.dist_nr) as sales_area_id,
d.dist_nr as sales_area_code, 
(select top 1 dist_name from fleetsales_20131128..distrikt where dist_nr = d.dist_nr) as sales_area_name,
getdate() as change_date,
(select mandant_id from FleetSalesIMPORT..lsy_mandant where mandant_code = 'P') as mandant_id  
from fleetsales_20131128..distrikt d
where not exists (select * from [FleetSalesIMPORT]..[lsy_sales_area] where d.dist_nr = sales_area_code
and mandant_id in (select mandant_id from FleetSalesIMPORT..lsy_mandant where mandant_code = 'P'))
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
select @idmax = max(id_benutzer)+1 from  fleetsales_20131128..benutzer
while @id<@idmax
begin
select @idbenutzer = id_benutzer+1000000 from fleetsales_20131128..benutzer where id_benutzer = @id
select @iduser = [USER_ID] from FleetSalesIMPORT..dsy_user where [USER_ID] = @idbenutzer

if @iduser is null
	begin
	insert into FleetSalesIMPORT..dsy_user([user_id],login_name,password,first_name,last_name,email,visible,change_date)
	select 
	id_benutzer+1000000 as [user_id],
	coalesce(benutzername,'') as login_name,--x
	passwort as password,
	coalesce(vorname,'') as first_name,--x
	coalesce(nachname,'') as last_name,--x
	null as email,
	aktiv as visible,
	change_date as change_date 
	from fleetsales_20131128..benutzer b
	-----------------------------------------------------------
	where benutzername not like '' --x
	and id_benutzer in (select top 1 id_benutzer from fleetsales_20131128..benutzer where b.benutzername = benutzername)--x
	and b.id_benutzer = @id 
	END
	set @id = @id + 1
	set @iduser = null
	set @idbenutzer = null
END
GO
--dsy_dealer
/*import of dealers
solve in next version:
*/
declare @idmax int
declare @id int
declare @iddealer int
declare @idhaendler int
set @id = 1
select @idmax = max(id_haendler)+1 from  fleetsales_20131128..haendler
while @id<@idmax
begin

select @idhaendler = id_haendler+1000000 from fleetsales_20131128..haendler where id_haendler = @id
select @iddealer = dealer_id from FleetSalesIMPORT..dsy_dealer where dealer_id = @idhaendler

if @iddealer is null
begin
insert into FleetSalesIMPORT..[dsy_dealer](dealer_id,dealer_number,mandant_id,dealer_name,street,street_number,city,zip,phone,fax,mobile,email,
www,dealer_status_id,sales_area_id,used_car_dealer_type_id,main_dealer_id,is_mandant_dealer,is_owned_by_mandant,change_date)
select distinct h.id_haendler+1000000 as dealer_id, h.hdl_nr as dealer_number, 
(select mandant_id from FleetSalesIMPORT..lsy_mandant where mandant_code = 'P' ) as mandant_id, 
h.hdl_name as dealer_name,
h.strasse as street, null as street_number, h.ort as city, h.PLZ as zip, h.telefon as phone, h.fax as fax, h.mobil as mobile,
h.email as email, h.www as www, 
case h.aktiv when 1 then 1 when 0 then 2 end as dealer_status_id, 
(select sales_area_id from FleetSalesIMPORT..lsy_sales_area where sales_area_code = h.dist_nr ) as sales_area_id, 
case h.status when 1 then 1 when 2 then 2 when 0 then null end as used_car_dealer_type_id,
(select h4.id_haendler+1000000 from fleetsales_20131128..haendler h1 join fleetsales_20131128..haendler_pid h2 on h1.hdl_nr = h2.hdl_nr
join fleetsales_20131128..haendler_pid h3 on h2.id_haupthaendler = h3.id_haendler join fleetsales_20131128..haendler h4 on h3.hdl_nr = h4.hdl_nr where h1.id_haendler = h.id_haendler) as main_dealer_id, 
case h.hdl_nr when '999999' then 1 else 0 end as is_mandant_dealer, 
case when h.hdl_nr like '48%' then 1 else 0 end  as is_owned_by_mandant,
h.change_date
from fleetsales_20131128..haendler h
where h.id_haendler = @id 
END
	set @id = @id + 1
	set @idhaendler = null
	set @iddealer = null
END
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
select @idmax = max(id_verkaufer)+1 from  fleetsales_20131128..verkaufer
while @id<@idmax
begin

select @idhaendlerperson = id_verkaufer+1000000 from fleetsales_20131128..verkaufer where id_verkaufer = @id
select @iddealerperson = dealer_person_id from FleetSalesIMPORT..dsy_dealer_person where dealer_person_id = @idhaendlerperson

if @iddealerperson is null
begin
insert into FleetSalesIMPORT..dsy_dealer_person(dealer_person_id,dealer_id,[user_id],salutation_id,first_name,
last_name,email,phone,mobile,job_id,active,change_date)
select distinct 
v.id_verkaufer+1000000 as dealer_person_id,
v.id_haendler+1000000 as dealer_id, 
(select top 1 id_benutzer+1000000 from fleetsales_20131128..benutzer where id_verkaufer = v.id_verkaufer) as [user_id],--x
v.id_anrede as salutation_id,
left(coalesce(v.vorname,''),30) as first_name, --x
coalesce(v.name,'') as last_name, --x
v.email as email, 
left(v.telefon,20) as phone, --x
v.mobil as mobile, 
case when p.po_name like '%Vertriebsleiter%' then (select job_id from FleetSalesIMPORT..[lsy_job] where job_name like 'Vertriebsleiter' )
	when p.po_name like '%Verkaufsleiter%' then (select job_id from FleetSalesIMPORT..[lsy_job] where job_name like 'Verkaufsleiter' )
	when p.po_name like '%Disponent%' then (select job_id from FleetSalesIMPORT..[lsy_job] where job_name like 'Disponent' )
	when p.po_name like '%Geschäftsführer%' then (select job_id from FleetSalesIMPORT..[lsy_job] where job_name like 'Geschäftsführer' )
	when p.po_name like '%Verkäufer%' then (select job_id from FleetSalesIMPORT..[lsy_job] where job_name like 'Verkäufer' )
	else (select job_id from FleetSalesIMPORT..[lsy_job] where job_name like 'Sonstiges' ) end as job_id,--x
v.aktiv as active, 
v.change_date as change_date
from fleetsales_20131128..verkaufer v left join fleetsales_20131128..benutzer b on v.id_verkaufer = b.id_verkaufer
left join fleetsales_20131128..position p on p.id_position = v.id_position 
----------------------------------------------------------------------------------------
where b.id_benutzer+1000000 in (select [user_id] from FleetSalesIMPORT..dsy_user)--x
and v.id_verkaufer = @id 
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
declare @idmax int
declare @id int
declare @idcustomer int
declare @idkunde int

set @id = 1
select @idmax = max(id_kunde)+1 from  fleetsales_20131128..kunde
while @id<@idmax
begin


select @idkunde = id_kunde+1000000 from fleetsales_20131128..kunde where id_kunde = @id
select @idcustomer = customer_id from FleetSalesIMPORT..dcu_customer where customer_id = @idkunde

if @idcustomer is null
begin
insert into [FleetSalesIMPORT]..[dcu_customer](customer_id,dealer_id,
responsible_dealer_person_id,
preferred_sales_area_id,business_customer_number,
customer_name,street,city,zip,phone,fax,email,www,customer_type,customer_buy_phase_state,customer_care_type,customer_classification_id,
customer_origin_id,customer_branch_id,employee_count,master_customer_id,external_customer_ident,private_vehicle_lifetime,
annual_private_vehicle_mileage,vehicle_annual_demand,vehicle_annual_demand_for_mandant,financing_type_id,financing_provider_id,change_date)
select distinct 
k.id_kunde+1000000 as customer_id, 
k.id_haendler+1000000 as dealer_id,
k.id_verkaufer+1000000 as responsible_dealer_person_id,
(select sales_area_id from FleetSalesIMPORT..lsy_sales_area where sales_area_code = k.dist_nr ) as preferred_sales_area_id,
k.bk_nummer as business_customer_number,
k.firmname as customer_name, 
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
null as customer_classification_id,
(select customer_origin_id from [FleetSalesIMPORT]..[lcu_customer_origin] o where h2.he_name like o.customer_origin_name
and o.customer_origin_id < 10000) as customer_origin_id,
null as customer_branch_id, --x
k.mitarb_anzahl as employee_count, 
null as master_customer_id,--foreign_key
k.urn as external_customer_ident, 
(select WERT from [fleetsales_20131128]..[KUNDE_WECHSELINTERVALL] kw where id_wechselintervall = 2 and kw.id_kunde = k.id_kunde
and isnumeric(wert)=1 and wert not like '%,%' and wert not like '%.%') as privat_vehicle_lifetime, --x
replace(fu.[LAUFLEISTUNG],'','.') as annual_private_vehicle_mileage, --x
fu.[JAHRESBEDARF] as vehicle_annual_demand,
fu.potenzial as vehicle_annual_demand_for_mandant, 
fi.id_finanzart as financing_type_id, 
(select [financing_provider_id] from [FleetSalesIMPORT]..[lsy_financing_provider] where [financing_provider_name] = fu.leasinggeber) as financing_provider_id,--leasing_gebber
k.change_date as change_date
from fleetsales_20131128..kunde k 
left join fleetsales_20131128..kundentyp kt on kt.id_kundentyp = k.id_kundentyp left join fleetsales_20131128..interesse i on i.id_interesse = k.id_interesse
left join fleetsales_20131128..fuhrpark fu on fu.id_kunde = k.id_kunde 
left join fleetsales_20131128..finanzart fi on fi.id_finanzart = fu.id_finanzart left join fleetsales_20131128..herkunft2 h2 on k.id_herkunft2 = h2.id_herkunft2
----------------------------------------------------------------------------------------------------
where k.id_haendler is not null and k.firmname is not null 
and k.id_verkaufer+1000000 in (select dealer_person_id from FleetSalesIMPORT..dsy_dealer_person)
and k.id_kunde = @id 
END
	set @id = @id + 1
	set @idkunde = null
	set @idcustomer = null
END
GO
 
update [FleetSalesIMPORT]..[dcu_customer] set master_customer_id = k.id_hauptkunde+1000000
from fleetsales_20131128..kunde k 
where k.id_kunde+1000000 = [FleetSalesIMPORT]..[dcu_customer].customer_id
and k.id_hauptkunde+1000000 in (select id_kunde+1000000 from fleetsales_20131128..kunde)
and k.id_hauptkunde+1000000 in (select customer_id from [FleetSalesIMPORT]..[dcu_customer])
GO
--dcu_customer_person
/*import customer person
solve in next version:
solve salutation_id, null values and length of first_name and last_name, length of business_phone, private_phone, mobile, telefax
solve run without where condition, assure of is_driver
*/

declare @idmax int
declare @id int
declare @idcustomerperson int
declare @idkundeperson int
set @id = 1
select @idmax = max(id_mitarbeiter)+1 from  fleetsales_20131128..mitarbeiter
while @id<@idmax
begin

select @idkundeperson = id_mitarbeiter+1000000 from fleetsales_20131128..mitarbeiter where id_mitarbeiter = @id
select @idcustomerperson = customer_person_id from FleetSalesIMPORT..dcu_customer_person where customer_person_id = @idkundeperson

if @idcustomerperson is null
begin
insert into [FleetSalesIMPORT]..dcu_customer_person(customer_person_id,customer_id,salutation_id,job_name,
title,first_name,last_name,street,city,zip,birthday,business_phone,private_phone,mobile,fax,email,last_consent_to_personal_data_processing_id,
is_main,is_driver,active,comment,change_date)
select distinct 
m.id_mitarbeiter+1000000 as customer_person_id, 
k.id_kunde+1000000 as customer_id, 
case when m.id_anrede = 3 then null else m.id_anrede end as salutation_id,--x
p.po_name as job_name, 
m.titel as title, 
coalesce(left(m.vorname,30),'') as first_name, --x
coalesce(m.name,'') as last_name, --x
m.strasse as street, 
m.ort as city,
m.plz as zip, 
m.geburt_datum as birthday, 
left(m.telefon,20) as business_phone, --x
left(m.telefon2,20) as private_phone, --x
left(m.telefon3,20) as mobile,--x
left(m.telefax,20) as fax, --x
m.email as email, 
null as last_consent_to_personal_data_processing_id,
m.haupt as is_main, 
case when m.dw_fahrer= 1 then 1 when m.dw_fahrer=0 then 0 when m.dw_fahrer is null then 0 end as is_driver,--x
 m.aktiv as active, 
 m.bemerkung as comment, 
 m.change_date as change_date
from fleetsales_20131128..kunde k join fleetsales_20131128..mitarbeiter m on k.id_kunde = m.id_kunde
left join fleetsales_20131128..position p on p.id_position = m.id_position
----------------------------------------------------------------------------------------------------
where m.id_kunde+1000000 in (select customer_id from [FleetSalesIMPORT]..dcu_customer)
and m.id_mitarbeiter = @id 
END
	set @id = @id + 1
	set @idkundeperson = null
	set @idcustomerperson = null
	
END
GO
--dco_contact
/*import customer contacts
solve in next version:
assure of contact_type, solve contact_category_id, assure of contact_start date and contact_end_date
solve run without where condition
*/

declare @idmax int
declare @id int
declare @idcontact int
declare @idkontakt int
declare @xparamid int
set @id = 1
select @idmax = 10000+1 from  fleetsales_20131128..kontakt

declare qm_cursor cursor LOCAL for
	select distinct id_kontakt
		from fleetsales_20131128..kontakt
		order by id_kontakt
  open qm_cursor
  fetch next from qm_cursor into @xparamid

while (@@fetch_status = 0)--@id<@idmax
begin

select @idkontakt = id_kontakt+1000000 from fleetsales_20131128..kontakt where id_kontakt = @xparamid
select @idcontact = contact_id from FleetSalesIMPORT..dco_contact where contact_id = @idkontakt

if @idcontact is null
begin
insert into [FleetSalesIMPORT]..dco_contact(contact_id,dealer_id,customer_id,contact_state,contact_type,contact_category_id,
contact_start_date,contact_end_date,contact_created_by,contact_created_at,responsible_user_id,is_confidential)
select distinct 
ko.id_kontakt+1000000 as contact_id,
null as dealer_id, 
ko.id_kunde+1000000  as customer_id,
case ko.kontaktstatus when 0 then 'P' else 'C' end as contact_state,
case kr.ka_name when 'Telefon' then 'P' when 'e-mail' then 'E' when 'Persönlich vor Ort' then 'D' when 'Persönlich im Autohaus' then 'R' else 'O' end as contact_type, --x
coalesce((select contact_category_id from [FleetSalesIMPORT]..[dco_contact_category] where ka.ku_name = contact_category_name and 
mandant_id = (select mandant_id from FleetSalesIMPORT..lsy_mandant where mandant_code = 'P' )),91) as contact_category_id, --x
ko.kontaktdatum as contact_start_date, --x
null as contact_end_date,--x
ko.create_user+1000000 as contact_created_by, 
ko.create_date as contact_created_at, 
ko.id_benutzer+1000000 as responsible_user_id,
0 as is_confidential
from fleetsales_20131128..kontakt ko left join fleetsales_20131128..benutzer b on ko.id_benutzer = b.id_benutzer left join fleetsales_20131128..verkaufer v on v.id_verkaufer = b.id_verkaufer
join fleetsales_20131128..kunde k on ko.id_kunde = k.id_kunde left join fleetsales_20131128..kontaktaufgabe ka on ko.id_kontaktaufgabe = ka.id_kontaktaufgabe
left join fleetsales_20131128..kontaktart kr on kr.id_kontaktart = ko.id_kontaktart
-------------------------------------------------------------------------------
where ko.id_kunde+1000000 in (select customer_id from [FleetSalesIMPORT]..dcu_customer)
and ko.id_benutzer+1000000 in (select [user_id] from [FleetSalesIMPORT]..dsy_user)
and ko.create_user+1000000 in (select [user_id] from [FleetSalesIMPORT]..dsy_user)
and ko.id_kontakt = @xparamid 
END
	set @id = @id + 1
	set @idcontact = null
	set @idkontakt = null
fetch next from qm_cursor into @xparamid
  end--end of while

  close qm_cursor
  deallocate qm_cursor
GO
--dco_contact
/*import dealer contacts
solve in next version:
assure of contact_type, solve contact_category_id, assure of contact_start date and contact_end_date
solve run without where condition
*/

declare @idmax int
declare @id int
declare @idcontact int
declare @idkontakt int
set @id = 1
select @idmax = max(id_haendler_kontakt)+1 from  fleetsales_20131128..haendler_kontakt
while @id<@idmax
begin

select @idkontakt = id_haendler_kontakt+1500000 from fleetsales_20131128..haendler_kontakt where id_haendler_kontakt = @id
select @idcontact = contact_id from FleetSalesIMPORT..dco_contact where contact_id = @idkontakt

if @idcontact is null
begin
insert into [FleetSalesIMPORT]..dco_contact(contact_id,dealer_id,customer_id,contact_state,contact_type,contact_category_id,
contact_start_date,contact_end_date,contact_created_by,contact_created_at,responsible_user_id,is_confidential)
select distinct 
ko.id_haendler_kontakt+1500000 as contact_id,
ko.id_haendler+1000000 as dealer_id, 
null  as customer_id,
case ko.kontaktstatus when 0 then 'P' else 'C' end as contact_state,
case kr.ka_name when 'Telefon' then 'P' when 'e-mail' then 'E' when 'Persönlich vor Ort' then 'D' when 'Persönlich im Autohaus' then 'R' else 'O' end as contact_type, --x
coalesce((select contact_category_id from [FleetSalesIMPORT]..[dco_contact_category] where ka.ku_name = contact_category_name and 
mandant_id = (select mandant_id from FleetSalesIMPORT..lsy_mandant where mandant_code = 'P' )),91) as contact_category_id, --x
ko.kontaktdatum as contact_start_date, --x
null as contact_end_date,--x
ko.create_user+1000000 as contact_created_by, 
ko.create_date as contact_created_at, 
ko.id_benutzer+1000000 as responsible_user_id,
0 as is_confidential
from fleetsales_20131128..haendler_kontakt ko left join fleetsales_20131128..benutzer b on ko.id_benutzer = b.id_benutzer 
left join fleetsales_20131128..verkaufer v on v.id_verkaufer = b.id_verkaufer
left join fleetsales_20131128..kontaktaufgabe ka on ko.id_kontaktaufgabe = ka.id_kontaktaufgabe
left join fleetsales_20131128..kontaktart kr on kr.id_kontaktart = ko.id_kontaktart
-------------------------------------------------------------------------------------
where  ko.id_benutzer+1000000 in (select [user_id] from [FleetSalesIMPORT]..dsy_user)
and ko.create_user+1000000 in (select [user_id] from [FleetSalesIMPORT]..dsy_user)
and ko.id_haendler_kontakt = @id 
END
	set @id = @id + 1
	set @idkontakt = null
	set @idcontact = null
END
GO
--dcu_customer_vehicle_segment
/*import customer vehicle segment
solve in next version:
solve unique customer_id + vehicle_segment_id 
solve run without where condition
*/

declare @idmax int
declare @id int
declare @idvehiclesegment int
declare @idkundesegment int
set @id = 1
select @idmax = max(id_kunde_segment)+1 from  fleetsales_20131128..kunde_segment
while @id<@idmax
begin

select @idkundesegment = id_kunde_segment+1000000 from fleetsales_20131128..kunde_segment where id_kunde_segment = @id
select @idvehiclesegment = customer_vehicle_segment_id from FleetSalesIMPORT..[dcu_customer_vehicle_segment] where customer_vehicle_segment_id = @idkundesegment

if @idvehiclesegment is null
begin
insert into [FleetSalesIMPORT]..[dcu_customer_vehicle_segment](customer_vehicle_segment_id,vehicle_segment_id,
customer_id,total_vehicle_count,mandant_vehicle_count,change_date)
select distinct 
ks.id_kunde_segment+1000000 as customer_vehicle_segment_id,
(select top 1 vehicle_segment_id from FleetSalesIMPORT..lca_vehicle_segment where s.seg_name = vehicle_segment_name 
and mandant_id = (select mandant_id from FleetSalesIMPORT..lsy_mandant where mandant_code = 'P' )) as vehicle_segment_id, --x
ks.id_kunde+1000000 as customer_id,
ks.bestand_alle_marken as total_vehicle_count, 
ks.bestand_peugeot as mandant_vehicle_count,
getdate() as change_date
from [fleetsales_20131128]..[KUNDE_SEGMENT] ks join [fleetsales_20131128]..segment s on ks.id_segment = s.id_segment
----------------------------------------------------------------------------------------------------------------------
where (select top 1 vehicle_segment_id from FleetSalesIMPORT..lca_vehicle_segment where s.seg_name = vehicle_segment_name 
and mandant_id in (select mandant_id from FleetSalesIMPORT..lsy_mandant where mandant_code = 'P' )) is not null--x
and ks.id_kunde+1000000 in (select customer_id from [FleetSalesIMPORT]..dcu_customer) 
and s.seg_name not like 'H' and s.seg_aktiv = 1 and not exists (select * from fleetsales_20131128..kunde_segment where ks.id_segment = id_segment
and ks.id_kunde = id_kunde and ks.id_kunde_segment <> id_kunde_segment)
and ks.id_kunde_segment = @id 
END
	set @id = @id + 1
	set @idvehiclesegment = null
	set @idkundesegment = null
END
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
select @idmax = max(id_SEGMENT_GESAMTZAHL)+1 from  [fleetsales_20131128]..SEGMENT_GESAMTZAHL
while @id<@idmax
begin

select @idgesamtsegment = id_SEGMENT_GESAMTZAHL+1200000 from [fleetsales_20131128]..SEGMENT_GESAMTZAHL where id_SEGMENT_GESAMTZAHL = @id
select @idtotalsegment = customer_vehicle_segment_id from FleetSalesIMPORT..[dcu_customer_vehicle_segment] where customer_vehicle_segment_id = @idgesamtsegment

if @idtotalsegment is null
begin
insert into [FleetSalesIMPORT]..[dcu_customer_vehicle_segment](customer_vehicle_segment_id,customer_id,vehicle_segment_id,
total_vehicle_count,mandant_vehicle_count,change_date)
select distinct 
(select top 1 id_segment_gesamtzahl+1200000 from [fleetsales_20131128]..[SEGMENT_GESAMTZAHL] where ID_KUNDE = sg.ID_KUNDE) as customer_vehicle_segment_id,--x
sg.id_kunde+1000000 as customer_id,
(select top 1 vehicle_segment_id from FleetSalesIMPORT..lca_vehicle_segment where vehicle_segment_code like 'TOTAL' 
and mandant_id = (select mandant_id from FleetSalesIMPORT..lsy_mandant where mandant_code = 'P' )) as vehicle_segment_id, 
(select top 1 GESAMTZAHL_ALLE from [fleetsales_20131128]..[SEGMENT_GESAMTZAHL] where ID_KUNDE = sg.ID_KUNDE) as total_vehicle_count,--x
sg.GESAMTZAHL_PEUGEOT as mandant_vehicle_count,
GETDATE() as change_date
from [fleetsales_20131128]..[SEGMENT_GESAMTZAHL] sg
where sg.id_kunde+1000000 in (select customer_id from [FleetSalesIMPORT]..dcu_customer) --x
and sg.id_SEGMENT_GESAMTZAHL = @id 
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
set @idrole =1500001
select @idmax = max(id_benutzer)+1 from  fleetsales_20131128..benutzer
while @id<@idmax
begin

select @idbenutzer = id_benutzer+1500000 from fleetsales_20131128..benutzer where id_benutzer = @id
select @iduser = user_id from FleetSalesIMPORT..dsy_user_role where user_id = @idbenutzer

if @iduser is null
begin
insert into [FleetSalesIMPORT]..dsy_user_role ([user_role_id],[user_id],[user_role_def_id],mandant_id,change_date)
select top 1 @idrole as user_role_def_id, 
b.id_benutzer+1000000 as [user_id],
case when b.zugriff&8 >0 and b.zugriff >= 8 then 9
when zugriff&16 >0 and zugriff = 16 and rbm = 1 and aktiv = 1  then 4 else 10 end as [user_role_def_id],--x
(select mandant_id from FleetSalesIMPORT..lsy_mandant where mandant_code = 'P' ) as mandant_id,
getdate() as change_date
from fleetsales_20131128..benutzer b 
--------------------------------------
where id_benutzer+1000000 not in (select [user_id] from [FleetSalesIMPORT]..dsy_user_role)
and id_benutzer+1000000 in (select [user_id] from [FleetSalesIMPORT]..dsy_user)
and b.id_benutzer = @id 
if @idbenutzer = @id+1500000 begin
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
select @idmax = count(*)+1 from  fleetsales_20131128..distrikt
while @id<@idmax
begin
insert into [FleetSalesIMPORT]..dsy_user_sales_area([user_sales_area_id],[user_id],sales_area_id,mandant_id,responsible)
select top 1
@iduserarea as [user_sales_area_id],
d.id_benutzer+1000000 as [user_id],
(select sales_area_id from FleetSalesIMPORT..lsy_sales_area where sales_area_code = d.dist_nr 
and mandant_id =(select mandant_id from FleetSalesIMPORT..lsy_mandant where mandant_code = 'P' )) as sales_area_id,
(select mandant_id from FleetSalesIMPORT..lsy_mandant where mandant_code = 'P' ) as mandant_id,
case when d.id_benutzer in (select id_benutzer from fleetsales_20131128..benutzer where (rbm = 1 and aktiv = 1 and zugriff = 16)) then 1 else 0 end as responsible
 from fleetsales_20131128..distrikt d
 -------------------------------------------------
 where  not exists (select [user_sales_area_id] from [FleetSalesIMPORT]..dsy_user_sales_area sa where d.dist_nr = (select sales_area_code 
 from FleetSalesIMPORT..lsy_sales_area where sa.sales_area_id = sales_area_id) 
 and d.ID_BENUTZER+1000000=[user_id] and mandant_id=(select mandant_id from FleetSalesIMPORT..lsy_mandant where mandant_code = 'P'))
 and id_benutzer+1000000 in (select [user_id] from [FleetSalesIMPORT]..dsy_user)--x
 and not exists (select [user_sales_area_id] from [FleetSalesIMPORT]..dsy_user_sales_area where user_sales_area_id =@iduserarea)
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
select @idmax = max(id_dokumente)+1 from  fleetsales_20131128..dokumente
while @id<@idmax
begin

select @iddokument = id_dokumente+1000000 from fleetsales_20131128..dokumente where id_dokumente = @id
select @iddocument = [resource_data_id] from FleetSalesIMPORT..[dre_resource_data] where [resource_data_id] = @iddokument

if @iddocument is null
begin
insert into FleetSalesIMPORT..[dre_resource_data]([resource_data_id],[bin_resource_data],[text_resource_data],[resource_data_format_type],
[data_size],[stored_data_size],change_date)
select distinct d.ID_DOKUMENTE+1000000 as [resource_data_id],
null as [bin_resource_data],
null as [text_resource_data],
'B' as [resource_data_format_type],
800 as [data_size],
800 as [stored_data_size],
GETDATE() as change_date
 from  dokumente d
 where d.id_dokumente = @id 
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
select @idmax = max(id_dokumente)+1 from  fleetsales_20131128..dokumente
while @id<@idmax
begin

select @iddokument = id_dokumente+1000000 from fleetsales_20131128..dokumente where id_dokumente = @id
select @iddocument = [document_id] from FleetSalesIMPORT..[dre_document] where [document_id] = @iddokument

if @iddocument is null
begin
insert into [FleetSalesIMPORT]..[dre_document] (document_id,name,[filename],comment,[resource_data_id],temporal,change_date)
select d.ID_DOKUMENTE+1000000 as document_id,
left(d.DOKUMENT_NAME,100) as name,
d.DOKUMENT_FILE_NAME as [filename],
d.BEZEICHNUNG as comment,
d.ID_DOKUMENTE+1000000 as [resource_data_id],--x
0 as temporal,
GETDATE() as change_date
 from  dokumente d 
  where d.id_dokumente = @id 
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
select @idmax = max(id_dokumente)+1 from  fleetsales_20131128..dokumente
while @id<@idmax
begin

select @iddokument = id_dokumente+1000000 from fleetsales_20131128..dokumente where id_dokumente = @id
select @iddocument = [document_id] from FleetSalesIMPORT..[dcu_customer_document] where [document_id] = @iddokument

if @iddocument is null
begin
insert into [FleetSalesIMPORT]..[dcu_customer_document] ([customer_document_id],[customer_id],document_id
,keyword,sort_order,change_date)
select d.ID_DOKUMENTE+1000000 as [customer_document_id],
d.ID_KUNDE +1000000 as [customer_id],
d.ID_DOKUMENTE+1000000 as document_id,
'test' as keyword,
(select COUNT(*) from [FleetSalesIMPORT]..[dcu_customer_document] where customer_id = d.id_kunde+1000000)+1 as sort_order,
GETDATE() as change_date
 from  fleetsales_20131128..dokumente d 
  where d.id_dokumente = @id 
  and d.ID_KUNDE+1000000 in (select customer_id from [FleetSalesIMPORT]..dcu_customer)
  and d.ID_KUNDE is not null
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
select @idmax = max(id_dokumente)+1 from  fleetsales_20131128..dokumente
while @id<@idmax
begin

select @iddokument = id_dokumente+1000000 from fleetsales_20131128..dokumente where id_dokumente = @id
select @iddocument = [document_id] from FleetSalesIMPORT..[dsy_dealer_document] where [document_id] = @iddokument

if @iddocument is null
begin
insert into [FleetSalesIMPORT]..[dsy_dealer_document] ([dealer_document_id],[dealer_id],document_id
,keyword,sort_order,change_date)
select d.ID_DOKUMENTE+1000000 as [dealer_document_id],
d.ID_HAENDLER +1000000 as [dealer_id],
d.ID_DOKUMENTE+1000000 as document_id,
'test' as keyword,
(select COUNT(*) from [FleetSalesIMPORT]..[dsy_dealer_document] where dealer_id = d.id_HAENDLER+1000000)+1 as sort_order,
GETDATE() as change_date
 from  fleetsales_20131128..dokumente d 
  where d.id_dokumente = @id 
  and d.id_haendler is not null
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
select @idmax = max(id_news)+1 from  fleetsales_20131128..news
while @id<@idmax
begin

select @idnews = id_news+1000000 from fleetsales_20131128..news where id_news = @id
select @idnewsen = news_id from FleetSalesIMPORT..[dsy_news] where news_id = @idnews

if @idnewsen is null
begin
insert into FleetSalesIMPORT..[dsy_news](news_id,mandant_id,title,[description],active,valid_since,valid_until,change_Date)
select distinct
n.ID_NEWS+1000000 as news_id,
(select mandant_id from FleetSalesIMPORT..lsy_mandant where mandant_code = 'P' ) as mandant_id,
n.HEADER as title,
n.CONTENT as [description],
n.ACTIVE as active,
n.VALID_FROM as valid_since,
n.VALID_till as valid_until,
coalesce(n.change_date,GETDATE()) as change_Date
 from fleetsales_20131128..NEWS n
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
*/
declare @idmax int
declare @id int
declare @idnewsdokument int
declare @idnewsdocument int
set @id = 1
select @idmax = max(id_news)+1 from  fleetsales_20131128..NEWS_DOCUMENT
while @id<@idmax
begin

select @idnewsdokument = ID_NEWS_DOCUMENT+1000000 from fleetsales_20131128..NEWS_DOCUMENT where ID_NEWS_DOCUMENT = @id
select @idnewsdocument = [news_document_id] from FleetSalesIMPORT..[dsy_news_document] where [news_document_id] = @idnewsdokument

if @idnewsdocument is null
begin
insert into [FleetSalesIMPORT]..[dsy_news_document] ([news_document_id],[news_id],document_id,change_date)
select distinct
n.ID_NEWS_DOCUMENT+1000000 as [news_document_id],
n.ID_NEWS +1000000 as [news_id],
@id+1000000 as document_id,
coalesce(n.change_date,getdate()) as change_date
from NEWS_DOCUMENT n
where n.ID_NEWS_DOCUMENT = @id 
END
	set @id = @id + 1
	set @idnewsdocument = null
	set @idnewsdokument = null
END
GO
--B-binarni, Z-zabaleny
select * from NEWS_DOCUMENT
