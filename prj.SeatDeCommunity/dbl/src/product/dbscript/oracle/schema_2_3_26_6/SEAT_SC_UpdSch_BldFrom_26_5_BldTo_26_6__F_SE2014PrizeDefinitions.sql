/*
  New prize categories and prizes

  (c) 2014 Baader Computer, Jiri Pergl
*/



/* Category 1 */

insert into DSC_LOTTERY_PRIZE_CATEGORY (
  LOTTERY_PRIZE_CATEGORY_ID,
  LOTTERY_ID,
  PRIZE_CATEGORY_NAME,
  PRIZE_CATEGORY_CODE,
  PRIZE_TOTAL_COUNT,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  PRIZE_CATEGORY_NUMBER,
  SORT_ORDER
)
values (
  2001,
  2,
  'Kategorie 1',
  'SE2014_SML_1',
  2000,
  10,
  1,
  1,
  1
);

insert into DSC_LOTTERY_PRIZE (
  LOTTERY_PRIZE_ID,
  LOTTERY_PRIZE_CATEGORY_ID,
  PRIZE_NAME,
  PRIZE_CODE,
  PRIZE_TYPE,
  PRIZE_COUNT,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  SORT_ORDER
)
values (
  200101,
  2001,
  'Freispiele',
  'SE2014_SML_1_01',
  'O',
  null,
  10,
  1,
  1
);

/* Category 2 */
insert into DSC_LOTTERY_PRIZE_CATEGORY (
  LOTTERY_PRIZE_CATEGORY_ID,
  LOTTERY_ID,
  PRIZE_CATEGORY_NAME,
  PRIZE_CATEGORY_CODE,
  PRIZE_TOTAL_COUNT,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  PRIZE_CATEGORY_NUMBER,
  SORT_ORDER
)
values (
  2002,
  2,
  'Kategorie 2',
  'SE2014_SML_2',
  300,
  1,
  1,
  1,
  2
);

insert into DSC_LOTTERY_PRIZE (
  LOTTERY_PRIZE_ID,
  LOTTERY_PRIZE_CATEGORY_ID,
  PRIZE_NAME,
  PRIZE_CODE,
  PRIZE_TYPE,
  PRIZE_COUNT,
  PRIZE_DESCRIPTION,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  SORT_ORDER
)
values (
  200201,
  2002,
  'Modell Mii',
  'SE2014_SML_2_01',
  'O',
  100,
  'SEAT Modellautos, Original- und detailgetreue Nachbildungen der Modelle Alhambra, Leon und Mii im Maßstab 1:43. Sammler-Edition in einer hochwertigen Ausführung aus Metall und Kunststoff. Einzeln verpackt in Klarsichtboxen.',
  1,
  1,
  1
);


insert into DSC_LOTTERY_PRIZE (
  LOTTERY_PRIZE_ID,
  LOTTERY_PRIZE_CATEGORY_ID,
  PRIZE_NAME,
  PRIZE_CODE,
  PRIZE_TYPE,
  PRIZE_COUNT,
  PRIZE_DESCRIPTION,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  SORT_ORDER
)
values (
  200202,
  2002,
  'Modell Alhambra',
  'SE2014_SML_2_02',
  'O',
  100,
  'SEAT Modellautos, Original- und detailgetreue Nachbildungen der Modelle Alhambra, Leon und Mii im Maßstab 1:43. Sammler-Edition in einer hochwertigen Ausführung aus Metall und Kunststoff. Einzeln verpackt in Klarsichtboxen.',
  1,
  1,
  2
);

insert into DSC_LOTTERY_PRIZE (
  LOTTERY_PRIZE_ID,
  LOTTERY_PRIZE_CATEGORY_ID,
  PRIZE_NAME,
  PRIZE_CODE,
  PRIZE_TYPE,
  PRIZE_COUNT,
  PRIZE_DESCRIPTION,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  SORT_ORDER
)
values (
  200203,
  2002,
  'Modell Leon',
  'SE2014_SML_2_03',
  'O',
  100,
  'SEAT Modellautos, Original- und detailgetreue Nachbildungen der Modelle Alhambra, Leon und Mii im Maßstab 1:43. Sammler-Edition in einer hochwertigen Ausführung aus Metall und Kunststoff. Einzeln verpackt in Klarsichtboxen.',
  1,
  1,
  3
);


insert into DSC_LOTTERY_PRIZE (
  LOTTERY_PRIZE_ID,
  LOTTERY_PRIZE_CATEGORY_ID,
  PRIZE_NAME,
  PRIZE_CODE,
  PRIZE_TYPE,
  PRIZE_COUNT,
  PRIZE_DESCRIPTION,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  SORT_ORDER
)
values (
  200204,
  2002,
  'Refuse',
  'SE2014_SML_2_REFUSE',
  'O',
  null,
  null,
  1,
  0,
  4
);

/* Category 3 */
insert into DSC_LOTTERY_PRIZE_CATEGORY (
  LOTTERY_PRIZE_CATEGORY_ID,
  LOTTERY_ID,
  PRIZE_CATEGORY_NAME,
  PRIZE_CATEGORY_CODE,
  PRIZE_TOTAL_COUNT,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  PRIZE_CATEGORY_NUMBER,
  SORT_ORDER
)
values (
  2003,
  2,
  'Kategorie 3',
  'SE2014_SML_3',
  79,
  1,
  1,
  1,
  3
);

insert into DSC_LOTTERY_PRIZE (
  LOTTERY_PRIZE_ID,
  LOTTERY_PRIZE_CATEGORY_ID,
  PRIZE_NAME,
  PRIZE_CODE,
  PRIZE_TYPE,
  PRIZE_COUNT,
  PRIZE_DESCRIPTION,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  SORT_ORDER
)
values (
  200301,
  2003,
  'Music Bob',
  'SE2014_SML_3_01',
  'O',
  59,
  'Jetzt wird’s laut! Mit dem exklusiven Sound Bob im SEAT Verkäufer Club Look hören Sie Ihre Musik wann und wo Sie wollen. Der Clou: Mit Bluetooth-Verbindung sparen Sie sich sogar den Kabelsalat.',
  1,
  1,
  1
);

insert into DSC_LOTTERY_PRIZE (
  LOTTERY_PRIZE_ID,
  LOTTERY_PRIZE_CATEGORY_ID,
  PRIZE_NAME,
  PRIZE_CODE,
  PRIZE_TYPE,
  PRIZE_COUNT,
  PRIZE_DESCRIPTION,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  SORT_ORDER
)
values (
  200302,
  2003,
  'SEAT Weste Herren',
  'SE2014_SML_3_02',
  'T',
  13,
  'Für unsere Top-Verkäufer ist die exklusive Weste von Urban Classic „Hooded  Bubble“, in Daunenoptik und mit Reißverschlusstaschen. Diese Weste können Sie nicht kaufen, sondern nur an der Slot Machine gewinnen. Außen 100% Nylon, 100% Polyester im Innenteil, verfügbare Größen S-XXL.',
  1,
  1,
  2
);

insert into DSC_LOTTERY_PRIZE (
  LOTTERY_PRIZE_ID,
  LOTTERY_PRIZE_CATEGORY_ID,
  PRIZE_NAME,
  PRIZE_CODE,
  PRIZE_TYPE,
  PRIZE_COUNT,
  PRIZE_DESCRIPTION,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  SORT_ORDER
)
values (
  200303,
  2003,
  'SEAT Weste Damen',
  'SE2014_SML_3_03',
  'T',
  7,
  'Für unsere Top-Verkäuferinnen ist die exklusive Weste von Urban Classic „Ladies Shiny Hooded“. Diese Weste können Sie nicht kaufen, sondern nur an der Slot Machine gewinnen. Außen 100% Nylon und 100% Polyester im Innenteil, verfügbare Größen XS-XL.',
  1,
  1,
  3
);

insert into DSC_LOTTERY_PRIZE (
  LOTTERY_PRIZE_ID,
  LOTTERY_PRIZE_CATEGORY_ID,
  PRIZE_NAME,
  PRIZE_CODE,
  PRIZE_TYPE,
  PRIZE_COUNT,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  SORT_ORDER
)
values (
  200304,
  2003,
  'Refuse',
  'SE2014_SML_3_REFUSE',
  'O',
  null,
  1,
  0,
  4
);

/* Category 4 */
insert into DSC_LOTTERY_PRIZE_CATEGORY (
  LOTTERY_PRIZE_CATEGORY_ID,
  LOTTERY_ID,
  PRIZE_CATEGORY_NAME,
  PRIZE_CATEGORY_CODE,
  PRIZE_TOTAL_COUNT,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  PRIZE_CATEGORY_NUMBER,
  SORT_ORDER
)

values (
  2004,
  2,
  'Kategorie 4',
  'SE2014_SML_4',
  140,
  1,
  1,
  1,
  4
);

insert into DSC_LOTTERY_PRIZE (
  LOTTERY_PRIZE_ID,
  LOTTERY_PRIZE_CATEGORY_ID,
  PRIZE_NAME,
  PRIZE_CODE,
  PRIZE_TYPE,
  PRIZE_COUNT,
  PRIZE_DESCRIPTION,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  SORT_ORDER
)
values (
  200401,
  2004,
  'Einkaufsgutschein 25€',
  'SE2014_SML_4_01',
  'O',
  140,
  'Gewinnen Sie eine Ticket Shopping Card, die mit einem Guthaben in Höhe von 25€ aufgeladen ist. Die Karte kann deutschlandweit bei über 30 Premiumpartnern wie Media Markt, Douglas oder Karstadt direkt verwendet oder auch online bei Amazon oder Zalando eingesetzt werden.',
  1,
  1,
  1
);

insert into DSC_LOTTERY_PRIZE (
  LOTTERY_PRIZE_ID,
  LOTTERY_PRIZE_CATEGORY_ID,
  PRIZE_NAME,
  PRIZE_CODE,
  PRIZE_TYPE,
  PRIZE_COUNT,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  SORT_ORDER
)
values (
  200402,
  2004,
  'Refuse',
  'SE2014_SML_4_REFUSE',
  'O',
  null,
  1,
  0,
  2
);

/* Category 5 */
insert into DSC_LOTTERY_PRIZE_CATEGORY (
  LOTTERY_PRIZE_CATEGORY_ID,
  LOTTERY_ID,
  PRIZE_CATEGORY_NAME,
  PRIZE_CATEGORY_CODE,
  PRIZE_TOTAL_COUNT,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  PRIZE_CATEGORY_NUMBER,
  SORT_ORDER
)

values (
  2005,
  2,
  'Kategorie 5',
  'SE2014_SML_5',
  120,
  1,
  1,
  2,
  1
);

insert into DSC_LOTTERY_PRIZE (
  LOTTERY_PRIZE_ID,
  LOTTERY_PRIZE_CATEGORY_ID,
  PRIZE_NAME,
  PRIZE_CODE,
  PRIZE_TYPE,
  PRIZE_COUNT,
  PRIZE_DESCRIPTION,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  SORT_ORDER
)
values (
  200501,
  2005,
  'Einkaufsgutschein 50€',
  'SE2014_SML_5_01',
  'O',
  120,
  'Gewinnen Sie eine Ticket Shopping Card, die mit einem Guthaben in Höhe von 50€ aufgeladen ist. Die Karte kann deutschlandweit bei über 30 Premiumpartnern wie Media Markt, Douglas oder Karstadt direkt verwendet oder auch online bei Amazon oder Zalando eingesetzt werden.',
  1,
  1,
  1
);

insert into DSC_LOTTERY_PRIZE (
  LOTTERY_PRIZE_ID,
  LOTTERY_PRIZE_CATEGORY_ID,
  PRIZE_NAME,
  PRIZE_CODE,
  PRIZE_TYPE,
  PRIZE_COUNT,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  SORT_ORDER
)
values (
  200502,
  2005,
  'Refuse',
  'SE2014_SML_5_REFUSE',
  'O',
  null,
  1,
  0,
  2
);

/* Category 6 */
insert into DSC_LOTTERY_PRIZE_CATEGORY (
  LOTTERY_PRIZE_CATEGORY_ID,
  LOTTERY_ID,
  PRIZE_CATEGORY_NAME,
  PRIZE_CATEGORY_CODE,
  PRIZE_TOTAL_COUNT,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  PRIZE_CATEGORY_NUMBER,
  SORT_ORDER
)

values (
  2006,
  2,
  'Kategorie 6',
  'SE2014_SML_6',
  100,
  1,
  1,
  2,
  2
);

insert into DSC_LOTTERY_PRIZE (
  LOTTERY_PRIZE_ID,
  LOTTERY_PRIZE_CATEGORY_ID,
  PRIZE_NAME,
  PRIZE_CODE,
  PRIZE_TYPE,
  PRIZE_COUNT,
  PRIZE_DESCRIPTION,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  SORT_ORDER
)
values (
  200601,
  2006,
  'Einkaufsgutschein 100€',
  'SE2014_SML_6_01',
  'O',
  100,
  'Gewinnen Sie eine Ticket Shopping Card, die mit einem Guthaben in Höhe von 100€ aufgeladen ist. Die Karte kann deutschlandweit bei über 30 Premiumpartnern wie Media Markt, Douglas oder Karstadt direkt verwendet oder auch online bei Amazon oder Zalando eingesetzt werden.',
  1,
  1,
  1
);

insert into DSC_LOTTERY_PRIZE (
  LOTTERY_PRIZE_ID,
  LOTTERY_PRIZE_CATEGORY_ID,
  PRIZE_NAME,
  PRIZE_CODE,
  PRIZE_TYPE,
  PRIZE_COUNT,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  SORT_ORDER
)
values (
  200602,
  2006,
  'Refuse',
  'SE2014_SML_6_REFUSE',
  'O',
  null,
  1,
  0,
  2
);

/* Category 7 */ 
insert into DSC_LOTTERY_PRIZE_CATEGORY (
  LOTTERY_PRIZE_CATEGORY_ID,
  LOTTERY_ID,
  PRIZE_CATEGORY_NAME,
  PRIZE_CATEGORY_CODE,
  PRIZE_TOTAL_COUNT,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  PRIZE_CATEGORY_NUMBER,
  SORT_ORDER
)

values (
  2007,
  2,
  'Kategorie 7',
  'SE2014_SML_7',
  100,
  1,
  1,
  2,
  3
);


insert into DSC_LOTTERY_PRIZE (
  LOTTERY_PRIZE_ID,
  LOTTERY_PRIZE_CATEGORY_ID,
  PRIZE_NAME,
  PRIZE_CODE,
  PRIZE_TYPE,
  PRIZE_COUNT,
  PRIZE_DESCRIPTION,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  SORT_ORDER
)
values (
  200701,
  2007,
  'Einkaufsgutschein 250€',
  'SE2014_SML_7_01',
  'O',
  100,
  'Gewinnen Sie eine Ticket Shopping Card, die mit einem Guthaben in Höhe von 250€ aufgeladen ist. Die Karte kann deutschlandweit bei über 30 Premiumpartnern wie Media Markt, Douglas oder Karstadt direkt verwendet oder auch online bei Amazon oder Zalando eingesetzt werden.',
  1,
  1,
  1
);

insert into DSC_LOTTERY_PRIZE (
  LOTTERY_PRIZE_ID,
  LOTTERY_PRIZE_CATEGORY_ID,
  PRIZE_NAME,
  PRIZE_CODE,
  PRIZE_TYPE,
  PRIZE_COUNT,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  SORT_ORDER
)
values (
  200702,
  2007,
  'Refuse',
  'SE2014_SML_7_REFUSE',
  'O',
  null,
  1,
  0,
  2
);

/* Category 8 */
insert into DSC_LOTTERY_PRIZE_CATEGORY (
  LOTTERY_PRIZE_CATEGORY_ID,
  LOTTERY_ID,
  PRIZE_CATEGORY_NAME,
  PRIZE_CATEGORY_CODE,
  PRIZE_TOTAL_COUNT,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  PRIZE_CATEGORY_NUMBER,
  SORT_ORDER
)

values (
  2008,
  2,
  'Kategorie 8',
  'SE2014_SML_8',
  50,
  1,
  1,
  2,
  4
);

insert into DSC_LOTTERY_PRIZE (
  LOTTERY_PRIZE_ID,
  LOTTERY_PRIZE_CATEGORY_ID,
  PRIZE_NAME,
  PRIZE_CODE,
  PRIZE_TYPE,
  PRIZE_COUNT,
  PRIZE_DESCRIPTION,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  SORT_ORDER
)
values (
  200801,
  2008,
  'Einkaufsgutschein 500€',
  'SE2014_SML_8_01',
  'O',
  50,
  'Gewinnen Sie eine Ticket Shopping Card, die mit einem Guthaben in Höhe von 500€ aufgeladen ist. Die Karte kann deutschlandweit bei über 30 Premiumpartnern wie Media Markt, Douglas oder Karstadt direkt verwendet oder auch online bei Amazon oder Zalando eingesetzt werden.',
  1,
  1,
  1
);

insert into DSC_LOTTERY_PRIZE (
  LOTTERY_PRIZE_ID,
  LOTTERY_PRIZE_CATEGORY_ID,
  PRIZE_NAME,
  PRIZE_CODE,
  PRIZE_TYPE,
  PRIZE_COUNT,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  SORT_ORDER
)
values (
  200802,
  2008,
  'Refuse',
  'SE2014_SML_8_REFUSE',
  'O',
  null,
  1,
  0,
  2
);

commit;


