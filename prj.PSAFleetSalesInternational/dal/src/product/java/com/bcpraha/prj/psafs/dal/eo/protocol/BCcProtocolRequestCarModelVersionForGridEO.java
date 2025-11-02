package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarModelAttributeStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelVersionForGridEO}
 * </p>
 * <p>
 * Description: Protocol request car model version for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 04.03.2022 18:12
 */
@Entity
@Table(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcProtocolRequestCarModelVersionForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_VERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_VERSION_ID_FIELD_NAME, unique = true)
	private BCcDataId protocolRequestCarModelVersionId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolRequestCarModelId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.CAR_MODEL_VERSION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId carModelVersionId;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.CAR_MODEL_VERSION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelVersionCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.CAR_MODEL_VERSION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelVersionName;

	@Type(type = BCcCarModelAttributeStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCarModelAttributeState state;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.IS_SIGNIFICANT_FIELD_NAME, insertable = false, updatable = false)
	private boolean isSignificant;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.CAR_LINE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carLineCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.CAR_BODY_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carBodyCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.CAR_DESIGN_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carDesignCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.CAR_ENGINE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carEngineCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.CAR_GEAR_BOX_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carGearBoxCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.CAR_COUNTRY_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carCountryCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.CAR_CUSTOMER_SEGMENT_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carCustomerSegmentCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.CAR_MODEL_YEAR_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelYearCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.CAR_MODEL_YEAR_VERSION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelYearVersionCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.CAR_UTILIZATION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carUtilizationCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.CAR_FUEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carFuelCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.CAR_TAX_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carTaxCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.COMMERCIAL_CAR_MODEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String commercialCarModelCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.COMMERCIAL_CAR_MODEL_VERSION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String commercialCarModelVersionCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.LOGISTIC_CAR_MODEL_VERSION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String logisticCarModelVersionCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.CAR_MODEL_SERIE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelSerieCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.CAR_MODEL_SPECIAL_SERIE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelSpecialSerieCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.SORT_ORDER_FIELD_NAME, insertable = false, updatable = false)
	private Integer sortOrder;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.IS_DELETED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isDeleted;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.IS_SELECTED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isSelected;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.CAR_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer carCount;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.PROFITABILITY_STUDY_OPTION_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer profitabilityStudyOptionCount;

	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.PROFITABILITY_STUDY_OPTION_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String profitabilityStudyOptionCodes;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_REQUEST_CAR_MODEL_VERSION_FOR_GRID_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_VERSION_CHANGE_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date protocolCarModelVersionChangeDate;

	@Override
	protected Object getBusinessKey() {
		return getProtocolRequestCarModelVersionId();
	}

	/**
	 * Gets protocol request car model version id.
	 *
	 * @return the protocolRequestCarModelVersionId
	 */
	public BCcDataId getProtocolRequestCarModelVersionId() {
		return protocolRequestCarModelVersionId;
	}

	/**
	 * Gets protocol request car model id.
	 *
	 * @return the protocolRequestCarModelId
	 */
	public BCcDataId getProtocolRequestCarModelId() {
		return protocolRequestCarModelId;
	}

	/**
	 * Gets car model version id.
	 *
	 * @return the car model version id
	 */
	public BCcDataId getCarModelVersionId() {
		return carModelVersionId;
	}

	/**
	 * Gets lcdv code.
	 *
	 * @return the lcdv code
	 */
	public String getCarModelVersionCode() {
		return carModelVersionCode;
	}

	/**
	 * Gets car model version name.
	 *
	 * @return the car model version name
	 */
	public String getCarModelVersionName() {
		return carModelVersionName;
	}

	/**
	 * Gets state.
	 *
	 * @return the state
	 */
	public BCnCarModelAttributeState getState() {
		return state;
	}

	/**
	 * Is significant boolean.
	 *
	 * @return the boolean
	 */
	public boolean isSignificant() {
		return isSignificant;
	}

	/**
	 * Gets car line code.
	 *
	 * @return the car line code
	 */
	public String getCarLineCode() {
		return carLineCode;
	}

	/**
	 * Gets car body code.
	 *
	 * @return the car body code
	 */
	public String getCarBodyCode() {
		return carBodyCode;
	}

	/**
	 * Gets car design code.
	 *
	 * @return the car design code
	 */
	public String getCarDesignCode() {
		return carDesignCode;
	}

	/**
	 * Gets car engine code.
	 *
	 * @return the car engine code
	 */
	public String getCarEngineCode() {
		return carEngineCode;
	}

	/**
	 * Gets car gear box code.
	 *
	 * @return the car gear box code
	 */
	public String getCarGearBoxCode() {
		return carGearBoxCode;
	}

	/**
	 * Gets car country code.
	 *
	 * @return the car country code
	 */
	public String getCarCountryCode() {
		return carCountryCode;
	}

	/**
	 * Gets car customer segment code.
	 *
	 * @return the car customer segment code
	 */
	public String getCarCustomerSegmentCode() {
		return carCustomerSegmentCode;
	}

	/**
	 * Gets car model year code.
	 *
	 * @return the car model year code
	 */
	public String getCarModelYearCode() {
		return carModelYearCode;
	}

	/**
	 * Gets car model year version code.
	 *
	 * @return the car model year version code
	 */
	public String getCarModelYearVersionCode() {
		return carModelYearVersionCode;
	}

	/**
	 * Gets car utilization code.
	 *
	 * @return the car utilization code
	 */
	public String getCarUtilizationCode() {
		return carUtilizationCode;
	}

	/**
	 * Gets car fuel code.
	 *
	 * @return the car fuel code
	 */
	public String getCarFuelCode() {
		return carFuelCode;
	}

	/**
	 * Gets car tax code.
	 *
	 * @return the car tax code
	 */
	public String getCarTaxCode() {
		return carTaxCode;
	}

	/**
	 * Gets commercial car model code.
	 *
	 * @return the commercial car model code
	 */
	public String getCommercialCarModelCode() {
		return commercialCarModelCode;
	}

	/**
	 * Gets commercial car model version code.
	 *
	 * @return the commercial car model version code
	 */
	public String getCommercialCarModelVersionCode() {
		return commercialCarModelVersionCode;
	}

	/**
	 * @return the logisticCarModelVersionCode
	 */
	public String getLogisticCarModelVersionCode() {
		return logisticCarModelVersionCode;
	}

	/**
	 * Gets car model serie code.
	 *
	 * @return the car model serie code
	 */
	public String getCarModelSerieCode() {
		return carModelSerieCode;
	}

	/**
	 * Gets car model special serie code.
	 *
	 * @return the car model special serie code
	 */
	public String getCarModelSpecialSerieCode() {
		return carModelSpecialSerieCode;
	}

	/**
	 * Gets sort order.
	 *
	 * @return the sort order
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @return is deleted
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * Is selected boolean.
	 *
	 * @return the selected
	 */
	public boolean isSelected() {
		return isSelected;
	}

	/**
	 * Gets car count.
	 *
	 * @return the carCount
	 */
	public Integer getCarCount() {
		return carCount;
	}

	/**
	 * Gets profitability study option count.
	 *
	 * @return the profitabilityStudyOptionCount
	 */
	public Integer getProfitabilityStudyOptionCount() {
		return profitabilityStudyOptionCount;
	}

	/**
	 * Gets profitability study option codes.
	 *
	 * @return the profitabilityStudyOptionCodes
	 */
	public String getProfitabilityStudyOptionCodes() {
		return profitabilityStudyOptionCodes;
	}

	/**
	 * Gets protocol car model version change date.
	 *
	 * @return change date
	 */
	public Date getProtocolCarModelVersionChangeDate() {
		return protocolCarModelVersionChangeDate;
	}
}
