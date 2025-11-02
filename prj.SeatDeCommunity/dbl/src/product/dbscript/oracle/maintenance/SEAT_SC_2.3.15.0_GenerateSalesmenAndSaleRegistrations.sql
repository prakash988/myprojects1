/*
  Generates new salesmen and their sale registrations

  (c) 2011 Baader Computer, Roman Kunovsky
*/

SET SERVEROUTPUT ON size 1000000;

declare
  type USER_DATA_ARRAY is table of varchar2(50);
  type USER_LIST is table of USER_DATA_ARRAY; 
  
  locUserList USER_LIST;
  locSalesmanId int;
  locDealerId int;

  cursor salesmanCursor is
    select s.SALESMAN_ID, s.SALESMAN_TYPE, d.DEALER_NUMBER
    from DSY_SALESMAN s
         join DSY_DEALER d on (d.DEALER_ID = s.DEALER_ID);

  cursor saleRegistrationCursor(aDealerNumber IN varchar2, aSalesmanType IN varchar2) is
    select car.*
    from V_ESR_GS_CAR car
    where car.DEALER_NUMBER = aDealerNumber and car.SELLING_DATE >= to_date('2011-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss') and
         ((aSalesmanType = 'R' and (car.CUSTOMER_CATEGORY in ('PRIVAT', 'GK9000', 'DEMOCAR', 'DEMOCAR+', 'HDL TZ', 'HDL TW') or car.CUSTOMER_CATEGORY like 'SA%')) or 
          (aSalesmanType = 'W' and (car.CUSTOMER_CATEGORY in ('GKSEAT', 'GKKONZ', 'SEAT GK', 'KONZ GK', 'GK9000', 'GKPFLEGE', 'GKFAHRS', 'GKTAXI', 'GKBEHOER', 'GKKIRCHE')))) and 
         (not exists (select 1 from DSC_SALE_REGISTRATION sr where sr.COMMISSION_NUMBER = car.COMMISSION_NUMBER and sr.COMMISSION_YEAR = car.COMMISSION_YEAR));


  function salesmanExists(aPortalUserId IN int, aSeatNumber IN varchar2) return int is
    locUserId int; 
  begin
    select u.USER_ID into locUserId 
    from DSY_USER u 
         left outer join DSY_SALESMAN s on (s.SALESMAN_ID = u.USER_ID) 
    where u.PORTAL_USER_ID = aPortalUserId or s.SEAT_NUMBER = aSeatNumber;
    return locUserId;  
    exception
      when NO_DATA_FOUND then return 0;
  end;

  function findDealer(aDealerNumber IN varchar2) return int is
    locDealerId int; 
  begin
    select d.DEALER_ID into locDealerId from DSY_DEALER d where d.DEALER_NUMBER = aDealerNumber;
    return locDealerId;  
    exception
      when NO_DATA_FOUND then return null;
  end;

  function insertDealer(aDealerNumber IN varchar2) return int is
    locNewDealerId int;
  begin
    select S_DSY_DEALER.nextval into locNewDealerId from dual;
  
    insert into DSY_DEALER (
      DEALER_ID,
      DEALER_NUMBER
    )
    values (
      locNewDealerId,
      aDealerNumber
    );
    
    return locNewDealerId;
  end;

  function insertSalesman(aUser IN USER_DATA_ARRAY, aDealerId IN int) return int is
    locNewUserId int;
  begin
    select S_DSY_USER.nextval into locNewUserId from dual;
    
    insert into DSY_USER (
      USER_ID,
      PORTAL_USER_ID,
      LOGIN_NAME,
      FIRST_NAME,
      LAST_NAME,
      EMAIL,
      CREATE_DATE
    )
    values (
      locNewUserId,
      aUser(1),
      upper(aUser(3)),
      aUser(2),
      aUser(3),
      aUser(4),
      to_date('2011-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
    );
  
    insert into DSY_SALESMAN (
      SALESMAN_ID,
      DEALER_ID,
      SEAT_NUMBER,
      SEAT_BANK_NUMBER,
      SALESMAN_TYPE,
      SALESMAN_STATUS,
      CREATE_DATE
    )
    values (
      locNewUserId,
      aDealerId,
      aUser(6),
      aUser(7),
      aUser(5),
      'G',
      to_date('2011-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
    );
  
    return locNewUserId;
  end;

  procedure acceptSalesmanAgreement(aSalesmanId int) is
    locAgreementId int;
    locNewSalesmanAgreementId int;
  begin
    select max(AGREEMENT_ID) into locAgreementId from LSC_AGREEMENT where COMPETITION_GROUP_TYPE = 'S' and ACTIVE = 1; 
    
    select S_DSC_SALESMAN_AGREEMENT.nextval into locNewSalesmanAgreementId from dual;
    
    insert into DSC_SALESMAN_AGREEMENT (
      SALESMAN_AGREEMENT_ID,
      SALESMAN_ID,
      AGREEMENT_ID,
      AGREEMENT_DATE
    )
    values (
      locNewSalesmanAgreementId,
      aSalesmanId,
      locAgreementId,
      sysdate()
    );
  end;

  procedure registerSale(aCommissionNumber IN varchar2, aCommissionYear IN int, aSalesmanId IN int, aRegistrationDate IN date) is
    locNewSaleRegistrationId int;
  begin
    select S_DSC_SALE_REGISTRATION.nextval into locNewSaleRegistrationId from dual;
  
    insert into DSC_SALE_REGISTRATION (
      SALE_REGISTRATION_ID,
      SALESMAN_ID,
      COMMISSION_NUMBER,
      COMMISSION_YEAR,
      REGISTRATION_DATE,
      CANCELED,
      UPDATE_ENABLED
    )
    values (
      locNewSaleRegistrationId,
      aSalesmanId,
      aCommissionNumber,
      aCommissionYear,
      aRegistrationDate,
      0,
      1
    );
    return;
  end;

begin
   update TSY_CAR
   set SELLING_DATE = to_date('2011-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss')
   where SELLING_DATE < to_date('2011-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss');

  locUserList := USER_LIST (
      USER_DATA_ARRAY('27331','Bernd','Lehmann','b.lehmann@warmuth-mobile.de','R','01703','01703','33243'),
      USER_DATA_ARRAY('11521','Detlef','Fischer','dfischer@mgs-sachsen.de','R','00745','00745','40407'),
      USER_DATA_ARRAY('2001','Jutta','Vahling','jv-ueberguenn@gmx.de','W','00945','00945','41921'),
      USER_DATA_ARRAY('3111','André','Honnacker','andre.honnacker@auto-josten.de','R','621','621','42153'),
      USER_DATA_ARRAY('11520','Björn','Diedrich','diedrich@laas-automobile.de','R','01622','01622','46264'),
      USER_DATA_ARRAY('4095','Harald','Appel','harald.appel@autohaus-rausch.com','R','22','22','49204'),
      USER_DATA_ARRAY('28359','Michael','Adam','m.adam@frankfurt-seat.de','W','00664','00664','37711'),
      USER_DATA_ARRAY('27934','Franziska','Bieberstein','franziska.bieberstein@seat-lutz.com','R','01844','01844','49298'),
      USER_DATA_ARRAY('7184','Elke','Ikert','d32468@seatpartner.de','R','01440','01440','32468'),
      USER_DATA_ARRAY('25447','Holger','Schulze','holger.schulze@autohaus-himbert.de','R','787','595','43591'),
      USER_DATA_ARRAY('13903','Nino','Brandt','n.brandt@ah-ehrhardt.com','R','01001','01001','33111'),
      USER_DATA_ARRAY('2853','Richard','Genßler','richardgenssler@starke-autos.de','W','00071','00071','49409'),
      USER_DATA_ARRAY('11400','Christine','Schirmer','c.schirmer@autohaus-leubnitz.de','R','11512','11512','33120'),
      USER_DATA_ARRAY('13855','Rosalie','Lehmann','rlehmann@vankolck.de','R','81264','00983','32701'),
      USER_DATA_ARRAY('12039','Marc','Baumbach','marc.baumbach@seat-roemer.de','W','80983','80983','48224'),
      USER_DATA_ARRAY('24249','Christian','Harles','christian.harles@schnurrer.de','R','00594','00594','41467'),
      USER_DATA_ARRAY('2113','Manfred','Mulder','','R','00441','00441','49671'),
      USER_DATA_ARRAY('3974','Andreas','Möhrpahl','moehrpahl@ambungsberg.de','R','01301','00656','40129'),
      USER_DATA_ARRAY('10386','Leiting','Ingo','i.leiting@leiting-automobile.de','R','00810','00810','40860'),
      USER_DATA_ARRAY('5127','Andrea','Schmid','','W','00138','00138','43109'),
      USER_DATA_ARRAY('9310','Thomas','Knaup','','R','00033','00033','41467'),
      USER_DATA_ARRAY('12295','Eliane','Grellmann','e.grellmann@seatwinkler.de','R','01084','01084','30465'),
      USER_DATA_ARRAY('12350','Steffen','Barfuss','steffen.barfuss@seat-kuehn.de','R','81238','00242','40649'),
      USER_DATA_ARRAY('7508','Nadine','Starck','ueberguenn@seatpartner.de','R','00179','00179','41921'),
      USER_DATA_ARRAY('12173','Denis','Klonowski','seat_klonowski_sfb@t-online.de','R','81255','81255','31453'),
      USER_DATA_ARRAY('43990','Franziska','Matthes','franziska.matthes@senorita-maria.de','R','80560','01110','40560'),
      USER_DATA_ARRAY('12739','Michael','Werner','michael.werner@auto-becher.de','R','00997','00997','40501'),
      USER_DATA_ARRAY('51139','Florian','Kugler','f.kugler@feser-joachim.de','R','01002','01002','40570'),
      USER_DATA_ARRAY('6088','Alexander','Goldmann','a.goldmann@automobile-paderborn.de','R','00330','00330','41459'),
      USER_DATA_ARRAY('16973','Lasse','Petersen','lasse.petersen@hackerott.de','R','81206','01445','49310'),
      USER_DATA_ARRAY('13211','Francesco','Kienlein','f.kienlein@auto-zentrum-nuernberg-feser.de','R','00491','00491','40425'),
      USER_DATA_ARRAY('394','Georg-Jörg ','Trundt','info@autohauskulzer.de','R','00374','00796','42544'),
      USER_DATA_ARRAY('7893','Heiko','Balzereit','','R','00421','421','32085'),
      USER_DATA_ARRAY('214','Markus','Reichel','markus.reichel@seat-guennel.de','R','01494','01494','32484'),
      USER_DATA_ARRAY('44685','Hans - Ulrich','Schulte','h.schulte@automobile-paderborn.de','R','1132','1132','41459'),
      USER_DATA_ARRAY('655','Jan-Peter','Sudmann','mpcreiff@yahoo.de','R','00230','00230','49760'),
      USER_DATA_ARRAY('26579','Juliane','Meyer','','R','00261','00261','35785'),
      USER_DATA_ARRAY('2869','Manfred','Bertels','m.bertels@seat-dehner.de','R','01701','01701','41033'),
      USER_DATA_ARRAY('6554','Dirk','Schütz','','R','01411','01411','47309'),
      USER_DATA_ARRAY('12527','Hans-Dieter','Schleich','','R','11627','11627','40482'),
      USER_DATA_ARRAY('17124','Torsten','Kirchner','t.kirchner@ah-ehrhardt.com','R','00695','00695','40527'),
      USER_DATA_ARRAY('11806','Patrick','Cziborra','p.cziborra@ratiomobil.de','R','00295','00295','40309'),
      USER_DATA_ARRAY('2609','Rolf','Meyer','r.meyer@bellendorf.de','W','00444','00444','40975'),
      USER_DATA_ARRAY('13235','Holger','Maack','Holger.Maack@hlautomobile.de','R','487','00487','33944'),
      USER_DATA_ARRAY('26575','Torsten','Dobeneck','tdobeneck@web.de','R','01860','01860','33863'),
      USER_DATA_ARRAY('44114','Soeren','Karstens','','R','00377','00377','40511'),
      USER_DATA_ARRAY('25332','Uwe','Schmidt','','R','12222','12222','42153'),
      USER_DATA_ARRAY('35187','Peter','Hille','hille.p@web.de','R','00436','0436','40575'),
      USER_DATA_ARRAY('3966','Katrin','Neumayr','','R','00956','00956','48666'),
      USER_DATA_ARRAY('13458','Florian','Schöpfer','florian.schoepfer@gottfried-schultz.de','R','00742','00742','40245'),
      USER_DATA_ARRAY('5187','Klaus','Korb','korb.iberia@t-online.de','R','00426','00426','49581'),
      USER_DATA_ARRAY('7837','Timo','Till','t.till@ratiomobil.de','R','69','69','40195'),
      USER_DATA_ARRAY('13472','Andreas','Karpen','a.karpen@tix.de','R','00525','00525','40513'),
      USER_DATA_ARRAY('2856','René','Thomas','r.thomas@autohaus-krenz.de','R','01326','01326','32191'),
      USER_DATA_ARRAY('2116','Andreas','Morche','a.morche@ah-ehrhardt.com','R','00244','00244','33812'),
      USER_DATA_ARRAY('7047','Tino','Koeppe','verkauf@seat-oldenburg.de','R','01174','01174','30406'),
      USER_DATA_ARRAY('6692','Ralf','Schäfer','r.s.d.f@t-online.de','R','01873','01873','32735'),
      USER_DATA_ARRAY('5056','Dirk','Wilstacke','willy_wilstacke@gmx.de','R','15','15','44059'),
      USER_DATA_ARRAY('2650','Jürgen','Timmerberg','autohaustimmerberg@seatpartner.de','R','00115','88020','48020'),
      USER_DATA_ARRAY('13622','Thomas','Stefi','t.stefi@schuler-eisner.de','W','00475','00475','34304'),
      USER_DATA_ARRAY('28637','Hüseyin','Evkaya','verkauf@automobile-breitenberger.de','R','00674','00674','40544'),
      USER_DATA_ARRAY('10390','Ronald','Trapp','','R','81132','00400','38296'),
      USER_DATA_ARRAY('7633','GIOVANNI','SAVASTA','','R','00210','00210','48909'),
      USER_DATA_ARRAY('1287','Maria','Schnurrer','seat@schnurrer.de','R','0590','0590','41467'),
      USER_DATA_ARRAY('34655','Sina','Prenzel','sina.prenzel@meyer-elstorf.de','R','40415','00763','40415'),
      USER_DATA_ARRAY('2891','Katrin','Schmidt','katrin.schmidt@seat-falkenstein.de','R','0600','0600','33375'),
      USER_DATA_ARRAY('10951','Andreas','Mohr','a.mohr@frankfurt-seat.de','R','490','490','37711'),
      USER_DATA_ARRAY('16651','Florian','Lottes','flo04@gmx.net','R','00899','00899','47562'),
      USER_DATA_ARRAY('353','Peter','Rose','rose-mueller.gmbh@t-online.de','R','00151','00151','41823'),
      USER_DATA_ARRAY('3029','Rene','Stock','rene.stock@amb-autowelt.de','R','00848','00848','40127'),
      USER_DATA_ARRAY('9315','Erol','Sahbaz','erol636@gmx.de','R','00464','00464','47694'),
      USER_DATA_ARRAY('69397','Thomas','Empacher','thomas.empacher@auto-josten.de','R','82153','12229','42153'),
      USER_DATA_ARRAY('10028','Guido','Kuipers','','R','81187','00273','46302'),
      USER_DATA_ARRAY('12598','Karsten','Kraft','kkraft@mgs-autozentrum.de','R','00126','00126','40445'),
      USER_DATA_ARRAY('514','Albert','Schicker','seatraiffeisen@seatpartner.de','W','0756','0756','46418'),
      USER_DATA_ARRAY('26519','Frank','Beeckmann','','R','V169160','12230','42153'),
      USER_DATA_ARRAY('12873','Grit','Nagelschmidt','G.Nagelschmidt@scherer-gruppe.de','R','00996','00996','40474'),
      USER_DATA_ARRAY('12478','Kay','Eger','k.eger@ah-ehrhardt.com','R','00675','00675','40369'),
      USER_DATA_ARRAY('8252','Steffen','Schlögl','','R','00379','00379','48585'),
      USER_DATA_ARRAY('9322','Claudia','Winkler','','R','00409','00409','47961'),
      USER_DATA_ARRAY('55490','Oskar','Schneider','oskar.schneider@grafhardenberg.de','R','1211','1211','49433'),
      USER_DATA_ARRAY('2863','Peter','Möller','peter.mller@auto-stamm.de','R','00437','00437','42439'),
      USER_DATA_ARRAY('1291','Heinar','Müller','heinar.mueller@fleimue.de','R','00240','00240','45811'),
      USER_DATA_ARRAY('2841','Alexander','Schreittmiller','','R','01881','01881','48232'),
      USER_DATA_ARRAY('11904','Steffen','Rentergent','steffen.rentergent@gottfried-schultz.de','R','81006','1879','40245'),
      USER_DATA_ARRAY('1894','Stefan','Schneider','stefan.schneider@schmitz.de','R','01406','01406','48470'),
      USER_DATA_ARRAY('9633','Christoph','Koenig','C.Koenig@derautokoenig.de','R','00564','00564','47422'),
      USER_DATA_ARRAY('10296','Andreas','Fröhnert','andreas.froehnert@automobile-mueller.info','R','81100','81100','40370'),
      USER_DATA_ARRAY('26583','Annette','Trebing','a.trebing@seatkortemeyer.de','R','00641','00641','48801'),
      USER_DATA_ARRAY('17123','Daniel','Seidler','daniel.seidler@hackerott.de','W','81207','417','49310'),
      USER_DATA_ARRAY('5581','Manuela','Stichnothe','mstichnothe@t-online.de','W','00350','00350','44172'),
      USER_DATA_ARRAY('1614','Markus','Lutz','markus.lutz@seat-lutz.com','R','01391','01391','49298'),
      USER_DATA_ARRAY('1761','Claus','Kobia','claus@kobia.de','R','00040','00040','47783'),
      USER_DATA_ARRAY('944','Klaus','Buddensiek','buddensiek@seatpartner.de','R','01633','01633','47007'),
      USER_DATA_ARRAY('5029','Marco','Eigl','marco.eigl@pieper-mobile.de','R','00039','00039','43044'),
      USER_DATA_ARRAY('8339','Johannes','Klemme','johannes.klemme@seat-wolfsburg.de','R','01257','01257','35785'),
      USER_DATA_ARRAY('2821','Thomas','Tembrink','thomas.tembrink@leiting-automobile.de','R','01539','01539','40860'),
      USER_DATA_ARRAY('11523','Sebastian','Rose','s.rose@ah-ehrhardt.com','R','1355','1355','33812'),
      USER_DATA_ARRAY('3051','Andreas ','de N?ve','neve@laas-automobile.de','R','01620','01620','46264'),
      USER_DATA_ARRAY('34290','Uwe ','Kunz','U.Kunz@Autohaus-Habinghorst.de','R','01034','01034','40397'),
      USER_DATA_ARRAY('2944','Anke','Krüger','autohofmann@seatpartner.de','R','01785','01785','30481'),
      USER_DATA_ARRAY('11907','Maximilian','Deger','','R','55779','55779','43087'),
      USER_DATA_ARRAY('11489','Benjamin','Lichtenberger','b.lichtenberger@stuttgart-seat.de','R','11206','11206','40295'),
      USER_DATA_ARRAY('2034','Armin','Gödrich','info@auto-heiler.de','R','000178','000178','44083'),
      USER_DATA_ARRAY('5820','Janet','Okon','','R','1367','01367','34193'),
      USER_DATA_ARRAY('34038','Markus','Herbke','m.herbke@auto-heilmann.de','R','01173','01173','40552'),
      USER_DATA_ARRAY('16507','Thomas','Rettig','tom.rettig@gmx.net','R','660','660','46116'),
      USER_DATA_ARRAY('7644','Ronny','Schreier','Auto-LangeStrausberg@t-online.de','R','822','822','30121'),
      USER_DATA_ARRAY('13043','Hendrick','Pflaum','h.pflaum@seat-in-berlin.de','R','01476','1476','36650'),
      USER_DATA_ARRAY('7100','Rocco','Gerwins','AutohausGerwins@t-online.de','R','01115','01115','32590'),
      USER_DATA_ARRAY('1342','Daniel','Koch','daniel.koch.s@web.de','R','00396','00396','30953'),
      USER_DATA_ARRAY('53747','Johann','Haaf','johann.haaf@hackerott.de','R','01221','1221','49310'),
      USER_DATA_ARRAY('16602','Nicolai','Kalowsky','verkauf@kindler-seat.de','R','01269','01269','46957'),
      USER_DATA_ARRAY('13843','David','Morgenstern','d.morgenstern@ahrentsch.de','R','81018','81018','32344'),
      USER_DATA_ARRAY('1346','Heike ','Stenger','autohaus.stenger@t-online.de','R','01830','01830','49913'),
      USER_DATA_ARRAY('13699','Frank','Schneider','hoppe-eggesin@klick-mv.de','R','00502','00502','30287'),
      USER_DATA_ARRAY('5764','Jessica','Burnicki','burnicki@seat-berlin.de','R','80793','1207','42269'),
      USER_DATA_ARRAY('35481','Sebastian','Ellmer','sebastian.ellmer@hoffmann-mobile.de','R','80922','01058','34436'),
      USER_DATA_ARRAY('12325','Matthias','Steinfurth','steinfurth@autotechnik-bamberg.de','R','00202','00202','40443'),
      USER_DATA_ARRAY('13423','Andre','Hofmann','ahofmann@autohaus-ostmann.de','R','00691','00691','41343'),
      USER_DATA_ARRAY('1341','Lars ','Mundt','larsmundt@t-online.de','R','00133','00133','41092'),
      USER_DATA_ARRAY('27275','Dirk','Schmitz','schmitz@seat-lichthorn.de','R','000','00959','47457'),
      USER_DATA_ARRAY('13349','Marten','Lindemann','m.lindemann@autohaus-baeumer.de','R','22732','22732','40481'),
      USER_DATA_ARRAY('2902','Heiko','Stief','heiko.stief@autohaus-acs.de','R','1235','1235','49212'),
      USER_DATA_ARRAY('12925','Robert','Dietel','robert.dietel@seat-wolfsburg.de','R','00384','00384','35785'),
      USER_DATA_ARRAY('11908','Ronald','Bergmann','r.bergmann@autocentrum-michael.de','R','00162','00162','40403'),
      USER_DATA_ARRAY('1530','Susanne','Stratmann','info@autohaus-stratmann.de','R','37','37','45799'),
      USER_DATA_ARRAY('16376','Andre','Schulz','aschulz@ambungsberg.de','R','00632','00632','44652'),
      USER_DATA_ARRAY('8377','Kai','Hetze','k.hetze@ratiomobil.de','R','00760','00760','32794'),
      USER_DATA_ARRAY('26008','Christian ','Heister','c.heister@stuttgart-seat.de','W','00448','00448','40295'),
      USER_DATA_ARRAY('13115','Elmar','Arndt','e.arndt@ratiomobil.de','R','00456','00456','40309'),
      USER_DATA_ARRAY('5013','Martin','Winzer','info@auto-winzer.de','R','01862','1862','47228'),
      USER_DATA_ARRAY('9780','André','Warga','andre.warga@seat-guennel.de','R','0845','0845','32484'),
      USER_DATA_ARRAY('12617','Dirk','Jesse','verkauf.la@seat-tuning.de','R','00408','00408','41874'),
      USER_DATA_ARRAY('26613','Thorsten','Falk','','R','01878','01878','42153'),
      USER_DATA_ARRAY('6241','Kai','Waitkus','kaiwaitkus@online.de','R','00708','00708','42102'),
      USER_DATA_ARRAY('10957','Michael','Nowak','seat@me.com','R','02222','02222','40395'),
      USER_DATA_ARRAY('11234','Heike','Aßmann','seat-hoppe-eggesin@t-online.de','R','01780','01780','30287'),
      USER_DATA_ARRAY('26640','Enrico','Rosenberg','e.rosenberg@seat-in-berlin.de','R','00505','00505','36650'),
      USER_DATA_ARRAY('13346','Jan','Hennecke','jan.hennecke@hackerott.de','R','81262','00519','49310'),
      USER_DATA_ARRAY('16686','Carolin','Kobia','carolin@kobia.de','R','00753','00753','47783'),
      USER_DATA_ARRAY('445','Stefan','Stichnothe','autohaus-duingen@t-online.de','R','00351','00351','44172'),
      USER_DATA_ARRAY('34476','Ulf','Behrmann','ulf.behrmann@autohaus-penning.de','R','915','915','40558'),
      USER_DATA_ARRAY('13407','Mathias','Kopp','seat-fulda@gmx.de','R','13407','13407','42862'),
      USER_DATA_ARRAY('34519','Hasso','Becker','h.becker@delta-automobile.com','R','V180665','0897','40565'),
      USER_DATA_ARRAY('10486','Fabio','Renis','fabio.renis@roesch-gruppe.de','R','01719','01719','34371'),
      USER_DATA_ARRAY('26615','Norbert','Philipps','','R','12224','12224','42153'),
      USER_DATA_ARRAY('193','Uwe','Thomschke','thomschke@seatpartner.de','R','281','281','31887'),
      USER_DATA_ARRAY('9629','Iris','Falk','iris.falk@auto-josten.de','R','786','786','42153'),
      USER_DATA_ARRAY('12680','Michael','Ackermann','ackermann@berglar.com','R','00418','00418','40454'),
      USER_DATA_ARRAY('415','Johann','Schmid','seat-schmid@web.de','R','80139','00001','43109'),
      USER_DATA_ARRAY('3986','Bettina','Luther','bettina.luther@autohaus-samba.de','R','00241','00241','34592'),
      USER_DATA_ARRAY('57672','Bert','Kinzel','bert.kinzel@ah-schaeuble.vapn.de','R','26728','00976','40616'),
      USER_DATA_ARRAY('8378','Walter','Lell','w.lell@gerhart-jaenig.de','R','01031','01031','40177'),
      USER_DATA_ARRAY('52711','Detlef','Reckziegel','detlef.reckziegel@orli-seat.de','R','01829','01829','46001'),
      USER_DATA_ARRAY('9066','Dirk','Zinke','','R','01044','01044','31453'),
      USER_DATA_ARRAY('9695','Fleming','Breitkopf','f.breitkopf@seat-wedel.de','R','01214','01214','46469'),
      USER_DATA_ARRAY('3019','Mirko','Wiesemann','m.wiesemann@ratiomobil.de','R','00073','00073','36722'),
      USER_DATA_ARRAY('2971','Frank','Meirich','f.meirich@wenger-parschau.de','R','00471','00471','43494'),
      USER_DATA_ARRAY('4088','Anita','Rief','info@auto-rief.de','R','00065','00065','47562'),
      USER_DATA_ARRAY('28996','Jörg','Willemsen','joerg.willemsen@tuepker.de','R','11096','11096','40157'),
      USER_DATA_ARRAY('12648','Daniel','Becke','jundundlaas@t-online.de','R','00459','00459','32565'),
      USER_DATA_ARRAY('6932','Kay-Uwe','Reinhardt','verkauf@autohaus-leubnitz.de','R','11513','11513','33120'),
      USER_DATA_ARRAY('56551','Thomas','Glatzel','thomas.glatzel@bierschneider.de','R','01019','01019','40547'),
      USER_DATA_ARRAY('16270','Eugen','Piatetski','','R','01282','42862','42862'),
      USER_DATA_ARRAY('1317','Marina','Sanftleben','d31500@seatpartner.de','R','80254','80254','31500'),
      USER_DATA_ARRAY('724','Nicole','Meyer','','R','00846','00846','49182'),
      USER_DATA_ARRAY('13177','Stefan','Bittner','stefan.bittner@bierschneider.de','R','00497','00497','40508'),
      USER_DATA_ARRAY('1347','Klaus','Boos','','R','80280','80280','34576'),
      USER_DATA_ARRAY('26603','Hagen','Kuhnert','h.kuhnert@ambungsberg.de','W','23030','23030','44652'),
      USER_DATA_ARRAY('26244','Michael','Scholz','michael.scholz@autohaus-farnbacher.de','R','00886','00886','40535'),
      USER_DATA_ARRAY('56270','Luigi','Patane','luigi.patane@autoundservice.de','R','56270','56270','34029'),
      USER_DATA_ARRAY('84672','Raschid','Temirow','r.temirow@wenger-parschau.de','R','00012','00012','43494'),
      USER_DATA_ARRAY('7605','Ines','Stephan','ines-stephan@seat-lehmann.de','R','00357','00357','32221'),
      USER_DATA_ARRAY('85213','Kevin','Korte','korte@aawt.de','R','01388','01388','49671'),
      USER_DATA_ARRAY('1526','Torsten','Metz','','R','00154','00154','47406'),
      USER_DATA_ARRAY('7443','Astrid','Edelmann','','R','80580','00010','31844'),
      USER_DATA_ARRAY('30865','Stefan','Hegeler','','W','00190','00190','49999'),
      USER_DATA_ARRAY('13085','Leander','Bach','leander.bach@autohaus-vetter.com','R','00909','00909','40504'),
      USER_DATA_ARRAY('12673','Ralf Torsten','Saur','ralf.saur@autohaus-saur.de','R','80998','80998','40345'),
      USER_DATA_ARRAY('12377','Christof','Weber','Christof.Weber@fleischhauer.com','R','00199','00199','40208'),
      USER_DATA_ARRAY('12287','Thomas Lang','C235','','R','V153507','C235','40390'),
      USER_DATA_ARRAY('7682','Lars','Stremming','Lars.Stremming@portak.de','W','00826','00826','41041'),
      USER_DATA_ARRAY('3168','Reinhard','Buchta','r.buchta@seat-weidner.de','R','01817','01817','47546'),
      USER_DATA_ARRAY('3094','Mario','Fuchs','mario.fuchs@seat-falkenstein.de','R','01517','01517','33375'),
      USER_DATA_ARRAY('59088','Thomas','Haars','t.haars@ambungsberg.de','R','0986','0986','44652'),
      USER_DATA_ARRAY('13288','Michael','Morweiser','','R','81268','00058','40518'),
      USER_DATA_ARRAY('368','Klaus','Zürn','','R','080904','0','42021'),
      USER_DATA_ARRAY('2894','Werner','Heidemüller','koehler@seatpartner.de','R','80114','00318','30716'),
      USER_DATA_ARRAY('15731','Timo','Nottebrock','','R','81171','81171','40404'),
      USER_DATA_ARRAY('45292','Manfred','Baumann','m.baumann@wenger-parschau.de','R','01315','01315','43494'),
      USER_DATA_ARRAY('68978','Sebastian','Ghislain','sebastian.ghislain@fleischhauer.com','R','16699','1009','40514'),
      USER_DATA_ARRAY('5444','Andreas','Daunhauer','a.daunhauer@autohaus-lips.de','R','81242','0117','42251'),
      USER_DATA_ARRAY('26648','Sylvio','Richter','','R','00310','00310','33243'),
      USER_DATA_ARRAY('7803','Michael','Christiäner','michael.christiaener@christiaener.de','R','80553','80553','47813'),
      USER_DATA_ARRAY('9579','Thomas','Schwalb','t.schwalb@autobauer-paf.de','R','1265','1265','48666'),
      USER_DATA_ARRAY('3955','Ron','Schick','ron.schick@autohauspetri.de','R','01149','01149','32921'),
      USER_DATA_ARRAY('61597','Dieter','Powierski','d.powierski@ambungsberg.de','R','00980','00980','40129'),
      USER_DATA_ARRAY('7593','Viktoria','Herklotz','','R','1859','1859','31852'),
      USER_DATA_ARRAY('9673','Heike','Winkler','ah-mayer@t-online.de','R','01506','01506','34088'),
      USER_DATA_ARRAY('14059','Robin','Barthel','barthel@havel-autos.de','R','01401','01401','34088'),
      USER_DATA_ARRAY('26599','Herbert','Scheller','preuss.vtb@partner.skoda-auto.de','R','S82501S3','00206','42501'),
      USER_DATA_ARRAY('363','Andre','Wrede','D41963@seatpartner.de','R','80135','00055','41963'),
      USER_DATA_ARRAY('26541','Bernd','Hilpert','seat-verkauf@seat-preuss.de','R','00322','00322','40681'),
      USER_DATA_ARRAY('28154','Florian','Beyer','fb@autohaus-ball.de','R','1863','1863','48496'),
      USER_DATA_ARRAY('7620','Hans Juergen','Herrmann','h.j.herrmann@web.de','R','00293','00293','34797'),
      USER_DATA_ARRAY('12092','Josef','j.reindl','','R','00094','00094','40449'),
      USER_DATA_ARRAY('7104','Katja','Sanftleben','Sanftleben@Seatpartner.de','R','80255','80255','31500'),
      USER_DATA_ARRAY('45809','Jörn','Mosbach','joern.mosbach@kuhl.de','R','01364','01364','40585'),
      USER_DATA_ARRAY('10248','Achim','Naujoks','','R','00433','00433','34592'),
      USER_DATA_ARRAY('10400','Christoph','Pröll','christoph.proell@schwaba.de','R','01372','01372','48232'),
      USER_DATA_ARRAY('28201','Oguz','Civan','oguz.civan@auto-josten.de','R','26178','26178','42153'),
      USER_DATA_ARRAY('25246','Jens ','Beckert','','R','00593','00593','31089'),
      USER_DATA_ARRAY('27515','Stephanie','Lau','stephanie.lau@DE515190.vapn.de','R','01004','01004','40363'),
      USER_DATA_ARRAY('24500','Heiko','Kühn','info@seat-kuehn.de','R','1190','1190','40649'),
      USER_DATA_ARRAY('46641','Michael','Boumans','m.boumans@dresen.de','W','01611','01611','40551'),
      USER_DATA_ARRAY('9809','Stefan','Hubert','s.hubert@ah-burmeister.de','R','432','432','30449'),
      USER_DATA_ARRAY('15915','Benjamin','Wallinger','','R','01700','01700','40495'),
      USER_DATA_ARRAY('9364','Jennifer','Mester','mester@aawt.de','R','00092','00092','49671'),
      USER_DATA_ARRAY('2147','Andreas ','Ball','Autohaus.Ball@t-online.de','R','34','34','48496'),
      USER_DATA_ARRAY('16211','Kevin','Fischer','seat-dambach@gmx.de','R','V161107','00771','42463'),
      USER_DATA_ARRAY('12198','Alexander','Granberg','a.granberg@fischer-automobile.de','R','100','100','40449'),
      USER_DATA_ARRAY('7081','Jens','Grunert','','R','00082','00072','34258'),
      USER_DATA_ARRAY('1775','Michaela','Knappe','','R','00352','00352','44067'),
      USER_DATA_ARRAY('45845','Frank','Müller','frank.mueller@avk-airport.de','R','01202','01202','40556'),
      USER_DATA_ARRAY('45846','Jan','Schettner','jan.schettner@avk-airport.de','R','01196','01196','40556'),
      USER_DATA_ARRAY('7496','Andreas','Brosend','a.brosend@seatschneider.de','R','80826','01069','49794'),
      USER_DATA_ARRAY('6280','Andreas','Ganzer','','R','00081','00081','44652'),
      USER_DATA_ARRAY('438','Jürgen','Hetmeier','','R','179-83877','137','43877'),
      USER_DATA_ARRAY('29830','Vanessa','Schmitz','vanessa.schmitz@ahschmitz.de','R','00779','00779','48470'),
      USER_DATA_ARRAY('4916','Frank','Koch','verkauf@autohaus-am-waldfrieden.de','R','00097','97','31763'),
      USER_DATA_ARRAY('16286','Michaela','Kobler','MichaelaKobler@gmx.de','R','00170','00170','43109'),
      USER_DATA_ARRAY('4339','Jan','Legler','vertrieb@autobruhns.de','R','01801','01801','32719'),
      USER_DATA_ARRAY('30004','Timo','Seefeld','timo.seefeld@seat-roemer.de','W','00672','00672','48224'),
      USER_DATA_ARRAY('49475','Sascha','Lindenborn','Lindenborn@auto-damm.com','R','01882','01882','40580'),
      USER_DATA_ARRAY('1612','Karl-Heinz','Bachmann','heinz.bachmann@autohaus-bachmann.de','R','S88208S2','01','48208'),
      USER_DATA_ARRAY('13093','Leonie','Hofmann','l.hofmann@schuler-eisner.de','R','0446','0446','34304'),
      USER_DATA_ARRAY('9821','Wolfgang','Böhm','wolfgang.boehm@bierschneider.de','R','17046','17046','40308'),
      USER_DATA_ARRAY('3093','Thomas ','Baumann','thomas-baumann@autoland-hoehne.de','R','00320','00320','33910'),
      USER_DATA_ARRAY('1795','Frank','Klein','f.klein@seat-beivers.de','W','00453','00453','44881'),
      USER_DATA_ARRAY('583','Michael','Jelinek','michael.jelinek@jelinek-automobile.de','R','00723','00723','48011'),
      USER_DATA_ARRAY('73948','Torsten','Röhling','torsten.roehling@autohaus-berolina.de','R','00602','00602','40660'),
      USER_DATA_ARRAY('1793','Manfred','Ambacher','ambacher.kraftfahrzeuge@t-online.de','R','80325','S84091S1','44091'),
      USER_DATA_ARRAY('1074','Hans-Willi','Laufenberg','Seat-Laufenberg@t-online.de','R','00153','00153','43541'),
      USER_DATA_ARRAY('1294','Thomas','Piskur','t.piskur@autohaus-schloegl.de','W','01314','01314','48585'),
      USER_DATA_ARRAY('4277','Frank','Pflug','gruenhage@t-online.de','R','80235','616','33227'),
      USER_DATA_ARRAY('7436','Carsten','Unger','carsten.u@t-online.de','R','00411','00411','31089'),
      USER_DATA_ARRAY('26632','Ingolf','Zain','ingolf.zain@autohaus-bohnes.de','R','00000','720','35742'),
      USER_DATA_ARRAY('16253','Simon','Ostrawsky','simon.ostrawsky@ah-schedler.de','R','00410','00410','42773'),
      USER_DATA_ARRAY('45903','Tim ','Reinert','tim.reinert@boullier.de','R','V182554','01230','40573'),
      USER_DATA_ARRAY('26578','Isabel','Gaszynski','igaszynski@autohausbachmann.de','R','01513','01513','33251'),
      USER_DATA_ARRAY('3419','Detlev','Krüger','detlev.krueger@portak.de','R','00670','00670','41041'),
      USER_DATA_ARRAY('44029','Martin','Slatosch','martin.slatosch@fleischhauer.com','R','1116','1116','42455'),
      USER_DATA_ARRAY('64272','Daniel','Strauß','daniel.strauss@bierschneider.de','R','01008','01008','40308'),
      USER_DATA_ARRAY('69676','Paul','Nelischer','paul.nelischer@fleischhauer.com','R','01092','01092','42455'),
      USER_DATA_ARRAY('10309','Martin','Stock','m.stock@auto-josten.de','R','00965','00965','42153'),
      USER_DATA_ARRAY('57310','David','Gilcher','david.gilcher@bierschneider.de','R','00460','00460','40620'),
      USER_DATA_ARRAY('34304','Sebastian','Alber','sebastianalber@starke-autos.de','R','00768','00768','49409'),
      USER_DATA_ARRAY('7929','Artur','Fix','artur.fix@volkswagen-zentrum-leverkusen.de','R','00090','00090','40232'),
      USER_DATA_ARRAY('2534','Heinz-Georg','Kuper','info@rasch-automobile.de','R','00325','00325','49182'),
      USER_DATA_ARRAY('64238','David','Weber','david.weber@fischer-jena.de','R','27779','27779','33553'),
      USER_DATA_ARRAY('67267','Matthias','Menke','gepp.verkauf@de435410.vapn.de','R','00001','00715','42382'),
      USER_DATA_ARRAY('74198','Matthias','Bau','bau.matthias@web.de','R','1376','1376','46299'),
      USER_DATA_ARRAY('77068','Ralf','Trapp','r.trapp@bellendorf.de','R','00830','00830','40975'),
      USER_DATA_ARRAY('26534','Dennis','Buskohl','D.Buskohl@autocentrum-michael.de','R','00819','00819','40403'),
      USER_DATA_ARRAY('12040','Marco','Glagau','marco.glagau@seat-roemer.de','R','01875','01875','48224'),
      USER_DATA_ARRAY('567','Helge','Rost','h.rost@autohaus-rost.com','R','01022','01022','47643'),
      USER_DATA_ARRAY('83147','Thomas','Jakobs','thomas.jakobs@autohaus-himbert.de','R','304359','V197650','43591'),
      USER_DATA_ARRAY('11288','Thomas','Maier','thomas.maier@autohaus-zander.de','R','0001','20834','40354'),
      USER_DATA_ARRAY('74147','Paul','Bartel','p.bartel@automobile-paderborn.de','U','01223','01223','41459'),
      USER_DATA_ARRAY('1072','Martin','Ziegler','d42528@seatpartner.de','R','1056','1056','42528'),
      USER_DATA_ARRAY('1661','Roman','Dehner','r.dehner@seat-dehner.de','R','823','823','41033'),
      USER_DATA_ARRAY('70502','Rudolf','Dewald','r.dewald@auto-zentrum-nuernberg-feser.de','R','01076','01076','40425'),
      USER_DATA_ARRAY('34651','Andre','Jankowski','a.jankowski@ah-gruen.com','R','00009','1','40542'),
      USER_DATA_ARRAY('1962','Toralf','Brendler','toralfbrendler@t-online.de','R','01442','1442','32760'),
      USER_DATA_ARRAY('2244','Bernd','Lietz','b.lietz@bellendorf.de','R','01318','01318','40975'),
      USER_DATA_ARRAY('3203','Thomas','Otteni','thomas.otteni@otteni-strauss.de','R','00113','00113','46761'),
      USER_DATA_ARRAY('3327','Klaus','Preuss','klaus.preuss@seat-preuss.de','R','00712','00712','42501'),
      USER_DATA_ARRAY('10645','Stefan','Heß','stefan.hess@minrath.de','R','00902','00902','46949'),
      USER_DATA_ARRAY('7976','Lars','Himpel','lars.himpel@t-online.de','R','00671','00671','32204'),
      USER_DATA_ARRAY('26529','Martin','Höller','verkauf@sk-handels-ag.de','R','1','40340/HOELLER','40340'),
      USER_DATA_ARRAY('12367','Thomas','Ingenhorst','tingenhorst@mgs-autozentrum.de','R','01114','01114','40446'),
      USER_DATA_ARRAY('13080','Detlev','Schlecht','detlev@autohaus-koesters.de','R','601','601','46175'),
      USER_DATA_ARRAY('4472','Michael','Bernert','m.bernert@autoundspass.de','R','550','550','49751'),
      USER_DATA_ARRAY('47127','Oliver','Thomsen','oliver.thomsen@autohausschulte.de','R','01886','01886','40615'),
      USER_DATA_ARRAY('2013','Alexander','Küchenthal','alexander.kuechenthal@voets-md-sued.de','R','0916','0916','33570'),
      USER_DATA_ARRAY('6069','Jens','Heuermann','jens.heuermann@portak.de','R','1081','1081','41041'),
      USER_DATA_ARRAY('28933','David','Balkhausen','balkhausen@kempen24.de','R','00939','00939','40334'),
      USER_DATA_ARRAY('69157','Michael','Lohoff','michael.lohoff@zabka.de','R','81278','81278','40502'),
      USER_DATA_ARRAY('67266','Carsten','Vedder','vedder@auto-damm.com','R','01883','01883','40580'),
      USER_DATA_ARRAY('13414','','Geschaeftsfuehrung','f.tix@tix.de','R','00531','00531','40513'),
      USER_DATA_ARRAY('72302','Mike','Schmidt','schmidt@autohaus-ostmann.de','W','01232','01232','41343'),
      USER_DATA_ARRAY('2848','Benjamin','Hensen','b.hensen@lehmann.seat.de','R','0789','0789','32255'),
      USER_DATA_ARRAY('12388','Marco','Serafini','m.serafini.75@googlemail.com','R','249','249','40894'),
      USER_DATA_ARRAY('1625','Christian','Klotzsch','Christian.Klotzsch@fleischhauer.com','R','00044','00044','42455'),
      USER_DATA_ARRAY('67196','Steffen','Diethelm','diethelm@sebra-bs.de','R','01045','01045','46914'),
      USER_DATA_ARRAY('5044','Alexander','Eckrodt','alexander.eckrodt@christiaener.de','R','01323','01323','47813'),
      USER_DATA_ARRAY('2986','Ralf','Rathsack','rathsack@ambungsberg.de','R','00145','00145','44652'),
      USER_DATA_ARRAY('11649','Thomas','Uselding','t.uselding@autohaus-habinghorst.de','R','00872','00872','40397'),
      USER_DATA_ARRAY('10071','Peter ','Bischofs','verkauf@engels-cars.com','R','S80360S2','81068','40360'),
      USER_DATA_ARRAY('15940','Jan','Leitner','','R','00329','00329','40681'),
      USER_DATA_ARRAY('34289','Manuela ','Gringmuth','m.gringmuth@autohaus-habinghorst.de','R','01027','01027','40397'),
      USER_DATA_ARRAY('9317','Lars','Borger','lars.borger@hoffmann-mobile.de','R','1524','1524','34436'),
      USER_DATA_ARRAY('57671','Hendrik','Deters','hendrik.deters@ah-schaeuble.vapn.de','R','16623','00977','40616'),
      USER_DATA_ARRAY('11650','Wolfgang','Kiefert','w.kiefert@autohaus-habinghorst.de','R','00876','00876','40397'),
      USER_DATA_ARRAY('12571','Alois','Nisslein','a.nisslein@autohausulmer.de','R','00987','00987','40373'),
      USER_DATA_ARRAY('24771','Nadine ','Becker','n.becker@tix.de','R','01375','01375','40513'),
      USER_DATA_ARRAY('12202','Andreas','Gehnen','gehnen@kempen24.de','R','00389','00389','40334'),
      USER_DATA_ARRAY('4363','Heiko','Göllner','goellner@seateh.de','R','00622','00622','32697'),
      USER_DATA_ARRAY('7679','Wolfgang','Groß','wolfigro@web.de','R','00507','00507','47406'),
      USER_DATA_ARRAY('46417','Johannes','Vollmar','j.vollmar@ah-tepass.de','W','17723','01474','40507'),
      USER_DATA_ARRAY('46313','Arndt','Bischoff','euer-hochwuerden@gmx.de','R','01347','01347','32646'),
      USER_DATA_ARRAY('6746','Christa','Huhmann','fhuhmann@seatpartner.de','R','00164','00164','33014'),
      USER_DATA_ARRAY('13779','Michael','Türschmann','seat_klonowski@t-online.de','R','01475','01475','31453'),
      USER_DATA_ARRAY('16400','Hakan','Durmaz','h.durmaz@autohaus-alsbach.de','R','80750','80750','45250'),
      USER_DATA_ARRAY('9804','Dietmar','Schäfer','dietmar.schaefer@schauerte.com','R','861','861','40226'),
      USER_DATA_ARRAY('9388','Daniel','Kamphausen','autohaus-kamphausen@gmx.de','R','00552','00552','42897'),
      USER_DATA_ARRAY('7592','Oliver','Koch','oliver.koch@hackerott.de','R','80111','80111','49310'),
      USER_DATA_ARRAY('1321','Ferid','Speck','seat.speck@t-online.de','W','01449','01449','46361'),
      USER_DATA_ARRAY('10939','Tobias','Link','LinkT@streit.seat.de','R','00009','00009','48143'),
      USER_DATA_ARRAY('10970','Sebastian','Arndt','sebastianarndt@gmx.de','R','81272','81272','40405'),
      USER_DATA_ARRAY('71930','Ulrich','König','koenig@autotechnik-bamberg.de','W','V193362','01039','40443'),
      USER_DATA_ARRAY('27709','David','Forbrich','preuss.verkauf@partner.skoda-auto.de','R','V167893','01046','42501'),
      USER_DATA_ARRAY('48166','Torsten','Rusch','torsten.rusch@automobile-mueller.info','R','00007','00007','40370'),
      USER_DATA_ARRAY('72822','André','Schardt','a.schardt@stuttgart-seat.de','R','20495','20495','40295'),
      USER_DATA_ARRAY('11250','Alfred','Hedwig','alfred.hedwig@autohaus-suedring.de','R','V147209','01020','40435'),
      USER_DATA_ARRAY('46834','Marcus','Buchbinder','buchbinder@seatpartner.de','R','01624','01624','40605'),
      USER_DATA_ARRAY('12543','Thorsten','Rockstroh','','R','865','865','40232'),
      USER_DATA_ARRAY('11229','Alexander','Ziegler','ziegler@arg.de','R','15864','303','41505'),
      USER_DATA_ARRAY('46057','Jochen','Lennertz','jochen.lennertz@marnet.de','R','01302','01302','36064'),
      USER_DATA_ARRAY('13038','Doreen ','Schmidt','d.schmidt@seat-in-berlin.de','R','01162','01162','36650'),
      USER_DATA_ARRAY('15887','Manuel','Meder','meder@procar-auto.de','R','12','12','40475'),
      USER_DATA_ARRAY('403','Jürgen','Suttner','info@auto-suttner.de','R','01831','01831','42811'),
      USER_DATA_ARRAY('61761','Christian','Benz','c.benz@frankfurt-seat.de','R','00010','1320','37711'),
      USER_DATA_ARRAY('1304','Bernd','Rief','a.rief@auto-rief.de','R','00841','00841','47562'),
      USER_DATA_ARRAY('28471','Christian','Reinhart','christian.reinhart@autoundservice.de','W','01519','01519','34029'),
      USER_DATA_ARRAY('72330','Martin','Würfel','www.wilstacke-growe@seatpartner.de','R','01590','01590','44059'),
      USER_DATA_ARRAY('74479','Branca','Bapp','b.bapp@stuttgart-seat.de','W','00705','00705','40295'),
      USER_DATA_ARRAY('83230','Sven','Putzker','sven.putzker@roesch-gruppe.de','R','00775','00775','34371'),
      USER_DATA_ARRAY('2963','Sebastian','Stahlkopf','d31836@seatpartner.de','R','00406','00406','31836'),
      USER_DATA_ARRAY('73433','Stefan','Elspass','stefan@elspass.de','R','7461041','6516516','40632'),
      USER_DATA_ARRAY('4816','Bianka','Broemme-Hähnel','Phanbi@web.de','R','1012','1012','30511'),
      USER_DATA_ARRAY('52979','Christine','Lipper','christine.lipper@minrath.de','R','1750','1750','46949'),
      USER_DATA_ARRAY('7668','Peter','Balzereit','balzereit@ambungsberg.de','R','01602','01602','37460'),
      USER_DATA_ARRAY('11953','Marcel','Mahnke','mahnke@ambungsberg.de','R','81159','11606','37460'),
      USER_DATA_ARRAY('43804','Martin','Broll','m.broll@autohaus-habinghorst.de','R','01032','01032','40397'),
      USER_DATA_ARRAY('80177','Marcus','Feindt','m.feindt@automobile-paderborn.de','R','01336','01336','41459'),
      USER_DATA_ARRAY('11805','','Geschäftsführung','rhoffmann@seat-hs.de','R','81225','81225','40418'),
      USER_DATA_ARRAY('2431','Ralf','Krieg','ralf.krieg@g.vapn.de','R','80363','80363','40166'),
      USER_DATA_ARRAY('9300','Ian','Young','kuma@seatpartner.de','R','1121','1121','47988'),
      USER_DATA_ARRAY('2014','Christian','Orlikowski','','R','284','284','46001'),
      USER_DATA_ARRAY('246','MICHAEL','EHRHARDT','m.ehrhardt@ah-ehrhardt.com','R','1000','1000','33111'),
      USER_DATA_ARRAY('13766','Mario','Schneider','m.schneider@autohaus-rauhoeft.de','R','01473','01473','31186'),
      USER_DATA_ARRAY('2898','Marco','Unger','lutz.unger@gmx.net','W','01824','01824','47864'),
      USER_DATA_ARRAY('26537','Angela','Sandermann','','R','179-83877','804','40492'),
      USER_DATA_ARRAY('306','Nebil','Moure','d40851@seatpartner.de','R','00093','00093','40851'),
      USER_DATA_ARRAY('502','Michael','Marsani','info@marsani.de','R','81013','81013','46124'),
      USER_DATA_ARRAY('501','Frank','Lecki','lecki.dortmund@freenet.de','R','189','189','46116'),
      USER_DATA_ARRAY('52310','Heinz','Voigt','h.voigt@ah-ehrhardt.com','R','01086','01086','40579'),
      USER_DATA_ARRAY('3108','Jörg','Schrattenecker','joerg.schrattenecker@mahag.de','W','01161','01161','41165'),
      USER_DATA_ARRAY('31390','Thomas','Steingässer','t.steingaesser@autohaus-alsbach.de','R','80808','80808','45250'),
      USER_DATA_ARRAY('2040','Christian ','Korte','c.korte@seatkortemeyer.de','W','00283','00283','48801'),
      USER_DATA_ARRAY('1293','Frank','Röder','frank.roeder@live.de','R','00665','00665','49433'),
      USER_DATA_ARRAY('72689','Stefan','Lecoutré','s.lecoutre@ambungsberg.de','R','119','119','40129'),
      USER_DATA_ARRAY('753','Wolfgang','Behringer','seat.behringer@t-online.de','U','94487','0001','34487'),
      USER_DATA_ARRAY('44348','Dieter','Seeger','dieter.seeger@fleischhauer.com','R','01122','01122','40313'),
      USER_DATA_ARRAY('84260','Sigmar','Fronius','s.fronius@seat-dehner.de','R','01337','01337','41033'),
      USER_DATA_ARRAY('11488','Marion','Szczepanski','info@koehler-seat.de','R','81218','81218','40455'),
      USER_DATA_ARRAY('7159','Olaf','Fischer','o.fischer@auto-gerstenberger.de','R','00304','00304','31071'),
      USER_DATA_ARRAY('11377','Daniel','Eberwein','d.eberwein@stuttgart-seat.de','R','11207','11207','40295'),
      USER_DATA_ARRAY('17114','Holger','Förstemann','hfoerstemann@mgs-sachsen.de','R','00891','00891','40407'),
      USER_DATA_ARRAY('12026','Michael','Krähmüller','verkauf.mk@seat-schneider.de','W','00919','00919','46523'),
      USER_DATA_ARRAY('3983','Klaus-Dieter','Schmidt','klaus.schmidt@auto-josten.de','R','795','795','42153'),
      USER_DATA_ARRAY('43766','Michael','Kackrow','michael.kackrow@seat-in-berlin.de','W','01262','01262','36650'),
      USER_DATA_ARRAY('26539','Markus','Schmidt','markus.schmidt@berglar-leib.de','R','00849','00849','40519'),
      USER_DATA_ARRAY('16753','Christian','Neumaier','seat-neumaier@t-online.de','R','1651','1651','48216'),
      USER_DATA_ARRAY('25175','Gunther','Kraus','g.kraus@ah-ehrhardt.com','R','00837','00837','40533'),
      USER_DATA_ARRAY('627','Claudia','Früchtl-Ebner','autohaus_fruechtl@seatpartner.de','R','01090','1090','48861'),
      USER_DATA_ARRAY('2503','Uwe','Sievert','d49760@seatpartner.de','R','304976','485','49760'),
      USER_DATA_ARRAY('1711','Daniela ','Kleinschlömer-Agel','autohaus_kleinschloemer_seat@t-online.de','R','01454','01454','48780'),
      USER_DATA_ARRAY('941','Friedhelm','Rau','f.rau@auto-rau.de','R','00726','00726','46922'),
      USER_DATA_ARRAY('71143','Thomas','Eichler','thomas.eichler@feicht.de','R','01180','01180','40625'),
      USER_DATA_ARRAY('243','Katrin','Freytag','manja.freytag@seat-autohaus-freytag.de','R','80181','00219','33081'),
      USER_DATA_ARRAY('10728','Bettina ','Hendeß','b.hendess@seat-in-berlin.de','R','00452','00452','36650'),
      USER_DATA_ARRAY('72681','Giuseppe','Saglimbeni','g.saglimbeni@stuttgart-seat.de','R','01177','01177','40295'),
      USER_DATA_ARRAY('30130','Jörg','Brester','j.brester@dresen.de','R','00703','00703','40551'),
      USER_DATA_ARRAY('3078','Martin ','Braunheim','mb@seat-as.de','R','80009','00427','40789'),
      USER_DATA_ARRAY('12102','Oliver','Kratzer','kratzer@voets.com','R','01621','01621','46914'),
      USER_DATA_ARRAY('3212','Thomas','Henke','henke@seat-wedel.de','R','124','124','46469'),
      USER_DATA_ARRAY('4066','Michael','Major','m.major@auto-schirra.de','R','00116','00116','46299'),
      USER_DATA_ARRAY('14158','Dusko','Potpara','potpara@auto-kraelemann.de','W','00166','00166','34797'),
      USER_DATA_ARRAY('4629','Thorsten','Römer','thorsten.roemer@seat-roemer.de','W','01313','01313','48224'),
      USER_DATA_ARRAY('10726','Peter','Elstner','peter.elstner@fischer-jena.de','R','01194','01194','33553'),
      USER_DATA_ARRAY('1737','Simone','Hladky','simone.hladky@autohaus-kuska.de','R','01098','01098','31941'),
      USER_DATA_ARRAY('53062','Marco','Peter','marco.peter@auto-ringler.de','R','V186702','1866','40522'),
      USER_DATA_ARRAY('4573','Mario','Volk','VolkM@streit.seat.de','R','00741','00741','48143'),
      USER_DATA_ARRAY('4537','Rainer','Jessen','','R','01188','1188','49221'),
      USER_DATA_ARRAY('9119','Jens','Büller','j.bueller@stuttgart-seat.de','R','01203','01203','40295'),
      USER_DATA_ARRAY('7632','AGOSTINO','CISTERNINO','a.cisternino@auto-emotion.de','R','209','209','48909'),
      USER_DATA_ARRAY('64963','Mario','Lembcke','m.lembcke@lehmann.seat.de','R','00924','00924','32255'),
      USER_DATA_ARRAY('3046','Peter','Hänisch','p.haenisch@ahrentsch.de','R','00504','00504','32344'),
      USER_DATA_ARRAY('64706','Emanuel','Bertele','bertele@autohaus-seitz.de','R','303417','732','34177'),
      USER_DATA_ARRAY('66631','Sascha','Anderson','sascha.anderson@voets-md-sued.de','R','01140','01140','33570'),
      USER_DATA_ARRAY('47035','Ali','Aarab','ali.aarab@autohaus-buchbinder.de','R','00757','00757','40605'),
      USER_DATA_ARRAY('67921','Marco','Stoll','marco.stoll@autohaus-buchbinder.de','R','00123','00123','40605'),
      USER_DATA_ARRAY('2008','Rainer','Himpel','autohaus_himpel@t-online.de','R','92204','01800','32204'),
      USER_DATA_ARRAY('485','Renate','Restle','info@auto-restle.de','R','00748','00748','45781'),
      USER_DATA_ARRAY('10245','Jörg','Geschäftsführung','Thomas.Maier@autohaus-zander.de','R','V171145','bitte zuteilen','40354'),
      USER_DATA_ARRAY('1352','Konny','Clauß','s.enders@cca-mobile.de','R','01125','01125','33758'),
      USER_DATA_ARRAY('144','Frank','Mühlbauer','seat-muehlbauer@t-online.de','R','889','889','30767'),
      USER_DATA_ARRAY('16011','Thomas','Bayer','thomas.bayer@mahag.de','R','00075','00075','41165'),
      USER_DATA_ARRAY('8190','Hartmut ','Behlmer','h.behlmer@seatkortemeyer.de','R','00911','00911','48801'),
      USER_DATA_ARRAY('26527','Armin','Bodenburg','abodenburg@web.de','R','81005','81005','46639'),
      USER_DATA_ARRAY('26516','Gerhard','Fisch','fisch-gerhard@t-online.de','R','00827','00827','48861'),
      USER_DATA_ARRAY('3990','Marcus','Schmidtke','autohaus-schmidtke@gmx.de','R','21','21','40746'),
      USER_DATA_ARRAY('52620','Georg','Dumbrava','g.dumbrava@schuler-eisner.de','R','V184309','01833','34304'),
      USER_DATA_ARRAY('60942','Rene ','Müller','rene.mueller@autoundservice.de','W','29153','29153','34029'),
      USER_DATA_ARRAY('52046','Martin','Stephan','martin.stephan@bierschneider.de','R','00990','00990','40620'),
      USER_DATA_ARRAY('9675','Beceiro','Philip','p.beceiro@bema-auto.de','R','00645','00645','41858'),
      USER_DATA_ARRAY('71511','Thies','Wilhelm','tmcw99@aol.com','R','01139','01139','37460'),
      USER_DATA_ARRAY('71583','Roman','Rosner','roman.rosner@vaer-automobile.de','R','00299','00299','40647'),
      USER_DATA_ARRAY('73542','Rainer','Freimuth','rainer.freimuth@schnurrer.de','R','01182','01182','41467'),
      USER_DATA_ARRAY('4439','Reinhard','Harter','ahlossburg@seatpartner.de','R','933214','00412','46639'),
      USER_DATA_ARRAY('73168','Martin','Kolasinski','martin.kolasinski@seat-wolfsburg.de','R','01387','01387','35785')
  );   
  
  /* Insert new salesmen */ 
  
  for i in locUserList.first..locUserList.last loop
    if (salesmanExists(locUserList(i)(1), locUserList(i)(6)) = 0) then     
      locDealerId := findDealer(locUserList(i)(8));
      if (locDealerId is null) then
        locDealerId := insertDealer(locUserList(i)(8));
      end if;  

      locSalesmanId := insertSalesman(locUserList(i), locDealerId);
      acceptSalesmanAgreement(locSalesmanId);
      
      dbms_output.put_line('User - ' || locUserList(i)(1) || ' ' || locSalesmanId || ' : inserted');
    end if;  
  end loop;


  /* Register sales for all salesmen */

  for salesmanRec in salesmanCursor loop
    dbms_output.put_line('Salesman - ' || salesmanRec.SALESMAN_ID || ' : processing');
  
    for saleRegistrationRec in saleRegistrationCursor(salesmanRec.DEALER_NUMBER, salesmanRec.SALESMAN_TYPE) loop
      
      registerSale(saleRegistrationRec.COMMISSION_NUMBER, saleRegistrationRec.COMMISSION_YEAR, salesmanRec.SALESMAN_ID, saleRegistrationRec.SELLING_DATE);      

      dbms_output.put_line('Sale - ' || saleRegistrationRec.COMMISSION_NUMBER || ' : inserted');
          
    end loop;
  end loop;

  commit;
end;
/

select count(*) from DSY_SALESMAN;
select count(*) from DSC_SALE_REGISTRATION;




