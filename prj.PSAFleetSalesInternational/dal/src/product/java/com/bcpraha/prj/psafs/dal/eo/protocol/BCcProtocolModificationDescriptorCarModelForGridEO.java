package com.bcpraha.prj.psafs.dal.eo.protocol;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelUpdateRule;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolMassModificationCarModelUpdateRuleEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolModificationDescriptorCarModelForGridEO}
 * </p>
 * <p>
 * Description: Protocol Modification Descriptor Car Model For Grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 24.06.2024 10:02
 */
@Entity
@Table(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcProtocolModificationDescriptorCarModelForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_FOR_GRID_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ID_FIELD_NAME, unique = true)
	private BCcDataId protocolModificationDescriptorCarModelId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_FOR_GRID_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolModificationDescriptorId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_FOR_GRID_ENTITY.ORIGINAL_CAR_MODEL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId originalCarModelId;

	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_FOR_GRID_ENTITY.ORIGINAL_CAR_MODEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String originalCarModelCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_FOR_GRID_ENTITY.ORIGINAL_CAR_MODEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String originalCarModelName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_FOR_GRID_ENTITY.REPLACING_CAR_MODEL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId replacingCarModelId;

	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_FOR_GRID_ENTITY.REPLACING_CAR_MODEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String replacingCarModelCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_FOR_GRID_ENTITY.REPLACING_CAR_MODEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String replacingCarModelName;

	@Type(type = BCcProtocolMassModificationCarModelUpdateRuleEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_UPDATE_RULE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolMassModificationCarModelUpdateRule carModelUpdateRule;

	@Override
	protected Object getBusinessKey() {
		return getProtocolModificationDescriptorCarModelId();
	}

	/**
	 * @return the protocolModificationDescriptorCarModelId
	 */
	public BCcDataId getProtocolModificationDescriptorCarModelId() {
		return protocolModificationDescriptorCarModelId;
	}

	/**
	 * @return the protocolModificationDescriptorId
	 */
	public BCcDataId getProtocolModificationDescriptorId() {
		return protocolModificationDescriptorId;
	}

	/**
	 * @return the originalCarModelId
	 */
	public BCcDataId getOriginalCarModelId() {
		return originalCarModelId;
	}

	/**
	 * @return the originalCarModelCode
	 */
	public String getOriginalCarModelCode() {
		return originalCarModelCode;
	}

	/**
	 * @return the originalCarModelName
	 */
	public String getOriginalCarModelName() {
		return originalCarModelName;
	}

	/**
	 * @return the replacingCarModelId
	 */
	public BCcDataId getReplacingCarModelId() {
		return replacingCarModelId;
	}

	/**
	 * @return the replacingCarModelCode
	 */
	public String getReplacingCarModelCode() {
		return replacingCarModelCode;
	}

	/**
	 * @return the replacingCarModelName
	 */
	public String getReplacingCarModelName() {
		return replacingCarModelName;
	}

	/**
	 * @return the carModelUpdateRule
	 */
	public BCnProtocolMassModificationCarModelUpdateRule getCarModelUpdateRule() {
		return carModelUpdateRule;
	}
}
