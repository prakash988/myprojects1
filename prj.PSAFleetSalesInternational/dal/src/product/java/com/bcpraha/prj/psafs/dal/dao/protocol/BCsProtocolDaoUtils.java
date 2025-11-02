package com.bcpraha.prj.psafs.dal.dao.protocol;

import static com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory.createDetachedQueryFrom;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.common.hibernate.type.BCcEntityDependentDataId;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerLeaserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolRequestResponsibleUserCondition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestResponsibleUserGroup;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerLeaserEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcgDealerEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolDealerAccessEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolLeaserEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolTypeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMarketMandantEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.EnumPath;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCsProtocolDaoUtils}
 * </p>
 * <p>
 * Description: protocol utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/30/2020 1:41 AM
 */
public final class BCsProtocolDaoUtils {

	private static final String COMPOSITE_PROTOCOL_AUTHORIZATION_DISCOUNT_PREFIX = "COMPOSITE_PROTOCOL_AUTHORIZATION_DISCOUNT_ID:";
	private static final String COMPOSITE_PROTOCOL_CAR_MODEL_PREFIX = "COMPOSITE_PROTOCOL_CAR_MODEL_ID:";
	private static final String COMPOSITE_PROTOCOL_BASE_CONDITION_CAR_MODEL_PREFIX = "COMPOSITE_PROTOCOL_BASE_CONDITION_CAR_MODEL_ID:";
	private static final String COMPOSITE_PROTOCOL_ACCOUNTING_DEFINITION_PREFIX = "COMPOSITE_PROTOCOL_ACCOUNTING_DEFINITION_ID:";
	private static final String DELIMITER = "=";
	private static final String PARTS_DELIMITER = ";";

	private static final String PROTOCOL_CAR_MODEL_TRANSACTION_ID_FIELD_NAME = "protocolCarModelTransaction";
	private static final String PROTOCOL_BASE_CONDITION_CAR_MODEL_TRANSACTION_ID_FIELD_NAME = "protocolBaseConditionCarModelTransaction";
	private static final String PROTOCOL_AUTHORIZATION_CAR_MODEL_FIELD_NAME = "protocolAuthorizationCarModelId";
	private static final String PROMO_CODE_FIELD_NAME = "promoCodeId";
	private static final String RESTRICTION_VALUE_TYPE_FIELD_NAME = "restrictionValueType";
	private static final String SUB_SUB_CHANNEL_VALUE_TYPE_FIELD_NAME = "subSubChannel";

	/**
	 * Constructs {@link BCsProtocolDaoUtils}
	 */
	private BCsProtocolDaoUtils() {
	}

	/**
	 * Append protocol dealer access conditions.
	 *  @param aQuery the query
	 * @param aDealerIdCollection the dealer id collection
	 * @param aMarketMandantEOMetadata the market mandant eo metadata (optional).
 * 		In case the market mandant metadata is NULL, the market mandant is read from protocol - the query has to contain the protocol entity
	 * @param aProtocolEOMetadata the protocol eo metadata
	 * @param aAliasPrefix alias prefix
	 */
	public static void appendProtocolDealerCondition(
			HibernateQuery<?> aQuery,
			Collection<BCcDataId> aDealerIdCollection,
			BCcgMarketMandantEOMetadata aMarketMandantEOMetadata,
			BCcgProtocolEOMetadata aProtocolEOMetadata,
			String aAliasPrefix) {

		if (aDealerIdCollection == null) {
			return;
		}

		BCcgMarketMandantEOMetadata marketMandantEOMetadata;
		if (aMarketMandantEOMetadata == null) {
			String prefix = aAliasPrefix != null ? aAliasPrefix : "";

			BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = new BCcgProtocolBaseConditionEOMetadata(prefix + "pbc");
			aQuery.innerJoin(aProtocolEOMetadata.protocolBaseCondition, protocolBaseConditionMetadata);

			BCcgProtocolTypeEOMetadata protocolTypeMetadata = new BCcgProtocolTypeEOMetadata(prefix + "pt");
			aQuery.innerJoin(protocolBaseConditionMetadata.protocolType, protocolTypeMetadata);

			marketMandantEOMetadata = new BCcgMarketMandantEOMetadata(prefix + "mm");
			aQuery.innerJoin(protocolTypeMetadata.marketMandant, marketMandantEOMetadata);
		}
		else {
			marketMandantEOMetadata = aMarketMandantEOMetadata;
		}

		appendProtocolDealerCondition(
				aQuery,
				aDealerIdCollection,
				marketMandantEOMetadata.marketMandantId,
				aProtocolEOMetadata.protocolId,
				aProtocolEOMetadata.protocolDealerAccessType,
				true);
	}

	/**
	 * Appends protocol dealer access condition
	 *
	 * @param aQuery query
	 * @param aDealerIdCollection dealer id collection
	 * @param aMarketMandantIdMetadata market mandant id metadata (the market mandant of the protocol)
	 * @param aProtocolIdMetadata protocol id metadata
	 * @param aProtocolDealerAccessTypeMetadata protocol dealer access type metadata
	 * @param aMandantMandantDependentAccessibleForAllDealersCondition Indicates whether the market mandant (dealer) condition is added to the "accessible for all dealers"
	 */
	public static void appendProtocolDealerCondition(
			HibernateQuery<?> aQuery,
			Collection<BCcDataId> aDealerIdCollection,
			BCcgDataIdMetadata aMarketMandantIdMetadata,
			BCcgDataIdMetadata aProtocolIdMetadata,
			EnumPath<BCnProtocolDealerAccessType> aProtocolDealerAccessTypeMetadata,
			boolean aMandantMandantDependentAccessibleForAllDealersCondition) {

		if (aDealerIdCollection == null) {
			return;
		}

		Predicate protocolDealerPredicate = createProtocolDealerPredicate(
				aDealerIdCollection,
				aMarketMandantIdMetadata,
				aProtocolIdMetadata,
				aProtocolDealerAccessTypeMetadata,
				aMandantMandantDependentAccessibleForAllDealersCondition);

		aQuery.where(protocolDealerPredicate);
	}

	/**
	 * Creates protocol dealer predicate
	 *
	 * @param aDealerIdCollection the dealer id collection
	 * @param aMarketMandantIdMetadata market mandant id metadata (the market mandant of the protocol)
	 * @param aProtocolIdMetadata protocol id metadata
	 * @param aProtocolDealerAccessTypeMetadata protocol dealer access type metadata
	 * @param aMandantMandantDependentAccessibleForAllDealersCondition Indicates whether the market mandant (dealer) condition is added to the "accessible for all dealers"
	 * @return protocol dealer predicate
	 */
	public static Predicate createProtocolDealerPredicate(
			Collection<BCcDataId> aDealerIdCollection,
			BCcgDataIdMetadata aMarketMandantIdMetadata,
			BCcgDataIdMetadata aProtocolIdMetadata,
			EnumPath<BCnProtocolDealerAccessType> aProtocolDealerAccessTypeMetadata,
			boolean aMandantMandantDependentAccessibleForAllDealersCondition) {

		if (aDealerIdCollection.isEmpty()) {
			return Expressions.booleanTemplate("1=0");
		}

		BCcgProtocolDealerAccessEOMetadata protocolDealerAccessMetadata = BCcgProtocolDealerAccessEOMetadata.protocolDealerAccess;
		HibernateQuery<BCcProtocolDealerAccessEO> protocolDealerAccessSubQuery = createDetachedQueryFrom(protocolDealerAccessMetadata);

		protocolDealerAccessSubQuery.where(protocolDealerAccessMetadata.protocol.protocolId.eq(aProtocolIdMetadata));
		protocolDealerAccessSubQuery.where(protocolDealerAccessMetadata.dealer.dealerId.in(aDealerIdCollection));
		protocolDealerAccessSubQuery.where(protocolDealerAccessMetadata.isParticularDealer.eq(true));
		protocolDealerAccessSubQuery.where(protocolDealerAccessMetadata.isDeleted.eq(false));

		BooleanBuilder accessibleForParticularDealersBuilder = new BooleanBuilder(aProtocolDealerAccessTypeMetadata.eq(
				BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS));
		accessibleForParticularDealersBuilder.and(protocolDealerAccessSubQuery.select(protocolDealerAccessMetadata.protocolDealerAccessId).exists());

		BooleanBuilder accessibleForAllDealersBuilder = new BooleanBuilder(aProtocolDealerAccessTypeMetadata.eq(BCnProtocolDealerAccessType.ACCESSIBLE_FOR_ALL_DEALERS));

		if (aMandantMandantDependentAccessibleForAllDealersCondition) {
			if (aMarketMandantIdMetadata == null) {
				throw new IllegalArgumentException(
						"The market mandant ID metadata is missing and it's mandatory for the market mandant dependent condition!");
			}

			BCcgDealerEOMetadata dealerMetadata = BCcgDealerEOMetadata.dealer;
			HibernateQuery<BCcDealerEO> dealerSubQuery = createDetachedQueryFrom(dealerMetadata);

			dealerSubQuery.where(dealerMetadata.marketMandant.marketMandantId.eq(aMarketMandantIdMetadata));
			dealerSubQuery.where(dealerMetadata.dealerId.in(aDealerIdCollection));

			accessibleForAllDealersBuilder.and(dealerSubQuery.select(dealerMetadata.dealerId).exists());
		}

		return accessibleForAllDealersBuilder.or(accessibleForParticularDealersBuilder.getValue());
	}

	/**
	 * Append protocol leaser conditions.
	 *
	 * @param aQuery the query
	 * @param aProtocolEOMetadata the protocol eo metadata
	 * @param aLeaserTypeCollection protocol leaser type collection
	 */
	public static void appendProtocolLeaserCondition(
			HibernateQuery<?> aQuery,
			BCcgProtocolEOMetadata aProtocolEOMetadata,
			Collection<BCnCustomerLeaserType> aLeaserTypeCollection) {

		if (aLeaserTypeCollection == null) {
			return;
		}

		appendProtocolLeaserCondition(
				aQuery,
				aProtocolEOMetadata.protocolId,
				aLeaserTypeCollection);
	}

	/**
	 * Appends protocol leaser condition
	 *
	 * @param aQuery query
	 * @param aProtocolIdMetadata protocol id metadata
	 * @param aLeaserTypeCollection protocol leaser type collection
	 */
	public static void appendProtocolLeaserCondition(
			HibernateQuery<?> aQuery,
			BCcgDataIdMetadata aProtocolIdMetadata,
			Collection<BCnCustomerLeaserType> aLeaserTypeCollection) {

		if (aLeaserTypeCollection == null) {
			return;
		}

		Predicate protocolLeaserPredicate = createProtocolLeaserPredicate(
				aProtocolIdMetadata,
				aLeaserTypeCollection);

		aQuery.where(protocolLeaserPredicate);
	}

	/**
	 * Creates protocol leaser predicate
	 *
	 * @param aProtocolIdMetadata protocol id metadata
	 * @param aLeaserTypeCollection protocol leaser type collection
	 * @return protocol leaser predicate
	 */
	public static Predicate createProtocolLeaserPredicate(
			BCcgDataIdMetadata aProtocolIdMetadata,
			Collection<BCnCustomerLeaserType> aLeaserTypeCollection) {

		BCcgProtocolLeaserEOMetadata protocolLeaserMetadata = new BCcgProtocolLeaserEOMetadata("pl");
		BCcgCustomerLeaserEOMetadata customerLeaserMetadata = new BCcgCustomerLeaserEOMetadata("cl");
		BCcgCustomerEOMetadata customerMetadata = new BCcgCustomerEOMetadata("c");

		HibernateQuery<BCcProtocolLeaserEO> subQuery = createDetachedQueryFrom(protocolLeaserMetadata);

		subQuery.join(protocolLeaserMetadata.customerLeaser, customerLeaserMetadata);
		subQuery.join(customerLeaserMetadata.leaserCustomer, customerMetadata);

		subQuery.where(protocolLeaserMetadata.protocol.protocolId.eq(aProtocolIdMetadata));
		subQuery.where(protocolLeaserMetadata.isDeleted.eq(false));
		subQuery.where(BCsQueryPredicateUtils.createInPredicate(
				customerMetadata.leaserType,
				aLeaserTypeCollection,
				false));

		return subQuery.select(protocolLeaserMetadata.protocolLeaserId).exists();
	}

	/**
	 * @param aQuery query
	 * @param aProtocolRequestResponsibleUserCondition responsible user condition
	 * @param aMarketIdMetadata market id
	 * @param aProtocolRequestResponsibleUserIdMetadata responsible user id
	 * @param aProtocolOwnerIdMetadata owner id
	 * @param aProtocolRequestResponsibleUserGroupMetadata responsible user group
	 */
	public static void appendProtocolRequestResponsibleUserCondition(
			HibernateQuery<?> aQuery,
			BCiProtocolRequestResponsibleUserCondition aProtocolRequestResponsibleUserCondition,
			BCcgDataIdMetadata aMarketIdMetadata, BCcgDataIdMetadata aProtocolRequestResponsibleUserIdMetadata,
			BCcgDataIdMetadata aProtocolOwnerIdMetadata,
			EnumPath<BCnProtocolRequestResponsibleUserGroup> aProtocolRequestResponsibleUserGroupMetadata) {

		if (aProtocolRequestResponsibleUserCondition == null) {
			return;
		}

		BooleanBuilder booleanBuilder = new BooleanBuilder();
		booleanBuilder.or(aProtocolRequestResponsibleUserIdMetadata.eq(aProtocolRequestResponsibleUserCondition.getUserId()));

		for (Map.Entry<BCnProtocolRequestResponsibleUserGroup, List<BCcDataId>> entry : aProtocolRequestResponsibleUserCondition.getProtocolRequestResponsibleUserGroupMarketMap().entrySet()) {
			BooleanBuilder userGroupBooleanBuilder = new BooleanBuilder();
			BCnProtocolRequestResponsibleUserGroup userGroup = entry.getKey();
			if (BCnProtocolRequestResponsibleUserGroup.BACK_OFFICER.equals(userGroup)
					|| BCnProtocolRequestResponsibleUserGroup.MANAGER.equals(userGroup)) {
				userGroupBooleanBuilder.or(aProtocolRequestResponsibleUserGroupMetadata.eq(userGroup));
			}
			else if (BCnProtocolRequestResponsibleUserGroup.OWNER.equals(userGroup)) {
				userGroupBooleanBuilder.or(aProtocolRequestResponsibleUserGroupMetadata.eq(userGroup).and(aProtocolOwnerIdMetadata.eq(
						aProtocolRequestResponsibleUserCondition.getUserId())));
			}
			if (entry.getValue() != null) {
				userGroupBooleanBuilder.and(aMarketIdMetadata.in(entry.getValue(), false));
			}
			booleanBuilder.or(userGroupBooleanBuilder);
		}

		aQuery.where(booleanBuilder);
	}

	/**
	 * Encodes protocol car model id
	 *
	 * @param aProtocolCarModelId Identifier of the protocol car model
	 * @param aProtocolCarModelTransactionId protocol car model transaction id
	 * @return encoded protocol car model id
	 */
	public static BCcDataId encodeProtocolCarModelDataId(
			BCcDataId aProtocolCarModelId,
			BCcDataId aProtocolCarModelTransactionId) {

		if (aProtocolCarModelId != null) {
			return aProtocolCarModelId;
		}

		if (aProtocolCarModelTransactionId == null) {
			throw new IllegalArgumentException("Invalid protocol car model data format!");
		}

		String value = COMPOSITE_PROTOCOL_CAR_MODEL_PREFIX
				+ PROTOCOL_CAR_MODEL_TRANSACTION_ID_FIELD_NAME
				+ DELIMITER
				+ aProtocolCarModelTransactionId.getValue();

		BCcDataId dataId = new BCcDataId(value);

		return dataId;

	}

	/**
	 * Decodes protocol car model id
	 *
	 * @param aProtocolCarModelId protocol car model id
	 * @param aFunction fill function
	 * @param <T> parameter
	 * @return decoded protocol car model data id
	 */
	public static <T> T decodeProtocolCarModelDataId(BCcDataId aProtocolCarModelId, BCiProtocolCarModelDataIdFillerFunction<T> aFunction) {

		if (aProtocolCarModelId == null) {
			return null;
		}

		String encodedValue = aProtocolCarModelId.getValue();
		if (!encodedValue.startsWith(COMPOSITE_PROTOCOL_CAR_MODEL_PREFIX)) {
			return aFunction.fill(aProtocolCarModelId, null);
		}

		encodedValue = encodedValue.replaceFirst(COMPOSITE_PROTOCOL_CAR_MODEL_PREFIX, "");
		String[] dataValue = encodedValue.split(DELIMITER);

		String field = dataValue[0];

		if (!PROTOCOL_CAR_MODEL_TRANSACTION_ID_FIELD_NAME.equals(field)) {
			throw new IllegalArgumentException("Invalid protocol car model data format!");
		}

		String value = dataValue[1];

		BCcDataId protocolCarModelTransactionId = new BCcEntityDependentDataId(new BCcDataId(value));

		return aFunction.fill(null, protocolCarModelTransactionId);
	}

	/**
	 * @param <T> parameter
	 */
	@FunctionalInterface
	public interface BCiProtocolCarModelDataIdFillerFunction<T> {

		/**
		 * The fill method
		 *
		 * @param aProtocolCarModelId protocol car model id
		 * @param aProtocolCarModelTransactionId protocol car model transaction
		 * @return the data
		 */
		T fill(
				BCcDataId aProtocolCarModelId,
				BCcDataId aProtocolCarModelTransactionId);
	}

	/**
	 * Encodes protocol base condition car model id
	 *
	 * @param aProtocolBaseConditionCarModelId Identifier of the protocol base condition car model
	 * @param aProtocolBaseConditionCarModelTransactionId protocol base condition car model transaction id
	 * @return encoded protocol car model id
	 */
	public static BCcDataId encodeProtocolBaseConditionCarModelDataId(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aProtocolBaseConditionCarModelTransactionId) {

		if (aProtocolBaseConditionCarModelId != null) {
			return aProtocolBaseConditionCarModelId;
		}

		if (aProtocolBaseConditionCarModelTransactionId == null) {
			throw new IllegalArgumentException("Invalid protocol base condition car model data format!");
		}

		String value = COMPOSITE_PROTOCOL_BASE_CONDITION_CAR_MODEL_PREFIX
				+ PROTOCOL_BASE_CONDITION_CAR_MODEL_TRANSACTION_ID_FIELD_NAME
				+ DELIMITER
				+ aProtocolBaseConditionCarModelTransactionId.getValue();

		BCcDataId dataId = new BCcDataId(value);

		return dataId;

	}

	/**
	 * Decodes protocolBaseCondition car model id
	 *
	 * @param aProtocolBaseConditionCarModelId protocolBaseCondition car model id
	 * @param aFunction fill function
	 * @param <T> parameter
	 * @return decoded protocolBaseCondition car model data id
	 */
	public static <T> T decodeProtocolBaseConditionCarModelDataId(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCiProtocolBaseConditionCarModelDataIdFillerFunction<T> aFunction) {

		if (aProtocolBaseConditionCarModelId == null) {
			return null;
		}

		String encodedValue = aProtocolBaseConditionCarModelId.getValue();
		if (!encodedValue.startsWith(COMPOSITE_PROTOCOL_BASE_CONDITION_CAR_MODEL_PREFIX)) {
			return aFunction.fill(aProtocolBaseConditionCarModelId, null);
		}

		encodedValue = encodedValue.replaceFirst(COMPOSITE_PROTOCOL_BASE_CONDITION_CAR_MODEL_PREFIX, "");
		String[] dataValue = encodedValue.split(DELIMITER);

		String field = dataValue[0];

		if (!PROTOCOL_BASE_CONDITION_CAR_MODEL_TRANSACTION_ID_FIELD_NAME.equals(field)) {
			throw new IllegalArgumentException("Invalid protocol base condition car model data format!");
		}

		String value = dataValue[1];

		BCcDataId protocolBaseConditionCarModelTransactionId = new BCcEntityDependentDataId(new BCcDataId(value));

		return aFunction.fill(null, protocolBaseConditionCarModelTransactionId);
	}

	/**
	 * @param <T> parameter
	 */
	@FunctionalInterface
	public interface BCiProtocolBaseConditionCarModelDataIdFillerFunction<T> {

		/**
		 * The fill method
		 *
		 * @param aProtocolBaseConditionCarModelId Identifier of the protocol base condition car model
		 * @param aProtocolBaseConditionCarModelTransactionId protocol base condition car model transaction id
		 * @return the data
		 */
		T fill(
				BCcDataId aProtocolBaseConditionCarModelId,
				BCcDataId aProtocolBaseConditionCarModelTransactionId);
	}

	/**
	 * Encodes the protocol accounting definition identifier
	 *
	 * @param aProtocolAccountingDefinitionId the identifier of the protocol accounting definition
	 * @param aPromoCodeId the identifier of the promo code
	 * @param aSubSubChannelId the identifier of the sub sub channel
	 * @return encoded the protocol authorization discount identifier
	 */
	public static BCcDataId encodeProtocolAccountingDefinitionDataId(
			BCcDataId aProtocolAccountingDefinitionId,
			BCcDataId aPromoCodeId,
			BCcDataId aSubSubChannelId) {

		if (aProtocolAccountingDefinitionId != null) {
			return aProtocolAccountingDefinitionId;
		}
		if (aSubSubChannelId == null || aPromoCodeId == null) {
			throw new IllegalArgumentException("Invalid protocol accounting definition data format!");
		}

		String sb = COMPOSITE_PROTOCOL_ACCOUNTING_DEFINITION_PREFIX
				+ PROMO_CODE_FIELD_NAME
				+ DELIMITER
				+ aPromoCodeId.getValue()
				+ PARTS_DELIMITER

				+ SUB_SUB_CHANNEL_VALUE_TYPE_FIELD_NAME
				+ DELIMITER
				+ aSubSubChannelId.getValue()
				+ PARTS_DELIMITER;
		BCcDataId dataId = new BCcDataId(sb);

		return dataId;
	}

	/**
	 * Decodes the protocol accounting definition identifier
	 *
	 * @param aProtocolAccountingDefinitionId the protocol accounting definition identifier
	 * @param aFunction fill function
	 * @param <T> parameter
	 * @return decoded protocol accounting definition data id
	 */
	public static <T> T decodeProtocolAccountingDefinitionDataId(
			BCcDataId aProtocolAccountingDefinitionId,
			BCiProtocolAccountingDefinitionDataIdFillerFunction<T> aFunction) {

		if (aProtocolAccountingDefinitionId == null) {
			return null;
		}

		String encodedValue = aProtocolAccountingDefinitionId.getValue();
		if (!encodedValue.startsWith(COMPOSITE_PROTOCOL_ACCOUNTING_DEFINITION_PREFIX)) {
			return aFunction.fill(aProtocolAccountingDefinitionId, null, null);
		}

		BCcDataId promoCodeId = null;
		BCcDataId subSubChannelId = null;

		encodedValue = encodedValue.replaceFirst(COMPOSITE_PROTOCOL_ACCOUNTING_DEFINITION_PREFIX, "");
		String[] parts = encodedValue.split(PARTS_DELIMITER);
		for (String part : parts) {
			String[] dataValue = part.split(DELIMITER);
			if (dataValue.length != 2) {
				continue;
			}
			String field = dataValue[0];
			String value = dataValue[1];

			if (PROMO_CODE_FIELD_NAME.equals(field)) {
				promoCodeId = new BCcEntityDependentDataId(new BCcDataId(value));
			}
			else if (SUB_SUB_CHANNEL_VALUE_TYPE_FIELD_NAME.equals(field)) {
				subSubChannelId = new BCcEntityDependentDataId(new BCcDataId(value));
			}

		}
		if (promoCodeId == null || subSubChannelId == null) {
			throw new IllegalArgumentException("Invalid protocol accounting definition data format!");
		}
		return aFunction.fill(null, promoCodeId, subSubChannelId);
	}

	/**
	 * @param <T> parameter
	 */
	@FunctionalInterface
	public interface BCiProtocolAccountingDefinitionDataIdFillerFunction<T> {

		/**
		 * The fill method
		 *
		 * @param aProtocolAccountingDefinitionId the identifier of the protocol accounting definition
		 * @param aPromoCodeId the identifier of the promo code
		 * @param aSubSubChannelId the identifier of the protocol authorization car model
		 * @return the data
		 */
		T fill(
				BCcDataId aProtocolAccountingDefinitionId,
				BCcDataId aPromoCodeId,
				BCcDataId aSubSubChannelId);
	}

	/**
	 * Encodes the protocol authorization restriction identifier
	 *
	 * @param aProtocolAuthorizationRestrictionId the identifier of the protocol authorization restriction
	 * @param aProtocolAuthorizationCarModelId the identifier of the protocol authorization car model
	 * @param aPromoCodeId the identifier of the promo code
	 * @param aRestrictionValueType the restriction value type
	 * @return encoded the protocol authorization discount identifier
	 */
	public static BCcDataId encodeProtocolAuthorizationRestrictionDataId(
			BCcDataId aProtocolAuthorizationRestrictionId,
			BCcDataId aProtocolAuthorizationCarModelId,
			BCcDataId aPromoCodeId,
			BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType) {

		if (aProtocolAuthorizationRestrictionId != null) {
			return aProtocolAuthorizationRestrictionId;
		}
		if (aProtocolAuthorizationCarModelId == null || aPromoCodeId == null || aRestrictionValueType == null) {
			throw new IllegalArgumentException("Invalid protocol authorization restriction data format!");
		}

		String sb = COMPOSITE_PROTOCOL_AUTHORIZATION_DISCOUNT_PREFIX

				+ PROTOCOL_AUTHORIZATION_CAR_MODEL_FIELD_NAME
				+ DELIMITER
				+ aProtocolAuthorizationCarModelId.getValue()
				+ PARTS_DELIMITER

				+ PROMO_CODE_FIELD_NAME
				+ DELIMITER
				+ aPromoCodeId.getValue()
				+ PARTS_DELIMITER

				+ RESTRICTION_VALUE_TYPE_FIELD_NAME
				+ DELIMITER
				+ aRestrictionValueType.getItemCode()
				+ PARTS_DELIMITER;
		BCcDataId dataId = new BCcDataId(sb);

		return dataId;
	}

	/**
	 * Decodes the protocol authorization restriction identifier
	 *
	 * @param aProtocolAuthorizationRestrictionId the protocol authorization restriction identifier
	 * @param aFunction fill function
	 * @param <T> parameter
	 * @return decoded protocol authorization restriction data id
	 */
	public static <T> T decodeProtocolAuthorizationRestrictionDataId(
			BCcDataId aProtocolAuthorizationRestrictionId,
			BCiProtocolAuthorizationRestrictionDataIdFillerFunction<T> aFunction) {

		if (aProtocolAuthorizationRestrictionId == null) {
			return null;
		}

		String encodedValue = aProtocolAuthorizationRestrictionId.getValue();
		if (!encodedValue.startsWith(COMPOSITE_PROTOCOL_AUTHORIZATION_DISCOUNT_PREFIX)) {
			return aFunction.fill(aProtocolAuthorizationRestrictionId, null, null, null);
		}

		BCcDataId protocolAuthorizationCarModelId = null;
		BCcDataId promoCodeId = null;
		BCnProtocolAuthorizationRestrictionValueType restrictionValueType = null;

		encodedValue = encodedValue.replaceFirst(COMPOSITE_PROTOCOL_AUTHORIZATION_DISCOUNT_PREFIX, "");
		String[] parts = encodedValue.split(PARTS_DELIMITER);
		for (String part : parts) {
			String[] dataValue = part.split(DELIMITER);
			if (dataValue.length != 2) {
				continue;
			}
			String field = dataValue[0];
			String value = dataValue[1];

			if (PROTOCOL_AUTHORIZATION_CAR_MODEL_FIELD_NAME.equals(field)) {
				protocolAuthorizationCarModelId = new BCcEntityDependentDataId(new BCcDataId(value));
			}
			else if (PROMO_CODE_FIELD_NAME.equals(field)) {
				promoCodeId = new BCcEntityDependentDataId(new BCcDataId(value));
			}
			else if (RESTRICTION_VALUE_TYPE_FIELD_NAME.equals(field)) {
				restrictionValueType = BCnProtocolAuthorizationRestrictionValueType.findItem(value);
			}
		}
		if (protocolAuthorizationCarModelId == null || promoCodeId == null || restrictionValueType == null) {
			throw new IllegalArgumentException("Invalid protocol authorization discount data format!");
		}
		return aFunction.fill(null, protocolAuthorizationCarModelId, promoCodeId, restrictionValueType);
	}

	/**
	 * @param <T> parameter
	 */
	@FunctionalInterface
	public interface BCiProtocolAuthorizationRestrictionDataIdFillerFunction<T> {

		/**
		 * The fill method
		 *
		 * @param aProtocolAuthorizationRestrictionId the identifier of the protocol authorization restriction
		 * @param aProtocolAuthorizationCarModelId the identifier of the protocol authorization car model
		 * @param aPromoCodeId the identifier of the promo code
		 * @param aRestrictionValueType the restriction value type
		 * @return the data
		 */
		T fill(
				BCcDataId aProtocolAuthorizationRestrictionId,
				BCcDataId aProtocolAuthorizationCarModelId,
				BCcDataId aPromoCodeId,
				BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType);
	}

}
