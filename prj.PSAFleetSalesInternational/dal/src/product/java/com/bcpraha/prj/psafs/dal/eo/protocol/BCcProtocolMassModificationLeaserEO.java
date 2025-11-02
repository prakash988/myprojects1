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
 * Title: {@link BCcProtocolMassModificationLeaserEO}
 * </p>
 * <p>
 * Description: The protocol mass modification leaser EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 13.12.2020 21:55:00
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_LEASER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_LEASER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_LEASER_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolMassModificationLeaserEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_LEASER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_LEASER_ENTITY.PROTOCOL_MASS_MODIFICATION_LEASER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_LEASER_ENTITY.PROTOCOL_MASS_MODIFICATION_LEASER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_LEASER_ENTITY.PROTOCOL_MASS_MODIFICATION_LEASER_ID_NULLABLE, unique = true)
	private BCcDataId protocolMassModificationLeaserId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_LEASER_ENTITY.PROTOCOL_MASS_OPERATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_LEASER_ENTITY.PROTOCOL_MASS_OPERATION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_LEASER_ENTITY.PROTOCOL_MASS_OPERATION_ID_NULLABLE)
	private BCcProtocolMassOperationEO protocolMassOperation;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_LEASER_ENTITY.LEASER_CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_LEASER_ENTITY.LEASER_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_MODIFICATION_LEASER_ENTITY.LEASER_CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO leaserCustomer;

	/**
	 * Constructs {@link BCcProtocolMassModificationLeaserEO}
	 */
	public BCcProtocolMassModificationLeaserEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolMassModificationLeaserId();
	}

	/**
	 * @return the protocolMassModificationLeaserId
	 */
	public BCcDataId getProtocolMassModificationLeaserId() {
		return protocolMassModificationLeaserId;
	}

	/**
	 * @return the protocolMassOperation
	 */
	public BCcProtocolMassOperationEO getProtocolMassOperation() {
		return protocolMassOperation;
	}

	/**
	 * @param aProtocolMassOperation the protocolMassOperation
	 */
	public void setProtocolMassOperation(BCcProtocolMassOperationEO aProtocolMassOperation) {
		protocolMassOperation = aProtocolMassOperation;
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
