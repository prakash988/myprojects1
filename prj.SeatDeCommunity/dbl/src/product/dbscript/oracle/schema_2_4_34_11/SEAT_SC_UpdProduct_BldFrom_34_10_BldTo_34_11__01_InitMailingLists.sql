/*
  Initializes the mailing list items

  (c) 2019 Baader Computer, Roman Kunovsky
*/

declare

  v_mailingListId integer;
  v_userId Integer;
  type array_t is varray(115) of varchar2(100 BYTE);
  array array_t :=  array_t(
      'Laura.Adam@seat.de',
      'Uwe.Bach@seat.de',
      'Boris.Baerzler@seat.de',
      'Jan.Barz@seat.de',
      'Bernhard.Bauer@seat.de',
      'Torsten.Becker@seat.de',
      'Andreas.Buerger@seat.de',
      'Hauke.Buettgen@seat.de',
      'Ralf.Buschhaus@seat.de',
      'Michael.Buschmann@seat.de',
      'Elena.Christl@seat.de',
      'Aran.Cunties@seat.de',
      'Joachim.Daun@seat.de',
      'Frank.Dickner@seat.de',
      'Bernd.Droll@seat.de',
      'Jochen.Ebel@seat.de',
      'dominik.eiland@seat.de',
      'Christian.Elverfeld@seat.de',
      'Steffen.Enzenauer@seat.de',
      'Oliver.Faller@seat.de',
      'Marc.Fell@seat.de',
      'Dirk.Fieseler@seat.de',
      'Johannes.Fleck@seat.de',
      'Chris.Frahm@seat.de',
      'Martin.Fuchs@seat.de',
      'Ulrich.Funke@seat.de',
      'Eric.Gohe@seat.de',
      'Stefan.Gundelach@seat.de',
      'Frank.Hessel@seat.de',
      'extern.matthias.hey@seat.de',
      'Sven.Hochfeld@seat.de',
      'extern.nathalie.jaks@seat.de',
      'Christian.Janssen@seat.de',
      'Karla.Jung@seat.de',
      'J.kessler@V-maximal.de',
      'Christian.Kilzer@seat.de',
      'Marie-Kristin.Klapperer@seat.de',
      'Tobias.Krueger@seat.de',
      'Frank.Kuntschik@seat.de',
      'Stieven.Lawitzky@seat.de',
      'Joerg.Lehmann@seat.de',
      'Annette.Lehr@seat.de',
      'Heiko.Liebner@seat.de',
      's.magnus@v-maximal.de',
      'Daniel.Martin@seat.de',
      'Andreas.Mauritz@seat.de',
      'Klaus.Melzer@seat.de',
      'Sylvia.Mueller@seat.de',
      'Joern-Guido.Munkel@seat.de',
      'Thomas.Napieralla@seat.de',
      'Michael.Niedoresow@seat.de',
      'Thorsten.Pankalla@seat.de',
      'Lars.Peters@seat.de',
      'Roberto.Piano@seat.de',
      'Alexander.Piccu-vanSpeybrouck@seat.de',
      'Katrin.Platschke@seat.de',
      'Christian.Poellinger@seat.de',
      'Ronny.Preiss@seat.de',
      'robert.reitz@seat.de',
      'Maik.Ronis@seat.de',
      's.salvador@v-maximal.de',
      'extern.nico.schad@seat.de',
      'Dieter.Schneider@seat.de',
      'malte.scholz@seat.de',
      'patrick.sievers@seat.de',
      'Steffi.Spieweg@seat.de',
      'extern.stefan.stamerra@seat.de',
      'Guido.Steckel@seat.de',
      'sm@v-maximal.de',
      'Diana.Stoyhe@seat.de',
      'stu@branddepartment.de',
      'extern.oliver.thiede@seat.de',
      'Denise.Treutlein@seat.de',
      'vanessa.troehler@seat.de',
      'G.vondemBongart@v-maximal.de',
      'Christian.Voss@seat.de',
      'Claudia.Walther@seat.de',
      'Ruediger.Weitschat@seat.de',
      'Michael.Wersig@seat.de',
      'Andreas.Wunderlin@seat.de',
      'guido.krauss@seat.de',
      'markus.smentek@seat.de',
      'Swen.Rosentreter@seat.de',
      'Oliver.Vogt@seat.de',
      'extern.sema.coskun@seat.de',
      'extern.annette.lehr@seat.de',
      'extern.christian.tegtmeier@seat.de',
      'extern.manuela.roge@seat.de',
      'extern.marko.huebner@seat.de',
      'Stefan.Lewalter@seat.de',
      'jens.scheele@seat.de',
      'giuseppe.fiordispina@seat.de',
      'Markus.Sic@vwfs.com',
      'mirna.borowiec@vwfs.com',
      'benjamin.richtsteiger@vwfs.com',
      'Nadine.Gurol@vwfs.com',
      'Sandra.Altmann@vwfs.com',
      'ariane.schmidt@seat.de',
      'robert.engl@seat.de',
      'Oliver.Stelz@seat.de',
      'daniel.giese@interscreengmbh.de',
      'felix.meyer@interscreengmbh.de',
      'stephan.papenbreer@interscreengmbh.de',
      'Marco.Napolitano@seat.de',
      'lars.lange@vwfs.com',
      'Katharina.Theuerkauf@vwfs.com',
      'Ingo.Bockelmann@vwfs.com',
      'bernd.glaser@seat.de',
      'Uwe.Friedrich@seat.de',
      'lea.hagos@seat.de',
	  'andre.michalsky@seat.de',
	  'Silke.Konnen@interscreengmbh.de',
	  'Jan.Willem@interscreengmbh.de',
	  'andreas.meyer@interscreengmbh.de',
	  'christian.mueller@seat.de');

begin

  v_mailingListId := S_DSY_MAILING_LIST.nextval;

  insert into DSY_MAILING_LIST (
    MAILING_LIST_ID,
    MAILING_LIST_CODE,
    CREATE_DATE,
    CREATE_USER_ID,
    CHANGE_DATE,
    CHANGE_USER_ID
  )

  values (
           v_mailingListId,
           'COMMUNITY_NOTIFICATION',
           CURRENT_TIMESTAMP,
           null,
           null,
           null
         );

  for i in 1..array.count loop
    insert into DSY_MAILING_LIST_ITEM (
      MAILING_LIST_ITEM_ID,
      MAILING_LIST_ID,
      EMAIL,
      CREATE_DATE,
      CREATE_USER_ID,
      CHANGE_DATE,
      CHANGE_USER_ID
    )
    values(
            S_DSY_MAILING_LIST_ITEM.nextval,
            v_mailingListId,
            array(i),
            CURRENT_TIMESTAMP,
            null,
            null,
            null
          );
  end loop;

  commit;
end;