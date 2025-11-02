/*
  This script generates new database objects

  (c) 2011 Baader Computer, Roman Kunovsky
*/



ALTER TABLE "DSC_TROPHY_STEP" drop constraint PRESENT_CHECK;

ALTER TABLE "DSC_TROPHY_STEP" rename column PRESENT_CODE to TROPHY_OVERLAY_IMAGE_CODE;

