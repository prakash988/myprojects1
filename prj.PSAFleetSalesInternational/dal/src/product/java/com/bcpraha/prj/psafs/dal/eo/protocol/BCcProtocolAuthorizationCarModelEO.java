package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationCarModelType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolAuthorizationCarModelTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarUtilizationEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationCarModelEO}
 * </p>
 * <p>
 * Description: Protocol authorization car model EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 7.10.2021 14:54:58
 */

@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolAuthorizationCarModelEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.PROTOCOL_AUTHORIZATION_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.PROTOCOL_AUTHORIZATION_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.PROTOCOL_AUTHORIZATION_CAR_MODEL_ID_NULLABLE, unique = true)
	private BCcDataId protocolAuthorizationCarModelId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.PROTOCOL_AUTHORIZATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.PROTOCOL_AUTHORIZATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.PROTOCOL_AUTHORIZATION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.PROTOCOL_AUTHORIZATION_ID_NULLABLE)
	private BCcProtocolAuthorizationEO protocolAuthorization;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.CAR_MODEL_TYPE_NULLABLE)
	@Type(type = BCcProtocolAuthorizationCarModelTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.CAR_MODEL_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.CAR_MODEL_TYPE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.CAR_MODEL_TYPE_LENGTH)
	private BCnProtocolAuthorizationCarModelType carModelType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.EXTERNAL_CAR_LINE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.EXTERNAL_CAR_LINE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.EXTERNAL_CAR_LINE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.EXTERNAL_CAR_LINE_ID_NULLABLE)
	private BCcExternalCarLineEO externalCarLine;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.EXTERNAL_CAR_UTILIZATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.EXTERNAL_CAR_UTILIZATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.EXTERNAL_CAR_UTILIZATION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.EXTERNAL_CAR_UTILIZATION_ID_NULLABLE)
	private BCcExternalCarUtilizationEO externalCarUtilization;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_AUTHORIZATION_RESTRICTION_EO.PROTOCOL_AUTHORIZATION_CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolAuthorizationRestrictionEO> protocolAuthorizationRestrictionCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcProtocolAuthorizationCarModelEO}
	 */
	public BCcProtocolAuthorizationCarModelEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolAuthorizationCarModelId();
	}

	/**
	 * @return the protocolAuthorizationCarModelId
	 */
	public BCcDataId getProtocolAuthorizationCarModelId() {
		return protocolAuthorizationCarModelId;
	}

	/**
	 * @return the protocolAuthorization
	 */
	public BCcProtocolAuthorizationEO getProtocolAuthorization() {
		return protocolAuthorization;
	}

	/**
	 * @param aProtocolAuthorization the protocolAuthorization
	 */
	public void setProtocolAuthorization(BCcProtocolAuthorizationEO aProtocolAuthorization) {
		protocolAuthorization = aProtocolAuthorization;
	}

	/**
	 * @return the carModelType
	 */
	public BCnProtocolAuthorizationCarModelType getCarModelType() {
		return carModelType;
	}

	/**
	 * @param aCarModelType the carModelType
	 */
	public void setCarModelType(BCnProtocolAuthorizationCarModelType aCarModelType) {
		carModelType = aCarModelType;
	}

	/**
	 * @return the identifier of the car model
	 */
	public BCcDataId getCarModelId() {
		if (carModel == null) {
			return null;
		}
		return carModel.getCarModelId();
	}
	
	/**
	 * @return the carModel
	 */
	public BCcCarModelEO getCarModel() {
		return carModel;
	}

	/**
	 * @param aCarModel the carModel to set
	 */
	public void setCarModel(BCcCarModelEO aCarModel) {
		carModel = aCarModel;
	}

	/**
	 * @return the identifier of the external car line
	 */
	public BCcDataId getExternalCarLineId() {
		if (externalCarLine == null) {
			return null;
		}
		return externalCarLine.getExternalCarLineId();
	}

	/**
	 * @return the externalCarLine
	 */
	public BCcExternalCarLineEO getExternalCarLine() {
		return externalCarLine;
	}

	/**
	 * @param aExternalCarLine the externalCarLine
	 */
	public void setExternalCarLine(BCcExternalCarLineEO aExternalCarLine) {
		externalCarLine = aExternalCarLine;
	}

	/**
	 * @return the identifier of the external car utilization
	 */
	public BCcDataId getExternalCarUtilizationId() {
		if (externalCarUtilization == null) {
			return null;
		}
		return externalCarUtilization.getExternalCarUtilizationId();
	}

	/**
	 * @return the externalCarUtilization
	 */
	public BCcExternalCarUtilizationEO getExternalCarUtilization() {
		return externalCarUtilization;
	}

	/**
	 * @param aExternalCarUtilization the externalCarUtilization
	 */
	public void setExternalCarUtilization(BCcExternalCarUtilizationEO aExternalCarUtilization) {
		externalCarUtilization = aExternalCarUtilization;
	}

	/**
	 * @return the protocolAuthorizationRestrictionCollection
	 */
	public Collection<BCcProtocolAuthorizationRestrictionEO> getProtocolAuthorizationRestrictionCollection() {
		return protocolAuthorizationRestrictionCollection;
	}
}
