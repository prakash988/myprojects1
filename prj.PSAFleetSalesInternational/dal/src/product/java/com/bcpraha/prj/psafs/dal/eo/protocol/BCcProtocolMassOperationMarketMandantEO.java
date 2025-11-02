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
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolMassOperationMarketMandantEO}
 * </p>
 * <p>
 * Description: Protocol mass operation market mandant EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 17.04.2024 15:15
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_MARKET_MANDANT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_MARKET_MANDANT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_MARKET_MANDANT_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolMassOperationMarketMandantEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_MARKET_MANDANT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_MARKET_MANDANT_ENTITY.PROTOCOL_MASS_OPERATION_MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_MARKET_MANDANT_ENTITY.PROTOCOL_MASS_OPERATION_MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_MARKET_MANDANT_ENTITY.PROTOCOL_MASS_OPERATION_MARKET_MANDANT_ID_NULLABLE, unique = true)
	private BCcDataId protocolMassOperationMarketMandantId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_MARKET_MANDANT_ENTITY.PROTOCOL_MASS_OPERATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_MARKET_MANDANT_ENTITY.PROTOCOL_MASS_OPERATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_MARKET_MANDANT_ENTITY.PROTOCOL_MASS_OPERATION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_MARKET_MANDANT_ENTITY.PROTOCOL_MASS_OPERATION_ID_NULLABLE)
	private BCcProtocolMassOperationEO protocolMassOperation;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;


	/**
	 * {@link BCcProtocolMassOperationMarketMandantEO}
	 */
	public BCcProtocolMassOperationMarketMandantEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolMassOperationMarketMandantId();
	}

	/**
	 * Gets protocol mass operation market mandant id.
	 *
	 * @return the protocol mass operation market mandant id
	 */
	public BCcDataId getProtocolMassOperationMarketMandantId() {
		return protocolMassOperationMarketMandantId;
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
	 * @return the marketMandant
	 */
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant the marketMandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}
}
