
declare

    type array_n is varray(1000) of varchar2(100 BYTE);
    user_first_name_array array_n := array_n('Jannik','Germund','Tobias','Lothar','Konrad','Ronald','Samuel','Johannes','Julian',
        'Jeremias','Konrad','Nicola','Kaleb','Otto','Eckehard','Stanislaus','Laurenz','Oliver','Jürgen','Konrad','Hilde','Margaretha',
        'Pauline','Julia','Jacqueline','Neele','Luise','Paula','Felizia','Gertrud','Angelina','Meta','Hilde','Marlene','Samantha','Martha',
        'Chiara','Magdalena','Janine','Michaela','Franziska','Maya','Tabea','Frieda','Mina','Emmi','Madlene','Gertrud','Emilia','Magdalena',
        'Klaus','Elia','Erik','Dominik','Manuel','Edmund','Jeremias','Kai','Harry','Wendelin','Ursula','Mathilde','Friedegunde','Eleonore',
        'Melissa','Emely','Ricarda','Charlotte','Dietlind','Konstanze','Jacob','Anton','Christoph','Albin','Dominik','Rudolf','Wolfram',
        'Engelbert','Isaak','Ansgar','Jacob','Anton','Christoph','Albin','Dominik','Rudolf','Wolfram','Engelbert','Isaak','Ansgar','Hildegard',
        'Elly','Carolin','Melina','Sophie','Lara','Dietlind','Siglinde','Edith','Anja','Justus','Luis','Nicola','Walter','Veit','Artur',
        'Michael','Holger','Florian','Thorwald','Brunhilde','Nadine','Verona','Carla','Catrin','Adele','Gertrudis','Ingeborg','Trude',
        'Anja','Klaus','Hildebrand','Ludwig','Eckhard','Florian','Torsten','Harri','Jannick','Benno','Tristan','Natascha','Merle',
        'Marlis','Thirza','Isabell','Margareta','Merit','Ida','Karla','Sonja','Adelmar','Luca','Alex','Nikolaus','Lennard','Johann',
        'Victor','Eckhardt','Roman','Uwe','Margrit','Carla','Michaela','Franziska','Carla','Nadia','Felicia','Karoline','Annina','Victoria',
        'Marcel','Siegmund','Philipp','Günther','Theophilus','Adalbrecht','Alois','Veit','Linus','Marvin','Maria','Rebekka','Rafaela','Siglind',
        'Emmeline','Sylvia','Kathrin','Gerda','Celine','Sieglinde','Elmo','Rudi','Leopold','Heiko','Lutz','Roman','Helge','Lennard','Fabian','Gerd',
        'Frieda','Waltraut','Lucia','Olivia','Judith','Elsha','Anja','Isolde','Roswitha','Martha','Gerhard','Valentin','Willi','Jonas','Armin',
        'Reinhard','Lars','Gerold','Hannes','Arthur','Inge','Rosa','Mareike','Eleonora','Anne','Madlen','Manuela','Josefine','Tanja','Irmelin',
        'Dominic','Kai','Emanuel','Dominik','Ralph','Erhart','Marian','Ansgar','Martin','Lothar','Elisabeth','Carmen','Jasmin','Veronika',
        'Margot','Hannelore','Dora','Johanna','Mona','Liane','Wolfram','Alois','Niko','Marcel','Leo','Fritz','Kaspar','Christoph','Konrad',
        'Maik','Gerlind','Julia','Juliane','Erna','Inge','Anny','Emilia','Leonie','Cecilie','Ute','Abia','Tilmann','Hugo','Adelar','Erhard',
        'Maximilian','Walther','Mark','Viktor','Kai','Waltraut','Bianka','Minna','Gabriela','Marlies','Meta','Kai','Gertrud','Auguste','Heidemarie',
        'Noah','Pascal','Per','Torben','Emmerich','Eckardt','Marvin','Caspar','Hanns','Rainer','Alicia','Maike','Grete','Marlies','Luzia',
        'Mia','Tina','Tatjana','Annelie','Denise','Helibert','Kaspar','Marc','Alfred','Manuel','Heinz','Timm','Max','Markus','Ludwig','Dietlind',
        'Finja','Theres','Regina','Inga','Alma','Gabriele','Antje','Samantha','Raphaela','Patrik','Ludwig','Volkhardt','Adelmar','Eckart','Timon',
        'Harry','Linus','Raphael','Edgar','Denise','Lea','Helmine','Helmine','Stella','Rafaela','Pia','Manuela','Doris','Heike','Luca','Tristan',
        'Axel','Karlheinz','Bert','Niko','Georg','Wulf','Björn','Adalbert','Annelie','Julia','Annegret','Annina','Fridegunde','Lydia','Angelika',
        'Charlotte','Melissa','Erika','Robert','Matthäus','Adelbert','Engelbert','Hildebrand','Eberhard','Wenzel','Alfred','Harri','Adalwin','Cecilia',
        'Brünhild','Gerlind','Ellen','Marlen','Hildegard','Wibke','Ute','Konstanze','Genoveva','Heinrich','Fabian','Luis','Arno','Jörg','Hubert',
        'Yannick','Marian','Arnold','Silvester','Emelie','Luna','Vanessa','Sybille','Wilhelmina','Friedegund','Gretel','Cecilia','Kim','Mathilde',
        'Louis','Koloman','Tilman','Timon','Christopher','Raimund','Jonathan','Stanislaus','Tilmann','Dietrich','Hanna','Sara','Helene','Kristin',
        'Leonore','Beate','Seraphina','Bernadette','Denise','Beate','Joshua','Richard','Bruno','Elia','Siegmund','Kuno','Christof','Frank',
        'Wenzel','Klaus','Agatha','Christel','Noemi','Samantha','Barbara','Esther','Lotte','Cordula','Marion','Siglinde','Jannik','Wolfram','Carsten',
        'Philipp','Marcel','Adalbrecht','Yannick','Ralf','Klemens','Vinzenz','Gerlind','Ruth','Monika','Selina','Waldtraud','Maike','Tamara','Kim',
        'Siglinde','Magdalena','Till','Joseph','Robin','Clemens','Udo','Otto','Viktor','Reinhard','Nico','Eckard','Kathrin','Bianca','Lilli','Marlies',
        'Beatrice','Yasmin','Jessica','Merit','Alwina','Teresa','Helge','Malte','Maximilian','Anton','Malte','Alwin','Abraham','Alfred','Mario','Elmo',
        'Magda','Kerstin','Sieglind','Rita','Cecilie','Bärbel','Maren','Bernadette','Meike','Alicia','Albert','Detlev','Kay','Burkhard','Reinhold','Sven',
        'Linus','Franz','Edgar','Daniel','Larissa','Hildegard','Frida','Elvira','Angelina','Adele','Rosa','Elke','Elena','Hertha','Horst','Alwin','Wilhelm',
        'Eberhard','Thorsten','Achim','Mathias','Christoph','Rüdiger','Meik','Natascha','Lara','Gunda','Irmela','Cecilia','Juliane','Marta','Theres','Gretel',
        'Sophie','Susanna','Beate','Heide','Kristina','Ilse','Karoline','Amelie','Stefanie','Sybille','Johanne','Florentina','Inge','Grete','Irene','Cäcilia','Elisa',
        'Johanna','Madlen','Nicola','Felicitas','Hildebrant','Laurenz','Wanja','Hinrich','Justus','Dominic','Willi','Achim','Kuno','Robert','Hannah','Katarina','Anika',
        'Amanda','Carolin','Olivia','Walpurgis','Stefanie','Noemi','Bianka','Emma','Klara','Lina','Larissa','Cornelia','Stephanie','Gabriele','Wiebke','Trude','Elisa',
        'Alois','Timm','Otto','Bastian','Harry','Benedict','Willi','Otto','Jannick','Stefan','Marike','Rahel','Valentina','Louise','Agatha','Juna','Victoria','Ann-Katrin',
        'Cilly','Silvia','Emmi','Isabel','Karla','Hannelore','Beatrix','Kathrin','Monika','Genoveva','Johanna','Helmina','Finn','Volker','Karlheinz','Kajetan','Bastian',
        'Ägid','Ludwig','Franz','Joseph','Thorsten','Beatrix','Agnes','Vera','Elena','Anita','Gertraud','Yvonne','Emilia','Gertrudis','Renate','Lennard','Heiner','Elias',
        'Maik','Wanja','Ägidius','Günter','Willy','Per','Aayden','Magdalene','Carolin','Corinna','Celine','Brunhild','Waltraut','Lucie','Käte','Cecilia','Paulina','Angela',
        'Cathrin','Isabella','Mirjam','Magda','Yasmin','Dietlind','Irina','Irmelin','Lucia','Clemens','Rudi','Lucas','Eckard','Benedikt','Kajetan','Valentin','Eckehard',
        'Oscar','Reiner','Emmi','Friedegund','Swenja','Anneli','Johanna','Martha','Edda','Paulina','Pia','Kai','Marion','Kristin','Luzia','Olga','Marie','Katarina','Kim',
        'Lara','Lena','Rose','Rüdiger','Germund','Helge','Thomas','Hildebrandt','Lars','Yannik','Kilian','Lucas','Ernst','Henny','Renate','Ruth','Janina','Walpurgis','Caroline',
        'Larissa','Hanne','Kathrin','Noemi','Kaleb','Erhardt','Helge','Carsten','Robert','Adam','Horst','Benedict','Reiner','Aaron','Sabina','Irmela','Swenja','Silke','Swenja',
        'Kai','Michaela','Rita','Sabrina','Heike','Oscar','Robin','Kaleb','Ernst','Ägidius','Wendelin','Wenzel','Nikolaus','Henry','Arne','Arnold','Manuel','Sandro','Hinrich',
        'Konstantin','Werner','Louis','Markus','Ralph','Christian','Katja','Elisabeth','Sigrid','Ann-Katrin','Rose','Barbara','Carla','Isabell','Felizia','Sabina','Melchior',
        'David','Ronald','Olaf','Burkhard','Detlef','Albert','Rainer','Clemens','Felix','Nadine','Rose','Franziska','Felicia','Felicitas','Hulda','Minna','Mara','Beatrix',
        'Janina','Magdalene','Gudrun','Elsa','Ann-Katrin','Anneli','Ingeborg','Hermine','Rita','Mia','Annegret','Teresa','Grete','Margareta','Patrizia','Manuela','Anny','Elisabeth',
        'Sabina','Caroline','Angelina','Kilian','Harry','Finn','Kevin','Marvin','Christof','Fritz','Eckhart','Reinhold','Kay','Lydia','Roswitha','Heidemarie','Edith','Swenja',
        'Stella','Walpurga','Ellen','Ramona','Cornelia','Helmut','Eckhard','Matthias','Dieter','Alexander','Lothar','Daniel','Jannick','Nicola','Gunther','Magdalene','Kai',
        'Elly','Karla','Eugenie','Larissa','Tanja','Lydia','Juliane','Luisa','Eckehard','Hermann','Raoul','Dieter','Yannik','Erik','Aaron','Erich','Gerold','Josua',
        'Adele','Florentine','Walburga','Felizitas','Käte','Anja','Ursula','Johanne','Gerlind','Julia','Mirjam','Emmi','Miriam','Karen','Silke','Noemi','Isabella',
        'Therese','Walpurga','Lore','Abraham','Günther','Sandro','Mike','Johann','Sven','Nick','Linus','Janik','Florian','Lucia','Natalie','Felizia','Emilia','Brunhilde',
        'Maja','Nicola','Dietlinde','Sabrina','Ida','Fritz','Johannes','Jonas','Gotthard','Niklas','Konstantin','Angelo','Rainer','Erhardt','Alexander','Katharina','Alwine',
        'Bertha','Sieglinde','Heike','Michelle','Michelle','Anja','Felicitas','Luzie','Katharina','Alwine','Bertha','Sieglinde','Heike','Michelle','Michelle','Anja',
        'Felicitas','Luzie','Finja','Eleonora','Regina','Inge','Kunigunde','Emelie','Luise','Nadin','Katarina','Larissa','Wolfram','Finn','Burkhardt','Tristan',
        'Georg','Uwe','Woldemar','Josua','Valentin','Jeremias','Claudia','Katrin','Elisa','Lisa','Juna','Sigrid','Thekla','Waltraut','Tina','Amanda','Hildebrand',
        'Walter','Alfons','Manfred','Einhard','Sandro','Chris','Kim','Erhardt','Tim','Janina','Cäcilia','Erdmute','Tamara','Katrin','Hanna','Marta','Gretel','Henny',
        'Tamara','Luca','Heiner','Erwin','Marko','Harri','Patrick','Silvester','Lars','Adelger','Bernd','Paula','Irmgard','Selina','Gerda','Eleonore','Beatrice',
        'Valerie','Sieglind','Lore','Franziska');
        
    user_last_name_array array_n := array_n('Stockhausen','Köhler','Hönigmann','Schlag','Hergenröther','Hansch','Lichtenstein','Baum','Bärwald','Voit',
        'Hoffmann','Ratzenberger','Furtwängler','Weizenbaum','Sperling','Feig','Bierkamp','Schulberg','Hecher','Ehrenbaum','Schauerte','Strassmann','Staebler','Auerswald',
        'Schulte','Eichel','Wirth','Schieffer','Hegeler','Derfflinger','Semmelrogge','Ferber','Landauer','Germar','Fechter','Waldstein','Scheuermann','Hauswald','Feit',
        'Schmid','Kruspe','Much','Littauer','Waldow','Scheuermann','Haugwitz','Seyfried','Mannheim','Gruber','Rosenstock','Spiegel','Traub','Pichler','Scheerbart','Dinter',
        'Felder','Höger','Wahle','Koeppen','Wahrmann','Diemer','Wiedermann','Creuzburg','Habicht','Eulenburg','Windischmann','Holzer','Mannheim','Scharf','Schubert','Teller',
        'Goldfarb','Tausche','Kresge','Salzer','Uiberreither','Abs','Amann','Hildebrandt','Stoiber','Teller','Goldfarb','Tausche','Kresge','Salzer','Uiberreither','Abs','Amann',
        'Hildebrandt','Stoiber','Kirchner','Grassl','Huppert','Niemeyer','Holthusen','Eisen','Röhr','Vogelweide','Bussler','Goldhaber','Schwortz','Mangold','Ochsner','Häring',
        'Reder','Haushofer','Rosenblatt','Bopp','Gerhardt','Mencken','Weingand','Seidl','Mayer','Mayenburg','Krukenberg','Diekwisch','Stern','Keyserling','Mangels','Goldfarb','Kirschenbaum',
        'Proch','Degener','Dietrich','Ungar','Kraus','Blumberg','Kohlmann','Lorber','Masur','Weiskopf','Dahlke','Hersh','Rowohlt','Schellscheidt','Tannen','Blücher','Meidner','Vogelweide',
        'Goldfeld','Kühne','Mozart','Wolf','Wichterle','Hasenclever','Rösler','Heineken','Lemberger','Haberlin','Oberlander','Eisenstadt','Groth','Heider','Aach','Hertzberg','Lichtenstein',
        'Eisenmann','Heck','Bohlen','Rothman','Mangels','Ritschel','Winkelhock','Gottschalk','Heffelfinger','Ritter','Gottschall','Gutenberg','Rühl','Gerstmann','Spies','Essen','Kiesel',
        'Hoffmeister','Herz','Krampitz','Hagedorn','Mengele','Böttger','Schildenfeld','Maier','Fein','Schwartzmann','Berninger','Fersen','Eisenberger','Uiberreither','Kohnstamm','Wessely',
        'Enzensberger','Grebel','Frenz','Kronthaler','Toman','Ehman','Albiker','Kiesel','Bachmann','Fürstenberg','Platz','Werich','Ehrhardt','Lutz','Grosskopf','Reimann','Oberlander','Heidenreich',
        'Fischinger','Klemme','Hagemeister','Lindenbaum','Baumstein','Ungers','Hengstler','Eichhorn','Redler','Mangold','Binger','Steinheil','Nimitz','Klinger','Erdmann','Kretschmer','Braunstein',
        'Steinhauer','Holdermann','Schwarzenegger','Edelstein','Honigman','Tetzlaff','Pilz','Göring','Hetz','Ehrenberg','Speidel','Rohrbach','Preiszner','Moldenhauer','Himmelfarb','Schottel',
        'Gessner','Teicher','Bürger','Myrthenbaum','Scheu','Gering','Kleiber','Schürer','Mayer','Wentz','Breuer','Steiner','Saft','Berninger','Lindner','Kallenbach','Köler','Maisel','Heydrich',
        'Hardt','Schwarzenbach','Mergenthaler','Grundmann','Hartl','Mittermaier','Lindauer','Fresenius','Schuhbeck','Kieffer','Blumenfeld','Obst','Backer','Goldberg','Schmetterling','Spindler',
        'Froese','Visscher','Buhler','Handke','Steinhauer','Horkheimer','Hannawald','Seyler','Reichenbach','Blumenthal','Weller','Liebermann','Schröpfer','Much','Reichmann','Abicht',
        'Kummer','Rahner','Küchler','Viermetz','Weindorf','Von','Breslauer','Jahnke','Kratochwil','Henlein','Wexler','Dietrich','Rothman','Mayer','Häring','Posse','Lemann','Köppen','Stamm',
        'Wendland','Gross','Fröhlich','Käutner','Hackl','Fellner','Beckermann','Sack','Katzenbach','Hirsch','Feinberg','Fincke','Stromberg','Achleitner','Haber','Hilscher','Woerfel','Holighaus',
        'Hasselvander','Bahnsen','Fein','Visscher','Abetz','Fersen','Priesner','Haering','Kaiser','Neuheuser','Aach','Riederer','Schneiderman','Leiner','Dassler','Schöner','Schierokauer','Behrmann',
        'Wenzel','Fähnrich','Heck','Baum','Frosch','Schulz','Bolender','Schechter','Lowenstam','Daluege','Frenz','Blum','Klaproth','Stemmler','Härig','Kuttner','Hagelstein','Balmer','Starck','Blankenburg',
        'Röhr','Obst','Kass','Holderman','Baade','Steinbauer','Tischler','Lehning','Unger','Hantzsch','Henzler','Mitter','Naumann','Kober','Ungers','Fehr','Schildkraut','Wepper','Weiner','Basinger',
        'Kindl','Spies','May','Mann','Schwefel','Leitner','Hassler','Simon','Streicher','Rutter','Raedler','Kehrer','Hönigswald','Blum','Behrends','Berlepsch','Bauman','Madelung','Outman','Binder',
        'Kühne','Schlitz','Flesch','Rösler','Ehrmann','Wirths','Rauschenberg','May','Reitter','Palitzsch','Glasser','Höller','Ferber','Klein','Krampitz','Bernauer','Herder','Wirths','Staudenmaier',
        'Wachsmuth','Diederich','Diekwisch','Alterman','Kesselring','Weider','Lampadius','Lindwurm','Destinn','Streckenbach','Holweck','Hirtreiter','Matthes','Buxbaum','Grünspan','Koehler','Franck',
        'Masur','Rauscher','Fellgiebel','Babo','Deutscher','Paasche','Denzel','Dümmler','Morgentaler','Witting','Kass','Reinhart','Daschner','Behrmann','Schierokauer','Balmer','Wichterle','Quaschny',
        'Göbel','Schutte','Schaper','Hönigsberg','Schmeichel','Blecher','Bloch','Grünberg','Kupferblum','Höfle','Korngold','Wissmann','Fischart','Reichart','Sack','Wissmann','Börner','Böckler','Seyfried',
        'Feyerabend','Lehning','Lasker','Heydrich','Schaber','Schieffer','Hönigmann','Gilger','Alt','Grohl','Hoenigberg','Eisenberg','Homann','Reger','Holtz','Schmetterling','Peucker','Teller','Werthner','Bartsch',
        'Mann','Bäcker','Schurz','Gehring','Schild','Hagedorn','Grabner','Dinter','Katzmann','Thorn','Habicht','Corcilius','Berchtold','Weinmann','Diemer','Preiszner','Geiger','Hessel','Weitzmann','Peukert','Sachs',
        'Tanneberger','Lutz','Hackenholt','Vom','Taussig','Lay','Peters','Seck','Steinberg','Heidrich','Reuter','Goldreich','Franke','Buchtel','Wolfsohn','Horstmann',
        'Hutto','Dümmler','Alterman','Mandelbaum','Hofbauer','Pöge','Katterfeld','Kellner','Eichinger','Hess','Glasser','Krahl','Prager','Bartz','Auch','Teicher',
        'Bamberger','Gerstenberg','Heiner','Hölderlin','Schirmer','Sauerbruch','Klopstock','Kiesling','Göbel','Kretschmer','Hämmerli','Lowenstam','Wernicke','Madelung','Storch',
        'Haselberger','Quattlebaum','Grendel','Kiesinger','Veil','Krauser','Boehm','Kresinger','Buchman','Buxbaum','Selig','Brickner','Stassen','Weinstock','Dassler','Kremers',
        'Goldblum','Preisner','Tanzer','Schmuck','Stricker','Mayenburg','Hauke','Borchers','Schünemann','Unger','Kolb','Gerstner','Silberbauer','Schichau','Geller','Reichenbach',
        'Bartels','Drescher','Umlauf','Bierbaum','Spielmann','Handmann','Behm','Schürmann','Steinhäusser','Kirsch','Pankau','Wiedenfeld','Scheuermann','Danneberg','Dehnert',
        'Ehlers','Schwertfeger','Kasper','Lissauer','Wald','Finkel','Boeckmann','Nesselrode','Armbruster','Goldwasser','Blumenberg','Mittag','Heydrich','Funke','Niedermayer','Nothnagel',
        'Staffel','Spitz','Weinstein','Büchel','Wechsler','Wächtler','Bergler','Weintraub','Von','Windischmann','Hacke','Panzinger','Pölzl','Schönfinkel','Meyr','Carstens','Ribbentrop',
        'Tischbein','Goldberger','Sauerland','Bastian','Bopp','Bachmayer','Wessely','Hanneman','Grünbaum','Doerr','Schwerin','Fischler','Fröhlich','Eich','Ochsner','Ungerer','Hinrichs',
        'Noffke','Buhler','Bodmer','Thimig','Altmann','Lindemann','Hauke','Uiberreither','Vogel','Braun','Aschenbrener','Breslau','Beckmann','Mummert','Lohmüller','Wittich','Reichenbach','Bain',
        'Gutheil','Aschenbrener','Bechtel','Wegscheider','Blum','Wendlinger','Hammerl','Schoeler','Holweck','Beer','Werkner','Teschner','Metzinger','Glöckner','Rheingold','Kuchler',
        'Ducke','Schweinitz','Scharwenka','Deutsch','Steitz','Metzger','Erlach','Küchler','Wegmann','Feuchtwanger','Gehrig','Göring','Nitzsch','Schulze','Bauer','Seiler','Finkel',
        'Gebauer','Steinberger','Deichgräber','Beitz','Breslauer','Posse','Semmelrogge','Strittmatter','Herrlein','Baade','Nussbaum','Schreck','Prochnow','Mohnhaupt','Grendel','Hölder',
        'Luxenberg','Heydrich','Eberl','Freudenberger','Dörflinger','Heiden','Kändler','Teller','Pölzl','Götz','Adelman','Abetz','Clauberg','Strasburger','Schurz','Tannen','Krämer',
        'Rohrmann','Schottenstein','Preiss','Seyfried','Dassler','Kranefuss','Mauss','Waldstein','Lotz','Brahms','Henze','Wendland','Steinsaltz','Gerster','Löw','Mohnhaupt',
        'Moritz','Seidel','Wickler','Metzger','Schmuck','Kirchwey','Fähnrich','Heldt','Häring','Quattlebaum','Ettlinger','Francke','Eichinger','Niephaus','Blumentritt',
        'Rimensberger','Ehrenberg','Preis','Goldblum','Löw','Engels','Müntefering','Strittmatter','Klempner','Reeder','Hackl','Hertrich','Schwarzmann','Lasker','Heilbronner',
        'Kupferblum','Traube','Neuhaus','Klügmann','Fischinger','Walker','Tischendorf','Gellner','Ehlers','Tangemann','Rechcigl','Honigsberg','Gehrke','Kipping','Niemeyer',
        'Seyler','Redlich','Tillich','Quaschny','Tannen','Goldberger','Scherrer','Landsberg','Blaustein','Heider','Germar','Rickenbacker','Ehlers','Klemperer',
        'Schneller','Wernz','Helmke','Umlauf','Welser','Jürgens','Engel','Kolb','Walch','Neuner','Mucke','Trauth','Horkheimer','Fabricius','Tanneberger','Tauber',
        'Winkler','Böckler','Rutter','Untermann','Brunke','Von','Hebrang','Ulmer','Deutsch','Steppuhn','Spörl','Dreyfus','Schmidt','Weinbacher','Kranz','Friedel',
        'Hochberg','Schreber','Lehner','Molitor','Neugebauer','Westheimer','Hoehmann','Eich','Winkelhock','Lettmann','Stoltenberg','Arendt','Windischmann','Riemenschneider','Wolfsohn',
        'Herzog','Dillinger','Stöcker','Babo','Schachner','Weiskopf','Wall','Hautzig','Roth','Brandeis','Weidemann','Sternberger','Bartram','Furrer','Biel','Meindl',
        'Wickler','Mittermeier','Lowenstam','Conzelmann','Koegel','Steitz','Seger','Fried','Rehder','Backer','Lehmann','Fischinger','Stocker','Handmann','Bacharach','Klemperer',
        'Rosenblatt','Schwerin','Mahler','Uebelhoer','König','Weizenbaum','Waldow','Fromm','Kittel','Schinkel','Fink','Kretschmer','Kisling','Uebelhoer',
        'König','Weizenbaum','Waldow','Fromm','Kittel','Schinkel','Fink','Kretschmer','Kisling','Hegewald','Hector','Heisig','Wöhler','Rechcigl',
        'Kohnstamm','Friedl','Eichenwald','Rehder','Brausewetter','Plessner','Von','Danneberg','Straube','Preis','Hellmuth','Lattke','Gebauer','Ganzfried',
        'Erlach','Dedekind','Pfennig','Ehlers','Klemm','Poland','Lemann','Von','Holderbaum','Francke','Weizmann','Schaus','Uiberreither','Semmler',
        'Hertzog','Gilger','Beckers','Meyer','Sommerfeld','Jäger','Keilberth','Franz','Reichart','Thomas','Rosenblum','Raupach','Eichhorn','Holderbaum',
        'Pöpel','Baum','Lange','Germann','Schechter','Wentzel','Seckbach','Breytenbach','Gesner','Preiszner','Delbrück','Adelman','Ehrenstein','Goldstein',
        'Grasshoff','Palotás','Niephaus','Fries','Stemmler','Glehn','Cornfeld','Emmerich','Kirsch', 'Wickler', 'Auspitz', 'Steyer', 'Bernbaum', 'Wentz');
        
        first_name varchar(100 BYTE);
        last_name varchar(100 BYTE);
        first_user_id integer;
        user_id integer;
        login_name varchar(100 BYTE);
        dealer_number nvarchar2(10 CHAR);
        dealer_idx integer;
        dealer_id number(38,0);
        salutation_type char(1 BYTE);
        user_role_code varchar2(30 BYTE);
        agreement_id number(38,0);
        user_email varchar2(100 BYTE);
        user_role_definition_id number(38, 0);
        salesman_status char(1 BYTE);
        salesman_type char(1 BYTE);
        salesman_group_def_id number(38,0);

        type array_dealers is varray(5) of nvarchar2(10 CHAR);
        a_dealers array_dealers := array_dealers('34029', '37711', '40295', '45250', '48224');

        /** Primary keys that will be incremented after the insersion of each user. **/
        salesman_id_idx number(38,0);
        user_role_id_idx number(38,0);
        salesman_group_id_idx number(38,0);
        user_agreement_id_idx number(38,0);

        debug_mode integer;

begin

    debug_mode := 0;

    dealer_idx := 1;
    first_user_id := 98000;
    salutation_type := 'M';
    user_role_code := 'P2062R300';
    agreement_id := 19;
    salesman_status := 'S';
    salesman_type := 'R';
    salesman_group_def_id := 520014;

    salesman_id_idx := 0;
    user_role_id_idx := 1100;
    salesman_group_id_idx := 206;
    user_agreement_id_idx := 500;

    begin
      select USER_ROLE_DEF_ID into user_role_definition_id from LSY_USER_ROLE_DEF where USER_ROLE_CODE = 'P2062R300';
    exception
          when NO_DATA_FOUND then
        user_role_definition_id := NULL;
    end;

    for i in 1..user_first_name_array.count() loop

        user_id := i + first_user_id;

        if debug_mode = 1 then
            DBMS_OUTPUT.PUT_LINE('Inserting user:');
            DBMS_OUTPUT.PUT_LINE(user_id);
        end if;

        salesman_id_idx := user_id;

        first_name := user_first_name_array(i);
        last_name := user_last_name_array(i);
        login_name := concat(first_name, last_name);
        login_name := lower(login_name);

        if debug_mode = 1 then
            DBMS_OUTPUT.PUT_LINE('login name:');
            DBMS_OUTPUT.PUT_LINE(login_name);
        end if;

        dealer_number := a_dealers(dealer_idx);
        dealer_idx := dealer_idx +1;

        if dealer_idx > a_dealers.count then
            dealer_idx :=1;
        end if;

        if dealer_number = '34029' then
            select DEALER_ID into dealer_id from DSY_DEALER where DEALER_NUMBER = '34029';
        elsif dealer_number = '37711' then
            select DEALER_ID into dealer_id from DSY_DEALER where DEALER_NUMBER = '37711';
        elsif dealer_number = '40295' then
            select DEALER_ID into dealer_id from DSY_DEALER where DEALER_NUMBER = '40295';
        elsif dealer_number = '45250' then
            select DEALER_ID into dealer_id from DSY_DEALER where DEALER_NUMBER = '45250';
        elsif dealer_number = '48224' then
            select DEALER_ID into dealer_id from DSY_DEALER where DEALER_NUMBER = '48224';
        end if;

        insert into TSY_USER(PORTAL_USER_ID, USER_SESSION_ID, LOGIN_NAME,
                            FIRST_NAME, LAST_NAME, SALUTATION_TYPE,
                            DEALER_NUMBER, REGION_CODES, DISTRICT_CODES,
                            CREATE_DATE, CREATE_USER_ID, CHANGE_DATE,
                            CHANGE_USER_ID, SALESMAN_NUMBER, ACTIVE)
        values(user_id, user_id, login_name,
               first_name, last_name, salutation_type,
               dealer_number, null, null,
               CURRENT_TIMESTAMP, null, null,
               null, salesman_id_idx, 1);

      insert into TSY_USER_ROLE(USER_ROLE_ID, PORTAL_USER_ID, USER_ROLE_CODE,
                                CREATE_DATE, CREATE_USER_ID, CHANGE_DATE,
                                CHANGE_USER_ID)
      values(user_role_id_idx, user_id, user_role_code,
                CURRENT_TIMESTAMP, null, null,
                null);

      user_email := concat(trim(first_name), trim(last_name));
      user_email := concat(user_email, '@test.test');

      insert into DSY_USER(USER_ID, PORTAL_USER_ID, LOGIN_NAME,
                        FIRST_NAME, LAST_NAME, CREATE_DATE,
                        CREATE_USER_ID, CHANGE_DATE, CHANGE_USER_ID,
                        SC_EMAIL, COMMUNITY_PORTAL_USER_IDENT, SALUTATION_TYPE,
                        DA_EMAIL, DEALER_NUMBER, STATE,
                        STATE_CHANGED_AT)
        values(user_id, user_id, login_name,
                first_name, last_name, CURRENT_TIMESTAMP,
                null, null, null,
                user_email, null, salutation_type,
                user_email, dealer_number, 'A',
                Sysdate);

        insert into DSY_USER_ROLE(USER_ROLE_ID, USER_ID, USER_ROLE_DEF_ID,
                                CREATE_DATE, CREATE_USER_ID, CHANGE_DATE,
                                CHANGE_USER_ID)
        values(user_role_id_idx, user_id, user_role_definition_id,
                CURRENT_TIMESTAMP, null, null,
                null);

       insert into DSC_USER_AGREEMENT(USER_AGREEMENT_ID, USER_ID, AGREEMENT_ID,
                                        AGREEMENT_DATE, CREATE_DATE, CREATE_USER_ID,
                                        CHANGE_DATE, CHANGE_USER_ID)
        values(user_agreement_id_idx, user_id, agreement_id,
                Sysdate, CURRENT_TIMESTAMP, null,
                null, null);

       insert into DSY_SALESMAN(SALESMAN_ID, DEALER_ID, SEAT_NUMBER,
                                SEAT_BANK_NUMBER, CREATE_DATE, CREATE_USER_ID,
                                CHANGE_DATE, CHANGE_USER_ID, SALESMAN_TYPE,
                                SALESMAN_STATUS)
        values(salesman_id_idx, dealer_id, null,
            null, CURRENT_TIMESTAMP, null,
            null, null, salesman_type,
            salesman_status);
            
        insert into DSC_SALESMAN_GROUP(SALESMAN_GROUP_ID, SALESMAN_GROUP_DEF_ID, SALESMAN_ID,
                                        CREATE_DATE, CREATE_USER_ID, CHANGE_DATE,
                                        CHANGE_USER_ID)
        values(salesman_group_id_idx, salesman_group_def_id, salesman_id_idx,
                Sysdate, null, null,
                null);   
                
        salesman_group_id_idx := salesman_group_id_idx +1;     
        user_role_id_idx := user_role_id_idx +1;
        user_agreement_id_idx := user_agreement_id_idx +1;
  
    end loop;    
    commit;
end;