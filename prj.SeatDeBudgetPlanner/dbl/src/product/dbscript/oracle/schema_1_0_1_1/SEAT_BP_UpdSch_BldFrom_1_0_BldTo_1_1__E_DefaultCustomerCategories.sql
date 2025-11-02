/*
  Inserts a customer categories

  (c) 2009 Baader Computer, Roman Kunovsky
*/
declare
  type TEXT_ARRAY is table of varchar2(250);
  type CUSTOMER_CATEGORY_LIST_TYPE is table of TEXT_ARRAY; 
  
  locCustomerCategoryList CUSTOMER_CATEGORY_LIST_TYPE;

  locCustomerCategoryId int;
  locCustomerCategorySortOrder int;
  locParentCustomerCategoryId int;


 procedure insertCustomerCategory(
                aCustomerCategoryId IN int,
                aParentCustomerCategoryId IN int,
                aCustomerCategoryName IN nvarchar2,
                aCustomerCategoryCode IN nvarchar2,
                aSortOrder IN int) is
  begin
    insert into LCU_CUSTOMER_CATEGORY (
        CUSTOMER_CATEGORY_ID,
        PARENT_CUSTOMER_CATEGORY_ID,
        CUSTOMER_CATEGORY_NAME,
        CUSTOMER_CATEGORY_CODE,
        ACTIVE,
        SORT_ORDER
      )
      values (
        aCustomerCategoryId,
        aParentCustomerCategoryId,
        aCustomerCategoryName,
        aCustomerCategoryCode,
        1,
        aSortOrder
      );
  end;

 function findCustomerCategory(
                aCustomerCategoryCode IN nvarchar2) return int is
   locCustomerCategoryId int;                
  begin
    if (aCustomerCategoryCode is null) then
      return null;
    end if;  
  
    select cc.CUSTOMER_CATEGORY_ID into locCustomerCategoryId
    from LCU_CUSTOMER_CATEGORY cc
    where cc.CUSTOMER_CATEGORY_CODE = aCustomerCategoryCode;
    
    return locCustomerCategoryId;
  end;

begin
  delete from LCU_CUSTOMER_CATEGORY;

-- details (customer category name, customer category code, parent customer category code)
  locCustomerCategoryList := CUSTOMER_CATEGORY_LIST_TYPE(
    TEXT_ARRAY('Einzelkunden/VFW','CC1000', null),
    TEXT_ARRAY('Einzelkunden','PRIVAT_1', 'CC1000'),
    TEXT_ARRAY('VFW','DEMOCAR', 'CC1000'),
    TEXT_ARRAY('Tageszulassungen','CC1100', 'CC1000'),
    
    TEXT_ARRAY('GA/SA','CC2000', null),
    TEXT_ARRAY('Großkunden','CC2100', 'CC2000'),
    TEXT_ARRAY('Konzernverträge','KONZ GK', 'CC2100'),
    TEXT_ARRAY('SEAT Verträge','SEAT GK', 'CC2100'),
    TEXT_ARRAY('GK-Testwagen','GKTEST', 'CC2100'),
    
    TEXT_ARRAY('Small Fleet','GK9000', 'CC2000'),

    TEXT_ARRAY('Sonderabnehmer','CC2200', 'CC2000'),
    TEXT_ARRAY('Fahrschulen','SA2000', 'CC2200'),
    TEXT_ARRAY('Taxiunternehmen','SA5000', 'CC2200'),
    TEXT_ARRAY('Diplomaten','SA4000', 'CC2200'),
    TEXT_ARRAY('Journalisten','SA3000', 'CC2200'),
    TEXT_ARRAY('Ambulante Pflegedienste','SA8000', 'CC2200'),
    TEXT_ARRAY('VW Werksangehörige dezentral','SA7100', 'CC2200'),
    TEXT_ARRAY('VIP','SA7200', 'CC2200'),
    TEXT_ARRAY('Vereine, Verbände','SA7000', 'CC2200'),
    TEXT_ARRAY('Kirchen (Caritas, Diakonie)','SA6000', 'CC2200'),
    TEXT_ARRAY('Behinderte','SA8100', 'CC2200'),
    TEXT_ARRAY('Behörden, Kommunen','SA1000', 'CC2200'),
    
    TEXT_ARRAY('Lizenznehmer','CC2300', 'CC2000'),
    TEXT_ARRAY('Euromobil', '413550', 'CC2300'),
    TEXT_ARRAY('Avis', '413460', 'CC2300'),
    TEXT_ARRAY('Europa-Service', '413600', 'CC2300'),
    TEXT_ARRAY('CC-Unirent', '413540', 'CC2300'),
    TEXT_ARRAY('Enterprise', '413520', 'CC2300'),
    TEXT_ARRAY('Budget-Autovermieter', '413510', 'CC2300'),
    TEXT_ARRAY('Vanguard, Alamol, Natinol', '413490', 'CC2300'),
    TEXT_ARRAY('Hertz', '413470', 'CC2300'),
    TEXT_ARRAY('Sixt', '413440', 'CC2300'),
    TEXT_ARRAY('Europcar', '413420', 'CC2300'),
    
    TEXT_ARRAY('Directe', 'CC3000', null),
    TEXT_ARRAY('Autoverm. mit Buy Back', 'PRIVAT_8', 'CC3000'),
    TEXT_ARRAY('Autoverm. ohne Buy Back', 'PRIVAT_14', 'CC3000'),
    TEXT_ARRAY('Andere direkte', 'PRIVAT_X', 'CC3000'),
    
    TEXT_ARRAY('Werksangehörige', 'CC4000', null),
    TEXT_ARRAY('Audi', 'CC4100', 'CC4000'),
    TEXT_ARRAY('VW', 'CC4200', 'CC4000'),
    TEXT_ARRAY('VW-NFZ', 'CC4300', 'CC4000'),
    TEXT_ARRAY('Skoda', 'CC4400', 'CC4000'),
    TEXT_ARRAY('Porsche', 'CC4500', 'CC4000'),
    TEXT_ARRAY('MAN', 'CC4600', 'CC4000'),
    TEXT_ARRAY('OTLG', 'CC4700', 'CC4000'),
    TEXT_ARRAY('Bentley', 'CC4800', 'CC4000'),
    TEXT_ARRAY('Lamborghine', 'CC4900', 'CC4000'),
    TEXT_ARRAY('FS AG', 'CC4950', 'CC4000'),
    
    TEXT_ARRAY('Interne', 'CC5000', null)
  );

  locCustomerCategoryId := 1;
  locCustomerCategorySortOrder := 1000;

  for i in locCustomerCategoryList.first..locCustomerCategoryList.last loop
    locParentCustomerCategoryId := findCustomerCategory(locCustomerCategoryList(i)(3));
  
    insertCustomerCategory(
        locCustomerCategoryId,
        locParentCustomerCategoryId,
        locCustomerCategoryList(i)(1),
        locCustomerCategoryList(i)(2),
        locCustomerCategorySortOrder);
  
     locCustomerCategoryId := locCustomerCategoryId + 1;
     locCustomerCategorySortOrder := locCustomerCategorySortOrder + 1000;
  end loop;

  commit;
end;
/