package com.bcpraha.prj.psafs.dal.dao.dealer;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.hibernate.LockMode;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Disjunction;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.Subqueries;
import org.hibernate.sql.JoinType;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.criterion.BCsRestrictions;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCcgdDealerDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCcgdDealerItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCcgdDealerPersonItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerPersonItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactParticipantEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerMandantGroupEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerStatusEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcExternalDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcUsedCarDealerTypeEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcDealerDAO}
 * </p>
 * <p>
 * Description: Dealer DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 10.2.2013 14:45:03
 */
@Repository
public class BCcDealerDAO extends BCcCommonDAO implements BCiDealerDAO {

	@Override
	public BCcDealerEO getDealer(BCcDataId aDealerId, LockMode aLockMode) {
		BCcDealerEO dealerEO = resolveData(BCcDealerEO.class, aDealerId, aLockMode);
		return dealerEO;
	}

	@Override
	public BCcDealerEO findDealer(BCcDataId aMandantId, String aDealerNumber) {

		String dealerNumber = aDealerNumber;
		BCcDealerEO dealerEO;
		do {
			dealerEO = findDealerByProperty(aMandantId, BCcgEntityMetadata.DEALER_EO.DEALER_NUMBER, dealerNumber);
			if (dealerEO == null) {
				if ((dealerNumber != null) && (dealerNumber.startsWith("0"))) {
					dealerNumber = dealerNumber.substring(1);
				}
				else {
					break;
				}
			}
		}
		while (dealerEO == null);

		return dealerEO;
	}

	@Override
	public BCcDealerEO findDealerByRrdiNumber(BCcDataId aMandantId, String aRrdiNumber) {

		BCcDealerEO dealerEO = findDealerByProperty(aMandantId, BCcgEntityMetadata.DEALER_EO.RRDI_NUMBER, aRrdiNumber);
		return dealerEO;
	}

	@Override
	public List<BCcDealerEO> getLinkedDealerList(BCcDataId aDealerId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcDealerMandantGroupEO.class, "dmg");
		criteria.createAlias(
				resolvePropertyName("dmg", BCcgEntityMetadata.DEALER_MANDANT_GROUP_EO.DS_DEALER),
				"dd",
				JoinType.LEFT_OUTER_JOIN);

		Disjunction disjunction = Restrictions.disjunction();
		disjunction.add(Restrictions.eq(
				resolvePropertyName(
						"dmg",
						BCcgEntityMetadata.DEALER_MANDANT_GROUP_EO.PEUGEOT_DEALER,
						BCcgEntityMetadata.DEALER_EO.DEALER_ID),
				aDealerId));

		disjunction.add(Restrictions.eq(
				resolvePropertyName(
						"dmg",
						BCcgEntityMetadata.DEALER_MANDANT_GROUP_EO.CITROEN_DEALER,
						BCcgEntityMetadata.DEALER_EO.DEALER_ID),
				aDealerId));

		disjunction.add(Restrictions.eq(resolvePropertyName("dd", BCcgEntityMetadata.DEALER_EO.DEALER_ID), aDealerId));

		criteria.add(disjunction);

		BCcDealerMandantGroupEO dealerMandantGroupEO = findUniqueByCriteria(BCcDealerMandantGroupEO.class, false, criteria);

		if (dealerMandantGroupEO == null) {
			return Collections.emptyList();
		}

		List<BCcDealerEO> linkedDealerList = new ArrayList<>();

		BCcDealerEO peugeotDealerEO = dealerMandantGroupEO.getPeugeotDealer();
		if (!BCsObjectUtils.objectsEqual(peugeotDealerEO.getDealerId(), aDealerId)) {
			linkedDealerList.add(peugeotDealerEO);
		}

		BCcDealerEO citroenDealerEO = dealerMandantGroupEO.getCitroenDealer();
		if (!BCsObjectUtils.objectsEqual(citroenDealerEO.getDealerId(), aDealerId)) {
			linkedDealerList.add(citroenDealerEO);
		}

		BCcDealerEO dsDealerEO = dealerMandantGroupEO.getDsDealer();
		if (dsDealerEO != null && !BCsObjectUtils.objectsEqual(dsDealerEO.getDealerId(), aDealerId)) {
			linkedDealerList.add(dsDealerEO);
		}

		return linkedDealerList;
	}

	@Override
	public List<BCcDealerEO> getLinkedDealerList(BCcDataId[] aDealerIds, BCnMandant aLinkedMandant) {
		if ((aDealerIds == null) || (aDealerIds.length == 0)) {
			return Collections.emptyList();
		}

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcDealerMandantGroupEO.class, "dmg");
		criteria.createAlias(
				resolvePropertyName("dmg", BCcgEntityMetadata.DEALER_MANDANT_GROUP_EO.DS_DEALER),
				"dd",
				JoinType.LEFT_OUTER_JOIN);

		Disjunction disjunction = Restrictions.disjunction();
		disjunction.add(BCsRestrictions.createInCriterion(resolvePropertyName(
				"dmg",
				BCcgEntityMetadata.DEALER_MANDANT_GROUP_EO.PEUGEOT_DEALER,
				BCcgEntityMetadata.DEALER_EO.DEALER_ID), aDealerIds));
		disjunction.add(BCsRestrictions.createInCriterion(resolvePropertyName(
				"dmg",
				BCcgEntityMetadata.DEALER_MANDANT_GROUP_EO.CITROEN_DEALER,
				BCcgEntityMetadata.DEALER_EO.DEALER_ID), aDealerIds));
		disjunction.add(BCsRestrictions.createInCriterion(resolvePropertyName("dd", BCcgEntityMetadata.DEALER_EO.DEALER_ID), aDealerIds));

		criteria.add(disjunction);

		List<BCcDealerMandantGroupEO> dealerMandantGroupList = findAll(criteria);

		Set<BCcDataId> dealerIdSet = new HashSet<>(Arrays.asList(aDealerIds));
		List<BCcDealerEO> linkedDealerList = new ArrayList<>();
		for (BCcDealerMandantGroupEO dealerMandantGroupEO : dealerMandantGroupList) {

			BCcDealerEO peugeotDealerEO = dealerMandantGroupEO.getPeugeotDealer();
			if (!dealerIdSet.contains(peugeotDealerEO.getDealerId()) && (aLinkedMandant == null || BCnMandant.PEUGEOT.equals(aLinkedMandant))) {
				linkedDealerList.add(peugeotDealerEO);
			}

			BCcDealerEO citroenDealerEO = dealerMandantGroupEO.getCitroenDealer();
			if (!dealerIdSet.contains(citroenDealerEO.getDealerId()) && (aLinkedMandant == null || BCnMandant.CITROEN.equals(aLinkedMandant))) {
				linkedDealerList.add(citroenDealerEO);
			}

			BCcDealerEO dsDealerEO = dealerMandantGroupEO.getDsDealer();
			if (dsDealerEO != null && (!dealerIdSet.contains(dsDealerEO.getDealerId()) && (aLinkedMandant == null || BCnMandant.DS.equals(
					aLinkedMandant)))) {
				linkedDealerList.add(dsDealerEO);
			}
		}

		return linkedDealerList;
	}

	@Override
	public BCcDealerEO insertDealer(BCcDealerEO aDealerEO) {
		BCcDealerEO dealerEO = insertData(aDealerEO, true);
		return dealerEO;
	}

	@Override
	public void deleteDealer(BCcDealerEO aDealerEO) {
		deleteData(aDealerEO);
	}

	@Override
	public List<BCcDealerEO> getDealerListForUser(
			BCcDataId aMandantId,
			BCcDataId aUserId,
			Boolean aDealerPersonActive,
			Boolean aSsoUserActive) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcDealerEO.class, "d");

		criteria.add(Restrictions.eq(
				resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.MANDANT, BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		// Sub-query criteria
		DetachedCriteria subCriteria = DetachedCriteria.forClass(BCcDealerPersonEO.class, "dp");

		if (aDealerPersonActive != null) {
			subCriteria.add(Restrictions.eq(
					resolvePropertyName("dp", BCcgEntityMetadata.DEALER_PERSON_EO.ACTIVE),
					aDealerPersonActive));
		}

		subCriteria.add(Restrictions.eqProperty(
				resolvePropertyName("dp", BCcgEntityMetadata.DEALER_PERSON_EO.DEALER, BCcgEntityMetadata.DEALER_EO.DEALER_ID),
				resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.DEALER_ID)));

		subCriteria.createAlias(resolvePropertyName("dp", BCcgEntityMetadata.DEALER_PERSON_EO.EXTERNAL_SSO_USER), "dpesu");

		if (aSsoUserActive != null) {
			subCriteria.add(Restrictions.eq(
					resolvePropertyName("dpesu", BCcgEntityMetadata.EXTERNAL_SSO_USER_EO.ACTIVE),
					aSsoUserActive));
		}

		subCriteria.add(Restrictions.eq(resolvePropertyName(
				"dpesu",
				BCcgEntityMetadata.EXTERNAL_SSO_USER_EO.MANDANT,
				BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));

		subCriteria.add(Restrictions.eq(resolvePropertyName(
				"dpesu",
				BCcgEntityMetadata.EXTERNAL_SSO_USER_EO.USER,
				BCcgEntityMetadata.USER_EO.USER_ID), aUserId));

		subCriteria.setProjection(Projections.id());

		criteria.add(Subqueries.exists(subCriteria));

		List<BCcDealerEO> result = findAll(criteria);
		return result;
	}

	@Override
	public List<BCcDealerEO> resolveDealerList(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCcDataId aMainDealerId,
			Boolean aIncludeMainDealer,
			Boolean aIsMandantDealer,
			Boolean aIsOwnedByMandant,
			Boolean aIsDealerBroker,
			Boolean aOnlyMainDealer,
			String aSearchPattern) {

		if (aDealerIds != null && aDealerIds.length == 0) {
			return Collections.emptyList();
		}

		DetachedCriteria criteria = createDealerListCriteria(
				aMandantId,
				aDealerIds,
				aMainDealerId,
				aIncludeMainDealer,
				aIsMandantDealer,
				aIsOwnedByMandant,
				aIsDealerBroker,
				aOnlyMainDealer,
				aSearchPattern);

		List<BCcDealerEO> recordList = findAll(criteria);
		return recordList;
	}

	@Override
	public List<BCcDataId> resolveDealerIdList(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCcDataId aMainDealerId,
			Boolean aIncludeMainDealer,
			Boolean aIsMandantDealer,
			Boolean aIsOwnedByMandant,
			Boolean aIsDealerBroker,
			Boolean aOnlyMainDealer,
			String aSearchPattern) {

		if (aDealerIds != null && aDealerIds.length == 0) {
			return Collections.emptyList();
		}

		DetachedCriteria criteria = createDealerListCriteria(
				aMandantId,
				aDealerIds,
				aMainDealerId,
				aIncludeMainDealer,
				aIsMandantDealer,
				aIsOwnedByMandant,
				aIsDealerBroker,
				aOnlyMainDealer,
				aSearchPattern);

		criteria.setProjection(Projections.id());

		List<BCcDataId> recordList = findAll(criteria);
		return recordList;
	}

	@Override
	public Long countDealers(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCcDataId aMainDealerId,
			Boolean aIncludeMainDealer,
			Boolean aIsMandantDealer,
			Boolean aIsOwnedByMandant,
			Boolean aIsDealerBroker,
			Boolean aOnlyMainDealer,
			String aSearchPattern) {

		DetachedCriteria criteria = createDealerListCriteria(
				aMandantId,
				aDealerIds,
				aMainDealerId,
				aIncludeMainDealer,
				aIsMandantDealer,
				aIsOwnedByMandant,
				aIsDealerBroker,
				aOnlyMainDealer,
				aSearchPattern);

		Long result = this.getCount(criteria);
		return result;
	}

	private DetachedCriteria createDealerListCriteria(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCcDataId aMainDealerId,
			Boolean aIncludeMainDealer,
			Boolean aIsMandantDealer,
			Boolean aIsOwnedByMandant,
			Boolean aIsDealerBroker,
			Boolean aOnlyMainDealer,
			String aSearchPattern) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcDealerEO.class, "d");
		criteria.createAlias(resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.MAIN_DEALER), "md", JoinType.LEFT_OUTER_JOIN);

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.MANDANT, BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		if (aDealerIds != null) {
			criteria.add(BCsRestrictions.createInCriterion(resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.DEALER_ID), aDealerIds));
		}

		if (aMainDealerId != null) {
			Disjunction disjunction = Restrictions.disjunction();
			disjunction.add(Restrictions.eq(resolvePropertyName("md", BCcgEntityMetadata.DEALER_EO.DEALER_ID), aMainDealerId));
			if (Boolean.TRUE.equals(aIncludeMainDealer)) {
				disjunction.add(Restrictions.eq(resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.DEALER_ID), aMainDealerId));
			}
			criteria.add(disjunction);
		}

		if (aIsMandantDealer != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.IS_MANDANT_DEALER), aIsMandantDealer));
		}

		if (aIsOwnedByMandant != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.IS_OWNED_BY_MANDANT), aIsOwnedByMandant));
		}

		if (aIsDealerBroker != null) {
			if (Boolean.TRUE.equals(aIsDealerBroker)) {
				criteria.add(Restrictions.isNotNull(resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.BROKER_FOR_DEALER)));
			}
			else {
				criteria.add(Restrictions.isNull(resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.BROKER_FOR_DEALER)));
			}
		}

		if (Boolean.TRUE.equals(aOnlyMainDealer)) {
			criteria.add(Restrictions.isNull(resolvePropertyName("md", BCcgEntityMetadata.DEALER_EO.DEALER_ID)));
		}

		if ((aSearchPattern != null) && (aSearchPattern.length() > 0)) {
			Disjunction disjunction = Restrictions.disjunction();
			disjunction.add(Restrictions.ilike(
					resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.DEALER_NUMBER),
					aSearchPattern,
					MatchMode.START));
			disjunction.add(Restrictions.ilike(
					resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.DEALER_NAME),
					aSearchPattern,
					MatchMode.ANYWHERE));
			disjunction.add(Restrictions.ilike(resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.CITY), aSearchPattern, MatchMode.START));

			criteria.add(disjunction);
		}

		return criteria;
	}

	@Override
	public BCiDealerItemOTO getDealerItem(BCcDataId aMandantId, BCcDataId aDealerId, Boolean aIsDealerBroker) {

		BCcDealerForGridCriteriaBuilder criteriaBuilder = createDealerForGridCriteriaBuilder(aMandantId, null, aIsDealerBroker);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(aDealerId);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdDealerItemOTO.class));

		List<BCiDealerItemOTO> list = findAll(criteria);

		if (list.isEmpty()) {
			return null;
		}

		return list.get(0);
	}

	@Override
	public List<BCiDealerItemOTO> getDealerItemList(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCiDataFilterITO<?> aDataFilter) {

		BCcDealerForGridCriteriaBuilder criteriaBuilder = createDealerForGridCriteriaBuilder(
				aMandantId,
				aDealerIds,
				aIsDealerBroker);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdDealerItemOTO.class));

		List<BCiDealerItemOTO> list = findByCriteria(criteria, aDataFilter);

		return list;
	}

	@Override
	public Long getDealerCount(
			BCcDataId aMandantId, BCcDataId[] aDealerIds, Boolean aIsDealerBroker, BCiDataFilterITO<?> aDataFilter) {

		BCcDealerForGridCriteriaBuilder criteriaBuilder = createDealerForGridCriteriaBuilder(
				aMandantId,
				aDealerIds,
				aIsDealerBroker);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		Long count = this.getCount(criteria);
		return count;
	}

	private BCcDealerForGridCriteriaBuilder createDealerForGridCriteriaBuilder(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker) {

		BCcDealerForGridCriteriaBuilder criteriaBuilder = new BCcDealerForGridCriteriaBuilder(
				aMandantId,
				aDealerIds,
				aIsDealerBroker);

		return criteriaBuilder;

	}

	@Override
	public BCcDealerStatusEO findDealerStatus(String aDealerStatusCode) {
		BCcDealerStatusEO dealerStatusEO = findUniqueByCriteria(
				BCcDealerStatusEO.class,
				false,
				Restrictions.eq(BCcgEntityMetadata.DEALER_STATUS_EO.STATUS_CODE, aDealerStatusCode));

		return dealerStatusEO;
	}

	@Override
	public BCcDealerStatusEO insertDealerStatus(BCcDealerStatusEO aDealerStatusEO) {
		BCcDealerStatusEO dealerStatusEO = insertData(aDealerStatusEO, true);
		return dealerStatusEO;
	}

	@Override
	public BCcUsedCarDealerTypeEO findUsedCarDealerType(String aUsedCarDealerTypeCode) {
		BCcUsedCarDealerTypeEO usedCarDealerTypeEO = findUniqueByCriteria(
				BCcUsedCarDealerTypeEO.class,
				false,
				Restrictions.eq(BCcgEntityMetadata.USED_CAR_DEALER_TYPE_EO.USED_CAR_DEALER_TYPE_CODE, aUsedCarDealerTypeCode));

		return usedCarDealerTypeEO;
	}

	@Override
	public BCcUsedCarDealerTypeEO insertUsedCarDealerType(BCcUsedCarDealerTypeEO aUsedCarDealerTypeEO) {
		BCcUsedCarDealerTypeEO usedCarDealerTypeEO = insertData(aUsedCarDealerTypeEO, true);
		return usedCarDealerTypeEO;
	}

	@Override
	public BCcDealerPersonEO getDealerPerson(BCcDataId aDealerPersonId, LockMode aLockMode) {
		BCcDealerPersonEO dealerPersonEO = resolveData(BCcDealerPersonEO.class, aDealerPersonId, aLockMode);
		return dealerPersonEO;
	}

	@Override
	public BCcDealerPersonEO findDealerPerson(BCcDataId aDealerId, String aFirstName, String aLastName) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcDealerPersonEO.class, "dp");

		criteria.add(Restrictions.eq(resolvePropertyName(
				"dp",
				BCcgEntityMetadata.DEALER_PERSON_EO.DEALER,
				BCcgEntityMetadata.DEALER_EO.DEALER_ID), aDealerId));
		criteria.add(Restrictions.eq(resolvePropertyName("dp", BCcgEntityMetadata.DEALER_PERSON_EO.FIRST_NAME), aFirstName));
		criteria.add(Restrictions.eq(resolvePropertyName("dp", BCcgEntityMetadata.DEALER_PERSON_EO.LAST_NAME), aLastName));

		List<BCcDealerPersonEO> dealerPersonList = findAll(criteria);
		if (dealerPersonList.size() == 1) {
			return dealerPersonList.get(0);
		}
		else {
			return null;
		}
	}

	@Override
	public BCcDealerPersonEO findDealerPerson(BCcDataId aDealerId, BCcDataId aUserId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcDealerPersonEO.class, "dp");
		criteria.createAlias(resolvePropertyName("dp", BCcgEntityMetadata.DEALER_PERSON_EO.EXTERNAL_SSO_USER), "essou");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"dp",
						BCcgEntityMetadata.DEALER_PERSON_EO.DEALER,
						BCcgEntityMetadata.DEALER_EO.DEALER_ID),
				aDealerId));

		criteria.add(Restrictions.eq(resolvePropertyName(
				"essou",
				BCcgEntityMetadata.EXTERNAL_SSO_USER_EO.USER,
				BCcgEntityMetadata.USER_EO.USER_ID), aUserId));

		BCcDealerPersonEO dealerPersonEO = findUniqueByCriteria(BCcDealerPersonEO.class, false, criteria);
		return dealerPersonEO;
	}

	@Override
	public BCcDealerPersonEO findDealerPersonForExternalSsoUser(BCcDataId aDealerId, BCcDataId aExternalSsoUserId) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcDealerPersonEO.class, "dp");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"dp",
						BCcgEntityMetadata.DEALER_PERSON_EO.DEALER,
						BCcgEntityMetadata.DEALER_EO.DEALER_ID),
				aDealerId));

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"dp",
						BCcgEntityMetadata.DEALER_PERSON_EO.EXTERNAL_SSO_USER,
						BCcgEntityMetadata.EXTERNAL_SSO_USER_EO.EXTERNAL_SSO_USER_ID),
				aExternalSsoUserId));

		BCcDealerPersonEO result = findUniqueByCriteria(BCcDealerPersonEO.class, false, criteria);
		return result;
	}

	@Override
	public List<BCcDealerPersonEO> resolveDealerPersonList(BCcDataId aMandantId, BCcDataId aUserId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcDealerPersonEO.class, "dp");
		criteria.createAlias(resolvePropertyName("dp", BCcgEntityMetadata.DEALER_PERSON_EO.DEALER), "d");
		criteria.createAlias(resolvePropertyName("dp", BCcgEntityMetadata.DEALER_PERSON_EO.EXTERNAL_SSO_USER), "essou");

		criteria.add(Restrictions.eq(
				resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.MANDANT, BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));
		criteria.add(Restrictions.eq(resolvePropertyName(
				"essou",
				BCcgEntityMetadata.EXTERNAL_SSO_USER_EO.USER,
				BCcgEntityMetadata.USER_EO.USER_ID), aUserId));

		List<BCcDealerPersonEO> dealerPersonList = findAll(criteria);
		return dealerPersonList;
	}

	@Override
	public List<BCcDealerPersonEO> resolveDealerPersonForExternalSsoUserList(BCcDataId aMandantId, BCcDataId aExternalSsoUserId) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcDealerPersonEO.class, "dp");
		criteria.createAlias(resolvePropertyName("dp", BCcgEntityMetadata.DEALER_PERSON_EO.DEALER), "d");

		criteria.add(Restrictions.eq(
				resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.MANDANT, BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));
		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"dp",
						BCcgEntityMetadata.DEALER_PERSON_EO.EXTERNAL_SSO_USER,
						BCcgEntityMetadata.EXTERNAL_SSO_USER_EO.EXTERNAL_SSO_USER_ID),
				aExternalSsoUserId));

		List<BCcDealerPersonEO> dealerPersonEOList = findAll(criteria);
		return dealerPersonEOList;
	}

	@Override
	public boolean resolveIsDealerPersonReferenced(BCcDataId aDealerPersonId) {
		boolean referenced = BCsCommonDaoUtils.resolveIsDataReferenced(new Class<?>[] {
				BCcCustomerEO.class, BCcContactParticipantEO.class
		}, new String[] {
				BCcgEntityMetadata.CUSTOMER_EO.RESPONSIBLE_DEALER_PERSON, BCcgEntityMetadata.CONTACT_PARTICIPANT_EO.DEALER_PERSON
		}, BCcgEntityMetadata.DEALER_PERSON_EO.DEALER_PERSON_ID, aDealerPersonId, getHibernateTemplate());

		return referenced;
	}

	@Override
	public BCcDealerPersonEO insertDealerPerson(BCcDealerPersonEO aDealerPersonEO) {
		BCcDealerPersonEO dealerPersonEO = insertData(aDealerPersonEO, true);

		BCcDealerEO dealerEO = dealerPersonEO.getDealer();
		dealerEO.getDealerPersonCollection().add(dealerPersonEO);

		return dealerPersonEO;
	}

	@Override
	public void deleteDealerPerson(BCcDealerPersonEO aDealerPersonEO) {
		BCcDealerEO dealerEO = aDealerPersonEO.getDealer();
		dealerEO.getDealerPersonCollection().remove(aDealerPersonEO);

		deleteData(aDealerPersonEO);
	}

	@Override
	public List<BCcDealerPersonEO> resolveDealerPersonList(
			BCcDataId aDealerId,
			String aSearchPattern,
			Boolean aActive,
			Boolean aSsoUserAttached) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcDealerPersonEO.class, "dp");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"dp",
						BCcgEntityMetadata.DEALER_PERSON_EO.DEALER,
						BCcgEntityMetadata.DEALER_EO.DEALER_ID),
				aDealerId));

		if ((aSearchPattern != null) && (aSearchPattern.length() > 0)) {
			Disjunction disjunction = Restrictions.disjunction();
			disjunction.add(Restrictions.ilike(
					resolvePropertyName("dp", BCcgEntityMetadata.DEALER_PERSON_EO.FIRST_NAME),
					aSearchPattern,
					MatchMode.START));
			disjunction.add(Restrictions.ilike(
					resolvePropertyName("dp", BCcgEntityMetadata.DEALER_PERSON_EO.LAST_NAME),
					aSearchPattern,
					MatchMode.START));

			criteria.add(disjunction);
		}

		if (aActive != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("dp", BCcgEntityMetadata.DEALER_PERSON_EO.ACTIVE), aActive));
		}

		if (aSsoUserAttached != null) {
			if (aSsoUserAttached) {
				criteria.add(Restrictions.isNotNull(resolvePropertyName("dp", BCcgEntityMetadata.DEALER_PERSON_EO.EXTERNAL_SSO_USER)));
			}
			else {
				criteria.add(Restrictions.isNull(resolvePropertyName("dp", BCcgEntityMetadata.DEALER_PERSON_EO.EXTERNAL_SSO_USER)));
			}
		}

		criteria.addOrder(Order.asc(resolvePropertyName("dp", BCcgEntityMetadata.DEALER_PERSON_EO.LAST_NAME)));
		criteria.addOrder(Order.asc(resolvePropertyName("dp", BCcgEntityMetadata.DEALER_PERSON_EO.FIRST_NAME)));

		List<BCcDealerPersonEO> dealerPersonList = findAll(criteria);
		return dealerPersonList;
	}

	@Override
	public Long countDealerPersons(BCcDataId aMandantId, BCcDataId aDealerId) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcDealerPersonEO.class, "dp");
		criteria.createAlias(resolvePropertyName("dp", BCcgEntityMetadata.DEALER_PERSON_EO.DEALER), "d");

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.MANDANT, BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		if (aDealerId != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.DEALER_ID), aDealerId));
		}

		Long result = getCount(criteria);
		return result;
	}

	@Override
	public List<BCiDealerPersonItemOTO> getDealerPersonItemList(BCcDataId aDealerId, BCiDataFilterITO<?> aDataFilter) {

		BCcDealerPersonForGridCriteriaBuilder criteriaBuilder = createDealerPersonForGridCriteriaBuilder(aDealerId);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);

		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdDealerPersonItemOTO.class));

		List<BCiDealerPersonItemOTO> list = findByCriteria(criteria, aDataFilter);

		return list;
	}

	@Override
	public Long getDealerPersonItemCount(BCcDataId aDealerId, BCiDataFilterITO<?> aDataFilter) {

		BCcDealerPersonForGridCriteriaBuilder criteriaBuilder = createDealerPersonForGridCriteriaBuilder(aDealerId);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		Long count = this.getCount(criteria);
		return count;
	}

	private BCcDealerPersonForGridCriteriaBuilder createDealerPersonForGridCriteriaBuilder(BCcDataId aDealerId) {
		BCcDealerPersonForGridCriteriaBuilder criteriaBuilder = new BCcDealerPersonForGridCriteriaBuilder(aDealerId);
		return criteriaBuilder;
	}

	private BCcDealerEO findDealerByProperty(BCcDataId aMandantId, String aSearchPropertyName, Object aSearchPropertyValue) {

		DetachedCriteria criteria = BCsCommonDaoUtils.createMandantDependantEOByPropertyCriteria(
				BCcDealerEO.class,
				aMandantId,
				BCcgEntityMetadata.DEALER_EO.MANDANT,
				aSearchPropertyName,
				aSearchPropertyValue);

		BCcDealerEO dealerEO = findUniqueByCriteria(BCcDealerEO.class, false, criteria);
		return dealerEO;
	}

	@Override
	public BCcExternalDealerPersonEO findExternalDealerPerson(BCcDataId aExternalSystemId, String aExternalDealerPersonIdent) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalDealerPersonEO.class, "edp");

		criteria.add(Restrictions.eq(
				resolvePropertyName("edp", BCcgEntityMetadata.EXTERNAL_DEALER_PERSON_EO.EXTERNAL_DEALER_PERSON_IDENT),
				aExternalDealerPersonIdent));
		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"edp",
						BCcgEntityMetadata.EXTERNAL_DEALER_PERSON_EO.EXTERNAL_SYSTEM,
						BCcgEntityMetadata.EXTERNAL_SYSTEM_EO.EXTERNAL_SYSTEM_ID),
				aExternalSystemId));

		BCcExternalDealerPersonEO externalDealerPersonEO = findUniqueByCriteria(BCcExternalDealerPersonEO.class, false, criteria);
		return externalDealerPersonEO;
	}

	@Override
	public String findLastExternalDealerPersonIdent(BCcDataId aExternalSystemId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalDealerPersonEO.class, "edp");

		criteria.setProjection(Projections.max(resolvePropertyName(
				"edp",
				BCcgEntityMetadata.EXTERNAL_DEALER_PERSON_EO.EXTERNAL_DEALER_PERSON_IDENT)));

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"edp",
						BCcgEntityMetadata.EXTERNAL_DEALER_PERSON_EO.EXTERNAL_SYSTEM,
						BCcgEntityMetadata.EXTERNAL_SYSTEM_EO.EXTERNAL_SYSTEM_ID),
				aExternalSystemId));

		List<String> recordList = findAll(criteria);
		if (recordList.isEmpty()) {
			return null;
		}

		return recordList.get(0);
	}

	@Override
	public BCcExternalDealerPersonEO insertExternalDealerPerson(BCcExternalDealerPersonEO aExternalDealerPersonEO) {

		BCcExternalDealerPersonEO externalDealerPersonEO = insertData(aExternalDealerPersonEO, true);
		BCcDealerPersonEO dealerPersonEO = externalDealerPersonEO.getDealerPerson();
		dealerPersonEO.getExternalDealerPersonCollection().add(externalDealerPersonEO);

		return externalDealerPersonEO;
	}

	@Override
	public BCcDealerDocumentEO getDealerDocument(BCcDataId aDealerDocumentId, LockMode aLockMode) {
		BCcDealerDocumentEO dealerDocumentEO = resolveData(BCcDealerDocumentEO.class, aDealerDocumentId, aLockMode);
		return dealerDocumentEO;
	}

	@Override
	public BCcDealerDocumentEO insertDealerDocument(BCcDealerDocumentEO aDealerDocumentEO) {
		BCcDealerDocumentEO dealerDocumentEO = insertData(aDealerDocumentEO, true);

		BCcDealerEO dealerEO = dealerDocumentEO.getDealer();
		dealerEO.getDealerDocumentCollection().add(dealerDocumentEO);

		return dealerDocumentEO;
	}

	@Override
	public void deleteDealerDocument(BCcDealerDocumentEO aDealerDocumentEO) {
		BCcDealerEO dealerEO = aDealerDocumentEO.getDealer();
		dealerEO.getDealerDocumentCollection().remove(aDealerDocumentEO);

		deleteData(aDealerDocumentEO);
	}

	@Override
	public List<BCiDealerDocumentItemOTO> getDealerDocumentItemList(BCcDataId aDealerId, BCiDataFilterITO<?> aDataFilter) {

		BCcDealerDocumentCriteriaBuilder criteriaBuilder = createDealerDocumentCriteriaBuilder(aDealerId);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);

		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdDealerDocumentItemOTO.class));

		List<BCiDealerDocumentItemOTO> list = findByCriteria(criteria, aDataFilter);
		return list;
	}

	@Override
	public Long getDealerDocumentItemCount(BCcDataId aDealerId, BCiDataFilterITO<?> aDataFilter) {

		BCcDealerDocumentCriteriaBuilder criteriaBuilder = createDealerDocumentCriteriaBuilder(aDealerId);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		Long count = this.getCount(criteria);
		return count;
	}

	private BCcDealerDocumentCriteriaBuilder createDealerDocumentCriteriaBuilder(BCcDataId aDealerId) {
		BCcDealerDocumentCriteriaBuilder criteriaBuilder = new BCcDealerDocumentCriteriaBuilder(aDealerId);
		return criteriaBuilder;
	}
}
