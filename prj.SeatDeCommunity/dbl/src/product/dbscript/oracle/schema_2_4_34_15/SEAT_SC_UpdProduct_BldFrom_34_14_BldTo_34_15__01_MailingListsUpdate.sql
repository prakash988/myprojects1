/*
  Update mailing list

  (c) 2019 Baader Computer, Roman Kunovsky
*/

INSERT INTO dsy_mailing_list_item 
            (mailing_list_item_id, 
             mailing_list_id, 
             email, 
             create_date, 
             create_user_id, 
             change_date, 
             change_user_id) 
VALUES     ( s_dsy_mailing_list_item.NEXTVAL, 
            1000000, 
            'Christopher.Voigt@vwfs.com', 
            current_timestamp, 
            NULL, 
            NULL, 
            NULL ); 
            
commit; 