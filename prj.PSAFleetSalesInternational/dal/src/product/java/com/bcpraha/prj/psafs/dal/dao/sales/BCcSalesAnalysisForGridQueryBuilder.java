package com.bcpraha.prj.psafs.dal.dao.sales;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.sales.BCcgdSalesAnalysisItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.sales.BCiSalesAnalysisItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcgSalesAnalysisForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcSalesAnalysisForGridQueryBuilder}
 * </p>
 * <p>
 * Description: sales analysis for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/26/2021 10:28 PM
 */
public class BCcSalesAnalysisForGridQueryBuilder extends BCcQueryBuilder<BCiSalesAnalysisItemOTO> {

	private final BCiMarketMandantCondition marketMandantCondition;
	private BCcgSalesAnalysisForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcSalesAnalysisForGridQueryBuilder}
	 *
	 * @param aMarketMandantCondition market mandant condition
	 */
	public BCcSalesAnalysisForGridQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition) {
		marketMandantCondition = aMarketMandantCondition;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("sa", aQueryBuilderAlias);
		metadata = new BCcgSalesAnalysisForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiSalesAnalysisItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiSalesAnalysisItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				marketMandantCondition,
				metadata.marketId,
				metadata.mandantId,
				metadata.marketMandantId);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiSalesAnalysisItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.saleId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiSalesAnalysisItemOTO> getResultTypeClass() {
		return BCcgdSalesAnalysisItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(83);

		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SALES_ID, metadata.saleId);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.MARKET_NAME, metadata.marketName);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.MANDANT, metadata.mandant);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SALES_TYPE, metadata.salesType);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.B2B_SALE, metadata.isB2bSale);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.ORDER_NUMBER, metadata.orderNumber);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.LEASER_ORDER_NUMBER, metadata.leaserOrderNumber);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.ORDER_DATE, metadata.orderDate);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PROTOCOL_ID, metadata.protocolId);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PROTOCOL_CODE, metadata.protocolCode);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DEALER_ID, metadata.dealerId);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DEALER_NUMBER, metadata.dealerNumber);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PROMO_CODE1, metadata.promoCode1);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PROMO_CODE1_MATCHING, metadata.isPromoCode1Matching);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PROMO_CODE2, metadata.promoCode2);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.C1ST_CHANNEL, metadata.c1stChannel);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CHANNEL, metadata.channel);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUB_CHANNEL, metadata.subChannel);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUB_SUB_CHANNEL, metadata.subSubChannel);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DEAL_NUMBER, metadata.dealNumber);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DEAL_LINE_NUMBER, metadata.dealLineNumber);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DEAL_LINE_IDENT, metadata.dealLineIdent);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.BUYBACK_TYPE, metadata.buybackType);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.BUYBACK_TYPE_NAME, metadata.buybackTypeName);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.FLEET_CODE, metadata.fleetCode);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PAYMENT_METHOD_CODE, metadata.paymentMethodCode);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PROMOTIONAL_OPERATION1, metadata.promotionalOperation1);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PROMOTIONAL_OPERATION2, metadata.promotionalOperation2);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PROMOTIONAL_OPERATION3, metadata.promotionalOperation3);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PROMOTIONAL_OPERATION4, metadata.promotionalOperation4);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PROMOTIONAL_OPERATION5, metadata.promotionalOperation5);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.FINANCING_COMPANY_CODE, metadata.financingCompanyCode);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.NET_PRICE_WITHOUT_TAXES, metadata.netPriceWithoutTaxes);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.NET_PRICE_INCLUDING_TAXES, metadata.netPriceIncludingTaxes);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PRICE_WITHOUT_TAXES, metadata.priceWithoutTaxes);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.PRICE_INCLUDING_TAXES, metadata.priceIncludingTaxes);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.B2B_DISCOUNT, metadata.b2bDiscount);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.B2B_DISCOUNT_WITHOUT_TAXES, metadata.b2bDiscountWithoutTaxes);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.B2B_DISCOUNT_INCLUDING_TAXES, metadata.b2bDiscountIncludingTaxes);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.GLOBAL_DISCOUNT, metadata.globalDiscount);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.GLOBAL_DISCOUNT_WITHOUT_TAXES, metadata.globalDiscountWithoutTaxes);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.GLOBAL_DISCOUNT_INCLUDING_TAXES,
				metadata.globalDiscountIncludingTaxes);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.BENEFITS, metadata.benefits);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_DISCOUNT, metadata.carDiscount);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CATALOGUE_PRICE, metadata.cataloguePrice);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CATALOGUE_PRICE_INCLUDING_VAT, metadata.cataloguePriceIncludingVat);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.INVOICE_AMOUNT, metadata.invoiceAmount);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.INVOICE_AMOUNT_INCLUDING_VAT, metadata.invoiceAmountIncludingVat);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.OPTION_CATALOGUE_PRICE, metadata.optionCataloguePrice);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.OPTION_INVOICE_AMOUNT, metadata.optionInvoiceAmount);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.OPTION_COUNT, metadata.optionCount);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR, metadata.car);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAF, metadata.caf);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.VIN, metadata.vin);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.VEHICLE_STATUS, metadata.vehicleStatus);

		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_MODEL_VERSION_CODE, metadata.carModelVersionCode);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.REGISTRATION_NUMBER, metadata.registrationNumber);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.REGISTRATION_DATE, metadata.registrationDate);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SALES_DATE, metadata.salesDate);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SALES_CANCELLATION_DATE, metadata.salesCancellationDate);

		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.ANNOUNCED_DELIVERY_DATE, metadata.announcedDeliveryDate);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.EXPECTED_DELIVERY_DATE, metadata.expectedDeliveryDate);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DEAL_CREATE_DATE, metadata.dealCreateDate);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.WARRANTY_VALID_SINCE, metadata.warrantyValidSince);

		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_MODEL_VERSION_NAME, metadata.carModelVersionName);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_LINE_CODE, metadata.carLineCode);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_LINE_NAME, metadata.carLineName);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_BODY_CODE, metadata.carBodyCode);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_DESIGN_CODE, metadata.carDesignCode);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_ENGINE_CODE, metadata.carEngineCode);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_GEAR_BOX_CODE, metadata.carGearBoxCode);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_COUNTRY_CODE, metadata.carCountryCode);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_CUSTOMER_SEGMENT_CODE, metadata.carCustomerSegmentCode);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_MODEL_YEAR_CODE, metadata.carModelYearCode);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_UTILIZATION_CODE, metadata.carUtilizationCode);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CAR_FUEL_CODE, metadata.carFuelCode);

		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.ARCAD_ACTOR_CODE, metadata.arcadActorCode);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.C1ST_CUSTOMER_IDENT, metadata.c1stCustomerIdent);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.BUSINESS_CUSTOMER_NUMBER, metadata.businessCustomerNumber);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SALESMAN_IDENT, metadata.salesmanIdent);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.COUNTERMARK, metadata.countermark);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.TENANT_TYPE, metadata.tenantType);

		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CONTACT_COMPANY_NAME, metadata.contactCompanyName);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CONTACT_TVA, metadata.contactTva);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CONTACT_CUSTOMER_EXISTS, metadata.isContactCustomerExists);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CONTACT_CUSTOMER_ID, metadata.contactCustomerId);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CONTACT_CUSTOMER_CODE, metadata.contactCustomerCode);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CONTACT_CUSTOMER_LEGAL_NAME, metadata.contactCustomerLegalName);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CONTACT_PROTOCOL_EXISTS, metadata.isContactProtocolExists);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CONTACT_PROTOCOL_ID, metadata.contactProtocolId);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CONTACT_PROTOCOL_CODE, metadata.contactProtocolCode);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CONTACT_PROTOCOL_TYPE_NAME, metadata.contactProtocolTypeName);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CONTACT_PROTOCOL_MATCHES, metadata.isContactProtocolMatches);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.CONTACT_PROTOCOL_CAR_MODEL_EXISTS,
				metadata.isContactProtocolCarModelExists);

		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.RELATION_CONTACT_COMPANY_NAME, metadata.rContactCompanyName);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.RELATION_CONTACT_TVA, metadata.rContactTva);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.RELATION_CONTACT_CUSTOMER_EXISTS,
				metadata.isRContactCustomerExists);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.RELATION_CONTACT_CUSTOMER_ID, metadata.rContactCustomerId);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.RELATION_CONTACT_CUSTOMER_CODE, metadata.rContactCustomerCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.RELATION_CONTACT_CUSTOMER_LEGAL_NAME,
				metadata.rContactCustomerLegalName);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.RELATION_CONTACT_PROTOCOL_EXISTS,
				metadata.isRContactProtocolExists);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.RELATION_CONTACT_PROTOCOL_ID, metadata.rContactProtocolId);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.RELATION_CONTACT_PROTOCOL_CODE, metadata.rContactProtocolCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.RELATION_CONTACT_PROTOCOL_TYPE_NAME,
				metadata.rContactProtocolTypeName);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.RELATION_CONTACT_PROTOCOL_MATCHES,
				metadata.isRContactProtocolMatches);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.RELATION_CONTACT_PROTOCOL_CAR_MODEL_EXISTS,
				metadata.isRContactProtocolCarModelExists);

		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_CUSTOMER_RRDI, metadata.directCustomerRrdi);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_CUSTOMER_EXISTS, metadata.isDirectCustomerExists);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_CUSTOMER_ID, metadata.directCustomerId);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_CUSTOMER_CODE, metadata.directCustomerCode);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_CUSTOMER_LEGAL_NAME, metadata.directCustomerLegalName);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_PROTOCOL_EXISTS, metadata.isDirectProtocolExists);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_PROTOCOL_ID, metadata.directProtocolId);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_PROTOCOL_CODE, metadata.directProtocolCode);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_PROTOCOL_TYPE_NAME, metadata.directProtocolTypeName);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_PROTOCOL_MATCHES, metadata.isDirectProtocolMatches);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_PROTOCOL_CAR_MODEL_EXISTS,
				metadata.isDirectProtocolCarModelExists);

		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_LEASER_CUSTOMER_RRDI, metadata.directLeaserCustomerRrdi);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_LEASER_CUSTOMER_EXISTS,
				metadata.isDirectLeaserCustomerExists);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_LEASER_CUSTOMER_ID, metadata.directLeaserCustomerId);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_LEASER_CUSTOMER_CODE, metadata.directLeaserCustomerCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_LEASER_CUSTOMER_LEGAL_NAME,
				metadata.directLeaserCustomerLegalName);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_LEASER_PROTOCOL_EXISTS,
				metadata.isDirectLeaserProtocolExists);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_LEASER_PROTOCOL_ID, metadata.directLeaserProtocolId);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_LEASER_PROTOCOL_CODE, metadata.directLeaserProtocolCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_LEASER_PROTOCOL_TYPE_NAME,
				metadata.directLeaserProtocolTypeName);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_LEASER_PROTOCOL_MATCHES,
				metadata.isDirectLeaserProtocolMatches);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.DIRECT_LEASER_PROTOCOL_CAR_MODEL_EXISTS,
				metadata.isDirectLeaserProtocolCarModelExists);

		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUBSCRIBER_DIRECT_CUSTOMER_RRDI,
				metadata.subscriberDirectCustomerRrdi);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUBSCRIBER_DIRECT_CUSTOMER_EXISTS,
				metadata.isSubscriberDirectCustomerExists);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUBSCRIBER_DIRECT_CUSTOMER_ID,
				metadata.subscriberDirectCustomerId);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUBSCRIBER_DIRECT_CUSTOMER_CODE,
				metadata.subscriberDirectCustomerCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUBSCRIBER_DIRECT_CUSTOMER_LEGAL_NAME,
				metadata.subscriberDirectCustomerLegalName);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUBSCRIBER_DIRECT_PROTOCOL_EXISTS,
				metadata.isSubscriberDirectProtocolExists);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUBSCRIBER_DIRECT_PROTOCOL_ID,
				metadata.subscriberDirectProtocolId);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUBSCRIBER_DIRECT_PROTOCOL_CODE,
				metadata.subscriberDirectProtocolCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUBSCRIBER_DIRECT_PROTOCOL_TYPE_NAME,
				metadata.subscriberDirectProtocolTypeName);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUBSCRIBER_DIRECT_PROTOCOL_MATCHES,
				metadata.isSubscriberDirectProtocolMatches);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUBSCRIBER_DIRECT_PROTOCOL_CAR_MODEL_EXISTS,
				metadata.isSubscriberDirectProtocolCarModelExists);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUBSCRIBER_DIRECT_IS_CUSTOMER,
				metadata.subscriberDirectIsCustomer);
		fieldProjectionMap.put(
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SUBSCRIBER_DIRECT_IS_LEASER,
				metadata.subscriberDirectIsLeaser);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.saleId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiSalesAnalysisItemOTO> aQuery) {
		aQuery.orderBy(metadata.saleId.asc());
	}
}
