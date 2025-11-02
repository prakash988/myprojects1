package com.bcpraha.prj.psafs.dal.eo.car;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarModelTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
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
public class BCcCarModelSetForGridEO extends BCcCommonEO implements BCiMandantDependentEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.CAR_MODEL_SET_ID_FIELD_NAME, unique = true)
	private BCcDataId carModelSetId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CAR_MODEL_SET_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcMandantEO mandant;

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

	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}

	@Override
	public BCcDataId getMandantId() {
		if (mandant == null) {
			return null;
		}
		else {
			return mandant.getMandantId();
		}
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
