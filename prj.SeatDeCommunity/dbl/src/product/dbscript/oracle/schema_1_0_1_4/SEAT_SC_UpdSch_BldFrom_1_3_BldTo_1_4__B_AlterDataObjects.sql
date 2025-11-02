/*
This script generates new database objects

(c) 2009 Baader Computer, Roman Kunovsky
*/

/* LSC_DEALER_GROUP_DEF */
alter table LSC_DEALER_GROUP_DEF modify DEALER_GROUP_NAME NVarchar2(100);

/* DSC_DEALER */
alter table DSC_DEALER add PARENT_DEALER_NUMBER NVarchar2(10) NULL;

/* DSC_CAR_REGISTRATION */
alter table DSC_CAR_REGISTRATION modify CAR_MODEL_NAME NVarchar2(100);
alter table DSC_CAR_REGISTRATION modify CAR_LINE_NAME NVarchar2(100);
alter table DSC_CAR_REGISTRATION add POINTS_ASSIGNED_MANUALLY Number(1,0) NULL;

update DSC_CAR_REGISTRATION set POINTS_ASSIGNED_MANUALLY = 0;

alter table DSC_CAR_REGISTRATION modify POINTS_ASSIGNED_MANUALLY Number(1,0) NOT NULL;

commit;

