
begin transaction;

-- SALE

DELETE
from dsa_sale s
    USING lsy_market_mandant mm
where s.market_mandant_id in (31, 32, 33);

-- delete all dco_* entities that belong to market_mandant_id=31
-- contact_category has market. contact has category. The rest has contact.
-- Only contact_person does not. Therefore it is not deleted

-- eca_external_car_model

UPDATE eca_external_car_model ecm
set last_external_export_log_id = NULL
from lca_car_model cm
where ecm.car_model_id = cm.car_model_id
  and cm.market_mandant_id in (31, 32, 33);

DELETE
from eca_external_car_model_log ecml
    USING eca_external_car_model ecm, lca_car_model cm
where ecml.external_car_model_id = ecm.external_car_model_id
  and ecm.car_model_id = cm.car_model_id
  and cm.market_mandant_id in (31, 32, 33);

delete
from eca_external_car_model ecm
    using lca_car_model cm
where ecm.car_model_id = cm.car_model_id
  and cm.market_mandant_id in (31, 32, 33);

-- epr_external_protocol

-- first delete the references to log so that we can delete this and then the log
UPDATE epr_external_protocol_leaser epl
set last_external_export_log_id = NULL
from dpr_protocol_leaser pl, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where epl.protocol_leaser_id = pl.protocol_leaser_id
  and pl.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

-- todo protocol leaser also has a relation to customer
DELETE
from epr_external_protocol_leaser_log epll
    USING epr_external_protocol_leaser epl, dpr_protocol_leaser pl, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where epll.external_protocol_leaser_id = epl.external_protocol_leaser_id
  and epl.protocol_leaser_id = pl.protocol_leaser_id
  and pl.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from epr_external_protocol_leaser epl
    USING dpr_protocol_leaser pl, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where epl.protocol_leaser_id = pl.protocol_leaser_id
  and pl.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

UPDATE epr_external_protocol ep
set last_external_export_log_id = NULL
from dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where ep.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from epr_external_protocol_log epl
    USING epr_external_protocol ep, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where epl.external_protocol_id = ep.external_protocol_id
  and ep.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from epr_external_protocol ep
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where ep.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

-- todo?
-- not deleting depending on protocol car model's car model and base condition car model
UPDATE epr_external_protocol_car_model epcm
set last_external_export_log_id = NULL
from dpr_protocol_car_model pcm, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where epcm.protocol_car_model_id = pcm.protocol_car_model_id
  and pcm.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from epr_external_protocol_car_model_log epl
    USING epr_external_protocol_car_model epcm, dpr_protocol_car_model pcm, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where epl.external_protocol_car_model_id = epcm.external_protocol_car_model_id
  and epcm.protocol_car_model_id = pcm.protocol_car_model_id
  and pcm.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from epr_external_protocol_car_model epcm
    USING dpr_protocol_car_model pcm, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where epcm.protocol_car_model_id = pcm.protocol_car_model_id
  and pcm.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

UPDATE epr_external_protocol_promo_code eppc
set last_external_export_log_id = NULL
from dpr_protocol_promo_code ppc, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where eppc.protocol_promo_code_id = ppc.protocol_promo_code_id
  and ppc.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from epr_external_protocol_promo_code_log eppcl
    USING epr_external_protocol_promo_code eppc, dpr_protocol_promo_code ppc, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where eppcl.external_protocol_promo_code_id = eppc.external_protocol_promo_code_id
  and eppc.protocol_promo_code_id = ppc.protocol_promo_code_id
  and ppc.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from epr_external_protocol_promo_code eppc
    USING dpr_protocol_promo_code ppc, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where eppc.protocol_promo_code_id = ppc.protocol_promo_code_id
  and ppc.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

UPDATE epr_external_protocol_dealer_access epda
set last_external_export_log_id = NULL
from dpr_protocol_dealer_access pda, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where epda.protocol_dealer_access_id = pda.protocol_dealer_access_id
  and pda.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from epr_external_protocol_dealer_access_log epdal
    USING epr_external_protocol_dealer_access epda, dpr_protocol_dealer_access pda, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where epdal.external_protocol_dealer_access_id = epda.external_protocol_dealer_access_id
  and epda.protocol_dealer_access_id = pda.protocol_dealer_access_id
  and pda.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from epr_external_protocol_dealer_access epda
    USING dpr_protocol_dealer_access pda, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where epda.protocol_dealer_access_id = pda.protocol_dealer_access_id
  and pda.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);


-- dpr_*

-- deleted depending on protocol, protocol car model, protocol base condition car model
DELETE
from dpr_protocol_customer_subsidiary_access pcsa
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where pcsa.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_car_model_trn pcmt
    USING dpr_protocol_base_condition_car_model pbccm, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where pcmt.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id
  and pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_car_model_trn pcmt
    USING dpr_protocol_car_model pcm, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where pcmt.protocol_car_model_id = pcm.protocol_car_model_id
  and pcm.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_car_model_trn pcmt
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where pcmt.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_base_condition_volume_bonus pbcvb
    USING dpr_protocol_base_condition pbc, dpr_protocol_type pt
where pbcvb.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_base_condition_volume_bonus pbcvb
    USING dpr_protocol_base_condition pbc, lca_car_model_set cms
where pbcvb.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.car_model_set_id = cms.car_model_set_id
  and cms.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_base_condition_special_bonus pbcsb
    USING dpr_protocol_base_condition pbc, dpr_protocol_type pt
where pbcsb.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_base_condition_special_bonus pbcsb
    USING dpr_protocol_base_condition pbc, lca_car_model_set cms
where pbcsb.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.car_model_set_id = cms.car_model_set_id
  and cms.market_mandant_id in (31, 32, 33);

-- also has promo code but is not deleted depending on it
DELETE
from dpr_protocol_base_condition_promo_code pbcpc
    USING dpr_protocol_base_condition pbc, dpr_protocol_type pt
where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_base_condition_promo_code pbcpc
    USING dpr_protocol_base_condition pbc, lca_car_model_set cms
where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.car_model_set_id = cms.car_model_set_id
  and cms.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_base_condition_car_model_bonus pbccmb
    USING dpr_protocol_base_condition_car_model pbccm, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where pbccmb.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id
  and pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_base_condition_car_model_bonus pbccmb
    USING dpr_protocol_base_condition_car_model pbccm, dpr_protocol_base_condition pbc, lca_car_model_set cms
where pbccmb.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id
  and pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.car_model_set_id = cms.car_model_set_id
  and cms.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_base_condition_car_model_bonus pbccmb
    USING dpr_protocol_base_condition_car_model pbccm, lca_car_model cm
where pbccmb.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id
  and pbccm.car_model_id = cm.car_model_id
  and cm.market_mandant_id in (31, 32, 33);

-- not deleting depending on protocol car model and base condition car model
DELETE
from dpr_protocol_request_car_model prcm
    USING dpr_protocol_request pr, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where prcm.protocol_request_id = pr.protocol_request_id
  and pr.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_car_model_history pcmh
    USING dpr_protocol_car_model pcm, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where pcmh.protocol_car_model_id = pcm.protocol_car_model_id
  and p.protocol_id = pcm.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_car_model pcm
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where pcm.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_car_model pcm
    USING dpr_protocol_base_condition_car_model pbccm, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where pcm.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id
  and pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_car_model pcm
    USING dpr_protocol_base_condition_car_model pbccm, dpr_protocol_base_condition pbc, lca_car_model_set cms
where pcm.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id
  and pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.car_model_set_id = cms.car_model_set_id
  and cms.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_car_model pcm
    USING dpr_protocol_base_condition_car_model pbccm, lca_car_model cm
where pcm.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id
  and pbccm.car_model_id = cm.car_model_id
  and cm.market_mandant_id in (31, 32, 33);

--it also has contract period but is not deleted depending on them
DELETE
from dpr_protocol_base_condition_car_model pbccm
    USING dpr_protocol_base_condition pbc, dpr_protocol_type pt
where pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_base_condition_car_model pbccm
    USING dpr_protocol_base_condition pbc, lca_car_model_set cms
where pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.car_model_set_id = cms.car_model_set_id
  and cms.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_base_condition_car_model pbccm
    USING lca_car_model cm
where pbccm.car_model_id = cm.car_model_id
  and cm.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_type_user_role ptur
    USING dpr_protocol_type pt
where ptur.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_type_report ptr
    USING dpr_protocol_type pt
where ptr.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_promo_code ppc
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where ppc.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_number_sequence pns
where pns.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_benefit_history pdah
    USING dpr_protocol_history ph, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where pdah.protocol_history_id = ph.protocol_history_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_benefit pda
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where pda.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_leaser_history plh
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, dpr_protocol_history ph
where plh.protocol_history_id = ph.protocol_history_id
  and ph.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_leaser pl
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where pl.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_dealer_access_history pdah
    USING dpr_protocol_history ph, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where pdah.protocol_history_id = ph.protocol_history_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_dealer_access pda
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where pda.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_promo_code_history ppch
    USING dpr_protocol p, dpr_protocol_history ph, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where ppch.protocol_history_id = ph.protocol_history_id
  and ph.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

update dpr_protocol p
set last_protocol_history_id = null
from dpr_protocol_history ph, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_history ph
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where ph.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_request_solicitation prs
    USING dpr_protocol_request pr, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where prs.protocol_request_id = pr.protocol_request_id
  and pr.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_request_dealer_person prdp
    USING dpr_protocol_request pr, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where prdp.protocol_request_id = pr.protocol_request_id
  and pr.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_request_contact_person prcp
    USING dpr_protocol_request pr, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where prcp.protocol_request_id = pr.protocol_request_id
  and pr.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_request_car_pool prcp
    USING dpr_protocol_request_car_pool_profile prcpp, dpr_protocol_request pr, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where prcp.protocol_request_car_pool_profile_id = prcpp.protocol_request_car_pool_profile_id
  and prcpp.protocol_request_id = pr.protocol_request_id
  and pr.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_request_car_pool_profile prcpp
    USING dpr_protocol_request pr, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where prcpp.protocol_request_id = pr.protocol_request_id
  and pr.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_request pr
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where pr.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);


DELETE
from dpr_protocol_trn pt
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt2
where pt.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt2.protocol_type_id
  and pt2.market_mandant_id in (31, 32, 33);

DELETE
from dcu_customer_protocol_statistics cps
where cps.market_mandant_id in (31, 32, 33);

DELETE 
from dcu_customer_report_document_item crdi
     USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt2
where crdi.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt2.protocol_type_id
  and pt2.market_mandant_id in (31, 32, 33); 
  
-- not deleting depending on protocol base condition
DELETE
from dpr_protocol p
    USING dpr_protocol_base_condition pbc, dpr_protocol_type pt
where p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_base_condition_promo_code_history pbcpch
    USING dpr_protocol_base_condition_history pbch, dpr_protocol_base_condition pbc, dpr_protocol_type pt
where pbcpch.protocol_base_condition_history_id = pbch.protocol_base_condition_history_id 
  and pbch.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);  
  
-- not deleting depending on protocol base condition and car model set
DELETE
from dpr_protocol_base_condition_history pbcs
    USING dpr_protocol_base_condition pbc, dpr_protocol_type pt
where pbcs.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_base_condition pbc
    USING dpr_protocol_type pt
where pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_type_user_role ptur
    USING dpr_protocol_type pt
where ptur.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_type_report ptr
    USING dpr_protocol_type pt
where ptr.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_protocol_type pt
where pt.market_mandant_id in (31, 32, 33);

DELETE
from dpr_promo_code_history pch
    USING dpr_promo_code pc
where pch.promo_code_id = pc.promo_code_id
  and pc.market_mandant_id in (31, 32, 33);

DELETE
from dpr_promo_code pc
where pc.market_mandant_id in (31, 32, 33);


-- lca_*car_model*

-- not deleting the ones that have the car model connected to the market mandant with id=31
DELETE
from lca_car_model_set_item cmsi
    USING lca_car_model_set cms
where cmsi.car_model_set_id = cms.car_model_set_id
  and cms.market_mandant_id in (31, 32, 33);

DELETE
from lca_car_model_set cms
where cms.market_mandant_id in (31, 32, 33);

DELETE
from lca_car_model_attribute cma
    USING lca_car_model cm
where cma.car_model_id = cm.car_model_id
  and cm.market_mandant_id in (31, 32, 33);

DELETE
from lca_calculated_car_model_attribute_conditions ccmac
    USING lca_car_model cm
where ccmac.car_model_id = cm.car_model_id
  and cm.market_mandant_id in (31, 32, 33);

DELETE
from lca_car_model_attribute_history cmah
    USING lca_car_model cm, lsy_market_mandant mm, lca_car_model_history cmh
where cmah.car_model_history_id = cmh.car_model_history_id
  and cmh.car_model_id = cm.car_model_id
  and cm.market_mandant_id in (31, 32, 33);

DELETE
from lca_car_model_history cmh
    USING lca_car_model cm, lsy_market_mandant mm
where cmh.car_model_id = cm.car_model_id
  and cm.market_mandant_id in (31, 32, 33);

DELETE
from lca_car_model cm
where cm.market_mandant_id in (31, 32, 33);

--ecu_external_customer*

update ecu_external_customer_person ecp
set last_external_export_log_id = NULL
where ecp.market_mandant_id in (31, 32, 33);

DELETE
from ecu_external_customer_person_log ecpl
    USING ecu_external_customer_person ecp
where ecpl.external_customer_person_id = ecp.external_customer_person_id
  and ecp.market_mandant_id in (31, 32, 33);

DELETE
from ecu_external_customer_person ecp
where ecp.market_mandant_id in (31, 32, 33);

update ecu_external_customer ec
set last_external_export_log_id = null
where ec.market_mandant_id in (31, 32, 33);

DELETE
from ecu_external_customer_log ecl
    USING ecu_external_customer ec
where ecl.external_customer_id = ec.external_customer_id
  and ec.market_mandant_id in (31, 32, 33);

DELETE
from ecu_external_customer ec
where ec.market_mandant_id in (31, 32, 33);

update ecu_external_customer_leaser ecl
set last_external_export_log_id = null
from dcu_customer_leaser cl
where ecl.customer_leaser_id = cl.customer_leaser_id
  and cl.market_mandant_id in (31, 32, 33);

DELETE
from ecu_external_customer_leaser_log ecll
    USING ecu_external_customer_leaser ecl, dcu_customer_leaser cl
where ecll.external_customer_leaser_id = ecl.external_customer_leaser_id
  and ecl.customer_leaser_id = cl.customer_leaser_id
  and cl.market_mandant_id in (31, 32, 33);

delete
from ecu_external_customer_leaser ecl
    using dcu_customer_leaser cl
where ecl.customer_leaser_id = cl.customer_leaser_id
  and cl.market_mandant_id in (31, 32, 33);

-- not deleting the ones depending on sales area with market_mandant_id=31.
-- not deleting the ones with marketMandant with market_mandant_id=31 because it should
-- be the same as the one on the customer
DELETE
from dcu_customer_sales_area csa
where csa.market_mandant_id in (31, 32, 33);

-- removing depending on the customer AND on the market mandant
DELETE
from dcu_customer_rrdi_number crn
where crn.market_mandant_id in (31, 32, 33);

-- not deleting depending on leaser customer

DELETE
from dcu_customer_leaser cl
where cl.market_mandant_id in (31, 32, 33);


-- todo dre_document, dre_resource_date - the records can be deleted when the relations to the "business entities" are lost

rollback;