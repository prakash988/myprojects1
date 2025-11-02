/*
    Inserts the Mailing list communication notification type (DSY_MAILING_LIST) and the list of emails to be sent (DSY_MAILING_LIST_ITEM).
*/

declare

  v_mailingListId integer;
  v_userId Integer;
  type array_t is varray(1) of varchar2(100 BYTE);
  array array_t :=  array_t('sergiokriz@gmail.com');

begin

  v_mailingListId := S_DSY_MAILING_LIST.nextval;

  insert into DSY_MAILING_LIST (
    MAILING_LIST_ID,
    MAILING_LIST_CODE,
    CREATE_DATE,
    CREATE_USER_ID,
    CHANGE_DATE,
    CHANGE_USER_ID
  )

  values (
           v_mailingListId,
           'COMMUNITY_NOTIFICATION',
           CURRENT_TIMESTAMP,
           null,
           null,
           null
         );

  for i in 1..array.count loop
    insert into DSY_MAILING_LIST_ITEM (
      MAILING_LIST_ITEM_ID,
      MAILING_LIST_ID,
      EMAIL,
      CREATE_DATE,
      CREATE_USER_ID,
      CHANGE_DATE,
      CHANGE_USER_ID
    )
    values(
            S_DSY_MAILING_LIST_ITEM.nextval,
            v_mailingListId,
            array(i),
            CURRENT_TIMESTAMP,
            null,
            null,
            null
          );
  end loop;

  commit;
end;