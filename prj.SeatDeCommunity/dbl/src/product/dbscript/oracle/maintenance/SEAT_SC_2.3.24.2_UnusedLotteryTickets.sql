select u.USER_ID, ule.won_lottery_tickets, ule.won_extra_lottery_tickets, uld.used_lottery_tickets, uld.used_extra_lottery_tickets, 
       ule.won_lottery_tickets -  coalesce(uld.used_lottery_tickets, 0) as lottery_tickets_diff,
       ule.won_extra_lottery_tickets -  coalesce(uld.used_extra_lottery_tickets, 0) as extra_lottery_tickets_diff
from DSY_USER u
     join (
       select le.SALESMAN_ID, sum(le.lottery_tickets) as won_lottery_tickets, sum(le.extra_lottery_tickets) as won_extra_lottery_tickets
       from DSC_LOTTERY_EVALUATION le 
       group by le.SALESMAN_ID
     ) ule on (u.USER_ID = ule.SALESMAN_ID) 
    left outer join (
       select ld.SALESMAN_ID, sum(ld.used_lottery_tickets) as used_lottery_tickets, sum(ld.extra_lottery_tickets) as used_extra_lottery_tickets
       from DSC_LOTTERY_DRAW ld 
       group by ld.SALESMAN_ID
     ) uld on (u.USER_ID = uld.SALESMAN_ID) 
where (ule.won_lottery_tickets -  coalesce(uld.used_lottery_tickets, 0) > 3) or (ule.won_extra_lottery_tickets -  coalesce(uld.used_extra_lottery_tickets, 0) <> 0)
order by 6 desc