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
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelUpdateRule;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolMassModificationCarModelUpdateRuleEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolModificationDescriptorCarModelEO}
 * </p>
 * <p>
 * Description: Protocol Modification Descriptor Car Model EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 24.06.2024 16:53
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolModificationDescriptorCarModelEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ID_NULLABLE, unique = true)
	private BCcDataId protocolModificationDescriptorCarModelId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_ID_NULLABLE)
	private BCcProtocolModificationDescriptorEO protocolModificationDescriptor;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ENTITY.ORIGINAL_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ENTITY.ORIGINAL_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ENTITY.ORIGINAL_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ENTITY.ORIGINAL_CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO originalCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ENTITY.REPLACING_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ENTITY.REPLACING_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ENTITY.REPLACING_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ENTITY.REPLACING_CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO replacingCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ENTITY.CAR_MODEL_UPDATE_RULE_NULLABLE)
	@Type(type = BCcProtocolMassModificationCarModelUpdateRuleEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ENTITY.CAR_MODEL_UPDATE_RULE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ENTITY.CAR_MODEL_UPDATE_RULE_NULLABLE)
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
	 * @return the protocolModificationDescriptorEO
	 */
	public BCcProtocolModificationDescriptorEO getProtocolModificationDescriptor() {
		return protocolModificationDescriptor;
	}

	/**
	 * @param aProtocolModificationDescriptor the protocolModificationDescriptorEO
	 */
	public void setProtocolModificationDescriptor(BCcProtocolModificationDescriptorEO aProtocolModificationDescriptor) {
		protocolModificationDescriptor = aProtocolModificationDescriptor;
	}

	/**
	 * @return the originalCarModelEO
	 */
	public BCcCarModelEO getOriginalCarModel() {
		return originalCarModel;
	}

	/**
	 * @param aOriginalCarModel the originalCarModelEO
	 */
	public void setOriginalCarModel(BCcCarModelEO aOriginalCarModel) {
		originalCarModel = aOriginalCarModel;
	}

	/**
	 * @return the replacingCarModelEO
	 */
	public BCcCarModelEO getReplacingCarModel() {
		return replacingCarModel;
	}

	/**
	 * @param aReplacingCarModel the replacingCarModelEO
	 */
	public void setReplacingCarModel(BCcCarModelEO aReplacingCarModel) {
		replacingCarModel = aReplacingCarModel;
	}

	/**
	 * @return the carModelUpdateRule
	 */
	public BCnProtocolMassModificationCarModelUpdateRule getCarModelUpdateRule() {
		return carModelUpdateRule;
	}

	/**
	 * @param aCarModelUpdateRule the carModelUpdateRule
	 */
	public void setCarModelUpdateRule(BCnProtocolMassModificationCarModelUpdateRule aCarModelUpdateRule) {
		carModelUpdateRule = aCarModelUpdateRule;
	}
}
