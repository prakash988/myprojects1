/*
  Inserts the definition of the slot machine

  (c) 2017 Baader Computer, Simon Kohout
*/


declare

procedure insertImage(aImageId Number, aFileName VarChar2, aResourceDataId Number, aResponsiveImageId Number, aImageWidth Integer, aImageHeight Integer) IS
begin
  insert into DRE_IMAGE (
    IMAGE_ID,
    FILE_NAME,
    TEMPORAL
  )
  values (
    aImageId,
    aFileName,
    0
  );
  
  insert into DRE_RESOURCE_DATA (
    RESOURCE_DATA_ID,
    RESOURCE_DATA_FORMAT_TYPE,
    DATA_SIZE,
    STORED_DATA_SIZE
  )
  values (
    aResourceDataId,
    'B',
    0,
    0
  );
  
  insert into DRE_RESPONSIVE_IMAGE (
    RESPONSIVE_IMAGE_ID,
    IMAGE_ID,
    RESOURCE_DATA_ID,
    IMAGE_TYPE,
    WIDTH,
    HEIGHT
  )
  values (
    aResponsiveImageId,
    aImageId,
    aResourceDataId,
    'O',
    aImageWidth,
    aImageHeight
  );

  return;
end;

begin
  /* DSC_SLOT_MACHINE_INFO.WINNING_SM_IMAGE_ID */
  insertImage(40101, 'Gewinnbild.png', 40101, 40101, 95, 25);

  insertImage(40111, 'Start_button_enabled.png', 40111, 40111, 128, 54);
  insertImage(40112, 'Start_button_disabled.png', 40112, 40112, 128, 54);
  insertImage(40113, 'Start_button_pressed.png', 40113, 40113, 128, 54);

  insertImage(40121, 'Extra_start_button_enabled.png', 40121, 40121, 128, 54);
  insertImage(40122, 'Extra_start_button_disabled.png', 40122, 40122, 128, 54);
  insertImage(40123, 'Extra_start_button_pressed.png', 40123, 40123, 128, 54);

  insertImage(40131, 'Stop_button_enabled.png', 40131, 40131, 128, 54);
  insertImage(40132, 'Stop_button_disabled.png', 40132, 40132, 128, 54);
  insertImage(40133, 'Stop_button_pressed.png', 40133, 40133, 128, 54);

  /* DSC_SLOT_MACHINE_PANEL.BACKGROUND_IMAGE_ID */
  insertImage(40102, 'Slot_machine_background.png', 40102, 40102, 695, 600);

  /* DSC_SLOT_MACHINE_BOX.BACKGROUND_IMAGE_ID */
  insertImage(40103, 'Slot_machine_box_background.png', 40103, 40103, 316, 150);
  
  /* DSC_SLOT_MACHINE_BOX.LEVER_IMAGE_ID */
  insertImage(40104, 'Slot_machine_lever.png', 40104, 40104, 35, 150);

  /* DSC_SLOT_MACHINE_BOX.LEVER_ANIMATION_ID */
  insertImage(40105, 'Slot_machine_lever_animation.gif', 40105, 40105, 35, 150);

  /* DSC_SLOT_MACHINE_OVERVIEW.BACKGROUND_IMAGE_ID */
  insertImage(40106, 'Slot_machine_overview_background.png', 40106, 40106, 505, 400);
    
  insertImage(40141, 'Slot_machine_image_1.png', 40141, 40141, 65, 85);
  insertImage(40142, 'Slot_machine_image_2.png', 40142, 40142, 65, 85);
  insertImage(40143, 'Slot_machine_image_3.png', 40143, 40143, 65, 85);
  insertImage(40144, 'Slot_machine_image_4.png', 40144, 40144, 65, 85);
  insertImage(40145, 'Slot_machine_image_5.png', 40145, 40145, 65, 85);
  insertImage(40146, 'Slot_machine_image_6.png', 40146, 40146, 65, 85);
  insertImage(40147, 'Slot_machine_image_7.png', 40147, 40147, 65, 85);
  insertImage(40148, 'Slot_machine_image_8.png', 40148, 40148, 65, 85);
  

  insertImage(40151, 'Lottery_prize_category_1.png', 40151, 40151, 810, 400);
  insertImage(40152, 'Won_lottery_prize_category_1.png', 40152, 40152, 810, 400);
  insertImage(40153, 'Lottery_prize_1.png', 40153, 40153, 300, 218);
  insertImage(40154, 'Won_lottery_prize_1.png', 40154, 40154, 300, 218);
  
  /* Lottery definition */
insert into DSC_LOTTERY (
  LOTTERY_ID,
  LOTTERY_NAME,
  LOTTERY_CODE,
  LOTTERY_TYPE
)
values (
  4,
  'TOP Verkäufer 2017',
  'C2017_SML',
  'S'
);

insert into DSC_LOTTERY_SE_GROUP (
  LOTTERY_SE_GROUP_ID,
  LOTTERY_ID,
  SALE_EVALUATION_GROUP_ID
)
values (
  4001,
  4,
  48001
);

insert into DSC_LOTTERY_SE_GROUP (
  LOTTERY_SE_GROUP_ID,
  LOTTERY_ID,
  SALE_EVALUATION_GROUP_ID
)
values (
  4002,
  4,
  48002
);


insert into DSC_LOTTERY_PERIOD (
  LOTTERY_PERIOD_ID,
  LOTTERY_ID,
  VALID_SINCE,
  VALID_UNTIL,
  NO_PRIZE_COUNT
)
values (
  401,
  4,
  to_date('2017-11-11 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-11-24 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  1500
);


/* Category 1 */
insert into DSC_LOTTERY_PRIZE_CATEGORY (
  LOTTERY_PRIZE_CATEGORY_ID,
  LOTTERY_PERIOD_ID,
  PRIZE_CATEGORY_NAME,
  PRIZE_CATEGORY_CODE,
  PRIZE_CATEGORY_IMAGE_ID,
  WON_PRIZE_CATEGORY_IMAGE_ID,
  PRIZE_WINNER_TITLE,
  PRIZE_WINNER_DESCRIPTION,
  PRIZE_TOTAL_COUNT,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  IS_EXTRA_DRAW_PRIZE,
  IS_FIRST_WIN,
  MINIMAL_COINS_FOR_WIN,
  MINIMAL_NO_WINNING_DRAWS,
  PRIZE_CATEGORY_NUMBER,
  SORT_ORDER
)
values (
  40101,
  401,
  '2 VIP-Logenplätze beim Eintracht Braunschweig',
  'C2017_SML_1',
  40151,
  40152,
  '2 Logenplätze Eintracht Braunschweig inkl. Parkticket und Übernachtung',
  'Sie lieben Fußball? Dann gewinnen Sie mit Ihren Coins 2 VIP-Logenplätze beim Heimspiel der Eintracht Braunschweig am 18. Spieltag. Dort können Sie beim Spiel gegen den derzeitigen Tabellenführer Fortuna Düsseldorf mitfiebern und den Start der Rückrunde der 2. Liga hautnah miterleben. Und falls es für Sie ein Auswärtsspiel wird, sorgen wir gerne für eine komfortable Übernachtungsmöglichkeit.',
  6,
  1,
  1,
  0,
  0,
  15,
  2,
  1,
  1
);

insert into DSC_LOTTERY_PRIZE (
  LOTTERY_PRIZE_ID,
  LOTTERY_PRIZE_CATEGORY_ID,
  PRIZE_NAME,
  PRIZE_CODE,
  PRIZE_DESCRIPTION,
  PRIZE_IMAGE_ID,
  WON_PRIZE_IMAGE_ID,
  PRIZE_COUNT,
  SALESMAN_POSSIBLE_WINS,
  VISIBLE,
  SORT_ORDER
)
values (
  401011,
  40101,
  '2 VIP-Logenplätze beim Eintracht Braunschweig',
  'C2017_SML_1_01',
  null,
  40153,
  40154,
  6,
  1,
  1,
  1);
  
  /* SLOT MACHINE */
  
   /* START button */
  insert into DSC_SLOT_MACHINE_BUTTON (
    SLOT_MACHINE_BUTTON_ID,
    X,
    Y,
    ENABLED_BUTTON_IMAGE_ID,
    DISABLED_BUTTON_IMAGE_ID,
    PRESSED_BUTTON_IMAGE_ID
  )
  values (
    4011,
    32,
    512,
    40111,
    40112,
    40113
  );

  /* EXTRA START button */
  insert into DSC_SLOT_MACHINE_BUTTON (
    SLOT_MACHINE_BUTTON_ID,
    X,
    Y,
    ENABLED_BUTTON_IMAGE_ID,
    DISABLED_BUTTON_IMAGE_ID,
    PRESSED_BUTTON_IMAGE_ID
  )
  values (
    4012,
    180,
    512,
    40121,
    40122,
    40123
  );

  /* STOP button */
  insert into DSC_SLOT_MACHINE_BUTTON (
    SLOT_MACHINE_BUTTON_ID,
    X,
    Y,
    ENABLED_BUTTON_IMAGE_ID,
    DISABLED_BUTTON_IMAGE_ID,
    PRESSED_BUTTON_IMAGE_ID
  )
  values (
    4013,
    328,
    512,
    40131,
    40132,
    40133
  );


  insert into DSC_SLOT_MACHINE_INFO (
    SLOT_MACHINE_INFO_ID,
    TOP_LINE,
    TITLE,
    DESCRIPTION,
    CURRENT_PRIZE_LABEL,
    CURRENT_PRIZE_TEXT,
    WINNING_SM_IMAGE_LABEL,
    WINNING_SM_IMAGE_ID,
    COINS_PER_ATTEMPT_LABEL,
    AVAILABLE_COINS_LABEL,
    AVAILABLE_EXTRA_COINS_LABEL,
    START_BUTTON_ID,
    EXTRA_START_BUTTON_ID,
    STOP_BUTTON_ID,
    BACKGROUND_COLOR_CODE
  )
  values (
    401,
    'GEWINNZEITRAUM: 01.11. – 24.11.2017',
    'Dieses Spiel dauert keine 90 Sekunden.',
    'Sie lieben Fußball? Dann gewinnen Sie mit Ihren Coins 2 VIP-Logenplätze beim Heimspiel der Eintracht Braunschweig am 18. Spieltag. Dort können Sie beim Spiel gegen den derzeitigen Tabellenführer Fortuna Düsseldorf mitfiebern und den Start der Rückrunde der 2. Liga hautnah miterleben. Und falls es für Sie ein Auswärtsspiel wird, sorgen wir gerne für eine komfortable Übernachtungsmöglichkeit.',
    'Aktueller Gewinn',
    '6 x 2 Logenplätze Eintracht Braunschweig inkl. Parkticket und Übernachtung',
    'Gewinnbild',
    40101,
    'Benötigte Coins',
    'Meine Coins',
    'Freispiele',
    4011,
    4012,
    4013,
    '#ffffff'
  );


  insert into DSC_SLOT_MACHINE_BOX (
    SLOT_MACHINE_BOX_ID,
    X,
    Y,
    BACKGROUND_IMAGE_ID,
    START_DELAY,
    LEVER_X,
    LEVER_Y,
    LEVER_IMAGE_ID,
    LEVER_ANIMATION_ID
  )
  values (
    401,
    295,
    212,
    40103,
    400,
    570,
    208,
    40104,
    40105
  );

  insert into DSC_SLOT_MACHINE_IMAGE (
    SLOT_MACHINE_IMAGE_ID,
    SLOT_MACHINE_BOX_ID,
    IMAGE_ID,
    LOTTERY_PRIZE_CATEGORY_ID,
    SORT_ORDER)
  values (
    40101,
    401,
    40141,
    null,
    1
  );

  insert into DSC_SLOT_MACHINE_IMAGE (
    SLOT_MACHINE_IMAGE_ID,
    SLOT_MACHINE_BOX_ID,
    IMAGE_ID,
    LOTTERY_PRIZE_CATEGORY_ID,
    SORT_ORDER)
  values (
    40102,
    401,
    40142,
    40101,
    2
  );

  insert into DSC_SLOT_MACHINE_IMAGE (
    SLOT_MACHINE_IMAGE_ID,
    SLOT_MACHINE_BOX_ID,
    IMAGE_ID,
    LOTTERY_PRIZE_CATEGORY_ID,
    SORT_ORDER)
  values (
    40103,
    401,
    40143,
    null,
    3
  );

  insert into DSC_SLOT_MACHINE_IMAGE (
    SLOT_MACHINE_IMAGE_ID,
    SLOT_MACHINE_BOX_ID,
    IMAGE_ID,
    LOTTERY_PRIZE_CATEGORY_ID,
    SORT_ORDER)
  values (
    40104,
    401,
    40144,
    null,
    4
  );

  insert into DSC_SLOT_MACHINE_IMAGE (
    SLOT_MACHINE_IMAGE_ID,
    SLOT_MACHINE_BOX_ID,
    IMAGE_ID,
    LOTTERY_PRIZE_CATEGORY_ID,
    SORT_ORDER)
  values (
    40105,
    401,
    40145,
    null,
    5
  );

  insert into DSC_SLOT_MACHINE_IMAGE (
    SLOT_MACHINE_IMAGE_ID,
    SLOT_MACHINE_BOX_ID,
    IMAGE_ID,
    LOTTERY_PRIZE_CATEGORY_ID,
    SORT_ORDER)
  values (
    40106,
    401,
    40146,
    null,
    6
  );

  insert into DSC_SLOT_MACHINE_IMAGE (
    SLOT_MACHINE_IMAGE_ID,
    SLOT_MACHINE_BOX_ID,
    IMAGE_ID,
    LOTTERY_PRIZE_CATEGORY_ID,
    SORT_ORDER)
  values (
    40107,
    401,
    40147,
    null,
    7
  );

  insert into DSC_SLOT_MACHINE_IMAGE (
    SLOT_MACHINE_IMAGE_ID,
    SLOT_MACHINE_BOX_ID,
    IMAGE_ID,
    LOTTERY_PRIZE_CATEGORY_ID,
    SORT_ORDER)
  values (
    40108,
    401,
    40148,
    null,
    8
  );

  insert into DSC_SLOT_MACHINE_PANEL (
    SLOT_MACHINE_PANEL_ID,
    SLOT_MACHINE_BOX_ID,
    BACKGROUND_IMAGE_ID
  )
  values (
    401,
    401,
    40102
  );


  insert into DSC_SLOT_MACHINE_OVERVIEW (
    SLOT_MACHINE_OVERVIEW_ID,
    TITLE,
    BACKGROUND_IMAGE_ID,
    IS_PUZZLE_ACTIVE
  )
  values (
    401,
    null,
    40106,
    0
  );


  insert into DSC_SLOT_MACHINE_PERIOD (
    LOTTERY_PERIOD_ID,
    SLOT_MACHINE_INFO_ID,
    SLOT_MACHINE_PANEL_ID,
    SLOT_MACHINE_OVERVIEW_ID,
    CURRENT_PRIZE_OVERVIEW_ID,
    WON_PRIZE_OVERVIEW_ID,
    SLOT_MACHINE_MODE,
    SLOT_MACHINE_PERIOD_STATE,
    MINIMAL_COINS_FOR_WIN,
    MINIMAL_NO_WINNING_DRAWS,
    COINS_PER_ATTEMPT,
    EXTRA_COINS_PER_EXTRA_ATTEMPT
  )
  values (
    401,
    401,
    401,
    401,
    null,
    null,
    'S',
    'P',
    15,
    2,
    3,
    1
  );

  
  commit;
  
  end;
  