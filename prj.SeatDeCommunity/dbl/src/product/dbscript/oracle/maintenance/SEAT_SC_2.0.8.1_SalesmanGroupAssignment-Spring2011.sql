select u.PORTAL_USER_ID, u.LOGIN_NAME, u.FIRST_NAME, u.LAST_NAME, s.SEAT_NUMBER, s.SEAT_BANK_NUMBER, d.DEALER_NUMBER, d.DEALER_NAME, sgd.salesman_group_name 
from DSY_SALESMAN s
     join DSY_USER u on (u.USER_ID = s.SALESMAN_ID)
     join DSY_DEALER d on (d.DEALER_ID = s.DEALER_ID)
     left outer join DSC_SALESMAN_GROUP sg on (sg.salesman_id = s.salesman_id)
     left outer join DSC_SALESMAN_GROUP_DEF sgd on (sgd.salesman_group_def_id = sg.salesman_group_def_id)
where ((sgd.sale_evaluation_group_id is null) or (sgd.sale_evaluation_group_id in (2001, 2002)))
     