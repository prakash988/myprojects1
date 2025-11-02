update dcu_contract
set last_contract_history_id = ch.contract_history_id
from dcu_contract_history ch
where dcu_contract.contract_id = ch.contract_id
and ch.contract_history_id = ((select top 1 ch1.contract_history_id from dcu_contract_history ch1 
where ch.contract_id = ch1.contract_id order by contract_history_id desc))
--and ch1.contract_history_id <>(select top 1 contract_history_id from dcu_contract_history 
--where contract_id = ch1.contract_id order by [contract_state_changed_at] desc) 
--order by ch1.[contract_state_changed_at] desc))
GO

--dcu_contract
update dcu_contract
set last_contract_history_id = ch.contract_history_id
from dcu_contract_history ch
where dcu_contract.contract_id = ch.contract_id and dcu_contract.last_contract_history_id is null
GO


update dsy_dealer_person set sso_user_id = su.sso_user_id,change_date = GETDATE()
from esy_sso_user su 
where SU.first_name = dsy_dealer_person.first_name and su.last_name = dsy_dealer_person.last_name
and dsy_dealer_person.sso_user_id is null
and su.rrdi_number in (select rrdi_number from dsy_dealer d1 join dsy_dealer_person dp1 on d1.dealer_id = dp1.dealer_id
where dsy_dealer_person.dealer_person_id = dp1.dealer_person_id)
and exists (select su1.last_name,su1.first_name,dp.last_name,dp.first_name,COUNT(*) from dsy_dealer_person dp 
left join esy_sso_user su1 on dp.first_name = su1.first_name and dp.last_name = su1.last_name
and dp.sso_user_id is null where su1.sso_user_id is not null and su.sso_user_id = su1.sso_user_id
group by su1.last_name,su1.first_name,dp.last_name,dp.first_name
having COUNT(*) = 1)
GO


--updating sort_order
update lcu_contract_condition_car_model set sort_order = sort_order + 1000000
GO

declare @id int
set @id=2

while @id <1000
begin
update lcu_contract_condition_car_model set sort_order = @id
where car_model_id = (select top 1 cm.car_model_id from lca_car_model cm 
join lcu_contract_condition_car_model cccm on cm.car_model_id = cccm.car_model_id
where cccm.sort_order >= @id)
set @id = @id +1
end
GO

update lcu_contract_condition_car_model
set sort_order = sort_order + 10000
GO


update lcu_contract_condition_car_model_bonus set discount_to = 99.99
where contract_condition_car_model_bonus_id in (
select contract_condition_car_model_bonus_id from lcu_contract_condition_car_model_bonus  cccmb
where cccmb.contract_condition_car_model_bonus_id in (select top 1 contract_condition_car_model_bonus_id
from lcu_contract_condition_car_model_bonus where cccmb.contract_condition_car_model_id = contract_condition_car_model_id
order by discount_to desc))
GO

--peugeot documents
update rd set rd.[bin_resource_data] = rdi.[bin_resource_data],rd.[resource_data_format_type] = rdi.[resource_data_format_type],
   rd.data_size = rdi.data_size,rd.[stored_data_size] = rdi.[stored_data_size]
   FROM [FleetSalesIMPORT].[dbo].[import_dre_document] a
  join dre_document b on (a.name+case when a.filename is null then '' else '.' end+coalesce(a.filename,'')) = b.filename
  left join [dcu_customer_document] c on b.document_id = c.document_id
  left join dre_resource_data rd on rd.resource_data_id = b.resource_data_id
  
  left join [FleetSalesIMPORT].[dbo].import_dre_resource_data rdi on rdi.resource_data_id = a.resource_data_id
  where c.customer_id = a.external_id+1000000 and a.haendler is null
  GO
  
   update b set b.name = left(a.name,100),b.filename=coalesce(a.filename,'')
   FROM [FleetSalesIMPORT].[dbo].[import_dre_document] a
  join dre_document b on (a.name+case when a.filename is null then '' else '.' end+coalesce(a.filename,'')) = b.filename
  left join [dcu_customer_document] c on b.document_id = c.document_id
  left join dre_resource_data rd on rd.resource_data_id = b.resource_data_id
    left join [FleetSalesIMPORT].[dbo].import_dre_resource_data rdi on rdi.resource_data_id = a.resource_data_id
  where c.customer_id = a.external_id+1000000 and a.haendler is null
 GO
  
   update rd set rd.[bin_resource_data] = rdi.[bin_resource_data],rd.[resource_data_format_type] = rdi.[resource_data_format_type],
   rd.data_size = rdi.data_size,rd.[stored_data_size] = rdi.[stored_data_size]
   FROM [FleetSalesIMPORT].[dbo].[import_dre_document] a
  join dre_document b on (a.name+case when a.filename is null then '' else '.' end+coalesce(a.filename,'')) = b.filename
  left join [dsy_dealer_document] c on b.document_id = c.document_id
  left join dre_resource_data rd on rd.resource_data_id = b.resource_data_id
  left join [FleetSalesIMPORT].[dbo].import_dre_resource_data rdi on rdi.resource_data_id = a.resource_data_id
  where c.dealer_id = a.external_id+1000000 and a.haendler =1
  GO
  
   update b set b.name = left(a.name,100),b.filename=coalesce(a.filename,'')
   FROM [FleetSalesIMPORT].[dbo].[import_dre_document] a
  join dre_document b on (a.name+case when a.filename is null then '' else '.' end+coalesce(a.filename,'')) = b.filename
  left join [dsy_dealer_document] c on b.document_id = c.document_id
  left join dre_resource_data rd on rd.resource_data_id = b.resource_data_id
    left join [FleetSalesIMPORT].[dbo].import_dre_resource_data rdi on rdi.resource_data_id = a.resource_data_id
  where c.dealer_id = a.external_id+1000000 and a.haendler =1
  GO

--citroen documents
update rd set rd.[bin_resource_data] = rdi.[bin_resource_data],rd.[resource_data_format_type] = rdi.[resource_data_format_type],
   rd.data_size = rdi.data_size,rd.[stored_data_size] = rdi.[stored_data_size]
   FROM [FleetSalesIMPORT].[dbo].[import_dre_document] a
  join dre_document b on (a.name+case when a.filename is null then '' else '.' end+coalesce(a.filename,'')) = b.filename
  left join [dcu_customer_document] c on b.document_id = c.document_id
  left join dre_resource_data rd on rd.resource_data_id = b.resource_data_id
  
  left join [FleetSalesIMPORT].[dbo].import_dre_resource_data rdi on rdi.resource_data_id = a.resource_data_id
  where c.customer_id = a.external_id+1500000 and a.haendler is null
  GO
  
   update b set b.name = left(a.name,100),b.filename=coalesce(a.filename,'')
   FROM [FleetSalesIMPORT].[dbo].[import_dre_document] a
  join dre_document b on (a.name+case when a.filename is null then '' else '.' end+coalesce(a.filename,'')) = b.filename
  left join [dcu_customer_document] c on b.document_id = c.document_id
  left join dre_resource_data rd on rd.resource_data_id = b.resource_data_id
    left join [FleetSalesIMPORT].[dbo].import_dre_resource_data rdi on rdi.resource_data_id = a.resource_data_id
  where c.customer_id = a.external_id+1500000 and a.haendler is null
 GO
  
   update rd set rd.[bin_resource_data] = rdi.[bin_resource_data],rd.[resource_data_format_type] = rdi.[resource_data_format_type],
   rd.data_size = rdi.data_size,rd.[stored_data_size] = rdi.[stored_data_size]
   FROM [FleetSalesIMPORT].[dbo].[import_dre_document] a
  join dre_document b on (a.name+case when a.filename is null then '' else '.' end+coalesce(a.filename,'')) = b.filename
  left join [dsy_dealer_document] c on b.document_id = c.document_id
  left join dre_resource_data rd on rd.resource_data_id = b.resource_data_id
  left join [FleetSalesIMPORT].[dbo].import_dre_resource_data rdi on rdi.resource_data_id = a.resource_data_id
  where c.dealer_id = a.external_id+1500000 and a.haendler =1
  GO
  
   update b set b.name = left(a.name,100),b.filename=coalesce(a.filename,'')
   FROM [FleetSalesIMPORT].[dbo].[import_dre_document] a
  join dre_document b on (a.name+case when a.filename is null then '' else '.' end+coalesce(a.filename,'')) = b.filename
  left join [dsy_dealer_document] c on b.document_id = c.document_id
  left join dre_resource_data rd on rd.resource_data_id = b.resource_data_id
    left join [FleetSalesIMPORT].[dbo].import_dre_resource_data rdi on rdi.resource_data_id = a.resource_data_id
  where c.dealer_id = a.external_id+1500000 and a.haendler =1
  GO
  
  
  update cccm set sort_order = vm.ordering
from [fleetsales_20140418]..vereinbarung_modell vm join lca_car_model cm on vm.vm_name = cm.car_model_name
and vm.jahr = 2014 join lcu_contract_condition_car_model cccm on cccm.car_model_id = cm.car_model_id
GO

update cccm set sort_order = vm.ordering
from citroen_fleetsales_hot_20140418..vereinbarung_modell vm join lca_car_model cm on vm.vm_name = cm.car_model_name
and vm.jahr = 2014 join lcu_contract_condition_car_model cccm on cccm.car_model_id = cm.car_model_id
GO

--table_sequence
declare @table nvarchar(100)
declare @column nvarchar(100)
DECLARE @sql NVARCHAR(4000)

declare change cursor for
select TABLE_NAME from information_schema.COLUMNS where COLUMN_NAME = 'change_date'

OPEN change 
FETCH NEXT FROM change INTO @table
WHILE @@fetch_status = 0 
begin
 SET @sql = 'update ' + @table +  ' set change_date = getdate() where change_date is null'
  PRINT @sql  
  exec sp_executesql @sql
  FETCH NEXT FROM change INTO @table
END
CLOSE change
DEALLOCATE change

GO

declare @table nvarchar(100)
declare @column nvarchar(100)
DECLARE @sql NVARCHAR(4000)

declare change cursor for
select TABLE_NAME from information_schema.COLUMNS where COLUMN_NAME = 'valid_until'

OPEN change 
FETCH NEXT FROM change INTO @table
WHILE @@fetch_status = 0 
begin
 SET @sql = 'update ' + @table +  ' set valid_until = cast(convert(nvarchar,[valid_until],102 )+'' 23:59:59.999'' as datetime2(3))'
  PRINT @sql  
  exec sp_executesql @sql
  FETCH NEXT FROM change INTO @table
END
CLOSE change
DEALLOCATE change
GO

declare @table nvarchar(100)
declare @column nvarchar(100)
DECLARE @sql NVARCHAR(4000)

declare change cursor for
select TABLE_NAME from information_schema.COLUMNS where COLUMN_NAME = 'valid_since'

OPEN change 
FETCH NEXT FROM change INTO @table
WHILE @@fetch_status = 0 
begin
 SET @sql = 'update ' + @table +  ' set valid_since = cast(convert(nvarchar,[valid_since],102 )+'' 00:00:00.000'' as datetime2(3))'
  PRINT @sql  
  exec sp_executesql @sql
  FETCH NEXT FROM change INTO @table
END
CLOSE change
DEALLOCATE change
GO

declare @year int
set @year = 2005

while @year<2015
begin

 update cccm set sort_order = vm.ordering
from [fleetsales_20140418]..vereinbarung_modell vm join lca_car_model cm on vm.vm_name = cm.car_model_name
and vm.jahr = @year join lcu_contract_condition_car_model cccm on cccm.car_model_id = cm.car_model_id
join [lcu_contract_condition] cc on cc.[contract_condition_id] = cccm.[contract_condition_id]
where YEAR(cc.valid_since) = @year
set @year = @year + 1
end
GO

declare @year int
set @year = 2005

while @year<2015
begin

 update cccm set sort_order = vm.ordering
from citroen_fleetsales_hot_20140418..vereinbarung_modell vm join lca_car_model cm on vm.vm_name = cm.car_model_name
and vm.jahr = @year join lcu_contract_condition_car_model cccm on cccm.car_model_id = cm.car_model_id
join [lcu_contract_condition] cc on cc.[contract_condition_id] = cccm.[contract_condition_id]
where YEAR(cc.valid_since) = @year
set @year = @year + 1
end
GO


declare @year int
set @year = 2005

while @year<2015
begin

 update cccm set active = vm.vm_aktiv
from [fleetsales_20140418]..vereinbarung_modell vm join lca_car_model cm on vm.vm_name = cm.car_model_name
and vm.jahr = @year join lcu_contract_condition_car_model cccm on cccm.car_model_id = cm.car_model_id
join [lcu_contract_condition] cc on cc.[contract_condition_id] = cccm.[contract_condition_id]
where YEAR(cc.valid_since) = @year
set @year = @year + 1
end
GO

declare @year int
set @year = 2005

while @year<2015
begin

 update cccm set active = vm.vm_aktiv
from citroen_fleetsales_hot_20140418..vereinbarung_modell vm join lca_car_model cm on vm.vm_name = cm.car_model_name
and vm.jahr = @year join lcu_contract_condition_car_model cccm on cccm.car_model_id = cm.car_model_id
join [lcu_contract_condition] cc on cc.[contract_condition_id] = cccm.[contract_condition_id]
where YEAR(cc.valid_since) = @year
set @year = @year + 1
end
GO

update [dcu_customer] set [customer_care_type] = 'K', [responsible_dealer_person_id] = null,
customer_classification_id = 1
where dealer_id = 1000882
GO

update [dcu_customer] set [customer_care_type] = 'K', [responsible_dealer_person_id] = null,
customer_classification_id = 101
where dealer_id = 1500365
GO

update [dcu_customer] set [customer_care_type] = 'K', [responsible_dealer_person_id] = null,
customer_classification_id = 1
where dealer_id = 1000365
GO

update [dcu_customer] set customer_name = REPLACE(customer_name,'{Firmenname}','')
where customer_name like '%firmenname%' 
GO

update dsy_dealer_person set dealer_id = 1000365 where dealer_id = 1000882
GO
  update dsy_dealer_document set dealer_id = 1000365 where dealer_id = 1000882
  GO
  update dcu_customer set dealer_id = 1000365 where dealer_id = 1000882
  GO
  update dcu_customer_dealer_access set dealer_id = 1000365 where dealer_id = 1000882
  GO
  update dta_task set dealer_id = 1000365 where dealer_id = 1000882
  GO
  update dco_contact set dealer_id = 1000365 where dealer_id = 1000882
  GO
  update dcu_contract set dealer_id = 1000365 where dealer_id = 1000882
  GO
  delete from dsy_dealer where dealer_id = 1000882
  GO
  
  
  update esy_sso_user set user_id = null where active = 0
  GO
  
  
  update esy_sso_user set user_id = null, change_date = GETDATE()
where sso_user_id = (select top 1 e.sso_user_id from esy_sso_user  e where e.user_id = esy_sso_user.user_id)
and user_id in(1000463,1000488,1000449,1000520,1001623,1001140,1000550,1001792,1002168,1002464,1002827)
GO

delete from dsy_dealer_document where document_id in (
select document_id from [dre_document] where LEN(filename) > 4)
GO

delete from dcu_customer_document where document_id in (
select document_id from [dre_document] where LEN(filename) > 4)
GO

delete from [dre_document] where LEN(filename) > 4
GO

delete from dre_resource_data where resource_data_id not in (select resource_data_id from dre_document)
GO

delete from lcu_contract_condition_car_model
  where contract_condition_car_model_id not in (select contract_condition_car_model_id from lcu_contract_condition_car_model_bonus)
  and contract_condition_car_model_id not in (select contract_condition_car_model_id from dcu_contract_car_model_bonus)
  GO
  
  delete from lcu_contract_condition
  where contract_condition_id not in (select contract_condition_id from lcu_contract_condition_car_model)
  and contract_condition_id not in (select contract_condition_id from dcu_contract_period)
  GO
  
  select * from INFORMATION_SCHEMA.COLUMNS where COLUMN_NAME like 'contract_condition_id'
  
  update dcu_customer
  set create_date = k.create_date
  from citroen_fleetsales_hot_20140418..KUNDE k
  where customer_id = k.ID_KUNDE +1500000
  GO
  
  update dcu_customer
  set create_user_id = k.CREATE_USER+1500000
  from citroen_fleetsales_hot_20140418..KUNDE k
  where customer_id = k.ID_KUNDE +1500000
  and k.CREATE_USER +1500000 in (select USER_ID from dsy_user)
  GO
  
  update dcu_customer
  set change_user_id = k.CHANGE_USER+1500000
  from citroen_fleetsales_hot_20140418..KUNDE k
  where customer_id = k.ID_KUNDE +1500000
  and k.CHANGE_USER +1500000 in (select USER_ID from dsy_user)
  GO
  
  update dcu_customer
  set customer_address_changed_by = k.CHANGE_USER+1500000
  from citroen_fleetsales_hot_20140418..KUNDE k
  where customer_id = k.ID_KUNDE +1500000
  and k.CHANGE_USER +1500000 in (select USER_ID from dsy_user)
  GO
  
  update dcu_customer
  set customer_address_changed_by = k.CHANGE_USER+1000000
  from fleetsales_20140418..KUNDE k
  where customer_id = k.ID_KUNDE +1000000
  and k.CHANGE_USER +1000000 in (select USER_ID from dsy_user)
  GO
  
  update dcu_customer
  set customer_address_changed_at = k.CHANGE_DATE
  from citroen_fleetsales_hot_20140418..KUNDE k
  where customer_id = k.ID_KUNDE +1500000
  GO
  
  update dcu_customer
  set customer_address_changed_at = k.CHANGE_DATE
  from fleetsales_20140418..KUNDE k
  where customer_id = k.ID_KUNDE +1000000
  GO
  
  update dcu_customer
  set customer_profile_changed_by = k.CHANGE_USER+1000000
  from [fleetsales_20140418]..KUNDE k
  where customer_id = k.ID_KUNDE +1000000
  and k.CHANGE_USER +1000000 in (select USER_ID from dsy_user)
  GO
  
  update dcu_customer
  set customer_profile_changed_by = k.CHANGE_USER+1500000
  from citroen_fleetsales_hot_20140418..KUNDE k
  where customer_id = k.ID_KUNDE +1500000
  and k.CHANGE_USER +1500000 in (select USER_ID from dsy_user)
  GO
  
 alter table dcu_customer
  disable trigger all
    
  update dcu_customer
  set customer_profile_changed_at = coalesce(k.CHANGE_DATE,k.create_date)
  from [fleetsales_20140418]..KUNDE k
  where customer_id = k.ID_KUNDE +1000000
  GO
  
  alter table dcu_customer
  enable trigger all
  
  update dcu_customer
  set customer_profile_changed_at = coalesce(k.CHANGE_DATE,k.create_date)
  from citroen_fleetsales_hot_20140418..KUNDE k
  where customer_id = k.ID_KUNDE +1500000
  GO
  
  update dcu_customer
  set vehicle_profile_changed_by = coalesce(ks.CHANGE_USER+1000000,ks.create_USER+1000000)
  from [fleetsales_20140418]..KUNDE k join [fleetsales_20140418]..KUNDE_SEGMENT ks on k.ID_KUNDE = ks.ID_KUNDE
  where customer_id = k.ID_KUNDE +1000000
  and ks.CHANGE_USER +1000000 in (select USER_ID from dsy_user)
  GO
  
  update dcu_customer
  set vehicle_profile_changed_by = coalesce(ks.CHANGE_USER+1500000,ks.create_USER+1500000)
  from citroen_fleetsales_hot_20140418..KUNDE k join citroen_fleetsales_hot_20140418..KUNDE_SEGMENT ks on k.ID_KUNDE = ks.ID_KUNDE
  where customer_id = k.ID_KUNDE +1500000
  and ks.CHANGE_USER +1500000 in (select USER_ID from dsy_user)
  GO
  
  update dcu_customer
  set vehicle_profile_changed_at = coalesce(ks.CHANGE_DATE,ks.create_date)
  from [fleetsales_20140418]..KUNDE k join [fleetsales_20140418]..KUNDE_SEGMENT ks on k.ID_KUNDE = ks.ID_KUNDE
  where customer_id = k.ID_KUNDE +1000000
  GO
  
  update dcu_customer
  set vehicle_profile_changed_at = coalesce(ks.CHANGE_DATE,ks.create_date)
  from citroen_fleetsales_hot_20140418..KUNDE k join citroen_fleetsales_hot_20140418..KUNDE_SEGMENT ks on k.ID_KUNDE = ks.ID_KUNDE
  where customer_id = k.ID_KUNDE +1500000
  GO
  
  select * from [dcu_customer] where isnumeric(zip) =0 and zip is not null
  and LEN(zip) >= 1
  and zip not like '%[0-9]%' and city is null
  
  update [dcu_customer_person] set zip = m.plz,city=m.ort from citroen_fleetsales_hot_20140418..MITARBEITER m
  where m.ID_MITARBEITER+1500000 = [dcu_customer_person].customer_person_id
  and zip<>plz
  
update [dcu_customer]
set zip = null where zip like 'Lauda'
GO

update [dcu_customer]
set zip = '53340',city = 'Meck' where zip like '53340 Meck'
GO

update [dcu_customer_person]
set zip = null, city = zip
where isnumeric(zip) =0
  and LEN(zip) >= 1
  and zip not like '%[0-9]%' and city is null
GO

update [dcu_customer_person]
set zip = city,city=zip where isnumeric(zip) =0
  and LEN(zip) >= 1
  and zip not like '%[0-9]%' and city like '%41%'
  GO
  
  update [dcu_customer_person]
set zip = null where isnumeric(zip) =0
  and LEN(zip) >= 1
  and zip not like '%[0-9]%'
  GO
  
  update [dcu_customer_person]
set zip = REPLACE(zip,'Bln',''),city = 'Bln' where isnumeric(zip) =0
  and LEN(zip) >= 1
  and zip like '%Bln%'
  GO
  
   update [dcu_customer_person]
set zip = REPLACE(zip,'Augs',''),city = 'Augs' where isnumeric(zip) =0
  and LEN(zip) >= 1
  and zip like '%Augs%'
  GO
  
  update [dcu_customer_person]
set zip = REPLACE(zip,'Kiel',''),city = 'Kiel' where isnumeric(zip) =0
  and LEN(zip) >= 1
  and zip like '%Kiel%'
  GO
  
   update [dcu_customer_person]
set zip = REPLACE(zip,'St.',''),city = 'St.' where isnumeric(zip) =0
  and LEN(zip) >= 1
  and zip like '%St.%'
  GO
  
  update [dcu_customer_person]
set zip = REPLACE(zip,'Wath',''),city = 'Wath' where isnumeric(zip) =0
  and LEN(zip) >= 1
  and zip like '%Wath%'
  GO
  
  update [dcu_customer_person]
set zip = REPLACE(zip,'Dill',''),city = 'Dill' where isnumeric(zip) =0
  and LEN(zip) >= 1
  and zip like '%Dill%'
  GO
  
  update dsy_user set first_name = v.VORNAME,last_name = v.NAME
from citroen_fleetsales_hot_20140418..benutzer b join citroen_fleetsales_hot_20140418..verkaufer v on b.id_verkaufer = v.id_verkaufer
where b.ID_BENUTZER+1500000 = dsy_user.user_id
and dsy_user.last_name like 'Unbekannt'
GO

  update dsy_user set first_name = v.VORNAME,last_name = v.NAME
from [fleetsales_20140418]..benutzer b join [fleetsales_20140418]..verkaufer v on b.id_verkaufer = v.id_verkaufer
where b.ID_BENUTZER+1000000 = dsy_user.user_id
and (dsy_user.last_name like 'Unbekannt' or dsy_user.last_name like '')
GO

select * from dsy_user where last_name like ''

update dcu_customer set customer_type = 'P', change_date = GETDATE(),change_user_id=1000001
where customer_type in ('C','P','E','F')
and customer_id in (select k.id_kunde+1000000 from [fleetsales_20140418]..KUNDE k join [fleetsales_20140418]..vereinbarung v on k.ID_KUNDE = v.ID_KUNDE
where v.ID_VEREINBARUNG_TYP = 1 and v.ID_KUNDE not in(select ID_KUNDE from [fleetsales_20140418]..vereinbarung where ID_VEREINBARUNG_TYP <> 1))
GO



---smazani zdokumentovanych kontaktu starsich nez 2009
delete from dco_contact_participant where contact_id in 
(select ID_KONTAKT + 1000000 from [fleetsales_20140418]..kontakt where year(kontaktdatum) < 2009 and KONTAKTSTATUS = 1)

delete from dco_contact_protocol where contact_id in 
(select ID_KONTAKT + 1000000 from [fleetsales_20140418]..kontakt where year(kontaktdatum) < 2009)

delete from dco_contact where contact_id in 
(select ID_KONTAKT + 1000000 from [fleetsales_20140418]..kontakt where year(kontaktdatum) < 2009)

delete from dco_contact_participant where contact_id in 
(select ID_haendler_KONTAKT + 1400000 from [fleetsales_20140418]..haendler_kontakt where year(kontaktdatum) < 2009 )

delete from dco_contact_protocol where contact_id in 
(select ID_haendler_KONTAKT + 1400000 from [fleetsales_20140418]..haendler_kontakt where year(kontaktdatum) < 2009 )

delete from dco_contact where contact_id in 
(select ID_haendler_KONTAKT + 1400000 from [fleetsales_20140418]..haendler_kontakt where year(kontaktdatum) < 2009 )

delete from dco_contact_participant where contact_id in 
(select ID_KONTAKT + 1500000 from citroen_fleetsales_hot_20140418..kontakt where year(kontaktdatum) < 2009  )

delete from dco_contact_protocol where contact_id in 
(select ID_KONTAKT + 1500000 from citroen_fleetsales_hot_20140418..kontakt where year(kontaktdatum) < 2009  )

delete from dco_contact where contact_id in 
(select ID_KONTAKT + 1500000 from citroen_fleetsales_hot_20140418..kontakt where year(kontaktdatum) < 2009  )

delete from dco_contact_participant where contact_id in 
(select ID_haendler_KONTAKT + 1550000 from citroen_fleetsales_hot_20140418..haendler_kontakt where year(kontaktdatum) < 2009 )

delete from dco_contact_protocol where contact_id in 
(select ID_haendler_KONTAKT + 1550000 from citroen_fleetsales_hot_20140418..haendler_kontakt where year(kontaktdatum) < 2009 )

delete from dco_contact where contact_id in 
(select ID_haendler_KONTAKT + 1550000 from citroen_fleetsales_hot_20140418..haendler_kontakt where year(kontaktdatum) < 2009 )






--mazani naplanovanych kontaktu kde KAM nema prirazenou sales area
delete from dco_contact_participant where contact_id in 
(select ID_KONTAKT+1000000 from [fleetsales_20140418]..kontakt k join [fleetsales_20140418]..benutzer b on b.ID_BENUTZER = k.CREATE_USER 
where k.CREATE_USER+1000000 in (select user_id from dsy_user_role where user_id not in (select user_id from dsy_user_sales_area) and user_role_def_id = 4)
 and k.KONTAKTSTATUS = 0 )
 
 delete from dco_contact_participant where contact_id in 
(select ID_haendler_KONTAKT+1400000 from [fleetsales_20140418]..haendler_kontakt k join [fleetsales_20140418]..benutzer b on b.ID_BENUTZER = k.CREATE_USER 
where k.CREATE_USER+1000000 in (select user_id from dsy_user_role where user_id not in (select user_id from dsy_user_sales_area) and user_role_def_id = 4)
 and k.KONTAKTSTATUS = 0 )
 
 delete from dco_contact_participant where contact_id in 
(select ID_KONTAKT+1500000 from citroen_fleetsales_hot_20140418..kontakt k join [fleetsales_20140418]..benutzer b on b.ID_BENUTZER = k.CREATE_USER 
where k.CREATE_USER+1500000 in (select user_id from dsy_user_role where user_id not in (select user_id from dsy_user_sales_area) and user_role_def_id = 4)
 and k.KONTAKTSTATUS = 0 )
 
 delete from dco_contact_participant where contact_id in 
(select ID_haendler_KONTAKT+1550000 from citroen_fleetsales_hot_20140418..haendler_kontakt k join [fleetsales_20140418]..benutzer b on b.ID_BENUTZER = k.CREATE_USER 
where k.CREATE_USER+1500000 in (select user_id from dsy_user_role where user_id not in (select user_id from dsy_user_sales_area) and user_role_def_id = 4)
 and k.KONTAKTSTATUS = 0 )
 
 
 delete from dco_contact_protocol where contact_id in 
(select ID_KONTAKT+1000000 from [fleetsales_20140418]..kontakt k join [fleetsales_20140418]..benutzer b on b.ID_BENUTZER = k.CREATE_USER 
where k.CREATE_USER+1000000 in (select user_id from dsy_user_role where user_id not in (select user_id from dsy_user_sales_area) and user_role_def_id = 4)
 and k.KONTAKTSTATUS = 0 )
 
 delete from dco_contact_protocol where contact_id in 
(select ID_haendler_KONTAKT+1400000 from [fleetsales_20140418]..haendler_kontakt k join [fleetsales_20140418]..benutzer b on b.ID_BENUTZER = k.CREATE_USER 
where k.CREATE_USER+1000000 in (select user_id from dsy_user_role where user_id not in (select user_id from dsy_user_sales_area) and user_role_def_id = 4)
 and k.KONTAKTSTATUS = 0 )
 
 delete from dco_contact_protocol where contact_id in 
(select ID_KONTAKT+1500000 from citroen_fleetsales_hot_20140418..kontakt k join [fleetsales_20140418]..benutzer b on b.ID_BENUTZER = k.CREATE_USER 
where k.CREATE_USER+1500000 in (select user_id from dsy_user_role where user_id not in (select user_id from dsy_user_sales_area) and user_role_def_id = 4)
 and k.KONTAKTSTATUS = 0 )
 
 delete from dco_contact_protocol where contact_id in 
(select ID_haendler_KONTAKT+1550000 from citroen_fleetsales_hot_20140418..haendler_kontakt k join [fleetsales_20140418]..benutzer b on b.ID_BENUTZER = k.CREATE_USER 
where k.CREATE_USER+1500000 in (select user_id from dsy_user_role where user_id not in (select user_id from dsy_user_sales_area) and user_role_def_id = 4)
 and k.KONTAKTSTATUS = 0 )
 
 
 delete from dco_contact where contact_id in 
(select ID_KONTAKT+1000000 from [fleetsales_20140418]..kontakt k join [fleetsales_20140418]..benutzer b on b.ID_BENUTZER = k.CREATE_USER 
where k.CREATE_USER+1000000 in (select user_id from dsy_user_role where user_id not in (select user_id from dsy_user_sales_area) and user_role_def_id = 4)
 and k.KONTAKTSTATUS = 0 )
 
 delete from dco_contact where contact_id in 
(select ID_haendler_KONTAKT+1400000 from [fleetsales_20140418]..haendler_kontakt k join [fleetsales_20140418]..benutzer b on b.ID_BENUTZER = k.CREATE_USER 
where k.CREATE_USER+1000000 in (select user_id from dsy_user_role where user_id not in (select user_id from dsy_user_sales_area) and user_role_def_id = 4)
 and k.KONTAKTSTATUS = 0 )
 
 delete from dco_contact where contact_id in 
(select ID_KONTAKT+1500000 from citroen_fleetsales_hot_20140418..kontakt k join [fleetsales_20140418]..benutzer b on b.ID_BENUTZER = k.CREATE_USER 
where k.CREATE_USER+1500000 in (select user_id from dsy_user_role where user_id not in (select user_id from dsy_user_sales_area) and user_role_def_id = 4)
 and k.KONTAKTSTATUS = 0 )
 
 delete from dco_contact where contact_id in 
(select ID_haendler_KONTAKT+1550000 from citroen_fleetsales_hot_20140418..haendler_kontakt k join [fleetsales_20140418]..benutzer b on b.ID_BENUTZER = k.CREATE_USER 
where k.CREATE_USER+1500000 in (select user_id from dsy_user_role where user_id not in (select user_id from dsy_user_sales_area) and user_role_def_id = 4)
 and k.KONTAKTSTATUS = 0 )

--------------------------------------------------------------------------------------

select * from [fleetsales_20140418]..kontakt k join [fleetsales_20140418]..benutzer b on b.ID_BENUTZER = k.CREATE_USER where (b.ZUGRIFF in (4,16)
or b.ID_BENUTZER <> 2572) and k.KONTAKTSTATUS = 0 and k.CREATE_DATE < GETDATE()-90
and exists (select * from [fleetsales_20140418]..kontakt where ID_KUNDE = k.ID_KUNDE and k.KONTAKTDATUM < KONTAKTDATUM and KONTAKTSTATUS = 1)
order by k.ID_KONTAKT


--vymazani kontaktu KAMu a call centra ktere jsou planovane a starsi nez 3 mesice a kde existuje novejsi zdokumentovany kontakt
delete from dco_contact_protocol where contact_id in (
select k.ID_KONTAKT+1000000 from [fleetsales_20140418]..kontakt k join [fleetsales_20140418]..benutzer b on b.ID_BENUTZER = k.CREATE_USER where (b.ZUGRIFF in (4,16)
or b.ID_BENUTZER <> 2572) and k.KONTAKTSTATUS = 0 and k.CREATE_DATE < GETDATE()-90
and exists (select * from [fleetsales_20140418]..kontakt where ID_KUNDE = k.ID_KUNDE and k.KONTAKTDATUM < KONTAKTDATUM and KONTAKTSTATUS = 1))

delete from dco_contact_participant where contact_id in (
select k.ID_KONTAKT+1000000 from [fleetsales_20140418]..kontakt k join [fleetsales_20140418]..benutzer b on b.ID_BENUTZER = k.CREATE_USER where (b.ZUGRIFF in (4,16)
or b.ID_BENUTZER <> 2572) and k.KONTAKTSTATUS = 0 and k.CREATE_DATE < GETDATE()-90
and exists (select * from [fleetsales_20140418]..kontakt where ID_KUNDE = k.ID_KUNDE and k.KONTAKTDATUM < KONTAKTDATUM and KONTAKTSTATUS = 1))

delete from dco_contact where contact_id in (
select k.ID_KONTAKT+1000000 from [fleetsales_20140418]..kontakt k join [fleetsales_20140418]..benutzer b on b.ID_BENUTZER = k.CREATE_USER where (b.ZUGRIFF in (4,16)
or b.ID_BENUTZER <> 2572) and k.KONTAKTSTATUS = 0 and k.CREATE_DATE < GETDATE()-90
and exists (select * from [fleetsales_20140418]..kontakt where ID_KUNDE = k.ID_KUNDE and k.KONTAKTDATUM < KONTAKTDATUM and KONTAKTSTATUS = 1))


delete from dco_contact_protocol where contact_id in (
select k.ID_HAENDLER_KONTAKT+1400000 from [fleetsales_20140418]..haendler_kontakt k join [fleetsales_20140418]..benutzer b on b.ID_BENUTZER = k.CREATE_USER where (b.ZUGRIFF in (4,16)
or b.ID_BENUTZER <> 2572) and k.KONTAKTSTATUS = 0 and k.CREATE_DATE < GETDATE()-90
and exists (select * from [fleetsales_20140418]..haendler_kontakt where ID_HAENDLER = k.ID_HAENDLER and k.KONTAKTDATUM < KONTAKTDATUM and KONTAKTSTATUS = 1))

delete from dco_contact_participant where contact_id in (
select k.ID_HAENDLER_KONTAKT+1400000 from [fleetsales_20140418]..haendler_kontakt k join [fleetsales_20140418]..benutzer b on b.ID_BENUTZER = k.CREATE_USER where (b.ZUGRIFF in (4,16)
or b.ID_BENUTZER <> 2572) and k.KONTAKTSTATUS = 0 and k.CREATE_DATE < GETDATE()-90
and exists (select * from [fleetsales_20140418]..haendler_kontakt where ID_HAENDLER = k.ID_HAENDLER and k.KONTAKTDATUM < KONTAKTDATUM and KONTAKTSTATUS = 1))

delete from dco_contact where contact_id in (
select k.ID_HAENDLER_KONTAKT+1400000 from [fleetsales_20140418]..haendler_kontakt k join [fleetsales_20140418]..benutzer b on b.ID_BENUTZER = k.CREATE_USER where (b.ZUGRIFF in (4,16)
or b.ID_BENUTZER <> 2572) and k.KONTAKTSTATUS = 0 and k.CREATE_DATE < GETDATE()-90
and exists (select * from [fleetsales_20140418]..haendler_kontakt where ID_HAENDLER = k.ID_HAENDLER and k.KONTAKTDATUM < KONTAKTDATUM and KONTAKTSTATUS = 1))


delete from dco_contact_protocol where contact_id in (
select k.ID_KONTAKT+1500000 from citroen_fleetsales_hot_20140418..kontakt k join citroen_fleetsales_hot_20140418..benutzer b on b.ID_BENUTZER = k.CREATE_USER where (b.ZUGRIFF in (4,16)
or b.ID_BENUTZER <> 2572) and k.KONTAKTSTATUS = 0 and k.CREATE_DATE < GETDATE()-90
and exists (select * from citroen_fleetsales_hot_20140418..kontakt where ID_KUNDE = k.ID_KUNDE and k.KONTAKTDATUM < KONTAKTDATUM and KONTAKTSTATUS = 1))

delete from dco_contact_participant where contact_id in (
select k.ID_KONTAKT+1500000 from citroen_fleetsales_hot_20140418..kontakt k join citroen_fleetsales_hot_20140418..benutzer b on b.ID_BENUTZER = k.CREATE_USER where (b.ZUGRIFF in (4,16)
or b.ID_BENUTZER <> 2572) and k.KONTAKTSTATUS = 0 and k.CREATE_DATE < GETDATE()-90
and exists (select * from citroen_fleetsales_hot_20140418..kontakt where ID_KUNDE = k.ID_KUNDE and k.KONTAKTDATUM < KONTAKTDATUM and KONTAKTSTATUS = 1))

delete from dco_contact where contact_id in (
select k.ID_KONTAKT+1500000 from citroen_fleetsales_hot_20140418..kontakt k join citroen_fleetsales_hot_20140418..benutzer b on b.ID_BENUTZER = k.CREATE_USER where (b.ZUGRIFF in (4,16)
or b.ID_BENUTZER <> 2572) and k.KONTAKTSTATUS = 0 and k.CREATE_DATE < GETDATE()-90
and exists (select * from citroen_fleetsales_hot_20140418..kontakt where ID_KUNDE = k.ID_KUNDE and k.KONTAKTDATUM < KONTAKTDATUM and KONTAKTSTATUS = 1))


delete from dco_contact_protocol where contact_id in (
select k.ID_HAENDLER_KONTAKT+1550000 from citroen_fleetsales_hot_20140418..haendler_kontakt k join citroen_fleetsales_hot_20140418..benutzer b on b.ID_BENUTZER = k.CREATE_USER where (b.ZUGRIFF in (4,16)
or b.ID_BENUTZER <> 2572) and k.KONTAKTSTATUS = 0 and k.CREATE_DATE < GETDATE()-90
and exists (select * from citroen_fleetsales_hot_20140418..haendler_kontakt where ID_HAENDLER = k.ID_HAENDLER and k.KONTAKTDATUM < KONTAKTDATUM and KONTAKTSTATUS = 1))

delete from dco_contact_protocol where contact_id in (
select k.ID_HAENDLER_KONTAKT+1550000 from citroen_fleetsales_hot_20140418..haendler_kontakt k join citroen_fleetsales_hot_20140418..benutzer b on b.ID_BENUTZER = k.CREATE_USER where (b.ZUGRIFF in (4,16)
or b.ID_BENUTZER <> 2572) and k.KONTAKTSTATUS = 0 and k.CREATE_DATE < GETDATE()-90
and exists (select * from citroen_fleetsales_hot_20140418..haendler_kontakt where ID_HAENDLER = k.ID_HAENDLER and k.KONTAKTDATUM < KONTAKTDATUM and KONTAKTSTATUS = 1))

delete from dco_contact_protocol where contact_id in (
select k.ID_HAENDLER_KONTAKT+1550000 from citroen_fleetsales_hot_20140418..haendler_kontakt k join citroen_fleetsales_hot_20140418..benutzer b on b.ID_BENUTZER = k.CREATE_USER where (b.ZUGRIFF in (4,16)
or b.ID_BENUTZER <> 2572) and k.KONTAKTSTATUS = 0 and k.CREATE_DATE < GETDATE()-90
and exists (select * from citroen_fleetsales_hot_20140418..haendler_kontakt where ID_HAENDLER = k.ID_HAENDLER and k.KONTAKTDATUM < KONTAKTDATUM and KONTAKTSTATUS = 1))

update ch set new_contract_not_required = 1 
from dcu_contract_history ch join dcu_contract c on ch.contract_id = c.contract_id
where contract_state = 'E' and valid_until < '2014-01-01'

insert into lsy_financing_provider([financing_provider_id],financing_provider_name,create_date,change_date,mandant_id)
values(1019,'Sonstige',GETDATE(),GETDATE(),1)

update dcu_customer set financing_provider_id = p.financing_provider_id
from [fleetsales_20140418]..KUNDE k join [fleetsales_20140418]..FUHRPARK fp on k.ID_KUNDE = fp.ID_KUNDE
join lsy_financing_provider p on p.financing_provider_name = fp.LEASINGGEBER
where dcu_customer.customer_id = k.ID_KUNDE + 1000000 and p.mandant_id = 1

update dcu_customer set financing_provider_id = p.financing_provider_id
from citroen_fleetsales_hot_20140418..KUNDE k join citroen_fleetsales_hot_20140418..FUHRPARK fp on k.ID_KUNDE = fp.ID_KUNDE
join lsy_financing_provider p on p.financing_provider_name = fp.LEASINGGEBER
where dcu_customer.customer_id = k.ID_KUNDE + 1500000 and p.mandant_id = 2

update dcu_customer set financing_provider_id = 1019, financing_provider_name = fp.leasinggeber
from [fleetsales_20140418]..KUNDE k join [fleetsales_20140418]..FUHRPARK fp on k.ID_KUNDE = fp.ID_KUNDE
where financing_provider_id is null and dcu_customer.customer_id = k.ID_KUNDE + 1000000

--update dcu_customer set financing_provider_id = 1019 where financing_provider_id is null and customer_id < 1500000

update dcu_customer set financing_provider_id = 1017, financing_provider_name = fp.leasinggeber
from citroen_fleetsales_hot_20140418..KUNDE k join citroen_fleetsales_hot_20140418..FUHRPARK fp on k.ID_KUNDE = fp.ID_KUNDE
where financing_provider_id is null and dcu_customer.customer_id = k.ID_KUNDE + 1500000

--update dcu_customer set financing_provider_id = 1017 where financing_provider_id is null and customer_id > 1500000


select * from information_schema.COLUMNS where COLUMN_NAME like '%bko%'

select * from verkaufer

--external customer
insert into [ecu_external_customer] ([external_customer_id],[external_system_id],[customer_id],[external_customer_ident],change_date)
select ID_KUNDE+1000000 as [external_customer_id],
1 as [external_system_id],
ID_KUNDE + 1000000 as [customer_id],
id_kunde as [external_customer_ident],
GETDATE() as change_date
from fleetsales_20140418..KUNDE 
where id_kunde + 1000000 in (select customer_id from dcu_customer)


insert into [ecu_external_customer] ([external_customer_id],[external_system_id],[customer_id],[external_customer_ident],change_date)
select ID_KUNDE+1500000 as [external_customer_id],
101 as [external_system_id],
ID_KUNDE + 1500000 as [customer_id],
id_kunde as [external_customer_ident],
GETDATE() as change_date
from citroen_fleetsales_hot_20140418..KUNDE 
where id_kunde + 1500000 in (select customer_id from dcu_customer)

--external customer_person
insert into [ecu_external_customer_person] ([external_customer_person_id],[external_system_id],[customer_person_id],
[external_customer_person_ident],change_date)
select ID_MITARBEITER+1000000 as [external_customer_person_id],
1 as [external_system_id],
ID_MITARBEITER + 1000000 as [customer_person_id],
ID_MITARBEITER as [external_customer_person_ident],
GETDATE() as change_date
from fleetsales_20140418..MITARBEITER 
where ID_MITARBEITER + 1000000 in (select customer_person_id from dcu_customer_person)

insert into [ecu_external_customer_person] ([external_customer_person_id],[external_system_id],[customer_person_id],
[external_customer_person_ident],change_date)
select ID_MITARBEITER+1500000 as [external_customer_person_id],
101 as [external_system_id],
ID_MITARBEITER + 1500000 as [customer_person_id],
ID_MITARBEITER as [external_customer_person_ident],
GETDATE() as change_date
from citroen_fleetsales_hot_20140418..MITARBEITER 
where ID_MITARBEITER + 1500000 in (select customer_person_id from dcu_customer_person)

--external dealer person
insert into [esy_external_dealer_person] ([external_dealer_person_id],[external_system_id],[dealer_person_id],
[external_dealer_person_ident],change_date)
select ID_VERKAUFER+1000000 as [external_customer_person_id],
1 as [external_system_id],
ID_VERKAUFER + 1000000 as [customer_person_id],
ID_VERKAUFER as [external_customer_person_ident],
GETDATE() as change_date
from fleetsales_20140418..VERKAUFER 
where ID_VERKAUFER + 1000000 in (select dealer_person_id from dsy_dealer_person)


insert into [esy_external_dealer_person] ([external_dealer_person_id],[external_system_id],[dealer_person_id],
[external_dealer_person_ident],change_date)
select ID_VERKAUFER+1500000 as [external_customer_person_id],
101 as [external_system_id],
ID_VERKAUFER + 1500000 as [customer_person_id],
ID_VERKAUFER as [external_customer_person_ident],
GETDATE() as change_date
from citroen_fleetsales_hot_20140418..VERKAUFER 
where ID_VERKAUFER + 1500000 in (select dealer_person_id from dsy_dealer_person)

--external customer BKO
insert into [ecu_external_customer] ([external_customer_id],[external_system_id],[customer_id],[external_customer_ident],change_date)
select ID_KUNDE+1600000 as [external_customer_id],
2 as [external_system_id],
ID_KUNDE + 1000000 as [customer_id],
id_bko as [external_customer_ident],
GETDATE() as change_date
from fleetsales_20140418..KUNDE 
where id_kunde + 1000000 in (select customer_id from dcu_customer)

insert into [ecu_external_customer] ([external_customer_id],[external_system_id],[customer_id],[external_customer_ident],change_date)
select ID_KUNDE+2000000 as [external_customer_id],
102 as [external_system_id],
ID_KUNDE + 1500000 as [customer_id],
id_bko as [external_customer_ident],
GETDATE() as change_date
from citroen_fleetsales_hot_20140418..KUNDE 
where id_kunde + 1500000 in (select customer_id from dcu_customer)

--external customer_person BKO
insert into [ecu_external_customer_person] ([external_customer_person_id],[external_system_id],[customer_person_id],
[external_customer_person_ident],change_date)
select distinct 
(select top 1 ID_MITARBEITER+1600000 from fleetsales_20140418..MITARBEITER where ID_PBKO =m.ID_PBKO) as [external_customer_person_id],
2 as [external_system_id],
(select top 1 ID_MITARBEITER+1000000 from fleetsales_20140418..MITARBEITER where ID_PBKO =m.ID_PBKO) as [customer_person_id],
ID_PBKO as [external_customer_person_ident],
GETDATE() as change_date
from fleetsales_20140418..MITARBEITER m
where ID_MITARBEITER + 1000000 in (select customer_person_id from dcu_customer_person)


insert into [ecu_external_customer_person] ([external_customer_person_id],[external_system_id],[customer_person_id],
[external_customer_person_ident],change_date)
select ID_MITARBEITER+2000000 as [external_customer_person_id],
102 as [external_system_id],
ID_MITARBEITER + 1500000 as [customer_person_id],
ID_PBKO as [external_customer_person_ident],
GETDATE() as change_date
from citroen_fleetsales_hot_20140418..MITARBEITER 
where ID_MITARBEITER + 1500000 in (select customer_person_id from dcu_customer_person)

--external dealer person BKO
insert into [esy_external_dealer_person] ([external_dealer_person_id],[external_system_id],[dealer_person_id],
[external_dealer_person_ident],change_date)
select ID_VERKAUFER+1600000 as [external_customer_person_id],
2 as [external_system_id],
ID_VERKAUFER + 1000000 as [customer_person_id],
ID_PBKO as [external_customer_person_ident],
GETDATE() as change_date
from fleetsales_20140418..VERKAUFER 
where ID_VERKAUFER + 1000000 in (select dealer_person_id from dsy_dealer_person)


insert into [esy_external_dealer_person] ([external_dealer_person_id],[external_system_id],[dealer_person_id],
[external_dealer_person_ident],change_date)
select ID_VERKAUFER+2000000 as [external_customer_person_id],
102 as [external_system_id],
ID_VERKAUFER + 1500000 as [customer_person_id],
ID_PBKO as [external_customer_person_ident],
GETDATE() as change_date
from citroen_fleetsales_hot_20140418..VERKAUFER 
where ID_VERKAUFER + 1500000 in (select dealer_person_id from dsy_dealer_person)
and ID_PBKO is not null


update cccm set cccm.action_code = vp.Aktionscode
from lcu_contract_condition_car_model cccm 
join lcu_contract_condition cc on cccm.contract_condition_id = cc.contract_condition_id
join lca_car_model cm on cm.car_model_id = cccm.car_model_id
join lcu_contract_type ct on ct.contract_type_id = cc.contract_type_id
join citroen_fleetsales_hot_20140418..VEREINBARUNG_MODELL vm on vm.VM_NAME = cm.car_model_name
join citroen_fleetsales_hot_20140418..VEREINBARUNG_TYP vt on vt.VT_code = ct.contract_type_name
join citroen_fleetsales_hot_20140418..VEREINBARUNG_PRAEMIE vp on year(cc.valid_since) = vp.AKTIV_JAHR
and vp.ID_VEREINBARUNG_MODELL = vm.ID_VEREINBARUNG_MODELL and vp.ID_VEREINBARUNG_TYP = vt.ID_VEREINBARUNG_TYP
where cm.mandant_id =2

update [lcu_contract_type] set contract_type_name = 'Kundengruppe "M"' where contract_type_name like 'M'
update [lcu_contract_type] set contract_type_name = 'Kundengruppe "L"' where contract_type_name like 'L'
update [lcu_contract_type] set contract_type_name = 'Kundengruppe "XL"' where contract_type_name like 'XL'
update [lcu_contract_type] set contract_type_name = 'Kundengruppe "TL"' where contract_type_name like 'TL'

-----------------------------------------

/*
insert into [eca_external_car]([external_car_id],[mandant_id],[order_number],change_date)
select distinct 
(select top 1 ID_ANTRAG_BK_PRAEMIE + 1000000 from fleetsales_20140418..ANTRAG_BK_PRAEMIE where ANTRAGSNUMMER = a.ANTRAGSNUMMER ) as [external_car_id],
1 as mandant_id,
ANTRAGSNUMMER as [order_number],
GETDATE() as change_date
from fleetsales_20140418..ANTRAG_BK_PRAEMIE a*/

insert into [dsy_external_system_log]([external_system_log_id],[external_system_id],[operation_type],[performed_by],[performed_at]
      ,[data_export_type],[processed_record_count],[document_id],[create_date],[create_user_id],[change_date])
select top 1
1 as [external_system_log_id],
7 as [external_system_id],
'E' as [operation_type],
1000001 as [performed_by],
(select MAX(LAST_EXPORTED_DATE) from fleetsales_20140418..ANTRAG_BK_PRAEMIE) as [performed_at] ,
'EAS' as [data_export_type],
(select COUNT(*) from fleetsales_20140418..ANTRAG_BK_PRAEMIE a2
join fleetsales_20140418..vereinbarung v2 on v2.id_vereinbarung = a2.ID_VEREINBARUNG
where 
 v2.ID_KUNDE + 1000000 in (select customer_id from dcu_customer)
and v2.ID_HAENDLER + 1000000 in (select dealer_id from dsy_dealer)
and v2.ID_VEREINBARUNG_TYP <> 1 and year(a2.CREATE_DATE) = 2014) as [processed_record_count],
null as [document_id],
getdate() as create_date,
1000001 as create_user_id,
getdate() as change_date
 from fleetsales_20140418..ANTRAG_BK_PRAEMIE a
join fleetsales_20140418..vereinbarung v on v.id_vereinbarung = a.ID_VEREINBARUNG
where 
v.ID_KUNDE + 1000000 in (select customer_id from dcu_customer)
and v.ID_HAENDLER + 1000000 in (select dealer_id from dsy_dealer)
and v.ID_VEREINBARUNG_TYP <> 1 and year(a.CREATE_DATE) = 2014


insert into [dsy_external_system_log]([external_system_log_id],[external_system_id],[operation_type],[performed_by],[performed_at]
      ,[data_export_type],[processed_record_count],[document_id],[create_date],[create_user_id],[change_date])
select top 1
2 as [external_system_log_id],
7 as [external_system_id],
'E' as [operation_type],
1000001 as [performed_by],
(select MAX(LAST_EXPORTED_DATE) from fleetsales_20140418..ANTRAG_BK_PRAEMIE) as [performed_at] ,
'ECBA' as [data_export_type],
(select COUNT(*) from fleetsales_20140418..ANTRAG_BK_PRAEMIE a2
join fleetsales_20140418..vereinbarung v2 on v2.id_vereinbarung = a2.ID_VEREINBARUNG
where 
 v2.ID_KUNDE + 1000000 in (select customer_id from dcu_customer)
and v2.ID_HAENDLER + 1000000 in (select dealer_id from dsy_dealer)
and v2.ID_VEREINBARUNG_TYP <> 1 and year(a2.CREATE_DATE) = 2014) as [processed_record_count],
null as [document_id],
getdate() as create_date,
1000001 as create_user_id,
getdate() as change_date
 from fleetsales_20140418..ANTRAG_BK_PRAEMIE a
join fleetsales_20140418..vereinbarung v on v.id_vereinbarung = a.ID_VEREINBARUNG
where 
 v.ID_KUNDE + 1000000 in (select customer_id from dcu_customer)
and v.ID_HAENDLER + 1000000 in (select dealer_id from dsy_dealer)
and v.ID_VEREINBARUNG_TYP <> 1 and year(a.CREATE_DATE) = 2014

----------------------------------------
insert into dca_car_bonus_application(car_bonus_application_id,customer_id,dealer_id,sales_contract_date,short_vin,
--order_number,
external_car_id,contract_car_model_bonus_id,discount,bonus,create_date,change_date,car_bonus_application_number,car_bonus_application_export_log_id,
advertising_subsidy_export_log_id)
select distinct
ID_ANTRAG_BK_PRAEMIE + 1000000 as car_bonus_application_id,
v.ID_KUNDE + 1000000 as customer_id,
v.ID_HAENDLER + 1000000 as dealer_id,
a.CREATE_DATE as sales_contract_date,
left(a.FAHRGESTELL_NR,17) as short_vin,
--a.ANTRAGSNUMMER as order_number,
(select ID_ANTRAG_BK_PRAEMIE +1000000 from fleetsales_20140418..ANTRAG_BK_PRAEMIE where ID_ANTRAG_BK_PRAEMIE = a.ID_ANTRAG_BK_PRAEMIE
and ID_ANTRAG_BK_PRAEMIE +1000000 in (select external_car_id from eca_external_car) ) as external_car_id,
(select top 1 vd2.ID_VEREINBARUNG_DETAIL + 1000000 from fleetsales_20140418..VEREINBARUNG_DETAIL vd2 where vd2.ID_VEREINBARUNG = a.ID_VEREINBARUNG 
and vd2.ID_VEREINBARUNG_MODELL = a.ID_VEREINBARUNG_MODELL
and ID_VEREINBARUNG_DETAIL + 1000000 in (select contract_car_model_bonus_id from dcu_contract_car_model_bonus)) as contract_car_model_bonus_id,
cast(replace(a.NACHLASS,',','.') as numeric(4,2)) as discount,
cast(replace(a.BK_PRAEMIE,',','.') as numeric(4,2)) as bonus,
a.create_date as create_date,
coalesce(a.change_date,getdate()) as change_date,
ID_ANTRAG_BK_PRAEMIE + 1000000 as car_bonus_application_id,
2 as car_bonus_application_export_log_id,
1 as advertising_subsidy_export_log_id
from fleetsales_20140418..ANTRAG_BK_PRAEMIE a
join fleetsales_20140418..vereinbarung v on v.id_vereinbarung = a.ID_VEREINBARUNG
where --cast(replace(BK_PRAEMIE,',','.') as numeric(8,2)) < 100 and cast(replace(NACHLASS,',','.') as numeric(8,2)) < 100
--and 
v.ID_KUNDE + 1000000 in (select customer_id from dcu_customer)
and v.ID_HAENDLER + 1000000 in (select dealer_id from dsy_dealer)
and v.ID_VEREINBARUNG_TYP <> 1 and year(a.CREATE_DATE) = 2014

---------------------
insert into [dca_car_bonus_application_number_sequence]([car_bonus_application_number_sequence_id],[mandant_id],[next_car_bonus_application_number]
      ,[create_date],[create_user_id],[change_date])
select 
1 as [car_bonus_application_number_sequence_id],
1 as [mandant_id],
max (car_bonus_application_number + 1) as [next_car_bonus_application_number],
GETDATE() as create_date,
1000001 as create_user,
GETDATE() as change_date
from dca_car_bonus_application












