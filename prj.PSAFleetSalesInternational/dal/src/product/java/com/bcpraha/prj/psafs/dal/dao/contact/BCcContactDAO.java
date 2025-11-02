package com.bcpraha.prj.psafs.dal.dao.contact;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.querydsl.query.BCcBeanTransformer;
import com.bcpraha.common.spring.orm.hibernate.BCsQueryDslDaoUtils;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTargetType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCcgdContactProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCiContactItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCiContactProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCigdContactItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactForGridEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactParticipantEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactPersonEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcgContactCategoryEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcgContactForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcgContactParticipantEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcgContactProtocolEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcContactDAO}
 * </p>
 * <p>
 * Description: Contact DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/15/2020 11:30 AM
 */
@Repository
public class BCcContactDAO extends BCcCommonDAO implements BCiContactDAO {

	@Override
	public BCcContactCategoryEO getContactCategory(BCcDataId aContactCategoryId) {
		BCcContactCategoryEO contactCategoryEO = resolveData(BCcContactCategoryEO.class, aContactCategoryId, LockMode.NONE);
		return contactCategoryEO;
	}

	@Override
	public List<BCcContactCategoryEO> getContactCategoryList(BCcDataId aMarketId, BCnContactTargetType aContactTargetType) {

		BCcgContactCategoryEOMetadata metadata = BCcgContactCategoryEOMetadata.contactCategory;
		HibernateQuery<BCcContactCategoryEO> query = createDetachedQueryFrom(metadata);

		if (aMarketId != null) {
			query.where(metadata.market.marketId.eq(aMarketId));
		}

		if (BCnContactTargetType.DEALER.equals(aContactTargetType)) {
			query.where(metadata.dealerCategory.isTrue());
		}
		else if (BCnContactTargetType.CUSTOMER.equals(aContactTargetType)) {
			query.where(metadata.customerCategory.isTrue());
		}

		List<BCcContactCategoryEO> customerOriginList = findAll(query.orderBy(metadata.contactCategoryName.asc()));
		return customerOriginList;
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

		deleteData(aContactEO);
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

	/**
	 * Resolves list of contact protocols
	 *
	 * @param aContactId Identifier of the contact
	 * @return list of contact protocols
	 */
	@Override
	public List<BCiContactProtocolItemOTO> getContactProtocolList(BCcDataId aContactId) {

		BCcgContactProtocolEOMetadata metadata = BCcgContactProtocolEOMetadata.contactProtocol;
		HibernateQuery<BCcContactProtocolEO> query = createDetachedQueryFrom(metadata);

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(6);

		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_PROTOCOL_ITEM_OTO.CONTACT_PROTOCOL_ID, metadata.contactProtocolId);
		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_PROTOCOL_ITEM_OTO.KEYWORD, metadata.keyword);
		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_PROTOCOL_ITEM_OTO.DESCRIPTION, metadata.description);
		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_PROTOCOL_ITEM_OTO.DECISION, metadata.decision);
		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_PROTOCOL_ITEM_OTO.RESPONSIBILITY, metadata.responsibility);
		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_PROTOCOL_ITEM_OTO.DEADLINE, metadata.deadline);

		query.where(metadata.contact.contactId.eq(aContactId));
		query.orderBy(metadata.sortOrder.asc());

		List<BCiContactProtocolItemOTO> list = findAll(query.select(new BCcBeanTransformer<>(
				BCcgdContactProtocolItemOTO.class,
				fieldProjectionMap)));

		return list;
	}

	@Override
	public BCiRecordPositionInResultSetOTO getContactPositionByFilter(
			BCiMarketMandantCondition aMarketMandantCondition, List<BCcDataId> aDealerIdList,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			BCcDataId aContactId,
			Boolean aIsConfidential,
			BCiDataFilterITO<?> aDataFilter) {

		BCcgContactForGridEOMetadata metadata = BCcgContactForGridEOMetadata.contactForGrid;
		HibernateQuery<BCcContactForGridEO> query = createDetachedQueryFrom(metadata);

		BCsContactDaoUtils.appendContactConditions(
				query,
				aMarketMandantCondition,
				aDealerIdList,
				aDealerId,
				aCustomerId,
				aIsConfidential,
				metadata);

		BCiRecordPositionInResultSetOTO recordPositionInResultSetOTO = resolveRecordPositionInResultSet(
				query.select(metadata.contactId),
				metadata.contactId,
				aContactId,
				aDataFilter.getRecordCount());

		return recordPositionInResultSetOTO;
	}

	@Override
	public List<BCiContactItemOTO> getContactItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			List<BCcDataId> aDealerIdList,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			Boolean aIsConfidential,
			BCiDataFilterITO<?> aDataFilter) {

		BCcContactForGridQueryBuilder queryBuilder = createContactForGridQueryBuilder(
				aMarketMandantCondition,
				aDealerIdList,
				aDealerId,
				aCustomerId,
				aIsConfidential);

		HibernateQuery<BCiContactItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiContactItemOTO> list = findAll(query, aDataFilter);

		for (BCiContactItemOTO contactItemOTO : list) {
			BCcDataId contactId = contactItemOTO.getContactId();
			List<BCiContactProtocolItemOTO> contactProtocolList = getContactProtocolList(contactId);

			((BCigdContactItemOTO) contactItemOTO).setContactProtocolList(contactProtocolList);
		}

		return list;
	}

	@Override
	public Long getContactCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			List<BCcDataId> aDealerIdList,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			Boolean aIsConfidential,
			BCiDataFilterITO<?> aDataFilter) {

		BCcContactForGridQueryBuilder queryBuilder = createContactForGridQueryBuilder(
				aMarketMandantCondition,
				aDealerIdList,
				aDealerId,
				aCustomerId,
				aIsConfidential);

		HibernateQuery<BCiContactItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);
		Long count = this.getCount(query);

		return count;
	}

	private BCcContactForGridQueryBuilder createContactForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			List<BCcDataId> aDealerIdList,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			Boolean aIsConfidential) {

		BCcContactForGridQueryBuilder contactForGridQueryBuilder = new BCcContactForGridQueryBuilder(
				aMarketMandantCondition,
				aDealerIdList,
				aDealerId,
				aCustomerId,
				aIsConfidential);

		return contactForGridQueryBuilder;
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

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				Collections.singletonList(BCcgContactParticipantEOMetadata.contactParticipant),
				Collections.singletonList(BCcgContactParticipantEOMetadata.contactParticipant.contactPerson.contactPersonId),
				aContactPersonId,
				getQueryDslTemplate());

		return referenced;
	}
}
