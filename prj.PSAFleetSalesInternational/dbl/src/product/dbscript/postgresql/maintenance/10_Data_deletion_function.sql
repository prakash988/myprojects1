/*
  Market data deletion
 
*/

begin transaction;


CREATE OR REPLACE FUNCTION delete_function(print_without_base_data boolean, market_id_param integer, market_mandant_id_param integer)RETURNS void
    LANGUAGE plpgsql AS
$func$
BEGIN

-- SALE

DELETE
from dsa_sale s
    USING lsy_market_mandant mm
where s.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

-- delete all dco_* entities that belong to market_id=3
-- contact_category has market. contact has category. The rest has contact.
-- Only contact_person does not. Therefore it is not deleted

DELETE
from dco_contact_protocol cp
    using dco_contact c, dco_contact_category cc
where cp.contact_id = c.contact_id
  and c.contact_category_id = cc.contact_category_id
  and cc.market_id = market_id_param;

DELETE
from dco_contact_document cd
    using dco_contact c, dco_contact_category cc
where cd.contact_id = c.contact_id
  and c.contact_category_id = cc.contact_category_id
  and cc.market_id = market_id_param;

DELETE
from dco_contact_participant cp
    using dco_contact c, dco_contact_category cc
where cp.contact_id = c.contact_id
  and c.contact_category_id = cc.contact_category_id
  and cc.market_id = market_id_param;

DELETE
from dco_contact c
    USING dco_contact_category cc
where c.contact_category_id = cc.contact_category_id
  and cc.market_id = market_id_param;

-- eca_external_car_model

UPDATE eca_external_car_model ecm
set last_external_export_log_id = NULL
from lca_car_model cm, lsy_market_mandant mm
where ecm.car_model_id = cm.car_model_id
  and cm.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from eca_external_car_model_log ecml
    USING eca_external_car_model ecm, lca_car_model cm, lsy_market_mandant mm
where ecml.external_car_model_id = ecm.external_car_model_id
  and ecm.car_model_id = cm.car_model_id
  and cm.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

delete
from eca_external_car_model ecm
    using lca_car_model cm, lsy_market_mandant mm
where ecm.car_model_id = cm.car_model_id
  and cm.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

-- epr_external_protocol

-- first delete the references to log so that we can delete this and then the log
UPDATE epr_external_protocol_leaser epl
set last_external_export_log_id = NULL
from dpr_protocol_leaser pl, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where epl.protocol_leaser_id = pl.protocol_leaser_id
  and pl.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

-- todo protocol leaser also has a relation to customer
DELETE
from epr_external_protocol_leaser_log epll
    USING epr_external_protocol_leaser epl, dpr_protocol_leaser pl, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where epll.external_protocol_leaser_id = epl.external_protocol_leaser_id
  and epl.protocol_leaser_id = pl.protocol_leaser_id
  and pl.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from epr_external_protocol_leaser epl
    USING dpr_protocol_leaser pl, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where epl.protocol_leaser_id = pl.protocol_leaser_id
  and pl.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

UPDATE epr_external_protocol ep
set last_external_export_log_id = NULL
from dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where ep.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from epr_external_protocol_log epl
    USING epr_external_protocol ep, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where epl.external_protocol_id = ep.external_protocol_id
  and ep.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from epr_external_protocol ep
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where ep.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

-- todo?
-- not deleting depending on protocol car model's car model and base condition car model
UPDATE epr_external_protocol_car_model epcm
set last_external_export_log_id = NULL
from dpr_protocol_car_model pcm, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where epcm.protocol_car_model_id = pcm.protocol_car_model_id
  and pcm.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from epr_external_protocol_car_model_log epl
    USING epr_external_protocol_car_model epcm, dpr_protocol_car_model pcm, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where epl.external_protocol_car_model_id = epcm.external_protocol_car_model_id
  and epcm.protocol_car_model_id = pcm.protocol_car_model_id
  and pcm.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from epr_external_protocol_car_model epcm
    USING dpr_protocol_car_model pcm, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where epcm.protocol_car_model_id = pcm.protocol_car_model_id
  and pcm.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

UPDATE epr_external_protocol_promo_code eppc
set last_external_export_log_id = NULL
from dpr_protocol_promo_code ppc, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where eppc.protocol_promo_code_id = ppc.protocol_promo_code_id
  and ppc.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from epr_external_protocol_promo_code_log eppcl
    USING epr_external_protocol_promo_code eppc, dpr_protocol_promo_code ppc, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where eppcl.external_protocol_promo_code_id = eppc.external_protocol_promo_code_id
  and eppc.protocol_promo_code_id = ppc.protocol_promo_code_id
  and ppc.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from epr_external_protocol_promo_code eppc
    USING dpr_protocol_promo_code ppc, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where eppc.protocol_promo_code_id = ppc.protocol_promo_code_id
  and ppc.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

UPDATE epr_external_protocol_dealer_access epda
set last_external_export_log_id = NULL
from dpr_protocol_dealer_access pda, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where epda.protocol_dealer_access_id = pda.protocol_dealer_access_id
  and pda.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from epr_external_protocol_dealer_access_log epdal
    USING epr_external_protocol_dealer_access epda, dpr_protocol_dealer_access pda, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where epdal.external_protocol_dealer_access_id = epda.external_protocol_dealer_access_id
  and epda.protocol_dealer_access_id = pda.protocol_dealer_access_id
  and pda.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from epr_external_protocol_dealer_access epda
    USING dpr_protocol_dealer_access pda, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where epda.protocol_dealer_access_id = pda.protocol_dealer_access_id
  and pda.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);


-- dpr_*

-- deleted depending on protocol, protocol car model, protocol base condition car model
DELETE
from dpr_protocol_customer_subsidiary_access pcsa
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pcsa.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_car_model_trn pcmt
    USING dpr_protocol_base_condition_car_model pbccm, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pcmt.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id
  and pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_car_model_trn pcmt
    USING dpr_protocol_car_model pcm, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pcmt.protocol_car_model_id = pcm.protocol_car_model_id
  and pcm.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_car_model_trn pcmt
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pcmt.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);
  
---------------------------------IF--------------------------------------------------------

if print_without_base_data then

DELETE
from dpr_protocol_base_condition_car_model_bonus pbccmb
	USING dpr_protocol_base_condition_car_model pbccm, lca_car_model cm, lsy_market_mandant mm
where pbccmb.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id
  and pbccm.protocol_id is not null
  and pbccm.car_model_id = cm.car_model_id
  and cm.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

ELSE ----------------------------ELSE-------------------------------------------------------------

DELETE
from dpr_protocol_base_condition_volume_bonus pbcvb
    USING dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pbcvb.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_base_condition_volume_bonus pbcvb
    USING dpr_protocol_base_condition pbc, lca_car_model_set cms, lsy_market_mandant mm
where pbcvb.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.car_model_set_id = cms.car_model_set_id
  and cms.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_base_condition_special_bonus pbcsb
    USING dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pbcsb.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_base_condition_special_bonus pbcsb
    USING dpr_protocol_base_condition pbc, lca_car_model_set cms, lsy_market_mandant mm
where pbcsb.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.car_model_set_id = cms.car_model_set_id
  and cms.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

-- also has promo code but is not deleted depending on it
DELETE
from dpr_protocol_base_condition_promo_code pbcpc
    USING dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_base_condition_promo_code pbcpc
    USING dpr_protocol_base_condition pbc, lca_car_model_set cms, lsy_market_mandant mm
where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.car_model_set_id = cms.car_model_set_id
  and cms.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_base_condition_car_model_bonus pbccmb
    USING dpr_protocol_base_condition_car_model pbccm, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pbccmb.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id
  and pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_base_condition_car_model_bonus pbccmb
    USING dpr_protocol_base_condition_car_model pbccm, dpr_protocol_base_condition pbc, lca_car_model_set cms, lsy_market_mandant mm
where pbccmb.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id
  and pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.car_model_set_id = cms.car_model_set_id
  and cms.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_base_condition_car_model_bonus pbccmb
    USING dpr_protocol_base_condition_car_model pbccm, lca_car_model cm, lsy_market_mandant mm
where pbccmb.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id
  and pbccm.car_model_id = cm.car_model_id
  and cm.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

END if;

--------------------------------END---------------------------------------------------------

-- not deleting depending on protocol car model and base condition car model
DELETE
from dpr_protocol_car_model_history pcmh
    USING dpr_protocol_car_model pcm, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pcmh.protocol_car_model_id = pcm.protocol_car_model_id
  and p.protocol_id = pcm.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_request_car_model prcm
    USING dpr_protocol_request pr, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where prcm.protocol_request_id = pr.protocol_request_id
  and pr.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_car_model pcm
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pcm.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_car_model pcm
    USING dpr_protocol_base_condition_car_model pbccm, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pcm.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id
  and pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_car_model pcm
    USING dpr_protocol_base_condition_car_model pbccm, dpr_protocol_base_condition pbc, lca_car_model_set cms, lsy_market_mandant mm
where pcm.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id
  and pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.car_model_set_id = cms.car_model_set_id
  and cms.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_car_model pcm
    USING dpr_protocol_base_condition_car_model pbccm, lca_car_model cm, lsy_market_mandant mm
where pcm.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id
  and pbccm.car_model_id = cm.car_model_id
  and cm.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

---------------------------------IF--------------------------------------------------------

if print_without_base_data then

DELETE
from dpr_protocol_base_condition_car_model pbccm
    USING dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbccm.protocol_id is not null
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

ELSE ----------------------------ELSE-------------------------------------------------------------

--it also has contract period but is not deleted depending on them
DELETE
from dpr_protocol_base_condition_car_model pbccm
    USING dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_base_condition_car_model pbccm
    USING dpr_protocol_base_condition pbc, lca_car_model_set cms, lsy_market_mandant mm
where pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.car_model_set_id = cms.car_model_set_id
  and cms.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_base_condition_car_model pbccm
    USING lca_car_model cm, lsy_market_mandant mm
where pbccm.car_model_id = cm.car_model_id
  and cm.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_type_user_role ptur
    USING dpr_protocol_type pt, lsy_market_mandant mm
where ptur.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_type_report ptr
    USING dpr_protocol_type pt, lsy_market_mandant mm
where ptr.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_number_sequence pns
    USING lsy_market_mandant mm
where pns.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

END if;

--------------------------------END---------------------------------------------------------

DELETE
from dpr_protocol_promo_code ppc
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where ppc.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_benefit_history pbh
    USING dpr_protocol_history ph, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pbh.protocol_history_id = ph.protocol_history_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_benefit pb
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pb.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_leaser_history plh
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, dpr_protocol_history ph, lsy_market_mandant mm
where plh.protocol_history_id = ph.protocol_history_id
  and ph.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_leaser pl
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pl.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_dealer_access_history pdah
    USING dpr_protocol_history ph, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pdah.protocol_history_id = ph.protocol_history_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_dealer_access pda
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pda.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_promo_code_history ppch
    USING dpr_protocol p, dpr_protocol_history ph, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where ppch.protocol_history_id = ph.protocol_history_id
  and ph.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

update dpr_protocol p
set last_protocol_history_id = null
from dpr_protocol_history ph, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_history ph
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where ph.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_request_solicitation prs
    USING dpr_protocol_request pr, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where prs.protocol_request_id = pr.protocol_request_id
  and pr.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_request_dealer_person prdp
    USING dpr_protocol_request pr, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where prdp.protocol_request_id = pr.protocol_request_id
  and pr.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_request_contact_person prcp
    USING dpr_protocol_request pr, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where prcp.protocol_request_id = pr.protocol_request_id
  and pr.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_request_car_pool prcp
    USING dpr_protocol_request_car_pool_profile prcpp, dpr_protocol_request pr, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where prcp.protocol_request_car_pool_profile_id = prcpp.protocol_request_car_pool_profile_id
  and prcpp.protocol_request_id = pr.protocol_request_id
  and pr.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_request_car_pool_profile prcpp
    USING dpr_protocol_request pr, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where prcpp.protocol_request_id = pr.protocol_request_id
  and pr.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_request pr
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pr.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);


DELETE
from dpr_protocol_trn pt
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt2, lsy_market_mandant mm
where pt.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt2.protocol_type_id
  and pt2.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);


DELETE
from dcu_customer_protocol_statistics cps
	USING lsy_market_mandant mm
where cps.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE 
from dcu_customer_report_document_item crdi
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where crdi.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

-- not deleting depending on protocol base condition
DELETE
from dpr_protocol p
    USING dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

---------------------------------IF--------------------------------------------------------

if print_without_base_data then

ELSE ----------------------------ELSE-------------------------------------------------------------

DELETE
from dpr_protocol_base_condition_promo_code_history pbcpch
    USING dpr_protocol_base_condition_history pbch, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pbcpch.protocol_base_condition_history_id = pbch.protocol_base_condition_history_id 
  and pbch.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);
  
-- not deleting depending on protocol base condition and car model set
DELETE
from dpr_protocol_base_condition_history pbcs
    USING dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pbcs.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_base_condition pbc
    USING dpr_protocol_type pt, lsy_market_mandant mm
where pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_type_user_role ptur
    USING dpr_protocol_type pt, lsy_market_mandant mm
where ptur.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_type_report ptr
    USING dpr_protocol_type pt, lsy_market_mandant mm
where ptr.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_protocol_type pt
    USING lsy_market_mandant mm
where pt.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_promo_code_history pch
    USING dpr_promo_code pc, lsy_market_mandant mm
where pch.promo_code_id = pc.promo_code_id
  and pc.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dpr_promo_code pc
    USING lsy_market_mandant mm
where pc.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

-- lca_*car_model*

-- not deleting the ones that have the car model connected to the market with id=3
DELETE
from lca_car_model_set_item cmsi
    USING lca_car_model_set cms, lsy_market_mandant mm
where cmsi.car_model_set_id = cms.car_model_set_id
  and cms.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from lca_car_model_set cms
    USING lsy_market_mandant mm
where cms.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from lca_car_model_attribute cma
    USING lca_car_model cm, lsy_market_mandant mm
where cma.car_model_id = cm.car_model_id
  and cm.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from lca_calculated_car_model_attribute_conditions ccmac
    USING lca_car_model cm, lsy_market_mandant mm
where ccmac.car_model_id = cm.car_model_id
  and cm.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from lca_car_model_attribute_history cmah
    USING lca_car_model cm, lsy_market_mandant mm, lca_car_model_history cmh
where cmah.car_model_history_id = cmh.car_model_history_id
  and cmh.car_model_id = cm.car_model_id
  and cm.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from lca_car_model_history cmh
    USING lca_car_model cm, lsy_market_mandant mm
where cmh.car_model_id = cm.car_model_id
  and cm.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from lca_car_model cm
    USING lsy_market_mandant mm
where cm.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

END if;

--------------------------------END---------------------------------------------------------

--ecu_external_customer*

update ecu_external_customer_person ecp
set last_external_export_log_id = NULL
    from lsy_market_mandant mm
where ecp.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from ecu_external_customer_person_log ecpl
    USING ecu_external_customer_person ecp, lsy_market_mandant mm
where ecpl.external_customer_person_id = ecp.external_customer_person_id
  and ecp.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from ecu_external_customer_person ecp
    USING lsy_market_mandant mm
where ecp.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

update ecu_external_customer ec
set last_external_export_log_id = null
    from lsy_market_mandant mm
where ec.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from ecu_external_customer_log ecl
    USING ecu_external_customer ec, lsy_market_mandant mm
where ecl.external_customer_id = ec.external_customer_id
  and ec.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from ecu_external_customer ec
    USING lsy_market_mandant mm
where ec.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

update ecu_external_customer_leaser ecl
set last_external_export_log_id = null
from dcu_customer_leaser cl, lsy_market_mandant mm
where ecl.customer_leaser_id = cl.customer_leaser_id
  and cl.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from ecu_external_customer_leaser_log ecll
    USING ecu_external_customer_leaser ecl, dcu_customer_leaser cl, lsy_market_mandant mm
where ecll.external_customer_leaser_id = ecl.external_customer_leaser_id
  and ecl.customer_leaser_id = cl.customer_leaser_id
  and cl.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

delete
from ecu_external_customer_leaser ecl
    using dcu_customer_leaser cl, lsy_market_mandant mm
where ecl.customer_leaser_id = cl.customer_leaser_id
  and cl.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);


-- dcu_*

DELETE
from dcu_customer_user cu
    USING dcu_customer c
where cu.customer_id = c.customer_id
  and c.market_id = market_id_param;

-- deleted depending on customer, customer person and customer selection
DELETE
from dcu_customer_selection_member csm
    USING dcu_customer_person cp, dcu_customer cu
where csm.customer_person_id = cp.customer_person_id
  and cp.customer_id = cu.customer_id
  and cu.market_id = market_id_param;

DELETE
from dcu_customer_selection_member csm
    USING dcu_customer cu
where csm.customer_id = cu.customer_id
  and cu.market_id = market_id_param;

DELETE
from dcu_customer_selection_member csm
    USING dcu_customer_selection cs
where csm.customer_selection_id = cs.customer_selection_id
  and cs.market_id = market_id_param;

DELETE
from dcu_customer_selection cs
where cs.market_id = market_id_param;

DELETE
from dcu_customer_sales_target cst
    USING dcu_customer cu
where cst.customer_id = cu.customer_id
  and cu.market_id = market_id_param;

-- not deleting the ones depending on sales area with market_id=3.
-- not deleting the ones with marketMandant with market_id=3 because it should
-- be the same as the one on the customer
DELETE
from dcu_customer_sales_area csa
    USING lsy_market_mandant mm
where csa.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

-- removing depending on the customer AND on the market mandant
DELETE
from dcu_customer_rrdi_number crn
    USING lsy_market_mandant mm
where crn.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dcu_customer_rrdi_number crn
    USING dcu_customer cu
where crn.customer_id = cu.customer_id
  and cu.market_id = market_id_param;

DELETE
from dcu_customer_relation cr
    USING dcu_customer cu
where cr.master_customer_id = cu.customer_id
  and cu.market_id = market_id_param;

DELETE
from dcu_customer_car_pool_profile_leaser ccppl 
    USING dcu_customer_car_pool_profile ccpp, dcu_customer cu
where ccppl.customer_car_pool_profile_id = ccpp.customer_car_pool_profile_id
  and ccpp.customer_id = cu.customer_id
  and cu.market_id = market_id_param;

DELETE
from dcu_customer_person_responsible_person cprp
    USING dcu_customer_person cp, dcu_customer cu
where cprp.customer_person_id = cp.customer_person_id
  and cp.customer_id = cu.customer_id
  and cu.market_id = market_id_param;

DELETE
from dcu_customer_person_opt_in_email cpoie
    USING dcu_customer_person cp, dcu_customer cu
where cpoie.customer_person_id = cp.customer_person_id
  and cp.customer_id = cu.customer_id
  and cu.market_id = market_id_param;

DELETE
from dcu_customer_person_interest cpi
    USING lcu_customer_interest_group cig, lcu_customer_interest ci, dcu_customer cu
where cpi.customer_interest_id = ci.customer_interest_id
  and ci.customer_interest_group_id = cig.customer_interest_group_id
  and cig.market_id = market_id_param;

DELETE
from dcu_customer_person_interest cpi
    USING dcu_customer_person cp, dcu_customer cu
where cpi.customer_person_id = cp.customer_person_id
  and cp.customer_id = cu.customer_id
  and cu.market_id = market_id_param;

UPDATE dcu_customer_person cp
set last_consent_to_personal_data_processing_id = NULL
from dcu_customer cu
where cp.customer_id = cu.customer_id
  and cu.market_id = market_id_param;

DELETE
from dcu_consent_to_personal_data_processing ctpdp
    USING dcu_customer_person cp, dcu_customer cu
where ctpdp.customer_person_id = cp.customer_person_id
  and cp.customer_id = cu.customer_id
  and cu.market_id = market_id_param;

DELETE
from dcu_customer_person cp
    USING dcu_customer cu
where cp.customer_id = cu.customer_id
  and cu.market_id = market_id_param;


-- not deleting depending on leaser customer
DELETE
from dcu_customer_leaser cl
    USING dcu_customer cu
where cl.customer_id = cu.customer_id
  and cu.market_id = market_id_param;

DELETE
from dcu_customer_leaser cl
    USING lsy_market_mandant mm
where cl.market_mandant_id = mm.market_mandant_id
  and (mm.market_id = market_id_param or mm.market_mandant_id = market_mandant_id_param);

DELETE
from dcu_customer_document cd
    USING dcu_customer cu
where cd.customer_id = cu.customer_id
  and cu.market_id = market_id_param;

DELETE
from dcu_customer_report_document crd
    USING dcu_customer cu
where crd.customer_id = cu.customer_id
  and cu.market_id = market_id_param;


DELETE
from dcu_customer_customer_interest cci
    USING dcu_customer cu
where cci.customer_id = cu.customer_id
  and cu.market_id = market_id_param;

DELETE
from dcu_customer_car_pool ccp
    USING dcu_customer_car_pool_profile ccpp, dcu_customer cu
where ccp.customer_car_pool_profile_id = ccpp.customer_car_pool_profile_id
  and ccpp.customer_id = cu.customer_id
  and cu.market_id = market_id_param;

DELETE
from dcu_customer_car_pool_profile ccpp
    USING dcu_customer cu
where ccpp.customer_id = cu.customer_id
  and cu.market_id = market_id_param;

DELETE
from dcu_customer_number_sequence cns
where cns.market_id = market_id_param;

DELETE
from dcu_customer c
where c.market_id = market_id_param;

-- todo dre_document, dre_resource_date - the records can be deleted when the relations to the "business entities" are lost

END
$func$;

rollback;

