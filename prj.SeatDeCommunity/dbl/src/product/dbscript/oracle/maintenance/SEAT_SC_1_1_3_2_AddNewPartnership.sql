set define ?
declare
  type PARTNERSHIP_NUMBER_ARRAY is table of varchar2(150);
  type PARTNERSHIP_LIST is table of PARTNERSHIP_NUMBER_ARRAY; 
  
  locDealerPartnershipList PARTNERSHIP_LIST;
  
  fDealerId int;
  
  function resolveDealerId(aDealerNumber in nvarchar2) return int is
    locDealerId int;
  begin
    select d.ID_DEALER
    into locDealerId
    from DSC_DEALER d
    where d.DEALER_NUMBER = aDealerNumber;
    
    return locDealerId;
  exception
   when NO_DATA_FOUND then return null;
  END; 
  
    function createDealerIfNotExist(aDealerNumber in nvarchar2) return int is
    locDealerId int;
  begin
    locDealerId := resolveDealerId(aDealerNumber);
    
    if (locDealerId is null) then
      select S_DSC_DEALER.nextval into locDealerId from dual;
        
      insert into DSC_DEALER (ID_DEALER, DEALER_NUMBER)
            values (locDealerId, aDealerNumber);
    end if;
    
    return locDealerId;
  end;
  
  procedure createPartnershipIfNoExist(aPartnershipId in int, aPartnershipName in nvarchar2) is
      locPartnershipId int;
  begin
  
    select p.ID_DEALER_PARTNERSHIP
    into locPartnershipId
    from DSC_DEALER_PARTNERSHIP p
    where p.ID_DEALER_PARTNERSHIP = aPartnershipId;

    exception
    when NO_DATA_FOUND then 
             insert into DSC_DEALER_PARTNERSHIP (ID_DEALER_PARTNERSHIP, DEALER_PARTNERSHIP_NAME)
              values (aPartnershipId, aPartnershipName);
  end;
  
  procedure createPartnerRelIfNotExist(aPartnershipId in int, aDealerId in int) is
      locDealerId int;
  begin
  
    select r.ID_DEALER
    into locDealerId
    from DSC_DEALER_DEALER_PARTNERSHIP r
    where r.ID_DEALER_PARTNERSHIP = aPartnershipId and r.ID_DEALER = aDealerId;

    exception
    when NO_DATA_FOUND then 
             insert into DSC_DEALER_DEALER_PARTNERSHIP (ID_DEALER_PARTNERSHIP, ID_DEALER)
              values (aPartnershipId, aDealerId);
  end;
   
   
begin

    -- fill array 
    locDealerPartnershipList := PARTNERSHIP_LIST(
    PARTNERSHIP_NUMBER_ARRAY( '1', 'Bayram', '45250','40196'),
    PARTNERSHIP_NUMBER_ARRAY( '2', 'Bergmann&Söhne', '33693', '40545'),
    PARTNERSHIP_NUMBER_ARRAY( '3', 'Bierschneider', '40308', '40495', '40508', '40547'),
    PARTNERSHIP_NUMBER_ARRAY( '4', 'Bungsberg', '37460', '40129', '40511', '44652'),
    PARTNERSHIP_NUMBER_ARRAY( '5', 'Ehrhardt', '33111', '33812', '40527', '40533'),
    PARTNERSHIP_NUMBER_ARRAY( '6', 'Fleischhauer', '40208', '42455'),
    PARTNERSHIP_NUMBER_ARRAY( '7', 'Hackerott', '40433', '49310'),
    PARTNERSHIP_NUMBER_ARRAY( '8', 'Hotz und Heitmann', '35785', '36536'),
    PARTNERSHIP_NUMBER_ARRAY( '9', 'Hüttel/Ratio Mobil', '32794', '35432', '40195', '40309'),
    PARTNERSHIP_NUMBER_ARRAY('10', 'Josten', '40395', '42153'),
    PARTNERSHIP_NUMBER_ARRAY('11', 'Laas', '46264', '32565'),
    PARTNERSHIP_NUMBER_ARRAY('12', 'MGS', '40407', '40445', '40446'),
    PARTNERSHIP_NUMBER_ARRAY('13', 'Michael', '40403', '40503'),
    PARTNERSHIP_NUMBER_ARRAY('14', 'Müller (Leipzig)', '40370', '40383'),
    PARTNERSHIP_NUMBER_ARRAY('15', 'PIA', '34029', '40104', '48232'),
    PARTNERSHIP_NUMBER_ARRAY('16', 'Röchling', '40375', '48933'),
    PARTNERSHIP_NUMBER_ARRAY('17', 'Schneider (Berglern, Landshut, Dingolfing)', '40525', '41874', '46523'),
    PARTNERSHIP_NUMBER_ARRAY('18', 'Schneider Gruppe', '40390', '40450'),
    PARTNERSHIP_NUMBER_ARRAY('19', 'SEAT Niederlassungen', '36650', '37711', '40295', '49999'),
    PARTNERSHIP_NUMBER_ARRAY('20', 'SMW/Schulz', '31836', '34096'),
    PARTNERSHIP_NUMBER_ARRAY('21', 'Wenger&Partschau', '41459', '43494')
    );
    
  -- create dealers and relation
  for i in locDealerPartnershipList.first..locDealerPartnershipList.last loop
      createPartnershipIfNoExist(TO_NUMBER(locDealerPartnershipList(i)(1)), locDealerPartnershipList(i)(2));
      for j in locDealerPartnershipList(i).first..locDealerPartnershipList(i).last loop
        if j > 2 then -- first field is partnership id, second is 
          fDealerId := createDealerIfNotExist(locDealerPartnershipList(i)(j));
        createPartnerRelIfNotExist(TO_NUMBER(locDealerPartnershipList(i)(1)), fDealerId);
      end if;      
    end loop;  
  end loop;

  commit;
end;
/