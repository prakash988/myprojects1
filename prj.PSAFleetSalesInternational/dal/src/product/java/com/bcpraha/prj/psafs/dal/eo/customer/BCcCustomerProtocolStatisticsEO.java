package com.bcpraha.prj.psafs.dal.eo.customer;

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
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerProtocolStatisticsEO}
 * </p>
 * <p>
 * Description: Customer protocol statistics EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 269 $
 * @date 16.2.2021 14:50:58
 */

@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerProtocolStatisticsEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.CUSTOMER_PROTOCOL_STATISTICS_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.CUSTOMER_PROTOCOL_STATISTICS_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.CUSTOMER_PROTOCOL_STATISTICS_ID_NULLABLE, unique = true)
	private BCcDataId customerProtocolStatisticsId;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.LAST_PROTOCOL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.LAST_PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.LAST_PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.LAST_PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO lastProtocol;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.LAST_PROTOCOL_REMAINING_DAYS_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.LAST_PROTOCOL_REMAINING_DAYS_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.LAST_PROTOCOL_REMAINING_DAYS_NULLABLE)
	private Integer lastProtocolRemainingDays;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.SUGGESTED_CUSTOMER_TYPE_NULLABLE)
	@Type(type = BCcCustomerTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.SUGGESTED_CUSTOMER_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PROTOCOL_STATISTICS_ENTITY.SUGGESTED_CUSTOMER_TYPE_NULLABLE)
	private BCnCustomerType suggestedCustomerType;

	/**
	 * Constructs {@link BCcCustomerProtocolStatisticsEO}
	 */
	public BCcCustomerProtocolStatisticsEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerProtocolStatisticsId();
	}

	/**
	 * @return the customerProtocolStatisticsId
	 */
	public BCcDataId getCustomerProtocolStatisticsId() {
		return customerProtocolStatisticsId;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @param aCustomer the customer to set
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
	}

	/**
	 * @return the marketMandant
	 */
	@Override
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant the marketMandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * @return the lastProtocol
	 */
	public BCcProtocolEO getLastProtocol() {
		return lastProtocol;
	}

	/**
	 * @param aLastProtocol the lastProtocol
	 */
	public void setLastProtocol(BCcProtocolEO aLastProtocol) {
		lastProtocol = aLastProtocol;
	}

	/**
	 * @return the lastProtocolRemainingDays
	 */
	public Integer getLastProtocolRemainingDays() {
		return lastProtocolRemainingDays;
	}

	/**
	 * @param aLastProtocolRemainingDays the lastProtocolRemainingDays
	 */
	public void setLastProtocolRemainingDays(Integer aLastProtocolRemainingDays) {
		lastProtocolRemainingDays = aLastProtocolRemainingDays;
	}

	/**
	 * @return the suggestedCustomerType
	 */
	public BCnCustomerType getSuggestedCustomerType() {
		return suggestedCustomerType;
	}

	/**
	 * @param aSuggestedCustomerType the suggestedCustomerType
	 */
	public void setSuggestedCustomerType(BCnCustomerType aSuggestedCustomerType) {
		suggestedCustomerType = aSuggestedCustomerType;
	}
}
