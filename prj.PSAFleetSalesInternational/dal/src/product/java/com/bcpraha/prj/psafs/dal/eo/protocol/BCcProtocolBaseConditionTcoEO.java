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
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionTcoEO}
 * </p>
 * <p>
 * Description: Protocol base condition TCO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.05.2023 9:32
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_TCO_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_TCO_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_TCO_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolBaseConditionTcoEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_TCO_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_TCO_ENTITY.PROTOCOL_BASE_CONDITION_TCO_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_TCO_ENTITY.PROTOCOL_BASE_CONDITION_TCO_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_TCO_ENTITY.PROTOCOL_BASE_CONDITION_TCO_ID_NULLABLE, unique = true)
	private BCcDataId protocolBaseConditionTcoId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_TCO_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_TCO_ENTITY.PROTOCOL_BASE_CONDITION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_TCO_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	private BCcProtocolBaseConditionEO protocolBaseCondition;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_TCO_ENTITY.TCO_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_TCO_ENTITY.TCO_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_TCO_ENTITY.TCO_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_TCO_ENTITY.TCO_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_TCO_ENTITY.TCO_CODE_LENGTH)
	private String tcoCode;

	/**
	 * {@link BCcProtocolBaseConditionTcoEO}
	 */
	public BCcProtocolBaseConditionTcoEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolBaseConditionTcoId();
	}

	/**
	 * Gets protocol base condition tco id.
	 *
	 * @return the protocol base condition tco id
	 */
	public BCcDataId getProtocolBaseConditionTcoId() {
		return protocolBaseConditionTcoId;
	}

	/**
	 * Gets protocol base condition.
	 *
	 * @return the protocol base condition
	 */
	public BCcProtocolBaseConditionEO getProtocolBaseCondition() {
		return protocolBaseCondition;
	}

	/**
	 * Sets protocol base condition.
	 *
	 * @param aProtocolBaseCondition the protocol base condition
	 */
	public void setProtocolBaseCondition(BCcProtocolBaseConditionEO aProtocolBaseCondition) {
		protocolBaseCondition = aProtocolBaseCondition;
	}

	/**
	 * Gets tco code.
	 *
	 * @return the tco code
	 */
	public String getTcoCode() {
		return tcoCode;
	}

	/**
	 * Sets tco code.
	 *
	 * @param aTcoCode the tco code
	 */
	public void setTcoCode(String aTcoCode) {
		tcoCode = aTcoCode;
	}
}
