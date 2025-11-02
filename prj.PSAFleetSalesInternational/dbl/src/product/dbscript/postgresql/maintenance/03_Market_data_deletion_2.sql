
/*
  Market data deletion
 
*/

begin transaction;

-- SALE

DELETE
from dsa_sale s
    USING lsy_market_mandant mm
where s.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

-- delete all dco_* entities that belong to market_id=7
-- contact_category has market. contact has category. The rest has contact.
-- Only contact_person does not. Therefore it is not deleted

DELETE
from dco_contact_protocol cp
    using dco_contact c, dco_contact_category cc
where cp.contact_id = c.contact_id
  and c.contact_category_id = cc.contact_category_id
  and cc.market_id = 7;

DELETE
from dco_contact_document cd
    using dco_contact c, dco_contact_category cc
where cd.contact_id = c.contact_id
  and c.contact_category_id = cc.contact_category_id
  and cc.market_id = 7;

DELETE
from dco_contact_participant cp
    using dco_contact c, dco_contact_category cc
where cp.contact_id = c.contact_id
  and c.contact_category_id = cc.contact_category_id
  and cc.market_id = 7;

DELETE
from dco_contact c
    USING dco_contact_category cc
where c.contact_category_id = cc.contact_category_id
  and cc.market_id = 7;

-- bonus

DELETE 
from dbo_bonus_customer bc
   USING dbo_bonus b, lsy_market_mandant mm 
where bc.bonus_id = b.bonus_id
  and b.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE 
from ebo_external_bonus_protocol ebp
   USING dbo_bonus_protocol bp, dbo_bonus b, lsy_market_mandant mm 
where ebp.bonus_protocol_id = bp.bonus_protocol_id
  and bp.bonus_id = b.bonus_id
  and b.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE 
from dbo_bonus_protocol bp
   USING dbo_bonus b, lsy_market_mandant mm 
where bp.bonus_id = b.bonus_id
  and b.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;


DELETE 
from ebo_external_bonus eb
   USING dbo_bonus b, lsy_market_mandant mm 
where eb.bonus_id = b.bonus_id
  and b.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE 
from dbo_bonus_level bl
   USING dbo_bonus b, lsy_market_mandant mm 
where bl.bonus_id = b.bonus_id
  and b.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE 
from dbo_bonus b
   USING lsy_market_mandant mm 
where b.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;
    



-- eca_external_car_model

UPDATE eca_external_car_model ecm
set last_external_export_log_id = NULL
from lca_car_model cm, lsy_market_mandant mm
where ecm.car_model_id = cm.car_model_id
  and cm.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from eca_external_car_model_log ecml
    USING eca_external_car_model ecm, lca_car_model cm, lsy_market_mandant mm
where ecml.external_car_model_id = ecm.external_car_model_id
  and ecm.car_model_id = cm.car_model_id
  and cm.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

delete
from eca_external_car_model ecm
    using lca_car_model cm, lsy_market_mandant mm
where ecm.car_model_id = cm.car_model_id
  and cm.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

-- epr_external_protocol

-- first delete the references to log so that we can delete this and then the log
UPDATE epr_external_protocol_leaser epl
set last_external_export_log_id = NULL
from dpr_protocol_leaser pl, dpr_protocol p, dcu_customer cu
where epl.protocol_leaser_id = pl.protocol_leaser_id
  and pl.protocol_id = p.protocol_id
  and p.customer_id = cu.customer_id
  and cu.market_id = 7;

-- todo protocol leaser also has a relation to customer
DELETE
from epr_external_protocol_leaser_log epll
    USING epr_external_protocol_leaser epl, dpr_protocol_leaser pl, dpr_protocol p, dcu_customer cu
where epll.external_protocol_leaser_id = epl.external_protocol_leaser_id
  and epl.protocol_leaser_id = pl.protocol_leaser_id
  and pl.protocol_id = p.protocol_id
  and p.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from epr_external_protocol_leaser epl
    USING dpr_protocol_leaser pl, dpr_protocol p, dcu_customer cu
where epl.protocol_leaser_id = pl.protocol_leaser_id
  and pl.protocol_id = p.protocol_id
  and p.customer_id = cu.customer_id
  and cu.market_id = 7;

UPDATE epr_external_protocol ep
set last_external_export_log_id = NULL
from dpr_protocol p, dcu_customer cu
where ep.protocol_id = p.protocol_id
  and p.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from epr_external_protocol_log epl
    USING epr_external_protocol ep, dpr_protocol p, dcu_customer cu
where epl.external_protocol_id = ep.external_protocol_id
  and ep.protocol_id = p.protocol_id
  and p.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from epr_external_protocol ep
    USING dpr_protocol p, dcu_customer cu
where ep.protocol_id = p.protocol_id
  and p.customer_id = cu.customer_id
  and cu.market_id = 7;

-- todo?
-- not deleting depending on protocol car model's car model and base condition car model
UPDATE epr_external_protocol_car_model epcm
set last_external_export_log_id = NULL
from dpr_protocol_car_model pcm, dcu_customer cu, dpr_protocol p
where epcm.protocol_car_model_id = pcm.protocol_car_model_id
  and pcm.protocol_id = p.protocol_id
  and p.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from epr_external_protocol_car_model_log epl
    USING epr_external_protocol_car_model epcm, dpr_protocol_car_model pcm, dcu_customer cu, dpr_protocol p
where epl.external_protocol_car_model_id = epcm.external_protocol_car_model_id
  and epcm.protocol_car_model_id = pcm.protocol_car_model_id
  and pcm.protocol_id = p.protocol_id
  and p.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from epr_external_protocol_car_model epcm
    USING dpr_protocol_car_model pcm, dpr_protocol p, dcu_customer cu
where epcm.protocol_car_model_id = pcm.protocol_car_model_id
  and pcm.protocol_id = p.protocol_id
  and p.customer_id = cu.customer_id
  and cu.market_id = 7;



UPDATE epr_external_protocol_promo_code eppc
set last_external_export_log_id = NULL
from dpr_protocol_promo_code ppc, dpr_protocol p, dcu_customer cu
where eppc.protocol_promo_code_id = ppc.protocol_promo_code_id
  and ppc.protocol_id = p.protocol_id
  and p.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from epr_external_protocol_promo_code_log eppcl
    USING epr_external_protocol_promo_code eppc, dpr_protocol_promo_code ppc, dpr_protocol p, dcu_customer cu
where eppcl.external_protocol_promo_code_id = eppc.external_protocol_promo_code_id
  and eppc.protocol_promo_code_id = ppc.protocol_promo_code_id
  and ppc.protocol_id = p.protocol_id
  and p.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from epr_external_protocol_promo_code eppc
    USING dpr_protocol_promo_code ppc, dpr_protocol p, dcu_customer cu
where eppc.protocol_promo_code_id = ppc.protocol_promo_code_id
  and ppc.protocol_id = p.protocol_id
  and p.customer_id = cu.customer_id
  and cu.market_id = 7;

UPDATE epr_external_protocol_dealer_access epda
set last_external_export_log_id = NULL
from dpr_protocol_dealer_access pda, dpr_protocol p, dcu_customer cu
where epda.protocol_dealer_access_id = pda.protocol_dealer_access_id
  and pda.protocol_id = p.protocol_id
  and p.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from epr_external_protocol_dealer_access_log epdal
    USING epr_external_protocol_dealer_access epda, dpr_protocol_dealer_access pda, dpr_protocol p, dcu_customer cu
where epdal.external_protocol_dealer_access_id = epda.external_protocol_dealer_access_id
  and epda.protocol_dealer_access_id = pda.protocol_dealer_access_id
  and pda.protocol_id = p.protocol_id
  and p.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from epr_external_protocol_dealer_access epda
    USING dpr_protocol_dealer_access pda, dpr_protocol p, dcu_customer cu
where epda.protocol_dealer_access_id = pda.protocol_dealer_access_id
  and pda.protocol_id = p.protocol_id
  and p.customer_id = cu.customer_id
  and cu.market_id = 7;


-- dpr_*

-- deleted depending on protocol, protocol car model, protocol base condition car model
DELETE
from dpr_protocol_customer_subsidiary_access pcsa
    USING dcu_customer c, dpr_protocol p
where pcsa.protocol_id = p.protocol_id
  and p.customer_id = c.customer_id
  and c.market_id = 7;

DELETE
from dpr_protocol_car_model_trn pcmt
    USING dpr_protocol_base_condition_car_model pbccm, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pcmt.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id
  and pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_protocol_car_model_trn pcmt
    USING dpr_protocol_car_model pcm, dcu_customer c, dpr_protocol p
where pcmt.protocol_car_model_id = pcm.protocol_car_model_id
  and pcm.protocol_id = p.protocol_id
  and p.customer_id = c.customer_id
  and c.market_id = 7;

DELETE
from dpr_protocol_car_model_trn pcmt
    USING dcu_customer c, dpr_protocol p
where pcmt.protocol_id = p.protocol_id
  and p.customer_id = c.customer_id
  and c.market_id = 7;

DELETE
from dpr_protocol_base_condition_volume_bonus pbcvb
    USING dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pbcvb.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_protocol_base_condition_volume_bonus pbcvb
    USING dpr_protocol_base_condition pbc, lca_car_model_set cms, lsy_market_mandant mm
where pbcvb.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.car_model_set_id = cms.car_model_set_id
  and cms.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_protocol_base_condition_special_bonus pbcsb
    USING dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pbcsb.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_protocol_base_condition_special_bonus pbcsb
    USING dpr_protocol_base_condition pbc, lca_car_model_set cms, lsy_market_mandant mm
where pbcsb.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.car_model_set_id = cms.car_model_set_id
  and cms.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

-- also has promo code but is not deleted depending on it
DELETE
from dpr_protocol_base_condition_promo_code pbcpc
    USING dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_protocol_base_condition_promo_code pbcpc
    USING dpr_protocol_base_condition pbc, lca_car_model_set cms, lsy_market_mandant mm
where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.car_model_set_id = cms.car_model_set_id
  and cms.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_protocol_base_condition_car_model_bonus pbccmb
    USING dpr_protocol_base_condition_car_model pbccm, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pbccmb.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id
  and pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_protocol_base_condition_car_model_bonus pbccmb
    USING dpr_protocol_base_condition_car_model pbccm, dpr_protocol_base_condition pbc, lca_car_model_set cms, lsy_market_mandant mm
where pbccmb.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id
  and pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.car_model_set_id = cms.car_model_set_id
  and cms.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_protocol_base_condition_car_model_bonus pbccmb
    USING dpr_protocol_base_condition_car_model pbccm, lca_car_model cm, lsy_market_mandant mm
where pbccmb.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id
  and pbccm.car_model_id = cm.car_model_id
  and cm.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

-- not deleting depending on protocol car model and base condition car model

update dpr_protocol p
set current_profitability_study_id = null
from dcu_customer c
where c.customer_id = p.customer_id
  and c.market_id = 7;

update dpr_protocol_request pr
set current_profitability_study_id = null
from dcu_customer c
     join dpr_protocol p on (p.customer_id = c.customer_id)
where pr.protocol_id = p.protocol_id
  and c.market_id = 7;


DELETE
from dpr_profitability_study ps
    USING dpr_protocol p, dcu_customer c
where ps.protocol_id = p.protocol_id
  and c.customer_id = p.customer_id
  and c.market_id = 7;


DELETE
from dpr_protocol_car_model_history pcmh
    USING dpr_protocol_car_model pcm, dpr_protocol p, dcu_customer c
where pcmh.protocol_car_model_id = pcm.protocol_car_model_id
  and p.protocol_id = pcm.protocol_id
  and c.customer_id = p.customer_id
  and c.market_id = 7;

DELETE
from dpr_protocol_request_car_model_option prcmo
    USING dpr_protocol_request_car_model prcm, dpr_protocol_request pr, dcu_customer c, dpr_protocol p
where prcmo.protocol_request_car_model_id = prcm.protocol_request_car_model_id
  and prcm.protocol_request_id = pr.protocol_request_id
  and pr.protocol_id = p.protocol_id
  and p.customer_id = c.customer_id
  and c.market_id = 7;

DELETE
from dpr_protocol_request_car_model_version prcmv
    USING dpr_protocol_request_car_model prcm, dpr_protocol_request pr, dcu_customer c, dpr_protocol p
where prcmv.protocol_request_car_model_id = prcm.protocol_request_car_model_id
  and prcm.protocol_request_id = pr.protocol_request_id
  and pr.protocol_id = p.protocol_id
  and p.customer_id = c.customer_id
  and c.market_id = 7;


DELETE
from dpr_protocol_request_car_model prcm
    USING dpr_protocol_request pr, dcu_customer c, dpr_protocol p
where prcm.protocol_request_id = pr.protocol_request_id
  and pr.protocol_id = p.protocol_id
  and p.customer_id = c.customer_id
  and c.market_id = 7;


DELETE
from dpr_protocol_car_model_option pcmo
    USING dcu_customer c, dpr_protocol p, dpr_protocol_car_model pcm
where pcmo.protocol_car_model_id = pcm.protocol_car_model_id
  and pcm.protocol_id = p.protocol_id
  and p.customer_id = c.customer_id
  and c.market_id = 7;

DELETE
from dpr_protocol_car_model_version pcmv
    USING dcu_customer c, dpr_protocol p, dpr_protocol_car_model pcm
where pcmv.protocol_car_model_id = pcm.protocol_car_model_id
  and pcm.protocol_id = p.protocol_id
  and p.customer_id = c.customer_id
  and c.market_id = 7;

DELETE
from dpr_protocol_car_model pcm
    USING dcu_customer c, dpr_protocol p
where pcm.protocol_id = p.protocol_id
  and p.customer_id = c.customer_id
  and c.market_id = 7;

DELETE
from dpr_protocol_car_model pcm
    USING dpr_protocol_base_condition_car_model pbccm, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pcm.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id
  and pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_protocol_car_model pcm
    USING dpr_protocol_base_condition_car_model pbccm, dpr_protocol_base_condition pbc, lca_car_model_set cms, lsy_market_mandant mm
where pcm.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id
  and pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.car_model_set_id = cms.car_model_set_id
  and cms.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_protocol_car_model pcm
    USING dpr_protocol_base_condition_car_model pbccm, lca_car_model cm, lsy_market_mandant mm
where pcm.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id
  and pbccm.car_model_id = cm.car_model_id
  and cm.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

--it also has contract period but is not deleted depending on them
DELETE
from dpr_protocol_base_condition_car_model pbccm
    USING dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_protocol_base_condition_car_model pbccm
    USING dpr_protocol_base_condition pbc, lca_car_model_set cms, lsy_market_mandant mm
where pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.car_model_set_id = cms.car_model_set_id
  and cms.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_protocol_base_condition_car_model pbccm
    USING lca_car_model cm, lsy_market_mandant mm
where pbccm.car_model_id = cm.car_model_id
  and cm.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_protocol_type_user_role ptur
    USING dpr_protocol_type pt, lsy_market_mandant mm
where ptur.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_protocol_type_report ptr
    USING dpr_protocol_type pt, lsy_market_mandant mm
where ptr.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_protocol_promo_code ppc
    USING dcu_customer c, dpr_protocol p
where ppc.protocol_id = p.protocol_id
  and p.customer_id = c.customer_id
  and c.market_id = 7;

DELETE
from dpr_protocol_number_sequence pns
    USING lsy_market_mandant mm
where pns.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_protocol_benefit_history pdah
    USING dpr_protocol_history ph, dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pdah.protocol_history_id = ph.protocol_history_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_protocol_benefit pda
    USING dpr_protocol p, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pda.protocol_id = p.protocol_id
  and p.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_protocol_leaser_history plh
    USING dcu_customer c, dpr_protocol p, dpr_protocol_history ph
where plh.protocol_history_id = ph.protocol_history_id
  and ph.protocol_id = p.protocol_id
  and p.customer_id = c.customer_id
  and c.market_id = 7;

DELETE
from dpr_protocol_leaser pl
    USING dcu_customer c, dpr_protocol p
where pl.protocol_id = p.protocol_id
  and p.customer_id = c.customer_id
  and c.market_id = 7;

DELETE
from dpr_protocol_dealer_access_history pdah
    USING dcu_customer c, dpr_protocol p, dpr_protocol_history ph
where pdah.protocol_history_id = ph.protocol_history_id
  and ph.protocol_id = p.protocol_id
  and p.customer_id = c.customer_id
  and c.market_id = 7;

DELETE
from dpr_protocol_dealer_access pda
    USING dcu_customer c, dpr_protocol p
where pda.protocol_id = p.protocol_id
  and p.customer_id = c.customer_id
  and c.market_id = 7;

DELETE
from dpr_protocol_promo_code_history ppch
    USING dcu_customer c, dpr_protocol p, dpr_protocol_history ph
where ppch.protocol_history_id = ph.protocol_history_id
  and ph.protocol_id = p.protocol_id
  and p.customer_id = c.customer_id
  and c.market_id = 7;

update dpr_protocol p
set last_protocol_history_id = null
from dcu_customer cu
where p.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from dpr_protocol_history ph
    USING dcu_customer c, dpr_protocol p
where ph.protocol_id = p.protocol_id
  and p.customer_id = c.customer_id
  and c.market_id = 7;

DELETE
from dpr_protocol_request_solicitation prs
    USING dpr_protocol_request pr, dcu_customer c, dpr_protocol p
where prs.protocol_request_id = pr.protocol_request_id
  and pr.protocol_id = p.protocol_id
  and p.customer_id = c.customer_id
  and c.market_id = 7;

DELETE
from dpr_protocol_request_dealer_person prdp
    USING dpr_protocol_request pr, dcu_customer c, dpr_protocol p
where prdp.protocol_request_id = pr.protocol_request_id
  and pr.protocol_id = p.protocol_id
  and p.customer_id = c.customer_id
  and c.market_id = 7;

DELETE
from dpr_protocol_request_contact_person prcp
    USING dpr_protocol_request pr, dcu_customer c, dpr_protocol p
where prcp.protocol_request_id = pr.protocol_request_id
  and pr.protocol_id = p.protocol_id
  and p.customer_id = c.customer_id
  and c.market_id = 7;

DELETE
from dpr_protocol_request_car_pool prcp
    USING dpr_protocol_request_car_pool_profile prcpp, dpr_protocol_request pr, dcu_customer c, dpr_protocol p
where prcp.protocol_request_car_pool_profile_id = prcpp.protocol_request_car_pool_profile_id
  and prcpp.protocol_request_id = pr.protocol_request_id
  and pr.protocol_id = p.protocol_id
  and p.customer_id = c.customer_id
  and c.market_id = 7;

DELETE
from dpr_protocol_request_car_pool_profile prcpp
    USING dpr_protocol_request pr, dcu_customer c, dpr_protocol p
where prcpp.protocol_request_id = pr.protocol_request_id
  and pr.protocol_id = p.protocol_id
  and p.customer_id = c.customer_id
  and c.market_id = 7;

DELETE
from dpr_protocol_request pr
    USING dcu_customer c, dpr_protocol p
where pr.protocol_id = p.protocol_id
  and p.customer_id = c.customer_id
  and c.market_id = 7;


DELETE
from dpr_protocol_trn pt
    USING dcu_customer c, dpr_protocol p
where pt.protocol_id = p.protocol_id
  and p.customer_id = c.customer_id
  and c.market_id = 7;


DELETE
from dcu_customer_protocol_statistics cps
    USING dcu_customer cu
where cps.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE 
from dcu_customer_report_document_item crdi
    USING dcu_customer_report_document crd, dcu_customer cu
where crdi.customer_report_document_id = crdi.customer_report_document_id
  and crd.customer_id = cu.customer_id
  and cu.market_id = 7;

-- not deleting depending on protocol base condition
DELETE
from dpr_protocol p
    USING dcu_customer cu
where p.customer_id = cu.customer_id
  and cu.market_id = 7;


DELETE
from dpr_protocol_base_condition_promo_code_history pbcpch
    USING dpr_protocol_base_condition_history pbch, dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pbcpch.protocol_base_condition_history_id = pbch.protocol_base_condition_history_id 
  and pbch.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;  
  
-- not deleting depending on protocol base condition and car model set
DELETE
from dpr_protocol_base_condition_history pbcs
    USING dpr_protocol_base_condition pbc, dpr_protocol_type pt, lsy_market_mandant mm
where pbcs.protocol_base_condition_id = pbc.protocol_base_condition_id
  and pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_protocol_base_condition pbc
    USING dpr_protocol_type pt, lsy_market_mandant mm
where pbc.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_protocol_type_user_role ptur
    USING dpr_protocol_type pt, lsy_market_mandant mm
where ptur.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_protocol_type_report ptr
    USING dpr_protocol_type pt, lsy_market_mandant mm
where ptr.protocol_type_id = pt.protocol_type_id
  and pt.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_protocol_type pt
    USING lsy_market_mandant mm
where pt.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_promo_code_history pch
    USING dpr_promo_code pc, lsy_market_mandant mm
where pch.promo_code_id = pc.promo_code_id
  and pc.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_promo_code pc
    USING lsy_market_mandant mm
where pc.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

-- dpr_protocol_authorization

DELETE
from dpr_protocol_authorization_car_model pacm
    USING lsy_market_mandant mm, dpr_protocol_authorization pa
where pacm.protocol_authorization_id = pa.protocol_authorization_id 
  and pa.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dpr_protocol_authorization pa
    USING lsy_market_mandant mm
where pa.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;


-- lca_*car_model*

-- not deleting the ones that have the car model connected to the market with id=7
DELETE
from lca_car_model_set_item cmsi
    USING lca_car_model_set cms, lsy_market_mandant mm
where cmsi.car_model_set_id = cms.car_model_set_id
  and cms.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from lca_car_model_set cms
    USING lsy_market_mandant mm
where cms.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from lca_car_model_attribute cma
    USING lca_car_model cm, lsy_market_mandant mm
where cma.car_model_id = cm.car_model_id
  and cm.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from lca_calculated_car_model_attribute_conditions ccmac
    USING lca_car_model cm, lsy_market_mandant mm
where ccmac.car_model_id = cm.car_model_id
  and cm.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from lca_car_model_attribute_history cmah
    USING lca_car_model cm, lsy_market_mandant mm, lca_car_model_history cmh
where cmah.car_model_history_id = cmh.car_model_history_id
  and cmh.car_model_id = cm.car_model_id
  and cm.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from lca_car_model_history cmh
    USING lca_car_model cm, lsy_market_mandant mm
where cmh.car_model_id = cm.car_model_id
  and cm.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from lca_car_model_option cmo
    USING lca_car_model cm, lsy_market_mandant mm
where cmo.car_model_id = cm.car_model_id
  and cm.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from lca_car_model_version cmv
    USING lca_car_model cm, lsy_market_mandant mm
where cmv.car_model_id = cm.car_model_id
  and cm.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from lca_car_model cm
    USING lsy_market_mandant mm
where cm.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;


--ecu_external_customer*

update ecu_external_customer_person ecp
set last_external_export_log_id = NULL
    from dcu_customer_person cp, dcu_customer cu
where ecp.customer_person_id = cp.customer_person_id
  and cp.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from ecu_external_customer_person_log ecpl
    USING ecu_external_customer_person ecp, dcu_customer_person cp, dcu_customer cu
where ecpl.external_customer_person_id = ecp.external_customer_person_id
  and ecp.customer_person_id = cp.customer_person_id
  and cp.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from ecu_external_customer_person ecp
    USING dcu_customer_person cp, dcu_customer cu
where ecp.customer_person_id = cp.customer_person_id
  and cp.customer_id = cu.customer_id
  and cu.market_id = 7;

update ecu_external_customer ec
set last_external_export_log_id = null
    from dcu_customer cu
where ec.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from ecu_external_customer_log ecl
    USING ecu_external_customer ec, dcu_customer cu
where ecl.external_customer_id = ec.external_customer_id
  and ec.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from ecu_external_customer ec
    USING dcu_customer cu
where ec.customer_id = cu.customer_id
  and cu.market_id = 7;

update ecu_external_customer_leaser ecl
set last_external_export_log_id = null
from dcu_customer_leaser cl, dcu_customer cu
where ecl.customer_leaser_id = cl.customer_leaser_id
  and cl.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from ecu_external_customer_leaser_log ecll
    USING ecu_external_customer_leaser ecl, dcu_customer_leaser cl, dcu_customer cu
where ecll.external_customer_leaser_id = ecl.external_customer_leaser_id
  and ecl.customer_leaser_id = cl.customer_leaser_id
  and cl.customer_id = cu.customer_id
  and cu.market_id = 7;

delete
from ecu_external_customer_leaser ecl
    using dcu_customer_leaser cl, dcu_customer cu
where ecl.customer_leaser_id = cl.customer_leaser_id
  and cl.customer_id = cu.customer_id
  and cu.market_id = 7;


-- dcu_*

DELETE
from dcu_customer_user cu
    USING dcu_customer c
where cu.customer_id = c.customer_id
  and c.market_id = 7;

-- deleted depending on customer, customer person and customer selection
DELETE
from dcu_customer_selection_member csm
    USING dcu_customer_person cp, dcu_customer cu
where csm.customer_person_id = cp.customer_person_id
  and cp.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from dcu_customer_selection_member csm
    USING dcu_customer cu
where csm.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from dcu_customer_selection_member csm
    USING dcu_customer_selection cs
where csm.customer_selection_id = cs.customer_selection_id
  and cs.market_id = 7;

DELETE
from dcu_customer_selection cs
where cs.market_id = 7;

DELETE
from dcu_customer_sales_target cst
    USING dcu_customer cu
where cst.customer_id = cu.customer_id
  and cu.market_id = 7;

-- not deleting the ones depending on sales area with market_id=7.
-- not deleting the ones with marketMandant with market_id=7 because it should
-- be the same as the one on the customer

update dcu_customer
set main_customer_person_id = null
where market_id = 7;

DELETE
from dcu_customer_sales_area csa
    USING dcu_customer cu
where csa.customer_id = cu.customer_id
  and cu.market_id = 7;

-- removing depending on the customer AND on the market mandant
DELETE
from dcu_customer_rrdi_number crn
    USING lsy_market_mandant mm
where crn.market_mandant_id = mm.market_id
  and mm.market_id = 7;

DELETE
from dcu_customer_rrdi_number crn
    USING dcu_customer cu
where crn.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from dcu_customer_dvla cd
    USING dcu_customer cu
where cd.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from dcu_customer_relation cr
    USING dcu_customer cu
where cr.master_customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from dcu_customer_car_pool_profile_leaser ccppl 
    USING dcu_customer_car_pool_profile ccpp, dcu_customer cu
where ccppl.customer_car_pool_profile_id = ccpp.customer_car_pool_profile_id
  and ccpp.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from dcu_customer_person_responsible_person cprp
    USING dcu_customer_person cp, dcu_customer cu
where cprp.customer_person_id = cp.customer_person_id
  and cp.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from dcu_customer_person_opt_in_email cpoie
    USING dcu_customer_person cp, dcu_customer cu
where cpoie.customer_person_id = cp.customer_person_id
  and cp.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from dcu_customer_person_interest cpi
    USING lcu_customer_interest_group cig, lcu_customer_interest ci, dcu_customer cu
where cpi.customer_interest_id = ci.customer_interest_id
  and ci.customer_interest_group_id = cig.customer_interest_group_id
  and cig.market_id = 7;

DELETE
from dcu_customer_person_interest cpi
    USING dcu_customer_person cp, dcu_customer cu
where cpi.customer_person_id = cp.customer_person_id
  and cp.customer_id = cu.customer_id
  and cu.market_id = 7;

UPDATE dcu_customer_person cp
set last_consent_to_personal_data_processing_id = NULL
from dcu_customer cu
where cp.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from dcu_consent_to_personal_data_processing ctpdp
    USING dcu_customer_person cp, dcu_customer cu
where ctpdp.customer_person_id = cp.customer_person_id
  and cp.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from dcu_customer_person cp
    USING dcu_customer cu
where cp.customer_id = cu.customer_id
  and cu.market_id = 7;


-- not deleting depending on leaser customer
DELETE
from dcu_customer_leaser cl
    USING dcu_customer cu
where cl.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from dcu_customer_leaser cl
    USING lsy_market_mandant mm
where cl.market_mandant_id = mm.market_mandant_id
  and mm.market_id = 7;

DELETE
from dcu_customer_document cd
    USING dcu_customer cu
where cd.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from dcu_customer_report_document crd
    USING dcu_customer cu
where crd.customer_id = cu.customer_id
  and cu.market_id = 7;


DELETE
from dcu_customer_customer_interest cci
    USING dcu_customer cu
where cci.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from dcu_customer_car_pool ccp
    USING dcu_customer_car_pool_profile ccpp, dcu_customer cu
where ccp.customer_car_pool_profile_id = ccpp.customer_car_pool_profile_id
  and ccpp.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from dcu_customer_car_pool_profile ccpp
    USING dcu_customer cu
where ccpp.customer_id = cu.customer_id
  and cu.market_id = 7;

DELETE
from dcu_customer_number_sequence cns
where cns.market_id = 7;

DELETE
from dcu_customer c
where c.market_id = 7;

-- todo dre_document, dre_resource_date - the records can be deleted when the relations to the "business entities" are lost


DELETE
from eca_external_car_body ecb
   USING eca_external_car_line ecl, lsy_market_mandant mm
where ecb.external_car_line_id = ecl.external_car_line_id
   and ecl.market_mandant_id = mm.market_mandant_id
   and mm.market_id = 7;

DELETE
from eca_external_car_country ecc
   USING eca_external_car_line ecl, lsy_market_mandant mm
where ecc.external_car_line_id = ecl.external_car_line_id
   and ecl.market_mandant_id = mm.market_mandant_id
   and mm.market_id = 7;

DELETE
from eca_external_car_customer_segment eccs
   USING eca_external_car_line ecl, lsy_market_mandant mm
where eccs.external_car_line_id = ecl.external_car_line_id
   and ecl.market_mandant_id = mm.market_mandant_id
   and mm.market_id = 7;

DELETE
from eca_external_car_design ecd
   USING eca_external_car_line ecl, lsy_market_mandant mm
where ecd.external_car_line_id = ecl.external_car_line_id
   and ecl.market_mandant_id = mm.market_mandant_id
   and mm.market_id = 7;

DELETE
from eca_external_car_engine ece
   USING eca_external_car_line ecl, lsy_market_mandant mm
where ece.external_car_line_id = ecl.external_car_line_id
   and ecl.market_mandant_id = mm.market_mandant_id
   and mm.market_id = 7;

DELETE
from eca_external_car_gear_box ecgb
   USING eca_external_car_line ecl, lsy_market_mandant mm
where ecgb.external_car_line_id = ecl.external_car_line_id
   and ecl.market_mandant_id = mm.market_mandant_id
   and mm.market_id = 7;



DELETE
from eca_external_car_fuel ecf
   USING lsy_market_mandant mm
where ecf.market_mandant_id = mm.market_mandant_id
   and mm.market_id = 7;

DELETE
from eca_external_car_model_version_option ecmvo
   USING lsy_market_mandant mm, eca_external_car_model_version ecmv
where ecmvo.external_car_model_version_id = ecmv.external_car_model_version_id
   and ecmv.market_mandant_id = mm.market_mandant_id
   and mm.market_id = 7;

/*
DELETE
from eca_external_car_lcdv_code eclc
   USING lsy_market_mandant mm
where eclc.market_mandant_id = mm.market_mandant_id
   and mm.market_id = 7;
*/

DELETE
from eca_external_car_line ecl
   USING lsy_market_mandant mm
where ecl.market_mandant_id = mm.market_mandant_id
   and mm.market_id = 7;

DELETE
from eca_external_car_model_version ecmv
   USING lsy_market_mandant mm
where ecmv.market_mandant_id = mm.market_mandant_id
   and mm.market_id = 7;

DELETE
from eca_external_car_utilization ecu
   USING lsy_market_mandant mm
where ecu.market_mandant_id = mm.market_mandant_id
   and mm.market_id = 7;

/* dsy_user_session */

delete from dsy_transaction t 
using dsy_user_session us
where t.user_session_id = us.user_session_id
  and us.market_id = 7;

delete from dsy_user_session
where market_id = 7;

/* dealer */

UPDATE esy_external_dealer ed
set last_external_import_log_id = null
from dsy_dealer d, lsy_market_mandant mm
where ed.dealer_id = d.dealer_id
   and d.market_mandant_id = mm.market_mandant_id
   and mm.market_id = 7;


DELETE
from esy_external_dealer_log edl
   USING esy_external_dealer ed, dsy_dealer d, lsy_market_mandant mm
where edl.external_dealer_id = ed.external_dealer_id
   and ed.dealer_id = d.dealer_id
   and d.market_mandant_id = mm.market_mandant_id
   and mm.market_id = 7;

DELETE
from esy_external_dealer ed
   USING dsy_dealer d, lsy_market_mandant mm
where ed.dealer_id = d.dealer_id
   and d.market_mandant_id = mm.market_mandant_id
   and mm.market_id = 7;

DELETE
from dsy_dealer_person dp
   USING dsy_dealer d, lsy_market_mandant mm
where dp.dealer_id = d.dealer_id
   and d.market_mandant_id = mm.market_mandant_id
   and mm.market_id = 7;

DELETE
from dsy_dealer d
   USING lsy_market_mandant mm
where d.market_mandant_id = mm.market_mandant_id
   and mm.market_id = 7;

DELETE
from esy_arcad_actor_zone aaz
   USING lsy_market_mandant mm
where aaz.market_mandant_id = mm.market_mandant_id
   and mm.market_id = 7;

DELETE
from esy_arcad_actor aa
   USING lsy_market_mandant mm
where aa.market_mandant_id = mm.market_mandant_id
   and mm.market_id = 7;

DELETE
from esy_arcad_zone az
   USING lsy_market_mandant mm
where az.market_mandant_id = mm.market_mandant_id
   and mm.market_id = 7;

DELETE
from esy_arcad_region ar
   USING lsy_market_mandant mm
where ar.market_mandant_id = mm.market_mandant_id
   and mm.market_id = 7;


DELETE
from dsy_external_system_log_item esli
   USING dsy_external_system_log esl, lsy_market_mandant mm
where esli.external_system_log_id = esl.external_system_log_id
   and esl.market_id = 7;

DELETE
from dsy_external_system_log esl
where esl.market_id = 7;

rollback;

