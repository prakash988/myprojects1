package com.bcpraha.prj.psafs.dal.eo.car;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarModelTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcDataOriginTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcMandantEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcCarModelSetForGridEO}</p>
 * <p>Description: The car model set  for grid EO</p>
 * <p>Copyright: Copyright (c) 2018 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 573 $
 * @date 30.5.2018 17:59:58
 */

@Entity
@Table(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCarModelSetForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.CAR_MODEL_SET_ID_FIELD_NAME, unique = true)
	private BCcDataId carModelSetId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketMandantId;

	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Type(type = BCcMandantEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.MANDANT_CODE_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCnMandant mandant;

	@Type(type = BCcDataOriginTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.ORIGIN_TYPE_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCnDataOriginType originType;

	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer year;

	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.CAR_MODEL_SET_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelSetCode;

	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.CAR_MODEL_SET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelSetName;

	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.CAR_MODEL_SET_DESCRIPTION_FIELD_NAME, insertable = false, updatable = false)
	private String carModelSetDescription;

	@Type(type = BCcCarModelTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.CAR_MODEL_SET_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCarModelType carModelSetType;

	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean active;

	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.IS_USED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isUsed;

	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.IS_AVAILABLE_FOR_DEALERS_FIELD_NAME, insertable = false, updatable = false)
	private boolean isAvailableForDealers;

	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.CAR_MODEL_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer carModelCount;

	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	/**
	 * Constructs {@link BCcCarModelSetForGridEO}
	 */
	public BCcCarModelSetForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCarModelSetId();
	}

	/**
	 * @return the carModelSetId
	 */
	public BCcDataId getCarModelSetId() {
		return carModelSetId;
	}

	/**
	 * @return the marketId
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * @return the mandantId
	 */
	public BCcDataId getMandantId() {
		return mandantId;
	}

	/**
	 * @return the marketMandantId
	 */
	public BCcDataId getMarketMandantId() {
		return marketMandantId;
	}

	/**
	 * @return the marketName
	 */
	public String getMarketName() {
		return marketName;
	}

	/**
	 * @return the mandant
	 */
	public BCnMandant getMandant() {
		return mandant;
	}

	/**
	 * @return the originType
	 */
	public BCnDataOriginType getOriginType() {
		return originType;
	}

	/**
	 * @return the year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * @return the car model set code
	 */
	public String getCarModelSetCode() {
		return carModelSetCode;
	}

	/**
	 * @return the car model set name
	 */
	public String getCarModelSetName() {
		return carModelSetName;
	}

	/**
	 * @return the car model set description
	 */
	public String getCarModelSetDescription() {
		return carModelSetDescription;
	}

	/**
	 * @return the car model set type
	 */
	public BCnCarModelType getCarModelSetType() {
		return carModelSetType;
	}

	/**
	 * @return the isActive flag
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @return the isUsed flag
	 */
	public boolean isUsed() {
		return isUsed;
	}

	/**
	 * @return the isAvailableForDealers flag
	 */
	public boolean isAvailableForDealers() {
		return isAvailableForDealers;
	}

	/**
	 * @return the car model count
	 */
	public Integer getCarModelCount() {
		return carModelCount;
	}

	/**
	 * @return the createdByUserName
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * @return the createAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @return the changedByUserName
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}
}
