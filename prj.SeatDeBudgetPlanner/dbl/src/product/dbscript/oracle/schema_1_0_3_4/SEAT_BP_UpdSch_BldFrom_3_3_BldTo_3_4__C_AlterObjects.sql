/**
 * Alter data objects
 * (c) 2010 Baader Computer, Roman Kunovsky
 */

alter table DPL_PS_SS_VALUE modify TOTAL_PRICE Number(20,2);

alter table DPL_SS_ASSISTENT_TOTAL_ITEM modify UPE Number(20,2);
alter table DPL_SS_ASSISTENT_TOTAL_ITEM modify PLANNED_TOTAL_PRICE Number(20,2);
alter table DPL_SS_ASSISTENT_TOTAL_ITEM modify PAYED_TOTAL_PRICE Number(20,2);
alter table DPL_SS_ASSISTENT_TOTAL_ITEM modify MAX_PRICE_PER_CAR Number(20,2);

alter table DPL_SS_ASSISTENT_ACTION_ITEM modify PAYED_TOTAL_PRICE Number(20,2);

alter table DPL_SS_AA_ITEM_HISTORY modify PAYED_TOTAL_PRICE Number(20,2);