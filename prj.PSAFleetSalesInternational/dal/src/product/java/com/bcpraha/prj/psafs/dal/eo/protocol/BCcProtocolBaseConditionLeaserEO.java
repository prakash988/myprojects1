package com.bcpraha.prj.psafs.dal.eo.protocol;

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
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionLeaserEO}
 * </p>
 * <p>
 * Description: Protocol base condition leaser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 18.05.2023 16:06
 */

@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_LEASER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_LEASER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_LEASER_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolBaseConditionLeaserEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_LEASER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_LEASER_ENTITY.PROTOCOL_BASE_CONDITION_LEASER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_LEASER_ENTITY.PROTOCOL_BASE_CONDITION_LEASER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_LEASER_ENTITY.PROTOCOL_BASE_CONDITION_LEASER_ID_NULLABLE, unique = true)
	private BCcDataId protocolBaseConditionLeaserId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_LEASER_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_LEASER_ENTITY.PROTOCOL_BASE_CONDITION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_LEASER_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	private BCcProtocolBaseConditionEO protocolBaseCondition;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_LEASER_ENTITY.LEASER_CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_LEASER_ENTITY.LEASER_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_LEASER_ENTITY.LEASER_CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO leaserCustomer;

	/**
	 * {@link BCcProtocolBaseConditionLeaserEO}
	 */
	public BCcProtocolBaseConditionLeaserEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolBaseConditionLeaserId();
	}

	/**
	 * @return the protocolBaseConditionLeaserId
	 */
	public BCcDataId getProtocolBaseConditionLeaserId() {
		return protocolBaseConditionLeaserId;
	}

	/**
	 * @return the protocolBaseCondition
	 */
	public BCcProtocolBaseConditionEO getProtocolBaseCondition() {
		return protocolBaseCondition;
	}

	/**
	 * @param aProtocolBaseCondition the protocolBaseCondition
	 */
	public void setProtocolBaseCondition(BCcProtocolBaseConditionEO aProtocolBaseCondition) {
		protocolBaseCondition = aProtocolBaseCondition;
	}

	/**
	 * @return the leaserCustomer
	 */
	public BCcCustomerEO getLeaserCustomer() {
		return leaserCustomer;
	}

	/**
	 * @param aLeaserCustomer the leaserCustomer
	 */
	public void setLeaserCustomer(BCcCustomerEO aLeaserCustomer) {
		leaserCustomer = aLeaserCustomer;
	}
}
