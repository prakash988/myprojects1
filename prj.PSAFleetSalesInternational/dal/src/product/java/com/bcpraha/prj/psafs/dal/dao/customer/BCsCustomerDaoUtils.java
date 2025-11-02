package com.bcpraha.prj.psafs.dal.dao.customer;

import static com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory.createDetachedQueryFrom;

import java.util.Collection;
import java.util.List;
import java.util.function.BiConsumer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerProtocolCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerLeaserType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCsProtocolDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolTypeEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCsCustomerDaoUtils}
 * </p>
 * <p>
 * Description: Customer DAO utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.11.2017 9:41
 */
public class BCsCustomerDaoUtils {

	/**
	 * Appends customer dealer access condition
	 *
	 * @param aQuery query
	 * @param aDealerIdList dealer id list
	 * @param aCustomerIdMetadata customer id metadata
	 * @param aAliasPrefix alias prefix
	 */
	public static void appendCustomerDealerCondition(
			HibernateQuery<?> aQuery,
			List<BCcDataId> aDealerIdList,
			BCcgDataIdMetadata aCustomerIdMetadata,
			String aAliasPrefix) {

		if (aDealerIdList == null) {
			return;
		}

		Predicate customerDealerPredicate = createCustomerDealerPredicate(aDealerIdList, aCustomerIdMetadata, aAliasPrefix);
		aQuery.where(customerDealerPredicate);
	}

	/**
	 * Creates customer dealer predicate
	 *
	 * @param aDealerIdList dealer id list
	 * @param aCustomerIdMetadata customer id metadata
	 * @param aAliasPrefix alias prefix
	 * @return predicate
	 */
	public static Predicate createCustomerDealerPredicate(
			List<BCcDataId> aDealerIdList,
			BCcgDataIdMetadata aCustomerIdMetadata,
			String aAliasPrefix) {

		if (aDealerIdList.isEmpty()) {
			return Expressions.booleanTemplate("1=0");
		}

		Predicate customerProtocolPredicate = createCustomerProtocolPredicate(
				aCustomerIdMetadata,
				aAliasPrefix,
				null,
				(aProtocolQuery, aProtocolMetadata) -> BCsProtocolDaoUtils.appendProtocolDealerCondition(
						aProtocolQuery,
						aDealerIdList,
						null,
						aProtocolMetadata,
						aAliasPrefix));
		return customerProtocolPredicate;
	}

	/**
	 * Appends customer protocol financing type condition
	 *
	 * @param aQuery query
	 * @param aCustomerProtocolCondition protocol leaser condition
	 * @param aCustomerIdMetadata customer id metadata
	 * @param aAliasPrefix alias prefix
	 */
	public static void appendCustomerProtocolCondition(
			HibernateQuery<?> aQuery,
			BCiCustomerProtocolCondition aCustomerProtocolCondition,
			BCcgDataIdMetadata aCustomerIdMetadata,
			String aAliasPrefix) {

		if (aCustomerProtocolCondition == null) {
			return;
		}

		Predicate customerProtocolPredicate = createCustomerProtocolPredicate(
				aCustomerProtocolCondition,
				aCustomerIdMetadata,
				aAliasPrefix);
		aQuery.where(customerProtocolPredicate);
	}

	/**
	 * Appends customer protocol condition to the existing protocol query
	 *
	 * @param aCustomerProtocolCondition the customer protocol condition
	 * @param aProtocolQuery the protocol query
	 * @param aProtocolMetadata the protocol metadata
	 * @param aAliasPrefix the alias prefix
	 */
	public static void appendCustomerProtocolCondition(
			BCiCustomerProtocolCondition aCustomerProtocolCondition,
			HibernateQuery<?> aProtocolQuery,
			BCcgProtocolEOMetadata aProtocolMetadata,
			String aAliasPrefix) {

		if (aCustomerProtocolCondition == null) {
			return;
		}

		String prefix = aAliasPrefix != null ? aAliasPrefix : "";

		BCiMarketMandantCondition marketMandantCondition = aCustomerProtocolCondition.getMarketMandantCondition();
		if (marketMandantCondition != null) {
			BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = new BCcgProtocolBaseConditionEOMetadata(prefix + "pbc");
			aProtocolQuery.innerJoin(aProtocolMetadata.protocolBaseCondition, protocolBaseConditionMetadata);

			BCcgProtocolTypeEOMetadata protocolTypeMetadata = new BCcgProtocolTypeEOMetadata(prefix + "pt");
			aProtocolQuery.innerJoin(protocolBaseConditionMetadata.protocolType, protocolTypeMetadata);

			BCsCommonDaoUtils.appendMarketMandantCondition(
					aProtocolQuery,
					marketMandantCondition,
					protocolTypeMetadata.marketMandant.market.marketId,
					protocolTypeMetadata.marketMandant.mandant.mandantId,
					protocolTypeMetadata.marketMandant.marketMandantId);
		}

		Boolean isConfidential = aCustomerProtocolCondition.getIsConfidential();
		if (isConfidential != null) {
			aProtocolQuery.where(aProtocolMetadata.isConfidential.eq(aProtocolMetadata.isConfidential));
		}

		Collection<BCnProtocolState> protocolStateCollection = aCustomerProtocolCondition.getProtocolStateCollection();
		if (protocolStateCollection != null) {
			aProtocolQuery.where(BCsQueryPredicateUtils.createInPredicate(
					aProtocolMetadata.protocolState,
					protocolStateCollection,
					false));
		}

		Collection<BCnProtocolFinancingType> protocolFinancingTypeCollection = aCustomerProtocolCondition.getProtocolFinancingTypeCollection();
		if (protocolFinancingTypeCollection != null) {
			aProtocolQuery.where(BCsQueryPredicateUtils.createInPredicate(
					aProtocolMetadata.protocolFinancingType,
					protocolFinancingTypeCollection,
					false));
		}

		Collection<BCcDataId> dealerIdCollection = aCustomerProtocolCondition.getDealerIdCollection();
		if (dealerIdCollection != null) {
			BCsProtocolDaoUtils.appendProtocolDealerCondition(
					aProtocolQuery,
					dealerIdCollection,
					null,
					aProtocolMetadata.protocolId,
					aProtocolMetadata.protocolDealerAccessType,
					false);
		}

		Collection<BCnCustomerLeaserType> leaserTypeCollection = aCustomerProtocolCondition.getLeaserTypeCollection();
		if (leaserTypeCollection != null) {
			BCsProtocolDaoUtils.appendProtocolLeaserCondition(aProtocolQuery, aProtocolMetadata.protocolId, leaserTypeCollection);
		}
	}

	/**
	 * Creates customer protocol predicate
	 *
	 * @param aCustomerProtocolCondition the customer protocol condition
	 * @param aCustomerIdMetadata customer id metadata
	 * @param aAliasPrefix alias prefix
	 * @return predicate
	 */
	public static Predicate createCustomerProtocolPredicate(
			BCiCustomerProtocolCondition aCustomerProtocolCondition,
			BCcgDataIdMetadata aCustomerIdMetadata,
			String aAliasPrefix) {

		Predicate customerProtocolPredicate = createCustomerProtocolPredicate(
				aCustomerIdMetadata,
				aAliasPrefix,
				aCustomerProtocolCondition.getCustomerRelationTypeCollection(),
				(aProtocolQuery, aProtocolMetadata) -> appendCustomerProtocolCondition(
						aCustomerProtocolCondition,
						aProtocolQuery,
						aProtocolMetadata,
						aAliasPrefix));
		return customerProtocolPredicate;
	}

	private static Predicate createCustomerProtocolPredicate(
			BCcgDataIdMetadata aCustomerIdMetadata,
			String aAliasPrefix,
			Collection<BCnCustomerRelationType> aCustomerRelationTypeCollection,
			BiConsumer<HibernateQuery<BCcProtocolEO>, BCcgProtocolEOMetadata> aProtocolConditionConsumer) {

		BooleanBuilder builder = new BooleanBuilder();

		if (aCustomerRelationTypeCollection == null) {
			builder.or(createCustomerProtocolPredicate(
					aCustomerIdMetadata,
					BCnCustomerRelationType.NONE,
					aAliasPrefix,
					aProtocolConditionConsumer));
			builder.or(createCustomerProtocolPredicate(
					aCustomerIdMetadata,
					BCnCustomerRelationType.MASTER,
					aAliasPrefix,
					aProtocolConditionConsumer));
			builder.or(createCustomerProtocolPredicate(
					aCustomerIdMetadata,
					BCnCustomerRelationType.SLAVE,
					aAliasPrefix,
					aProtocolConditionConsumer));
		}
		else if (!aCustomerRelationTypeCollection.isEmpty()) {
			aCustomerRelationTypeCollection.forEach(e ->
					builder.or(createCustomerProtocolPredicate(
							aCustomerIdMetadata,
							e,
							aAliasPrefix,
							aProtocolConditionConsumer)));
		}
		else {
			builder.and(Expressions.booleanTemplate("1=0"));
		}

		return builder;
	}

	private static Predicate createCustomerProtocolPredicate(
			BCcgDataIdMetadata aCustomerIdMetadata,
			BCnCustomerRelationType aCustomerRelationType,
			String aAliasPrefix,
			BiConsumer<HibernateQuery<BCcProtocolEO>, BCcgProtocolEOMetadata> aProtocolConditionConsumer) {

		String prefix = aAliasPrefix != null ? aAliasPrefix : "";
		BCcgProtocolEOMetadata protocolMetadata = new BCcgProtocolEOMetadata(prefix + "p");

		HibernateQuery<BCcProtocolEO> subQuery = createDetachedQueryFrom(protocolMetadata);
		if (BCnCustomerRelationType.NONE.equals(aCustomerRelationType)) {
			subQuery.where(protocolMetadata.customer.customerId.eq(aCustomerIdMetadata));
		}
		else if (BCnCustomerRelationType.MASTER.equals(aCustomerRelationType)) {
			subQuery.where(protocolMetadata.customer.masterCustomer.customerId.eq(aCustomerIdMetadata));
		}
		else if (BCnCustomerRelationType.SLAVE.equals(aCustomerRelationType)) {
			BCcgCustomerEOMetadata slaveCustomerMetadata = new BCcgCustomerEOMetadata(prefix + "sc");
			subQuery.join(protocolMetadata.customer.slaveCustomerCollection, slaveCustomerMetadata);
			subQuery.where(slaveCustomerMetadata.customerId.eq(aCustomerIdMetadata));
		}
		else {
			throw new IllegalStateException("Unknown customer relation type [" + aCustomerRelationType + "]!");
		}

		if (aProtocolConditionConsumer != null) {
			aProtocolConditionConsumer.accept(subQuery, protocolMetadata);
		}

		return subQuery.select(protocolMetadata.protocolId).exists();
	}

}
