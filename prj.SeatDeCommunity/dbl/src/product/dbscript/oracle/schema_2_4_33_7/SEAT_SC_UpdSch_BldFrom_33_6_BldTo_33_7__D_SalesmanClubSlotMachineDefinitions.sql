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
  insertImage(40201, 'Gewinnbild.png', 40201, 40201, 95, 25);

  insertImage(40211, 'Start_button_enabled.png', 40211, 40211, 128, 54);
  insertImage(40212, 'Start_button_disabled.png', 40212, 40212, 128, 54);
  insertImage(40213, 'Start_button_pressed.png', 40213, 40213, 128, 54);

  insertImage(40221, 'Extra_start_button_enabled.png', 40221, 40221, 128, 54);
  insertImage(40222, 'Extra_start_button_disabled.png', 40222, 40222, 128, 54);
  insertImage(40223, 'Extra_start_button_pressed.png', 40223, 40223, 128, 54);

  insertImage(40231, 'Stop_button_enabled.png', 40231, 40231, 128, 54);
  insertImage(40232, 'Stop_button_disabled.png', 40232, 40232, 128, 54);
  insertImage(40233, 'Stop_button_pressed.png', 40233, 40233, 128, 54);

  /* DSC_SLOT_MACHINE_PANEL.BACKGROUND_IMAGE_ID */
  insertImage(40202, 'Slot_machine_background.png', 40202, 40202, 695, 600);

  /* DSC_SLOT_MACHINE_BOX.BACKGROUND_IMAGE_ID */
  insertImage(40203, 'Slot_machine_box_background.png', 40203, 40203, 316, 150);
  
  /* DSC_SLOT_MACHINE_BOX.LEVER_IMAGE_ID */
  insertImage(40204, 'Slot_machine_lever.png', 40204, 40204, 35, 150);

  /* DSC_SLOT_MACHINE_BOX.LEVER_ANIMATION_ID */
  insertImage(40205, 'Slot_machine_lever_animation.gif', 40205, 40205, 35, 150);

  /* DSC_SLOT_MACHINE_OVERVIEW.BACKGROUND_IMAGE_ID */
  insertImage(40206, 'Slot_machine_overview_background.png', 40206, 40206, 505, 400);
  
  /* DSC_SLOT_MACHINE_PRIZE_OVERVIEW.BACKGROUND_IMAGE_ID */
  insertImage(40207, 'Slot_machine_prize_overview_background.jpg', 40207, 40207, 810, 400);
    
  insertImage(40241, 'Slot_machine_image_1.png', 40241, 40241, 65, 85);
  insertImage(40242, 'Slot_machine_image_2.png', 40242, 40242, 65, 85);
  insertImage(40243, 'Slot_machine_image_3.png', 40243, 40243, 65, 85);
  insertImage(40244, 'Slot_machine_image_4.png', 40244, 40244, 65, 85);
  insertImage(40245, 'Slot_machine_image_5.png', 40245, 40245, 65, 85);
  insertImage(40246, 'Slot_machine_image_6.png', 40246, 40246, 65, 85);
  insertImage(40247, 'Slot_machine_image_7.png', 40247, 40247, 65, 85);
  insertImage(40248, 'Slot_machine_image_8.png', 40248, 40248, 65, 85);
  
  insertImage(40252, 'Won_lottery_prize_category_1.png', 40252, 40252, 810, 400);
  insertImage(40253, 'Lottery_prize_1.png', 40253, 40253, 300, 218);
  insertImage(40254, 'Won_lottery_prize_1.png', 40254, 40254, 300, 218);
  
  insertImage(40256, 'Won_lottery_prize_category_2.png', 40256, 40256, 810, 400);
  insertImage(40257, 'Lottery_prize_2.png', 40257, 40257, 300, 218);
  insertImage(40258, 'Won_lottery_prize_2.png', 40258, 40258, 300, 218);
  
  insertImage(40260, 'Won_lottery_prize_category_3.png', 40260, 40260, 810, 400);
  insertImage(40261, 'Lottery_prize_3.png', 40261, 40261, 300, 218);
  insertImage(40262, 'Won_lottery_prize_3.png', 40262, 40262, 300, 218);
  
  insertImage(40264, 'Won_lottery_prize_category_4.png', 40264, 40264, 810, 400);
  insertImage(40265, 'Lottery_prize_4.png', 40265, 40265, 300, 218);
  insertImage(40266, 'Won_lottery_prize_4.png', 40266, 40266, 300, 218);
  
  insertImage(40268, 'Won_lottery_prize_category_5.png', 40268, 40268, 810, 400);
  insertImage(40269, 'Lottery_prize_5.png', 40269, 40269, 300, 218);
  insertImage(40270, 'Won_lottery_prize_5.png', 40270, 40270, 300, 218);
  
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
  402,
  4,
  'CLUB 2017 - Christmas',
  to_date('2017-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-12-22 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  2000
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
  PRIZE_CATEGORY_IMAGE_X,
  PRIZE_CATEGORY_IMAGE_Y,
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
  40201,
  402,
  '€ 1.000 Gutschein',
  'C2017_SML_C_1',
  null,
  40252,
  'Gutschein 1.000 €',
  'Herzlichen Glückwunsch,<br><br>Du bist ein wahrer Glückpilz, denn Du hast den Gutschein über 1.000 € gewonnen,wir wünschen Dir viel Spaß beim Shoppen.<br><br>Der Weihnachtsmann ist mit dem Schlitten auf dem Weg zu Dir, aber Du weißt ja wie es zur Weihnachtszeit ist, die Zustellung des Gutscheins kann etwas dauern.',
  0,
  0,
  1,
  1,
  1,
  0,
  0,
  10,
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
  402011,
  40201,
  '€ 1.000 Gutschein',
  'C2017_SML_C_1_01',
  null,
  40253,
  40254,
  1,
  1,
  1,
  1);
  
  /* Category 2 */
  
  insert into DSC_LOTTERY_PRIZE_CATEGORY (
  LOTTERY_PRIZE_CATEGORY_ID,
  LOTTERY_PERIOD_ID,
  PRIZE_CATEGORY_NAME,
  PRIZE_CATEGORY_CODE,
  PRIZE_CATEGORY_IMAGE_ID,
  WON_PRIZE_CATEGORY_IMAGE_ID,
  PRIZE_WINNER_TITLE,
  PRIZE_WINNER_DESCRIPTION,
  PRIZE_CATEGORY_IMAGE_X,
  PRIZE_CATEGORY_IMAGE_Y,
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
  40202,
  402,
  '€ 500 Gutschein',
  'C2017_SML_C_2',
  null,
  40256,
  'Gutschein 500 €',
  'Herzlichen Glückwunsch,<br><br>Du bist ein wahrer Glückpilz, denn Du hast den Gutschein über 500 € gewonnen,wir wünschen Dir viel Spaß beim Shoppen.<br><br>Der Weihnachtsmann ist mit dem Schlitten auf dem Weg zu Dir, aber Du weißt ja wie es zur Weihnachtszeit ist, die Zustellung des Gutscheins kann etwas dauern.',
  0,
  0,
  3,
  1,
  1,
  0,
  0,
  10,
  2,
  2,
  2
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
  402021,
  40202,
  '€ 500 Gutschein',
  'C2017_SML_C_2_01',
  null,
  40257,
  40258,
  3,
  1,
  1,
  1);
  
  /* Category 3 */
  
insert into DSC_LOTTERY_PRIZE_CATEGORY (
  LOTTERY_PRIZE_CATEGORY_ID,
  LOTTERY_PERIOD_ID,
  PRIZE_CATEGORY_NAME,
  PRIZE_CATEGORY_CODE,
  PRIZE_CATEGORY_IMAGE_ID,
  WON_PRIZE_CATEGORY_IMAGE_ID,
  PRIZE_WINNER_TITLE,
  PRIZE_WINNER_DESCRIPTION,
  PRIZE_CATEGORY_IMAGE_X,
  PRIZE_CATEGORY_IMAGE_Y,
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
  40203,
  402,
  '€ 500 Gutschein',
  'C2017_SML_C_3',
  null,
  40260,
  'Gutschein 200 €',
  'Herzlichen Glückwunsch,<br><br>Du bist ein wahrer Glückpilz, denn Du hast den Gutschein über 200 € gewonnen,wir wünschen Dir viel Spaß beim Shoppen.<br><br>Der Weihnachtsmann ist mit dem Schlitten auf dem Weg zu Dir, aber Du weißt ja wie es zur Weihnachtszeit ist, die Zustellung des Gutscheins kann etwas dauern.',
  0,
  0,
  10,
  1,
  1,
  0,
  0,
  10,
  2,
  3,
  3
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
  402031,
  40203,
  '€ 200 Gutschein',
  'C2017_SML_C_3_01',
  null,
  40261,
  40262,
  10,
  1,
  1,
  1);
  
/* Category 4 */
  
insert into DSC_LOTTERY_PRIZE_CATEGORY (
  LOTTERY_PRIZE_CATEGORY_ID,
  LOTTERY_PERIOD_ID,
  PRIZE_CATEGORY_NAME,
  PRIZE_CATEGORY_CODE,
  PRIZE_CATEGORY_IMAGE_ID,
  WON_PRIZE_CATEGORY_IMAGE_ID,
  PRIZE_WINNER_TITLE,
  PRIZE_WINNER_DESCRIPTION,
  PRIZE_CATEGORY_IMAGE_X,
  PRIZE_CATEGORY_IMAGE_Y,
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
  40204,
  402,
  '€ 100 Gutschein',
  'C2017_SML_C_4',
  null,
  40264,
  'Gutschein 100 €',
  'Herzlichen Glückwunsch,<br><br>Du bist ein wahrer Glückpilz, denn Du hast den Gutschein über 100 € gewonnen,wir wünschen Dir viel Spaß beim Shoppen.<br><br>Der Weihnachtsmann ist mit dem Schlitten auf dem Weg zu Dir, aber Du weißt ja wie es zur Weihnachtszeit ist, die Zustellung des Gutscheins kann etwas dauern.',
  0,
  0,
  20,
  1,
  1,
  0,
  0,
  10,
  2,
  4,
  4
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
  402041,
  40204,
  '€ 100 Gutschein',
  'C2017_SML_C_4_01',
  null,
  40265,
  40266,
  20,
  1,
  1,
  1);
  
  /* Category 5 */
  
insert into DSC_LOTTERY_PRIZE_CATEGORY (
  LOTTERY_PRIZE_CATEGORY_ID,
  LOTTERY_PERIOD_ID,
  PRIZE_CATEGORY_NAME,
  PRIZE_CATEGORY_CODE,
  PRIZE_CATEGORY_IMAGE_ID,
  WON_PRIZE_CATEGORY_IMAGE_ID,
  PRIZE_WINNER_TITLE,
  PRIZE_WINNER_DESCRIPTION,
  PRIZE_CATEGORY_IMAGE_X,
  PRIZE_CATEGORY_IMAGE_Y,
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
  40205,
  402,
  '€ 50 Gutschein',
  'C2017_SML_C_5',
  null,
  40268,
  'Gutschein 50 €',
  'Herzlichen Glückwunsch,<br><br>Du bist ein wahrer Glückpilz, denn Du hast den Gutschein über 50 € gewonnen,wir wünschen Dir viel Spaß beim Shoppen.<br><br>Der Weihnachtsmann ist mit dem Schlitten auf dem Weg zu Dir, aber Du weißt ja wie es zur Weihnachtszeit ist, die Zustellung des Gutscheins kann etwas dauern.',
  0,
  0,
  20,
  1,
  1,
  0,
  0,
  10,
  2,
  5,
  5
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
  402051,
  40205,
  '€ 50 Gutschein',
  'C2017_SML_C_5_01',
  null,
  40269,
  40270,
  20,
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
    4021,
    32,
    512,
    40211,
    40212,
    40213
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
    4022,
    180,
    512,
    40221,
    40222,
    40223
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
    4023,
    328,
    512,
    40231,
    40232,
    40233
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
    402,
    'GEWINNZEITRAUM: 01.- 22.12.2017',
    'Advent, Advent, die Walze brennt.',
    'Erst eins, dann zwei… siehst Du drei Logos hier? Dann gewinnst Du den Gutschein hinter der Tür. Mit unseren Shopping-Gutscheinen kannst Du Dir zum Jahresende noch einen ganz persönlichen Wunsch erfüllen. Wir wünschen allen Weihnachtsfrauen und -männern ein glückliches Händchen an der Slot Machine und ein frohes Fest!',
    'Aktueller Gewinn',
    '54 Shopping-Gutscheine im Gesamtwert von 7.500 €',
    'Gewinnbild',
    40201,
    'Benötigte Coins',
    'Meine Coins',
    'Freispiele',
    4021,
    4022,
    4023,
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
    402,
    310,
    295,
    40203,
    500,
    583,
    288,
    40204,
    40205
  );

  insert into DSC_SLOT_MACHINE_IMAGE (
    SLOT_MACHINE_IMAGE_ID,
    SLOT_MACHINE_BOX_ID,
    IMAGE_ID,
    LOTTERY_PRIZE_CATEGORY_ID,
    SORT_ORDER)
  values (
    40201,
    402,
    40241,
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
    40202,
    402,
    40242,
    40201,
    2
  );

  insert into DSC_SLOT_MACHINE_IMAGE (
    SLOT_MACHINE_IMAGE_ID,
    SLOT_MACHINE_BOX_ID,
    IMAGE_ID,
    LOTTERY_PRIZE_CATEGORY_ID,
    SORT_ORDER)
  values (
    40203,
    402,
    40243,
    40203,
    3
  );

  insert into DSC_SLOT_MACHINE_IMAGE (
    SLOT_MACHINE_IMAGE_ID,
    SLOT_MACHINE_BOX_ID,
    IMAGE_ID,
    LOTTERY_PRIZE_CATEGORY_ID,
    SORT_ORDER)
  values (
    40204,
    402,
    40244,
    40205,
    4
  );

  insert into DSC_SLOT_MACHINE_IMAGE (
    SLOT_MACHINE_IMAGE_ID,
    SLOT_MACHINE_BOX_ID,
    IMAGE_ID,
    LOTTERY_PRIZE_CATEGORY_ID,
    SORT_ORDER)
  values (
    40205,
    402,
    40245,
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
    40206,
    402,
    40246,
    40204,
    6
  );

  insert into DSC_SLOT_MACHINE_IMAGE (
    SLOT_MACHINE_IMAGE_ID,
    SLOT_MACHINE_BOX_ID,
    IMAGE_ID,
    LOTTERY_PRIZE_CATEGORY_ID,
    SORT_ORDER)
  values (
    40207,
    402,
    40247,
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
    40208,
    402,
    40248,
    40202,
    8
  );

  insert into DSC_SLOT_MACHINE_PANEL (
    SLOT_MACHINE_PANEL_ID,
    SLOT_MACHINE_BOX_ID,
    BACKGROUND_IMAGE_ID
  )
  values (
    402,
    402,
    40202
  );


  insert into DSC_SLOT_MACHINE_OVERVIEW (
    SLOT_MACHINE_OVERVIEW_ID,
    TITLE,
    BACKGROUND_IMAGE_ID,
    IS_PUZZLE_ACTIVE
  )
  values (
    402,
    null,
    40206,
    0
  );
  
insert into dsc_sm_prize_overview (
    slot_machine_prize_overview_id,
    background_image_id
  )
  values (
    4021,
    40207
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
    402,
    402,
    402,
    402,
    1,
    4021,
    null,
    'S',
    'P',
    10,
    4,
    3,
    1,
    1
  );
  
    commit;
  
  end;
  