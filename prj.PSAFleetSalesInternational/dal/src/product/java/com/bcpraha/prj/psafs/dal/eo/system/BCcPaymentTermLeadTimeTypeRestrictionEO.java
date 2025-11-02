package com.bcpraha.prj.psafs.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPaymentTermLeadTimeTypeRestrictionEO}
 * </p>
 * <p>
 * Description: Payment term lead time type restriction EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.03.2023 13:02
 */
@Entity
@Table(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_RESTRICTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_RESTRICTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_RESTRICTION_ENTITY.SEQUENCE_NAME)
})
public class BCcPaymentTermLeadTimeTypeRestrictionEO extends BCcCommonPersistentEO implements BCiMarketDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_RESTRICTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_RESTRICTION_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_RESTRICTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_RESTRICTION_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_RESTRICTION_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_RESTRICTION_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_RESTRICTION_ID_NULLABLE, unique = true)
	private BCcDataId paymentTermLeadTimeTypeRestrictionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_RESTRICTION_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_RESTRICTION_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_RESTRICTION_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_NULLABLE)
	private BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeType;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_RESTRICTION_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_RESTRICTION_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_RESTRICTION_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	/**
	 * Constructs {@link BCcPaymentTermLeadTimeTypeRestrictionEO}
	 */
	public BCcPaymentTermLeadTimeTypeRestrictionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getPaymentTermLeadTimeTypeRestrictionId();
	}

	/**
	 * @return the paymentTermLeadTimeTypeRestrictionId
	 */
	public BCcDataId getPaymentTermLeadTimeTypeRestrictionId() {
		return paymentTermLeadTimeTypeRestrictionId;
	}

	/**
	 * @return the paymentTermLeadTimeType
	 */
	public BCcPaymentTermLeadTimeTypeEO getPaymentTermLeadTimeType() {
		return paymentTermLeadTimeType;
	}

	/**
	 * @param aPaymentTermLeadTimeType the paymentTermLeadTimeType
	 */
	public void setPaymentTermLeadTimeType(BCcPaymentTermLeadTimeTypeEO aPaymentTermLeadTimeType) {
		paymentTermLeadTimeType = aPaymentTermLeadTimeType;
	}

	@Override
	public BCcMarketEO getMarket() {
		return market;
	}

	/**
	 * @param aMarket the market
	 */
	public void setMarket(BCcMarketEO aMarket) {
		market = aMarket;
	}
}
