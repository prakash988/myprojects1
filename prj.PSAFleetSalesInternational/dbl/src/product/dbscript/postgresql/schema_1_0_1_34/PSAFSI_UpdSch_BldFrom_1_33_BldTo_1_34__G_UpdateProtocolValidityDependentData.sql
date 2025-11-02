/*
  Updates France "market" 

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

update dpr_protocol_leaser pl
set valid_since = null, valid_until = null
from dpr_protocol p
where p.protocol_id = pl.protocol_id and pl.is_deleted = false and pl.valid_since = p.valid_since and pl.valid_until = p.valid_until;


update dpr_protocol_dealer_access pda
set valid_since = null, valid_until = null
from dpr_protocol p
where p.protocol_id = pda.protocol_id and pda.is_deleted = false and pda.valid_since = p.valid_since and pda.valid_until = p.valid_until;

commit;


