/*
  Inserts the definition of the slot machine

  (c) 2017 Baader Computer, Simon Kohout
*/

/* DSC_SLOT_MACHINE_INFO.WINNING_SM_IMAGE_ID */
update dre_responsive_image set height=25, width=95 where responsive_image_id=30101;

/* START BUTTON */
update dre_responsive_image set height=54, width=128 where responsive_image_id=30111;
update dre_responsive_image set height=54, width=128 where responsive_image_id=30112;
update dre_responsive_image set height=54, width=128 where responsive_image_id=30113;

/* EXTRA START BUTTON */
update dre_responsive_image set height=54, width=128 where responsive_image_id=30121;
update dre_responsive_image set height=54, width=128 where responsive_image_id=30122;
update dre_responsive_image set height=54, width=128 where responsive_image_id=30123;

/* STOP BUTTON */
update dre_responsive_image set height=54, width=128 where responsive_image_id=30131;
update dre_responsive_image set height=54, width=128 where responsive_image_id=30132;
update dre_responsive_image set height=54, width=128 where responsive_image_id=30133;

/* DSC_SLOT_MACHINE_PANEL.BACKGROUND_IMAGE_ID */
update dre_responsive_image set height=600, width=695 where responsive_image_id=30102;

/* DSC_SLOT_MACHINE_BOX.BACKGROUND_IMAGE_ID */
update dre_responsive_image set height=150, width=316 where responsive_image_id=30103;

/* DSC_SLOT_MACHINE_BOX.LEVER_IMAGE_ID */
update dre_responsive_image set height=176, width=50 where responsive_image_id=30104;

/* DSC_SLOT_MACHINE_BOX.LEVER_ANIMATION_ID */
update dre_responsive_image set height=176, width=50 where responsive_image_id=30105;

/* DSC_SLOT_MACHINE_OVERVIEW.BACKGROUND_IMAGE_ID */
update dre_responsive_image set height=400, width=505 where responsive_image_id=30106;

/* DRUM IMAGES */
update dre_responsive_image set height=85, width=65 where responsive_image_id=30141;
update dre_responsive_image set height=85, width=65 where responsive_image_id=30142;
update dre_responsive_image set height=85, width=65 where responsive_image_id=30143;
update dre_responsive_image set height=85, width=65 where responsive_image_id=30144;
update dre_responsive_image set height=85, width=65 where responsive_image_id=30145;
update dre_responsive_image set height=85, width=65 where responsive_image_id=30146;
update dre_responsive_image set height=85, width=65 where responsive_image_id=30147;
update dre_responsive_image set height=85, width=65 where responsive_image_id=30148;

/* Prizes/category */
update dre_responsive_image set height=400, width=810 where responsive_image_id=30151;
update dre_responsive_image set height=400, width=810 where responsive_image_id=30152;

update dre_responsive_image set height=218, width=300 where responsive_image_id=30153;
update dre_responsive_image set height=218, width=300 where responsive_image_id=30154;

update dsc_slot_machine_image set lottery_prize_category_id=null where slot_machine_image_id=30101;
update dsc_slot_machine_image set lottery_prize_category_id=30101 where slot_machine_image_id=30105;

  update DSC_LOTTERY_PRIZE_CATEGORY
  set PRIZE_CATEGORY_IMAGE_ID = 30151,
      WON_PRIZE_CATEGORY_IMAGE_ID = 30152
  where LOTTERY_PRIZE_CATEGORY_ID = 30101;    

  update DSC_LOTTERY_PRIZE
  set PRIZE_IMAGE_ID = 30153,
      WON_PRIZE_IMAGE_ID = 30154
  where LOTTERY_PRIZE_ID = 301011;   
  
  update dsc_slot_machine_overview set title=null where SLOT_MACHINE_OVERVIEW_ID=301;


commit;


