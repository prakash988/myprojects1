/*
  Inserts the definition of the slot machine

  (c) 2017 Baader Computer, Roman Kunovsky
*/

SET SERVEROUTPUT ON size 1000000;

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
  insertImage(30101, 'Gewinnbild.png', 30101, 30101, 0, 0);

  insertImage(30111, 'Start_button_enabled.png', 30111, 30111, 0, 0);
  insertImage(30112, 'Start_button_disabled.png', 30112, 30112, 0, 0);
  insertImage(30113, 'Start_button_pressed.png', 30113, 30113, 0, 0);

  insertImage(30121, 'Extra_start_button_enabled.png', 30121, 30121, 0, 0);
  insertImage(30122, 'Extra_start_button_disabled.png', 30122, 30122, 0, 0);
  insertImage(30123, 'Extra_start_button_pressed.png', 30123, 30123, 0, 0);

  insertImage(30131, 'Stop_button_enabled.png', 30131, 30131, 0, 0);
  insertImage(30132, 'Stop_button_disabled.png', 30132, 30132, 0, 0);
  insertImage(30133, 'Stop_button_pressed.png', 30133, 30133, 0, 0);

  /* DSC_SLOT_MACHINE_PANEL.BACKGROUND_IMAGE_ID */
  insertImage(30102, 'Slot_machine_background.png', 30102, 30102, 0, 0);

  /* DSC_SLOT_MACHINE_BOX.BACKGROUND_IMAGE_ID */
  insertImage(30103, 'Slot_machine_box_background.png', 30103, 30103, 0, 0);
  
  /* DSC_SLOT_MACHINE_BOX.LEVER_IMAGE_ID */
  insertImage(30104, 'Slot_machine_lever.png', 30104, 30104, 0, 0);

  /* DSC_SLOT_MACHINE_BOX.LEVER_ANIMATION_ID */
  insertImage(30105, 'Slot_machine_lever_animation.gif', 30105, 30105, 0, 0);

  /* DSC_SLOT_MACHINE_OVERVIEW.BACKGROUND_IMAGE_ID */
  insertImage(30106, 'Slot_machine_overview_background.png', 30106, 30106, 0, 0);
    
  insertImage(30141, 'Slot_machine_image_1.png', 30141, 30141, 0, 0);
  insertImage(30142, 'Slot_machine_image_2.png', 30142, 30142, 0, 0);
  insertImage(30143, 'Slot_machine_image_3.png', 30143, 30143, 0, 0);
  insertImage(30144, 'Slot_machine_image_4.png', 30144, 30144, 0, 0);
  insertImage(30145, 'Slot_machine_image_5.png', 30145, 30145, 0, 0);
  insertImage(30146, 'Slot_machine_image_6.png', 30146, 30146, 0, 0);
  insertImage(30147, 'Slot_machine_image_7.png', 30147, 30147, 0, 0);
  insertImage(30148, 'Slot_machine_image_8.png', 30148, 30148, 0, 0);
  

  insertImage(30151, 'Lottery_prize_category_1.png', 30151, 30151, 0, 0);
  insertImage(30152, 'Won_lottery_prize_category_1.png', 30152, 30152, 0, 0);
  insertImage(30153, 'Lottery_prize_1.png', 30153, 30153, 0, 0);
  insertImage(30154, 'Won_lottery_prize_1.png', 30154, 30154, 0, 0);
  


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
    3011,
    20,
    510,
    30111,
    30112,
    30113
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
    3012,
    168,
    510,
    30121,
    30122,
    30123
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
    3013,
    316,
    510,
    30131,
    30132,
    30133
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
    301,
    'GEWINNZEITRAUM: 04. – 06.09.2017',
    'Letzter Aufruf für den Flug nach Ibiza!',
    'START WINNING ist beendet und Sie sind noch nicht unter den Gewinnern? Mit Ihren Coins und etwas Glück können Sie noch Last Minute einchecken und vom 22. – 24.09.2017 auf Ibiza dabei sein. Starten Sie die Walzen, Ihr Ticket ist nur noch einen Klick entfernt – wir wünschen Ihnen ein glückliches Händchen!',
    'Aktueller Gewinn',
    'Ibiza',
    'Gewinnbild',
    30101,
    'Benötigte Coins',
    'Meine Coins',
    'Freispiele',
    3011,
    3012,
    3013,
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
    301,
    295,
    212,
    30103,
    400,
    570,
    208,
    30104,
    30105
  );

  insert into DSC_SLOT_MACHINE_IMAGE (
    SLOT_MACHINE_IMAGE_ID,
    SLOT_MACHINE_BOX_ID,
    IMAGE_ID,
    LOTTERY_PRIZE_CATEGORY_ID,
    SORT_ORDER)
  values (
    30101,
    301,
    30141,
    30101,
    1
  );

  insert into DSC_SLOT_MACHINE_IMAGE (
    SLOT_MACHINE_IMAGE_ID,
    SLOT_MACHINE_BOX_ID,
    IMAGE_ID,
    LOTTERY_PRIZE_CATEGORY_ID,
    SORT_ORDER)
  values (
    30102,
    301,
    30142,
    null,
    2
  );

  insert into DSC_SLOT_MACHINE_IMAGE (
    SLOT_MACHINE_IMAGE_ID,
    SLOT_MACHINE_BOX_ID,
    IMAGE_ID,
    LOTTERY_PRIZE_CATEGORY_ID,
    SORT_ORDER)
  values (
    30103,
    301,
    30143,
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
    30104,
    301,
    30144,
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
    30105,
    301,
    30145,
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
    30106,
    301,
    30146,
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
    30107,
    301,
    30147,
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
    30108,
    301,
    30148,
    null,
    8
  );

  insert into DSC_SLOT_MACHINE_PANEL (
    SLOT_MACHINE_PANEL_ID,
    SLOT_MACHINE_BOX_ID,
    BACKGROUND_IMAGE_ID
  )
  values (
    301,
    301,
    30102
  );


  insert into DSC_SLOT_MACHINE_OVERVIEW (
    SLOT_MACHINE_OVERVIEW_ID,
    TITLE,
    BACKGROUND_IMAGE_ID
  )
  values (
    301,
    'Das erwartet Sie auf Ibiza',
    30106
  );


  insert into DSC_SM_PRIZE_OVERVIEW (
    SLOT_MACHINE_PRIZE_OVERVIEW_ID,
    TITLE,
    SUBTITLE,
    DESCRIPTION,
    BACKGROUND_IMAGE_ID
  )
  values (
    3011,
    null,
    null,
    null,
    null
  );


  insert into DSC_SLOT_MACHINE_PERIOD (
    LOTTERY_PERIOD_ID,
    SLOT_MACHINE_INFO_ID,
    SLOT_MACHINE_PANEL_ID,
    SLOT_MACHINE_OVERVIEW_ID,
    CURRENT_PRIZE_OVERVIEW_ID,
    WON_PRIZE_OVERVIEW_ID,
    COINS_PER_ATTEMPT,
    EXTRA_COINS_PER_EXTRA_ATTEMPT
  )
  values (
    301,
    301,
    301,
    301,
    3011,
    null,
    1,
    1
  );


  update DSC_LOTTERY_PRIZE_CATEGORY
  set PRIZE_CATEGORY_IMAGE_ID = 10351,
      WON_PRIZE_CATEGORY_IMAGE_ID = 10352
  where LOTTERY_PRIZE_CATEGORY_ID = 10301;    

  update DSC_LOTTERY_PRIZE
  set PRIZE_IMAGE_ID = 10353,
      WON_PRIZE_IMAGE_ID = 10354
  where LOTTERY_PRIZE_ID = 103011;    


  commit;
end;


