select 
  null as "Anrede",
  u.FIRST_NAME as Vorname,
  u.LAST_NAME as Nachname,
  u.EMAIL as Email,	
  u.PORTAL_USER_ID as "Seat-User-ID",
  d.DEALER_NUMBER as "H‰ndler-Nummer",
  case s.SALESMAN_TYPE
    when 'R' then 'Verk‰ufer Einzelkunden'
    when 'W' then 'Verk‰ufer Groﬂkunden'
    when 'U' then 'Verk‰ufer Gebrauchtwagen'
  end as "Rolle"

from DSC_SALESMAN_AGREEMENT sa
     join LSC_AGREEMENT ag on (ag.AGREEMENT_ID = sa.AGREEMENT_ID)
     join DSY_SALESMAN s on (s.SALESMAN_ID = sa.SALESMAN_ID)
     join DSY_DEALER d on (d.DEALER_ID = s.DEALER_ID)
     join DSY_USER u on (s.SALESMAN_ID = u.USER_ID)
where ag.ACTIVE = 1
order by u.LAST_NAME, u.FIRST_NAME