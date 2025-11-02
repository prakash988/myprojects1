package com.bcpraha.prj.psafs.dal.dao.contact;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.LockMode;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Disjunction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.sql.JoinType;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.criterion.BCsRestrictions;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactState;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTargetType;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTrafficLight;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactType;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCcgdContactItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCcgdContactProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCiContactItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCiContactProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCigdContactItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.report.BCcgdContactFrequencyPerCustomerReportQuarterDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.report.BCcgdContactFrequencyReportMonthDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.report.BCiContactFrequencyPerCustomerReportQuarterDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.report.BCiContactFrequencyReportMonthDataOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactForGridEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactMandantGroupEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactParticipantEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactPersonEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactProtocolEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcContactDAO}
 * </p>
 * <p>
 * Description: Contact DAO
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
public class BCcContactDAO extends BCcCommonDAO implements BCiContactDAO {

	@Override
	public BCcContactCategoryEO getContactCategory(BCcDataId aContactCategoryId) {
		BCcContactCategoryEO contactCategoryEO = resolveData(BCcContactCategoryEO.class, aContactCategoryId, LockMode.NONE);
		return contactCategoryEO;
	}

	@Override
	public List<BCcContactCategoryEO> getContactCategoryList(BCcDataId aMandantId, BCnContactTargetType aContactTargetType) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcContactCategoryEO.class, "cc");

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							"cc",
							BCcgEntityMetadata.CONTACT_CATEGORY_EO.MANDANT,
							BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		if (BCnContactTargetType.DEALER.equals(aContactTargetType)) {
			criteria.add(Restrictions.eq(resolvePropertyName("cc", BCcgEntityMetadata.CONTACT_CATEGORY_EO.DEALER_CATEGORY), true));
		}
		else if (BCnContactTargetType.CUSTOMER.equals(aContactTargetType)) {
			criteria.add(Restrictions.eq(resolvePropertyName("cc", BCcgEntityMetadata.CONTACT_CATEGORY_EO.CUSTOMER_CATEGORY), true));
		}

		criteria.addOrder(Order.asc(resolvePropertyName("cc", BCcgEntityMetadata.CONTACT_CATEGORY_EO.CONTACT_CATEGORY_NAME)));

		List<BCcContactCategoryEO> customerOriginList = findAll(criteria);
		return customerOriginList;
	}

	@Override
	public BCcContactCategoryEO findLinkedContactCategory(BCcDataId aContactCategoryId, BCnMandant aLinkedMandant) {
		BCcContactCategoryEO contactCategoryEO = resolveData(BCcContactCategoryEO.class, aContactCategoryId, LockMode.NONE);

		if (BCsObjectUtils.objectsEqual(contactCategoryEO.getMandant().getMandant(), aLinkedMandant)) {
			throw new IllegalArgumentException("The linked mandant and the contract category context is the same!");
		}

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcContactCategoryEO.class, "cc");
		criteria.createAlias(resolvePropertyName("cc", BCcgEntityMetadata.CONTACT_CATEGORY_EO.MANDANT), "m");

		criteria.add(Restrictions.eq(resolvePropertyName("m", BCcgEntityMetadata.MANDANT_EO.MANDANT), aLinkedMandant));
		criteria.add(Restrictions.eq(
				resolvePropertyName("cc", BCcgEntityMetadata.CONTACT_CATEGORY_EO.CONTACT_CATEGORY_CODE),
				contactCategoryEO.getContactCategoryCode()));

		BCcContactCategoryEO linkedContactCategoryEO = findUniqueByCriteria(BCcContactCategoryEO.class, false, criteria);
		return linkedContactCategoryEO;
	}

	@Override
	public BCcContactEO getContact(BCcDataId aContactId, LockMode aLockMode) {
		BCcContactEO contactEO = resolveData(BCcContactEO.class, aContactId, aLockMode);
		return contactEO;
	}

	@Override
	public BCcContactEO insertContact(BCcContactEO aContactEO) {
		BCcContactEO contactEO = insertData(aContactEO, true);
		return contactEO;
	}

	@Override
	public void updateContact(BCcContactEO aContactEO) {
		updateData(aContactEO);
	}

	@Override
	public void deleteContact(BCcContactEO aContactEO) {
		BCcContactMandantGroupEO contactMandantGroupEO = findContactMandantGroup(aContactEO.getContactId());
		if (contactMandantGroupEO != null) {
			deleteContactMandantGroup(contactMandantGroupEO);
		}

		deleteData(aContactEO);
	}

	@Override
	public List<BCcContactEO> getLinkedContactList(BCcDataId aContactId) {
		BCcContactMandantGroupEO contactMandantGroupEO = findContactMandantGroup(aContactId);
		if (contactMandantGroupEO == null) {
			return Collections.emptyList();
		}

		List<BCcContactEO> linkedContactList = new ArrayList<>();

		BCcContactEO peugeotContactEO = contactMandantGroupEO.getPeugeotContact();
		if (!BCsObjectUtils.objectsEqual(peugeotContactEO.getContactId(), aContactId)) {
			linkedContactList.add(peugeotContactEO);
		}

		BCcContactEO citroenContactEO = contactMandantGroupEO.getCitroenContact();
		if (!BCsObjectUtils.objectsEqual(citroenContactEO.getContactId(), aContactId)) {
			linkedContactList.add(citroenContactEO);
		}

		BCcContactEO dsContactEO = contactMandantGroupEO.getDsContact();
		if (dsContactEO != null && !BCsObjectUtils.objectsEqual(dsContactEO.getContactId(), aContactId)) {
			linkedContactList.add(dsContactEO);
		}

		return linkedContactList;
	}

	@Override
	public BCcContactParticipantEO getContactParticipant(BCcDataId aContactParticipantId, LockMode aLockMode) {
		BCcContactParticipantEO contactParticipantEO = resolveData(BCcContactParticipantEO.class, aContactParticipantId, aLockMode);
		return contactParticipantEO;
	}

	@Override
	public BCcContactParticipantEO insertContactParticipant(BCcContactParticipantEO aContactParticipantEO) {
		BCcContactParticipantEO contactParticipantEO = insertData(aContactParticipantEO, true);

		BCcContactEO contactEO = contactParticipantEO.getContact();
		contactEO.getContactParticipantCollection().add(contactParticipantEO);

		return contactParticipantEO;
	}

	@Override
	public void deleteContactParticipant(BCcContactParticipantEO aContactParticipantEO) {
		BCcContactEO contactEO = aContactParticipantEO.getContact();
		contactEO.getContactParticipantCollection().remove(aContactParticipantEO);

		deleteData(aContactParticipantEO);
	}

	@Override
	public BCcContactProtocolEO getContactProtocol(BCcDataId aContactProtocolId, LockMode aLockMode) {
		BCcContactProtocolEO contactProtocolEO = resolveData(BCcContactProtocolEO.class, aContactProtocolId, aLockMode);
		return contactProtocolEO;
	}

	@Override
	public BCcContactProtocolEO insertContactProtocol(BCcContactProtocolEO aContactProtocolEO) {
		BCcContactProtocolEO contactProtocolEO = insertData(aContactProtocolEO, true);

		BCcContactEO contactEO = contactProtocolEO.getContact();
		contactEO.getContactProtocolCollection().add(contactProtocolEO);

		return contactProtocolEO;
	}

	@Override
	public void deleteContactProtocol(BCcContactProtocolEO aContactProtocolEO) {
		BCcContactEO contactEO = aContactProtocolEO.getContact();
		contactEO.getContactProtocolCollection().remove(aContactProtocolEO);

		deleteData(aContactProtocolEO);
	}

	@Override
	public BCcContactDocumentEO getContactDocument(BCcDataId aContactDocumentId, LockMode aLockMode) {
		BCcContactDocumentEO contactDocumentEO = resolveData(BCcContactDocumentEO.class, aContactDocumentId, aLockMode);
		return contactDocumentEO;
	}

	@Override
	public BCcContactDocumentEO insertContactDocument(BCcContactDocumentEO aContactDocumentEO) {
		BCcContactDocumentEO contactDocumentEO = insertData(aContactDocumentEO, true);

		BCcContactEO contactEO = contactDocumentEO.getContact();
		contactEO.getContactDocumentCollection().add(contactDocumentEO);

		return contactDocumentEO;
	}

	@Override
	public void deleteContactDocument(BCcContactDocumentEO aContactDocumentEO) {
		BCcContactEO contactEO = aContactDocumentEO.getContact();
		contactEO.getContactDocumentCollection().remove(aContactDocumentEO);

		deleteData(aContactDocumentEO);
	}

	@Override
	public List<BCcContactEO> getContactList(
			BCcDataId aMandantId,
			BCnContactState aContactState,
			BCcDataId[] aResponsibleUserIds,
			BCnContactTargetType aContactTargetType,
			BCnContactType[] aContactTypes,
			BCcDataId aCustomerClassificationId,
			Boolean aIsDirectCustomerCare,
			Date aDateFrom,
			Date aDateTo) {

		String contactAlias = "c";

		DetachedCriteria criteria = appendContactListConditions(
				DetachedCriteria.forClass(BCcContactEO.class, contactAlias),
				contactAlias,
				aMandantId,
				aContactState,
				aResponsibleUserIds,
				aContactTargetType,
				aContactTypes,
				aCustomerClassificationId,
				aIsDirectCustomerCare,
				aDateFrom,
				aDateTo);

		List<BCcContactEO> result = findAll(criteria);
		return result;
	}

	private DetachedCriteria appendContactListConditions(
			DetachedCriteria aCriteria,
			String aContactAlias,
			BCcDataId aMandantId,
			BCnContactState aContactState,
			BCcDataId[] aResponsibleUserIds,
			BCnContactTargetType aContactTargetType,
			BCnContactType[] aContactTypes,
			BCcDataId aCustomerClassificationId,
			Boolean aIsDirectCustomerCare,
			Date aContactStartDateFrom,
			Date aContactEndDateTo) {

		aCriteria.createAlias(resolvePropertyName(aContactAlias, BCcgEntityMetadata.CONTACT_EO.RESPONSIBLE_USER), aContactAlias + "u");

		if (aContactStartDateFrom != null) {
			aCriteria.add(Restrictions.ge(
					resolvePropertyName(aContactAlias, BCcgEntityMetadata.CONTACT_EO.CONTACT_START_DATE),
					aContactStartDateFrom));
		}

		if (aContactEndDateTo != null) {
			aCriteria.add(Restrictions.le(resolvePropertyName(aContactAlias, BCcgEntityMetadata.CONTACT_EO.CONTACT_END_DATE), aContactEndDateTo));
		}

		if (aContactState != null) {
			aCriteria.add(Restrictions.eq(resolvePropertyName(aContactAlias, BCcgEntityMetadata.CONTACT_EO.CONTACT_STATE), aContactState));
		}

		if (aResponsibleUserIds != null) {
			aCriteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName(aContactAlias + "u", BCcgEntityMetadata.USER_EO.USER_ID),
					aResponsibleUserIds, false));
		}

		if (aContactTypes != null) {
			aCriteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName(aContactAlias, BCcgEntityMetadata.CONTACT_EO.CONTACT_TYPE),
					aContactTypes, false));
		}

		if (BCnContactTargetType.CUSTOMER.equals(aContactTargetType)) {

			aCriteria.createAlias(resolvePropertyName(aContactAlias, BCcgEntityMetadata.CONTACT_EO.CUSTOMER), aContactAlias + "c");
			aCriteria.createAlias(resolvePropertyName(aContactAlias + "c", BCcgEntityMetadata.CUSTOMER_EO.DEALER), aContactAlias + "cd");
			aCriteria.add(Restrictions.eq(resolvePropertyName(
					aContactAlias + "cd",
					BCcgEntityMetadata.DEALER_EO.MANDANT,
					BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));

			if (aCustomerClassificationId != null) {
				aCriteria.add(Restrictions.eq(resolvePropertyName(
						aContactAlias + "c",
						BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_CLASSIFICATION,
						BCcgEntityMetadata.CUSTOMER_CLASSIFICATION_EO.CUSTOMER_CLASSIFICATION_ID), aCustomerClassificationId));
			}

			if (aIsDirectCustomerCare != null) {
				aCriteria.add(Restrictions.eq(
						resolvePropertyName(aContactAlias + "c", BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_CARE_TYPE),
						aIsDirectCustomerCare ? BCnCustomerCareType.KEY_ACCOUNT_MANAGER : BCnCustomerCareType.DEALER));
			}
		}
		else if (BCnContactTargetType.DEALER.equals(aContactTargetType)) {
			aCriteria.createAlias(resolvePropertyName(aContactAlias, BCcgEntityMetadata.CONTACT_EO.DEALER), aContactAlias + "d");
			aCriteria.add(Restrictions.eq(resolvePropertyName(
					aContactAlias + "d",
					BCcgEntityMetadata.DEALER_EO.MANDANT,
					BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));
		}
		else {
			aCriteria.createAlias(
					resolvePropertyName(aContactAlias, BCcgEntityMetadata.CONTACT_EO.CUSTOMER),
					aContactAlias + "c",
					JoinType.LEFT_OUTER_JOIN);
			aCriteria.createAlias(
					resolvePropertyName(aContactAlias + "c", BCcgEntityMetadata.CUSTOMER_EO.DEALER),
					aContactAlias + "cd",
					JoinType.LEFT_OUTER_JOIN);
			aCriteria.createAlias(
					resolvePropertyName(aContactAlias + "cd", BCcgEntityMetadata.DEALER_EO.MANDANT),
					aContactAlias + "cdm",
					JoinType.LEFT_OUTER_JOIN);
			aCriteria.createAlias(
					resolvePropertyName(aContactAlias, BCcgEntityMetadata.CONTACT_EO.DEALER),
					aContactAlias + "d",
					JoinType.LEFT_OUTER_JOIN);
			aCriteria.createAlias(
					resolvePropertyName(aContactAlias + "d", BCcgEntityMetadata.DEALER_EO.MANDANT),
					aContactAlias + "dm",
					JoinType.LEFT_OUTER_JOIN);
			aCriteria.add(Restrictions.or(
					Restrictions.eq(resolvePropertyName(aContactAlias + "cdm", BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId),
					Restrictions.eq(resolvePropertyName(aContactAlias + "dm", BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId)));
		}

		return aCriteria;
	}

	/**
	 * Resolves list of contact protocols
	 *
	 * @param aContactId Identifier of the contact
	 * @return list of contact protocols
	 */
	@Override
	public List<BCiContactProtocolItemOTO> getContactProtocolList(BCcDataId aContactId) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcContactProtocolEO.class, "cp");

		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(
				Projections.property(BCcgEntityMetadata.CONTACT_PROTOCOL_EO.CONTACT_PROTOCOL_ID),
				BCcgTOMetadata.CONTACT_CONTACT_PROTOCOL_ITEM_OTO.CONTACT_PROTOCOL_ID);
		projectionList.add(
				Projections.property(BCcgEntityMetadata.CONTACT_PROTOCOL_EO.KEYWORD),
				BCcgTOMetadata.CONTACT_CONTACT_PROTOCOL_ITEM_OTO.KEYWORD);
		projectionList.add(
				Projections.property(BCcgEntityMetadata.CONTACT_PROTOCOL_EO.DESCRIPTION),
				BCcgTOMetadata.CONTACT_CONTACT_PROTOCOL_ITEM_OTO.DESCRIPTION);
		projectionList.add(
				Projections.property(BCcgEntityMetadata.CONTACT_PROTOCOL_EO.DECISION),
				BCcgTOMetadata.CONTACT_CONTACT_PROTOCOL_ITEM_OTO.DECISION);
		projectionList.add(
				Projections.property(BCcgEntityMetadata.CONTACT_PROTOCOL_EO.RESPONSIBILITY),
				BCcgTOMetadata.CONTACT_CONTACT_PROTOCOL_ITEM_OTO.RESPONSIBILITY);
		projectionList.add(
				Projections.property(BCcgEntityMetadata.CONTACT_PROTOCOL_EO.DEADLINE),
				BCcgTOMetadata.CONTACT_CONTACT_PROTOCOL_ITEM_OTO.DEADLINE);

		criteria.setProjection(projectionList);

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"cp",
						BCcgEntityMetadata.CONTACT_PROTOCOL_EO.CONTACT,
						BCcgEntityMetadata.CONTACT_EO.CONTACT_ID),
				aContactId));

		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdContactProtocolItemOTO.class));

		criteria.addOrder(Order.asc(resolvePropertyName("cp", BCcgEntityMetadata.CONTACT_PROTOCOL_EO.SORT_ORDER)));

		List<BCiContactProtocolItemOTO> list = findAll(criteria);

		return list;
	}

	@Override
	public BCiRecordPositionInResultSetOTO getContactPositionByFilter(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			BCcDataId aContactId,
			Boolean aIsConfidential,
			BCiDataFilterITO<?> aDataFilter) {

		BCcContactForGridCriteriaBuilder criteriaBuilder = createContactForGridCriteriaBuilder(
				aMandantId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				aDealerId,
				aCustomerId,
				aIsConfidential);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, true);

		BCiRecordPositionInResultSetOTO recordPositionInResultSetOTO = resolveRecordPositionInResultSet(
				criteria,
				BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CONTACT_ID,
				aContactId,
				aDataFilter.getRecordCount());

		return recordPositionInResultSetOTO;
	}

	@Override
	public List<BCiContactItemOTO> getContactItemList(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			Boolean aIsConfidential,
			BCiDataFilterITO<?> aDataFilter) {

		BCcContactForGridCriteriaBuilder criteriaBuilder = createContactForGridCriteriaBuilder(
				aMandantId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				aDealerId,
				aCustomerId,
				aIsConfidential);

		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdContactItemOTO.class));

		List<BCiContactItemOTO> list = findByCriteria(criteria, aDataFilter);

		for (BCiContactItemOTO contactItemOTO : list) {
			BCcDataId contactId = contactItemOTO.getContactId();
			List<BCiContactProtocolItemOTO> contactProtocolList = getContactProtocolList(contactId);

			((BCigdContactItemOTO) contactItemOTO).setContactProtocolList(contactProtocolList);
		}

		return list;
	}

	@Override
	public Long getContactCount(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			Boolean aIsConfidential,
			BCiDataFilterITO<?> aDataFilter) {

		BCcContactForGridCriteriaBuilder criteriaBuilder = createContactForGridCriteriaBuilder(
				aMandantId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				aDealerId,
				aCustomerId,
				aIsConfidential);

		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);
		Long count = this.getCount(criteria);

		return count;
	}

	private BCcContactForGridCriteriaBuilder createContactForGridCriteriaBuilder(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			Boolean aIsConfidential) {

		BCcContactForGridCriteriaBuilder contactForGridCriteriaBuilder = new BCcContactForGridCriteriaBuilder(
				aMandantId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				aDealerId,
				aCustomerId,
				aIsConfidential);

		return contactForGridCriteriaBuilder;
	}

	@Override
	public Map<BCnContactTrafficLight, Integer> getContactOverviewMap(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId aResponsibleUserId,
			Boolean aIsConfidential) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcContactForGridEO.class, "cg");

		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(Projections.groupProperty(resolvePropertyName("cg", BCcgEntityMetadata.CONTACT_FOR_GRID_EO.TRAFFIC_LIGHT)));
		projectionList.add(Projections.count(resolvePropertyName("cg", BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CONTACT_ID)));

		criteria.setProjection(projectionList);

		BCsContactDaoUtils.appendContactConditions(
				criteria,
				aMandantId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				null,
				null,
				aIsConfidential,
				"cg");

		criteria.add(Restrictions.eq(
				resolvePropertyName("cg", BCcgEntityMetadata.CONTACT_FOR_GRID_EO.RESPONSIBLE_USER_ID),
				aResponsibleUserId));
		criteria.add(Restrictions.eq(resolvePropertyName("cg", BCcgEntityMetadata.CONTACT_FOR_GRID_EO.CONTACT_STATE), BCnContactState.PLANNED));

		List<Object[]> dataList = findAll(criteria);

		Map<BCnContactTrafficLight, Integer> contactOverviewMap = new HashMap<>();
		for (Object[] values : dataList) {
			BCnContactTrafficLight trafficLight = (BCnContactTrafficLight) values[0];
			Long contactCount = (Long) values[1];

			contactOverviewMap.put(trafficLight, contactCount == null ? null : contactCount.intValue());
		}

		return contactOverviewMap;
	}

	@Override
	public List<BCiContactFrequencyReportMonthDataOTO> getContactFrequencyReportDataList(
			BCcDataId aMandantId,
			BCcDataId[] aResponsibleUserIds,
			BCnContactTargetType aContactTargetType,
			BCnContactType[] aContactTypes,
			BCcDataId aCustomerClassificationId,
			Boolean aIsDirectCustomerCare,
			Date aContactStartDateFrom,
			Date aContactEndDateTo) {

		String contactAlias = "c";

		DetachedCriteria criteria = appendContactListConditions(
				DetachedCriteria.forClass(BCcContactEO.class, contactAlias),
				contactAlias,
				aMandantId,
				BCnContactState.CLOSED,
				aResponsibleUserIds,
				aContactTargetType,
				aContactTypes,
				aCustomerClassificationId,
				aIsDirectCustomerCare,
				aContactStartDateFrom,
				aContactEndDateTo);

		// "cu" ~ contact.responsibleUser

		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(
				Projections.groupProperty(resolvePropertyName(contactAlias + "u", BCcgEntityMetadata.USER_EO.USER_ID)),
				BCcgTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_REPORT_MONTH_DATA_OTO.RESPONSIBLE_USER_ID);

		projectionList.add(
				Projections.groupProperty(resolvePropertyName(contactAlias + "u", BCcgEntityMetadata.USER_EO.FIRST_NAME)),
				BCcgTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_REPORT_MONTH_DATA_OTO.RESPONSIBLE_USER_FIRST_NAME);

		projectionList.add(
				Projections.groupProperty(resolvePropertyName(contactAlias + "u", BCcgEntityMetadata.USER_EO.LAST_NAME)),
				BCcgTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_REPORT_MONTH_DATA_OTO.RESPONSIBLE_USER_LAST_NAME);

		projectionList.add(Projections.rowCount(), BCcgTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_REPORT_MONTH_DATA_OTO.CONTACT_COUNT);

		criteria.setProjection(projectionList);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdContactFrequencyReportMonthDataOTO.class));

		List<BCiContactFrequencyReportMonthDataOTO> contactFrequencyList = findAll(criteria);
		return contactFrequencyList;
	}

	@Override
	public List<BCiContactFrequencyPerCustomerReportQuarterDataOTO> getContactFrequencyPerCustomerReportDataList(
			BCcDataId aMandantId,
			BCcDataId[] aResponsibleUserIds,
			BCnContactType[] aContactTypes,
			BCcDataId aCustomerClassificationId,
			Boolean aIsDirectCustomerCare,
			Date aContactStartDateFrom,
			Date aContactEndDateTo) {

		String contactAlias = "c";

		DetachedCriteria criteria = appendContactListConditions(
				DetachedCriteria.forClass(BCcContactEO.class, contactAlias),
				contactAlias,
				aMandantId,
				BCnContactState.CLOSED,
				aResponsibleUserIds,
				BCnContactTargetType.CUSTOMER,
				aContactTypes,
				aCustomerClassificationId,
				aIsDirectCustomerCare,
				aContactStartDateFrom,
				aContactEndDateTo);

		// "cc" ~ contact.customer
		// "cu" ~ contact.responsibleUser

		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(
				Projections.groupProperty(resolvePropertyName(contactAlias + "c", BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID)),
				BCcgTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT_QUARTER_DATA_OTO.CUSTOMER_ID);
		projectionList.add(
				Projections.groupProperty(resolvePropertyName(contactAlias + "c", BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_NAME)),
				BCcgTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT_QUARTER_DATA_OTO.CUSTOMER_NAME);
		projectionList.add(
				Projections.groupProperty(resolvePropertyName(contactAlias + "u", BCcgEntityMetadata.USER_EO.USER_ID)),
				BCcgTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT_QUARTER_DATA_OTO.RESPONSIBLE_USER_ID);
		projectionList.add(
				Projections.groupProperty(resolvePropertyName(contactAlias + "u", BCcgEntityMetadata.USER_EO.FIRST_NAME)),
				BCcgTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT_QUARTER_DATA_OTO.RESPONSIBLE_USER_FIRST_NAME);
		projectionList.add(
				Projections.groupProperty(resolvePropertyName(contactAlias + "u", BCcgEntityMetadata.USER_EO.LAST_NAME)),
				BCcgTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT_QUARTER_DATA_OTO.RESPONSIBLE_USER_LAST_NAME);
		projectionList.add(
				Projections.rowCount(),
				BCcgTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT_QUARTER_DATA_OTO.CONTACT_COUNT);

		criteria.setProjection(projectionList);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdContactFrequencyPerCustomerReportQuarterDataOTO.class));

		List<BCiContactFrequencyPerCustomerReportQuarterDataOTO> contactFrequencyList = findAll(criteria);
		return contactFrequencyList;
	}

	@Override
	public List<BCcContactMandantGroupEO> getContactMandantGroupList(BCcDataId aCustomerId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcContactMandantGroupEO.class, "cmg");
		criteria.createAlias(resolvePropertyName("cmg", BCcgEntityMetadata.CONTACT_MANDANT_GROUP_EO.PEUGEOT_CONTACT), "pc");
		criteria.createAlias(resolvePropertyName("cmg", BCcgEntityMetadata.CONTACT_MANDANT_GROUP_EO.CITROEN_CONTACT), "cc");
		criteria.createAlias(
				resolvePropertyName("cmg", BCcgEntityMetadata.CONTACT_MANDANT_GROUP_EO.DS_CONTACT),
				"dc",
				JoinType.LEFT_OUTER_JOIN);
		criteria.createAlias(resolvePropertyName("dc", BCcgEntityMetadata.CONTACT_EO.CUSTOMER), "dcc", JoinType.LEFT_OUTER_JOIN);

		Disjunction disjunction = Restrictions.disjunction();
		disjunction.add(Restrictions.eq(resolvePropertyName(
				"pc",
				BCcgEntityMetadata.CONTACT_EO.CUSTOMER,
				BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID), aCustomerId));
		disjunction.add(Restrictions.eq(resolvePropertyName(
				"cc",
				BCcgEntityMetadata.CONTACT_EO.CUSTOMER,
				BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID), aCustomerId));
		disjunction.add(Restrictions.eq(resolvePropertyName("dcc", BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID), aCustomerId));

		criteria.add(disjunction);

		List<BCcContactMandantGroupEO> contactMandantGroupList = findAll(criteria);
		return contactMandantGroupList;
	}

	@Override
	public BCcContactMandantGroupEO findContactMandantGroup(BCcDataId aContactId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcContactMandantGroupEO.class, "cmg");
		criteria.createAlias(
				resolvePropertyName("cmg", BCcgEntityMetadata.CONTACT_MANDANT_GROUP_EO.DS_CONTACT),
				"dc",
				JoinType.LEFT_OUTER_JOIN);

		Disjunction disjunction = Restrictions.disjunction();
		disjunction.add(Restrictions.eq(resolvePropertyName(
				"cmg",
				BCcgEntityMetadata.CONTACT_MANDANT_GROUP_EO.PEUGEOT_CONTACT,
				BCcgEntityMetadata.CONTACT_EO.CONTACT_ID), aContactId));
		disjunction.add(Restrictions.eq(resolvePropertyName(
				"cmg",
				BCcgEntityMetadata.CONTACT_MANDANT_GROUP_EO.CITROEN_CONTACT,
				BCcgEntityMetadata.CONTACT_EO.CONTACT_ID), aContactId));
		disjunction.add(Restrictions.eq(resolvePropertyName("dc", BCcgEntityMetadata.CONTACT_EO.CONTACT_ID), aContactId));

		criteria.add(disjunction);

		BCcContactMandantGroupEO contactMandantGroupEO = findUniqueByCriteria(BCcContactMandantGroupEO.class, false, criteria);
		return contactMandantGroupEO;
	}

	@Override
	public BCcContactMandantGroupEO insertContactMandantGroup(BCcContactMandantGroupEO aContactMandantGroupEO) {
		BCcContactMandantGroupEO contactMandantGroupEO = insertData(aContactMandantGroupEO, true);
		return contactMandantGroupEO;
	}

	@Override
	public void deleteContactMandantGroup(BCcContactMandantGroupEO aContactMandantGroupEO) {
		deleteData(aContactMandantGroupEO);
	}

	/* Contact person */

	@Override
	public BCcContactPersonEO getContactPerson(BCcDataId aContactPersonId, LockMode aLockMode) {
		BCcContactPersonEO contactPersonEO = resolveData(BCcContactPersonEO.class, aContactPersonId, aLockMode);
		return contactPersonEO;
	}

	@Override
	public BCcContactPersonEO insertContactPerson(BCcContactPersonEO aContactPersonEO) {
		BCcContactPersonEO contactPersonEO = insertData(aContactPersonEO, true);
		return contactPersonEO;
	}

	@Override
	public void deleteContactPerson(BCcContactPersonEO aContactPersonEO) {
		deleteData(aContactPersonEO);
	}

	@Override
	public boolean resolveIsContactPersonReferenced(BCcDataId aContactPersonId) {

		boolean referenced = BCsCommonDaoUtils.resolveIsDataReferenced(new Class<?>[] {
				BCcContactParticipantEO.class,

		}, new String[] {
				BCcgEntityMetadata.CONTACT_PARTICIPANT_EO.CONTACT_PERSON,

		}, BCcgEntityMetadata.CONTACT_PERSON_EO.CONTACT_PERSON_ID, aContactPersonId, getHibernateTemplate());

		return referenced;
	}
}
