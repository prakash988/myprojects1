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
  insertImage(50101, 'Gewinnbild.png', 50101, 50101, 95, 25);

  insertImage(50111, 'Start_button_enabled.png', 50111, 50111, 128, 54);
  insertImage(50112, 'Start_button_disabled.png', 50112, 50112, 128, 54);
  insertImage(50113, 'Start_button_pressed.png', 50113, 50113, 128, 54);

  insertImage(50121, 'Extra_start_button_enabled.png', 50121, 50121, 128, 54);
  insertImage(50122, 'Extra_start_button_disabled.png', 50122, 50122, 128, 54);
  insertImage(50123, 'Extra_start_button_pressed.png', 50123, 50123, 128, 54);

  insertImage(50131, 'Stop_button_enabled.png', 50131, 50131, 128, 54);
  insertImage(50132, 'Stop_button_disabled.png', 50132, 50132, 128, 54);
  insertImage(50133, 'Stop_button_pressed.png', 50133, 50133, 128, 54);

  /* DSC_SLOT_MACHINE_PANEL.BACKGROUND_IMAGE_ID */
  insertImage(50102, 'Slot_machine_background.png', 50102, 50102, 695, 600);

  /* DSC_SLOT_MACHINE_BOX.BACKGROUND_IMAGE_ID */
  insertImage(50103, 'Slot_machine_box_background.png', 50103, 50103, 316, 150);
  
  /* DSC_SLOT_MACHINE_BOX.LEVER_IMAGE_ID */
  insertImage(50104, 'Slot_machine_lever.png', 50104, 50104, 35, 150);

  /* DSC_SLOT_MACHINE_BOX.LEVER_ANIMATION_ID */
  insertImage(50105, 'Slot_machine_lever_animation.gif', 50105, 50105, 35, 150);

  /* DSC_SLOT_MACHINE_OVERVIEW.BACKGROUND_IMAGE_ID */
  insertImage(50106, 'Slot_machine_overview_background.png', 50106, 50106, 505, 400);
      
  insertImage(50141, 'Slot_machine_image_1.png', 50141, 50141, 65, 85);
  insertImage(50142, 'Slot_machine_image_2.png', 50142, 50142, 65, 85);
  insertImage(50143, 'Slot_machine_image_3.png', 50143, 50143, 65, 85);
  insertImage(50144, 'Slot_machine_image_4.png', 50144, 50144, 65, 85);
  insertImage(50145, 'Slot_machine_image_5.png', 50145, 50145, 65, 85);
  insertImage(50146, 'Slot_machine_image_6.png', 50146, 50146, 65, 85);
  insertImage(50147, 'Slot_machine_image_7.png', 50147, 50147, 65, 85);
  insertImage(50148, 'Slot_machine_image_8.png', 50148, 50148, 65, 85);
  
  insertImage(50151, 'Lottery_prize_category_1.png', 50151, 50151, 810, 400);
  insertImage(50152, 'Won_lottery_prize_category_1.png', 50152, 50152, 810, 400);
  insertImage(50153, 'Lottery_prize_1.png', 50153, 50153, 300, 218);
  insertImage(50154, 'Won_lottery_prize_1.png', 50154, 50154, 300, 218);
  

  /* Lottery definition */
insert into DSC_LOTTERY (
  LOTTERY_ID,
  LOTTERY_NAME,
  LOTTERY_CODE,
  LOTTERY_TYPE
)
values (
  5,
  'ARONA ' || chr(38) || ' IBIZA CHALLENGE',
  'SIA2017_SML',
  'S'
);

insert into DSC_LOTTERY_SE_GROUP (
  LOTTERY_SE_GROUP_ID,
  LOTTERY_ID,
  SALE_EVALUATION_GROUP_ID
)
values (
  5001,
  5,
  50001
);

insert into DSC_LOTTERY_SE_GROUP (
  LOTTERY_SE_GROUP_ID,
  LOTTERY_ID,
  SALE_EVALUATION_GROUP_ID
)
values (
  5002,
  5,
  50002
);
  
/* Lottery definition */

insert into DSC_LOTTERY_PERIOD (
  LOTTERY_PERIOD_ID,
  LOTTERY_ID,
  LOTTERY_PERIOD_NAME,
  VALID_SINCE,
  VALID_UNTIL,
  NO_PRIZE_COUNT
)
values (
  501,
  5,
  'ARONA',
  to_date('2017-12-13 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-12-16 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  500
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
  50101,
  501,
  'SEAT Snow Experience 2018',
  'SIA2017_SML_1',
  50151,
  50152,
  'SEAT Snow Experience 2018',
  'TODO',
  5,
  1,
  1,
  0,
  0,
  3,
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
  501011,
  50101,
  'SEAT Snow Experience 2018',
  'SIA2017_SML_1_01',
  null,
  50153,
  50154,
  5,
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
    5011,
    32,
    512,
    50111,
    50112,
    50113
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
    5012,
    180,
    512,
    50121,
    50122,
    50123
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
    5013,
    328,
    512,
    50131,
    50132,
    50133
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
    501,
    'GEWINNZEITRAUM: 13.12. – 16.12.2017',
    'Gewinn’ Dein Ticket für die SEAT Snow Experience 2018!',
    'Jetzt geht’s noch einmal rund – wir suchen fünf weitere Gewinner, die darauf brennen vom 19. – 21.01.2018 in den Tiroler Alpen bei winterlichen Bedingungen ein einzigartiges Allrad-Event zu erleben. Der SEAT Ateca FR und der Leon ST Cupra sowie jede Menge Fahrspaß im Schnee warten schon auf die Gewinner der SEAT Arona ' || chr(38) || ' Ibiza Challenge. Freu Dich auf eine unvergessliche Driving Experience vor traumhafter Kulisse und unvergessliche #seatbestmoments.',
    'Aktueller Gewinn',
    '5 x SEAT Snow Experience 2018',
    'Gewinnbild',
    50101,
    'Benötigte Coins',
    'Meine Coins',
    'Freispiele',
    5011,
    5012,
    5013,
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
    501,
    248,
    280,
    50103,
    500,
    521,
    275,
    50104,
    50105
  );

  insert into DSC_SLOT_MACHINE_IMAGE (
    SLOT_MACHINE_IMAGE_ID,
    SLOT_MACHINE_BOX_ID,
    IMAGE_ID,
    LOTTERY_PRIZE_CATEGORY_ID,
    SORT_ORDER)
  values (
    50101,
    501,
    50141,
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
    50102,
    501,
    50142,
    50101,
    2
  );

  insert into DSC_SLOT_MACHINE_IMAGE (
    SLOT_MACHINE_IMAGE_ID,
    SLOT_MACHINE_BOX_ID,
    IMAGE_ID,
    LOTTERY_PRIZE_CATEGORY_ID,
    SORT_ORDER)
  values (
    50103,
    501,
    50143,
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
    50104,
    501,
    50144,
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
    50105,
    501,
    50145,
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
    50106,
    501,
    50146,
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
    50107,
    501,
    50147,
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
    50108,
    501,
    50148,
    null,
    8
  );

  insert into DSC_SLOT_MACHINE_PANEL (
    SLOT_MACHINE_PANEL_ID,
    SLOT_MACHINE_BOX_ID,
    BACKGROUND_IMAGE_ID
  )
  values (
    501,
    501,
    50102
  );


  insert into DSC_SLOT_MACHINE_OVERVIEW (
    SLOT_MACHINE_OVERVIEW_ID,
    TITLE,
    BACKGROUND_IMAGE_ID,
    IS_PUZZLE_ACTIVE
  )
  values (
    501,
    null,
    50106,
    0
  );
  

  insert into DSC_SLOT_MACHINE_PERIOD (
    LOTTERY_PERIOD_ID,
    SLOT_MACHINE_INFO_ID,
    SLOT_MACHINE_PANEL_ID,
    SLOT_MACHINE_OVERVIEW_ID,
    IS_WON_PRIZE_OVERVIEW_ACTIVE,
    CURRENT_PRIZE_OVERVIEW_ID,
    WON_PRIZE_OVERVIEW_ID,
    SLOT_MACHINE_MODE,
    SLOT_MACHINE_PERIOD_STATE,
    MINIMAL_COINS_FOR_WIN,
    MINIMAL_NO_WINNING_DRAWS,
    COINS_PER_ATTEMPT,
    EXTRA_COINS_PER_EXTRA_ATTEMPT,
    MAXIMAL_WON_PRIZES
  )
  values (
    501,
    501,
    501,
    501,
    0,
    null,
    null,
    'S',
    'P',
    3,
    2,
    1,
    1,
    1
  );
  
    commit;
  
  end;
  