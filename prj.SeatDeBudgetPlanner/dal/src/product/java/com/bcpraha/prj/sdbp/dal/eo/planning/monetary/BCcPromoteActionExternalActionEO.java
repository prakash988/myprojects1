package com.bcpraha.prj.sdbp.dal.eo.planning.monetary;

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
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalNadinActionDefinitionEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPromoteActionExternalActionEO}
 * </p>
 * <p>
 * Description: promote action - external action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/7/2019 2:26 PM
 */
@Entity
@Table(name = BCcgMetadata.DPA_PA_EXTERNAL_ACTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPA_PA_EXTERNAL_ACTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPA_PA_EXTERNAL_ACTION_ENTITY.SEQUENCE_NAME)
})
public class BCcPromoteActionExternalActionEO extends BCcCommonPersistentEO implements BCiPromoteActionConditionEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DPA_PA_EXTERNAL_ACTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PA_EXTERNAL_ACTION_ENTITY.PA_EXTERNAL_ACTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPA_PA_EXTERNAL_ACTION_ENTITY.PA_EXTERNAL_ACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_EXTERNAL_ACTION_ENTITY.PA_EXTERNAL_ACTION_ID_NULLABLE, unique = true)
	private BCcDataId promoteActionExternalActionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PA_EXTERNAL_ACTION_ENTITY.PROMOTE_ACTION_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PA_EXTERNAL_ACTION_ENTITY.PROMOTE_ACTION_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_EXTERNAL_ACTION_ENTITY.PROMOTE_ACTION_VERSION_ID_NULLABLE)
	private BCcPromoteActionVersionEO promoteActionVersion;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PA_EXTERNAL_ACTION_ENTITY.NADIN_ACTION_DEF_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PA_EXTERNAL_ACTION_ENTITY.NADIN_ACTION_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_EXTERNAL_ACTION_ENTITY.NADIN_ACTION_DEF_ID_NULLABLE)
	private BCcExternalNadinActionDefinitionEO nadinActionDefinition;

	/**
	 * Constructs {@link BCcPromoteActionExternalActionEO}
	 */
	public BCcPromoteActionExternalActionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getPromoteActionExternalActionId();
	}

	/**
	 * @return promote action external action id
	 */
	public BCcDataId getPromoteActionExternalActionId() {
		return promoteActionExternalActionId;
	}

	/**
	 * @return the promoteActionVersion
	 */
	public BCcPromoteActionVersionEO getPromoteActionVersion() {
		return promoteActionVersion;
	}

	/**
	 * @param aPromoteActionVersion the promoteActionVersion
	 */
	public void setPromoteActionVersion(BCcPromoteActionVersionEO aPromoteActionVersion) {
		promoteActionVersion = aPromoteActionVersion;
	}

	/**
	 * @return the nadinActionDefinition
	 */
	public BCcExternalNadinActionDefinitionEO getNadinActionDefinition() {
		return nadinActionDefinition;
	}

	/**
	 * @param aNadinActionDefinition the nadinActionDefinition
	 */
	public void setNadinActionDefinition(BCcExternalNadinActionDefinitionEO aNadinActionDefinition) {
		nadinActionDefinition = aNadinActionDefinition;
	}

	/**
	 * @return the identifier of the car model
	 */
	public BCcDataId getNadinActionDefinitionId() {
		return nadinActionDefinition == null ? null : nadinActionDefinition.getNadinActionDefinitionId();
	}

	@Override
	public BCcDataId getConditionBaseEntityId() {
		return getNadinActionDefinitionId();
	}
}
